package com.gtolib.mixin.mc.pack;

import com.gtolib.ㅤࣣࣥࣴ;
import com.gtolib.ㅤࣣࣣࣵ;
import com.gtolib.ㅤࣣ࣭࣪;
import com.gtolib.ㅤࣶࣽࣻ;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Path;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.AbstractPackResources;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.PathPackResources;
import net.minecraft.server.packs.PackResources.ResourceOutput;
import net.minecraft.server.packs.metadata.MetadataSectionSerializer;
import net.minecraft.server.packs.resources.IoSupplier;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = PathPackResources.class, priority = 0)
public abstract class PathPackResourcesMixin extends AbstractPackResources implements ㅤࣣ࣭࣪ {
    @Shadow
    @Final
    private Path f_243919_;
    @Unique
    private ㅤࣣࣣࣵ gtolib$tree;
    @Unique
    private byte[] gtolib$metadata;

    protected PathPackResourcesMixin(String var1, boolean var2) {
        super(var1, var2);
    }

    @Unique
    private Path gtolib$resolve(String... var1) {
        return ㅤࣶࣽࣻ.ㅤࣦࣵࣥ(this.f_243919_, var1);
    }

    @Override
    public ㅤࣣࣣࣵ gtolib$getTreeCache() {
        return this.gtolib$tree;
    }

    @Override
    public void gtolib$setTreeCache(ㅤࣣࣣࣵ var1) {
        this.gtolib$tree = var1;
    }

    @Override
    public byte[] gtolib$getMetadataCache() {
        return this.gtolib$metadata;
    }

    @Override
    public void gtolib$setMetadataCache(byte[] var1) {
        this.gtolib$metadata = var1;
    }

    @Unique
    @NotNull
    private ㅤࣣࣣࣵ gtolib$getTree() {
        return ㅤࣣࣥࣴ.ㅤࣦࣵࣥ(this, this.f_243919_);
    }

    @Inject(method = "getRootResource", at = @At("HEAD"), cancellable = true)
    public void getRootResource(String[] var1, CallbackInfoReturnable<IoSupplier<InputStream>> var2) {
        var2.setReturnValue(this.gtolib$getTree().ㅤࣦࣵࣥ(var1, this::gtolib$resolve));
    }

    @Inject(
        method = "getResource(Lnet/minecraft/server/packs/PackType;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/server/packs/resources/IoSupplier;",
        at = @At("HEAD"),
        cancellable = true
    )
    public void getResource(PackType var1, ResourceLocation var2, CallbackInfoReturnable<IoSupplier<InputStream>> var3) {
        var3.setReturnValue(this.gtolib$getTree().ㅤࣦࣵࣥ(var1, var2, this::gtolib$resolve));
    }

    @Inject(method = "listResources", at = @At("HEAD"), cancellable = true)
    public void listResources(PackType var1, String var2, String var3, ResourceOutput var4, CallbackInfo var5) {
        this.gtolib$getTree().ㅤࣦࣵࣥ(var1, var2, var3, var4);
        var5.cancel();
    }

    @Inject(method = "getNamespaces", at = @At("HEAD"), cancellable = true)
    public void getNamespaces(PackType var1, CallbackInfoReturnable<Set<String>> var2) {
        var2.setReturnValue(this.gtolib$getTree().ㅤࣦࣵࣥ(var1));
    }

    @Nullable
    public <T> T getMetadataSection(@NotNull MetadataSectionSerializer<T> var1) throws IOException {
        return ㅤࣣࣥࣴ.ㅤࣦࣵࣥ(this, this.f_243919_, var1);
    }
}
