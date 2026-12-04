package com.gtolib;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import javax.annotation.Nullable;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.PackResources.ResourceOutput;
import net.minecraft.server.packs.resources.IoSupplier;
import org.apache.commons.io.IOUtils;
import org.jetbrains.annotations.NotNull;

public class ㅤࣹ࣯ࣾ extends ㅤࣨࣥࣵ {
    private final File ㅤࣦࣵࣥ;
    private ZipFile ㅤࣺ࣬ࣾ;
    private ㅤࣲ࣭ࣼ ㅤ࣮࣭ࣺ;
    private boolean ㅤࣦࣨࣻ;

    public ㅤࣹ࣯ࣾ(String var1, File var2, boolean var3) {
        super(var1, var3);
        this.ㅤࣦࣵࣥ = var2;
    }

    private ZipFile ㅤࣺ࣬ࣾ() {
        if (this.ㅤࣺ࣬ࣾ != null) {
            return this.ㅤࣺ࣬ࣾ;
        }

        if (this.ㅤࣦࣨࣻ) {
            return null;
        }

        try {
            this.ㅤࣺ࣬ࣾ = new ZipFile(this.ㅤࣦࣵࣥ);
        } catch (IOException var2) {
            GTOCore.LOGGER.error("Failed to open pack {}", this.ㅤࣦࣵࣥ, var2);
            this.ㅤࣦࣨࣻ = true;
            return null;
        }

        return this.ㅤࣺ࣬ࣾ;
    }

    private ㅤࣲ࣭ࣼ ㅤࣦࣵࣥ(ZipFile var1) {
        if (this.ㅤ࣮࣭ࣺ != null) {
            return this.ㅤ࣮࣭ࣺ;
        }

        synchronized (this) {
            return this.ㅤ࣮࣭ࣺ != null ? this.ㅤ࣮࣭ࣺ : (this.ㅤ࣮࣭ࣺ = ㅤࣲ࣭ࣼ.ㅤࣦࣵࣥ(this.packId(), var1));
        }
    }

    @Nullable
    public IoSupplier<InputStream> getRootResource(String @NotNull ... var1) {
        ZipFile var2;
        return (var2 = this.ㅤࣺ࣬ࣾ()) == null ? null : this.ㅤࣦࣵࣥ(var2).ㅤࣦࣵࣥ(var1, null);
    }

    @Nullable
    public IoSupplier<InputStream> getResource(@NotNull PackType var1, @NotNull ResourceLocation var2) {
        ZipFile var3;
        return (var3 = this.ㅤࣺ࣬ࣾ()) == null ? null : this.ㅤࣦࣵࣥ(var3).ㅤࣦࣵࣥ(var1, var2, null);
    }

    public void listResources(@NotNull PackType var1, @NotNull String var2, @NotNull String var3, @NotNull ResourceOutput var4) {
        ZipFile var5;
        if ((var5 = this.ㅤࣺ࣬ࣾ()) != null) {
            this.ㅤࣦࣵࣥ(var5).ㅤࣦࣵࣥ(var1, var2, var3, var4);
        }
    }

    @NotNull
    public Set<String> getNamespaces(@NotNull PackType var1) {
        ZipFile var2;
        return (var2 = this.ㅤࣺ࣬ࣾ()) == null ? Collections.emptySet() : this.ㅤࣦࣵࣥ(var2).ㅤࣦࣵࣥ(var1);
    }

    public void close() {
        if (this.ㅤࣺ࣬ࣾ != null) {
            IOUtils.closeQuietly(this.ㅤࣺ࣬ࣾ);
            this.ㅤࣺ࣬ࣾ = null;
        }
    }

    @Nullable
    @Override
    protected IoSupplier<InputStream> ㅤࣦࣵࣥ() {
        ZipFile var1;
        if ((var1 = this.ㅤࣺ࣬ࣾ()) == null) {
            return null;
        }

        ZipEntry var2;
        return (var2 = var1.getEntry("pack.mcmeta")) == null ? null : IoSupplier.create(var1, var2);
    }
}
