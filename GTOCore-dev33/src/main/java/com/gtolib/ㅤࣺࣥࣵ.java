package com.gtolib;

import com.gtolib.api.beam.BeamRay;
import net.minecraft.world.phys.Vec3;

public final class ㅤࣺࣥࣵ {
    public int ㅤࣦࣵࣥ;
    public int ㅤࣺ࣬ࣾ;
    public int ㅤ࣮࣭ࣺ;
    public double ㅤࣦࣨࣻ;
    private double ㅤ࣯ࣴ࣪;
    private double ㅤࣱࣳࣥ;
    private double ㅤࣥࣼࣷ;
    private double ㅤࣹࣳࣷ;
    private double ㅤࣲ࣯ࣣ;
    private double ㅤࣲࣦࣻ;
    private int ㅤ࣭ࣤࣳ;
    private int ㅤࣰࣥࣳ;
    private int ㅤ࣭ࣩࣶ;

    public void ㅤࣦࣵࣥ(BeamRay var1) {
        Vec3 var2 = var1.origin();
        Vec3 var3 = var1.direction();
        this.ㅤࣦࣵࣥ = ㅤࣦࣵࣥ(var2.x, var3.x);
        this.ㅤࣺ࣬ࣾ = ㅤࣦࣵࣥ(var2.y, var3.y);
        this.ㅤ࣮࣭ࣺ = ㅤࣦࣵࣥ(var2.z, var3.z);
        this.ㅤ࣭ࣤࣳ = var3.x > 0.0 ? 1 : -1;
        this.ㅤࣰࣥࣳ = var3.y > 0.0 ? 1 : -1;
        this.ㅤ࣭ࣩࣶ = var3.z > 0.0 ? 1 : -1;
        this.ㅤࣹࣳࣷ = var3.x == 0.0 ? 1.0 / 0.0 : Math.abs(1.0 / var3.x);
        this.ㅤࣲ࣯ࣣ = var3.y == 0.0 ? 1.0 / 0.0 : Math.abs(1.0 / var3.y);
        this.ㅤࣲࣦࣻ = var3.z == 0.0 ? 1.0 / 0.0 : Math.abs(1.0 / var3.z);
        this.ㅤ࣯ࣴ࣪ = var3.x == 0.0 ? 1.0 / 0.0 : ((var3.x > 0.0 ? this.ㅤࣦࣵࣥ + 1 : this.ㅤࣦࣵࣥ) - var2.x) / var3.x;
        this.ㅤࣱࣳࣥ = var3.y == 0.0 ? 1.0 / 0.0 : ((var3.y > 0.0 ? this.ㅤࣺ࣬ࣾ + 1 : this.ㅤࣺ࣬ࣾ) - var2.y) / var3.y;
        this.ㅤࣥࣼࣷ = var3.z == 0.0 ? 1.0 / 0.0 : ((var3.z > 0.0 ? this.ㅤ࣮࣭ࣺ + 1 : this.ㅤ࣮࣭ࣺ) - var2.z) / var3.z;
        this.ㅤࣦࣨࣻ = 0.0;
    }

    public double ㅤࣦࣵࣥ() {
        return Math.min(this.ㅤ࣯ࣴ࣪, Math.min(this.ㅤࣱࣳࣥ, this.ㅤࣥࣼࣷ));
    }

    public void ㅤࣺ࣬ࣾ() {
        this.ㅤࣦࣨࣻ = this.ㅤࣦࣵࣥ();
        if (this.ㅤ࣯ࣴ࣪ <= this.ㅤࣦࣨࣻ) {
            this.ㅤࣦࣵࣥ = this.ㅤࣦࣵࣥ + this.ㅤ࣭ࣤࣳ;
            this.ㅤ࣯ࣴ࣪ = this.ㅤ࣯ࣴ࣪ + this.ㅤࣹࣳࣷ;
        }

        if (this.ㅤࣱࣳࣥ <= this.ㅤࣦࣨࣻ) {
            this.ㅤࣺ࣬ࣾ = this.ㅤࣺ࣬ࣾ + this.ㅤࣰࣥࣳ;
            this.ㅤࣱࣳࣥ = this.ㅤࣱࣳࣥ + this.ㅤࣲ࣯ࣣ;
        }

        if (this.ㅤࣥࣼࣷ <= this.ㅤࣦࣨࣻ) {
            this.ㅤ࣮࣭ࣺ = this.ㅤ࣮࣭ࣺ + this.ㅤ࣭ࣩࣶ;
            this.ㅤࣥࣼࣷ = this.ㅤࣥࣼࣷ + this.ㅤࣲࣦࣻ;
        }
    }

    private static int ㅤࣦࣵࣥ(double var0, double var2) {
        int var4 = (int)Math.floor(var0);
        return var2 < 0.0 && var0 == var4 ? var4 - 1 : var4;
    }
}
