package com.gtolib;

import appeng.api.networking.IGrid;
import appeng.api.stacks.AEItemKey;
import com.gregtechceu.gtceu.utils.FormattingUtil;
import com.gtolib.implant.FaultVision;
import com.gtolib.implant.Implants;
import com.gtolib.implant.RemoteTouch;
import com.gtolib.implant.StockSense;
import com.gtolib.monitor.HudBoard;
import com.gtolib.monitor.HudPanels;
import com.gtolib.monitor.sources.MonitorDataSources;
import com.suried.gtoutils.schedule.Signal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.UUID;
import java.util.function.Function;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import org.jetbrains.annotations.Nullable;

public final class ㅤࣲࣻ࣫ {
    static final Component ㅤ࣮࣭ࣺ = Component.translatable("gtocore.monitor.value.player_offline").withStyle(ChatFormatting.GRAY);
    static final Component ㅤࣦࣨࣻ = Component.translatable("gtocore.implant.value.no_power").withStyle(ChatFormatting.RED);
    private static final Component ㅤ࣯ࣴ࣪ = Component.translatable("gtocore.implant.value.no_fault").withStyle(ChatFormatting.GRAY);
    private static final Component ㅤࣱࣳࣥ = Component.translatable("gtocore.implant.value.no_aim").withStyle(ChatFormatting.GRAY);
    private static final Component ㅤࣥࣼࣷ = Component.translatable("gtocore.implant.value.no_grid").withStyle(ChatFormatting.GRAY);
    static final Component ㅤࣹࣳࣷ = Component.translatable("gtocore.implant.value.no_target").withStyle(ChatFormatting.GRAY);
    static final LinkedHashMap<String, ㅤࣲࣻ࣫.ㅤࣩࣸࣻ> ㅤࣲ࣯ࣣ = new LinkedHashMap<>();
    public static final ㅤࣰࣤࣻ.ㅤ࣮ࣤ࣪ ㅤࣦࣵࣥ = ㅤࣩࣼࣨ.ㅤࣦࣵࣥ(new ㅤࣰࣤࣻ.ㅤ࣮ࣤ࣪() {
        private final List<ㅤࣰࣤࣻ.ㅤࣩࣸࣻ> ㅤࣦࣵࣥ = ㅤࣲࣻ࣫.ㅤࣲ࣯ࣣ.values().stream().map(ㅤࣲࣻ࣫.ㅤࣩࣸࣻ::channel).toList();

        @Override
        public ResourceLocation ㅤࣦࣵࣥ() {
            return GTOCore.id("implant");
        }

        @Override
        public String ㅤࣺ࣬ࣾ() {
            return "gtocore.monitor.source.implant";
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
            ㅤࣲࣻ࣫.ㅤࣩࣸࣻ var4 = ㅤࣲࣻ࣫.ㅤࣲ࣯ࣣ.get(var2.id());
            ServerPlayer var3 = ㅤࣲࣻ࣫.ㅤࣦࣵࣥ(var1);
            return var4 != null && (var3 == null || Implants.ㅤࣺ࣬ࣾ(var3, var4.spec));
        }

        @Override
        public Component ㅤࣺ࣬ࣾ(ㅤࣰࣤࣻ.ㅤ࣯ࣩࣥ var1, ㅤࣰࣤࣻ.ㅤࣩࣸࣻ var2) {
            return Component.translatable("gtocore.monitor.value.source_lost.no_implant");
        }

        @Nullable
        @Override
        public ㅤ࣬ࣷࣾ ㅤࣦࣵࣥ(ㅤࣰࣤࣻ.ㅤࣩࣸࣻ var1) {
            ㅤࣲࣻ࣫.ㅤࣩࣸࣻ var2;
            return (var2 = ㅤࣲࣻ࣫.ㅤࣲ࣯ࣣ.get(var1.id())) == null ? null : var2.preview;
        }

        @Nullable
        @Override
        public Signal ㅤ࣮࣭ࣺ(ㅤࣰࣤࣻ.ㅤ࣯ࣩࣥ var1, ㅤࣰࣤࣻ.ㅤࣩࣸࣻ var2) {
            ㅤࣲࣻ࣫.ㅤࣩࣸࣻ var4 = ㅤࣲࣻ࣫.ㅤࣲ࣯ࣣ.get(var2.id());
            ServerPlayer var3 = ㅤࣲࣻ࣫.ㅤࣦࣵࣥ(var1);
            return var4 != null && var3 != null ? var4.urgent.apply(var3) : null;
        }

        @Nullable
        @Override
        public ㅤ࣬ࣷࣾ ㅤࣦࣵࣥ(ㅤࣰࣤࣻ.ㅤ࣯ࣩࣥ var1, ㅤࣰࣤࣻ.ㅤࣩࣸࣻ var2, ㅤࣷࣷࣧ var3, ㅤࣰࣤࣻ.ㅤࣩࣶࣤ var4) {
            ㅤࣲࣻ࣫.ㅤࣩࣸࣻ var6;
            if ((var6 = ㅤࣲࣻ࣫.ㅤࣲ࣯ࣣ.get(var2.id())) == null) {
                return null;
            } else {
                ServerPlayer var5;
                if ((var5 = ㅤࣲࣻ࣫.ㅤࣦࣵࣥ(var1)) == null) {
                    return new ㅤ࣬ࣷࣾ.ㅤ࣮ࣤ࣪(ㅤࣲࣻ࣫.ㅤ࣮࣭ࣺ, null);
                } else {
                    return Implants.ㅤࣦࣵࣥ(var5, var6.spec) ? var6.sample.apply(var5) : new ㅤ࣬ࣷࣾ.ㅤ࣮ࣤ࣪(ㅤࣲࣻ࣫.ㅤࣦࣨࣻ, null);
                }
            }
        }
    });
    public static final ㅤࣰࣤࣻ.ㅤ࣮ࣤ࣪ ㅤࣺ࣬ࣾ = ㅤࣩࣼࣨ.ㅤࣦࣵࣥ(new ㅤࣰࣤࣻ.ㅤ࣮ࣤ࣪() {
        @Override
        public ResourceLocation ㅤࣦࣵࣥ() {
            return GTOCore.id("implant_remote");
        }

        @Override
        public String ㅤࣺ࣬ࣾ() {
            return "gtocore.monitor.source.implant_remote";
        }

        @Override
        public int ㅤ࣮࣭ࣺ() {
            return -1541687;
        }

        @Override
        public boolean ㅤࣦࣨࣻ() {
            return true;
        }

        @Override
        public List<ㅤࣰࣤࣻ.ㅤࣩࣸࣻ> ㅤ࣯ࣴ࣪() {
            return MonitorDataSources.MACHINE.ㅤ࣯ࣴ࣪();
        }

        @Override
        public boolean ㅤࣦࣵࣥ(ㅤࣰࣤࣻ.ㅤ࣯ࣩࣥ var1, ㅤࣰࣤࣻ.ㅤࣩࣸࣻ var2) {
            ServerPlayer var3;
            return (var3 = ㅤࣲࣻ࣫.ㅤࣦࣵࣥ(var1)) == null || Implants.ㅤࣺ࣬ࣾ(var3, Implants.REMOTE_TOUCH);
        }

        @Override
        public Component ㅤࣺ࣬ࣾ(ㅤࣰࣤࣻ.ㅤ࣯ࣩࣥ var1, ㅤࣰࣤࣻ.ㅤࣩࣸࣻ var2) {
            return Component.translatable("gtocore.monitor.value.source_lost.no_implant");
        }

        @Nullable
        @Override
        public ㅤ࣬ࣷࣾ ㅤࣦࣵࣥ(ㅤࣰࣤࣻ.ㅤࣩࣸࣻ var1) {
            return MonitorDataSources.MACHINE.ㅤࣦࣵࣥ(var1);
        }

        @Nullable
        @Override
        public Signal ㅤ࣮࣭ࣺ(ㅤࣰࣤࣻ.ㅤ࣯ࣩࣥ var1, ㅤࣰࣤࣻ.ㅤࣩࣸࣻ var2) {
            ServerPlayer var3;
            return (var3 = ㅤࣲࣻ࣫.ㅤࣦࣵࣥ(var1)) == null ? null : RemoteTouch.ㅤࣺ࣬ࣾ(var3);
        }

        @Nullable
        @Override
        public ㅤ࣬ࣷࣾ ㅤࣦࣵࣥ(ㅤࣰࣤࣻ.ㅤ࣯ࣩࣥ var1, ㅤࣰࣤࣻ.ㅤࣩࣸࣻ var2, ㅤࣷࣷࣧ var3, ㅤࣰࣤࣻ.ㅤࣩࣶࣤ var4) {
            ServerPlayer var5;
            if ((var5 = ㅤࣲࣻ࣫.ㅤࣦࣵࣥ(var1)) == null) {
                return new ㅤ࣬ࣷࣾ.ㅤ࣮ࣤ࣪(ㅤࣲࣻ࣫.ㅤ࣮࣭ࣺ, null);
            } else if (!Implants.ㅤࣦࣵࣥ(var5, Implants.REMOTE_TOUCH)) {
                return new ㅤ࣬ࣷࣾ.ㅤ࣮ࣤ࣪(ㅤࣲࣻ࣫.ㅤࣦࣨࣻ, null);
            } else {
                return (var1 = ㅤࣦࣵࣥ(var5)) == null ? new ㅤ࣬ࣷࣾ.ㅤࣩࣸࣻ(ㅤࣲࣻ࣫.ㅤࣹࣳࣷ) : MonitorDataSources.MACHINE.ㅤࣦࣵࣥ(var1, var2, var3, var4);
            }
        }

        @Override
        public boolean ㅤࣦࣵࣥ(ㅤࣰࣤࣻ.ㅤ࣯ࣩࣥ var1, ㅤࣰࣤࣻ.ㅤࣩࣸࣻ var2, ㅤࣷࣷࣧ var3, ㅤࣰࣤࣻ.ㅤࣩࣶࣤ var4, float var5, float var6) {
            ServerPlayer var8;
            if ((var8 = ㅤࣲࣻ࣫.ㅤࣦࣵࣥ(var1)) == null || !Implants.ㅤࣦࣵࣥ(var8, Implants.REMOTE_TOUCH, Implants.REMOTE_TOUCH.use())) {
                return false;
            } else {
                ㅤࣰࣤࣻ.ㅤ࣯ࣩࣥ var7;
                if ((var7 = ㅤࣦࣵࣥ(var8)) != null && MonitorDataSources.MACHINE.ㅤࣦࣵࣥ(var7, var2, var3, var4, var5, var6)) {
                    Implants.ㅤࣺ࣬ࣾ(var8, Implants.REMOTE_TOUCH, Implants.REMOTE_TOUCH.use());
                    return true;
                } else {
                    return false;
                }
            }
        }

        @Nullable
        private static ㅤࣰࣤࣻ.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ(ServerPlayer var0) {
            BlockPos var1;
            return (var1 = RemoteTouch.ㅤࣦࣵࣥ(var0)) == null ? null : new ㅤࣰࣤࣻ.ㅤ࣯ࣩࣥ(var0.serverLevel(), var0.getUUID(), var1.above(), Direction.DOWN);
        }
    });

    private ㅤࣲࣻ࣫() {
    }

    public static void ㅤࣦࣵࣥ() {
    }

    private static void ㅤࣦࣵࣥ(ㅤࣰࣤࣻ.ㅤࣩࣸࣻ var0, Implants.Spec var1, Function<ServerPlayer, ㅤ࣬ࣷࣾ> var2, Function<ServerPlayer, Signal> var3, ㅤ࣬ࣷࣾ var4) {
        ㅤࣲ࣯ࣣ.put(var0.id(), new ㅤࣲࣻ࣫.ㅤࣩࣸࣻ(var0, var1, var2, var3, var4));
    }

    @Nullable
    static ServerPlayer ㅤࣦࣵࣥ(ㅤࣰࣤࣻ.ㅤ࣯ࣩࣥ var0) {
        UUID var1;
        return (var1 = var0.owner()) == null ? null : var0.level().getServer().getPlayerList().getPlayer(var1);
    }

    private static ㅤ࣬ࣷࣾ ㅤࣦࣵࣥ(ServerPlayer var0) {
        List var4 = FaultVision.ㅤࣦࣵࣥ(var0);
        ArrayList var1 = new ArrayList(Math.min(var4.size(), 24));

        for (int var2 = 0; var2 < var4.size() && var2 < 24; var2++) {
            FaultVision.ㅤࣩࣸࣻ var3 = (FaultVision.ㅤࣩࣸࣻ)var4.get(var2);
            var1.add(new ㅤ࣬ࣷࣾ.ㅤࣣࣵࣼ(var3.name(), var3.reason(), 0, (byte)3));
        }

        return var1.isEmpty() ? new ㅤ࣬ࣷࣾ.ㅤࣩࣸࣻ(ㅤ࣯ࣴ࣪) : new ㅤ࣬ࣷࣾ.ㅤ࣯࣬ࣾ(var1, ㅤ࣯ࣴ࣪);
    }

    private static ㅤ࣬ࣷࣾ ㅤࣺ࣬ࣾ(ServerPlayer var0) {
        AEItemKey var1;
        if ((var1 = StockSense.ㅤࣦࣵࣥ(var0)) == null) {
            return new ㅤ࣬ࣷࣾ.ㅤࣩࣸࣻ(ㅤࣱࣳࣥ);
        }

        IGrid var5;
        if ((var5 = ㅤ࣯ࣶࣺ.ㅤࣦࣵࣥ(var0)) == null) {
            return new ㅤ࣬ࣷࣾ.ㅤ࣮ࣤ࣪(ㅤࣥࣼࣷ, var1);
        }

        long var3 = var5.getStorageService().getCachedInventory().get(var1);
        boolean var6 = var5.getCraftingService().isCraftable(var1);
        String var2 = FormattingUtil.formatNumbers(var3);
        return new ㅤ࣬ࣷࣾ.ㅤ࣮ࣤ࣪(
            ㅤࣩ࣯ࣴ.ㅤࣦࣵࣥ(var1.getDisplayName(), var6 ? Component.translatable("gtocore.implant.value.stock_craftable", new Object[]{var2}) : var2), var1
        );
    }

    static {
        ㅤࣦࣵࣥ(
            new ㅤࣰࣤࣻ.ㅤࣩࣸࣻ(
                "implant.faults",
                ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ.LIST,
                "gtocore.monitor.channel.implant.faults",
                "gtocore.monitor.channel.implant.faults.desc",
                20,
                false,
                false,
                false
            ),
            Implants.FAULT_VISION,
            ㅤࣲࣻ࣫::ㅤࣦࣵࣥ,
            FaultVision::ㅤࣺ࣬ࣾ,
            new ㅤ࣬ࣷࣾ.ㅤ࣯࣬ࣾ(Collections.emptyList(), ㅤ࣯ࣴ࣪)
        );
        ㅤࣦࣵࣥ(
            new ㅤࣰࣤࣻ.ㅤࣩࣸࣻ(
                "implant.stock", ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ.LINE, "gtocore.monitor.channel.implant.stock", "gtocore.monitor.channel.implant.stock.desc", 10, false, false, false
            ),
            Implants.STOCK_SENSE,
            ㅤࣲࣻ࣫::ㅤࣺ࣬ࣾ,
            StockSense::ㅤࣺ࣬ࣾ,
            new ㅤ࣬ࣷࣾ.ㅤ࣮ࣤ࣪(ㅤࣱࣳࣥ, null)
        );
        ㅤࣺࣣࣻ.ㅤࣩࣶࣤ var0 = ㅤࣺࣣࣻ.ㅤࣩࣶࣤ.ㅤࣦࣵࣥ(GTOCore.id("implant"));
        ㅤࣺࣣࣻ.ㅤࣩࣶࣤ var1 = ㅤࣺࣣࣻ.ㅤࣩࣶࣤ.ㅤࣦࣵࣥ(GTOCore.id("implant_remote"));
        HudPanels.ㅤࣦࣵࣥ(
            "implant_faults",
            Collections.singletonList(new HudBoard.Entry(new ㅤࣺࣣࣻ.ㅤࣩࣸࣻ(-1, ㅤࣰࣻ࣪.ㅤࣹࣳࣷ.id(), var0, "implant.faults", -10, 40, 10, 5, ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ.ㅤࣦࣵࣥ), 2))
        );
        HudPanels.ㅤࣦࣵࣥ(
            "implant_stock",
            Collections.singletonList(new HudBoard.Entry(new ㅤࣺࣣࣻ.ㅤࣩࣸࣻ(-1, ㅤࣰࣻ࣪.ㅤࣦࣵࣥ.id(), var0, "implant.stock", 0, -60, 10, 1, ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ.ㅤࣦࣵࣥ), 7))
        );
        HudPanels.ㅤࣦࣵࣥ(
            "implant_remote",
            List.of(
                new HudBoard.Entry(new ㅤࣺࣣࣻ.ㅤࣩࣸࣻ(-1, ㅤࣰࣻ࣪.ㅤ࣯ࣴ࣪.id(), var1, "machine.status", -10, -40, 9, 4, ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ.ㅤࣦࣵࣥ), 5),
                new HudBoard.Entry(new ㅤࣺࣣࣻ.ㅤࣩࣸࣻ(-1, ㅤࣰࣻ࣪.ㅤࣱࣳࣥ.id(), var1, "machine.switch", -10, 20, 4, 2, ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ.ㅤࣦࣵࣥ), 5)
            )
        );
    }

    record ㅤࣩࣸࣻ(ㅤࣰࣤࣻ.ㅤࣩࣸࣻ channel, Implants.Spec spec, Function<ServerPlayer, ㅤ࣬ࣷࣾ> sample, Function<ServerPlayer, Signal> urgent, ㅤ࣬ࣷࣾ preview) {
        ㅤࣩࣸࣻ(ㅤࣰࣤࣻ.ㅤࣩࣸࣻ channel, Implants.Spec spec, Function<ServerPlayer, ㅤ࣬ࣷࣾ> sample, Function<ServerPlayer, Signal> urgent, ㅤ࣬ࣷࣾ preview) {
            this.channel = channel;
            this.spec = spec;
            this.sample = sample;
            this.urgent = urgent;
            this.preview = preview;
        }
    }
}
