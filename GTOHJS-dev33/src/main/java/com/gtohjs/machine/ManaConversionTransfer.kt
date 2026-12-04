package com.gtohjs.machine

import java.util.*
import kotlin.math.abs
import kotlin.math.max
import kotlin.math.min

/** One server-thread transaction over native hatch storage; stores no resources. */
class ManaConversionTransfer(energy: List<Port?>, mana: List<Port?>) {
    interface Port {
        /** Balance/room capped by this hatch's own per-tick rating. */
        fun available(extracting: Boolean): Long

        /** Signed accepted change, following the native container convention. */
        fun change(delta: Long): Long

        /** Reverse an already accepted change without spending the quota twice. */
        fun undo(delta: Long): Long
    }

    private val energy: List<Port?>
    private val mana: List<Port?>
    private val energyChanges: LongArray
    private val manaChanges: LongArray
    private val energyQuotas: LongArray
    private val manaQuotas: LongArray

    init {
        this.energy = java.util.List.copyOf<Port?>(energy)
        this.mana = java.util.List.copyOf<Port?>(mana)
        energyChanges = LongArray(energy.size)
        manaChanges = LongArray(mana.size)
        energyQuotas = LongArray(energy.size)
        manaQuotas = LongArray(mana.size)
    }

    fun hasPair(): Boolean {
        return !energy.isEmpty() && !mana.isEmpty()
    }

    /** Returns whole mana units converted; an odd EU remains in its source. */
    fun transfer(electricityToMana: Boolean): Long {
        Arrays.fill(energyChanges, 0)
        Arrays.fill(manaChanges, 0)
        val eu: Long = quota(energy, energyQuotas, electricityToMana)
        val manaLimit: Long = quota(mana, manaQuotas, !electricityToMana)
        val amount = min(eu / 2, manaLimit)
        if (amount == 0L) return 0
        try {
            // Electric containers may refuse a transfer (e.g. an unbound wireless
            // hatch). Resolve that first, before changing any mana balance.
            var acceptedEu: Long = move(
                energy, energyQuotas, energyChanges,
                amount * 2, electricityToMana
            )
            if ((acceptedEu and 1L) != 0L) {
                reverse(energy, energyChanges, 1)
                acceptedEu--
            }
            val acceptedMana: Long = move(
                mana, manaQuotas, manaChanges,
                acceptedEu / 2, !electricityToMana
            )
            reverse(energy, energyChanges, acceptedEu - acceptedMana * 2)
            return acceptedMana
        } catch (error: RuntimeException) {
            reverse(mana, manaChanges, changed(manaChanges))
            reverse(energy, energyChanges, changed(energyChanges))
            throw error
        }
    }

    companion object {
        @JvmStatic
        fun saturatedProduct(a: Long, b: Long): Long {
            if (a <= 0 || b <= 0) return 0
            return if (a > Long.MAX_VALUE / b) Long.MAX_VALUE else a * b
        }

        private fun quota(ports: List<Port?>, quotas: LongArray, extracting: Boolean): Long {
            var total: Long = 0
            for (i in ports.indices) {
                val value = max(0, ports.get(i)!!.available(extracting))
                quotas[i] = value
                total = if (value > Long.MAX_VALUE - total) Long.MAX_VALUE else total + value
            }
            return total
        }

        private fun move(
            ports: List<Port?>, quotas: LongArray, changes: LongArray,
            amount: Long, extracting: Boolean
        ): Long {
            var remaining = amount
            var i = 0
            while (i < ports.size && remaining > 0) {
                val request = min(remaining, quotas[i])
                if (request == 0L) {
                    i++
                    continue
                }
                val delta = if (extracting) -request else request
                val accepted = ports.get(i)!!.change(delta)
                check(!(if (extracting) accepted > 0 || accepted < delta else accepted < 0 || accepted > delta)) { "Container violated its signed transfer contract" }
                changes[i] = accepted
                remaining -= abs(accepted)
                i++
            }
            return amount - remaining
        }

        private fun changed(changes: LongArray): Long {
            var amount: Long = 0
            for (delta in changes) amount += abs(delta)
            return amount
        }

        private fun reverse(ports: List<Port?>, changes: LongArray, amount: Long) {
            var amount = amount
            var i = changes.size - 1
            while (i >= 0 && amount > 0) {
                val undo = min(abs(changes[i]), amount)
                if (undo == 0L) {
                    i--
                    continue
                }
                val delta = if (changes[i] > 0) -undo else undo
                check(ports.get(i)!!.undo(delta) == delta) { "Container refused to reverse a conversion transaction" }
                changes[i] += delta
                amount -= undo
                i--
            }
            check(amount == 0L) { "Incomplete conversion rollback" }
        }
    }
}
