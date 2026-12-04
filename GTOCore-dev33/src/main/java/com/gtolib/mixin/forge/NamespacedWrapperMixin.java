package com.gtolib.mixin.forge;

import com.google.common.collect.Multimap;
import com.google.common.collect.Multimaps;
import com.gto.fastcollection.fastutil.OpenCacheHashSet;
import com.gtolib.ㅤࣺࣤࣻ;
import com.gtolib.ㅤࣩ࣫ࣻ;
import it.unimi.dsi.fastutil.objects.ObjectList;
import it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Supplier;
import net.minecraft.core.Holder;
import net.minecraft.core.Holder.Reference;
import net.minecraft.core.HolderSet.Named;
import net.minecraft.tags.TagKey;
import net.minecraftforge.registries.ForgeRegistry;
import net.minecraftforge.registries.RegistryManager;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(targets = "net/minecraftforge/registries/NamespacedWrapper", priority = 1001)
public abstract class NamespacedWrapperMixin<T> implements ㅤࣩ࣫ࣻ<T> {
    @Shadow(remap = false)
    private Map<T, Reference<T>> holders;
    @Shadow(remap = false)
    private volatile Map<TagKey<T>, Named<T>> tags;
    @Mutable
    @Shadow(remap = false)
    @Final
    private Multimap<TagKey<T>, Supplier<T>> optionalTags;
    @Shadow(remap = false)
    @Final
    private ForgeRegistry<T> delegate;

    @Shadow
    protected abstract Named<T> m_211067_(TagKey<T> var1);

    @Override
    public Map<TagKey<T>, Named<T>> gtolib$getTags() {
        return this.tags;
    }

    @Override
    public void gtolib$setTags(Map<TagKey<T>, Named<T>> var1) {
        this.tags = var1;
    }

    @Override
    public Named<T> gtolib$createTag(TagKey<T> var1) {
        return this.m_211067_(var1);
    }

    @Inject(method = "<init>", at = @At("TAIL"), remap = false)
    private void init(ForgeRegistry var1, Function var2, RegistryManager var3, CallbackInfo var4) {
        this.optionalTags = Multimaps.newSetMultimap(new Reference2ObjectOpenHashMap(), OpenCacheHashSet::new);
    }

    @Redirect(method = "onAdded", at = @At(value = "INVOKE", target = "Lit/unimi/dsi/fastutil/objects/ObjectList;size(I)V"), remap = false)
    private void onAdded(ObjectList<T> var1, int var2) {
        ㅤࣺࣤࣻ.ㅤࣦࣵࣥ(var1, var2);
    }

    @Overwrite
    public void m_203652_(Map<TagKey<T>, List<Holder<T>>> var1) {
        ㅤࣺࣤࣻ.ㅤࣦࣵࣥ(this, var1, this.holders, this.optionalTags, this.delegate);
    }

    @Overwrite
    public void m_203635_() {
    }
}
