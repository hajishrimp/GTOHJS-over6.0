package com.gtolib.api.gui;

import com.gregtechceu.gtceu.api.gui.fancy.IFancyConfigurator;
import com.gregtechceu.gtceu.uipro.elements.NumberField;
import com.gregtechceu.gtceu.uiwidgets.number.NumberSettingPage;
import com.gtocore.api.gui.GTOGuiTextures;
import com.gtolib.api.machine.feature.multiblock.IParallelMachine;
import com.lowdragmc.lowdraglib.gui.texture.IGuiTexture;
import com.lowdragmc.lowdraglib.gui.widget.Widget;
import java.util.List;
import net.minecraft.network.chat.Component;

public final class ParallelConfigurator implements IFancyConfigurator {
    private final IParallelMachine ㅤࣦࣵࣥ;

    public ParallelConfigurator(IParallelMachine var1) {
        this.ㅤࣦࣵࣥ = var1;
    }

    public Component getTitle() {
        return Component.translatable("gtceu.machine.parallel_hatch.display");
    }

    public IGuiTexture getIcon() {
        return GTOGuiTextures.PARALLEL;
    }

    public List<Component> getTooltips() {
        Component var1;
        return (var1 = this.ㅤࣦࣵࣥ.getParallelHint()) == null ? super.getTooltips() : List.of(this.getTitle(), var1);
    }

    public Widget createConfigurator() {
        return NumberSettingPage.compact(
            this.ㅤࣦࣵࣥ::getParallel, this.ㅤࣦࣵࣥ::setParallel, this.ㅤࣦࣵࣥ::getMinParallel, this.ㅤࣦࣵࣥ::getMaxParallel, NumberField.DEFAULT_STEPS
        );
    }
}
