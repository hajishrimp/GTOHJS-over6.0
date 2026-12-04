package com.gtolib.mixin.adastra;

import com.gtolib.ㅤࣺࣾࣧ;
import com.gtolib.api.adastra.PlanetTravel;
import earth.terrarium.adastra.common.menus.base.PlanetsMenuProvider;
import earth.terrarium.botarium.common.menu.ExtraDataMenuProvider;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlanetsMenuProvider.class)
public abstract class PlanetsMenuProviderMixin implements ㅤࣺࣾࣧ, ExtraDataMenuProvider {
    @Unique
    @Nullable
    private PlanetTravel gtolib$travel;

    @Nullable
    @Override
    public PlanetTravel gtolib$getTravel() {
        return this.gtolib$travel;
    }

    @Override
    public void gtolib$setTravel(@Nullable PlanetTravel var1) {
        this.gtolib$travel = var1;
    }

    @Unique
    @Nullable
    private PlanetTravel gtolib$resolve(Player var1) {
        return this.gtolib$travel != null ? this.gtolib$travel : PlanetTravel.ㅤࣦࣵࣥ(var1);
    }

    @Inject(method = "writeExtraData", at = @At("TAIL"), remap = false)
    private void gtolib$writeExtraData(ServerPlayer var1, FriendlyByteBuf var2, CallbackInfo var3) {
        PlanetTravel.ㅤࣦࣵࣥ(var2, this.gtolib$resolve(var1));
    }
}
