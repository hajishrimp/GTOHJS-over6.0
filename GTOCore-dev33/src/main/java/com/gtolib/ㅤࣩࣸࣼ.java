package com.gtolib;

import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.GTValues;
import com.gregtechceu.gtceu.client.renderer.machine.StorageMachineRenderer;
import java.util.Locale;
import java.util.Map;

public final class ㅤࣩࣸࣼ extends StorageMachineRenderer {
    public ㅤࣩࣸࣼ(int var1) {
        super(var1, GTCEu.id("block/machine/quantum_chest"));
        String var2 = "block/casings/voltage/" + GTValues.VN[var1].toLowerCase(Locale.ROOT);
        this.setTextureOverride(
            Map.of(
                "bottom",
                GTCEu.id(var2 + "/bottom"),
                "top",
                GTCEu.id(var2 + "/top"),
                "side",
                GTCEu.id(var2 + "/side"),
                "overlay_screen",
                GTCEu.id("block/multiblock/fusion_reactor/overlay_front")
            )
        );
    }
}
