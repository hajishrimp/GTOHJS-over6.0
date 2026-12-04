package com.gtolib.mixin.emi.screen;

import appeng.client.gui.me.common.MEStorageScreen;
import com.gtolib.ㅤ࣪࣬ࣴ;
import dev.emi.emi.api.EmiApi;
import dev.emi.emi.api.recipe.EmiRecipe;
import dev.emi.emi.api.widget.RecipeFillButtonWidget;
import dev.emi.emi.widget.RecipeButtonWidget;
import java.util.List;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@OnlyIn(Dist.CLIENT)
@Mixin(RecipeFillButtonWidget.class)
public class RecipeFillButtonWidgetMixin extends RecipeButtonWidget {
    @Unique
    private boolean gto$aeScreen = false;

    public RecipeFillButtonWidgetMixin(int var1, int var2, int var3, int var4, EmiRecipe var5) {
        super(var1, var2, var3, var4, var5);
    }

    @Inject(method = "<init>", at = @At("RETURN"), remap = false)
    private void gto$detectAEScreen(int var1, int var2, EmiRecipe var3, CallbackInfo var4) {
        AbstractContainerScreen var5 = EmiApi.getHandledScreen();
        this.gto$aeScreen = var5 instanceof MEStorageScreen;
    }

    @Inject(method = "getTooltip", at = @At("RETURN"), remap = false, cancellable = true)
    public void getTooltip(int var1, int var2, CallbackInfoReturnable<List<ClientTooltipComponent>> var3) {
        ㅤ࣪࣬ࣴ.ㅤࣦࣵࣥ(this.gto$aeScreen, var3);
    }

    @Inject(method = "mouseClicked", at = @At("HEAD"), remap = false, cancellable = true)
    private void gto$onMouseClicked(int var1, int var2, int var3, CallbackInfoReturnable<Boolean> var4) {
        ㅤ࣪࣬ࣴ.ㅤࣦࣵࣥ(this.gto$aeScreen, this.recipe, var3, var4);
    }
}
