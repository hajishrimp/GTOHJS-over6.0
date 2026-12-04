package com.gtolib.mixin.mc.recipe;

import com.google.gson.JsonElement;
import com.gtolib.ㅤࣰ࣮ࣦ;
import com.gtolib.ㅤࣺࣺ࣭;
import java.util.Map;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.util.profiling.ProfilerFiller;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraftforge.common.crafting.conditions.ICondition.IContext;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = RecipeManager.class, priority = 0)
public abstract class RecipeManagerMixin implements ㅤࣺࣺ࣭ {
    @Shadow
    private Map<RecipeType<?>, Map<ResourceLocation, Recipe<?>>> f_44007_;
    @Shadow
    private boolean f_44008_;
    @Shadow
    private Map<ResourceLocation, Recipe<?>> f_199900_;
    @Shadow(remap = false)
    @Final
    private IContext context;

    @Inject(
        method = "apply(Ljava/util/Map;Lnet/minecraft/server/packs/resources/ResourceManager;Lnet/minecraft/util/profiling/ProfilerFiller;)V",
        at = @At("HEAD"),
        cancellable = true
    )
    private void apply(Map<ResourceLocation, JsonElement> var1, ResourceManager var2, ProfilerFiller var3, CallbackInfo var4) {
        ㅤࣰ࣮ࣦ.ㅤࣦࣵࣥ(this, var1, this.context, var4);
    }

    @Inject(method = "replaceRecipes", at = @At("HEAD"), cancellable = true)
    private void replaceRecipes(Iterable<Recipe<?>> var1, CallbackInfo var2) {
        ㅤࣰ࣮ࣦ.ㅤࣦࣵࣥ(this, var1, var2);
    }

    @Override
    public Map<RecipeType<?>, Map<ResourceLocation, Recipe<?>>> gtolib$getRecipes() {
        return this.f_44007_;
    }

    @Override
    public void gtolib$setRecipes(Map<RecipeType<?>, Map<ResourceLocation, Recipe<?>>> var1) {
        this.f_44007_ = var1;
    }

    @Override
    public Map<ResourceLocation, Recipe<?>> gtolib$getByName() {
        return this.f_199900_;
    }

    @Override
    public void gtolib$setByName(Map<ResourceLocation, Recipe<?>> var1) {
        this.f_199900_ = var1;
    }

    @Override
    public void gtolib$setHasErrors(boolean var1) {
        this.f_44008_ = var1;
    }
}
