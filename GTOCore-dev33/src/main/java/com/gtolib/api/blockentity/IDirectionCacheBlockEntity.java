package com.gtolib.api.blockentity;

import com.gregtechceu.gtceu.utils.cache.BlockEntityDirectionCache;
import net.minecraft.world.level.block.entity.BlockEntity;

public interface IDirectionCacheBlockEntity {
    BlockEntityDirectionCache gtolib$getDirectionCache();

    static BlockEntityDirectionCache getBlockEntityDirectionCache(BlockEntity var0) {
        IDirectionCacheBlockEntity var1;
        return var0 instanceof IDirectionCacheBlockEntity ? (var1 = (IDirectionCacheBlockEntity)var0).gtolib$getDirectionCache() : null;
    }
}
