package com.gtolib.mixin.mc.client;

import com.gtolib.ㅤࣶ࣮ࣥ;
import com.gtolib.api.rule.RuleManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.layouts.LayoutElement;
import net.minecraft.client.gui.layouts.GridLayout.RowHelper;
import net.minecraft.client.gui.screens.worldselection.CreateWorldScreen;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = CreateWorldScreen.class, priority = 0)
public abstract class CreateWorldScreenMixin implements ㅤࣶ࣮ࣥ {
    @Unique
    private LayoutElement gtolib$createWorldButton;

    @Redirect(
        method = "init",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/gui/layouts/GridLayout$RowHelper;addChild(Lnet/minecraft/client/gui/layouts/LayoutElement;)Lnet/minecraft/client/gui/layouts/LayoutElement;",
            ordinal = 0
        )
    )
    private <T extends LayoutElement> T gtolib$addCreateWorldButton(RowHelper var1, LayoutElement var2) {
        return (T)(this.gtolib$createWorldButton = var1.addChild(var2));
    }

    @Inject(method = "init", at = @At("TAIL"))
    private void gtolib$afterInit(CallbackInfo var1) {
        this.gtolib$refreshCreateWorldButton();
    }

    @Inject(method = "onCreate", at = @At("HEAD"), cancellable = true)
    private void gtolib$checkRules(CallbackInfo var1) {
        if (RuleManager.ㅤࣺ࣬ࣾ(RuleManager.ㅤࣺ࣬ࣾ())) {
            var1.cancel();
            Minecraft.getInstance().stop();
        }
    }

    @Override
    public LayoutElement gtolib$getCreateWorldButton() {
        return this.gtolib$createWorldButton;
    }

    @Override
    public void gtolib$refreshCreateWorldButton() {
        LayoutElement var2 = this.gtolib$createWorldButton;
        if (this.gtolib$createWorldButton instanceof Button) {
            Button var1 = (Button)var2;
            boolean var3 = RuleManager.ㅤࣺ࣬ࣾ(RuleManager.ㅤࣺ࣬ࣾ());
            var1.setMessage(Component.translatable(var3 ? "gtocore.rule.create_save_quit" : "selectWorld.create"));
            var1.setTooltip(
                var3
                    ? Tooltip.create(
                        Component.translatable("gtocore.rule.screen.restart").append("\n").append(Component.translatable("gtocore.rule.quit.tooltip"))
                    )
                    : null
            );
        }
    }
}
