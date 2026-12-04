package com.gtolib.monitor;

import com.gregtechceu.gtceu.api.tooltip.TipSpec;
import com.gtolib.ㅤࣰࣤࣻ;
import com.gtolib.ㅤ࣯ࣦࣴ;
import com.gtolib.ㅤ࣯࣮ࣽ;
import java.util.List;
import java.util.function.Supplier;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.Item;

public record MonitorPanelType(byte index, String id, ㅤࣰࣤࣻ<?> source, String groupKey, Supplier<? extends Item> item, boolean redstone, TipSpec tips, Component requirement, List<String> statusChannels, List<Component> howItWorks, MonitorPanelType.ㅤࣩࣸࣻ role) {
    public MonitorPanelType(byte index, String id, ㅤࣰࣤࣻ<?> source, String groupKey, Supplier<? extends Item> item, boolean redstone, TipSpec tips, Component requirement, List<String> statusChannels, List<Component> howItWorks, MonitorPanelType.ㅤࣩࣸࣻ role) {
        this.index = index;
        this.id = id;
        this.source = source;
        this.groupKey = groupKey;
        this.item = item;
        this.redstone = redstone;
        this.tips = tips;
        this.requirement = requirement;
        this.statusChannels = statusChannels;
        this.howItWorks = howItWorks;
        this.role = role;
    }

    public boolean ㅤࣦࣵࣥ() {
        return this.role == MonitorPanelType.ㅤࣩࣸࣻ.SHARE;
    }

    public boolean ㅤࣺ࣬ࣾ() {
        return this.role == MonitorPanelType.ㅤࣩࣸࣻ.DOWNLOAD;
    }

    public Component ㅤࣦࣵࣥ(Component var1, BlockPos var2) {
        return Component.translatable(this.groupKey, new Object[]{var1, var2.getX(), var2.getY(), var2.getZ()});
    }

    public Component ㅤࣦࣵࣥ(ServerLevel var1, ㅤ࣯࣮ࣽ var2, BlockPos var3, Direction var4) {
        if (this.ㅤࣺ࣬ࣾ()) {
            ㅤ࣯ࣦࣴ.ㅤ࣯ࣩࣥ var7 = var2.ㅤࣱࣳࣥ();
            return Component.translatable(
                this.groupKey, new Object[]{var7 == null ? Component.translatable("gtocore.monitor.download.bound.none") : Component.literal(var7.name())}
            );
        } else {
            BlockPos var6 = var3.relative(var4);
            MutableComponent var5 = var1.isLoaded(var6)
                ? var1.getBlockState(var6).getBlock().getName()
                : Component.translatable("gtocore.monitor.value.unloaded");
            return this.ㅤࣦࣵࣥ(var5, var6);
        }
    }

    public enum ㅤࣩࣸࣻ {
        DATA(true, true),
        SHARE(false, false),
        DOWNLOAD(true, false);

        private final boolean listed;
        private final boolean uploadable;

        ㅤࣩࣸࣻ(boolean var3, boolean var4) {
            this.listed = var3;
            this.uploadable = var4;
        }

        public boolean ㅤࣦࣵࣥ() {
            return this.listed;
        }

        public boolean ㅤࣺ࣬ࣾ() {
            return this.uploadable;
        }
    }
}
