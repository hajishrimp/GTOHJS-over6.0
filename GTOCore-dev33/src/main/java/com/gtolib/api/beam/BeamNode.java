package com.gtolib.api.beam;

import net.minecraft.world.phys.Vec3;

public class BeamNode {
    public final double ㅤࣦࣵࣥ;
    public final double ㅤࣺ࣬ࣾ;
    public final double ㅤ࣮࣭ࣺ;
    private final BeamProperties ㅤࣦࣨࣻ;

    public BeamNode(double var1, double var3, double var5, BeamProperties var7) {
        this.ㅤࣦࣵࣥ = var1;
        this.ㅤࣺ࣬ࣾ = var3;
        this.ㅤ࣮࣭ࣺ = var5;
        this.ㅤࣦࣨࣻ = var7;
    }

    public BeamProperties ㅤࣦࣵࣥ() {
        return this.ㅤࣦࣨࣻ;
    }

    public Vec3 ㅤࣺ࣬ࣾ() {
        return new Vec3(this.ㅤࣦࣵࣥ, this.ㅤࣺ࣬ࣾ, this.ㅤ࣮࣭ࣺ);
    }
}
