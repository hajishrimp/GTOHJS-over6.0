package com.gtolib.mixin.mc.pack;

import com.gtolib.ㅤࣤࣵ࣫;
import com.gtolib.ㅤ࣮ࣩࣵ;
import com.gtolib.ㅤࣲࣺࣶ;
import it.unimi.dsi.fastutil.Pair;
import java.io.InputStream;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.VanillaPackResources;
import net.minecraft.server.packs.PackResources.ResourceOutput;
import net.minecraft.server.packs.resources.IoSupplier;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = VanillaPackResources.class, priority = 0)
public class VanillaPackResourcesMixin implements ㅤ࣮ࣩࣵ {
    @Shadow
    @Final
    private List<Path> f_244169_;
    @Shadow
    @Final
    private Map<PackType, List<Path>> f_244459_;
    @Unique
    private List<Pair<Path, ㅤࣲࣺࣶ>> gtolib$rootTrees;
    @Unique
    private Map<PackType, List<Pair<Path, ㅤࣲࣺࣶ>>> gtolib$treeForType;

    @Override
    public List<Pair<Path, ㅤࣲࣺࣶ>> gtolib$getRootTreesCache() {
        return this.gtolib$rootTrees;
    }

    @Override
    public void gtolib$setRootTreesCache(List<Pair<Path, ㅤࣲࣺࣶ>> var1) {
        this.gtolib$rootTrees = var1;
    }

    @Override
    public Map<PackType, List<Pair<Path, ㅤࣲࣺࣶ>>> gtolib$getTreeForTypeCache() {
        return this.gtolib$treeForType;
    }

    @Override
    public void gtolib$setTreeForTypeCache(Map<PackType, List<Pair<Path, ㅤࣲࣺࣶ>>> var1) {
        this.gtolib$treeForType = var1;
    }

    @Unique
    private List<Pair<Path, ㅤࣲࣺࣶ>> gtolib$getRootTrees() {
        return ㅤࣤࣵ࣫.ㅤࣦࣵࣥ(this, this.f_244169_);
    }

    @Unique
    private Map<PackType, List<Pair<Path, ㅤࣲࣺࣶ>>> gtolib$getTreeForType() {
        return ㅤࣤࣵ࣫.ㅤࣦࣵࣥ(this, this.f_244459_);
    }

    @Redirect(
        method = "getMetadataSection",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/server/packs/VanillaPackResources;getRootResource([Ljava/lang/String;)Lnet/minecraft/server/packs/resources/IoSupplier;"
        )
    )
    private IoSupplier<InputStream> getMetadataResource(VanillaPackResources var1, String[] var2) {
        return ㅤࣤࣵ࣫.ㅤࣦࣵࣥ(this.f_244169_);
    }

    @Inject(method = "getRootResource", at = @At("HEAD"), cancellable = true)
    private void getRootResource(String[] var1, CallbackInfoReturnable<IoSupplier<InputStream>> var2) {
        ㅤࣤࣵ࣫.ㅤࣦࣵࣥ(this.gtolib$getRootTrees(), var1, var2);
    }

    @Inject(method = "listResources", at = @At("HEAD"), cancellable = true)
    public void listResources(PackType var1, String var2, String var3, ResourceOutput var4, CallbackInfo var5) {
        ㅤࣤࣵ࣫.ㅤࣦࣵࣥ(this.gtolib$getTreeForType(), var1, var2, var3, var4, var5);
    }

    @Inject(method = "getResource", at = @At("HEAD"), cancellable = true)
    public void getResource(PackType var1, ResourceLocation var2, CallbackInfoReturnable<IoSupplier<InputStream>> var3) {
        ㅤࣤࣵ࣫.ㅤࣦࣵࣥ(this.gtolib$getTreeForType(), var1, var2, var3);
    }
}
