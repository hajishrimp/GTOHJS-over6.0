package com.gtohjs.machine.solar;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.ChunkPos;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.function.LongConsumer;

/** One dimension's live panels. Only the final server-thread check may prepare a claim. */
final class SolarField {
    private record Binding(Station owner, SolarLinks.Panel panel, int index) {}
    private record Plan(BlockPos center, SolarLinks.Panel[] panels) {}

    static final class Station implements LongConsumer {
        private BlockPos center;
        private Plan pending;
        int sunlit;
        long nativeFE;

        @Override
        public void accept(long fe) {
            if (fe <= 0 || sunlit >= SolarLayout.PANEL_COUNT) return;
            sunlit++;
            nativeFE += Math.min(fe, Integer.MAX_VALUE);
        }

        void reset() {
            sunlit = 0;
            nativeFE = 0;
        }
    }

    private final Map<Long, Map<BlockPos, Binding>> chunks = new HashMap<>();

    private static BlockPos position(BlockPos center, int index) {
        var panel = SolarLayout.PANELS.get(index);
        return center.offset(panel.dx(), 0, panel.dz());
    }

    boolean prepare(Station owner, BlockPos center, Function<BlockPos, SolarLinks.Panel> lookup) {
        owner.pending = null;
        var panels = new SolarLinks.Panel[SolarLayout.PANEL_COUNT];
        for (int i = 0; i < panels.length; i++) {
            BlockPos pos = position(center, i);
            Binding existing = chunks.getOrDefault(ChunkPos.asLong(pos), Map.of()).get(pos);
            if (existing != null && existing.owner != owner) return false;
            panels[i] = lookup.apply(pos);
            if (panels[i] == null) return false;
        }
        owner.pending = new Plan(center, panels);
        return true;
    }

    Set<Long> link(Station owner) {
        // GT runs the final check and formation synchronously on the same server thread.
        Plan plan = owner.pending;
        if (plan == null) throw new IllegalStateException("Solar station formed without a server check");
        var panels = plan.panels;
        var center = plan.center;
        owner.pending = null;
        Set<Long> changed = new HashSet<>();
        if (!center.equals(owner.center)) release(owner, changed);
        owner.center = center;
        for (int i = 0; i < panels.length; i++) {
            BlockPos pos = position(center, i);
            long key = ChunkPos.asLong(pos);
            var chunk = chunks.computeIfAbsent(key, ignored -> new HashMap<>());
            Binding previous = chunk.get(pos);
            if (previous != null && previous.panel == panels[i]) continue;
            if (previous != null) previous.panel.gtohjs$setReceiver(null);
            chunk.put(pos, new Binding(owner, panels[i], i));
            panels[i].gtohjs$setReceiver(owner);
            changed.add(key);
        }
        return changed;
    }

    Set<Long> unlink(Station owner) {
        owner.pending = null;
        Set<Long> changed = new HashSet<>();
        release(owner, changed);
        return changed;
    }

    private void release(Station owner, Set<Long> changed) {
        owner.reset();
        if (owner.center == null) return;
        for (int i = 0; i < SolarLayout.PANEL_COUNT; i++) {
            BlockPos pos = position(owner.center, i);
            long key = ChunkPos.asLong(pos);
            var chunk = chunks.get(key);
            if (chunk == null) continue;
            Binding binding = chunk.get(pos);
            if (binding == null || binding.owner != owner) continue;
            binding.panel.gtohjs$setReceiver(null);
            chunk.remove(pos);
            if (chunk.isEmpty()) chunks.remove(key);
            changed.add(key);
        }
        owner.center = null;
    }

    boolean hasPanels(long chunk) {
        return chunks.containsKey(chunk);
    }

    Map<BlockPos, Integer> poses(long chunk) {
        Map<BlockPos, Integer> poses = new HashMap<>();
        chunks.getOrDefault(chunk, Map.of()).forEach((pos, binding) -> poses.put(pos, binding.index));
        return Map.copyOf(poses);
    }

    void clear() {
        chunks.values().forEach(chunk -> chunk.values().forEach(binding -> binding.panel.gtohjs$setReceiver(null)));
        chunks.clear();
    }
}
