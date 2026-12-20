package com.gtohjs.client;

import com.gtohjs.machine.solar.SolarLayout;
import com.gtohjs.machine.solar.SolarLayout.Part;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.core.SectionPos;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.phys.AABB;
import net.minecraftforge.client.event.RenderLevelStageEvent;
import net.minecraftforge.event.TickEvent;
import org.joml.Matrix3f;
import org.joml.Matrix4f;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/** Only moving panels use the temporary renderer. Stationary panels remain in the chunk mesh. */
final class SolarPanelMotion {
    private record Turn(SolarLayout.Panel panel, double startYaw, long startTick, AABB bounds) {}

    private static volatile Map<Part, List<BakedQuad>> geometry;
    private static final Map<BlockPos, Turn> MOVING = new ConcurrentHashMap<>();

    private SolarPanelMotion() {}

    static void setGeometry(Map<Part, List<BakedQuad>> parts) {
        geometry = parts;
    }

    static void resetGeometry() {
        geometry = null;
        MOVING.clear();
    }

    static boolean moving(BlockPos pos) {
        return !MOVING.isEmpty() && MOVING.containsKey(pos);
    }

    static void start(ClientLevel level, BlockPos pos, int index) {
        if (geometry == null || !level.hasChunkAt(pos)) return;
        var state = level.getBlockState(pos);
        if (!state.hasProperty(BlockStateProperties.HORIZONTAL_FACING)) return;
        double yaw = switch (state.getValue(BlockStateProperties.HORIZONTAL_FACING)) {
            case NORTH -> 0;
            case EAST -> -Math.PI / 2;
            case SOUTH -> Math.PI;
            case WEST -> Math.PI / 2;
            default -> throw new IllegalStateException("Invalid horizontal panel facing");
        };
        MOVING.put(pos, new Turn(SolarLayout.PANELS.get(index), yaw, level.getGameTime(),
                new AABB(pos).inflate(0.8, 0, 0.8).expandTowards(0, 1.25, 0)));
    }

    static void stop(BlockPos pos) {
        MOVING.remove(pos);
    }

    static void unload(long chunk) {
        MOVING.keySet().removeIf(pos -> ChunkPos.asLong(pos) == chunk);
    }

    static void clear() {
        MOVING.clear();
    }

    static void tick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END || MOVING.isEmpty()) return;
        Minecraft client = Minecraft.getInstance();
        if (client.level == null) return;
        long now = client.level.getGameTime();
        var dirty = new HashSet<SectionPos>();
        MOVING.entrySet().removeIf(entry -> {
            if (now - entry.getValue().startTick < SolarLayout.MOTION_TICKS) return false;
            dirty.add(SectionPos.of(entry.getKey()));
            return true;
        });
        for (var section : dirty) {
            client.levelRenderer.setSectionDirty(section.x(), section.y(), section.z());
        }
    }

    static void render(RenderLevelStageEvent event) {
        if (event.getStage() != RenderLevelStageEvent.Stage.AFTER_BLOCK_ENTITIES || MOVING.isEmpty()) return;
        Minecraft client = Minecraft.getInstance();
        var mesh = geometry;
        if (client.level == null || mesh == null) return;
        var camera = event.getCamera().getPosition();
        var stack = event.getPoseStack();
        var buffers = client.renderBuffers().bufferSource();
        var sheet = Sheets.cutoutBlockSheet();
        var vertices = buffers.getBuffer(sheet);
        var matrix = new Matrix4f();
        var normal = new Matrix3f();
        long now = client.level.getGameTime();
        for (var entry : MOVING.entrySet()) {
            Turn turn = entry.getValue();
            if (!event.getFrustum().isVisible(turn.bounds)) continue;
            BlockPos pos = entry.getKey();
            var angles = turn.panel.motion(turn.startYaw, now - turn.startTick + event.getPartialTick());
            int light = LevelRenderer.getLightColor(client.level, pos.above());
            stack.pushPose();
            stack.translate(pos.getX() + 0.5 - camera.x, pos.getY() + 0.5 - camera.y, pos.getZ() + 0.5 - camera.z);
            for (var part : mesh.entrySet()) {
                angles.transform(part.getKey(), matrix);
                draw(stack, vertices, part.getValue(), matrix, normal, light);
            }
            stack.popPose();
        }
        buffers.endBatch(sheet);
    }

    private static void draw(PoseStack stack, VertexConsumer vertices, List<BakedQuad> quads,
                             Matrix4f matrix, Matrix3f normal, int light) {
        stack.pushPose();
        stack.last().pose().mul(matrix);
        stack.last().normal().mul(matrix.normal(normal));
        stack.translate(-0.5, -0.5, -0.5);
        for (var quad : quads) {
            vertices.putBulkData(stack.last(), quad, 1, 1, 1, 1, light, OverlayTexture.NO_OVERLAY, true);
        }
        stack.popPose();
    }
}
