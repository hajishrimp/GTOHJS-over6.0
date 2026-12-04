package com.gtolib;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.PackResources.ResourceOutput;
import net.minecraft.server.packs.resources.IoSupplier;
import org.jetbrains.annotations.NotNull;

public class ㅤࣹ࣭࣮ extends ㅤࣨࣥࣵ {
    private final Path ㅤࣦࣵࣥ;
    private ㅤࣣࣣࣵ ㅤࣺ࣬ࣾ;

    public ㅤࣹ࣭࣮(String var1, Path var2, boolean var3) {
        super(var1, var3);
        this.ㅤࣦࣵࣥ = var2;
    }

    private Path ㅤࣦࣵࣥ(String... var1) {
        return ㅤࣶࣽࣻ.ㅤࣦࣵࣥ(this.ㅤࣦࣵࣥ, var1);
    }

    @NotNull
    private ㅤࣣࣣࣵ ㅤࣺ࣬ࣾ() {
        if (this.ㅤࣺ࣬ࣾ != null) {
            return this.ㅤࣺ࣬ࣾ;
        }

        synchronized (this) {
            return this.ㅤࣺ࣬ࣾ != null ? this.ㅤࣺ࣬ࣾ : (this.ㅤࣺ࣬ࣾ = ㅤࣣࣣࣵ.ㅤࣦࣵࣥ(this.packId(), var1 -> this.ㅤࣦࣵࣥ.resolve(var1.getDirectory())));
        }
    }

    @Nullable
    public IoSupplier<InputStream> getRootResource(String @NotNull ... var1) {
        return this.ㅤࣺ࣬ࣾ().ㅤࣦࣵࣥ(var1, this::ㅤࣦࣵࣥ);
    }

    @Nullable
    public IoSupplier<InputStream> getResource(@NotNull PackType var1, @NotNull ResourceLocation var2) {
        return this.ㅤࣺ࣬ࣾ().ㅤࣦࣵࣥ(var1, var2, this::ㅤࣦࣵࣥ);
    }

    public void listResources(@NotNull PackType var1, @NotNull String var2, @NotNull String var3, @NotNull ResourceOutput var4) {
        this.ㅤࣺ࣬ࣾ().ㅤࣦࣵࣥ(var1, var2, var3, var4);
    }

    @NotNull
    public Set<String> getNamespaces(@NotNull PackType var1) {
        return this.ㅤࣺ࣬ࣾ().ㅤࣦࣵࣥ(var1);
    }

    public void close() {
    }

    @Nullable
    @Override
    protected IoSupplier<InputStream> ㅤࣦࣵࣥ() {
        Path var1;
        return Files.exists(var1 = this.ㅤࣦࣵࣥ.resolve("pack.mcmeta")) ? IoSupplier.create(var1) : null;
    }
}
