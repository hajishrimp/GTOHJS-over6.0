package com.gtolib.mixin.mc;

import com.gto.datasynclib.datastream.codec.ByteBufCodecs;
import com.gto.fastcollection.fastutil.O2OOpenCacheHashMap;
import com.gtocore.common.data.GTOTags;
import com.gtolib.cache.CacheManager;
import com.gtolib.utils.FileUtils;
import com.gtolib.utils.GTOUtils;
import com.gtolib.utils.RLUtils;
import com.gtolib.utils.TagUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.tags.TagLoader;
import net.minecraft.tags.TagLoader.EntryWithSource;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(value = TagLoader.class, priority = 2000)
public abstract class TagLoaderMixin {
    @Shadow
    @Final
    private String f_13449_;

    @Overwrite
    public Map<ResourceLocation, List<EntryWithSource>> m_144495_(ResourceManager var1) {
        File var2;
        ReentrantLock var3;
        (var3 = FileUtils.ㅤ࣮࣭ࣺ(var2 = CacheManager.getCacheFile(this.f_13449_))).lock();

        try {
            if (CacheManager.ㅤ࣯ࣴ࣪() && var2.exists()) {
                var7 = (Map)FileUtils.loadFromFile(var2, ByteBufCodecs.map(HashMap::new, RLUtils.ㅤࣦࣵࣥ, ByteBufCodecs.collection(ArrayList::new, TagUtils.ㅤࣦࣵࣥ)));
            } else {
                O2OOpenCacheHashMap var4;
                var7 = var4 = GTOTags.load(var1, this.f_13449_);
                if (CacheManager.ㅤ࣯ࣴ࣪()) {
                    var4 = var4.clone();
                    GTOUtils.ㅤࣦࣵࣥ(
                        var3,
                        () -> FileUtils.saveToFile(
                            var4, var2, ByteBufCodecs.map(HashMap::new, RLUtils.ㅤࣦࣵࣥ, ByteBufCodecs.collection(ArrayList::new, TagUtils.ㅤࣦࣵࣥ))
                        )
                    );
                }
            }
        } finally {
            var3.unlock();
        }

        return (Map<ResourceLocation, List<EntryWithSource>>)var7;
    }
}
