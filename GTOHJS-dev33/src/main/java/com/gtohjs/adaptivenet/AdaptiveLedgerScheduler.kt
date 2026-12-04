package com.gtohjs.adaptivenet

import net.minecraft.server.level.ServerLevel
import net.minecraftforge.event.TickEvent
import net.minecraftforge.event.TickEvent.ServerTickEvent
import net.minecraftforge.event.server.ServerStartedEvent
import net.minecraftforge.event.server.ServerStoppingEvent

/** Applies the saved port priority to scarce team-ledger transfers once per server tick. */
object AdaptiveLedgerScheduler {
    private val loaded = HashSet<AdaptiveNetHatchPartMachine>()
    private val order = compareByDescending<AdaptiveNetHatchPartMachine> { it.priority() }
        .thenBy { it.getLevel()!!.dimension().location().toString() }
        .thenBy { it.getPos().asLong() }

    private var ordered = emptyList<AdaptiveNetHatchPartMachine>()
    private var dirty = false

    @JvmStatic
    fun register(hatch: AdaptiveNetHatchPartMachine) {
        dirty = dirty or loaded.add(hatch)
    }

    @JvmStatic
    fun unregister(hatch: AdaptiveNetHatchPartMachine) {
        dirty = dirty or loaded.remove(hatch)
    }

    @JvmStatic
    fun priorityChanged() {
        dirty = true
    }

    @JvmStatic
    fun onServerTick(event: ServerTickEvent) {
        if (event.phase != TickEvent.Phase.END) return
        if (dirty) {
            ordered = loaded.filter { it.getLevel() != null && !it.isRemote() }.sortedWith(order)
            dirty = false
        }
        for (hatch in ordered) {
            if (loaded.contains(hatch)) hatch.tickNetwork()
        }
    }

    @JvmStatic
    fun onServerStarted(event: ServerStartedEvent) {
        loaded.removeIf { hatch ->
            val level = hatch.getLevel()
            level !is ServerLevel || level.getServer() !== event.getServer()
        }
        ordered = emptyList()
        dirty = true
    }

    @JvmStatic
    fun onServerStopping(event: ServerStoppingEvent?) {
        loaded.clear()
        ordered = emptyList()
        dirty = false
    }
}
