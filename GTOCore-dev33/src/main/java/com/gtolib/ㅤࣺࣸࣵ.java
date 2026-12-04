package com.gtolib;

import com.gto.datasynclib.datastream.codec.ByteBufCodecs;
import com.gto.datasynclib.datastream.codec.StreamCodec;
import com.gtolib.cache.CacheManager;
import com.gtolib.utils.FileUtils;
import com.gtolib.utils.RLUtils;
import com.lowdragmc.lowdraglib.client.model.custommodel.LDLMetadataSection;
import io.github.nutant.leanobject.LeanObject;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;

public final class ㅤࣺࣸࣵ {
    public static Map<ResourceLocation, Boolean> ㅤࣦࣵࣥ = new ConcurrentHashMap<>();
    private static final StreamCodec<FriendlyByteBuf, LDLMetadataSection> ㅤࣺ࣬ࣾ = new StreamCodec<FriendlyByteBuf, LDLMetadataSection>() {
        public void ㅤࣦࣵࣥ(FriendlyByteBuf var1, LDLMetadataSection var2) {
            if (var2.connection == null) {
                var1.writeUtf(".");
            } else {
                RLUtils.ㅤࣦࣵࣥ.encode(var1, var2.connection);
                var1.writeBoolean(var2.emissive);
            }
        }

        public LDLMetadataSection ㅤࣦࣵࣥ(FriendlyByteBuf var1) {
            String var2;
            if ((var2 = var1.readUtf()).equals(".")) {
                return LDLMetadataSection.MISSING;
            }

            ResourceLocation var3 = RLUtils.fromNamespaceAndPath(var2.intern(), (String)LeanObject.PATH_INTERNER.intern(var1.readUtf()));
            return new LDLMetadataSection(var1.readBoolean(), var3);
        }
    };
    private static final StreamCodec<FriendlyByteBuf, Map<ResourceLocation, Boolean>> ㅤ࣮࣭ࣺ = ByteBufCodecs.map(HashMap::new, RLUtils.ㅤࣦࣵࣥ, ByteBufCodecs.BOOL);
    private static final StreamCodec<FriendlyByteBuf, Map<ResourceLocation, LDLMetadataSection>> ㅤࣦࣨࣻ = ByteBufCodecs.map(HashMap::new, RLUtils.ㅤࣦࣵࣥ, ㅤࣺ࣬ࣾ);

    public static void ㅤࣦࣵࣥ() {
        File var0;
        if ((var0 = CacheManager.getCacheFile("resource_exist")).exists()) {
            ㅤࣦࣵࣥ = FileUtils.loadFromFile(var0, ㅤ࣮࣭ࣺ);
        }

        if ((var0 = CacheManager.getCacheFile("ctm_metadata")).exists()) {
            try {
                ㅤࣲࣥࣸ.<Map>ㅤࣦࣵࣥ(LDLMetadataSection.class, "METADATA_CACHE").ㅤࣦࣵࣥ().putAll(FileUtils.loadFromFile(var0, ㅤࣦࣨࣻ));
            } catch (IllegalAccessException var2) {
                throw new RuntimeException(var2);
            }
        }
    }

    public static void ㅤࣺ࣬ࣾ() {
        FileUtils.saveToFile(ㅤࣦࣵࣥ, CacheManager.getCacheFile("resource_exist"), ㅤ࣮࣭ࣺ);
        ㅤࣦࣵࣥ = new ConcurrentHashMap<>();

        try {
            ㅤࣲࣥࣸ var0;
            FileUtils.saveToFile((Map)(var0 = ㅤࣲࣥࣸ.ㅤࣦࣵࣥ(LDLMetadataSection.class, "METADATA_CACHE")).ㅤࣦࣵࣥ(), CacheManager.getCacheFile("ctm_metadata"), ㅤࣦࣨࣻ);
            var0.ㅤࣦࣵࣥ(new ConcurrentHashMap());
        } catch (IllegalAccessException var1) {
        }
    }
}
