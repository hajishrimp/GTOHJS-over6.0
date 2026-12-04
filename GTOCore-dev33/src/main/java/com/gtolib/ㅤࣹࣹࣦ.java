package com.gtolib;

import com.gregtechceu.gtceu.api.machine.feature.IRecipeLogicMachine;
import com.gregtechceu.gtceu.api.machine.trait.RecipeLogic;
import com.gregtechceu.gtceu.common.data.GTMachines;
import com.gtocore.common.data.GTOMachines;
import com.gtolib.monitor.sources.PowerLossLedger;
import java.lang.StackWalker.Option;
import java.security.ProtectionDomain;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.Nullable;

public class ㅤࣹࣹࣦ extends RecipeLogic {
    private static final StackWalker ㅤࣦࣵࣥ = StackWalker.getInstance(Option.RETAIN_CLASS_REFERENCE);
    private static final ProtectionDomain ㅤࣺ࣬ࣾ = ㅤࣹࣹࣦ.class.getProtectionDomain();
    private static final ProtectionDomain ㅤ࣮࣭ࣺ = GTOMachines.class.getProtectionDomain();
    private static final ProtectionDomain ㅤࣦࣨࣻ = GTMachines.class.getProtectionDomain();
    private int ㅤ࣯ࣴ࣪ = 0;
    private long ㅤࣱࣳࣥ = 0L;

    public ㅤࣹࣹࣦ(IRecipeLogicMachine var1) {
        super(var1);
    }

    public static boolean ㅤࣲ࣮ࣤ() {
        return ㅤࣦࣵࣥ.walk(var0 -> var0.skip(2L).limit(1L).allMatch(var0x -> {
            ProtectionDomain var1;
            return (var1 = var0x.getDeclaringClass().getProtectionDomain()) == ㅤࣺ࣬ࣾ || var1 == ㅤ࣮࣭ࣺ || var1 == ㅤࣦࣨࣻ;
        }));
    }

    public final void setProgress(int var1) {
        if (var1 - this.progress > 0 && !ㅤࣲ࣮ࣤ()) {
            this.resetRecipeLogic();
        } else {
            super.setProgress(var1);
            this.ㅤ࣯ࣴ࣪ = this.progress ^ 16205;
        }
    }

    public final void handleRecipeWorking() {
        try {
            if (ㅤࣥࣽࣾ.ㅤࣦࣵࣥ != this.ㅤࣱࣳࣥ) {
                if (this.lastRecipe != null) {
                    this.duration = this.lastRecipe.duration;
                }

                if (this.ㅤࣱࣳࣥ != 0L && (this.ㅤ࣯ࣴ࣪ ^ 16205) < this.progress) {
                    this.progress = 0;
                }

                super.handleRecipeWorking();
                this.ㅤ࣯ࣴ࣪ = this.progress ^ 16205;
                return;
            }
        } finally {
            this.ㅤࣱࣳࣥ = ㅤࣥࣽࣾ.ㅤࣦࣵࣥ;
        }
    }

    public void interruptRecipe() {
        if (this.status == 3) {
            this.unsubscribe();
        } else {
            super.interruptRecipe();
        }
    }

    public void interruptRecipe(@Nullable Component var1) {
        if (this.status == 3) {
            this.unsubscribe();
        } else {
            super.interruptRecipe(var1);
        }
    }

    public boolean onRecipeFinish() {
        return this.status == 3 ? false : super.onRecipeFinish();
    }

    public void setWorkingEnabled(boolean var1) {
        if (var1 && this.status == 3) {
            PowerLossLedger.ㅤࣦࣵࣥ(this.machine.self());
        }

        super.setWorkingEnabled(var1);
    }
}
