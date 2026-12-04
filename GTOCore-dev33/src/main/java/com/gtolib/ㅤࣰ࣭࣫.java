package com.gtolib;

import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity;
import com.gregtechceu.gtceu.api.gui.fancy.ConfiguratorPanel;
import com.gregtechceu.gtceu.api.gui.fancy.IFancyConfigurator;
import com.gregtechceu.gtceu.api.gui.fancy.IFancyConfiguratorButton.Toggle;
import com.gto.datasynclib.annotations.SaveToDisk;
import com.gtocore.api.gui.GTOGuiTextures;
import com.gtolib.api.annotation.DataGeneratorScanned;
import com.gtolib.api.annotation.language.RegisterLanguage;
import com.gtolib.api.machine.part.AmountConfigurationPartMachine;
import java.util.List;
import lombok.Generated;
import net.minecraft.network.chat.Component;

@DataGeneratorScanned
public final class ㅤࣰ࣭࣫ extends AmountConfigurationPartMachine {
    @RegisterLanguage(cn = "\u72ec\u7acb\u7ebf\u7a0b[%s]", en = "Independent Thread [%s]")
    public static final String ㅤࣦࣵࣥ = "gtocore.machine.independent_thread";
    @RegisterLanguage(cn = "\u5e76\u884c\u91cd\u590d\u914d\u65b9[%s]", en = "Parallel repeated recipes [%s]")
    private static final String ㅤ࣮࣭ࣺ = "gtocore.machine.repeated_recipes";
    @RegisterLanguage(
        cn = "\u72ec\u7acb\u7ebf\u7a0b\u9700\u8981\u5b89\u88c5\u65e0\u7ebf\u80fd\u6e90\u4ed3\u540e\u542f\u7528",
        en = "Wireless energy hatch must be installed to enable independent thread"
    )
    private static final Component ㅤࣦࣨࣻ = Component.translatable("gtocore.machine.wireless_enable");
    @SaveToDisk(defaultValue = "true")
    private boolean repeatedRecipes = true;
    @SaveToDisk(defaultValue = "true")
    private boolean iThread = true;

    public ㅤࣰ࣭࣫(MetaMachineBlockEntity var1, int var2) {
        super(var1, var2, 1L, 1L << var2 - 6);
    }

    public int ㅤࣺ࣬ࣾ() {
        return (int)this.ㅤ࣯ࣴ࣪();
    }

    public void attachConfigurators(ConfiguratorPanel var1) {
        super.attachConfigurators(var1);
        var1.attachConfigurators(
            new IFancyConfigurator[]{
                new Toggle(GTOGuiTextures.REPEAT_OFF, GTOGuiTextures.REPEAT_ON, () -> this.repeatedRecipes, (var1x, var2) -> this.repeatedRecipes = var2)
                    .setTooltipsSupplier(
                        var0 -> List.of(
                            Component.translatable(
                                "gtocore.machine.repeated_recipes", new Object[]{Component.translatable(var0 ? "gtocore.machine.on" : "gtocore.machine.off")}
                            )
                        )
                    )
            }
        );
        var1.attachConfigurators(
            new IFancyConfigurator[]{
                new Toggle(GTOGuiTextures.THREAD_OFF, GTOGuiTextures.THREAD_ON, () -> this.iThread, (var1x, var2) -> this.iThread = var2)
                    .setTooltipsSupplier(
                        var0 -> List.of(
                            Component.translatable(
                                "gtocore.machine.independent_thread", new Object[]{Component.translatable(var0 ? "gtocore.machine.on" : "gtocore.machine.off")}
                            ),
                            ㅤࣦࣨࣻ
                        )
                    )
            }
        );
    }

    @Generated
    public boolean ㅤ࣮࣭ࣺ() {
        return this.repeatedRecipes;
    }

    @Generated
    public boolean ㅤࣦࣨࣻ() {
        return this.iThread;
    }
}
