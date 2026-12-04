package com.gtolib.mixin.emi.stack;

import com.gregtechceu.gtceu.data.recipe.CustomTags;
import com.gtocore.common.data.GTOItems;
import dev.emi.emi.api.stack.EmiStack;
import dev.emi.emi.api.stack.TagEmiIngredient;
import java.util.List;
import net.minecraft.tags.TagKey;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(TagEmiIngredient.class)
public abstract class TagEmiIngredientMixin {
    @Shadow(remap = false)
    @Final
    public TagKey<?> key;

    @Redirect(method = "render", at = @At(value = "INVOKE", target = "Ljava/util/List;get(I)Ljava/lang/Object;", remap = false), remap = false)
    private <E> E gtolib$renderFirst(List<E> var1, int var2) {
        int var3;
        return (E)((var3 = List.of(CustomTags.CIRCUITS_ARRAY).indexOf(this.key)) != -1 ? EmiStack.of(GTOItems.UNIVERSAL_CIRCUIT[var3]) : var1.get(var2));
    }
}
