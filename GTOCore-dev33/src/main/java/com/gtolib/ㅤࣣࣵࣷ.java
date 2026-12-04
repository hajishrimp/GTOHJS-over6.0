package com.gtolib;

import com.gto.datasynclib.datastream.codec.ValueOps;
import java.util.List;
import lombok.Generated;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.util.Mth;

public final class ㅤࣣࣵࣷ extends ㅤࣶࣳ࣪<ㅤࣣࣵࣷ, ㅤࣣࣻ࣪<?>> {
    private float ㅤࣦࣨࣻ;
    private float ㅤ࣯ࣴ࣪;
    private float ㅤࣱࣳࣥ;

    public ㅤࣣࣵࣷ(ㅤࣣࣻ࣪<?> var1, Runnable var2, boolean var3, float var4, float var5, float var6) {
        super(var1, var2, var3);
        this.ㅤࣺ࣬ࣾ(var3, var4, var5, var6);
    }

    @Override
    public void ㅤࣦࣵࣥ(boolean var1) {
        boolean var2 = this.ㅤ࣮࣭ࣺ;
        float var3 = this.ㅤࣱࣳࣥ;
        this.ㅤ࣮࣭ࣺ = var1;
        if (!var1) {
            this.ㅤࣱࣳࣥ = 0.0F;
        } else {
            this.ㅤࣱࣳࣥ = Mth.clamp(this.ㅤࣱࣳࣥ, this.ㅤࣦࣨࣻ, this.ㅤ࣯ࣴ࣪);
        }

        if (var2 != this.ㅤ࣮࣭ࣺ || Float.compare(var3, this.ㅤࣱࣳࣥ) != 0) {
            this.ㅤࣺ࣬ࣾ.run();
        }
    }

    public void ㅤࣦࣵࣥ(float var1, float var2) {
        float var3 = this.ㅤࣦࣨࣻ;
        float var4 = this.ㅤ࣯ࣴ࣪;
        float var5 = this.ㅤࣱࣳࣥ;
        this.ㅤࣦࣨࣻ = Math.min(var1, var2);
        this.ㅤ࣯ࣴ࣪ = Math.max(var1, var2);
        this.ㅤࣱࣳࣥ = Mth.clamp(this.ㅤࣱࣳࣥ, this.ㅤࣦࣨࣻ, this.ㅤ࣯ࣴ࣪);
        if (Float.compare(var3, this.ㅤࣦࣨࣻ) != 0 || Float.compare(var4, this.ㅤ࣯ࣴ࣪) != 0 || Float.compare(var5, this.ㅤࣱࣳࣥ) != 0) {
            this.ㅤࣺ࣬ࣾ.run();
        }
    }

    public float ㅤ࣮࣭ࣺ() {
        return this.ㅤࣱࣳࣥ;
    }

    public int ㅤࣦࣨࣻ() {
        return Mth.floor(this.ㅤࣱࣳࣥ);
    }

    public ㅤࣣࣵࣷ ㅤࣦࣵࣥ(float var1) {
        var1 = Mth.clamp(var1, this.ㅤࣦࣨࣻ, this.ㅤ࣯ࣴ࣪);
        if (Float.compare(this.ㅤࣱࣳࣥ, var1) != 0) {
            this.ㅤࣱࣳࣥ = var1;
            this.ㅤࣺ࣬ࣾ.run();
        }

        return this;
    }

    private void ㅤࣦࣵࣥ(boolean var1, float var2, float var3, float var4) {
        boolean var5 = this.ㅤ࣮࣭ࣺ;
        float var6 = this.ㅤࣦࣨࣻ;
        float var7 = this.ㅤ࣯ࣴ࣪;
        float var8 = this.ㅤࣱࣳࣥ;
        this.ㅤ࣮࣭ࣺ = var1;
        this.ㅤࣦࣨࣻ = Math.min(var2, var3);
        this.ㅤ࣯ࣴ࣪ = Math.max(var2, var3);
        this.ㅤࣱࣳࣥ = Mth.clamp(var4, this.ㅤࣦࣨࣻ, this.ㅤ࣯ࣴ࣪);
        if (!var1) {
            this.ㅤࣱࣳࣥ = 0.0F;
        }

        if (var5 != this.ㅤ࣮࣭ࣺ || Float.compare(var6, this.ㅤࣦࣨࣻ) != 0 || Float.compare(var7, this.ㅤ࣯ࣴ࣪) != 0 || Float.compare(var8, this.ㅤࣱࣳࣥ) != 0) {
            this.ㅤࣺ࣬ࣾ.run();
        }
    }

    private void ㅤࣺ࣬ࣾ(boolean var1, float var2, float var3, float var4) {
        this.ㅤࣦࣵࣥ(var1, var2, var3, var4);
    }

    @Override
    public void ㅤࣦࣵࣥ() {
        this.ㅤࣦࣵࣥ(this.ㅤࣦࣵࣥ.ㅤ࣮࣭ࣺ, this.ㅤࣦࣵࣥ.ㅤࣦࣨࣻ, this.ㅤࣦࣵࣥ.ㅤ࣯ࣴ࣪, this.ㅤࣦࣵࣥ.ㅤࣱࣳࣥ);
    }

    public void ㅤࣦࣵࣥ(ㅤࣣࣵࣷ var1) {
        this.ㅤࣦࣵࣥ(var1.ㅤ࣮࣭ࣺ, var1.ㅤࣦࣨࣻ, var1.ㅤ࣯ࣴ࣪, var1.ㅤࣱࣳࣥ);
    }

    @Override
    public void ㅤࣦࣵࣥ(FriendlyByteBuf var1) {
        this.ㅤ࣮࣭ࣺ = var1.readBoolean();
        this.ㅤ࣯ࣴ࣪ = var1.readFloat();
        this.ㅤࣦࣨࣻ = var1.readFloat();
        this.ㅤࣱࣳࣥ = var1.readFloat();
    }

    @Override
    public void ㅤࣺ࣬ࣾ(FriendlyByteBuf var1) {
        var1.readBoolean();
        var1.readFloat();
        var1.readFloat();
        float var2 = var1.readFloat();
        if (this.ㅤ࣮࣭ࣺ && Float.isFinite(var2)) {
            this.ㅤࣦࣵࣥ(var2);
        }
    }

    @Override
    public void ㅤ࣮࣭ࣺ(FriendlyByteBuf var1) {
        var1.writeBoolean(this.ㅤ࣮࣭ࣺ);
        var1.writeFloat(this.ㅤ࣯ࣴ࣪);
        var1.writeFloat(this.ㅤࣦࣨࣻ);
        var1.writeFloat(this.ㅤࣱࣳࣥ);
    }

    @Override
    public void ㅤࣦࣵࣥ(ValueOps var1, List<Object> var2) {
        this.ㅤࣦࣵࣥ(this.ㅤ࣮࣭ࣺ, var1.getFloat(var2, 0), var1.getFloat(var2, 1), var1.getFloat(var2, 2));
    }

    @Override
    public void ㅤࣺ࣬ࣾ(ValueOps var1, List<Object> var2) {
        var1.addFloat(var2, this.ㅤ࣯ࣴ࣪);
        var1.addFloat(var2, this.ㅤࣦࣨࣻ);
        var1.addFloat(var2, this.ㅤࣱࣳࣥ);
    }

    @Generated
    public float ㅤ࣯ࣴ࣪() {
        return this.ㅤࣦࣨࣻ;
    }

    @Generated
    public float ㅤࣱࣳࣥ() {
        return this.ㅤ࣯ࣴ࣪;
    }
}
