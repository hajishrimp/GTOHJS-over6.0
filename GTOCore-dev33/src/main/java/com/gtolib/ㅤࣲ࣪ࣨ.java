package com.gtolib;

import com.gto.datasynclib.datastream.codec.ValueOps;
import java.util.List;
import net.minecraft.network.FriendlyByteBuf;

public final class ㅤࣲ࣪ࣨ extends ㅤࣶࣳ࣪<ㅤࣲ࣪ࣨ, ㅤࣩ࣭ࣾ> {
    private boolean ㅤࣦࣨࣻ;

    public ㅤࣲ࣪ࣨ(ㅤࣩ࣭ࣾ var1, Runnable var2, boolean var3, boolean var4) {
        super(var1, var2, var3);
        this.ㅤࣦࣨࣻ = var4;
    }

    public boolean ㅤ࣮࣭ࣺ() {
        return this.ㅤࣦࣨࣻ;
    }

    public void ㅤࣺ࣬ࣾ(boolean var1) {
        boolean var2 = this.ㅤࣦࣨࣻ != var1;
        this.ㅤࣦࣨࣻ = var1;
        if (var2) {
            this.ㅤࣺ࣬ࣾ.run();
        }
    }

    private void ㅤࣦࣵࣥ(boolean var1, boolean var2) {
        boolean var3 = this.ㅤ࣮࣭ࣺ != var1 || this.ㅤࣦࣨࣻ != var2;
        this.ㅤ࣮࣭ࣺ = var1;
        this.ㅤࣦࣨࣻ = var2;
        if (var3) {
            this.ㅤࣺ࣬ࣾ.run();
        }
    }

    @Override
    public void ㅤࣦࣵࣥ() {
        this.ㅤࣦࣵࣥ(this.ㅤࣦࣵࣥ.ㅤࣺ࣬ࣾ, this.ㅤࣦࣵࣥ.ㅤ࣮࣭ࣺ);
    }

    public void ㅤࣦࣵࣥ(ㅤࣲ࣪ࣨ var1) {
        this.ㅤࣦࣵࣥ(var1.ㅤ࣮࣭ࣺ, var1.ㅤࣦࣨࣻ);
    }

    @Override
    public void ㅤࣦࣵࣥ(FriendlyByteBuf var1) {
        this.ㅤ࣮࣭ࣺ = var1.readBoolean();
        this.ㅤࣦࣨࣻ = var1.readBoolean();
    }

    @Override
    public void ㅤࣺ࣬ࣾ(FriendlyByteBuf var1) {
        var1.readBoolean();
        boolean var2 = var1.readBoolean();
        if (this.ㅤ࣮࣭ࣺ) {
            this.ㅤࣺ࣬ࣾ(var2);
        }
    }

    @Override
    public void ㅤ࣮࣭ࣺ(FriendlyByteBuf var1) {
        var1.writeBoolean(this.ㅤ࣮࣭ࣺ);
        var1.writeBoolean(this.ㅤࣦࣨࣻ);
    }

    @Override
    public void ㅤࣦࣵࣥ(ValueOps var1, List<Object> var2) {
        this.ㅤࣦࣵࣥ(this.ㅤ࣮࣭ࣺ, var1.getBoolean(var2, 0));
    }

    @Override
    public void ㅤࣺ࣬ࣾ(ValueOps var1, List<Object> var2) {
        var1.addBoolean(var2, this.ㅤࣦࣨࣻ);
    }
}
