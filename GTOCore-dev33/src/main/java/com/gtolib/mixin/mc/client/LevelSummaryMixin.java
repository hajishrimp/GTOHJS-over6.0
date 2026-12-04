package com.gtolib.mixin.mc.client;

import com.gtolib.ㅤࣩ࣯ࣧ;
import com.gtolib.ㅤࣱࣾ࣫;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.HoverEvent;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.HoverEvent.Action;
import net.minecraft.world.level.LevelSettings;
import net.minecraft.world.level.storage.LevelSummary;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = LevelSummary.class, priority = 0)
public class LevelSummaryMixin {
    @Shadow
    @Final
    private LevelSettings f_78344_;

    @Redirect(method = "createInfo", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/storage/LevelSummary;hasCheats()Z"))
    private boolean gtolib$redirectHasCheats(LevelSummary var1, @Local MutableComponent var2) {
        if (((ㅤࣩ࣯ࣧ)this.f_78344_).gto$isSrm()) {
            var2.append(", ").append(Component.translatable("selectWorld.self_restraint_mode.enabled").withStyle(ChatFormatting.RED));
            return false;
        } else {
            return var1.hasCheats();
        }
    }

    @Inject(method = "createInfo", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/storage/LevelSummary;isExperimental()Z"))
    private void gtolib$injectDifficultyInfo(CallbackInfoReturnable<Component> var1, @Local MutableComponent var2) {
        ㅤࣱࣾ࣫ var3;
        MutableComponent var4 = (var3 = ㅤࣩ࣯ࣧ.ㅤࣦࣵࣥ(this.f_78344_)) != null
            ? var3.ㅤࣱࣳࣥ()
            : Component.translatable("gtocore.tooltip.unknown").withStyle(ChatFormatting.DARK_AQUA);
        var2.append(", ").append(Component.translatable("selectWorld.gto_difficulty", new Object[]{var4}));
        var2.append("[")
            .append(
                ㅤࣩ࣯ࣧ.ㅤ࣮࣭ࣺ(this.f_78344_)
                    ? Component.literal("\u2714")
                        .withStyle(ChatFormatting.GREEN)
                        .setStyle(Style.EMPTY.withHoverEvent(new HoverEvent(Action.SHOW_TEXT, Component.translatable("selectWorld.gto_difficulty.current"))))
                    : Component.literal("\u00d7")
                        .withStyle(ChatFormatting.RED)
                        .setStyle(
                            Style.EMPTY.withHoverEvent(new HoverEvent(Action.SHOW_TEXT, Component.translatable("selectWorld.gto_difficulty.not_current")))
                        )
            )
            .append("]");
        if (((ㅤࣩ࣯ࣧ)this.f_78344_).gto$isDevMode()) {
            var2.append(Component.literal(" ["));
            var2.append(Component.translatable("selectWorld.dev_mode").withStyle(ChatFormatting.AQUA));
            var2.append(Component.literal("]"));
        }
    }
}
