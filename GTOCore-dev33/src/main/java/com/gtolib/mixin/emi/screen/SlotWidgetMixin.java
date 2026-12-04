package com.gtolib.mixin.emi.screen;

import com.gtolib.ㅤࣣ࣭ࣸ;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import dev.emi.emi.api.stack.EmiIngredient;
import dev.emi.emi.api.widget.SlotWidget;
import java.util.List;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SlotWidget.class)
public abstract class SlotWidgetMixin {
    @Shadow(remap = false)
    public abstract EmiIngredient getStack();

    @WrapMethod(method = "getTooltip", remap = false)
    private List<ClientTooltipComponent> gtolib$wrapGetStack(int var1, int var2, Operation<List<ClientTooltipComponent>> var3) {
        return ㅤࣣ࣭ࣸ.ㅤࣦࣵࣥ(var1, var2, var3);
    }

    @Inject(method = "addSlotTooltip", at = @At("RETURN"), remap = false)
    private void gtolib$onAddSlotTooltip(List<ClientTooltipComponent> var1, CallbackInfo var2) {
        ㅤࣣ࣭ࣸ.ㅤࣦࣵࣥ((SlotWidget)this, var1);
    }
}
