package com.gtolib.mixin.mc.recipe;

import com.gtolib.ㅤࣲࣤ࣬;
import com.gtolib.ㅤࣧࣧࣷ;
import javax.annotation.Nullable;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Ingredient.Value;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

@Mixin(value = Ingredient.class, priority = 2000)
public abstract class IngredientMixin implements ㅤࣧࣧࣷ {
    @Shadow
    @Final
    public Value[] f_43902_;
    @Final
    @Shadow(remap = false)
    private boolean isVanilla;
    @Shadow
    @Nullable
    public ItemStack[] f_43903_;
    @Unique
    private boolean gtolib$isCache;

    @Shadow
    public abstract boolean m_43947_();

    @Override
    public void gtolib$setCache() {
        this.gtolib$isCache = true;
    }

    @Overwrite
    public ItemStack[] m_43908_() {
        return ㅤࣲࣤ࣬.ㅤࣦࣵࣥ((Ingredient)this, this.gtolib$isCache);
    }

    @Overwrite
    public boolean test(ItemStack var1) {
        return ㅤࣲࣤ࣬.ㅤࣦࣵࣥ((Ingredient)this, var1, this.isVanilla);
    }
}
