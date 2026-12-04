package com.gtolib.monitor;

import com.gregtechceu.gtceu.api.tooltip.TipSpec;
import com.gto.fastcollection.fastutil.O2OOpenCacheHashMap;
import com.gtolib.ㅤࣰࣤࣻ;
import com.gtolib.ㅤ࣯ࣦࣴ;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.util.List;
import java.util.function.Supplier;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import org.jetbrains.annotations.Nullable;

public final class MonitorPanelTypes {
    private static final ObjectArrayList<MonitorPanelType> ㅤࣦࣵࣥ = new ObjectArrayList();
    private static final O2OOpenCacheHashMap<String, MonitorPanelType> ㅤࣺ࣬ࣾ = new O2OOpenCacheHashMap();

    private MonitorPanelTypes() {
    }

    public static MonitorPanelType register(
        String var0,
        ㅤࣰࣤࣻ<?> var1,
        String var2,
        Supplier<? extends Item> var3,
        boolean var4,
        TipSpec var5,
        Component var6,
        List<String> var7,
        List<Component> var8
    ) {
        return ㅤࣦࣵࣥ(new MonitorPanelType((byte)ㅤࣦࣵࣥ.size(), var0, var1, var2, var3, var4, var5, var6, var7, var8, MonitorPanelType.ㅤࣩࣸࣻ.DATA));
    }

    public static MonitorPanelType registerShare(String var0, Supplier<? extends Item> var1, TipSpec var2, List<Component> var3) {
        return ㅤࣦࣵࣥ(
            new MonitorPanelType((byte)ㅤࣦࣵࣥ.size(), var0, ㅤ࣯ࣦࣴ.ㅤࣦࣨࣻ, "", var1, false, var2, Component.empty(), List.of(), var3, MonitorPanelType.ㅤࣩࣸࣻ.SHARE)
        );
    }

    public static MonitorPanelType registerDownload(String var0, ㅤࣰࣤࣻ<?> var1, String var2, Supplier<? extends Item> var3, TipSpec var4, List<Component> var5) {
        return ㅤࣦࣵࣥ(
            new MonitorPanelType((byte)ㅤࣦࣵࣥ.size(), var0, var1, var2, var3, false, var4, Component.empty(), List.of(), var5, MonitorPanelType.ㅤࣩࣸࣻ.DOWNLOAD)
        );
    }

    private static MonitorPanelType ㅤࣦࣵࣥ(MonitorPanelType var0) {
        ㅤࣦࣵࣥ.add(var0);
        ㅤࣺ࣬ࣾ.put(var0.id(), var0);
        return var0;
    }

    public static ObjectArrayList<MonitorPanelType> ㅤࣦࣵࣥ() {
        return ㅤࣦࣵࣥ;
    }

    public static MonitorPanelType ㅤࣦࣵࣥ(int var0) {
        return var0 >= 0 && var0 < ㅤࣦࣵࣥ.size() ? (MonitorPanelType)ㅤࣦࣵࣥ.get(var0) : (MonitorPanelType)ㅤࣦࣵࣥ.get(0);
    }

    @Nullable
    public static MonitorPanelType ㅤࣦࣵࣥ(String var0) {
        return (MonitorPanelType)ㅤࣺ࣬ࣾ.get(var0);
    }
}
