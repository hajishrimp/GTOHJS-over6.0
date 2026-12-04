package com.gtolib.mixin.mc.entity;

import com.gtolib.ㅤࣲ࣬࣪;
import net.minecraft.world.food.FoodData;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(FoodData.class)
public class FoodDataMixin implements ㅤࣲ࣬࣪ {
    @Unique
    private float gtolib$exhaustionScale = 1.0F;

    @ModifyVariable(method = "addExhaustion", at = @At("HEAD"), argsOnly = true)
    private float gtolib$scaleExhaustion(float var1) {
        return var1 * this.gtolib$exhaustionScale;
    }

    @Override
    public void gtolib$setExhaustionScale(float var1) {
        this.gtolib$exhaustionScale = var1;
    }
}
