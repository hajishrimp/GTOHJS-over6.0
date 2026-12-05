package com.gtohjs.adaptivenet

import com.gregtechceu.gtceu.api.GTValues
import com.gtolib.`ㅤࣷࣼࣤ` as EnergyPort
import com.gtolib.`ㅤࣦࣾࣴ` as PortKind
import net.minecraft.server.level.ServerLevel
import net.minecraft.world.level.Level
import java.util.UUID

/** Binds an adaptive hatch to the dev33 wireless grid in its selected tower's dimension. */
internal class AdaptiveWirelessPort(
    private val owner: UUID,
    private val level: ServerLevel,
    private val tier: Int
) {
    // These symbols are from the original dev33 Core. Keep the binding immutable so
    // a queued release still settles against the previous tower's account and level.
    private val port = EnergyPort(PortKind.HATCH, object : EnergyPort.`ㅤࣩࣸࣻ` {
        override fun `ㅤࣦࣵࣥ`(): UUID = owner

        override fun `ㅤࣺ࣬ࣾ`(): Level = level
    }, tier)

    fun matches(owner: UUID, level: ServerLevel, tier: Int): Boolean =
        this.owner == owner && this.level === level && this.tier == tier

    fun setPriority(priority: Int) {
        port.`ㅤࣦࣵࣥ`(priority)
    }

    /** Nominal local grid throughput. The native port also applies available budgets and losses. */
    fun transferLimit(importing: Boolean): Long {
        val node = port.`ㅤ࣯ࣴ࣪`()
        val availableTier = node.`ㅤ࣮࣭ࣺ`()
        if (availableTier < 0 || (importing && availableTier < tier)) return 0
        val firstBank = if (importing) tier else 0
        var total = 0L
        for (bank in firstBank..GTValues.MAX) {
            val capacity = if (importing) node.`ㅤࣦࣵࣥ`(bank) else node.`ㅤࣺ࣬ࣾ`(bank)
            if (capacity > Long.MAX_VALUE - total) return Long.MAX_VALUE
            total += capacity
        }
        return total
    }

    fun withdraw(limit: Long): Long = port.`ㅤࣺ࣬ࣾ`(limit)

    fun deposit(limit: Long): Long = port.`ㅤ࣮࣭ࣺ`(limit)

    fun release() {
        port.`ㅤࣲࣶࣥ`()
    }
}
