package com.gtohjs.machine.solar;

import com.gregtechceu.gtceu.api.pattern.MultiblockWorldData;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.level.ChunkEvent;
import net.minecraftforge.event.level.ChunkWatchEvent;
import net.minecraftforge.event.level.LevelEvent;
import net.minecraftforge.network.PacketDistributor;

import java.util.IdentityHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.function.LongConsumer;

/** Server-thread ownership. Never persist a lock in panel NBT or load a chunk to acquire it. */
public final class SolarLinks {
    public interface Panel {
        void gtohjs$setReceiver(LongConsumer receiver);
    }

    private static final Map<ServerLevel, SolarLinks> LEVELS = new IdentityHashMap<>();
    private final SolarField field = new SolarField();
    private final Set<SolarStationMachine> active = new LinkedHashSet<>();
    private SolarStationMachine[] tickers = new SolarStationMachine[0];

    private SolarLinks() {}

    public static void init() {
        SolarSnapshot.register();
        MinecraftForge.EVENT_BUS.addListener(SolarLinks::watch);
        MinecraftForge.EVENT_BUS.addListener(SolarLinks::unloadChunk);
        MinecraftForge.EVENT_BUS.addListener(SolarLinks::unloadLevel);
        MinecraftForge.EVENT_BUS.addListener(SolarLinks::endTick);
    }

    private static Panel panelAt(ServerLevel level, BlockPos pos) {
        LevelChunk chunk = level.getChunkSource().getChunkNow(pos.getX() >> 4, pos.getZ() >> 4);
        if (chunk == null) return null;
        var entity = chunk.getBlockEntity(pos);
        return entity instanceof Panel panel && !entity.isRemoved() ? panel : null;
    }

    static boolean prepare(ServerLevel level, SolarField.Station station, BlockPos center) {
        var links = LEVELS.computeIfAbsent(level, ignored -> new SolarLinks());
        return links.field.prepare(station, center, pos -> panelAt(level, pos));
    }

    static void link(ServerLevel level, SolarStationMachine machine) {
        var links = LEVELS.get(level);
        links.broadcast(level, links.field.link(machine.station), true);
        if (links.active.add(machine)) links.tickers = links.active.toArray(SolarStationMachine[]::new);
    }

    static void unlink(ServerLevel level, SolarStationMachine machine) {
        SolarLinks links = LEVELS.get(level);
        if (links == null) return;
        if (links.active.remove(machine)) links.tickers = links.active.toArray(SolarStationMachine[]::new);
        links.broadcast(level, links.field.unlink(machine.station), false);
    }

    private static void endTick(TickEvent.LevelTickEvent event) {
        if (event.phase != TickEvent.Phase.END || !(event.level instanceof ServerLevel level)) return;
        var links = LEVELS.get(level);
        if (links == null) return;
        // Settle after every panel has ticked, irrespective of chunk iteration order.
        for (var machine : links.tickers) machine.finishSolarTick();
    }

    private SolarSnapshot snapshot(ServerLevel level, long chunk, boolean animate) {
        return new SolarSnapshot(level.dimension().location(), chunk, animate, field.poses(chunk));
    }

    private void broadcast(ServerLevel level, Set<Long> changed, boolean animate) {
        for (long key : changed) {
            var chunk = level.getChunkSource().getChunkNow(ChunkPos.getX(key), ChunkPos.getZ(key));
            if (chunk != null) snapshot(level, key, animate).send(PacketDistributor.TRACKING_CHUNK.with(() -> chunk));
        }
    }

    private static void watch(ChunkWatchEvent.Watch event) {
        SolarLinks links = LEVELS.get(event.getLevel());
        long key = event.getPos().toLong();
        if (links != null && links.field.hasPanels(key)) {
            links.snapshot(event.getLevel(), key, false).send(PacketDistributor.PLAYER.with(event::getPlayer));
        }
    }

    private static void unloadChunk(ChunkEvent.Unload event) {
        if (!(event.getLevel() instanceof ServerLevel level) || !LEVELS.containsKey(level)) return;
        var data = MultiblockWorldData.get(level);
        if (data == null) return;
        var states = data.getControllersInChunk(event.getChunk().getPos().toLong());
        if (states == null) return;
        for (var state : states) {
            if (state.controller instanceof SolarStationMachine station) station.fieldUnloaded();
        }
    }

    private static void unloadLevel(LevelEvent.Unload event) {
        if (!(event.getLevel() instanceof ServerLevel level)) return;
        var links = LEVELS.remove(level);
        if (links != null) links.field.clear();
    }
}
