package com.gtolib.api.beam;

import com.gtolib.ㅤࣲࣴ࣪;
import net.minecraft.world.phys.Vec3;

public final class BeamRoute {
    public final BeamRay ㅤࣦࣵࣥ;
    private final double ㅤࣺ࣬ࣾ;
    private final double ㅤ࣮࣭ࣺ;
    private final double ㅤࣦࣨࣻ;

    private BeamRoute(BeamRay var1, Vec3 var2, double var3) {
        this.ㅤࣦࣵࣥ = var1;
        Vec3 var5 = ㅤࣲࣴ࣪.ㅤࣦࣵࣥ(var1.direction());
        double var6 = var2.dot(var5);
        double var8 = var2.dot(var1.direction().cross(var5));
        this.ㅤࣺ࣬ࣾ = var6 * var6 - var8 * var8;
        this.ㅤ࣮࣭ࣺ = var6 * 2.0 * var8;
        this.ㅤࣦࣨࣻ = var3;
    }

    public static BeamRoute transmit(BeamRay var0, Vec3 var1, Vec3 var2, int var3, double var4) {
        BeamRay var6 = new BeamRay(var1, var2, var3, var4);
        return new BeamRoute(var6, ㅤࣲࣴ࣪.ㅤࣦࣵࣥ(ㅤࣲࣴ࣪.ㅤࣦࣵࣥ(var0.direction()), var0.direction(), var6.direction()), 1.0);
    }

    public static BeamRoute ㅤࣦࣵࣥ(BeamRay var0, Vec3 var1, Vec3 var2) {
        BeamRay var3 = new BeamRay(var1, ㅤࣲࣴ࣪.ㅤࣦࣵࣥ(var0.direction(), var2), var0.wavelength(), var0.refractiveIndex());
        return new BeamRoute(var3, ㅤࣲࣴ࣪.ㅤࣦࣵࣥ(ㅤࣲࣴ࣪.ㅤࣦࣵࣥ(var0.direction()), var2), -1.0);
    }

    public void ㅤࣦࣵࣥ(BeamSignal var1, BeamSignal var2, double var3) {
        var2.ㅤࣦࣵࣥ = var1.ㅤࣦࣵࣥ * var3;
        var2.ㅤࣺ࣬ࣾ = (this.ㅤࣺ࣬ࣾ * var1.ㅤࣺ࣬ࣾ - this.ㅤࣦࣨࣻ * this.ㅤ࣮࣭ࣺ * var1.ㅤ࣮࣭ࣺ) * var3;
        var2.ㅤ࣮࣭ࣺ = (this.ㅤ࣮࣭ࣺ * var1.ㅤࣺ࣬ࣾ + this.ㅤࣦࣨࣻ * this.ㅤࣺ࣬ࣾ * var1.ㅤ࣮࣭ࣺ) * var3;
    }
}
