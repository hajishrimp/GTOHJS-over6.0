package com.gtolib;

import com.gtolib.api.player.attribute.PlayerAttributes;
import net.minecraft.server.level.ServerPlayer;

public final class ㅤࣩ࣭ࣾ extends ㅤࣣ࣯࣯<ㅤࣲ࣪ࣨ, ㅤࣩ࣭ࣾ> {
    public final boolean ㅤࣺ࣬ࣾ;
    public final boolean ㅤ࣮࣭ࣺ;
    private final ㅤࣩ࣭ࣾ.ㅤࣩࣸࣻ ㅤࣦࣨࣻ;

    public ㅤࣩ࣭ࣾ(String var1, boolean var2, boolean var3) {
        this(var1, var2, var3, (var0, var1x, var2x) -> {});
    }

    public ㅤࣩ࣭ࣾ(String var1, boolean var2, boolean var3, ㅤࣩ࣭ࣾ.ㅤࣩࣸࣻ var4) {
        super(var1);
        this.ㅤࣺ࣬ࣾ = var2;
        this.ㅤ࣮࣭ࣺ = var3;
        this.ㅤࣦࣨࣻ = var4;
    }

    public ㅤࣲ࣪ࣨ ㅤࣺ࣬ࣾ(Runnable var1) {
        return new ㅤࣲ࣪ࣨ(this, var1, this.ㅤࣺ࣬ࣾ, this.ㅤ࣮࣭ࣺ);
    }

    @Override
    public void ㅤࣦࣵࣥ(ServerPlayer var1, PlayerAttributes var2) {
        this.ㅤࣦࣨࣻ.apply(var1, var2, var2.ㅤࣦࣵࣥ((ㅤࣣ࣯࣯)this));
    }

    @FunctionalInterface
    public interface ㅤࣩࣸࣻ {
        void apply(ServerPlayer var1, PlayerAttributes var2, ㅤࣲ࣪ࣨ var3);
    }
}
