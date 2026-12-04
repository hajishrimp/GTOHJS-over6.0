package com.gtolib.mixin.adastra;

import com.gtolib.ㅤࣺࣾࣧ;
import com.gtolib.ㅤࣺࣾࣴ;
import com.gtolib.api.adastra.IAdDisplayTagName;
import com.gtolib.api.adastra.PlanetTravel;
import earth.terrarium.adastra.common.handlers.base.SpaceStation;
import earth.terrarium.adastra.common.menus.PlanetsMenu;
import it.unimi.dsi.fastutil.objects.Object2BooleanMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import net.minecraft.core.GlobalPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PlanetsMenu.class)
public class PlanetsMenuMixin implements IAdDisplayTagName, ㅤࣺࣾࣧ {
    @Shadow(remap = false)
    @Final
    protected Player player;
    @Shadow(remap = false)
    @Final
    protected int tier;
    @Unique
    @Nullable
    private PlanetTravel gtolib$travel;
    @Final
    @Shadow(remap = false)
    protected Level level;
    @Final
    @Shadow(remap = false)
    protected Inventory inventory;
    @Unique
    protected Map<ResourceKey<Level>, List<IAdDisplayTagName.ㅤࣩࣸࣻ>> gtocore$planetItems = null;

    @Nullable
    @Override
    public PlanetTravel gtolib$getTravel() {
        return this.gtolib$travel;
    }

    @Override
    public void gtolib$setTravel(@Nullable PlanetTravel var1) {
        this.gtolib$travel = var1;
    }

    @Inject(method = "<init>(ILnet/minecraft/world/entity/player/Inventory;Lnet/minecraft/network/FriendlyByteBuf;)V", at = @At("TAIL"), remap = false)
    private void gtolib$readTravel(int var1, Inventory var2, FriendlyByteBuf var3, CallbackInfo var4) {
        this.gtolib$travel = PlanetTravel.ㅤࣦࣵࣥ(var3);
    }

    @Inject(method = "tier", at = @At("HEAD"), remap = false, cancellable = true)
    private void tier(CallbackInfoReturnable<Integer> var1) {
        ㅤࣺࣾࣴ.ㅤࣦࣵࣥ(this.gtolib$travel, this.tier, var1);
    }

    @Inject(
        method = "<init>(ILnet/minecraft/world/entity/player/Inventory;Ljava/util/Set;Ljava/util/Map;Lit/unimi/dsi/fastutil/objects/Object2BooleanMap;Ljava/util/Set;)V",
        at = @At("TAIL"),
        remap = false
    )
    private void adastra$init(
        int var1,
        Inventory var2,
        Set<ResourceLocation> var3,
        Map<ResourceKey<Level>, Map<UUID, Set<SpaceStation>>> var4,
        Object2BooleanMap<ResourceKey<Level>> var5,
        Set<GlobalPos> var6,
        CallbackInfo var7
    ) {
        this.gtocore$planetItems = this.gtocore$getSpaceStationRecipes();
        this.gtolib$travel = PlanetTravel.ㅤࣦࣵࣥ(this.player);
    }

    @Unique
    private Map<ResourceKey<Level>, List<IAdDisplayTagName.ㅤࣩࣸࣻ>> gtocore$getSpaceStationRecipes() {
        return ㅤࣺࣾࣴ.ㅤࣦࣵࣥ(this.level, this.inventory);
    }

    @Override
    public Map<ResourceKey<Level>, List<IAdDisplayTagName.ㅤࣩࣸࣻ>> gtocore$getAdastraDisplayTagNames() {
        return this.gtocore$planetItems;
    }
}
