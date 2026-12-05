package com.gtohjs.adaptivenet

import com.gregtechceu.gtceu.api.machine.MetaMachine
import com.gregtechceu.gtceu.api.machine.multiblock.MultiblockControllerMachine
import com.gtohjs.adaptivenet.AdaptiveTeamAccess.teamOf
import net.minecraft.core.BlockPos
import net.minecraft.core.GlobalPos
import net.minecraft.core.registries.Registries
import net.minecraft.nbt.CompoundTag
import net.minecraft.nbt.ListTag
import net.minecraft.nbt.Tag
import net.minecraft.resources.ResourceKey
import net.minecraft.resources.ResourceLocation
import net.minecraft.server.MinecraftServer
import net.minecraft.world.level.Level
import net.minecraft.world.level.chunk.LevelChunk
import net.minecraft.world.level.saveddata.SavedData
import java.util.UUID
import java.util.function.Function
import java.util.function.Supplier

/** Overworld SavedData: a positive frequency remains reserved until rebind or terminal removal. */
class FrequencyRegistry : SavedData() {
    @JvmRecord
    data class Entry(val terminal: GlobalPos, val owner: UUID?)

    @JvmRecord
    data class Connection(val terminal: AdaptiveNetTerminalPartMachine, val tower: MultiblockControllerMachine)

    private val frequencies = HashMap<Long, Entry>()

    @Synchronized
    override fun save(tag: CompoundTag): CompoundTag {
        val rows = ListTag()
        frequencies.forEach { (frequency, entry) ->
            val row = CompoundTag()
            row.putLong("frequency", frequency)
            row.putString("dimension", entry.terminal.dimension().location().toString())
            row.putLong("position", entry.terminal.pos().asLong())
            if (entry.owner != null) row.putUUID("owner", entry.owner)
            rows.add(row)
        }
        tag.put("entries", rows)
        return tag
    }

    @Synchronized
    fun rebind(oldFrequency: Long, newFrequency: Long, next: Entry): Boolean {
        if (newFrequency < 0) return false
        val occupied = frequencies.get(newFrequency)
        if (newFrequency != 0L && occupied != null && (occupied.terminal != next.terminal)) return false
        val old = frequencies.get(oldFrequency)
        if (oldFrequency > 0 && old != null && old.terminal == next.terminal) frequencies.remove(oldFrequency)
        if (newFrequency > 0) {
            var owner = next.owner
            if (owner == null && old != null && old.terminal == next.terminal) owner = old.owner
            if (owner == null && occupied != null && occupied.terminal == next.terminal) owner = occupied.owner
            frequencies.put(newFrequency, Entry(next.terminal, owner))
        }
        setDirty()
        return true
    }

    @Synchronized
    fun release(frequency: Long, terminal: GlobalPos?) {
        val old = frequencies.get(frequency)
        if (old != null && old.terminal == terminal) {
            frequencies.remove(frequency)
            setDirty()
        }
    }

    @Synchronized
    fun reserved(frequency: Long): Entry? {
        return if (frequency > 0) frequencies.get(frequency) else null
    }

    /** Saved occupancy is never used as proof that the terminal and tower are online. */
    fun active(frequency: Long, server: MinecraftServer): Connection? {
        val entry = reserved(frequency)
        if (entry == null) return null
        val level = server.getLevel(entry.terminal.dimension()) ?: return null
        // The terminal lookup runs in the server tick and must never load a chunk.
        val pos = entry.terminal.pos()
        val chunk = level.chunkSource.getChunkNow(pos.x shr 4, pos.z shr 4) ?: return null
        val blockEntity = chunk.getBlockEntity(pos, LevelChunk.EntityCreationType.CHECK) ?: return null
        if (blockEntity.isRemoved()) return null
        val machine = MetaMachine.getMachine(blockEntity)
        if (machine !is AdaptiveNetTerminalPartMachine || machine.frequency() != frequency) return null
        val tower = machine.tower()
        return if (tower != null && tower.isFormed()) Connection(machine, tower) else null
    }

    @Synchronized
    fun frequenciesOf(team: UUID, dimension: ResourceKey<Level?>?): List<Long> {
        val result = ArrayList<Long>()
        frequencies.forEach { (frequency, entry) ->
            if (entry.owner != null && entry.terminal.dimension() == dimension &&
                team == teamOf(entry.owner)
            ) result.add(frequency)
        }
        result.sort()
        return result
    }

    companion object {
        private const val NAME = "gtocore_adaptive_net_freq"
        @JvmStatic
        fun get(server: MinecraftServer): FrequencyRegistry {
            return server.overworld().getDataStorage()
                .computeIfAbsent<FrequencyRegistry>(
                    Function(::load),
                    Supplier { FrequencyRegistry() },
                    NAME
                )
        }

        private fun load(tag: CompoundTag): FrequencyRegistry {
            val registry = FrequencyRegistry()
            val rows = tag.getList("entries", Tag.TAG_COMPOUND.toInt())
            for (i in rows.indices) {
                val row = rows.getCompound(i)
                val frequency = row.getLong("frequency")
                val id = ResourceLocation.tryParse(row.getString("dimension"))
                if (frequency <= 0 || id == null) continue
                val dimension = ResourceKey.create<Level?>(Registries.DIMENSION, id)
                val owner = if (row.hasUUID("owner")) row.getUUID("owner") else null
                registry.frequencies.putIfAbsent(
                    frequency,
                    Entry(GlobalPos.of(dimension, BlockPos.of(row.getLong("position"))), owner)
                )
            }
            return registry
        }
    }
}
