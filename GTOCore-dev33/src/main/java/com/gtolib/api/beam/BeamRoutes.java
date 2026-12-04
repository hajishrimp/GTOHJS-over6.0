package com.gtolib.api.beam;

import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.world.phys.Vec3;

public final class BeamRoutes {
    final ObjectArrayList<BeamRoute> ㅤࣦࣵࣥ = new ObjectArrayList(2);

    public void add(BeamRoute var1) {
        this.ㅤࣦࣵࣥ.add(var1);
    }

    public void straight(BeamRay var1, Vec3 var2) {
        this.add(BeamRoute.transmit(var1, var2, var1.direction(), var1.wavelength(), var1.refractiveIndex()));
    }
}
