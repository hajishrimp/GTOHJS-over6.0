package com.gtolib;

import com.gtolib.api.player.PlayerData;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectList;
import it.unimi.dsi.fastutil.objects.ObjectLists;
import net.minecraft.server.level.ServerPlayer;

public final class ㅤࣺࣩࣻ {
    private static final ObjectArrayList<ㅤࣺࣩࣻ> ㅤࣦࣵࣥ;
    private static final ObjectList<ㅤࣺࣩࣻ> ㅤࣺ࣬ࣾ = ObjectLists.unmodifiable(ㅤࣦࣵࣥ = new ObjectArrayList());
    private final int ㅤ࣮࣭ࣺ;
    private final float ㅤࣦࣨࣻ;
    private final ㅤࣺࣩࣻ.ㅤ࣯ࣩࣥ ㅤ࣯ࣴ࣪;
    private final ㅤࣺࣩࣻ.ㅤࣩࣸࣻ ㅤࣱࣳࣥ;

    private ㅤࣺࣩࣻ(float var1, ㅤࣺࣩࣻ.ㅤ࣯ࣩࣥ var2, ㅤࣺࣩࣻ.ㅤࣩࣸࣻ var3) {
        this.ㅤ࣮࣭ࣺ = ㅤࣦࣵࣥ.size();
        this.ㅤࣦࣨࣻ = var1;
        this.ㅤ࣯ࣴ࣪ = var2;
        this.ㅤࣱࣳࣥ = var3;
        ㅤࣦࣵࣥ.add(this);
    }

    public static ㅤࣺࣩࣻ ㅤࣦࣵࣥ(float var0, ㅤࣺࣩࣻ.ㅤ࣯ࣩࣥ var1, ㅤࣺࣩࣻ.ㅤࣩࣸࣻ var2) {
        return new ㅤࣺࣩࣻ(var0, var1, var2);
    }

    public static ㅤࣺࣩࣻ ㅤࣦࣵࣥ(ㅤࣣࣻ࣪<?> var0) {
        return new ㅤࣺࣩࣻ(0.0F, ㅤࣺࣩࣻ.ㅤ࣯ࣩࣥ.SUM, (var1, var2, var3) -> var2.ㅤࣲ࣯ࣣ().ㅤࣺ࣬ࣾ(var0, var3));
    }

    public static ㅤࣺࣩࣻ ㅤࣦࣵࣥ(ㅤࣣࣻ࣪<?> var0, float var1) {
        return new ㅤࣺࣩࣻ(var1, ㅤࣺࣩࣻ.ㅤ࣯ࣩࣥ.MAX, (var1x, var2, var3) -> var2.ㅤࣲ࣯ࣣ().ㅤࣦࣵࣥ(var0, var3));
    }

    public static ㅤࣺࣩࣻ ㅤࣦࣵࣥ(ㅤࣩ࣭ࣾ var0) {
        return new ㅤࣺࣩࣻ(0.0F, ㅤࣺࣩࣻ.ㅤ࣯ࣩࣥ.ANY, (var1, var2, var3) -> {
            if (var3 > 0.0F) {
                var2.ㅤࣲ࣯ࣣ().ㅤࣦࣵࣥ(var0, true);
            }
        });
    }

    public static ObjectList<ㅤࣺࣩࣻ> ㅤࣦࣵࣥ() {
        return ㅤࣺ࣬ࣾ;
    }

    public int ㅤࣺ࣬ࣾ() {
        return this.ㅤ࣮࣭ࣺ;
    }

    public float ㅤ࣮࣭ࣺ() {
        return this.ㅤࣦࣨࣻ;
    }

    public float ㅤࣦࣵࣥ(float var1, float var2) {
        switch (this.ㅤ࣯ࣴ࣪) {
            case SUM:
                return var1 + var2;
            case MAX:
                return Math.max(var1, var2);
            case ANY:
                if (!(var1 > 0.0F) && !(var2 > 0.0F)) {
                    return 0.0F;
                }

                return 1.0F;
            default:
                throw new MatchException(null, null);
        }
    }

    public void ㅤࣦࣵࣥ(ServerPlayer var1, PlayerData var2, float var3) {
        this.ㅤࣱࣳࣥ.apply(var1, var2, var3);
    }

    public enum ㅤ࣯ࣩࣥ {
        SUM,
        MAX,
        ANY;
    }

    @FunctionalInterface
    public interface ㅤࣩࣸࣻ {
        void apply(ServerPlayer var1, PlayerData var2, float var3);
    }
}
