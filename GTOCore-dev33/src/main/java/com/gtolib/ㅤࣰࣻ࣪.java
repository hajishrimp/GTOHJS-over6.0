package com.gtolib;

import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.Nullable;

public record ㅤࣰࣻ࣪(ResourceLocation id, Set<ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ> accepts, int defaultWidth, int defaultHeight, int minWidth, int minHeight, String nameKey) {
    private static final Map<ResourceLocation, ㅤࣰࣻ࣪> ㅤࣩ࣭ࣨ = new LinkedHashMap<>();
    public static final ㅤࣰࣻ࣪ ㅤࣦࣵࣥ = ㅤࣦࣵࣥ("line", EnumSet.of(ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ.LINE, ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ.RATIO), 8, 2, 3, 1, "gtocore.monitor.card.line");
    public static final ㅤࣰࣻ࣪ ㅤࣺ࣬ࣾ = ㅤࣦࣵࣥ("bar", EnumSet.of(ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ.RATIO), 8, 2, 3, 1, "gtocore.monitor.card.bar");
    public static final ㅤࣰࣻ࣪ ㅤ࣮࣭ࣺ = ㅤࣦࣵࣥ("chart", EnumSet.of(ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ.SERIES), 8, 6, 4, 3, "gtocore.monitor.card.chart");
    public static final ㅤࣰࣻ࣪ ㅤࣦࣨࣻ = ㅤࣦࣵࣥ("topology", EnumSet.of(ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ.TOPOLOGY), 8, 8, 4, 4, "gtocore.monitor.card.topology");
    public static final ㅤࣰࣻ࣪ ㅤ࣯ࣴ࣪ = ㅤࣦࣵࣥ("machine", EnumSet.of(ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ.MACHINE), 8, 8, 4, 3, "gtocore.monitor.card.machine");
    public static final ㅤࣰࣻ࣪ ㅤࣱࣳࣥ = ㅤࣦࣵࣥ("switch", EnumSet.of(ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ.TOGGLE), 4, 2, 2, 1, "gtocore.monitor.card.switch");
    public static final ㅤࣰࣻ࣪ ㅤࣥࣼࣷ = ㅤࣦࣵࣥ("slider", EnumSet.of(ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ.LEVEL), 8, 2, 4, 1, "gtocore.monitor.card.slider");
    public static final ㅤࣰࣻ࣪ ㅤࣹࣳࣷ = ㅤࣦࣵࣥ("list", EnumSet.of(ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ.LIST), 8, 4, 4, 2, "gtocore.monitor.card.list");
    public static final ㅤࣰࣻ࣪ ㅤࣲ࣯ࣣ = ㅤࣦࣵࣥ("panel", EnumSet.noneOf(ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ.class), 8, 6, 1, 1, "gtocore.monitor.card.panel");
    public static final ㅤࣰࣻ࣪ ㅤࣲࣦࣻ = ㅤࣦࣵࣥ("text", EnumSet.noneOf(ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ.class), 8, 2, 1, 1, "gtocore.monitor.card.text");
    public static final ㅤࣰࣻ࣪ ㅤ࣭ࣤࣳ = ㅤࣦࣵࣥ("canvas", EnumSet.noneOf(ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ.class), 8, 6, 1, 1, "gtocore.monitor.card.canvas");
    public static final ㅤࣰࣻ࣪ ㅤࣰࣥࣳ = ㅤࣦࣵࣥ("image", EnumSet.noneOf(ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ.class), 8, 6, 1, 1, "gtocore.monitor.card.image");
    public static final String ㅤ࣭ࣩࣶ = "canvas";
    public static final String ㅤࣹࣦ࣪ = "image";

    public ㅤࣰࣻ࣪(ResourceLocation id, Set<ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ> accepts, int defaultWidth, int defaultHeight, int minWidth, int minHeight, String nameKey) {
        this.id = id;
        this.accepts = accepts;
        this.defaultWidth = defaultWidth;
        this.defaultHeight = defaultHeight;
        this.minWidth = minWidth;
        this.minHeight = minHeight;
        this.nameKey = nameKey;
    }

    private static ㅤࣰࣻ࣪ ㅤࣦࣵࣥ(String var0, Set<ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ> var1, int var2, int var3, int var4, int var5, String var6) {
        ㅤࣰࣻ࣪ var7 = new ㅤࣰࣻ࣪(GTOCore.id(var0), var1, var2, var3, var4, var5, var6);
        ㅤࣩ࣭ࣨ.put(var7.id, var7);
        return var7;
    }

    @Nullable
    public static ㅤࣰࣻ࣪ ㅤࣦࣵࣥ(ResourceLocation var0) {
        return ㅤࣩ࣭ࣨ.get(var0);
    }

    public static Iterable<ㅤࣰࣻ࣪> ㅤࣦࣵࣥ() {
        return ㅤࣩ࣭ࣨ.values();
    }

    public boolean ㅤࣺ࣬ࣾ() {
        return this == ㅤࣲࣦࣻ || this == ㅤ࣭ࣤࣳ || this == ㅤࣰࣥࣳ;
    }

    public String ㅤ࣮࣭ࣺ() {
        if (this == ㅤ࣭ࣤࣳ) {
            return "canvas";
        } else {
            return this == ㅤࣰࣥࣳ ? "image" : "";
        }
    }

    public ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ(String var1) {
        return this != ㅤ࣭ࣤࣳ && this != ㅤࣰࣥࣳ ? ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ.ㅤࣦࣵࣥ.ㅤࣦࣵࣥ(var1, 16, 1, 1) : ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ.ㅤࣦࣵࣥ;
    }

    public Component ㅤࣦࣨࣻ() {
        return Component.translatable(this.nameKey);
    }
}
