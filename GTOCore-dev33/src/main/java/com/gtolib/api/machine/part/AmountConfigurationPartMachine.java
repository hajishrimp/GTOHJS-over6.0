package com.gtolib.api.machine.part;

import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity;
import com.gregtechceu.gtceu.api.machine.multiblock.part.TieredPartMachine;
import com.gregtechceu.gtceu.uipro.UIElement;
import com.gregtechceu.gtceu.uipro.elements.NumberField;
import com.gregtechceu.gtceu.uiwidgets.number.NumberSettingPage;
import com.gto.datasynclib.annotations.SaveToDisk;
import com.lowdragmc.lowdraglib.gui.widget.Widget;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.Nullable;

public class AmountConfigurationPartMachine extends TieredPartMachine {
    protected final long ㅤࣺ࣬ࣾ;
    private final long ㅤࣦࣵࣥ;
    @SaveToDisk(defaultValue = "-1")
    protected long current = -1L;

    protected AmountConfigurationPartMachine(MetaMachineBlockEntity var1, int var2, long var3, long var5) {
        super(var1, var2);
        this.ㅤࣦࣵࣥ = var5;
        this.ㅤࣺ࣬ࣾ = var3;
    }

    public Widget createUIWidget() {
        Component var1;
        return (var1 = this.ㅤࣦࣵࣥ()) != null
            ? NumberSettingPage.create(var1, this::ㅤ࣯ࣴ࣪, this::ㅤࣺ࣬ࣾ, () -> this.ㅤࣺ࣬ࣾ, () -> this.ㅤࣦࣵࣥ, NumberField.DEFAULT_STEPS)
            : UIElement.column(162).addChild(NumberField.ofLong(162, this::ㅤ࣯ࣴ࣪, this::ㅤࣺ࣬ࣾ, this.ㅤࣺ࣬ࣾ, this.ㅤࣦࣵࣥ));
    }

    @Nullable
    protected Component ㅤࣦࣵࣥ() {
        return null;
    }

    public boolean canShared() {
        return false;
    }

    private void ㅤࣺ࣬ࣾ(long var1) {
        this.current = var1 < this.ㅤࣺ࣬ࣾ ? this.ㅤࣺ࣬ࣾ : Math.min(var1, this.ㅤࣦࣵࣥ);
        this.ㅤࣦࣵࣥ(this.current);
        this.onChanged();
    }

    protected long ㅤ࣯ࣴ࣪() {
        if (this.current == -1L) {
            this.current = this.ㅤࣦࣵࣥ;
        }

        return this.current;
    }

    protected void ㅤࣦࣵࣥ(long var1) {
    }
}
