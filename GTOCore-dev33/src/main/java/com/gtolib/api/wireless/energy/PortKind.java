package com.gtolib.api.wireless.energy;

import com.gtocore.config.GTORules;
import java.util.function.IntSupplier;

public enum PortKind {
    HATCH(() -> 0),
    RECEIVE_COVER(() -> 0),
    INTERFACE(() -> 100),
    GENERATOR_ARRAY(() -> GTORules.GENERATOR_ARRAY_LOSS.ㅤࣦࣵࣥ() * 10),
    INTERFACE_HATCH(() -> 0),
    CHARGER(() -> 0),
    HARMONY(() -> 0),
    TRADE(() -> 0),
    TIME_TWISTER(() -> 0),
    IMPLANT(() -> 0);

    private final IntSupplier extraLoss;

    PortKind(IntSupplier var3) {
        this.extraLoss = var3;
    }

    int ㅤࣦࣵࣥ() {
        return this.extraLoss.getAsInt();
    }
}
