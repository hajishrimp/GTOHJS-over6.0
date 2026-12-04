package com.gtolib.mixin.mc;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.renderer.block.model.ItemModelGenerator;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@OnlyIn(Dist.CLIENT)
@Mixin(value = ItemModelGenerator.class, priority = 0)
public final class ItemLayerModelMixin {
    @Shadow
    @Final
    @Mutable
    public static List<String> f_111635_;

    @Inject(method = "<clinit>", at = @At("RETURN"))
    private static void extendLayers(CallbackInfo var0) {
        f_111635_.clear();
        ArrayList var2 = Lists.newArrayList();

        for (int var1 = 0; var1 < 10; var1++) {
            var2.add("layer" + var1);
        }

        f_111635_.addAll(var2);
    }
}
