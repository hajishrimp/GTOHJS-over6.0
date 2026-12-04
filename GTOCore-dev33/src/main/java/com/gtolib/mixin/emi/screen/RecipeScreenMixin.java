package com.gtolib.mixin.emi.screen;

import com.gtolib.ㅤࣺࣺࣵ;
import dev.emi.emi.api.recipe.EmiRecipe;
import dev.emi.emi.api.recipe.EmiRecipeCategory;
import dev.emi.emi.screen.RecipeScreen;
import dev.emi.emi.screen.WidgetGroup;
import dev.ftb.mods.ftblibrary.ui.ScreenWrapper;
import java.util.List;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(RecipeScreen.class)
public abstract class RecipeScreenMixin extends Screen {
    @Shadow(remap = false)
    private List<WidgetGroup> currentPage;
    @Unique
    private ScreenWrapper gtocore$oldQuest = null;

    protected RecipeScreenMixin(Component var1) {
        super(var1);
    }

    @Inject(method = "<init>", at = @At("TAIL"), remap = false)
    public void hookInit(AbstractContainerScreen<?> var1, Map<EmiRecipeCategory, List<EmiRecipe>> var2, CallbackInfo var3) {
        Screen var4;
        if ((var4 = Minecraft.getInstance().screen) instanceof ScreenWrapper) {
            ScreenWrapper var5 = (ScreenWrapper)var4;
            this.gtocore$oldQuest = var5;
        }
    }

    @Inject(method = "onClose", at = @At("HEAD"), cancellable = true)
    public void onClose(CallbackInfo var1) {
        ㅤࣺࣺࣵ.ㅤࣦࣵࣥ(this.gtocore$oldQuest, var1);
    }

    @Inject(method = "keyPressed", at = @At("HEAD"), cancellable = true)
    private void initKeyPressed(int var1, int var2, int var3, CallbackInfoReturnable<Boolean> var4) {
        ㅤࣺࣺࣵ.ㅤࣦࣵࣥ(this.currentPage, var1, var2, var3, var4);
    }
}
