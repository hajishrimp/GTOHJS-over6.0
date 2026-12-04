package com.gtolib.mixin.forge;

import com.gtolib.api.item.FurnaceFuels;
import java.util.Map;
import net.minecraft.core.Holder.Reference;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraftforge.common.ForgeHooks;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ForgeHooks.class)
public class ForgeHooksMixin {
    @Shadow(remap = false)
    @Final
    private static Map<Reference<Item>, Integer> VANILLA_BURNS;

    @Overwrite(remap = false)
    public static int getBurnTime(ItemStack var0, @Nullable RecipeType<?> var1) {
        return FurnaceFuels.ㅤࣦࣵࣥ(var0, var1, VANILLA_BURNS);
    }

    @Inject(method = "updateBurns", at = @At("TAIL"), remap = false)
    private static void gtolib$onVanillaBurnsBuilt(CallbackInfo var0) {
        FurnaceFuels.ㅤࣦࣵࣥ();
    }
}
