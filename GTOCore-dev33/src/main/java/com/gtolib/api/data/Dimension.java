package com.gtolib.api.data;

import com.gtolib.GTOCore;
import com.gtolib.api.player.OrganTier;
import com.gtolib.utils.RLUtils;
import com.kyanite.deeperdarker.DeeperDarker;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectList;
import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import it.unimi.dsi.fastutil.objects.ObjectLists;
import it.unimi.dsi.fastutil.objects.Reference2ReferenceOpenHashMap;
import java.util.Objects;
import lombok.Generated;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

public final class Dimension {
    public static final double ㅤࣦࣵࣥ = 3.15;
    static final ObjectArrayList<Dimension> ㅤࣶࣵࣤ;
    private static final ObjectList<Dimension> ㅤࣲࣦࣵ = ObjectLists.unmodifiable(ㅤࣶࣵࣤ = new ObjectArrayList());
    static final Reference2ReferenceOpenHashMap<ResourceKey<Level>, Dimension> ㅤࣶࣾࣷ = new Reference2ReferenceOpenHashMap();
    static final Reference2ReferenceOpenHashMap<ResourceKey<Level>, Dimension> ㅤ࣬ࣻࣤ = new Reference2ReferenceOpenHashMap();
    static final Reference2ReferenceOpenHashMap<CelestialBody, Dimension> ㅤࣶࣻࣧ = new Reference2ReferenceOpenHashMap();
    public static final Dimension OVERWORLD = ㅤࣦࣵࣥ(0, Level.OVERWORLD.location())
        .ㅤࣦࣵࣥ("\u4e3b\u4e16\u754c", "Overworld")
        .ㅤࣦࣵࣥ(Galaxy.SOLAR, 3)
        .ㅤࣦࣵࣥ(293.15)
        .ㅤࣦࣵࣥ(9.807F, 16)
        .ㅤࣺ࣬ࣾ()
        .ㅤࣺ࣬ࣾ(32)
        .ㅤࣺ࣬ࣾ(RLUtils.ad("earth_orbit"))
        .ㅤࣺ࣬ࣾ("\u5730\u7403\u8f68\u9053", "Earth Orbit")
        .ㅤ࣮࣭ࣺ(RLUtils.ad("textures/environment/earth.png"))
        .ㅤࣦࣵࣥ(CelestialBody.ㅤࣱࣳࣥ)
        .ㅤ࣮࣭ࣺ();
    public static final Dimension ㅤ࣮࣭ࣺ = ㅤࣦࣵࣥ(1, RLUtils.ad("moon"))
        .ㅤࣦࣵࣥ("\u6708\u7403", "Moon")
        .ㅤࣦࣵࣥ(1)
        .ㅤࣦࣵࣥ(RLUtils.ad("moon_stone"))
        .ㅤࣦࣵࣥ(Galaxy.SOLAR, 3)
        .ㅤࣦࣵࣥ(100.0)
        .ㅤࣦࣵࣥ(390.0, 100.0)
        .ㅤࣦࣵࣥ(1.622F, 24)
        .ㅤࣺ࣬ࣾ(32)
        .ㅤࣦࣵࣥ(OrganTier.STANDARD)
        .ㅤࣦࣵࣥ(CelestialBody.ㅤࣥࣼࣷ)
        .ㅤ࣮࣭ࣺ();
    public static final Dimension ㅤࣦࣨࣻ = ㅤࣦࣵࣥ(2, RLUtils.ad("mars"))
        .ㅤࣦࣵࣥ("\u706b\u661f", "Mars")
        .ㅤࣦࣵࣥ(2)
        .ㅤࣦࣵࣥ(RLUtils.ad("mars_stone"))
        .ㅤࣦࣵࣥ(Galaxy.SOLAR, 4)
        .ㅤࣦࣵࣥ(210.0)
        .ㅤࣦࣵࣥ(210.0, 130.0)
        .ㅤࣦࣵࣥ(3.72076F, 12)
        .ㅤࣺ࣬ࣾ(24)
        .ㅤࣦࣵࣥ(OrganTier.STANDARD)
        .ㅤࣦࣵࣥ(CelestialBody.ㅤࣹࣳࣷ)
        .ㅤ࣮࣭ࣺ();
    public static final Dimension ㅤ࣯ࣴ࣪ = ㅤࣦࣵࣥ(3, RLUtils.ad("venus"))
        .ㅤࣦࣵࣥ("\u91d1\u661f", "Venus")
        .ㅤࣦࣵࣥ(3)
        .ㅤࣦࣵࣥ(RLUtils.ad("venus_stone"))
        .ㅤࣦࣵࣥ(Galaxy.SOLAR, 2)
        .ㅤࣦࣵࣥ(737.0)
        .ㅤࣦࣵࣥ(740.0, 730.0)
        .ㅤࣦࣵࣥ(8.87F, 8)
        .ㅤࣺ࣬ࣾ(48)
        .ㅤࣦࣵࣥ(OrganTier.REINFORCED)
        .ㅤࣦࣵࣥ(CelestialBody.ㅤࣲ࣯ࣣ)
        .ㅤ࣮࣭ࣺ();
    public static final Dimension ㅤࣱࣳࣥ = ㅤࣦࣵࣥ(4, RLUtils.ad("mercury"))
        .ㅤࣦࣵࣥ("\u6c34\u661f", "Mercury")
        .ㅤࣦࣵࣥ(4)
        .ㅤࣦࣵࣥ(RLUtils.ad("mercury_stone"))
        .ㅤࣦࣵࣥ(Galaxy.SOLAR, 1)
        .ㅤࣦࣵࣥ(440.0)
        .ㅤࣦࣵࣥ(700.0, 100.0)
        .ㅤࣦࣵࣥ(3.7F, 64)
        .ㅤࣺ࣬ࣾ(72)
        .ㅤࣦࣵࣥ(OrganTier.REINFORCED)
        .ㅤࣦࣵࣥ(CelestialBody.ㅤࣲࣦࣻ)
        .ㅤ࣮࣭ࣺ();
    public static final Dimension ㅤࣥࣼࣷ = ㅤࣦࣵࣥ(5, GTOCore.id("ceres"))
        .ㅤࣦࣵࣥ("\u8c37\u795e\u661f", "Ceres")
        .ㅤࣦࣵࣥ(4)
        .ㅤࣦࣵࣥ(GTOCore.id("ceres_stone"))
        .ㅤࣦࣵࣥ(Galaxy.SOLAR, 5)
        .ㅤࣦࣵࣥ(168.0)
        .ㅤࣦࣵࣥ(180.0, 150.0)
        .ㅤࣦࣵࣥ(3.528F, 8)
        .ㅤࣺ࣬ࣾ(16)
        .ㅤࣦࣵࣥ(OrganTier.REINFORCED)
        .ㅤࣦࣵࣥ(CelestialBody.ㅤ࣭ࣤࣳ)
        .ㅤ࣮࣭ࣺ();
    public static final Dimension ㅤࣹࣳࣷ = ㅤࣦࣵࣥ(6, GTOCore.id("io"))
        .ㅤࣦࣵࣥ("\u6728\u536b\u4e00", "Io")
        .ㅤࣦࣵࣥ(5)
        .ㅤࣦࣵࣥ(GTOCore.id("io_stone"))
        .ㅤࣦࣵࣥ(Galaxy.SOLAR, 6)
        .ㅤࣦࣵࣥ(130.0)
        .ㅤࣦࣵࣥ(4.704F, 14)
        .ㅤࣺ࣬ࣾ(24)
        .ㅤࣦࣵࣥ(OrganTier.TACTICAL)
        .ㅤࣦࣵࣥ(CelestialBody.ㅤ࣭ࣩࣶ)
        .ㅤ࣮࣭ࣺ();
    public static final Dimension ㅤࣲ࣯ࣣ = ㅤࣦࣵࣥ(7, GTOCore.id("ganymede"))
        .ㅤࣦࣵࣥ("\u6728\u536b\u4e09", "Ganymede")
        .ㅤࣦࣵࣥ(5)
        .ㅤࣦࣵࣥ(GTOCore.id("ganymede_stone"))
        .ㅤࣦࣵࣥ(Galaxy.SOLAR, 6)
        .ㅤࣦࣵࣥ(110.0)
        .ㅤࣦࣵࣥ(4.214F, 12)
        .ㅤࣺ࣬ࣾ(24)
        .ㅤࣦࣵࣥ(OrganTier.TACTICAL)
        .ㅤࣦࣵࣥ(CelestialBody.ㅤࣹࣦ࣪)
        .ㅤ࣮࣭ࣺ();
    public static final Dimension ㅤࣲࣦࣻ = ㅤࣦࣵࣥ(8, GTOCore.id("enceladus"))
        .ㅤࣦࣵࣥ("\u571f\u536b\u4e8c", "Enceladus")
        .ㅤࣦࣵࣥ(6)
        .ㅤࣦࣵࣥ(GTOCore.id("enceladus_stone"))
        .ㅤࣦࣵࣥ(Galaxy.SOLAR, 7)
        .ㅤࣦࣵࣥ(75.0)
        .ㅤࣦࣵࣥ(4.214F, 11)
        .ㅤࣺ࣬ࣾ(22)
        .ㅤࣦࣵࣥ(OrganTier.TACTICAL)
        .ㅤࣦࣵࣥ(CelestialBody.ㅤࣩࣴࣻ)
        .ㅤ࣮࣭ࣺ();
    public static final Dimension ㅤ࣭ࣤࣳ = ㅤࣦࣵࣥ(9, GTOCore.id("titan"))
        .ㅤࣦࣵࣥ("\u571f\u536b\u516d", "Titan")
        .ㅤࣦࣵࣥ(6)
        .ㅤࣦࣵࣥ(GTOCore.id("titan_stone"))
        .ㅤࣦࣵࣥ(Galaxy.SOLAR, 7)
        .ㅤࣦࣵࣥ(94.0)
        .ㅤࣦࣵࣥ(4.116F, 6)
        .ㅤࣺ࣬ࣾ(14)
        .ㅤࣦࣵࣥ(OrganTier.TACTICAL)
        .ㅤࣦࣵࣥ(CelestialBody.ㅤ࣮ࣽࣨ)
        .ㅤ࣮࣭ࣺ();
    public static final Dimension ㅤࣰࣥࣳ = ㅤࣦࣵࣥ(10, GTOCore.id("saturn_ring"))
        .ㅤࣦࣵࣥ("\u571f\u661f\u73af", "Saturn Ring")
        .ㅤࣦࣵࣥ(6)
        .ㅤࣦࣵࣥ(GTOCore.id("saturn_ring_stone"))
        .ㅤࣦࣵࣥ(Galaxy.SOLAR, 7)
        .ㅤࣦࣵࣥ(70.0)
        .ㅤࣦࣵࣥ(0.0F, 22)
        .ㅤ࣮࣭ࣺ(GTOCore.id("textures/environment/saturn.png"))
        .ㅤࣦࣵࣥ(OrganTier.TACTICAL)
        .ㅤࣦࣵࣥ(CelestialBody.ㅤࣲࣶࣥ)
        .ㅤ࣮࣭ࣺ();
    public static final Dimension ㅤ࣭ࣩࣶ = ㅤࣦࣵࣥ(11, GTOCore.id("pluto"))
        .ㅤࣦࣵࣥ("\u51a5\u738b\u661f", "Pluto")
        .ㅤࣦࣵࣥ(6)
        .ㅤࣦࣵࣥ(GTOCore.id("pluto_stone"))
        .ㅤࣦࣵࣥ(Galaxy.SOLAR, 8)
        .ㅤࣦࣵࣥ(44.0)
        .ㅤࣦࣵࣥ(3.724F, 7)
        .ㅤࣺ࣬ࣾ(14)
        .ㅤࣦࣵࣥ(OrganTier.TACTICAL)
        .ㅤࣦࣵࣥ(CelestialBody.ㅤࣹ࣪ࣵ)
        .ㅤ࣮࣭ࣺ();
    public static final Dimension ㅤࣹࣦ࣪ = ㅤࣦࣵࣥ(12, RLUtils.ad("glacio"))
        .ㅤࣦࣵࣥ("\u971c\u539f\u661f", "Glacio")
        .ㅤࣦࣵࣥ(7)
        .ㅤࣦࣵࣥ(RLUtils.ad("glacio_stone"))
        .ㅤࣦࣵࣥ(Galaxy.ㅤ࣮࣭ࣺ, 1)
        .ㅤࣦࣵࣥ(200.0)
        .ㅤࣦࣵࣥ(3.721F, 14)
        .ㅤࣺ࣬ࣾ()
        .ㅤࣺ࣬ࣾ(32)
        .ㅤࣦࣵࣥ(CelestialBody.ㅤ࣫ࣼࣴ)
        .ㅤ࣮࣭ࣺ();
    public static final Dimension ㅤࣲࣶࣥ = ㅤࣦࣵࣥ(13, GTOCore.id("barnarda_c"))
        .ㅤࣦࣵࣥ("\u5df4\u7eb3\u5fb7C", "Barnarda C")
        .ㅤࣦࣵࣥ(8)
        .ㅤࣦࣵࣥ(GTOCore.id("barnarda_c_log"))
        .ㅤࣦࣵࣥ(Galaxy.ㅤࣦࣨࣻ, 1)
        .ㅤࣦࣵࣥ(300.0)
        .ㅤࣦࣵࣥ(8.722F, 48)
        .ㅤࣺ࣬ࣾ()
        .ㅤࣺ࣬ࣾ(96)
        .ㅤࣦࣵࣥ(OrganTier.PROTOTYPE)
        .ㅤࣦࣵࣥ(CelestialBody.ㅤࣱࣾࣧ)
        .ㅤ࣮࣭ࣺ();
    public static final Dimension SOLAR_SURFACE = ㅤࣦࣵࣥ(22, GTOCore.id("solar_surface"))
        .ㅤࣦࣵࣥ("\u592a\u9633\u8868\u9762", "Solar Surface")
        .ㅤࣦࣵࣥ(8)
        .ㅤࣦࣵࣥ(GTOCore.id("solar_surface_stone"))
        .ㅤࣦࣵࣥ(Galaxy.SOLAR, 1)
        .ㅤࣦࣵࣥ(5778.0)
        .ㅤࣦࣵࣥ(108.722F, 1000)
        .ㅤࣺ࣬ࣾ(500)
        .ㅤࣦࣵࣥ(10.0F, 6273.15)
        .ㅤ࣮࣭ࣺ(RLUtils.ad("textures/environment/sun.png"))
        .ㅤࣦࣵࣥ(OrganTier.PROTOTYPE)
        .ㅤࣦࣵࣥ(CelestialBody.ㅤࣰࣶࣷ)
        .ㅤ࣮࣭ࣺ();
    public static final Dimension OTHERSIDE = ㅤࣦࣵࣥ(14, DeeperDarker.rl("otherside"))
        .ㅤࣦࣵࣥ("\u5e7d\u51a5", "Otherside")
        .ㅤ࣮࣭ࣺ(RLUtils.mc("textures/block/deepslate.png"))
        .ㅤࣦࣵࣥ(9)
        .ㅤࣦࣵࣥ(DeeperDarker.rl("sculk_stone"))
        .ㅤࣦࣵࣥ(28.0)
        .ㅤࣦࣵࣥ(10.0F, 1)
        .ㅤ࣮࣭ࣺ();
    public static final Dimension ALFHEIM = ㅤࣦࣵࣥ(15, RLUtils.parse("mythicbotany:alfheim"))
        .ㅤࣦࣵࣥ("\u4e9a\u5c14\u592b\u6d77\u59c6", "Alfheim")
        .ㅤ࣮࣭ࣺ(RLUtils.mc("textures/block/moss_block.png"))
        .ㅤࣦࣵࣥ(RLUtils.ㅤ࣭ࣩࣶ("alfsteel_block"))
        .ㅤࣦࣵࣥ(295.0)
        .ㅤ࣮࣭ࣺ();
    public static final Dimension THE_NETHER = ㅤࣦࣵࣥ(16, Level.NETHER.location())
        .ㅤࣦࣵࣥ("\u4e0b\u754c", "The Nether")
        .ㅤ࣮࣭ࣺ(RLUtils.mc("textures/block/netherrack.png"))
        .ㅤࣦࣵࣥ(400.0)
        .ㅤࣦࣵࣥ(10.0F, 1)
        .ㅤ࣮࣭ࣺ();
    public static final Dimension ㅤࣱࣾࣧ = ㅤࣦࣵࣥ(17, Level.END.location())
        .ㅤࣦࣵࣥ("\u672b\u5730", "The End")
        .ㅤ࣮࣭ࣺ(RLUtils.mc("textures/block/end_stone.png"))
        .ㅤࣦࣵࣥ(50.0)
        .ㅤࣦࣵࣥ(4.5F, 5)
        .ㅤ࣮࣭ࣺ();
    public static final Dimension ㅤࣰࣶࣷ = ㅤࣦࣵࣥ(18, GTOCore.id("ancient_world"))
        .ㅤࣦࣵࣥ("\u8fdc\u53e4\u4e16\u754c", "Ancient World")
        .ㅤ࣮࣭ࣺ(RLUtils.mc("textures/block/mossy_stone_bricks.png"))
        .ㅤࣦࣵࣥ(GTOCore.id("reactor_core"))
        .ㅤࣦࣵࣥ(310.0)
        .ㅤ࣮࣭ࣺ();
    public static final Dimension ㅤࣩ࣭ࣨ = ㅤࣦࣵࣥ(19, GTOCore.id("flat"))
        .ㅤࣦࣵࣥ("\u8d85\u5e73\u5766", "Superflat")
        .ㅤ࣮࣭ࣺ(RLUtils.mc("textures/block/crying_obsidian.png"))
        .ㅤࣦࣵࣥ(RLUtils.mc("crying_obsidian"))
        .ㅤࣦࣵࣥ(293.15)
        .ㅤࣦࣵࣥ()
        .ㅤ࣮࣭ࣺ();
    public static final Dimension ㅤ࣬ࣾࣨ = ㅤࣦࣵࣥ(20, GTOCore.id("void"))
        .ㅤࣦࣵࣥ("\u865a\u7a7a", "Void")
        .ㅤ࣮࣭ࣺ(RLUtils.mc("textures/block/obsidian.png"))
        .ㅤࣦࣵࣥ(RLUtils.mc("obsidian"))
        .ㅤࣦࣵࣥ(293.15)
        .ㅤࣦࣵࣥ()
        .ㅤ࣮࣭ࣺ();
    public static final Dimension ㅤࣲ࣮ࣤ = ㅤࣦࣵࣥ(21, GTOCore.id("create"))
        .ㅤࣦࣵࣥ("\u521b\u9020", "Create")
        .ㅤ࣮࣭ࣺ(RLUtils.mc("textures/block/bedrock.png"))
        .ㅤࣦࣵࣥ(10)
        .ㅤࣦࣵࣥ(RLUtils.mc("obsidian"))
        .ㅤࣦࣵࣥ(3.0)
        .ㅤࣦࣵࣥ()
        .ㅤ࣮࣭ࣺ();
    final int ㅤࣳࣥࣸ;
    final ResourceKey<Level> ㅤࣺ࣪ࣼ;
    private final String ㅤࣶࣹࣳ;
    private final String ㅤ࣯࣫ࣼ;
    private final String ㅤࣣࣻ࣬;
    private final int ㅤࣩࣨࣴ;
    private final Galaxy ㅤ࣮࣮ࣷ;
    private final int ㅤࣲࣹ࣬;
    @Nullable
    private final ResourceLocation ㅤࣾࣼࣼ;
    private final double ㅤ࣮ࣩࣳ;
    private final double ㅤࣥࣨࣻ;
    private final double ㅤ࣯ࣸࣨ;
    @Nullable
    private final Dimension.ㅤ࣯ࣩࣥ ㅤࣼࣨࣽ;
    private final boolean ㅤࣣࣸࣴ;
    @Nullable
    final ResourceKey<Level> ㅤࣦࣻࣧ;
    private final float ㅤࣲ࣮࣭;
    private final double ㅤࣧࣼࣤ;
    private final String ㅤࣰࣹࣳ;
    private final String ㅤࣲࣺ࣬;
    private final ResourceLocation ㅤࣰࣱࣽ;
    @Nullable
    private final OrganTier ㅤ࣪ࣴ࣪;
    @Nullable
    final CelestialBody ㅤࣲࣵࣴ;

    Dimension(Dimension.ㅤࣩࣸࣻ var1) {
        ResourceLocation var2 = var1.ㅤࣺ࣬ࣾ;
        this.ㅤࣳࣥࣸ = var1.ㅤࣦࣵࣥ;
        this.ㅤࣺ࣪ࣼ = ResourceKey.create(Registries.DIMENSION, var2);
        this.ㅤࣶࣹࣳ = Objects.requireNonNull(var1.ㅤ࣮࣭ࣺ, var2.toString());
        this.ㅤ࣯࣫ࣼ = Objects.requireNonNull(var1.ㅤࣦࣨࣻ, var2.toString());
        this.ㅤࣣࣻ࣬ = "gtocore.dimension." + var2.getPath();
        this.ㅤࣩࣨࣴ = var1.ㅤࣥࣼࣷ;
        this.ㅤ࣮࣮ࣷ = var1.ㅤࣹࣳࣷ;
        this.ㅤࣲࣹ࣬ = var1.ㅤࣲ࣯ࣣ;
        this.ㅤࣾࣼࣼ = var1.ㅤࣲࣦࣻ;
        if (Double.isNaN(var1.ㅤ࣭ࣤࣳ)) {
            throw new IllegalStateException("Missing temperature for dimension " + var2);
        }

        this.ㅤ࣮ࣩࣳ = var1.ㅤ࣭ࣤࣳ;
        this.ㅤࣥࣨࣻ = Double.isNaN(var1.ㅤࣰࣥࣳ) ? var1.ㅤ࣭ࣤࣳ : var1.ㅤࣰࣥࣳ;
        this.ㅤ࣯ࣸࣨ = Double.isNaN(var1.ㅤ࣭ࣩࣶ) ? var1.ㅤ࣭ࣤࣳ : var1.ㅤ࣭ࣩࣶ;
        this.ㅤࣣࣸࣴ = var1.ㅤࣩࣴࣻ;
        if (var1.ㅤ࣮ࣽࣨ) {
            this.ㅤࣼࣨࣽ = new Dimension.ㅤ࣯ࣩࣥ(var1.ㅤࣹ࣪ࣵ, var1.ㅤ࣫ࣼࣴ, var1.ㅤࣱࣾࣧ, var1.ㅤࣰࣶࣷ);
        } else {
            if (var1.ㅤࣹ࣪ࣵ || var1.ㅤࣰࣶࣷ > 0) {
                throw new IllegalStateException("Oxygen or orbit requires planet() for dimension " + var2);
            }

            this.ㅤࣼࣨࣽ = null;
        }

        if (this.ㅤࣦࣨࣻ()) {
            this.ㅤࣦࣻࣧ = ResourceKey.create(
                Registries.DIMENSION, var1.ㅤࣩ࣭ࣨ != null ? var1.ㅤࣩ࣭ࣨ : RLUtils.fromNamespaceAndPath(var2.getNamespace(), var2.getPath() + "_orbit")
            );
        } else {
            this.ㅤࣦࣻࣧ = null;
        }

        this.ㅤࣲ࣮࣭ = var1.ㅤࣹࣦ࣪;
        this.ㅤࣧࣼࣤ = var1.ㅤࣲࣶࣥ;
        this.ㅤࣰࣹࣳ = var1.ㅤ࣯ࣴ࣪ != null ? var1.ㅤ࣯ࣴ࣪ : this.ㅤࣶࣹࣳ + "\u8f68\u9053";
        this.ㅤࣲࣺ࣬ = var1.ㅤࣱࣳࣥ != null ? var1.ㅤࣱࣳࣥ : this.ㅤ࣯࣫ࣼ + " Orbit";
        this.ㅤࣰࣱࣽ = var1.ㅤ࣬ࣾࣨ != null ? var1.ㅤ࣬ࣾࣨ : RLUtils.fromNamespaceAndPath(var2.getNamespace(), "textures/environment/" + var2.getPath() + ".png");
        this.ㅤ࣪ࣴ࣪ = var1.ㅤࣲ࣮ࣤ;
        this.ㅤࣲࣵࣴ = var1.ㅤࣶࣵࣤ;
    }

    public static Dimension.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(int var0, ResourceLocation var1) {
        return new Dimension.ㅤࣩࣸࣻ(var0, var1);
    }

    public static ObjectList<Dimension> all() {
        return ㅤࣲࣦࣵ;
    }

    @Nullable
    public static Dimension get(ResourceKey<Level> var0) {
        return (Dimension)ㅤࣶࣾࣷ.get(var0);
    }

    @Nullable
    public static Dimension get(CelestialBody var0) {
        return (Dimension)ㅤࣶࣻࣧ.get(var0);
    }

    @Nullable
    public static Dimension getIncludingOrbits(ResourceKey<Level> var0) {
        return (Dimension)ㅤ࣬ࣻࣤ.get(var0);
    }

    public static Dimension from(Level var0) {
        return ㅤ࣮࣭ࣺ(var0.dimension());
    }

    public static Dimension ㅤ࣮࣭ࣺ(ResourceKey<Level> var0) {
        Dimension var1;
        if ((var1 = (Dimension)ㅤࣶࣾࣷ.get(var0)) == null) {
            GTOCore.LOGGER.warn("Dimension {} is not registered in GTOCore", var0);
        }

        return var1;
    }

    public ResourceLocation getLocation() {
        return this.ㅤࣺ࣪ࣼ.location();
    }

    public boolean ㅤ࣮࣭ࣺ() {
        return this.ㅤࣣࣸࣴ;
    }

    public boolean ㅤࣦࣨࣻ() {
        return this.ㅤ࣮࣮ࣷ != Galaxy.NONE;
    }

    public boolean ㅤ࣯ࣴ࣪() {
        return this.ㅤࣥࣨࣻ != this.ㅤ࣯ࣸࣨ;
    }

    public boolean hasOrbitDimension() {
        return this.ㅤࣦࣻࣧ != null && this.ㅤࣼࣨࣽ != null && this.ㅤࣼࣨࣽ.orbitSolarPower() > 0;
    }

    @Override
    public String toString() {
        return this.ㅤࣺ࣪ࣼ.location().toString();
    }

    @Generated
    public int ㅤࣥࣼࣷ() {
        return this.ㅤࣳࣥࣸ;
    }

    @Generated
    public ResourceKey<Level> ㅤࣹࣳࣷ() {
        return this.ㅤࣺ࣪ࣼ;
    }

    @Generated
    public String getCn() {
        return this.ㅤࣶࣹࣳ;
    }

    @Generated
    public String getEn() {
        return this.ㅤ࣯࣫ࣼ;
    }

    @Generated
    public String ㅤ࣭ࣤࣳ() {
        return this.ㅤࣣࣻ࣬;
    }

    @Generated
    public int getTier() {
        return this.ㅤࣩࣨࣴ;
    }

    @Generated
    public Galaxy getGalaxy() {
        return this.ㅤ࣮࣮ࣷ;
    }

    @Generated
    public int ㅤࣹࣦ࣪() {
        return this.ㅤࣲࣹ࣬;
    }

    @Nullable
    @Generated
    public ResourceLocation ㅤࣲࣶࣥ() {
        return this.ㅤࣾࣼࣼ;
    }

    @Generated
    public double ㅤࣩࣴࣻ() {
        return this.ㅤ࣮ࣩࣳ;
    }

    @Generated
    public double ㅤ࣮ࣽࣨ() {
        return this.ㅤࣥࣨࣻ;
    }

    @Generated
    public double ㅤࣹ࣪ࣵ() {
        return this.ㅤ࣯ࣸࣨ;
    }

    @Nullable
    @Generated
    public Dimension.ㅤ࣯ࣩࣥ ㅤ࣫ࣼࣴ() {
        return this.ㅤࣼࣨࣽ;
    }

    @Nullable
    @Generated
    public ResourceKey<Level> getOrbit() {
        return this.ㅤࣦࣻࣧ;
    }

    @Generated
    public float ㅤࣰࣶࣷ() {
        return this.ㅤࣲ࣮࣭;
    }

    @Generated
    public double ㅤࣩ࣭ࣨ() {
        return this.ㅤࣧࣼࣤ;
    }

    @Generated
    public String ㅤ࣬ࣾࣨ() {
        return this.ㅤࣰࣹࣳ;
    }

    @Generated
    public String ㅤࣲ࣮ࣤ() {
        return this.ㅤࣲࣺ࣬;
    }

    @Generated
    public ResourceLocation getIcon() {
        return this.ㅤࣰࣱࣽ;
    }

    @Nullable
    @Generated
    public OrganTier ㅤࣲࣦࣵ() {
        return this.ㅤ࣪ࣴ࣪;
    }

    @Nullable
    @Generated
    public CelestialBody getBody() {
        return this.ㅤࣲࣵࣴ;
    }

    public record ㅤ࣯ࣩࣥ(boolean oxygen, float gravity, int solarPower, int orbitSolarPower) {
        public ㅤ࣯ࣩࣥ(boolean oxygen, float gravity, int solarPower, int orbitSolarPower) {
            this.oxygen = oxygen;
            this.gravity = gravity;
            this.solarPower = solarPower;
            this.orbitSolarPower = orbitSolarPower;
        }
    }

    public static final class ㅤࣩࣸࣻ {
        final int ㅤࣦࣵࣥ;
        final ResourceLocation ㅤࣺ࣬ࣾ;
        String ㅤ࣮࣭ࣺ;
        String ㅤࣦࣨࣻ;
        String ㅤ࣯ࣴ࣪;
        String ㅤࣱࣳࣥ;
        int ㅤࣥࣼࣷ;
        Galaxy ㅤࣹࣳࣷ = Galaxy.NONE;
        int ㅤࣲ࣯ࣣ;
        ResourceLocation ㅤࣲࣦࣻ;
        double ㅤ࣭ࣤࣳ = 0.0 / 0.0;
        double ㅤࣰࣥࣳ = 0.0 / 0.0;
        double ㅤ࣭ࣩࣶ = 0.0 / 0.0;
        float ㅤࣹࣦ࣪;
        double ㅤࣲࣶࣥ = 3.15;
        boolean ㅤࣩࣴࣻ = true;
        boolean ㅤ࣮ࣽࣨ;
        boolean ㅤࣹ࣪ࣵ;
        float ㅤ࣫ࣼࣴ;
        int ㅤࣱࣾࣧ;
        int ㅤࣰࣶࣷ;
        ResourceLocation ㅤࣩ࣭ࣨ;
        ResourceLocation ㅤ࣬ࣾࣨ;
        OrganTier ㅤࣲ࣮ࣤ;
        CelestialBody ㅤࣶࣵࣤ;

        ㅤࣩࣸࣻ(int var1, ResourceLocation var2) {
            this.ㅤࣦࣵࣥ = var1;
            this.ㅤࣺ࣬ࣾ = var2;
        }

        public Dimension.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(String var1, String var2) {
            this.ㅤ࣮࣭ࣺ = var1;
            this.ㅤࣦࣨࣻ = var2;
            return this;
        }

        public Dimension.ㅤࣩࣸࣻ ㅤࣺ࣬ࣾ(String var1, String var2) {
            this.ㅤ࣯ࣴ࣪ = var1;
            this.ㅤࣱࣳࣥ = var2;
            return this;
        }

        public Dimension.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(int var1) {
            this.ㅤࣥࣼࣷ = var1;
            return this;
        }

        public Dimension.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(Galaxy var1, int var2) {
            this.ㅤࣹࣳࣷ = var1;
            this.ㅤࣲ࣯ࣣ = var2;
            return this;
        }

        public Dimension.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(ResourceLocation var1) {
            this.ㅤࣲࣦࣻ = var1;
            return this;
        }

        public Dimension.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(double var1) {
            this.ㅤ࣭ࣤࣳ = var1;
            return this;
        }

        public Dimension.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(double var1, double var3) {
            this.ㅤࣰࣥࣳ = var1;
            this.ㅤ࣭ࣩࣶ = var3;
            return this;
        }

        public Dimension.ㅤࣩࣸࣻ ㅤࣦࣵࣥ() {
            this.ㅤࣩࣴࣻ = false;
            return this;
        }

        public Dimension.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(float var1, int var2) {
            this.ㅤ࣮ࣽࣨ = true;
            this.ㅤ࣫ࣼࣴ = var1;
            this.ㅤࣱࣾࣧ = var2;
            return this;
        }

        public Dimension.ㅤࣩࣸࣻ ㅤࣺ࣬ࣾ() {
            this.ㅤࣹ࣪ࣵ = true;
            return this;
        }

        public Dimension.ㅤࣩࣸࣻ ㅤࣺ࣬ࣾ(int var1) {
            this.ㅤࣰࣶࣷ = var1;
            return this;
        }

        public Dimension.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(float var1, double var2) {
            this.ㅤࣹࣦ࣪ = var1;
            this.ㅤࣲࣶࣥ = var2;
            return this;
        }

        public Dimension.ㅤࣩࣸࣻ ㅤࣺ࣬ࣾ(ResourceLocation var1) {
            this.ㅤࣩ࣭ࣨ = var1;
            return this;
        }

        public Dimension.ㅤࣩࣸࣻ ㅤ࣮࣭ࣺ(ResourceLocation var1) {
            this.ㅤ࣬ࣾࣨ = var1;
            return this;
        }

        public Dimension.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(OrganTier var1) {
            this.ㅤࣲ࣮ࣤ = var1;
            return this;
        }

        public Dimension.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(CelestialBody var1) {
            this.ㅤࣶࣵࣤ = var1;
            return this;
        }

        public Dimension ㅤ࣮࣭ࣺ() {
            ObjectListIterator var1 = Dimension.ㅤࣶࣵࣤ.iterator();

            while (var1.hasNext()) {
                if (((Dimension)var1.next()).ㅤࣳࣥࣸ == this.ㅤࣦࣵࣥ) {
                    throw new IllegalStateException("Duplicate dimension id " + this.ㅤࣦࣵࣥ);
                }
            }

            Dimension var3 = new Dimension(this);
            if (Dimension.ㅤࣶࣾࣷ.putIfAbsent(var3.ㅤࣺ࣪ࣼ, var3) != null) {
                throw new IllegalStateException("Duplicate dimension " + this.ㅤࣺ࣬ࣾ);
            }

            Dimension.ㅤࣶࣵࣤ.add(var3);
            Dimension.ㅤ࣬ࣻࣤ.put(var3.ㅤࣺ࣪ࣼ, var3);
            if (var3.ㅤࣦࣻࣧ != null) {
                Dimension.ㅤ࣬ࣻࣤ.put(var3.ㅤࣦࣻࣧ, var3);
            }

            if (var3.ㅤࣲࣵࣴ != null && Dimension.ㅤࣶࣻࣧ.putIfAbsent(var3.ㅤࣲࣵࣴ, var3) != null) {
                throw new IllegalStateException("Duplicate body " + var3.ㅤࣲࣵࣴ);
            } else {
                return var3;
            }
        }
    }
}
