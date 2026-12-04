package com.gtolib.monitor.sources;

import com.gregtechceu.gtceu.api.capability.GTCapabilityHelper;
import com.gregtechceu.gtceu.api.capability.IMedicalConditionTracker;
import com.gregtechceu.gtceu.api.data.medicalcondition.MedicalCondition;
import com.gregtechceu.gtceu.utils.FormattingUtil;
import com.gto.fastcollection.fastutil.O2OOpenCacheHashMap;
import com.gtocore.api.research.ResearchTag;
import com.gtocore.api.research.TeamResearchSavedData;
import com.gtocore.common.data.GTOOrganItems;
import com.gtocore.common.item.armor.SpaceArmorComponentItem;
import com.gtocore.config.GTORules;
import com.gtolib.GTOCore;
import com.gtolib.ㅤࣣ࣯࣯;
import com.gtolib.ㅤࣣࣵࣷ;
import com.gtolib.ㅤࣱࣤࣸ;
import com.gtolib.ㅤࣰࣤࣻ;
import com.gtolib.ㅤࣦࣩࣸ;
import com.gtolib.ㅤࣦࣶࣽ;
import com.gtolib.ㅤࣩ࣭ࣾ;
import com.gtolib.ㅤ࣬ࣷࣾ;
import com.gtolib.ㅤ࣭ࣦࣼ;
import com.gtolib.ㅤࣲ࣭ࣵ;
import com.gtolib.ㅤࣰࣻ࣪;
import com.gtolib.ㅤࣱࣱ࣬;
import com.gtolib.ㅤࣷࣷࣧ;
import com.gtolib.ㅤࣺࣣࣻ;
import com.gtolib.ㅤࣣࣻ࣪;
import com.gtolib.ㅤࣩࣼࣨ;
import com.gtolib.api.player.IEnhancedPlayer;
import com.gtolib.api.player.attribute.PlayerAttributes;
import com.gtolib.api.quest.Quest;
import com.gtolib.api.quest.QuestBook;
import com.gtolib.api.quest.QuestDetailLang;
import com.gtolib.api.quest.QuestObject;
import com.gtolib.api.quest.task.Task;
import com.gtolib.monitor.HudBoard;
import com.gtolib.monitor.HudPanels;
import com.gtolib.quest.QuestServer;
import com.suried.gtoutils.schedule.Signal;
import earth.terrarium.adastra.common.items.armor.SpaceSuitItem;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.ints.IntArrays;
import it.unimi.dsi.fastutil.ints.IntIterator;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.ObjectList;
import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import it.unimi.dsi.fastutil.objects.Reference2FloatMap.Entry;
import java.math.BigDecimal;
import java.math.MathContext;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;

public final class MonitorPersonalSources {
    private static final int ㅤࣦࣨࣻ = 100;
    private static final O2OOpenCacheHashMap<String, ㅤࣣ࣯࣯<?, ?>> ㅤ࣯ࣴ࣪ = new O2OOpenCacheHashMap();
    public static final MathContext ㅤࣱࣳࣥ = new MathContext(3);
    private static final int ㅤࣥࣼࣷ = 8;
    private static final int ㅤࣹࣳࣷ = 6;
    private static final Component ㅤࣲ࣯ࣣ = Component.translatable("gtocore.monitor.value.no_space_suit").withStyle(ChatFormatting.GRAY);
    public static final Component ㅤࣲࣦࣻ = Component.translatable("gtocore.monitor.value.healthy").withStyle(ChatFormatting.GREEN);
    public static final Component ㅤ࣭ࣤࣳ = Component.translatable("gtocore.monitor.value.no_research");
    public static final Component ㅤࣰࣥࣳ = Component.translatable("gtocore.monitor.value.attribute_unavailable").withStyle(ChatFormatting.GRAY);
    public static final Component ㅤ࣭ࣩࣶ = Component.translatable("gtocore.monitor.value.player_offline").withStyle(ChatFormatting.GRAY);
    public static final ㅤࣰࣤࣻ.ㅤ࣮ࣤ࣪ ㅤࣦࣵࣥ = ㅤࣩࣼࣨ.ㅤࣦࣵࣥ(
        new ㅤࣰࣤࣻ.ㅤ࣮ࣤ࣪() {
            private final List<ㅤࣰࣤࣻ.ㅤࣩࣸࣻ> ㅤࣦࣵࣥ = List.of(
                new ㅤࣰࣤࣻ.ㅤࣩࣸࣻ(
                    "player.oxygen",
                    ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ.RATIO,
                    "gtocore.monitor.channel.player.oxygen",
                    "gtocore.monitor.channel.player.oxygen.desc",
                    10,
                    false,
                    false,
                    false
                ),
                new ㅤࣰࣤࣻ.ㅤࣩࣸࣻ(
                    "player.disease",
                    ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ.RATIO,
                    "gtocore.monitor.channel.player.disease",
                    "gtocore.monitor.channel.player.disease.desc",
                    20,
                    false,
                    false,
                    false
                ),
                new ㅤࣰࣤࣻ.ㅤࣩࣸࣻ(
                    "player.research",
                    ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ.LIST,
                    "gtocore.monitor.channel.player.research",
                    "gtocore.monitor.channel.player.research.desc",
                    20,
                    false,
                    false,
                    false
                ),
                new ㅤࣰࣤࣻ.ㅤࣩࣸࣻ(
                    "player.quests",
                    ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ.LIST,
                    "gtocore.monitor.channel.player.quests",
                    "gtocore.monitor.channel.player.quests.desc",
                    20,
                    false,
                    false,
                    false
                ),
                new ㅤࣰࣤࣻ.ㅤࣩࣸࣻ(
                    "player.armor", ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ.LIST, "gtocore.monitor.channel.player.armor", "gtocore.monitor.channel.player.armor.desc", 5, false, false, false
                ),
                new ㅤࣰࣤࣻ.ㅤࣩࣸࣻ(
                    "player.power_loss",
                    ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ.LIST,
                    "gtocore.monitor.channel.player.power_loss",
                    "gtocore.monitor.channel.player.power_loss.desc",
                    20,
                    false,
                    false,
                    false
                )
            );

            @Override
            public ResourceLocation ㅤࣦࣵࣥ() {
                return GTOCore.id("player");
            }

            @Override
            public String ㅤࣺ࣬ࣾ() {
                return "gtocore.monitor.source.player";
            }

            @Override
            public int ㅤ࣮࣭ࣺ() {
                return -13315148;
            }

            @Override
            public boolean ㅤࣦࣨࣻ() {
                return true;
            }

            @Override
            public List<ㅤࣰࣤࣻ.ㅤࣩࣸࣻ> ㅤ࣯ࣴ࣪() {
                return this.ㅤࣦࣵࣥ;
            }

            @Override
            public boolean ㅤࣦࣵࣥ(ㅤࣰࣤࣻ.ㅤ࣯ࣩࣥ var1, ㅤࣰࣤࣻ.ㅤࣩࣸࣻ var2) {
                if ("player.armor".equals(var2.id())) {
                    ServerPlayer var4;
                    return (var4 = MonitorPersonalSources.ㅤࣦࣵࣥ(var1)) == null || ㅤࣦࣩࣸ.ㅤࣦࣵࣥ(var4);
                }

                if ("player.power_loss".equals(var2.id())) {
                    return GTORules.POWER_LOSS_SHUTDOWN.ㅤࣦࣵࣥ();
                }

                ServerPlayer var3;
                return !"player.oxygen".equals(var2.id()) ? true : (var3 = MonitorPersonalSources.ㅤࣦࣵࣥ(var1)) == null || MonitorPersonalSources.ㅤࣦࣵࣥ(var3);
            }

            @Override
            public Component ㅤࣺ࣬ࣾ(ㅤࣰࣤࣻ.ㅤ࣯ࣩࣥ var1, ㅤࣰࣤࣻ.ㅤࣩࣸࣻ var2) {
                if ("player.armor".equals(var2.id())) {
                    return Component.translatable("gtocore.monitor.value.source_lost.no_powered_suit");
                } else {
                    return "player.power_loss".equals(var2.id())
                        ? Component.translatable("gtocore.monitor.value.source_lost.no_power_loss")
                        : Component.translatable("gtocore.monitor.value.source_lost.no_oxygen_gear");
                }
            }

            @Nullable
            @Override
            public Signal ㅤ࣮࣭ࣺ(ㅤࣰࣤࣻ.ㅤ࣯ࣩࣥ var1, ㅤࣰࣤࣻ.ㅤࣩࣸࣻ var2) {
                return "player.power_loss".equals(var2.id()) ? PowerLossLedger.ㅤࣦࣵࣥ(var1.level().getServer()).ㅤࣺ࣬ࣾ() : null;
            }

            @Nullable
            @Override
            public ㅤ࣬ࣷࣾ ㅤࣦࣵࣥ(ㅤࣰࣤࣻ.ㅤࣩࣸࣻ var1) {
                switch (var1.id()) {
                    case "player.oxygen":
                        return new ㅤ࣬ࣷࣾ.ㅤࣩࣻࣤ(0.62F, Component.literal("62.0%"));
                    case "player.disease":
                        return new ㅤ࣬ࣷࣾ.ㅤࣩࣻࣤ(0.0F, MonitorPersonalSources.ㅤࣲࣦࣻ);
                    case "player.research":
                        return new ㅤ࣬ࣷࣾ.ㅤ࣯࣬ࣾ(
                            List.of(
                                new ㅤ࣬ࣷࣾ.ㅤࣣࣵࣼ(Component.translatable("gtocore.research.tag.material"), Component.literal("1.2K"), 10145952, (byte)0),
                                new ㅤ࣬ࣷࣾ.ㅤࣣࣵࣼ(Component.translatable("gtocore.research.tag.computation"), Component.literal("384"), 11575520, (byte)0)
                            ),
                            MonitorPersonalSources.ㅤ࣭ࣤࣳ
                        );
                    case "player.quests":
                        return new ㅤ࣬ࣷࣾ.ㅤ࣯࣬ࣾ(List.of(), QuestDetailLang.ㅤࣵࣽࣴ.ㅤ࣮࣭ࣺ());
                    case "player.armor":
                        return new ㅤ࣬ࣷࣾ.ㅤ࣯࣬ࣾ(
                            List.of(ㅤ࣬ࣷࣾ.ㅤࣣࣵࣼ.ㅤࣦࣵࣥ(Component.translatable("metaarmor.hud.energy_lvl", new Object[]{"62.0%"}), 0.62F)), Component.empty()
                        );
                    case "player.power_loss":
                        return PowerLossLedger.ㅤ࣮࣭ࣺ();
                    default:
                        return null;
                }
            }

            @Nullable
            @Override
            public ㅤ࣬ࣷࣾ ㅤࣦࣵࣥ(ㅤࣰࣤࣻ.ㅤ࣯ࣩࣥ var1, ㅤࣰࣤࣻ.ㅤࣩࣸࣻ var2, ㅤࣷࣷࣧ var3, ㅤࣰࣤࣻ.ㅤࣩࣶࣤ var4) {
                ServerPlayer var5;
                if ((var5 = MonitorPersonalSources.ㅤࣦࣵࣥ(var1)) == null) {
                    return new ㅤ࣬ࣷࣾ.ㅤ࣮ࣤ࣪(MonitorPersonalSources.ㅤ࣭ࣩࣶ, null);
                }

                switch (var2.id()) {
                    case "player.oxygen":
                        return MonitorPersonalSources.ㅤࣺ࣬ࣾ(var5);
                    case "player.disease":
                        return MonitorPersonalSources.ㅤ࣮࣭ࣺ(var5);
                    case "player.research":
                        return MonitorPersonalSources.ㅤࣦࣨࣻ(var5);
                    case "player.quests":
                        return MonitorPersonalSources.ㅤ࣯ࣴ࣪(var5);
                    case "player.armor":
                        return ㅤࣦࣩࣸ.ㅤࣺ࣬ࣾ(var5);
                    case "player.power_loss":
                        return PowerLossLedger.ㅤࣦࣵࣥ(var5);
                    default:
                        return null;
                }
            }
        }
    );
    public static final ㅤࣰࣤࣻ.ㅤ࣮ࣤ࣪ ㅤࣺ࣬ࣾ = ㅤࣩࣼࣨ.ㅤࣦࣵࣥ(
        new ㅤࣰࣤࣻ.ㅤ࣮ࣤ࣪() {
            private final List<ㅤࣰࣤࣻ.ㅤࣩࣸࣻ> ㅤࣦࣵࣥ = MonitorPersonalSources.ㅤࣺ࣬ࣾ();

            @Override
            public ResourceLocation ㅤࣦࣵࣥ() {
                return GTOCore.id("player_attributes");
            }

            @Override
            public String ㅤࣺ࣬ࣾ() {
                return "gtocore.monitor.source.player_attributes";
            }

            @Override
            public int ㅤ࣮࣭ࣺ() {
                return -5796870;
            }

            @Override
            public boolean ㅤࣦࣨࣻ() {
                return true;
            }

            @Override
            public List<ㅤࣰࣤࣻ.ㅤࣩࣸࣻ> ㅤ࣯ࣴ࣪() {
                return this.ㅤࣦࣵࣥ;
            }

            @Override
            public boolean ㅤࣦࣵࣥ(ㅤࣰࣤࣻ.ㅤ࣯ࣩࣥ var1, ㅤࣰࣤࣻ.ㅤࣩࣸࣻ var2) {
                ServerPlayer var3;
                ㅤࣣ࣯࣯ var4;
                return (var4 = MonitorPersonalSources.ㅤࣦࣵࣥ(var2)) == null
                    ? false
                    : (var3 = MonitorPersonalSources.ㅤࣦࣵࣥ(var1)) == null || MonitorPersonalSources.ㅤࣦࣵࣥ(MonitorPersonalSources.ㅤࣦࣵࣥ(var3), var4);
            }

            @Override
            public Component ㅤࣺ࣬ࣾ(ㅤࣰࣤࣻ.ㅤ࣯ࣩࣥ var1, ㅤࣰࣤࣻ.ㅤࣩࣸࣻ var2) {
                return Component.translatable("gtocore.monitor.value.source_lost.attribute");
            }

            @Nullable
            @Override
            public ㅤ࣬ࣷࣾ ㅤࣦࣵࣥ(ㅤࣰࣤࣻ.ㅤࣩࣸࣻ var1) {
                return var1.kind() == ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ.TOGGLE
                    ? new ㅤ࣬ࣷࣾ.ㅤࣩࣧࣷ(true, Component.translatable("options.on"))
                    : new ㅤ࣬ࣷࣾ.ㅤࣩࣶࣤ(50, 100, Component.empty(), Component.literal("0.5 / 1"));
            }

            @Nullable
            @Override
            public ㅤ࣬ࣷࣾ ㅤࣦࣵࣥ(ㅤࣰࣤࣻ.ㅤ࣯ࣩࣥ var1, ㅤࣰࣤࣻ.ㅤࣩࣸࣻ var2, ㅤࣷࣷࣧ var3, ㅤࣰࣤࣻ.ㅤࣩࣶࣤ var4) {
                ServerPlayer var5;
                if ((var5 = MonitorPersonalSources.ㅤࣦࣵࣥ(var1)) == null) {
                    return new ㅤ࣬ࣷࣾ.ㅤ࣮ࣤ࣪(MonitorPersonalSources.ㅤ࣭ࣩࣶ, null);
                } else {
                    ㅤࣣ࣯࣯ var10;
                    if ((var10 = MonitorPersonalSources.ㅤࣦࣵࣥ(var2)) == null) {
                        return null;
                    } else {
                        PlayerAttributes var6;
                        if (!MonitorPersonalSources.ㅤࣦࣵࣥ(var6 = MonitorPersonalSources.ㅤࣦࣵࣥ(var5), var10)) {
                            return new ㅤ࣬ࣷࣾ.ㅤࣩࣸࣻ(MonitorPersonalSources.ㅤࣰࣥࣳ);
                        } else if (var10 instanceof ㅤࣩ࣭ࣾ var15) {
                            boolean var9 = var6.ㅤࣺ࣬ࣾ(var15);
                            return new ㅤ࣬ࣷࣾ.ㅤࣩࣧࣷ(var9, Component.translatable(var9 ? "options.on" : "options.off"));
                        } else if (var10 instanceof ㅤࣣࣻ࣪ var12) {
                            ㅤࣣࣵࣷ var7;
                            float var13 = (var7 = var6.ㅤࣦࣵࣥ(var12)).ㅤ࣯ࣴ࣪();
                            float var16 = var7.ㅤࣱࣳࣥ();
                            float var8 = var7.ㅤ࣮࣭ࣺ();
                            boolean var11 = var10 instanceof ㅤࣦࣶࣽ;
                            if (!(var16 > var13)) {
                                return new ㅤ࣬ࣷࣾ.ㅤ࣮ࣤ࣪(
                                    Component.translatable("gtocore.monitor.value.attribute_locked", new Object[]{ㅤࣦࣵࣥ(var16, var11)})
                                        .withStyle(ChatFormatting.GRAY),
                                    null
                                );
                            }

                            int var14 = Math.round((var8 - var13) / (var16 - var13) * 100.0F);
                            return new ㅤ࣬ࣷࣾ.ㅤࣩࣶࣤ(
                                Mth.clamp(var14, 0, 100), 100, Component.empty(), Component.literal(ㅤࣦࣵࣥ(var8, var11) + " / " + ㅤࣦࣵࣥ(var16, var11))
                            );
                        } else {
                            return null;
                        }
                    }
                }
            }

            private static String ㅤࣦࣵࣥ(float var0, boolean var1) {
                return var1 ? String.valueOf(Math.round(var0)) : new BigDecimal(var0).round(MonitorPersonalSources.ㅤࣱࣳࣥ).stripTrailingZeros().toPlainString();
            }

            @Override
            public boolean ㅤࣦࣵࣥ(ㅤࣰࣤࣻ.ㅤ࣯ࣩࣥ var1, ㅤࣰࣤࣻ.ㅤࣩࣸࣻ var2, ㅤࣷࣷࣧ var3, ㅤࣰࣤࣻ.ㅤࣩࣶࣤ var4, float var5, float var6) {
                ServerPlayer var7 = MonitorPersonalSources.ㅤࣦࣵࣥ(var1);
                ㅤࣣ࣯࣯ var10 = MonitorPersonalSources.ㅤࣦࣵࣥ(var2);
                if (var7 != null && var10 != null) {
                    PlayerAttributes var8;
                    if (!MonitorPersonalSources.ㅤࣦࣵࣥ(var8 = MonitorPersonalSources.ㅤࣦࣵࣥ(var7), var10)) {
                        return false;
                    } else if (var10 instanceof ㅤࣩ࣭ࣾ var13) {
                        var8.ㅤࣺ࣬ࣾ(var13, !var8.ㅤࣺ࣬ࣾ(var13));
                        return true;
                    } else if (var10 instanceof ㅤࣣࣻ࣪ var11) {
                        ㅤࣣࣵࣷ var9;
                        if (!((var9 = var8.ㅤࣦࣵࣥ(var11)).ㅤࣱࣳࣥ() > var9.ㅤ࣯ࣴ࣪())) {
                            return false;
                        }

                        float var12 = var9.ㅤ࣮࣭ࣺ();
                        float var14 = var9.ㅤ࣯ࣴ࣪() + Mth.clamp(var5, 0.0F, 1.0F) * (var9.ㅤࣱࣳࣥ() - var9.ㅤ࣯ࣴ࣪());
                        if (var10 instanceof ㅤࣦࣶࣽ) {
                            var14 = Math.round(var14);
                        }

                        var9.ㅤࣦࣵࣥ(var14);
                        return Float.compare(var12, var9.ㅤ࣮࣭ࣺ()) != 0;
                    } else {
                        return false;
                    }
                } else {
                    return false;
                }
            }
        }
    );
    public static final ㅤࣰࣤࣻ<?> PLAYER = ㅤࣩࣼࣨ.ㅤࣺ࣬ࣾ(
        new MonitorPersonalSources.ㅤࣩࣸࣻ(GTOCore.id("player_download"), "gtocore.monitor.source.player_download", ㅤࣦࣵࣥ, MonitorInfoSources.ㅤࣺ࣬ࣾ, ㅤࣺ࣬ࣾ)
    );
    private static final String ㅤࣹࣦ࣪ = "gtocore.monitor.group.drone";

    private MonitorPersonalSources() {
    }

    public static void init() {
    }

    @Nullable
    public static ServerPlayer ㅤࣦࣵࣥ(ㅤࣰࣤࣻ.ㅤ࣯ࣩࣥ var0) {
        UUID var1;
        return (var1 = var0.owner()) == null ? null : var0.level().getServer().getPlayerList().getPlayer(var1);
    }

    public static boolean ㅤࣦࣵࣥ(Player var0) {
        IEnhancedPlayer.of(var0).getPlayerData().ㅤࣱࣳࣥ.track();
        Item var1;
        return (var1 = var0.getInventory().getArmor(2).getItem()) instanceof SpaceArmorComponentItem || var1 instanceof SpaceSuitItem;
    }

    public static PlayerAttributes ㅤࣦࣵࣥ(ServerPlayer var0) {
        return IEnhancedPlayer.of(var0).getPlayerData().ㅤࣲ࣯ࣣ();
    }

    public static boolean ㅤࣦࣵࣥ(PlayerAttributes var0, ㅤࣣ࣯࣯<?, ?> var1) {
        switch (var1) {
            case ㅤࣩ࣭ࣾ var5:
                return var0.ㅤࣦࣵࣥ(var5).ㅤࣺ࣬ࣾ();
            case ㅤࣣࣻ࣪ var4:
                return var0.ㅤࣦࣵࣥ(var4).ㅤࣺ࣬ࣾ();
            default:
                return false;
        }
    }

    public static List<ㅤࣰࣤࣻ.ㅤࣩࣸࣻ> ㅤࣺ࣬ࣾ() {
        ArrayList var0 = new ArrayList();
        Iterator var1 = PlayerAttributes.ㅤࣦࣵࣥ.values().iterator();

        while (var1.hasNext()) {
            ㅤࣣ࣯࣯ var2;
            ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ var3;
            if ((var2 = (ㅤࣣ࣯࣯)var1.next()) instanceof ㅤࣩ࣭ࣾ) {
                var3 = ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ.TOGGLE;
            } else {
                if (!(var2 instanceof ㅤࣣࣻ࣪)) {
                    continue;
                }

                var3 = ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ.LEVEL;
            }

            ㅤࣰࣤࣻ.ㅤࣩࣸࣻ var4 = new ㅤࣰࣤࣻ.ㅤࣩࣸࣻ("attribute." + var2.ㅤࣦࣵࣥ, var3, var2.ㅤࣦࣵࣥ(), "gtocore.monitor.channel.attribute.desc", 10, false, false, false);
            ㅤ࣯ࣴ࣪.put(var4.id(), var2);
            var0.add(var4);
        }

        return List.copyOf(var0);
    }

    @Nullable
    public static ㅤࣣ࣯࣯<?, ?> ㅤࣦࣵࣥ(ㅤࣰࣤࣻ.ㅤࣩࣸࣻ var0) {
        return (ㅤࣣ࣯࣯<?, ?>)ㅤ࣯ࣴ࣪.get(var0.id());
    }

    public static ㅤ࣬ࣷࣾ ㅤࣺ࣬ࣾ(ServerPlayer var0) {
        ItemStack var1;
        Item var2;
        long var6;
        long var8;
        if ((var2 = (var1 = var0.getInventory().getArmor(2)).getItem()) instanceof SpaceArmorComponentItem) {
            SpaceArmorComponentItem var4 = (SpaceArmorComponentItem)var2;
            var6 = SpaceArmorComponentItem.getOxygenAmount(var0);
            var8 = var4.getFluidContainer(var1).getTankCapacity(0);
        } else {
            if (!((var2 = var1.getItem()) instanceof SpaceSuitItem)) {
                return new ㅤ࣬ࣷࣾ.ㅤࣩࣸࣻ(ㅤࣲ࣯ࣣ);
            }

            SpaceSuitItem var9 = (SpaceSuitItem)var2;
            var6 = SpaceSuitItem.getOxygenAmount(var0);
            var8 = var9.getFluidContainer(var1).getTankCapacity(0);
        }

        return ㅤࣦࣵࣥ(var6, var8);
    }

    static ㅤ࣬ࣷࣾ.ㅤࣩࣻࣤ ㅤࣦࣵࣥ(long var0, long var2) {
        long var4;
        float var6;
        MutableComponent var1 = Component.literal(
            (var4 = Math.round((var6 = var2 <= 0L ? 0.0F : (float)Mth.clamp((double)var0 / var2, 0.0, 1.0)) * 1000.0F)) / 10L + "." + var4 % 10L + "%"
        );
        return new ㅤ࣬ࣷࣾ.ㅤࣩࣻࣤ(var6, var6 <= 0.0F ? var1.withStyle(ChatFormatting.RED) : var1);
    }

    public static ㅤ࣬ࣷࣾ ㅤ࣮࣭ࣺ(ServerPlayer var0) {
        IMedicalConditionTracker var5 = GTCapabilityHelper.getMedicalConditionTracker(var0);
        MedicalCondition var1 = null;
        float var2 = 0.0F;
        if (var5 != null) {
            ObjectIterator var6 = var5.getMedicalConditions().reference2FloatEntrySet().fastIterator();

            while (var6.hasNext()) {
                Entry var3;
                MedicalCondition var4;
                float var8;
                if (!((var4 = (MedicalCondition)(var3 = (Entry)var6.next()).getKey()).maxProgression <= 0.0F)
                    && !(var3.getFloatValue() <= 0.0F)
                    && ((var8 = var3.getFloatValue() / var4.maxProgression) > var2 || var8 == var2 && var1 != null && var4.name.compareTo(var1.name) < 0)) {
                    var1 = var4;
                    var2 = var8;
                }
            }
        }

        if (var1 == null) {
            return new ㅤ࣬ࣷࣾ.ㅤࣩࣸࣻ(ㅤࣲࣦࣻ);
        }

        int var7 = Mth.floor(Mth.clamp(var2, 0.0F, 1.0F) * 100.0F);
        return new ㅤ࣬ࣷࣾ.ㅤࣩࣻࣤ(
            Mth.clamp(var2, 0.0F, 1.0F),
            Component.translatable(
                "gtocore.monitor.value.disease",
                new Object[]{Component.translatable("gtceu.medical_condition." + var1.name), var7 == 0 ? "<1" : String.valueOf(var7)}
            )
        );
    }

    public static ㅤ࣬ࣷࣾ ㅤࣦࣨࣻ(ServerPlayer var0) {
        ArrayList var1 = new ArrayList();
        ObjectIterator var3 = TeamResearchSavedData.getOrCreateContext(var0).researchPoints().reference2LongEntrySet().fastIterator();

        while (var3.hasNext() && var1.size() < 24) {
            it.unimi.dsi.fastutil.objects.Reference2LongMap.Entry var2;
            if ((var2 = (it.unimi.dsi.fastutil.objects.Reference2LongMap.Entry)var3.next()).getLongValue() != 0L) {
                var1.add(
                    new ㅤ࣬ࣷࣾ.ㅤࣣࣵࣼ(
                        ((ResearchTag)var2.getKey()).getDisplayName(),
                        Component.literal(FormattingUtil.formatNumbers(var2.getLongValue())),
                        ((ResearchTag)var2.getKey()).getColor() & 16777215,
                        (byte)0
                    )
                );
            }
        }

        return var1.isEmpty() ? new ㅤ࣬ࣷࣾ.ㅤࣩࣸࣻ(ㅤ࣭ࣤࣳ) : new ㅤ࣬ࣷࣾ.ㅤ࣯࣬ࣾ(var1, ㅤ࣭ࣤࣳ);
    }

    public static ㅤ࣬ࣷࣾ ㅤ࣯ࣴ࣪(ServerPlayer var0) {
        Component var1 = QuestDetailLang.ㅤࣵࣽࣴ.ㅤ࣮࣭ࣺ();
        ㅤࣱࣤࣸ var2;
        if ((var2 = QuestServer.ㅤࣦࣵࣥ(var0)) != null && QuestServer.ㅤࣺ࣬ࣾ()) {
            ㅤࣲ࣭ࣵ var14 = var2.ㅤࣦࣵࣥ(var0.getUUID());
            ObjectList var3 = QuestBook.ㅤࣥࣼࣷ();
            long var5 = System.currentTimeMillis();
            IntArrayList var4 = new IntArrayList();
            IntIterator var7 = var14.ㅤ࣮࣭ࣺ().iterator();

            while (var7.hasNext()) {
                int var8;
                if ((var8 = var7.nextInt()) >= 0 && var8 < var3.size()) {
                    var4.add(var8);
                }
            }

            if (var14.ㅤࣺ࣬ࣾ()) {
                for (int var19 = 0; var19 < var3.size(); var19++) {
                    if (!var14.ㅤ࣮࣭ࣺ().contains(var19) && ㅤࣱࣱ࣬.ㅤ࣯ࣴ࣪(var2, (Quest)var3.get(var19), var5)) {
                        var4.add(var19);
                    }
                }
            }

            IntArrays.quickSort(var4.elements(), 0, var4.size());
            ArrayList var20 = new ArrayList();
            int var21 = Math.min(var4.size(), 8);

            for (int var15 = 0; var15 < var21 && var20.size() < 24; var15++) {
                ObjectList var6;
                Quest var16;
                MutableComponent var9 = (var6 = (var16 = (Quest)var3.get(var4.getInt(var15))).ㅤࣩ࣭ࣨ()).size() > 1
                    ? QuestDetailLang.ㅤࣲࣺ࣬.ㅤࣦࣵࣥ(ㅤࣱࣱ࣬.ㅤࣺ࣬ࣾ(var2, (QuestObject)var16))
                    : Component.empty();
                var20.add(new ㅤ࣬ࣷࣾ.ㅤࣣࣵࣼ(var16.ㅤࣲࣦࣻ().copy().withStyle(ChatFormatting.BOLD), var9, 0, (byte)(var2.ㅤࣺ࣬ࣾ((QuestObject)var16) ? 2 : 0)));
                int var17 = 0;
                ObjectListIterator var18 = var6.iterator();

                while (var18.hasNext()) {
                    Task var22 = (Task)var18.next();
                    if (!var2.ㅤࣺ࣬ࣾ(var22) && ㅤࣱࣱ࣬.ㅤࣺ࣬ࣾ(var2, var22)) {
                        if (var17 != 6 && var20.size() < 24) {
                            long var10 = var22.ㅤ࣮࣭ࣺ();
                            long var12 = Math.min(var2.ㅤࣦࣵࣥ(var22), var10);
                            var20.add(
                                new ㅤ࣬ࣷࣾ.ㅤࣣࣵࣼ(
                                    var22.ㅤࣲࣦࣻ(),
                                    Component.literal(FormattingUtil.formatNumbers(var12) + "/" + FormattingUtil.formatNumbers(var10)),
                                    0,
                                    (byte)(var12 >= var10 ? 2 : 1)
                                )
                            );
                            var17++;
                            continue;
                        }
                        break;
                    }
                }
            }

            if (var4.size() > var21 && var20.size() < 24) {
                var20.add(new ㅤ࣬ࣷࣾ.ㅤࣣࣵࣼ(QuestDetailLang.ㅤࣰࣹࣤ.ㅤࣦࣵࣥ(var4.size() - var21), Component.empty(), 0, (byte)1));
            }

            return var20.isEmpty() ? new ㅤ࣬ࣷࣾ.ㅤࣩࣸࣻ(var1) : new ㅤ࣬ࣷࣾ.ㅤ࣯࣬ࣾ(var20, var1);
        } else {
            return new ㅤ࣬ࣷࣾ.ㅤࣩࣸࣻ(var1);
        }
    }

    static {
        HudPanels.ㅤࣦࣵࣥ(
            new HudPanels.ㅤࣩࣸࣻ("drone.mode", "gtocore.drone.mode", "gtocore.monitor.group.drone", 7, 5, 7, 5, 0, 10, 10, GTOOrganItems.DRONE_IMPLANT)
        );
        HudPanels.ㅤࣦࣵࣥ(
            new HudPanels.ㅤࣩࣸࣻ("drone.speed", "gtocore.drone.speed", "gtocore.monitor.group.drone", 7, 4, 7, 4, 0, 10, 120, GTOOrganItems.DRONE_IMPLANT)
        );
        HudPanels.ㅤࣦࣵࣥ(
            new HudPanels.ㅤࣩࣸࣻ("drone.preview", "gtocore.drone.preview", "gtocore.monitor.group.drone", 12, 9, 8, 6, 2, -10, 10, GTOOrganItems.DRONE_IMPLANT)
        );
        HudPanels.ㅤࣦࣵࣥ(
            new HudPanels.ㅤࣩࣸࣻ("drone.power", "gtocore.drone.power", "gtocore.monitor.group.drone", 10, 3, 10, 3, 6, 10, -10, GTOOrganItems.DRONE_IMPLANT)
        );
        HudPanels.ㅤࣦࣵࣥ(
            new HudPanels.ㅤࣩࣸࣻ("drone.search", "gtocore.drone.search", "gtocore.monitor.group.drone", 10, 4, 10, 4, 2, -10, 10, GTOOrganItems.DRONE_IMPLANT)
        );
        ㅤࣺࣣࣻ.ㅤࣩࣶࣤ var0 = ㅤࣺࣣࣻ.ㅤࣩࣶࣤ.ㅤࣦࣵࣥ(GTOCore.id("player"));
        HudPanels.ㅤࣦࣵࣥ(
            "mind", Collections.singletonList(new HudBoard.Entry(new ㅤࣺࣣࣻ.ㅤࣩࣸࣻ(-1, ㅤࣰࣻ࣪.ㅤࣺ࣬ࣾ.id(), var0, "player.disease", 10, 10, 4, 1, ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ.ㅤࣦࣵࣥ), 3))
        );
        HudPanels.ㅤࣦࣵࣥ("oxygen", List.of(new HudBoard.Entry(new ㅤࣺࣣࣻ.ㅤࣩࣸࣻ(-1, ㅤࣰࣻ࣪.ㅤࣺ࣬ࣾ.id(), var0, "player.oxygen", 10, -10, 4, 1, ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ.ㅤࣦࣵࣥ), 3)));
        HudPanels.ㅤࣦࣵࣥ("armor", List.of(new HudBoard.Entry(new ㅤࣺࣣࣻ.ㅤࣩࣸࣻ(-1, ㅤࣰࣻ࣪.ㅤࣹࣳࣷ.id(), var0, "player.armor", 10, 10, 8, 6, ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ.ㅤࣦࣵࣥ), 0)));
        HudPanels.ㅤࣦࣵࣥ(
            "power_loss",
            Collections.singletonList(new HudBoard.Entry(new ㅤࣺࣣࣻ.ㅤࣩࣸࣻ(-1, ㅤࣰࣻ࣪.ㅤࣹࣳࣷ.id(), var0, "player.power_loss", -10, -60, 9, 5, ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ.ㅤࣦࣵࣥ), 8))
        );
    }

    static final class ㅤࣩࣸࣻ implements ㅤࣰࣤࣻ.ㅤ࣮ࣤ࣪ {
        private final ResourceLocation ㅤࣦࣵࣥ;
        private final String ㅤࣺ࣬ࣾ;
        private final int ㅤ࣮࣭ࣺ;
        private final List<ㅤࣰࣤࣻ.ㅤࣩࣸࣻ> ㅤࣦࣨࣻ;
        private final O2OOpenCacheHashMap<String, ㅤࣰࣤࣻ.ㅤ࣮ࣤ࣪> ㅤ࣯ࣴ࣪ = new O2OOpenCacheHashMap();

        ㅤࣩࣸࣻ(ResourceLocation var1, String var2, ㅤࣰࣤࣻ.ㅤ࣮ࣤ࣪... var3) {
            this.ㅤࣦࣵࣥ = var1;
            this.ㅤࣺ࣬ࣾ = var2;
            this.ㅤ࣮࣭ࣺ = var3[0].ㅤ࣮࣭ࣺ();
            ArrayList var8 = new ArrayList();
            ㅤࣰࣤࣻ.ㅤ࣮ࣤ࣪[] var9 = var3;
            int var10 = var3.length;

            for (int var4 = 0; var4 < var10; var4++) {
                ㅤࣰࣤࣻ.ㅤ࣮ࣤ࣪ var5;
                for (ㅤࣰࣤࣻ.ㅤࣩࣸࣻ var7 : (var5 = var9[var4]).ㅤ࣯ࣴ࣪()) {
                    var8.add(var7);
                    this.ㅤ࣯ࣴ࣪.put(var7.id(), var5);
                }
            }

            this.ㅤࣦࣨࣻ = List.copyOf(var8);
        }

        @Override
        public ResourceLocation ㅤࣦࣵࣥ() {
            return this.ㅤࣦࣵࣥ;
        }

        @Override
        public String ㅤࣺ࣬ࣾ() {
            return this.ㅤࣺ࣬ࣾ;
        }

        @Override
        public int ㅤ࣮࣭ࣺ() {
            return this.ㅤ࣮࣭ࣺ;
        }

        @Override
        public List<ㅤࣰࣤࣻ.ㅤࣩࣸࣻ> ㅤ࣯ࣴ࣪() {
            return this.ㅤࣦࣨࣻ;
        }

        @Nullable
        @Override
        public ㅤࣰࣤࣻ.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(String var1) {
            ㅤࣰࣤࣻ.ㅤ࣮ࣤ࣪ var2;
            return (var2 = (ㅤࣰࣤࣻ.ㅤ࣮ࣤ࣪)this.ㅤ࣯ࣴ࣪.get(var1)) == null ? null : var2.ㅤࣦࣵࣥ(var1);
        }

        @Override
        public boolean ㅤࣦࣵࣥ(ㅤࣰࣤࣻ.ㅤ࣯ࣩࣥ var1, ㅤࣰࣤࣻ.ㅤࣩࣸࣻ var2) {
            ㅤࣰࣤࣻ.ㅤ࣮ࣤ࣪ var3;
            return (var3 = (ㅤࣰࣤࣻ.ㅤ࣮ࣤ࣪)this.ㅤ࣯ࣴ࣪.get(var2.id())) != null && ㅤࣦࣵࣥ(var1) && var3.ㅤࣦࣵࣥ(var1, var2);
        }

        @Override
        public Component ㅤࣺ࣬ࣾ(ㅤࣰࣤࣻ.ㅤ࣯ࣩࣥ var1, ㅤࣰࣤࣻ.ㅤࣩࣸࣻ var2) {
            if (!ㅤࣦࣵࣥ(var1)) {
                return Component.translatable("gtocore.monitor.value.source_lost.mind_implant");
            }

            ㅤࣰࣤࣻ.ㅤ࣮ࣤ࣪ var3;
            return (var3 = (ㅤࣰࣤࣻ.ㅤ࣮ࣤ࣪)this.ㅤ࣯ࣴ࣪.get(var2.id())) == null ? ㅤࣰࣤࣻ.ㅤ࣮ࣤ࣪.super.ㅤࣺ࣬ࣾ(var1, var2) : var3.ㅤࣺ࣬ࣾ(var1, var2);
        }

        private static boolean ㅤࣦࣵࣥ(ㅤࣰࣤࣻ.ㅤ࣯ࣩࣥ var0) {
            ServerPlayer var1;
            return (var1 = MonitorPersonalSources.ㅤࣦࣵࣥ(var0)) == null || ㅤ࣭ࣦࣼ.ㅤࣥࣼࣷ().ㅤࣦࣵࣥ(var1);
        }

        @Nullable
        @Override
        public ㅤ࣬ࣷࣾ ㅤࣦࣵࣥ(ㅤࣰࣤࣻ.ㅤࣩࣸࣻ var1) {
            ㅤࣰࣤࣻ.ㅤ࣮ࣤ࣪ var2;
            return (var2 = (ㅤࣰࣤࣻ.ㅤ࣮ࣤ࣪)this.ㅤ࣯ࣴ࣪.get(var1.id())) == null ? null : var2.ㅤࣦࣵࣥ(var1);
        }

        @Nullable
        @Override
        public Signal ㅤ࣮࣭ࣺ(ㅤࣰࣤࣻ.ㅤ࣯ࣩࣥ var1, ㅤࣰࣤࣻ.ㅤࣩࣸࣻ var2) {
            ㅤࣰࣤࣻ.ㅤ࣮ࣤ࣪ var3;
            return (var3 = (ㅤࣰࣤࣻ.ㅤ࣮ࣤ࣪)this.ㅤ࣯ࣴ࣪.get(var2.id())) == null ? null : var3.ㅤ࣮࣭ࣺ(var1, var2);
        }

        @Nullable
        @Override
        public ㅤ࣬ࣷࣾ ㅤࣦࣵࣥ(ㅤࣰࣤࣻ.ㅤ࣯ࣩࣥ var1, ㅤࣰࣤࣻ.ㅤࣩࣸࣻ var2, ㅤࣷࣷࣧ var3, ㅤࣰࣤࣻ.ㅤࣩࣶࣤ var4) {
            ㅤࣰࣤࣻ.ㅤ࣮ࣤ࣪ var5;
            return (var5 = (ㅤࣰࣤࣻ.ㅤ࣮ࣤ࣪)this.ㅤ࣯ࣴ࣪.get(var2.id())) == null ? null : var5.ㅤࣦࣵࣥ(var1, var2, var3, var4);
        }

        @Override
        public boolean ㅤࣦࣵࣥ(ㅤࣰࣤࣻ.ㅤ࣯ࣩࣥ var1, ㅤࣰࣤࣻ.ㅤࣩࣸࣻ var2, ㅤࣷࣷࣧ var3, ㅤࣰࣤࣻ.ㅤࣩࣶࣤ var4, float var5, float var6) {
            ㅤࣰࣤࣻ.ㅤ࣮ࣤ࣪ var7;
            return (var7 = (ㅤࣰࣤࣻ.ㅤ࣮ࣤ࣪)this.ㅤ࣯ࣴ࣪.get(var2.id())) != null && var7.ㅤࣦࣵࣥ(var1, var2, var3, var4, var5, var6);
        }
    }
}
