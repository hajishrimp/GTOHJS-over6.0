package com.gtolib.api.adastra;

import com.gtolib.ㅤࣺࣾࣧ;
import earth.terrarium.adastra.common.entities.vehicles.Rocket;
import earth.terrarium.adastra.common.menus.PlanetsMenu;
import earth.terrarium.adastra.common.menus.base.PlanetsMenuProvider;
import earth.terrarium.botarium.common.menu.MenuHooks;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import org.jetbrains.annotations.Nullable;

public record PlanetTravel(TravelSource source, int tier) {
    public PlanetTravel(TravelSource source, int tier) {
        this.source = source;
        this.tier = tier;
    }

    @Nullable
    public static PlanetTravel ㅤࣦࣵࣥ(Player var0) {
        Entity var1;
        if ((var1 = var0.getVehicle()) instanceof Rocket) {
            Rocket var2 = (Rocket)var1;
            return new PlanetTravel(TravelSource.ROCKET, var2.tier());
        } else {
            return null;
        }
    }

    @Nullable
    public static PlanetTravel of(@Nullable PlanetsMenu var0) {
        ㅤࣺࣾࣧ var1;
        return var0 instanceof ㅤࣺࣾࣧ ? (var1 = (ㅤࣺࣾࣧ)var0).gtolib$getTravel() : null;
    }

    public static void open(ServerPlayer var0, PlanetTravel var1) {
        PlanetsMenuProvider var2;
        ((ㅤࣺࣾࣧ)(var2 = new PlanetsMenuProvider())).gtolib$setTravel(var1);
        MenuHooks.openMenu(var0, var2);
        AbstractContainerMenu var3;
        if ((var3 = var0.containerMenu) instanceof ㅤࣺࣾࣧ) {
            ㅤࣺࣾࣧ var4;
            (var4 = (ㅤࣺࣾࣧ)var3).gtolib$setTravel(var1);
        }
    }

    public static void ㅤࣦࣵࣥ(FriendlyByteBuf var0, @Nullable PlanetTravel var1) {
        var0.writeBoolean(var1 != null);
        if (var1 != null) {
            var0.writeUtf(var1.source.ㅤࣺ࣬ࣾ());
            var0.writeVarInt(var1.tier);
        }
    }

    @Nullable
    public static PlanetTravel ㅤࣦࣵࣥ(FriendlyByteBuf var0) {
        if (!var0.readBoolean()) {
            return null;
        }

        TravelSource var1 = TravelSource.ㅤࣺ࣬ࣾ(var0.readUtf());
        int var2 = var0.readVarInt();
        return var1 == null ? null : new PlanetTravel(var1, var2);
    }
}
