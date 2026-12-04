package com.gtolib.api.gui;

import com.gregtechceu.gtceu.api.gui.fancy.IFancyConfigurator;
import com.gregtechceu.gtceu.uipro.elements.NumberField;
import com.gregtechceu.gtceu.uiwidgets.number.NumberSettingPage;
import com.gtocore.api.gui.GTOGuiTextures;
import com.gtolib.api.machine.feature.IOverclockConfigMachine;
import com.lowdragmc.lowdraglib.gui.texture.IGuiTexture;
import com.lowdragmc.lowdraglib.gui.widget.Widget;
import net.minecraft.network.chat.Component;

public final class OverclockConfigurator implements IFancyConfigurator {
    private final IOverclockConfigMachine ㅤࣦࣵࣥ;

    public OverclockConfigurator(IOverclockConfigMachine var1) {
        this.ㅤࣦࣵࣥ = var1;
    }

    public Component getTitle() {
        return Component.translatable("gtocore.machine.overclock_configurator");
    }

    public IGuiTexture getIcon() {
        return GTOGuiTextures.OVERCLOCK;
    }

    public Widget createConfigurator() {
        return NumberSettingPage.compact(
            this.ㅤࣦࣵࣥ::getOverclockLimit, var1 -> this.ㅤࣦࣵࣥ.setOverclockLimit((int)var1), () -> 1L, () -> 200L, NumberField.DEFAULT_STEPS
        );
    }
}
