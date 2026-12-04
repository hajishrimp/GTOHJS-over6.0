package com.gtolib.mixin.lowdraglib;

import com.lowdragmc.lowdraglib.client.bakedpipeline.Quad;
import com.lowdragmc.lowdraglib.client.model.custommodel.CustomBakedModel;
import com.lowdragmc.lowdraglib.client.model.custommodel.LDLMetadataSection;
import net.minecraft.client.renderer.block.model.BakedQuad;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(CustomBakedModel.class)
public interface CustomBakedModelAccessor {
    @Invoker(value = "makeQuad", remap = false)
    static Quad makeQuad(BakedQuad var0, LDLMetadataSection var1, float var2) {
        return null;
    }
}
