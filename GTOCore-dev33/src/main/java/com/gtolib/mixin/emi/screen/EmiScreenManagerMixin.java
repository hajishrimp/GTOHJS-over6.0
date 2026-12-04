package com.gtolib.mixin.emi.screen;

import com.gtolib.ㅤ࣭ࣴࣧ;
import com.gtolib.utils.ClientUtil;
import com.llamalad7.mixinextras.sugar.Local;
import dev.emi.emi.api.stack.EmiIngredient;
import dev.emi.emi.api.stack.EmiStack;
import dev.emi.emi.api.stack.EmiStackInteraction;
import dev.emi.emi.config.EmiConfig;
import dev.emi.emi.input.EmiBind;
import dev.emi.emi.runtime.EmiDrawContext;
import dev.emi.emi.runtime.EmiReloadManager;
import dev.emi.emi.screen.EmiScreenBase;
import dev.emi.emi.screen.EmiScreenManager;
import dev.emi.emi.screen.EmiScreenManager.ScreenSpace;
import earth.terrarium.adastra.common.menus.PlanetsMenu;
import java.util.function.Function;
import net.minecraft.client.Minecraft;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EmiScreenManager.class)
public abstract class EmiScreenManagerMixin {
    @Shadow(remap = false)
    private static Minecraft client;
    @Shadow(remap = false)
    public static EmiIngredient pressedStack;
    @Shadow(remap = false)
    public static int lastMouseX;
    @Shadow(remap = false)
    public static int lastMouseY;

    @Overwrite(remap = false)
    public static boolean isDisabled() {
        return !EmiReloadManager.isLoaded() || !EmiConfig.enabled || ClientUtil.ㅤࣺ࣬ࣾ().containerMenu instanceof PlanetsMenu;
    }

    @Shadow(remap = false)
    @Nullable
    public static ScreenSpace getHoveredSpace(int var0, int var1) {
        throw new AssertionError();
    }

    @ModifyVariable(method = "give", at = @At("HEAD"), argsOnly = true, remap = false)
    private static EmiStack gtolib$filledFluidCell(EmiStack var0) {
        return ㅤ࣭ࣴࣧ.ㅤࣦࣵࣥ(var0);
    }

    @Inject(remap = false, method = "mouseClicked", at = @At("HEAD"), cancellable = true)
    private static void onMouseClicked(double var0, double var2, int var4, CallbackInfoReturnable<Boolean> var5) {
        ㅤ࣭ࣴࣧ.ㅤࣦࣵࣥ(client, var0, var2, var4, var5);
    }

    @Redirect(
        remap = false,
        method = "mouseClicked",
        at = @At(value = "INVOKE", target = "Ldev/emi/emi/api/stack/EmiStackInteraction;getStack()Ldev/emi/emi/api/stack/EmiIngredient;", ordinal = 1)
    )
    private static EmiIngredient onMouseClicked1(EmiStackInteraction var0) {
        return ㅤ࣭ࣴࣧ.ㅤࣦࣵࣥ(var0);
    }

    @Inject(remap = false, method = "mouseReleased", at = @At("HEAD"))
    private static void onMouseRleased(double var0, double var2, int var4, CallbackInfoReturnable<Boolean> var5) {
        ㅤ࣭ࣴࣧ.ㅤࣦࣵࣥ(client, var4);
    }

    @Redirect(method = "stackInteraction", at = @At(value = "INVOKE", target = "Ldev/emi/emi/api/EmiApi;isCheatMode()Z", remap = false), remap = false)
    private static boolean nonCheatCallback(
        @Local(argsOnly = true) EmiStackInteraction var0,
        @Local(argsOnly = true) Function<EmiBind, Boolean> var1,
        @Local(name = "ingredient") EmiIngredient var2
    ) {
        return ㅤ࣭ࣴࣧ.ㅤࣦࣵࣥ(client, var0, var1, var2);
    }

    @Inject(remap = false, method = "keyPressed", at = @At(value = "INVOKE", target = "Ldev/emi/emi/api/EmiApi;isCheatMode()Z"), cancellable = true)
    private static void onNonCheatInteractionKey(int var0, int var1, int var2, CallbackInfoReturnable<Boolean> var3) {
        ㅤ࣭ࣴࣧ.ㅤࣦࣵࣥ(client, var0, var1, var3);
    }

    @Inject(remap = false, method = "mouseReleased", at = @At(value = "INVOKE", target = "Ldev/emi/emi/api/EmiApi;isCheatMode()Z"), cancellable = true)
    private static void onNonCheatInteractionMouse(double var0, double var2, int var4, CallbackInfoReturnable<Boolean> var5) {
        ㅤ࣭ࣴࣧ.ㅤࣦࣵࣥ(client, var4, var5);
    }

    @Inject(remap = false, method = "renderCurrentTooltip", at = @At(value = "INVOKE", target = "Ldev/emi/emi/api/EmiApi;isCheatMode()Z"), cancellable = true)
    private static void onNonCheatInteractionTooltip(
        EmiDrawContext var0,
        int var1,
        int var2,
        float var3,
        EmiScreenBase var4,
        CallbackInfo var5,
        @Local(name = "cursor") ItemStack var6,
        @Local(name = "space") ScreenSpace var7
    ) {
        ㅤ࣭ࣴࣧ.ㅤࣦࣵࣥ(var0, var1, var2, var4, var5, var6, var7);
    }
}
