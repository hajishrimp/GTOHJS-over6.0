package com.gtolib;

import com.gtolib.api.beam.BeamRay;
import com.gtolib.api.beam.BeamRoute;
import com.gtolib.api.beam.BeamSignal;
import net.minecraft.world.phys.Vec3;

public final class ㅤࣰࣹࣤ {
    public final ㅤ࣭࣫ࣤ ㅤࣦࣵࣥ;
    private final BeamRoute ㅤࣺ࣬ࣾ;
    private final BeamSignal ㅤ࣮࣭ࣺ = new BeamSignal();

    ㅤࣰࣹࣤ(ㅤ࣭࣫ࣤ var1) {
        this.ㅤࣦࣵࣥ = var1;
        Vec3 var2 = var1.ㅤࣲ࣯ࣣ.ㅤࣦࣨࣻ();
        this.ㅤࣺ࣬ࣾ = var2 == null ? null : BeamRoute.transmit(var1.ㅤࣺ࣬ࣾ, var1.ㅤࣦࣨࣻ, var2, var1.ㅤࣺ࣬ࣾ.wavelength(), var1.ㅤࣺ࣬ࣾ.refractiveIndex());
    }

    public BeamRay ㅤࣦࣵࣥ() {
        return this.ㅤࣦࣵࣥ.ㅤࣺ࣬ࣾ;
    }

    public BeamSignal ㅤࣺ࣬ࣾ() {
        return this.ㅤࣦࣵࣥ.ㅤࣥࣼࣷ;
    }

    public BeamSignal ㅤ࣮࣭ࣺ() {
        if (this.ㅤࣺ࣬ࣾ == null) {
            return this.ㅤࣺ࣬ࣾ();
        }

        this.ㅤࣺ࣬ࣾ.ㅤࣦࣵࣥ(this.ㅤࣺ࣬ࣾ(), this.ㅤ࣮࣭ࣺ, 1.0);
        return this.ㅤ࣮࣭ࣺ;
    }

    public int ㅤࣦࣨࣻ() {
        return this.ㅤࣦࣵࣥ.ㅤࣹࣳࣷ.size();
    }

    public BeamSignal ㅤࣦࣵࣥ(int var1) {
        return ((ㅤ࣭࣫ࣤ)this.ㅤࣦࣵࣥ.ㅤࣹࣳࣷ.get(var1)).ㅤࣱࣳࣥ;
    }

    public void ㅤࣦࣵࣥ(int var1, double var2) {
        ㅤ࣭࣫ࣤ var4;
        (var4 = (ㅤ࣭࣫ࣤ)this.ㅤࣦࣵࣥ.ㅤࣹࣳࣷ.get(var1)).ㅤࣰࣥࣳ.ㅤࣦࣵࣥ(this.ㅤࣺ࣬ࣾ(), var4.ㅤࣱࣳࣥ, var2);
    }
}
