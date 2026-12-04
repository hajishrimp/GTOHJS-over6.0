package com.gtolib.mixin.mc.entity;

import com.gtolib.ㅤࣳࣸࣾ;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Player.class)
public abstract class DronePlayerMixin {
    @ModifyExpressionValue(
        method = "attack",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/world/entity/player/Player;getAttributeValue(Lnet/minecraft/world/entity/ai/attributes/Attribute;)D",
            ordinal = 0
        )
    )
    private double gtolib$droneDamage(double var1) {
        return ㅤࣳࣸࣾ.ㅤࣦࣵࣥ((Player)this, var1);
    }

    @ModifyExpressionValue(
        method = "attack",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/world/damagesource/DamageSources;playerAttack(Lnet/minecraft/world/entity/player/Player;)Lnet/minecraft/world/damagesource/DamageSource;"
        )
    )
    private DamageSource gtolib$droneSource(DamageSource var1) {
        return ㅤࣳࣸࣾ.ㅤࣦࣵࣥ((Player)this, var1);
    }
}
