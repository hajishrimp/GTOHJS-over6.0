package com.gtolib.mixin.emi;

import com.gtolib.ㅤࣧ࣬ࣼ;
import dev.emi.emi.api.recipe.EmiPlayerInventory;
import dev.emi.emi.api.stack.EmiStack;
import java.util.List;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EmiPlayerInventory.class)
public abstract class EmiPlayerInventoryMixin {
    @Inject(method = "<init>(Lnet/minecraft/world/entity/player/Player;)V", at = @At("RETURN"), remap = false)
    private void gtocore$addCraftingStationContents(Player var1, CallbackInfo var2) {
        ㅤࣧ࣬ࣼ.ㅤࣦࣵࣥ((EmiPlayerInventory)this);
    }

    @Inject(method = "<init>(Ljava/util/List;)V", at = @At("RETURN"), remap = false)
    private void gtocore$addCraftingStationContents(List<EmiStack> var1, CallbackInfo var2) {
        ㅤࣧ࣬ࣼ.ㅤࣦࣵࣥ((EmiPlayerInventory)this);
    }
}
