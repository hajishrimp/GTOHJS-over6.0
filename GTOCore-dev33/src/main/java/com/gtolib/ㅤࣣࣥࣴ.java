package com.gtolib;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import javax.annotation.Nullable;
import net.minecraft.server.packs.AbstractPackResources;
import net.minecraft.server.packs.PackResources;
import net.minecraft.server.packs.metadata.MetadataSectionSerializer;
import net.minecraft.server.packs.resources.IoSupplier;
import org.apache.commons.lang3.ArrayUtils;
import org.jetbrains.annotations.NotNull;

public final class ㅤࣣࣥࣴ {
    private ㅤࣣࣥࣴ() {
    }

    @NotNull
    public static ㅤࣣࣣࣵ ㅤࣦࣵࣥ(ㅤࣣ࣭࣪ var0, Path var1) {
        if (var0.gtolib$getTreeCache() != null) {
            return var0.gtolib$getTreeCache();
        }

        synchronized (var0) {
            if (var0.gtolib$getTreeCache() != null) {
                return var0.gtolib$getTreeCache();
            }

            ㅤࣣࣣࣵ var4 = ㅤࣣࣣࣵ.ㅤࣦࣵࣥ("p" + ((PackResources)var0).packId(), var1x -> var1.resolve(var1x.getDirectory()));
            var0.gtolib$setTreeCache(var4);
            return var4;
        }
    }

    @Nullable
    public static <T> T ㅤࣦࣵࣥ(ㅤࣣ࣭࣪ var0, Path var1, @NotNull MetadataSectionSerializer<T> var2) throws IOException {
        if (var0.gtolib$getMetadataCache() == null) {
            IoSupplier var6;
            if ((var6 = ㅤࣦࣵࣥ(var1)) == null) {
                var0.gtolib$setMetadataCache(ArrayUtils.EMPTY_BYTE_ARRAY);
                return null;
            }

            var0.gtolib$setMetadataCache(((InputStream)var6.get()).readAllBytes());
        } else if (var0.gtolib$getMetadataCache() == ArrayUtils.EMPTY_BYTE_ARRAY) {
            return null;
        }

        try (ByteArrayInputStream var7 = new ByteArrayInputStream(var0.gtolib$getMetadataCache())) {
            return (T)AbstractPackResources.getMetadataFromStream(var2, var7);
        }
    }

    @Nullable
    private static IoSupplier<InputStream> ㅤࣦࣵࣥ(Path var0) {
        Path var1;
        return Files.exists(var1 = var0.resolve("pack.mcmeta")) ? IoSupplier.create(var1) : null;
    }
}
