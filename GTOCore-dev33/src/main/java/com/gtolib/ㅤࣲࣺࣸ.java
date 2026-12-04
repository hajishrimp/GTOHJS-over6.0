package com.gtolib;

import com.gtolib.api.wireless.energy.EnergyAccount;
import com.gtolib.api.wireless.energy.EnergyStats;
import com.gtolib.api.wireless.energy.GridClock;
import com.gtolib.api.wireless.energy.WirelessGrid;
import org.jetbrains.annotations.Nullable;

public final class ㅤࣲࣺࣸ {
    private final EnergyAccount ㅤࣺ࣬ࣾ;
    private double ㅤ࣮࣭ࣺ;
    private double ㅤࣦࣨࣻ;
    private double ㅤ࣯ࣴ࣪;
    int ㅤࣦࣵࣥ = -1;
    @Nullable
    private EnergyStats ㅤࣱࣳࣥ;

    public ㅤࣲࣺࣸ(EnergyAccount var1) {
        this.ㅤࣺ࣬ࣾ = var1;
    }

    @Nullable
    public EnergyStats ㅤࣦࣵࣥ() {
        return this.ㅤࣱࣳࣥ;
    }

    void ㅤࣦࣵࣥ(double var1, double var3) {
        this.ㅤ࣮࣭ࣺ();
        this.ㅤ࣮࣭ࣺ += var1;
        this.ㅤ࣯ࣴ࣪ += var3;
    }

    void ㅤࣦࣵࣥ(double var1) {
        this.ㅤ࣮࣭ࣺ();
        this.ㅤࣦࣨࣻ += var1;
    }

    private void ㅤ࣮࣭ࣺ() {
        if (this.ㅤࣦࣵࣥ != GridClock.second()) {
            this.ㅤࣦࣵࣥ = GridClock.second();
            WirelessGrid.ㅤࣦࣵࣥ(this.ㅤࣺ࣬ࣾ);
        }
    }

    public void ㅤࣺ࣬ࣾ() {
        if (this.ㅤࣱࣳࣥ == null) {
            this.ㅤࣱࣳࣥ = new EnergyStats();
        }

        this.ㅤࣱࣳࣥ.ㅤࣦࣵࣥ(this.ㅤࣦࣵࣥ, this.ㅤ࣮࣭ࣺ, this.ㅤࣦࣨࣻ, this.ㅤ࣯ࣴ࣪);
        this.ㅤ࣮࣭ࣺ = 0.0;
        this.ㅤࣦࣨࣻ = 0.0;
        this.ㅤ࣯ࣴ࣪ = 0.0;
        this.ㅤࣺ࣬ࣾ.ㅤࣱࣳࣥ();
    }
}
