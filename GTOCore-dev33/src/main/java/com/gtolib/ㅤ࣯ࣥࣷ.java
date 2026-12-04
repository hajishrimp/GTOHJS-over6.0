package com.gtolib;

import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity;
import com.gtolib.api.annotation.DataGeneratorScanned;
import com.gtolib.api.annotation.language.RegisterLanguage;
import com.gtolib.api.machine.part.AmountConfigurationPartMachine;
import net.minecraft.network.chat.Component;

@DataGeneratorScanned
public final class ㅤ࣯ࣥࣷ extends AmountConfigurationPartMachine {
    @RegisterLanguage(cn = "\u8d85\u9891\u65f6\u95f4\u9664\u6570", en = "Divisor of duration")
    private static final Component ㅤࣦࣵࣥ = Component.translatable("gtocore.machine.overclock_hatch.divisor");

    public ㅤ࣯ࣥࣷ(MetaMachineBlockEntity var1, int var2) {
        super(var1, var2, 2L, var2 - 6);
    }

    @Override
    protected Component ㅤࣦࣵࣥ() {
        return ㅤࣦࣵࣥ;
    }

    public double ㅤࣺ࣬ࣾ() {
        return 1.0 / this.ㅤ࣯ࣴ࣪();
    }
}
