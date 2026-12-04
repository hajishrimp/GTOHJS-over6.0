package com.gtolib.api.beam;

import net.minecraft.world.phys.Vec3;

public record BeamRay(Vec3 origin, Vec3 direction, int wavelength, double refractiveIndex) {
    public BeamRay(Vec3 origin, Vec3 direction, int wavelength, double refractiveIndex) {
        if (Double.isFinite((direction = direction.normalize()).lengthSqr())
            && !(direction.lengthSqr() < 0.5)
            && wavelength > 0
            && Double.isFinite(origin.x)
            && Double.isFinite(origin.y)
            && Double.isFinite(origin.z)
            && Double.isFinite(refractiveIndex)
            && !(refractiveIndex <= 0.0)) {
            this.origin = origin;
            this.direction = direction;
            this.wavelength = wavelength;
            this.refractiveIndex = refractiveIndex;
        } else {
            throw new IllegalArgumentException("Invalid optical ray");
        }
    }

    public Vec3 ㅤࣦࣵࣥ(double var1) {
        return this.origin.add(this.direction.scale(var1));
    }
}
