package com.gtolib.monitor.sources;

import com.gtocore.common.data.GTOOrganItems;
import com.gtocore.common.wireless.energy.map.GridFormat;
import com.gtolib.GTOCore;
import com.gtolib.ㅤࣰࣤࣻ;
import com.gtolib.ㅤࣩ࣯ࣴ;
import com.gtolib.ㅤ࣬ࣷࣾ;
import com.gtolib.ㅤࣷࣷࣧ;
import com.gtolib.ㅤࣩࣼࣨ;
import com.gtolib.monitor.HudPanels;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import net.minecraft.Util;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.stats.Stats;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biome.ClimateSettings;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.storage.LevelData;
import net.minecraft.world.level.storage.ServerLevelData;
import org.jetbrains.annotations.Nullable;

public final class MonitorInfoSources {
    private static final int ㅤ࣮࣭ࣺ = 365;
    private static final int ㅤࣦࣨࣻ = 24000;
    public static final Component[] ㅤ࣯ࣴ࣪ = new Component[]{
        Component.translatable("gtocore.monitor.value.moon.0"),
        Component.translatable("gtocore.monitor.value.moon.1"),
        Component.translatable("gtocore.monitor.value.moon.2"),
        Component.translatable("gtocore.monitor.value.moon.3"),
        Component.translatable("gtocore.monitor.value.moon.4"),
        Component.translatable("gtocore.monitor.value.moon.5"),
        Component.translatable("gtocore.monitor.value.moon.6"),
        Component.translatable("gtocore.monitor.value.moon.7")
    };
    public static final Component ㅤࣱࣳࣥ = Component.translatable("gtocore.monitor.value.daytime");
    public static final Component ㅤࣥࣼࣷ = Component.translatable("gtocore.monitor.value.night");
    private static final Component ㅤࣹࣳࣷ = Component.translatable("gtocore.monitor.value.weather.clear");
    public static final Component ㅤࣲ࣯ࣣ = Component.translatable("gtocore.monitor.value.weather.rain");
    private static final Component ㅤࣲࣦࣻ = Component.translatable("gtocore.monitor.value.weather.thunder");
    private static final Component ㅤ࣭ࣤࣳ = Component.translatable("gtocore.monitor.value.weather.none");
    private static final Component ㅤࣰࣥࣳ = Component.translatable("gtocore.monitor.value.facing.north");
    private static final Component ㅤ࣭ࣩࣶ = Component.translatable("gtocore.monitor.value.facing.south");
    private static final Component ㅤࣹࣦ࣪ = Component.translatable("gtocore.monitor.value.facing.west");
    public static final Component ㅤࣲࣶࣥ = Component.translatable("gtocore.monitor.value.facing.east");
    public static final Component ㅤࣩࣴࣻ = Component.translatable("gtocore.monitor.value.player_offline");
    private static final Component ㅤ࣮ࣽࣨ = Component.literal("X");
    private static final Component ㅤࣹ࣪ࣵ = Component.literal("Y");
    private static final Component ㅤ࣫ࣼࣴ = Component.literal("Z");
    public static final ㅤࣰࣤࣻ<?> ㅤࣦࣵࣥ = ㅤࣩࣼࣨ.ㅤࣦࣵࣥ(
        new ㅤࣰࣤࣻ.ㅤ࣮ࣤ࣪() {
            private final List<ㅤࣰࣤࣻ.ㅤࣩࣸࣻ> ㅤࣦࣵࣥ = List.of(
                MonitorInfoSources.ㅤࣦࣵࣥ("world.date", "gtocore.monitor.channel.world.date", "gtocore.monitor.channel.world.date.desc", 100),
                MonitorInfoSources.ㅤࣦࣵࣥ("world.time", "gtocore.monitor.channel.world.time", "gtocore.monitor.channel.world.time.desc", 20),
                MonitorInfoSources.ㅤࣦࣵࣥ("world.moon", "gtocore.monitor.channel.world.moon", "gtocore.monitor.channel.world.moon.desc", 200),
                MonitorInfoSources.ㅤࣦࣵࣥ("world.weather", "gtocore.monitor.channel.world.weather", "gtocore.monitor.channel.world.weather.desc", 40),
                MonitorInfoSources.ㅤࣦࣵࣥ("world.dimension", "gtocore.monitor.channel.world.dimension", "gtocore.monitor.channel.world.dimension.desc", 40),
                MonitorInfoSources.ㅤࣦࣵࣥ("world.entities", "gtocore.monitor.channel.world.entities", "gtocore.monitor.channel.world.entities.desc", 40)
            );

            @Override
            public ResourceLocation ㅤࣦࣵࣥ() {
                return GTOCore.id("world_info");
            }

            @Override
            public String ㅤࣺ࣬ࣾ() {
                return "gtocore.monitor.source.world_info";
            }

            @Override
            public int ㅤ࣮࣭ࣺ() {
                return -870848;
            }

            @Override
            public boolean ㅤࣥࣼࣷ() {
                return true;
            }

            @Override
            public List<ㅤࣰࣤࣻ.ㅤࣩࣸࣻ> ㅤ࣯ࣴ࣪() {
                return this.ㅤࣦࣵࣥ;
            }

            @Nullable
            @Override
            public ㅤ࣬ࣷࣾ ㅤࣦࣵࣥ(ㅤࣰࣤࣻ.ㅤࣩࣸࣻ var1) {
                switch (var1.id()) {
                    case "world.date":
                        return MonitorInfoSources.ㅤࣦࣵࣥ(Component.translatable("gtocore.monitor.value.date", new Object[]{2, 208}));
                    case "world.time":
                        return MonitorInfoSources.ㅤࣦࣵࣥ(Component.translatable("gtocore.monitor.value.clock", new Object[]{"08:36", MonitorInfoSources.ㅤࣱࣳࣥ}));
                    case "world.moon":
                        return MonitorInfoSources.ㅤࣦࣵࣥ(MonitorInfoSources.ㅤ࣯ࣴ࣪[0]);
                    case "world.weather":
                        return MonitorInfoSources.ㅤࣦࣵࣥ(MonitorInfoSources.ㅤࣦࣵࣥ(MonitorInfoSources.ㅤࣲ࣯ࣣ, "gtocore.monitor.label.weather.remaining", 5));
                    case "world.dimension":
                        return MonitorInfoSources.ㅤࣦࣵࣥ(MonitorInfoSources.ㅤࣦࣵࣥ(Level.OVERWORLD, 625));
                    case "world.entities":
                        return MonitorInfoSources.ㅤࣦࣵࣥ(ㅤࣩ࣯ࣴ.ㅤࣦࣵࣥ("gtocore.monitor.label.loaded_entities", 131));
                    default:
                        return null;
                }
            }

            @Nullable
            @Override
            public ㅤ࣬ࣷࣾ ㅤࣦࣵࣥ(ㅤࣰࣤࣻ.ㅤ࣯ࣩࣥ var1, ㅤࣰࣤࣻ.ㅤࣩࣸࣻ var2, ㅤࣷࣷࣧ var3, ㅤࣰࣤࣻ.ㅤࣩࣶࣤ var4) {
                ServerLevel var7 = var1.level();
                switch (var2.id()) {
                    case "world.date":
                        long var14 = var7.getDayTime() / 24000L;
                        return MonitorInfoSources.ㅤࣦࣵࣥ(Component.translatable("gtocore.monitor.value.date", new Object[]{var14 / 365L + 1L, var14 % 365L + 1L}));
                    case "world.time":
                        long var13;
                        int var10 = (int)(((var13 = var7.getDayTime() % 24000L) / 1000L + 6L) % 24L);
                        int var12 = (int)(var13 % 1000L * 60L / 1000L);
                        return MonitorInfoSources.ㅤࣦࣵࣥ(
                            Component.translatable(
                                "gtocore.monitor.value.clock",
                                new Object[]{String.format("%02d:%02d", var10, var12), var7.isDay() ? MonitorInfoSources.ㅤࣱࣳࣥ : MonitorInfoSources.ㅤࣥࣼࣷ}
                            )
                        );
                    case "world.moon":
                        return MonitorInfoSources.ㅤࣦࣵࣥ(MonitorInfoSources.ㅤ࣯ࣴ࣪[Math.floorMod(var7.getMoonPhase(), MonitorInfoSources.ㅤ࣯ࣴ࣪.length)]);
                    case "world.weather":
                        return MonitorInfoSources.ㅤࣦࣵࣥ(MonitorInfoSources.ㅤࣦࣵࣥ(var7));
                    case "world.dimension":
                        return MonitorInfoSources.ㅤࣦࣵࣥ(MonitorInfoSources.ㅤࣦࣵࣥ(var7.dimension(), var7.getChunkSource().getLoadedChunksCount()));
                    case "world.entities":
                        int var5 = 0;

                        for (Entity var9 : var7.getAllEntities()) {
                            var5++;
                        }

                        return MonitorInfoSources.ㅤࣦࣵࣥ(ㅤࣩ࣯ࣴ.ㅤࣦࣵࣥ("gtocore.monitor.label.loaded_entities", var5));
                    default:
                        return null;
                }
            }
        }
    );
    public static final ㅤࣰࣤࣻ.ㅤ࣮ࣤ࣪ ㅤࣺ࣬ࣾ = ㅤࣩࣼࣨ.ㅤࣦࣵࣥ(
        new ㅤࣰࣤࣻ.ㅤ࣮ࣤ࣪() {
            private final List<ㅤࣰࣤࣻ.ㅤࣩࣸࣻ> ㅤࣦࣵࣥ = List.of(
                MonitorInfoSources.ㅤࣦࣵࣥ("player.name", "gtocore.monitor.channel.player.name", "gtocore.monitor.channel.player.name.desc", 200),
                MonitorInfoSources.ㅤࣦࣵࣥ("player.playtime", "gtocore.monitor.channel.player.playtime", "gtocore.monitor.channel.player.playtime.desc", 200),
                MonitorInfoSources.ㅤࣦࣵࣥ("player.ping", "gtocore.monitor.channel.player.ping", "gtocore.monitor.channel.player.ping.desc", 20),
                MonitorInfoSources.ㅤࣦࣵࣥ("player.position", "gtocore.monitor.channel.player.position", "gtocore.monitor.channel.player.position.desc", 10),
                MonitorInfoSources.ㅤࣦࣵࣥ("player.biome", "gtocore.monitor.channel.player.biome", "gtocore.monitor.channel.player.biome.desc", 20),
                MonitorInfoSources.ㅤࣦࣵࣥ("player.light", "gtocore.monitor.channel.player.light", "gtocore.monitor.channel.player.light.desc", 10)
            );

            @Override
            public ResourceLocation ㅤࣦࣵࣥ() {
                return GTOCore.id("player_info");
            }

            @Override
            public String ㅤࣺ࣬ࣾ() {
                return "gtocore.monitor.source.player_info";
            }

            @Override
            public int ㅤ࣮࣭ࣺ() {
                return -10497922;
            }

            @Override
            public boolean ㅤࣦࣨࣻ() {
                return true;
            }

            @Override
            public boolean ㅤࣥࣼࣷ() {
                return true;
            }

            @Override
            public List<ㅤࣰࣤࣻ.ㅤࣩࣸࣻ> ㅤ࣯ࣴ࣪() {
                return this.ㅤࣦࣵࣥ;
            }

            @Nullable
            @Override
            public ㅤ࣬ࣷࣾ ㅤࣦࣵࣥ(ㅤࣰࣤࣻ.ㅤࣩࣸࣻ var1) {
                switch (var1.id()) {
                    case "player.name":
                        return MonitorInfoSources.ㅤࣦࣵࣥ(Component.literal("Steve"));
                    case "player.playtime":
                        return MonitorInfoSources.ㅤࣦࣵࣥ(Component.translatable("gtocore.monitor.value.playtime", new Object[]{12, 34}));
                    case "player.ping":
                        return MonitorInfoSources.ㅤࣦࣵࣥ(Component.translatable("gtocore.monitor.value.ping", new Object[]{24}));
                    case "player.position":
                        return MonitorInfoSources.ㅤࣦࣵࣥ(MonitorInfoSources.ㅤࣦࣵࣥ(143, 32, 14, MonitorInfoSources.ㅤࣲࣶࣥ));
                    case "player.biome":
                        return MonitorInfoSources.ㅤࣦࣵࣥ(MonitorInfoSources.ㅤࣦࣵࣥ(Component.translatable("biome.minecraft.plains"), "0.80", "40%"));
                    case "player.light":
                        return MonitorInfoSources.ㅤࣦࣵࣥ(MonitorInfoSources.ㅤࣦࣵࣥ(15, 15, 0));
                    default:
                        return null;
                }
            }

            @Nullable
            @Override
            public ㅤ࣬ࣷࣾ ㅤࣦࣵࣥ(ㅤࣰࣤࣻ.ㅤ࣯ࣩࣥ var1, ㅤࣰࣤࣻ.ㅤࣩࣸࣻ var2, ㅤࣷࣷࣧ var3, ㅤࣰࣤࣻ.ㅤࣩࣶࣤ var4) {
                ServerPlayer var5;
                UUID var11;
                if ((var5 = (var11 = var1.owner()) == null ? null : var1.level().getServer().getPlayerList().getPlayer(var11)) == null) {
                    return MonitorInfoSources.ㅤࣦࣵࣥ(MonitorInfoSources.ㅤࣩࣴࣻ);
                }

                switch (var2.id()) {
                    case "player.name":
                        return MonitorInfoSources.ㅤࣦࣵࣥ(Component.literal(var5.getGameProfile().getName()));
                    case "player.playtime":
                        int var7 = var5.getStats().getValue(Stats.CUSTOM.get(Stats.PLAY_TIME)) / 1200;
                        return MonitorInfoSources.ㅤࣦࣵࣥ(Component.translatable("gtocore.monitor.value.playtime", new Object[]{var7 / 60, var7 % 60}));
                    case "player.ping":
                        return MonitorInfoSources.ㅤࣦࣵࣥ(Component.translatable("gtocore.monitor.value.ping", new Object[]{var5.latency}));
                    case "player.position":
                        BlockPos var10;
                        return MonitorInfoSources.ㅤࣦࣵࣥ(
                            MonitorInfoSources.ㅤࣦࣵࣥ(
                                (var10 = var5.blockPosition()).getX(), var10.getY(), var10.getZ(), MonitorInfoSources.ㅤࣦࣵࣥ(var5.getDirection())
                            )
                        );
                    case "player.biome":
                        return MonitorInfoSources.ㅤࣦࣵࣥ(MonitorInfoSources.ㅤࣦࣵࣥ(var5));
                    case "player.light":
                        ServerLevel var9 = var5.serverLevel();
                        BlockPos var6 = var5.blockPosition();
                        return MonitorInfoSources.ㅤࣦࣵࣥ(
                            MonitorInfoSources.ㅤࣦࣵࣥ(
                                var9.getMaxLocalRawBrightness(var6), var9.getBrightness(LightLayer.SKY, var6), var9.getBrightness(LightLayer.BLOCK, var6)
                            )
                        );
                    default:
                        return null;
                }
            }
        }
    );

    private MonitorInfoSources() {
    }

    public static void init() {
    }

    public static ㅤ࣬ࣷࣾ ㅤࣦࣵࣥ(Component var0) {
        return new ㅤ࣬ࣷࣾ.ㅤ࣮ࣤ࣪(var0, null);
    }

    public static ㅤࣰࣤࣻ.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(String var0, String var1, String var2, int var3) {
        return new ㅤࣰࣤࣻ.ㅤࣩࣸࣻ(var0, ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ.LINE, var1, var2, var3, false, false, false);
    }

    public static Component ㅤࣦࣵࣥ(ServerLevel var0) {
        DimensionType var1;
        LevelData var2;
        if ((var1 = var0.dimensionType()).hasSkyLight() && !var1.hasCeiling() && (var2 = var0.getLevelData()) instanceof ServerLevelData) {
            ServerLevelData var3 = (ServerLevelData)var2;
            if (var0.isRaining()) {
                return ㅤࣦࣵࣥ(var0.isThundering() ? ㅤࣲࣦࣻ : ㅤࣲ࣯ࣣ, "gtocore.monitor.label.weather.remaining", ㅤࣦࣵࣥ(var3.getRainTime()));
            }

            int var4 = var3.getClearWeatherTime() > 0 ? var3.getClearWeatherTime() : var3.getRainTime();
            return ㅤࣦࣵࣥ(ㅤࣹࣳࣷ, "gtocore.monitor.label.weather.until_rain", ㅤࣦࣵࣥ(var4));
        } else {
            return ㅤ࣭ࣤࣳ;
        }
    }

    public static Component ㅤࣦࣵࣥ(Component var0, String var1, int var2) {
        return ㅤࣩ࣯ࣴ.ㅤࣦࣵࣥ(var0, ㅤࣩ࣯ࣴ.ㅤࣦࣵࣥ(var1, Component.translatable("gtocore.monitor.value.minutes", new Object[]{var2})));
    }

    public static Component ㅤࣦࣵࣥ(ResourceKey<Level> var0, int var1) {
        return ㅤࣩ࣯ࣴ.ㅤࣦࣵࣥ(GridFormat.bodyName(var0), ㅤࣩ࣯ࣴ.ㅤࣦࣵࣥ("gtocore.monitor.label.loaded_chunks", var1));
    }

    public static Component ㅤࣦࣵࣥ(int var0, int var1, int var2, Component var3) {
        return ㅤࣩ࣯ࣴ.ㅤࣦࣵࣥ(
            ㅤࣩ࣯ࣴ.ㅤࣦࣵࣥ(ㅤ࣮ࣽࣨ, var0),
            ㅤࣩ࣯ࣴ.ㅤࣦࣵࣥ(ㅤࣹ࣪ࣵ, var1),
            ㅤࣩ࣯ࣴ.ㅤࣦࣵࣥ(ㅤ࣫ࣼࣴ, var2),
            ㅤࣩ࣯ࣴ.ㅤࣦࣵࣥ("gtocore.monitor.label.chunk", (var0 >> 4) + ", " + (var2 >> 4)),
            ㅤࣩ࣯ࣴ.ㅤࣦࣵࣥ("gtocore.monitor.label.facing", var3)
        );
    }

    public static Component ㅤࣦࣵࣥ(Component var0, String var1, String var2) {
        return ㅤࣩ࣯ࣴ.ㅤࣦࣵࣥ(var0, ㅤࣩ࣯ࣴ.ㅤࣦࣵࣥ("gtocore.monitor.label.temperature", var1), ㅤࣩ࣯ࣴ.ㅤࣦࣵࣥ("gtocore.monitor.label.humidity", var2));
    }

    public static Component ㅤࣦࣵࣥ(int var0, int var1, int var2) {
        return ㅤࣩ࣯ࣴ.ㅤࣦࣵࣥ(
            ㅤࣩ࣯ࣴ.ㅤࣦࣵࣥ("gtocore.monitor.label.light.combined", var0),
            ㅤࣩ࣯ࣴ.ㅤࣦࣵࣥ("gtocore.monitor.label.light.sky", var1),
            ㅤࣩ࣯ࣴ.ㅤࣦࣵࣥ("gtocore.monitor.label.light.block", var2)
        );
    }

    private static int ㅤࣦࣵࣥ(int var0) {
        return Math.max(1, (var0 + 1199) / 1200);
    }

    public static Component ㅤࣦࣵࣥ(Direction var0) {
        switch (var0) {
            case NORTH:
                return ㅤࣰࣥࣳ;
            case SOUTH:
                return ㅤ࣭ࣩࣶ;
            case WEST:
                return ㅤࣹࣦ࣪;
            default:
                return ㅤࣲࣶࣥ;
        }
    }

    public static Component ㅤࣦࣵࣥ(ServerPlayer var0) {
        Optional var1;
        Holder var2;
        MutableComponent var4 = (var1 = (var2 = var0.serverLevel().getBiome(var0.blockPosition())).unwrapKey()).isPresent()
            ? Component.translatable(Util.makeDescriptionId("biome", ((ResourceKey)var1.get()).location()))
            : Component.literal("?");
        ClimateSettings var3 = ((Biome)var2.value()).getModifiedClimateSettings();
        return ㅤࣦࣵࣥ(var4, String.format("%.2f", var3.temperature()), Math.round(var3.downfall() * 100.0F) + "%");
    }

    static {
        HudPanels.ㅤࣺ࣬ࣾ(new HudPanels.ㅤࣩࣸࣻ("info.fps", "gtocore.monitor.readout.fps", "", 4, 1, 3, 1, 0, 10, 10, GTOOrganItems.MIND_IMPLANT));
        HudPanels.ㅤࣺ࣬ࣾ(new HudPanels.ㅤࣩࣸࣻ("info.clock", "gtocore.monitor.readout.clock", "", 4, 1, 3, 1, 0, 10, 10, GTOOrganItems.MIND_IMPLANT));
        HudPanels.ㅤࣺ࣬ࣾ(new HudPanels.ㅤࣩࣸࣻ("info.rendered", "gtocore.monitor.readout.rendered", "", 6, 1, 4, 1, 0, 10, 10, GTOOrganItems.MIND_IMPLANT));
    }
}
