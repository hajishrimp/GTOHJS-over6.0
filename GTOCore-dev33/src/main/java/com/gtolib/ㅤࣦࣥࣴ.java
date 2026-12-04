package com.gtolib;

import com.gtolib.cache.CacheManager;
import java.io.InputStream;
import java.nio.file.Path;
import java.util.Set;
import java.util.function.Function;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.PackResources.ResourceOutput;
import net.minecraft.server.packs.resources.IoSupplier;
import net.minecraftforge.forgespi.locating.IModFile;
import net.minecraftforge.resource.PathPackResources;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class ㅤࣦࣥࣴ extends PathPackResources {
    private final IModFile ㅤࣦࣵࣥ;
    private ㅤࣣࣣࣵ ㅤࣺ࣬ࣾ;

    public ㅤࣦࣥࣴ(IModFile var1) {
        super(var1.getFileName(), true, var1.getFilePath());
        this.ㅤࣦࣵࣥ = var1;
    }

    @NotNull
    protected Path resolve(@NotNull String... var1) {
        return this.ㅤࣦࣵࣥ.findResource(var1);
    }

    @NotNull
    private ㅤࣣࣣࣵ ㅤࣦࣵࣥ() {
        if (this.ㅤࣺ࣬ࣾ != null) {
            return this.ㅤࣺ࣬ࣾ;
        }

        synchronized (this) {
            if (this.ㅤࣺ࣬ࣾ != null) {
                return this.ㅤࣺ࣬ࣾ;
            }

            String var2 = this.packId();
            Function var3 = var1 -> this.resolve(var1.getDirectory());
            this.ㅤࣺ࣬ࣾ = CacheManager.ㅤ࣯ࣴ࣪() ? ㅤࣲࣺࣶ.ㅤࣦࣵࣥ(var2, true, var3) : ㅤࣣࣣࣵ.ㅤࣦࣵࣥ(var2, var3);
            this.ㅤࣺ࣬ࣾ.ㅤࣦࣵࣥ(true);
            return this.ㅤࣺ࣬ࣾ;
        }
    }

    public void listResources(@NotNull PackType var1, @NotNull String var2, @NotNull String var3, @NotNull ResourceOutput var4) {
        this.ㅤࣦࣵࣥ().ㅤࣦࣵࣥ(var1, var2, var3, var4);
    }

    @Nullable
    public IoSupplier<InputStream> getRootResource(String @NotNull ... var1) {
        return this.ㅤࣦࣵࣥ().ㅤࣦࣵࣥ(var1, this::resolve);
    }

    @NotNull
    public Set<String> getNamespaces(@NotNull PackType var1) {
        return this.ㅤࣦࣵࣥ().ㅤࣦࣵࣥ(var1);
    }
}
