package com.gtolib.mixin.mc;

import com.gtolib.api.item.FurnaceFuels;
import java.util.Map;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.entity.AbstractFurnaceBlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractFurnaceBlockEntity.class)
public class AbstractFurnaceBlockEntityMixin {
    @Inject(method = "add(Ljava/util/Map;Lnet/minecraft/tags/TagKey;I)V", at = @At("HEAD"))
    private static void gtolib$captureTagFuel(Map<Item, Integer> var0, TagKey<Item> var1, int var2, CallbackInfo var3) {
        FurnaceFuels.ㅤࣦࣵࣥ(var1, var2);
    }
}
