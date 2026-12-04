package com.gtolib;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import javax.annotation.Nullable;
import net.minecraft.server.packs.AbstractPackResources;
import net.minecraft.server.packs.metadata.MetadataSectionSerializer;
import net.minecraft.server.packs.resources.IoSupplier;
import org.apache.commons.lang3.ArrayUtils;
import org.jetbrains.annotations.NotNull;

public abstract class ㅤࣨࣥࣵ extends AbstractPackResources {
    private byte[] ㅤࣦࣵࣥ;

    protected ㅤࣨࣥࣵ(String var1, boolean var2) {
        super(var1, var2);
    }

    @Nullable
    public <T> T getMetadataSection(@NotNull MetadataSectionSerializer<T> var1) throws IOException {
        if (this.ㅤࣦࣵࣥ == null) {
            IoSupplier var2;
            if ((var2 = this.ㅤࣦࣵࣥ()) == null) {
                this.ㅤࣦࣵࣥ = ArrayUtils.EMPTY_BYTE_ARRAY;
                return null;
            }

            this.ㅤࣦࣵࣥ = ((InputStream)var2.get()).readAllBytes();
        } else if (this.ㅤࣦࣵࣥ == ArrayUtils.EMPTY_BYTE_ARRAY) {
            return null;
        }

        try (ByteArrayInputStream var6 = new ByteArrayInputStream(this.ㅤࣦࣵࣥ)) {
            return (T)getMetadataFromStream(var1, var6);
        }
    }

    @Nullable
    protected abstract IoSupplier<InputStream> ㅤࣦࣵࣥ();
}
