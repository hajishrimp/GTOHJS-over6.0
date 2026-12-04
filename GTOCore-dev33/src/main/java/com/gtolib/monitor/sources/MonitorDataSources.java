package com.gtolib.monitor.sources;

import appeng.api.networking.GridHelper;
import appeng.api.networking.IGrid;
import appeng.api.networking.IGridNode;
import appeng.api.networking.IInWorldGridNodeHost;
import appeng.api.networking.crafting.ICraftingCPU;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.AmountFormat;
import com.google.common.collect.UnmodifiableIterator;
import com.gregtechceu.gtceu.api.GTValues;
import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity;
import com.gregtechceu.gtceu.api.capability.GTCapabilityHelper;
import com.gregtechceu.gtceu.api.capability.IControllable;
import com.gregtechceu.gtceu.api.capability.IOpticalComputationProvider;
import com.gregtechceu.gtceu.api.machine.MetaMachine;
import com.gregtechceu.gtceu.api.machine.feature.IRecipeLogicMachine;
import com.gregtechceu.gtceu.api.machine.feature.multiblock.IMultiController;
import com.gregtechceu.gtceu.api.machine.feature.multiblock.IMultiPart;
import com.gregtechceu.gtceu.api.machine.trait.RecipeLogic;
import com.gregtechceu.gtceu.api.tooltip.ElectricText;
import com.gregtechceu.gtceu.common.machine.multiblock.electric.research.HPCAMachine;
import com.gregtechceu.gtceu.utils.FormattingUtil;
import com.gtocore.api.ae2.crafting.ICraftingCpuSource;
import com.gtocore.common.machine.multiblock.electric.SupercomputingCenterMachine;
import com.gtocore.common.wireless.energy.GridReadouts;
import com.gtocore.common.wireless.energy.map.GridFormat;
import com.gtolib.GTOCore;
import com.gtolib.ㅤࣰࣤࣻ;
import com.gtolib.ㅤ࣭ࣧ࣫;
import com.gtolib.ㅤࣣࣨࣨ;
import com.gtolib.ㅤࣩ࣯ࣴ;
import com.gtolib.ㅤ࣬ࣷࣾ;
import com.gtolib.ㅤࣲࣸࣳ;
import com.gtolib.ㅤࣷࣷࣧ;
import com.gtolib.ㅤࣩࣼࣨ;
import com.gtolib.ㅤࣰࣶࣾ;
import com.gtolib.api.data.Dimension;
import com.gtolib.api.data.Galaxy;
import com.gtolib.api.machine.impl.MECPUMachine;
import com.gtolib.api.wireless.WirelessComputationContainer;
import com.gtolib.api.wireless.WirelessManaContainer;
import com.gtolib.api.wireless.energy.EnergyAccount;
import com.gtolib.api.wireless.energy.EnergyStats;
import com.gtolib.api.wireless.energy.GridClock;
import com.gtolib.api.wireless.energy.GridNode;
import com.gtolib.api.wireless.energy.GridSampler;
import com.gtolib.api.wireless.energy.GridView;
import com.gtolib.api.wireless.energy.WirelessGrid;
import com.gtolib.api.wireless.energy.WirelessText;
import com.hepdd.gtmthings.utils.FormatUtil;
import com.suried.gtoutils.schedule.Scope;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.jetbrains.annotations.Nullable;

public final class MonitorDataSources {
    private static final int ㅤࣥࣼࣷ = 15;
    public static final Component ㅤࣹࣳࣷ = Component.translatable("gtocore.monitor.value.no_machine").withStyle(ChatFormatting.GRAY);
    public static final Component ㅤࣲ࣯ࣣ = Component.translatable("gtocore.monitor.value.not_controllable").withStyle(ChatFormatting.GRAY);
    public static final Component ㅤࣲࣦࣻ = Component.translatable("gtocore.monitor.value.enabled").withStyle(ChatFormatting.GREEN);
    public static final ㅤࣰࣤࣻ<?> ㅤࣦࣵࣥ = ㅤࣩࣼࣨ.ㅤࣦࣵࣥ(
        new ㅤࣰࣤࣻ<ㅤࣩࣼࣨ.ㅤࣩࣸࣻ>() {
            private final List<ㅤࣰࣤࣻ.ㅤࣩࣸࣻ> ㅤࣦࣵࣥ = List.of(
                new ㅤࣰࣤࣻ.ㅤࣩࣸࣻ(
                    "eu.storage", ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ.RATIO, "gtocore.monitor.channel.eu.storage", "gtocore.monitor.channel.eu.storage.desc", 20, false, false, false
                ),
                new ㅤࣰࣤࣻ.ㅤࣩࣸࣻ("eu.net", ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ.LINE, "gtocore.monitor.channel.eu.net", "gtocore.monitor.channel.eu.net.desc", 20, false, false, false),
                new ㅤࣰࣤࣻ.ㅤࣩࣸࣻ("eu.tier", ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ.LINE, "gtocore.monitor.channel.eu.tier", "gtocore.monitor.channel.eu.tier.desc", 40, false, false, false),
                new ㅤࣰࣤࣻ.ㅤࣩࣸࣻ(
                    "eu.machines", ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ.LINE, "gtocore.monitor.channel.eu.machines", "gtocore.monitor.channel.eu.machines.desc", 20, false, false, false
                ),
                new ㅤࣰࣤࣻ.ㅤࣩࣸࣻ(
                    "eu.topology",
                    ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ.TOPOLOGY,
                    "gtocore.monitor.channel.eu.topology",
                    "gtocore.monitor.channel.eu.topology.desc",
                    40,
                    false,
                    false,
                    false
                ),
                new ㅤࣰࣤࣻ.ㅤࣩࣸࣻ(
                    "eu.throughput",
                    ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ.SERIES,
                    "gtocore.monitor.channel.eu.throughput",
                    "gtocore.monitor.channel.eu.throughput.desc",
                    20,
                    false,
                    true,
                    false
                ),
                new ㅤࣰࣤࣻ.ㅤࣩࣸࣻ(
                    "eu.storage_series",
                    ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ.SERIES,
                    "gtocore.monitor.channel.eu.storage_series",
                    "gtocore.monitor.channel.eu.storage_series.desc",
                    20,
                    false,
                    true,
                    true
                )
            );

            @Override
            public ResourceLocation ㅤࣦࣵࣥ() {
                return GTOCore.id("eu");
            }

            @Override
            public String ㅤࣺ࣬ࣾ() {
                return "gtocore.monitor.source.eu";
            }

            @Override
            public int ㅤ࣮࣭ࣺ() {
                return -870848;
            }

            @Override
            public List<ㅤࣰࣤࣻ.ㅤࣩࣸࣻ> ㅤ࣯ࣴ࣪() {
                return this.ㅤࣦࣵࣥ;
            }

            public ㅤࣩࣼࣨ.ㅤࣩࣸࣻ ㅤࣺ࣬ࣾ(Scope var1, ㅤࣰࣤࣻ.ㅤ࣯ࣩࣥ var2, ㅤࣰࣤࣻ.ㅤࣩࣸࣻ var3, ㅤࣷࣷࣧ var4) {
                return new ㅤࣩࣼࣨ.ㅤࣩࣸࣻ(var1);
            }

            @Override
            public boolean ㅤࣦࣵࣥ(ㅤࣰࣤࣻ.ㅤ࣯ࣩࣥ var1, ㅤࣰࣤࣻ.ㅤࣩࣸࣻ var2) {
                return !WirelessGrid.accountIfPresent(var1.owner()).isNone();
            }

            @Override
            public Component ㅤࣺ࣬ࣾ(ㅤࣰࣤࣻ.ㅤ࣯ࣩࣥ var1, ㅤࣰࣤࣻ.ㅤࣩࣸࣻ var2) {
                return Component.translatable("gtocore.monitor.value.source_lost.no_grid");
            }

            @Override
            public boolean ㅤࣱࣳࣥ() {
                return true;
            }

            @Nullable
            @Override
            public ㅤ࣬ࣷࣾ ㅤࣦࣵࣥ(ㅤࣰࣤࣻ.ㅤࣩࣸࣻ var1) {
                switch (var1.id()) {
                    case "eu.storage":
                        return new ㅤ࣬ࣷࣾ.ㅤࣩࣻࣤ(
                            0.62F, Component.literal(MonitorDataSources.ㅤࣦࣵࣥ(6200000000L) + " / " + MonitorDataSources.ㅤࣦࣵࣥ(10000000000L) + " EU")
                        );
                    case "eu.net":
                        return new ㅤ࣬ࣷࣾ.ㅤ࣮ࣤ࣪(WirelessText.signedPower(4L * GTValues.V[4], 4), null);
                    case "eu.tier":
                        return new ㅤ࣬ࣷࣾ.ㅤ࣮ࣤ࣪(MonitorDataSources.ㅤࣦࣵࣥ(WirelessText.ㅤࣦࣵࣥ(4), WirelessText.ㅤࣦࣵࣥ(5)), null);
                    case "eu.machines":
                        return new ㅤ࣬ࣷࣾ.ㅤ࣮ࣤ࣪(MonitorDataSources.ㅤࣦࣵࣥ(24, 6), null);
                    case "eu.topology":
                        return new ㅤ࣬ࣷࣾ.ㅤࣺࣸࣽ(
                            new Component[]{GridFormat.bodyName(Level.OVERWORLD), GridFormat.bodyName(Level.NETHER), GridFormat.bodyName(Level.END)},
                            new int[]{0, 1, 0, 2}
                        );
                    case "eu.throughput":
                        return new ㅤ࣬ࣷࣾ.ㅤࣹࣽ࣬(MonitorDataSources.ㅤࣦࣵࣥ(40960L, 16384L, 0L), 1, 20.0, "EU/t", false, null);
                    case "eu.storage_series":
                        return new ㅤ࣬ࣷࣾ.ㅤࣹࣽ࣬(MonitorDataSources.ㅤࣦࣵࣥ(6000000000L, 800000000L, 20000000L), 1, 1.0, "EU", false, null);
                    default:
                        return null;
                }
            }

            @Nullable
            public ㅤ࣬ࣷࣾ ㅤࣦࣵࣥ(ㅤࣰࣤࣻ.ㅤ࣯ࣩࣥ var1, ㅤࣰࣤࣻ.ㅤࣩࣸࣻ var2, ㅤࣷࣷࣧ var3, ㅤࣩࣼࣨ.ㅤࣩࣸࣻ var4) {
                EnergyAccount var5 = WirelessGrid.accountIfPresent(var1.owner());
                if (var5.isNone()) {
                    var4.ㅤࣦࣵࣥ();
                    return new ㅤ࣬ࣷࣾ.ㅤ࣮ࣤ࣪(Component.translatable("gtocore.monitor.value.no_grid").withStyle(ChatFormatting.GRAY), null);
                }

                int var6 = GridClock.second();
                switch (var2.id()) {
                    case "eu.storage":
                        double var25;
                        float var18 = (var25 = var5.ㅤࣲࣶࣥ()) <= 0.0 ? 0.0F : (float)Math.min(1.0, var5.totalStorageDouble() / var25);
                        return new ㅤ࣬ࣷࣾ.ㅤࣩࣻࣤ(
                            var18,
                            Component.literal(
                                FormatUtil.formatBigIntegerNumberOrSic(var5.totalStorage())
                                    + " / "
                                    + FormatUtil.formatBigIntegerNumberOrSic(var5.ㅤ࣭ࣩࣶ())
                                    + " EU"
                            )
                        );
                    case "eu.net":
                        return new ㅤ࣬ࣷࣾ.ㅤ࣮ࣤ࣪(GridReadouts.netNow(var5.ㅤ࣮࣭ࣺ(), var6, var5.ㅤ࣮࣭ࣺ((ResourceKey<Level>)null)), null);
                    case "eu.tier":
                        return new ㅤ࣬ࣷࣾ.ㅤ࣮ࣤ࣪(
                            MonitorDataSources.ㅤࣦࣵࣥ(
                                WirelessText.ㅤࣦࣵࣥ(var5.ㅤ࣮࣭ࣺ(var1.level().dimension())), WirelessText.ㅤࣦࣵࣥ(var5.ㅤ࣮࣭ࣺ((ResourceKey<Level>)null))
                            ),
                            null
                        );
                    case "eu.machines":
                        EnergyAccount.ㅤࣩࣸࣻ var24 = var5.ㅤࣦࣨࣻ();
                        return new ㅤ࣬ࣷࣾ.ㅤ࣮ࣤ࣪(
                            MonitorDataSources.ㅤࣦࣵࣥ(
                                FormattingUtil.formatNumbers(var24.activeConsumers()), FormattingUtil.formatNumbers(var24.activeGenerators())
                            ),
                            null
                        );
                    case "eu.topology":
                        GridSampler var23;
                        (var23 = var4.ㅤࣦࣵࣥ(var5)).ㅤ࣮࣭ࣺ();
                        GridView.TopologyView var27;
                        Component[] var17 = new Component[(var27 = var23.topology()).ㅤ࣮࣭ࣺ().size()];

                        for (int var30 = 0; var30 < var17.length; var30++) {
                            var17[var30] = GridFormat.bodyName(var27.ㅤ࣮࣭ࣺ().get(var30).dimension());
                        }

                        int[] var31 = new int[var27.lines().size() << 1];

                        for (int var32 = 0; var32 < var27.lines().size(); var32++) {
                            var31[var32 << 1] = var27.lines().get(var32).a();
                            var31[(var32 << 1) + 1] = var27.lines().get(var32).b();
                        }

                        return new ㅤ࣬ࣷࣾ.ㅤࣺࣸࣽ(var17, var31);
                    case "eu.storage_series":
                        Galaxy var22;
                        Galaxy var26 = (var22 = var3.galaxy().isEmpty() ? null : Galaxy.get(var3.galaxy())) != null
                            ? var22
                            : MonitorDataSources.ㅤࣦࣵࣥ(var1.level().dimension());
                        int var16 = ㅤࣩࣼࣨ.ㅤࣦࣵࣥ[Math.floorMod(var3.window(), 3)];
                        long var29 = var1.level().getGameTime() / 20L;
                        if (var4.ㅤ࣮࣭ࣺ == -9223372036854775808L || var29 - var4.ㅤ࣮࣭ࣺ >= var16) {
                            BigInteger var13 = BigInteger.ZERO;
                            Iterator var21 = var5.nodes().iterator();

                            while (var21.hasNext()) {
                                GridNode var19;
                                if (MonitorDataSources.ㅤࣦࣵࣥ((var19 = (GridNode)var21.next()).ㅤࣦࣵࣥ()) == var26) {
                                    var13 = var13.add(var19.ㅤࣦࣨࣻ());
                                }
                            }

                            var4.ㅤࣦࣵࣥ(var13);
                            var4.ㅤ࣮࣭ࣺ = var29;
                        }

                        return new ㅤ࣬ࣷࣾ.ㅤࣹࣽ࣬(new ArrayList<>(var4.ㅤࣺ࣬ࣾ), var16, 1.0, "EU", false, null);
                    case "eu.throughput":
                        EnergyStats var8 = var5.ㅤ࣮࣭ࣺ();
                        EnergyStats.Window var9 = var3.window() == 2
                            ? EnergyStats.Window.DAY
                            : (var3.window() == 1 ? EnergyStats.Window.HOUR : EnergyStats.Window.MINUTE);
                        ArrayList var15 = new ArrayList();
                        if (var8 != null) {
                            double[] var10 = var8.ㅤࣦࣵࣥ(var9, true, var6);
                            double[] var11 = var8.ㅤࣦࣵࣥ(var9, false, var6);
                            int var12 = 0;

                            for (int var20 = Math.min(var10.length, var11.length); var12 < var20; var12++) {
                                var15.add(BigDecimal.valueOf(var10[var12] - var11[var12]).toBigInteger());
                            }
                        }

                        int var28 = var3.window() == 2 ? 3600 : (var3.window() == 1 ? 60 : 1);
                        return new ㅤ࣬ࣷࣾ.ㅤࣹࣽ࣬(var15, var28, 20.0, "EU/t", false, null);
                    default:
                        return null;
                }
            }
        }
    );
    public static final ㅤࣰࣤࣻ<?> ㅤࣺ࣬ࣾ = ㅤࣩࣼࣨ.ㅤࣦࣵࣥ(
        new ㅤࣰࣤࣻ.ㅤ࣮ࣤ࣪() {
            private final List<ㅤࣰࣤࣻ.ㅤࣩࣸࣻ> ㅤࣦࣵࣥ = List.of(
                new ㅤࣰࣤࣻ.ㅤࣩࣸࣻ(
                    "cwu.wireless",
                    ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ.RATIO,
                    "gtocore.monitor.channel.cwu.wireless",
                    "gtocore.monitor.channel.cwu.wireless.desc",
                    20,
                    false,
                    false,
                    false
                )
            );

            @Override
            public ResourceLocation ㅤࣦࣵࣥ() {
                return GTOCore.id("cwu");
            }

            @Override
            public String ㅤࣺ࣬ࣾ() {
                return "gtocore.monitor.source.cwu";
            }

            @Override
            public int ㅤ࣮࣭ࣺ() {
                return -5796870;
            }

            @Override
            public List<ㅤࣰࣤࣻ.ㅤࣩࣸࣻ> ㅤ࣯ࣴ࣪() {
                return this.ㅤࣦࣵࣥ;
            }

            @Override
            public boolean ㅤࣦࣵࣥ(ㅤࣰࣤࣻ.ㅤ࣯ࣩࣥ var1, ㅤࣰࣤࣻ.ㅤࣩࣸࣻ var2) {
                return var1.owner() != null && WirelessComputationContainer.ㅤࣺ࣬ࣾ(var1.owner()) != null;
            }

            @Override
            public Component ㅤࣺ࣬ࣾ(ㅤࣰࣤࣻ.ㅤ࣯ࣩࣥ var1, ㅤࣰࣤࣻ.ㅤࣩࣸࣻ var2) {
                return Component.translatable("gtocore.monitor.value.source_lost.no_computation");
            }

            @Override
            public boolean ㅤࣱࣳࣥ() {
                return true;
            }

            @Nullable
            @Override
            public ㅤ࣬ࣷࣾ ㅤࣦࣵࣥ(ㅤࣰࣤࣻ.ㅤࣩࣸࣻ var1) {
                NumberFormat var2 = NumberFormat.getInstance();
                return new ㅤ࣬ࣷࣾ.ㅤࣩࣻࣤ(0.62F, Component.translatable("gtocore.monitor.value.cwu", new Object[]{var2.format(6200L), var2.format(10000L)}));
            }

            @Nullable
            @Override
            public ㅤ࣬ࣷࣾ ㅤࣦࣵࣥ(ㅤࣰࣤࣻ.ㅤ࣯ࣩࣥ var1, ㅤࣰࣤࣻ.ㅤࣩࣸࣻ var2, ㅤࣷࣷࣧ var3, ㅤࣰࣤࣻ.ㅤࣩࣶࣤ var4) {
                WirelessComputationContainer var13;
                if ((var13 = var1.owner() == null ? null : WirelessComputationContainer.ㅤࣺ࣬ࣾ(var1.owner())) == null) {
                    return null;
                }

                long var5 = 0L;
                long var7 = 0L;
                IOpticalComputationProvider[] var14;
                int var16 = (var14 = var13.ㅤࣦࣵࣥ).length;

                for (int var17 = 0; var17 < var16; var17++) {
                    IOpticalComputationProvider var18;
                    long var9 = (var18 = var14[var17]).requestCWU(9223372036854775807L, true);
                    SupercomputingCenterMachine var19;
                    HPCAMachine var20;
                    long var11 = var18 instanceof SupercomputingCenterMachine
                        ? (var19 = (SupercomputingCenterMachine)var18).getAdjustedMaxCWU()
                        : (var18 instanceof HPCAMachine ? (var20 = (HPCAMachine)var18).getHpcaHandler().getMaxCWUt() : var9);
                    var5 = MonitorDataSources.ㅤࣦࣵࣥ(var5, var9);
                    var7 = MonitorDataSources.ㅤࣦࣵࣥ(var7, Math.max(var11, var9));
                }

                NumberFormat var15 = NumberFormat.getInstance();
                return new ㅤ࣬ࣷࣾ.ㅤࣩࣻࣤ(
                    var7 == 0L ? 0.0F : (float)var5 / (float)var7,
                    Component.translatable("gtocore.monitor.value.cwu", new Object[]{var15.format(var5), var15.format(var7)})
                );
            }
        }
    );
    public static final ㅤࣰࣤࣻ<?> ㅤ࣮࣭ࣺ = ㅤࣩࣼࣨ.ㅤࣦࣵࣥ(
        new ㅤࣰࣤࣻ<ㅤࣩࣼࣨ.ㅤࣩࣸࣻ>() {
            private final List<ㅤࣰࣤࣻ.ㅤࣩࣸࣻ> ㅤࣦࣵࣥ = List.of(
                new ㅤࣰࣤࣻ.ㅤࣩࣸࣻ(
                    "mana.storage",
                    ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ.LINE,
                    "gtocore.monitor.channel.mana.storage",
                    "gtocore.monitor.channel.mana.storage.desc",
                    20,
                    false,
                    false,
                    false
                ),
                new ㅤࣰࣤࣻ.ㅤࣩࣸࣻ(
                    "mana.change", ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ.LINE, "gtocore.monitor.channel.mana.change", "gtocore.monitor.channel.mana.change.desc", 20, false, false, false
                ),
                new ㅤࣰࣤࣻ.ㅤࣩࣸࣻ(
                    "mana.storage_series",
                    ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ.SERIES,
                    "gtocore.monitor.channel.mana.storage_series",
                    "gtocore.monitor.channel.mana.storage_series.desc",
                    20,
                    false,
                    true,
                    false
                )
            );

            @Override
            public ResourceLocation ㅤࣦࣵࣥ() {
                return GTOCore.id("mana");
            }

            @Override
            public String ㅤࣺ࣬ࣾ() {
                return "gtocore.monitor.source.mana";
            }

            @Override
            public int ㅤ࣮࣭ࣺ() {
                return -13315148;
            }

            @Override
            public List<ㅤࣰࣤࣻ.ㅤࣩࣸࣻ> ㅤ࣯ࣴ࣪() {
                return this.ㅤࣦࣵࣥ;
            }

            public ㅤࣩࣼࣨ.ㅤࣩࣸࣻ ㅤࣺ࣬ࣾ(Scope var1, ㅤࣰࣤࣻ.ㅤ࣯ࣩࣥ var2, ㅤࣰࣤࣻ.ㅤࣩࣸࣻ var3, ㅤࣷࣷࣧ var4) {
                return new ㅤࣩࣼࣨ.ㅤࣩࣸࣻ(var1);
            }

            @Override
            public boolean ㅤࣦࣵࣥ(ㅤࣰࣤࣻ.ㅤ࣯ࣩࣥ var1, ㅤࣰࣤࣻ.ㅤࣩࣸࣻ var2) {
                return var1.owner() != null && WirelessManaContainer.ㅤࣺ࣬ࣾ(var1.owner()) != null;
            }

            @Override
            public Component ㅤࣺ࣬ࣾ(ㅤࣰࣤࣻ.ㅤ࣯ࣩࣥ var1, ㅤࣰࣤࣻ.ㅤࣩࣸࣻ var2) {
                return Component.translatable("gtocore.monitor.value.source_lost.no_mana");
            }

            @Override
            public boolean ㅤࣱࣳࣥ() {
                return true;
            }

            @Nullable
            @Override
            public ㅤ࣬ࣷࣾ ㅤࣦࣵࣥ(ㅤࣰࣤࣻ.ㅤࣩࣸࣻ var1) {
                if ("mana.storage".equals(var1.id())) {
                    return new ㅤ࣬ࣷࣾ.ㅤ࣮ࣤ࣪(
                        Component.translatable("gtocore.monitor.value.mana", new Object[]{MonitorDataSources.ㅤࣦࣵࣥ(12500000L), MonitorDataSources.ㅤࣦࣵࣥ(12L)}),
                        null
                    );
                } else {
                    return "mana.storage_series".equals(var1.id())
                        ? new ㅤ࣬ࣷࣾ.ㅤࣹࣽ࣬(MonitorDataSources.ㅤࣦࣵࣥ(900000000L, 60000000L, 2000000L), 1, 1.0, "", false, null)
                        : new ㅤ࣬ࣷࣾ.ㅤ࣮ࣤ࣪(Component.translatable("gtocore.monitor.value.mana_change", new Object[]{FormatUtil.formatNumber(1200L)}), null);
                }
            }

            @Nullable
            public ㅤ࣬ࣷࣾ ㅤࣦࣵࣥ(ㅤࣰࣤࣻ.ㅤ࣯ࣩࣥ var1, ㅤࣰࣤࣻ.ㅤࣩࣸࣻ var2, ㅤࣷࣷࣧ var3, ㅤࣩࣼࣨ.ㅤࣩࣸࣻ var4) {
                WirelessManaContainer var5;
                if ((var5 = var1.owner() == null ? null : WirelessManaContainer.ㅤࣺ࣬ࣾ(var1.owner())) == null) {
                    return null;
                }

                BigInteger var13;
                BigInteger var6 = (var13 = var5.getStorage()).divide(BigInteger.valueOf(1000000L));
                if ("mana.storage".equals(var2.id())) {
                    return new ㅤ࣬ࣷࣾ.ㅤ࣮ࣤ࣪(
                        Component.translatable(
                            "gtocore.monitor.value.mana",
                            new Object[]{FormatUtil.formatBigIntegerNumberOrSic(var13), FormatUtil.formatBigIntegerNumberOrSic(var6)}
                        ),
                        null
                    );
                }

                if (!"mana.storage_series".equals(var2.id())) {
                    long var14 = var1.level().getGameTime();
                    long var9 = var13.min(BigInteger.valueOf(9223372036854775807L)).longValue();
                    long var11 = 0L;
                    if (var4.ㅤ࣮࣭ࣺ != -9223372036854775808L && var14 > var4.ㅤ࣮࣭ࣺ) {
                        var11 = (var9 - var4.ㅤࣦࣨࣻ) * 20L / (var14 - var4.ㅤ࣮࣭ࣺ);
                    }

                    var4.ㅤ࣮࣭ࣺ = var14;
                    var4.ㅤࣦࣨࣻ = var9;
                    return new ㅤ࣬ࣷࣾ.ㅤ࣮ࣤ࣪(Component.translatable("gtocore.monitor.value.mana_change", new Object[]{FormatUtil.formatNumber(var11)}), null);
                } else {
                    int var7 = ㅤࣩࣼࣨ.ㅤࣦࣵࣥ[Math.floorMod(var3.window(), 3)];
                    long var8 = var1.level().getGameTime() / 20L;
                    if (var4.ㅤ࣮࣭ࣺ == -9223372036854775808L || var8 - var4.ㅤ࣮࣭ࣺ >= var7) {
                        var4.ㅤࣦࣵࣥ(var13);
                        var4.ㅤ࣮࣭ࣺ = var8;
                    }

                    return new ㅤ࣬ࣷࣾ.ㅤࣹࣽ࣬(new ArrayList<>(var4.ㅤࣺ࣬ࣾ), var7, 1.0, "", false, null);
                }
            }
        }
    );
    public static final ㅤࣰࣤࣻ<?> ME = ㅤࣩࣼࣨ.ㅤࣺ࣬ࣾ(
        new ㅤࣰࣤࣻ<ㅤࣩࣼࣨ.ㅤࣩࣸࣻ>() {
            private final List<ㅤࣰࣤࣻ.ㅤࣩࣸࣻ> ㅤࣦࣵࣥ = List.of(
                new ㅤࣰࣤࣻ.ㅤࣩࣸࣻ(
                    "me.amount", ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ.LINE, "gtocore.monitor.channel.me.amount", "gtocore.monitor.channel.me.amount.desc", 20, true, false, false
                ),
                new ㅤࣰࣤࣻ.ㅤࣩࣸࣻ(
                    "me.amount_series",
                    ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ.SERIES,
                    "gtocore.monitor.channel.me.amount_series",
                    "gtocore.monitor.channel.me.amount_series.desc",
                    20,
                    true,
                    true,
                    false
                ),
                new ㅤࣰࣤࣻ.ㅤࣩࣸࣻ(
                    "me.throughput",
                    ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ.SERIES,
                    "gtocore.monitor.channel.me.throughput",
                    "gtocore.monitor.channel.me.throughput.desc",
                    20,
                    true,
                    true,
                    false
                ),
                new ㅤࣰࣤࣻ.ㅤࣩࣸࣻ("me.cpu", ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ.RATIO, "gtocore.monitor.channel.me.cpu", "gtocore.monitor.channel.me.cpu.desc", 20, false, false, false)
            );

            @Override
            public ResourceLocation ㅤࣦࣵࣥ() {
                return GTOCore.id("me");
            }

            @Override
            public String ㅤࣺ࣬ࣾ() {
                return "gtocore.monitor.source.me";
            }

            @Override
            public int ㅤ࣮࣭ࣺ() {
                return -1541687;
            }

            @Override
            public List<ㅤࣰࣤࣻ.ㅤࣩࣸࣻ> ㅤ࣯ࣴ࣪() {
                return this.ㅤࣦࣵࣥ;
            }

            @Override
            public boolean ㅤࣦࣵࣥ(ServerLevel var1, BlockPos var2, Direction var3) {
                IInWorldGridNodeHost var4;
                return (var4 = GridHelper.getNodeHost(var1, var2)) != null && var4.getGridNode(var3) != null;
            }

            public ㅤࣩࣼࣨ.ㅤࣩࣸࣻ ㅤࣺ࣬ࣾ(Scope var1, ㅤࣰࣤࣻ.ㅤ࣯ࣩࣥ var2, ㅤࣰࣤࣻ.ㅤࣩࣸࣻ var3, ㅤࣷࣷࣧ var4) {
                return new ㅤࣩࣼࣨ.ㅤࣩࣸࣻ(var1);
            }

            @Nullable
            private IGrid ㅤࣦࣵࣥ(ㅤࣰࣤࣻ.ㅤ࣯ࣩࣥ var1) {
                BlockPos var2;
                if ((var2 = var1.ㅤࣦࣵࣥ()) != null && var1.level().isLoaded(var2)) {
                    IInWorldGridNodeHost var4;
                    IGridNode var5;
                    if ((var5 = (var4 = GridHelper.getNodeHost(var1.level(), var2)) == null ? null : var4.getGridNode(var1.panelFace().getOpposite())) != null
                        && var5.getGrid() != null) {
                        UUID var3;
                        return (var3 = var5.getOwningPlayerProfileId()) != null && !ㅤࣲࣸࣳ.ㅤࣦࣵࣥ(var1.level(), var1.owner(), var3) ? null : var5.getGrid();
                    } else {
                        return null;
                    }
                } else {
                    return null;
                }
            }

            @Nullable
            @Override
            public ㅤ࣬ࣷࣾ ㅤࣦࣵࣥ(ㅤࣰࣤࣻ.ㅤࣩࣸࣻ var1) {
                if ("me.cpu".equals(var1.id())) {
                    return new ㅤ࣬ࣷࣾ.ㅤࣩࣻࣤ(0.5F, MonitorDataSources.ㅤࣦࣵࣥ(2, 4, 0, 0));
                }

                AEItemKey var2 = AEItemKey.of(Items.IRON_INGOT);
                switch (var1.id()) {
                    case "me.amount":
                        return new ㅤ࣬ࣷࣾ.ㅤ࣮ࣤ࣪(ㅤࣩ࣯ࣴ.ㅤࣦࣵࣥ(var2.getDisplayName(), var2.formatAmount(12345L, AmountFormat.FULL)), var2);
                    case "me.amount_series":
                        return new ㅤ࣬ࣷࣾ.ㅤࣹࣽ࣬(MonitorDataSources.ㅤࣦࣵࣥ(12000L, 1500L, 40L), 1, 1.0, "", false, var2);
                    case "me.throughput":
                        return new ㅤ࣬ࣷࣾ.ㅤࣹࣽ࣬(MonitorDataSources.ㅤࣦࣵࣥ(0L, 3000L, 0L), 1, 1000.0, "/t", true, var2);
                    default:
                        return null;
                }
            }

            @Nullable
            public ㅤ࣬ࣷࣾ ㅤࣦࣵࣥ(ㅤࣰࣤࣻ.ㅤ࣯ࣩࣥ var1, ㅤࣰࣤࣻ.ㅤࣩࣸࣻ var2, ㅤࣷࣷࣧ var3, ㅤࣩࣼࣨ.ㅤࣩࣸࣻ var4) {
                IGrid var5;
                if ((var5 = this.ㅤࣦࣵࣥ(var1)) == null) {
                    return new ㅤ࣬ࣷࣾ.ㅤ࣮ࣤ࣪(Component.translatable("gtocore.monitor.value.no_me").withStyle(ChatFormatting.GRAY), null);
                }

                if ("me.cpu".equals(var2.id())) {
                    int var16 = 0;
                    int var17 = 0;
                    int var8 = 0;
                    int var15 = 0;
                    UnmodifiableIterator var18 = var5.getCraftingService().getCpus().iterator();

                    while (var18.hasNext()) {
                        ICraftingCPU var10 = (ICraftingCPU)var18.next();
                        var16++;
                        boolean var14;
                        if (var14 = var10.isBusy()) {
                            var17++;
                        }

                        ICraftingCpuSource var20;
                        if (var10 instanceof ICraftingCpuSource
                            && (var20 = (ICraftingCpuSource)var10).gtocore$getSourceMachine() != null
                            && var20.gtocore$getSourceMachine().getController() instanceof MECPUMachine) {
                            var8++;
                            if (var14) {
                                var15++;
                            }
                        }
                    }

                    return new ㅤ࣬ࣷࣾ.ㅤࣩࣻࣤ(var16 == 0 ? 0.0F : (float)var17 / var16, MonitorDataSources.ㅤࣦࣵࣥ(var17, var16, var15, var8));
                } else {
                    AEKey var6;
                    if ((var6 = var3.key()) == null) {
                        return new ㅤ࣬ࣷࣾ.ㅤ࣮ࣤ࣪(Component.translatable("gtocore.monitor.value.pick_item").withStyle(ChatFormatting.GRAY), null);
                    }

                    long var7 = var5.getStorageService().getCachedInventory().get(var6);
                    if ("me.amount".equals(var2.id())) {
                        return new ㅤ࣬ࣷࣾ.ㅤ࣮ࣤ࣪(ㅤࣩ࣯ࣴ.ㅤࣦࣵࣥ(var6.getDisplayName(), var6.formatAmount(var7, AmountFormat.FULL)), var6);
                    }

                    long var9 = var1.level().getGameTime() / 20L;
                    int var13 = ㅤࣩࣼࣨ.ㅤࣦࣵࣥ[Math.floorMod(var3.window(), 3)];
                    if (var4.ㅤ࣮࣭ࣺ == -9223372036854775808L || var9 - var4.ㅤ࣮࣭ࣺ >= var13) {
                        if ("me.amount_series".equals(var2.id())) {
                            var4.ㅤࣦࣵࣥ(BigInteger.valueOf(var7));
                        } else if (var4.ㅤࣦࣨࣻ != -9223372036854775808L && var4.ㅤ࣮࣭ࣺ != -9223372036854775808L) {
                            long var11 = Math.max(1L, (var9 - var4.ㅤ࣮࣭ࣺ) * 20L);
                            var4.ㅤࣦࣵࣥ(BigInteger.valueOf((var7 - var4.ㅤࣦࣨࣻ) * 1000L / var11));
                        }

                        var4.ㅤ࣮࣭ࣺ = var9;
                        var4.ㅤࣦࣨࣻ = var7;
                    }

                    boolean var19;
                    String var12 = (var19 = "me.throughput".equals(var2.id())) ? "/t" : "";
                    return new ㅤ࣬ࣷࣾ.ㅤࣹࣽ࣬(new ArrayList<>(var4.ㅤࣺ࣬ࣾ), var13, var19 ? 1000.0 : 1.0, var12, var19, var6);
                }
            }
        }
    );
    public static final ㅤࣰࣤࣻ.ㅤ࣮ࣤ࣪ MACHINE = ㅤࣩࣼࣨ.ㅤࣺ࣬ࣾ(
        new ㅤࣰࣤࣻ.ㅤ࣮ࣤ࣪() {
            private final List<ㅤࣰࣤࣻ.ㅤࣩࣸࣻ> ㅤࣦࣵࣥ = List.of(
                new ㅤࣰࣤࣻ.ㅤࣩࣸࣻ(
                    "machine.status",
                    ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ.MACHINE,
                    "gtocore.monitor.channel.machine.status",
                    "gtocore.monitor.channel.machine.status.desc",
                    10,
                    false,
                    false,
                    false
                ),
                new ㅤࣰࣤࣻ.ㅤࣩࣸࣻ(
                    "machine.running",
                    ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ.LINE,
                    "gtocore.monitor.channel.machine.running",
                    "gtocore.monitor.channel.machine.running.desc",
                    10,
                    false,
                    false,
                    false
                ),
                new ㅤࣰࣤࣻ.ㅤࣩࣸࣻ(
                    "machine.switch",
                    ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ.TOGGLE,
                    "gtocore.monitor.channel.machine.switch",
                    "gtocore.monitor.channel.machine.switch.desc",
                    10,
                    false,
                    false,
                    false
                ),
                new ㅤࣰࣤࣻ.ㅤࣩࣸࣻ(
                    "machine.progress",
                    ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ.RATIO,
                    "gtocore.monitor.channel.machine.progress",
                    "gtocore.monitor.channel.machine.progress.desc",
                    5,
                    false,
                    false,
                    false
                ),
                new ㅤࣰࣤࣻ.ㅤࣩࣸࣻ(
                    "machine.recipe_type",
                    ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ.LINE,
                    "gtocore.monitor.channel.machine.recipe_type",
                    "gtocore.monitor.channel.machine.recipe_type.desc",
                    20,
                    false,
                    false,
                    false
                ),
                new ㅤࣰࣤࣻ.ㅤࣩࣸࣻ(
                    "machine.energy",
                    ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ.LINE,
                    "gtocore.monitor.channel.machine.energy",
                    "gtocore.monitor.channel.machine.energy.desc",
                    10,
                    false,
                    false,
                    false
                ),
                new ㅤࣰࣤࣻ.ㅤࣩࣸࣻ(
                    "machine.inputs",
                    ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ.LIST,
                    "gtocore.monitor.channel.machine.inputs",
                    "gtocore.monitor.channel.machine.inputs.desc",
                    10,
                    false,
                    false,
                    false
                ),
                new ㅤࣰࣤࣻ.ㅤࣩࣸࣻ(
                    "machine.outputs",
                    ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ.LIST,
                    "gtocore.monitor.channel.machine.outputs",
                    "gtocore.monitor.channel.machine.outputs.desc",
                    10,
                    false,
                    false,
                    false
                )
            );

            @Override
            public ResourceLocation ㅤࣦࣵࣥ() {
                return GTOCore.id("machine");
            }

            @Override
            public String ㅤࣺ࣬ࣾ() {
                return "gtocore.monitor.source.machine";
            }

            @Override
            public int ㅤ࣮࣭ࣺ() {
                return -10497922;
            }

            @Override
            public List<ㅤࣰࣤࣻ.ㅤࣩࣸࣻ> ㅤ࣯ࣴ࣪() {
                return this.ㅤࣦࣵࣥ;
            }

            @Override
            public boolean ㅤࣦࣵࣥ(ServerLevel var1, BlockPos var2, Direction var3) {
                return var1.getBlockEntity(var2) instanceof MetaMachineBlockEntity;
            }

            @Nullable
            @Override
            public ㅤ࣬ࣷࣾ ㅤࣦࣵࣥ(ㅤࣰࣤࣻ.ㅤࣩࣸࣻ var1) {
                switch (var1.id()) {
                    case "machine.status":
                        return new ㅤ࣬ࣷࣾ.ㅤࣺࣾࣴ(
                            new Component[]{
                                Component.translatable("block.gtceu.lv_electric_furnace"),
                                Component.translatable("gtceu.jade.energy_stored", new Object[]{ElectricText.chargeExact(12800L, 16000L)}),
                                Component.translatable("gtceu.jade.progress_sec", new Object[]{2, 3})
                            },
                            0.66F
                        );
                    case "machine.running":
                        return new ㅤ࣬ࣷࣾ.ㅤ࣮ࣤ࣪(ㅤࣰࣶࣾ.ㅤ࣮࣭ࣺ, null);
                    case "machine.switch":
                        return new ㅤ࣬ࣷࣾ.ㅤࣩࣧࣷ(true, MonitorDataSources.ㅤࣲࣦࣻ);
                    case "machine.progress":
                        return new ㅤ࣬ࣷࣾ.ㅤࣩࣻࣤ(0.66F, Component.translatable("gtocore.monitor.value.recipe_progress", new Object[]{"2", "3"}));
                    case "machine.recipe_type":
                        return new ㅤ࣬ࣷࣾ.ㅤ࣮ࣤ࣪(Component.translatable("gtceu.electric_blast_furnace"), null);
                    case "machine.energy":
                        return new ㅤ࣬ࣷࣾ.ㅤ࣮ࣤ࣪(ㅤࣩ࣯ࣴ.ㅤࣦࣵࣥ("gtocore.monitor.label.energy_use", ElectricText.power(120L)), null);
                    case "machine.inputs":
                        return new ㅤ࣬ࣷࣾ.ㅤ࣯࣬ࣾ(
                            List.of(
                                new ㅤ࣬ࣷࣾ.ㅤࣣࣵࣼ(Items.IRON_INGOT.getDescription(), Component.literal("1"), 0, (byte)0, AEItemKey.of(Items.IRON_INGOT)),
                                new ㅤ࣬ࣷࣾ.ㅤࣣࣵࣼ(Items.COAL.getDescription(), Component.literal("2"), 0, (byte)0, AEItemKey.of(Items.COAL))
                            ),
                            Component.empty()
                        );
                    case "machine.outputs":
                        return new ㅤ࣬ࣷࣾ.ㅤ࣯࣬ࣾ(
                            List.of(new ㅤ࣬ࣷࣾ.ㅤࣣࣵࣼ(Items.IRON_BLOCK.getDescription(), Component.literal("1"), 0, (byte)0, AEItemKey.of(Items.IRON_BLOCK))),
                            Component.empty()
                        );
                    default:
                        return null;
                }
            }

            @Nullable
            @Override
            public ㅤ࣬ࣷࣾ ㅤࣦࣵࣥ(ㅤࣰࣤࣻ.ㅤ࣯ࣩࣥ var1, ㅤࣰࣤࣻ.ㅤࣩࣸࣻ var2, ㅤࣷࣷࣧ var3, ㅤࣰࣤࣻ.ㅤࣩࣶࣤ var4) {
                BlockPos var9;
                if ((var9 = var1.ㅤࣦࣵࣥ()) == null || !var1.level().isLoaded(var9)) {
                    return null;
                }

                MetaMachine var10;
                if ((var10 = MonitorDataSources.ㅤࣦࣵࣥ(var1.level(), var9)) == null) {
                    switch (var2.id()) {
                        case "machine.status":
                            return new ㅤ࣬ࣷࣾ.ㅤࣺࣾࣴ(new Component[]{MonitorDataSources.ㅤࣹࣳࣷ}, 0.0F);
                        case "machine.progress":
                            return new ㅤ࣬ࣷࣾ.ㅤࣩࣻࣤ(0.0F, MonitorDataSources.ㅤࣹࣳࣷ);
                        case "machine.inputs":
                        case "machine.outputs":
                            return new ㅤ࣬ࣷࣾ.ㅤ࣯࣬ࣾ(Collections.emptyList(), MonitorDataSources.ㅤࣹࣳࣷ);
                        default:
                            return new ㅤ࣬ࣷࣾ.ㅤ࣮ࣤ࣪(MonitorDataSources.ㅤࣹࣳࣷ, null);
                    }
                } else {
                    switch (var2.id()) {
                        case "machine.status":
                            return ㅤࣣࣨࣨ.ㅤࣦࣵࣥ(var1.level(), var10.getPos());
                        case "machine.running":
                            return new ㅤ࣬ࣷࣾ.ㅤ࣮ࣤ࣪(ㅤࣰࣶࣾ.ㅤࣦࣵࣥ(var10, MonitorDataSources.ㅤࣦࣵࣥ(var1.level(), var10)), null);
                        case "machine.progress":
                        case "machine.energy":
                        case "machine.inputs":
                        case "machine.outputs":
                            RecipeLogic var8;
                            if ((var8 = ㅤࣰࣶࣾ.ㅤࣦࣵࣥ(var10)) == null) {
                                switch (var2.id()) {
                                    case "machine.progress":
                                        return new ㅤ࣬ࣷࣾ.ㅤࣩࣻࣤ(0.0F, ㅤࣰࣶࣾ.ㅤࣺ࣬ࣾ);
                                    case "machine.energy":
                                        return new ㅤ࣬ࣷࣾ.ㅤ࣮ࣤ࣪(ㅤࣰࣶࣾ.ㅤࣺ࣬ࣾ, null);
                                    default:
                                        return new ㅤ࣬ࣷࣾ.ㅤ࣯࣬ࣾ(Collections.emptyList(), ㅤࣰࣶࣾ.ㅤࣺ࣬ࣾ);
                                }
                            } else {
                                switch (var2.id()) {
                                    case "machine.progress":
                                        return ㅤࣰࣶࣾ.ㅤࣦࣵࣥ(var8);
                                    case "machine.energy":
                                        return ㅤࣰࣶࣾ.ㅤࣺ࣬ࣾ(var8);
                                    default:
                                        return ㅤࣰࣶࣾ.ㅤࣦࣵࣥ(var8, "machine.outputs".equals(var2.id()));
                                }
                            }
                        case "machine.recipe_type":
                            if (var10 instanceof IRecipeLogicMachine) {
                                IRecipeLogicMachine var7;
                                return ㅤࣰࣶࣾ.ㅤࣦࣵࣥ(var7 = (IRecipeLogicMachine)var10);
                            }

                            return new ㅤ࣬ࣷࣾ.ㅤ࣮ࣤ࣪(ㅤࣰࣶࣾ.ㅤࣺ࣬ࣾ, null);
                        case "machine.switch":
                            IControllable var6;
                            if ((var6 = MonitorDataSources.ㅤࣦࣵࣥ(var1.level(), var10)) == null) {
                                return new ㅤ࣬ࣷࣾ.ㅤ࣮ࣤ࣪(MonitorDataSources.ㅤࣲ࣯ࣣ, null);
                            }

                            boolean var11 = var6.isWorkingEnabled();
                            return new ㅤ࣬ࣷࣾ.ㅤࣩࣧࣷ(var11, var11 ? MonitorDataSources.ㅤࣲࣦࣻ : ㅤࣰࣶࣾ.ㅤ࣯ࣴ࣪);
                        default:
                            return null;
                    }
                }
            }

            @Override
            public boolean ㅤࣦࣵࣥ(ㅤࣰࣤࣻ.ㅤ࣯ࣩࣥ var1, ㅤࣰࣤࣻ.ㅤࣩࣸࣻ var2, ㅤࣷࣷࣧ var3, ㅤࣰࣤࣻ.ㅤࣩࣶࣤ var4, float var5, float var6) {
                BlockPos var9 = var1.ㅤࣦࣵࣥ();
                if (!"machine.switch".equals(var2.id()) || var9 == null || !var1.level().isLoaded(var9)) {
                    return false;
                }

                MetaMachine var8;
                if ((var8 = MonitorDataSources.ㅤࣦࣵࣥ(var1.level(), var9)) == null) {
                    return false;
                }

                UUID var10;
                if ((var10 = var8.getOwnerUUID()) != null && !ㅤࣲࣸࣳ.ㅤࣦࣵࣥ(var1.level(), var1.owner(), var10)) {
                    return false;
                }

                IControllable var7;
                if ((var7 = MonitorDataSources.ㅤࣦࣵࣥ(var1.level(), var8)) == null) {
                    return false;
                }

                var7.setWorkingEnabled(!var7.isWorkingEnabled());
                return true;
            }
        }
    );
    public static final ㅤࣰࣤࣻ<?> REDSTONE = ㅤࣩࣼࣨ.ㅤࣺ࣬ࣾ(
        new ㅤࣰࣤࣻ.ㅤ࣮ࣤ࣪() {
            private final List<ㅤࣰࣤࣻ.ㅤࣩࣸࣻ> ㅤࣦࣵࣥ = List.of(
                new ㅤࣰࣤࣻ.ㅤࣩࣸࣻ(
                    "redstone.signal",
                    ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ.RATIO,
                    "gtocore.monitor.channel.redstone.signal",
                    "gtocore.monitor.channel.redstone.signal.desc",
                    5,
                    false,
                    false,
                    false
                ),
                new ㅤࣰࣤࣻ.ㅤࣩࣸࣻ(
                    "redstone.output_switch",
                    ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ.TOGGLE,
                    "gtocore.monitor.channel.redstone.output_switch",
                    "gtocore.monitor.channel.redstone.output_switch.desc",
                    10,
                    false,
                    false,
                    false
                ),
                new ㅤࣰࣤࣻ.ㅤࣩࣸࣻ(
                    "redstone.output_level",
                    ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ.LEVEL,
                    "gtocore.monitor.channel.redstone.output_level",
                    "gtocore.monitor.channel.redstone.output_level.desc",
                    10,
                    false,
                    false,
                    false
                )
            );

            @Override
            public ResourceLocation ㅤࣦࣵࣥ() {
                return GTOCore.id("redstone");
            }

            @Override
            public String ㅤࣺ࣬ࣾ() {
                return "gtocore.monitor.source.redstone";
            }

            @Override
            public int ㅤ࣮࣭ࣺ() {
                return -1750963;
            }

            @Override
            public List<ㅤࣰࣤࣻ.ㅤࣩࣸࣻ> ㅤ࣯ࣴ࣪() {
                return this.ㅤࣦࣵࣥ;
            }

            @Override
            public boolean ㅤࣦࣵࣥ(ServerLevel var1, BlockPos var2, Direction var3) {
                return true;
            }

            @Nullable
            private ㅤ࣭ࣧ࣫ ㅤࣦࣵࣥ(ㅤࣰࣤࣻ.ㅤ࣯ࣩࣥ var1) {
                BlockPos var2;
                if ((var2 = var1.panelPos()) == null || var1.panelFace() == null || !var1.level().isLoaded(var2)) {
                    return null;
                }

                BlockEntity var3;
                ㅤ࣭ࣧ࣫ var4;
                return (var3 = var1.level().getBlockEntity(var2)) instanceof ㅤ࣭ࣧ࣫ ? (var4 = (ㅤ࣭ࣧ࣫)var3) : null;
            }

            @Nullable
            @Override
            public ㅤ࣬ࣷࣾ ㅤࣦࣵࣥ(ㅤࣰࣤࣻ.ㅤࣩࣸࣻ var1) {
                switch (var1.id()) {
                    case "redstone.signal":
                        return new ㅤ࣬ࣷࣾ.ㅤࣩࣻࣤ(0.6666667F, Component.literal("10 / 15"));
                    case "redstone.output_switch":
                        return new ㅤ࣬ࣷࣾ.ㅤࣩࣧࣷ(true, Component.translatable("gtocore.monitor.value.redstone_output", new Object[]{15}));
                    case "redstone.output_level":
                        return new ㅤ࣬ࣷࣾ.ㅤࣩࣶࣤ(10, 15, Component.translatable("gtocore.monitor.value.redstone_output", new Object[]{10}));
                    default:
                        return null;
                }
            }

            @Nullable
            @Override
            public ㅤ࣬ࣷࣾ ㅤࣦࣵࣥ(ㅤࣰࣤࣻ.ㅤ࣯ࣩࣥ var1, ㅤࣰࣤࣻ.ㅤࣩࣸࣻ var2, ㅤࣷࣷࣧ var3, ㅤࣰࣤࣻ.ㅤࣩࣶࣤ var4) {
                ㅤ࣭ࣧ࣫ var8 = this.ㅤࣦࣵࣥ(var1);
                BlockPos var10 = var1.ㅤࣦࣵࣥ();
                if (var8 == null || var10 == null) {
                    return null;
                }

                if ("redstone.signal".equals(var2.id())) {
                    int var6 = var1.level().getSignal(var10, var1.panelFace());
                    return new ㅤ࣬ࣷࣾ.ㅤࣩࣻࣤ(var6 / 15.0F, Component.literal(var6 + " / 15"));
                }

                int var5 = var8.ㅤࣺ࣬ࣾ(var1.panelFace());
                MutableComponent var9 = Component.translatable("gtocore.monitor.value.redstone_output", new Object[]{var5});
                switch (var2.id()) {
                    case "redstone.output_switch":
                        return new ㅤ࣬ࣷࣾ.ㅤࣩࣧࣷ(var5 > 0, var9);
                    case "redstone.output_level":
                        return new ㅤ࣬ࣷࣾ.ㅤࣩࣶࣤ(var5, 15, var9);
                    default:
                        return null;
                }
            }

            @Override
            public boolean ㅤࣦࣵࣥ(ㅤࣰࣤࣻ.ㅤ࣯ࣩࣥ var1, ㅤࣰࣤࣻ.ㅤࣩࣸࣻ var2, ㅤࣷࣷࣧ var3, ㅤࣰࣤࣻ.ㅤࣩࣶࣤ var4, float var5, float var6) {
                ㅤ࣭ࣧ࣫ var9;
                if ((var9 = this.ㅤࣦࣵࣥ(var1)) == null) {
                    return false;
                }

                Direction var7 = var1.panelFace();
                switch (var2.id()) {
                    case "redstone.output_switch":
                        return var9.ㅤࣦࣵࣥ(var7, var9.ㅤࣺ࣬ࣾ(var7) > 0 ? 0 : 15);
                    case "redstone.output_level":
                        return var9.ㅤࣦࣵࣥ(var7, Math.round(Math.max(0.0F, Math.min(1.0F, var5)) * 15.0F));
                    default:
                        return false;
                }
            }
        }
    );

    private MonitorDataSources() {
    }

    public static void init() {
    }

    public static List<BigInteger> ㅤࣦࣵࣥ(long var0, long var2, long var4) {
        ArrayList var6 = new ArrayList(24);

        for (int var7 = 0; var7 < 24; var7++) {
            var6.add(BigInteger.valueOf(Math.round(var0 + var2 * Math.sin(var7 / 3.0) + var7 * var4)));
        }

        return var6;
    }

    public static Galaxy ㅤࣦࣵࣥ(ResourceKey<Level> var0) {
        Dimension var1;
        return (var1 = Dimension.getIncludingOrbits(var0)) == null ? Galaxy.NONE : var1.getGalaxy();
    }

    public static String ㅤࣦࣵࣥ(long var0) {
        return FormatUtil.formatBigIntegerNumberOrSic(BigInteger.valueOf(var0));
    }

    public static Component ㅤࣦࣵࣥ(Component var0, Component var1) {
        return ㅤࣩ࣯ࣴ.ㅤࣦࣵࣥ(ㅤࣩ࣯ࣴ.ㅤࣦࣵࣥ("gtocore.monitor.label.eu.dimension", var0), ㅤࣩ࣯ࣴ.ㅤࣦࣵࣥ("gtocore.monitor.label.eu.grid", var1));
    }

    public static Component ㅤࣦࣵࣥ(Object var0, Object var1) {
        return ㅤࣩ࣯ࣴ.ㅤࣦࣵࣥ(
            ㅤࣩ࣯ࣴ.ㅤࣦࣵࣥ("gtocore.monitor.label.eu.consumers", Component.translatable("gtocore.monitor.value.machine_count", new Object[]{var0})),
            ㅤࣩ࣯ࣴ.ㅤࣦࣵࣥ("gtocore.monitor.label.eu.generators", Component.translatable("gtocore.monitor.value.machine_count", new Object[]{var1}))
        );
    }

    public static Component ㅤࣦࣵࣥ(int var0, int var1, int var2, int var3) {
        MutableComponent var4 = ㅤࣩ࣯ࣴ.ㅤࣦࣵࣥ("gtocore.monitor.label.cpu.busy", var0 + " / " + var1);
        return var3 > 0 ? ㅤࣩ࣯ࣴ.ㅤࣦࣵࣥ(var4, ㅤࣩ࣯ࣴ.ㅤࣦࣵࣥ("gtocore.monitor.label.cpu.super", var2 + " / " + var3)) : var4;
    }

    @Nullable
    public static MetaMachine ㅤࣦࣵࣥ(ServerLevel var0, BlockPos var1) {
        BlockEntity var2;
        if ((var2 = var0.getBlockEntity(var1)) instanceof MetaMachineBlockEntity) {
            MetaMachineBlockEntity var3 = (MetaMachineBlockEntity)var2;
            MetaMachine var4;
            IMultiPart var5;
            Iterator var6;
            return (MetaMachine)((var4 = var3.getMetaMachine()) instanceof IMultiPart
                    && (var6 = (var5 = (IMultiPart)var4).getControllers().iterator()).hasNext()
                ? ((IMultiController)var6.next()).self()
                : var4);
        } else {
            return null;
        }
    }

    @Nullable
    public static IControllable ㅤࣦࣵࣥ(ServerLevel var0, MetaMachine var1) {
        BlockEntity var2;
        return (var2 = var0.getBlockEntity(var1.getPos())) == null ? null : GTCapabilityHelper.getControllable(var2, null);
    }

    public static long ㅤࣦࣵࣥ(long var0, long var2) {
        return var2 > 9223372036854775807L - var0 ? 9223372036854775807L : var0 + var2;
    }
}
