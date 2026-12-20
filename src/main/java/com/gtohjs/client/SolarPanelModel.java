package com.gtohjs.client;

import com.gtohjs.GTOHJS;
import com.gtohjs.machine.solar.SolarLayout;
import com.gtohjs.machine.solar.SolarLayout.Part;
import com.gtohjs.machine.solar.SolarSnapshot;
import com.gtohjs.util.ModLog;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.FaceBakery;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.SectionPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.ForgeHooksClient;
import net.minecraftforge.client.event.ModelEvent;
import net.minecraftforge.client.model.BakedModelWrapper;
import net.minecraftforge.client.model.data.ModelData;
import net.minecraftforge.client.model.data.ModelProperty;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.level.ChunkEvent;
import net.minecraftforge.event.level.LevelEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import org.joml.Matrix4f;
import org.joml.Vector3f;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Mod.EventBusSubscriber(modid = GTOHJS.MOD_ID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.MOD)
public final class SolarPanelModel extends BakedModelWrapper<BakedModel> {
    private static final ModelProperty<Integer> POSE = new ModelProperty<>();
    // Render workers see either the whole old chunk or the whole new chunk.
    private static final Map<Long, Map<BlockPos, Integer>> CHUNKS = new ConcurrentHashMap<>();
    private final List<List<BakedQuad>> poses;

    private SolarPanelModel(BakedModel original, List<List<BakedQuad>> poses) {
        super(original);
        this.poses = poses;
    }

    @SubscribeEvent
    public static void setup(FMLClientSetupEvent event) {
        SolarSnapshot.receiveWith(SolarPanelModel::apply);
        MinecraftForge.EVENT_BUS.addListener(SolarPanelModel::unloadChunk);
        MinecraftForge.EVENT_BUS.addListener(SolarPanelModel::unloadLevel);
        MinecraftForge.EVENT_BUS.addListener(SolarPanelMotion::tick);
        MinecraftForge.EVENT_BUS.addListener(SolarPanelMotion::render);
    }

    private static void unloadLevel(LevelEvent.Unload event) {
        if (event.getLevel().isClientSide()) {
            CHUNKS.clear();
            SolarPanelMotion.clear();
        }
    }

    private static void unloadChunk(ChunkEvent.Unload event) {
        if (event.getLevel().isClientSide()) {
            long key = event.getChunk().getPos().toLong();
            if (CHUNKS.remove(key) != null) SolarPanelMotion.unload(key);
        }
    }

    private static void apply(SolarSnapshot update) {
        Minecraft client = Minecraft.getInstance();
        if (client.level == null || !client.level.dimension().location().equals(update.dimension())) return;
        var next = update.poses();
        var old = next.isEmpty() ? CHUNKS.remove(update.chunk()) : CHUNKS.put(update.chunk(), next);
        if (next.equals(old)) return;
        if (old != null) old.keySet().forEach(pos -> {
            if (!next.containsKey(pos)) SolarPanelMotion.stop(pos);
        });
        if (update.animate()) next.forEach((pos, index) -> {
            if (old == null || !index.equals(old.get(pos))) SolarPanelMotion.start(client.level, pos, index);
        });
        var sections = new HashSet<Integer>();
        if (old != null) old.keySet().forEach(pos -> sections.add(SectionPos.blockToSectionCoord(pos.getY())));
        next.keySet().forEach(pos -> sections.add(SectionPos.blockToSectionCoord(pos.getY())));
        for (int y : sections) {
            client.levelRenderer.setSectionDirty(ChunkPos.getX(update.chunk()), y, ChunkPos.getZ(update.chunk()));
        }
    }

    @SubscribeEvent
    public static void bake(ModelEvent.ModifyBakingResult event) {
        SolarPanelMotion.resetGeometry();
        var models = event.getModels();
        var variants = models.keySet().stream()
                .filter(id -> id instanceof ModelResourceLocation && id.getNamespace().equals("ad_astra")
                        && id.getPath().equals("solar_panel"))
                .map(ModelResourceLocation.class::cast)
                .filter(id -> id.getVariant().contains("facing="))
                .toList();
        var north = variants.stream().filter(id -> id.getVariant().equals("facing=north,lit=false,powered=false"))
                .findFirst().orElse(null);
        if (north == null) return;
        var source = models.get(north).getQuads(null, null, RandomSource.create(0), ModelData.EMPTY, null);
        var parts = new EnumMap<Part, List<BakedQuad>>(Part.class);
        for (Part part : Part.values()) parts.put(part, new ArrayList<>(6));
        for (var quad : source) {
            Part part = identify(quad.getVertices());
            if (part != null) parts.get(part).add(quad);
        }
        if (source.size() != 18 || parts.values().stream().anyMatch(quads -> quads.size() != 6)) {
            ModLog.warn("Unsupported Ad Astra solar panel geometry, retaining the resource pack model");
            return;
        }

        // All sixteen block variants share the same geometry. The inventory model stays untouched.
        parts.replaceAll((part, quads) -> List.copyOf(quads));
        SolarPanelMotion.setGeometry(Map.copyOf(parts));
        var baked = SolarLayout.PANELS.stream().map(panel -> transform(parts, panel.settled())).toList();
        variants.forEach(id -> models.put(id, new SolarPanelModel(models.get(id), baked)));
    }

    @Override
    public ModelData getModelData(BlockAndTintGetter world, BlockPos pos, BlockState state, ModelData data) {
        var original = originalModel.getModelData(world, pos, state, data);
        var chunk = CHUNKS.get(ChunkPos.asLong(pos));
        Integer pose = chunk == null ? null : chunk.get(pos);
        if (pose == null) return original;
        return original.derive().with(POSE, SolarPanelMotion.moving(pos) ? -1 : pose).build();
    }

    @Override
    public List<BakedQuad> getQuads(@Nullable BlockState state, @Nullable Direction side, RandomSource random,
                                    ModelData data, @Nullable RenderType layer) {
        Integer pose = data.get(POSE);
        if (pose == null) return originalModel.getQuads(state, side, random, data, layer);
        return side == null && pose >= 0 ? poses.get(pose) : List.of();
    }

    @Nullable
    private static Part identify(int[] data) {
        if (data.length != 32) return null;
        // The authored X tilt preserves the three distinct widths (16, 4 and 33 pixels).
        float halfWidth = Math.abs(Float.intBitsToFloat(data[0]) - 0.5f);
        for (int vertex = 0; vertex < 32; vertex += 8) {
            if (Math.abs(Float.intBitsToFloat(data[vertex]) - 0.5f) != halfWidth) return null;
        }
        if (halfWidth == 0.5f) return Part.BASE;
        if (halfWidth == 2f / 16) return Part.ROD;
        if (halfWidth == 16.5f / 16) return Part.PLATE;
        return null;
    }

    private static List<BakedQuad> transform(Map<Part, List<BakedQuad>> source, SolarLayout.Motion pose) {
        var result = new ArrayList<BakedQuad>(18);
        var point = new Vector3f();
        var matrix = new Matrix4f();
        for (var part : source.entrySet()) {
            pose.transform(part.getKey(), matrix);
            for (var quad : part.getValue()) {
                int[] vertices = quad.getVertices().clone();
                for (int v = 0; v < vertices.length; v += 8) {
                    point.set(Float.intBitsToFloat(vertices[v]), Float.intBitsToFloat(vertices[v + 1]),
                            Float.intBitsToFloat(vertices[v + 2])).sub(0.5f, 0.5f, 0.5f);
                    matrix.transformPosition(point).add(0.5f, 0.5f, 0.5f);
                    vertices[v] = Float.floatToRawIntBits(point.x);
                    vertices[v + 1] = Float.floatToRawIntBits(point.y);
                    vertices[v + 2] = Float.floatToRawIntBits(point.z);
                }
                Direction facing = FaceBakery.calculateFacing(vertices);
                ForgeHooksClient.fillNormal(vertices, facing, true);
                result.add(new BakedQuad(vertices, quad.getTintIndex(), facing, quad.getSprite(),
                        quad.isShade(), quad.hasAmbientOcclusion()));
            }
        }
        return List.copyOf(result);
    }
}
