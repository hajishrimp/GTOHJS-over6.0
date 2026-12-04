package com.gtohjs.adaptivenet

import com.gregtechceu.gtceu.api.GTValues
import com.gregtechceu.gtceu.api.machine.multiblock.PartAbility
import com.gtohjs.util.ModLog.warn
import net.minecraft.world.item.Item
import net.minecraft.world.item.ItemStack
import net.minecraftforge.registries.ForgeRegistries
import java.util.*
import java.util.Map

/** Runtime whitelist derived from the registered 0.5.6 energy and laser hatches. */
object AdaptiveTemplateRegistry {
    private val LOOKUP = EnumMap<Family, kotlin.collections.Map<Item, Spec>>(Family::class.java)

    @Synchronized
    @JvmStatic
    fun build() {
        LOOKUP.clear()
        for (family in Family.entries) {
            val entries = HashMap<Item, Spec>()
            // getBlockRange reads the live ability registry; getAllBlocks caches an early snapshot.
            for (block in family.ability.getBlockRange(GTValues.ULV, GTValues.MAX)) {
                val id = ForgeRegistries.BLOCKS.getKey(block)
                if (id == null || "gtocore" != id.getNamespace()) continue
                val path = id.getPath()
                if (path.contains("creative")) continue
                val spec = parse(path, family)
                if (spec != null) entries.put(block.asItem(), spec)
            }
            LOOKUP.put(family, Map.copyOf(entries))
            if (entries.isEmpty()) {
                warn("Adaptive template family {} is unavailable; no matching GTOCore 0.5.6-beta hatches", family)
            }
        }
    }

    private fun parse(path: String, family: Family?): Spec? {
        var tier = -1
        for (i in GTValues.LV..GTValues.MAX) {
            if (path.startsWith(GTValues.VN[i].lowercase() + "_")) {
                tier = i
                break
            }
        }
        if (tier < 0) return null
        val prefix = GTValues.VN[tier].lowercase() + "_"
        val wirelessDirection =
            if (family == Family.POWER_OUTPUT || family == Family.LASER_SOURCE) "output" else "input"
        val base = prefix + "wireless_" + wirelessDirection + "_hatch"
        val amps: Long
        // Native 256A+ wireless hatches belong to the laser ability families.
        if (path == base || path.startsWith(base + "_")) {
            val suffix = path.substring(base.length)
            if (suffix.isEmpty()) {
                amps = 2
            } else {
                if (!suffix.matches("_[0-9]+a".toRegex())) return null
                try {
                    amps = suffix.substring(1, suffix.length - 1).toLong()
                } catch (ignored: NumberFormatException) {
                    return null
                }
            }
        } else if (family == Family.LASER_SOURCE || family == Family.LASER_TARGET) {
            val direction = if (family == Family.LASER_SOURCE) "source" else "target"
            val suffix = path.substring(prefix.length)
            val tail = "a_laser_" + direction + "_hatch"
            if (!suffix.endsWith(tail)) return null
            val amount = suffix.substring(0, suffix.length - tail.length)
            if (!amount.matches("[0-9]+".toRegex())) return null
            try {
                amps = amount.toLong()
            } catch (ignored: NumberFormatException) {
                return null
            }
        } else return null
        val voltage = GTValues.V[tier]
        return if (amps > 0 && voltage > 0) Spec(tier, voltage, amps, family) else null
    }

    @JvmStatic
    fun of(stack: ItemStack, family: Family?): Spec? {
        if (stack.isEmpty()) return null
        return entries(family)[stack.getItem()]
    }

    @JvmStatic
    fun entries(family: Family?): kotlin.collections.Map<Item, Spec> = LOOKUP[family] ?: emptyMap()

    enum class Family(val ability: PartAbility) {
        POWER_OUTPUT(PartAbility.OUTPUT_ENERGY), ENERGY_INPUT(PartAbility.INPUT_ENERGY),
        LASER_SOURCE(PartAbility.OUTPUT_LASER), LASER_TARGET(PartAbility.INPUT_LASER)
    }

    @JvmRecord
    data class Spec(val tier: Int, val voltage: Long, val amperage: Long, val family: Family?)
}
