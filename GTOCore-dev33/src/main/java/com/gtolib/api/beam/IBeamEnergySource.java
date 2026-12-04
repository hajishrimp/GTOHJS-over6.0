package com.gtolib.api.beam;

public interface IBeamEnergySource {
    long availableBeamEnergy();

    void consumeBeamEnergy(long var1);
}
