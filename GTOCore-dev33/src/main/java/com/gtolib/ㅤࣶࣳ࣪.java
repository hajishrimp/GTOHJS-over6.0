package com.gtolib;

import com.gto.datasynclib.datastream.codec.ValueOps;
import java.util.List;
import lombok.Generated;
import net.minecraft.network.FriendlyByteBuf;

public abstract class ㅤࣶࣳ࣪<T extends ㅤࣶࣳ࣪<T, D>, D extends ㅤࣣ࣯࣯<T, D>> {
    public final D ㅤࣦࣵࣥ;
    protected final Runnable ㅤࣺ࣬ࣾ;
    protected boolean ㅤ࣮࣭ࣺ;

    protected ㅤࣶࣳ࣪(D var1, Runnable var2, boolean var3) {
        this.ㅤࣦࣵࣥ = (D)var1;
        this.ㅤࣺ࣬ࣾ = var2;
        this.ㅤ࣮࣭ࣺ = var3;
    }

    public void ㅤࣦࣵࣥ(boolean var1) {
        boolean var2 = this.ㅤ࣮࣭ࣺ != var1;
        this.ㅤ࣮࣭ࣺ = var1;
        if (var2) {
            this.ㅤࣺ࣬ࣾ.run();
        }
    }

    public final void ㅤࣦࣵࣥ(ㅤࣶࣳ࣪<?, ?> var1) {
        this.ㅤࣺ࣬ࣾ((T)var1);
    }

    public abstract void ㅤࣦࣵࣥ();

    protected abstract void ㅤࣺ࣬ࣾ(T var1);

    public abstract void ㅤࣦࣵࣥ(FriendlyByteBuf var1);

    public abstract void ㅤࣺ࣬ࣾ(FriendlyByteBuf var1);

    public abstract void ㅤ࣮࣭ࣺ(FriendlyByteBuf var1);

    public abstract void ㅤࣦࣵࣥ(ValueOps var1, List<Object> var2);

    public abstract void ㅤࣺ࣬ࣾ(ValueOps var1, List<Object> var2);

    @Generated
    public boolean ㅤࣺ࣬ࣾ() {
        return this.ㅤ࣮࣭ࣺ;
    }
}
