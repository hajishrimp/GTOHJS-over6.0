package com.gtolib.mixin.lowdraglib;

import com.gto.fastcollection.cache.primitive.ByteCache;
import com.gtolib.ㅤ࣭ࣧࣼ;
import com.lowdragmc.lowdraglib.client.bakedpipeline.Quad;
import com.lowdragmc.lowdraglib.client.model.custommodel.Connections;
import com.lowdragmc.lowdraglib.client.model.custommodel.CustomBakedModel;
import com.lowdragmc.lowdraglib.client.model.custommodel.LDLMetadataSection;
import java.util.List;
import java.util.concurrent.ConcurrentMap;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(CustomBakedModel.class)
public abstract class CustomBakedModelMixin {
    @Shadow(remap = false)
    @Final
    protected List<BakedQuad> noSideCache;
    @Mutable
    @Shadow(remap = false)
    @Final
    protected ConcurrentMap<Direction, ConcurrentMap<Connections, List<BakedQuad>>> sideCache;
    @Shadow(remap = false)
    @Final
    protected BakedModel parent;
    @Unique
    private ByteCache<List<BakedQuad>>[] gtolib$Cache;

    @Shadow(remap = false)
    protected static Quad makeQuad(BakedQuad var0, LDLMetadataSection var1, float var2) {
        return null;
    }

    @Inject(method = "<init>", at = @At("TAIL"), remap = false)
    public void init(BakedModel var1, CallbackInfo var2) {
        this.sideCache = null;
        this.gtolib$Cache = new ByteCache[6];
    }

    @Nonnull
    @Overwrite(remap = false)
    public List<BakedQuad> getCustomQuads(BlockAndTintGetter var1, BlockPos var2, @Nonnull BlockState var3, @Nullable Direction var4, RandomSource var5) {
        return ㅤ࣭ࣧࣼ.ㅤࣦࣵࣥ(this.noSideCache, this.parent, this.gtolib$Cache, var1, var2, var3, var4, var5);
    }

    @Overwrite(remap = false)
    public static List<BakedQuad> buildCustomQuads(Connections var0, List<BakedQuad> var1, float var2) {
        return ㅤ࣭ࣧࣼ.ㅤࣦࣵࣥ(var0, var1, var2);
    }
}
