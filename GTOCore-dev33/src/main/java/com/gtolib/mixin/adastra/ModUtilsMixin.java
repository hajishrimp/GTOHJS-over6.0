package com.gtolib.mixin.adastra;

import com.gregtechceu.gtceu.GTCEu;
import com.gtocore.config.GTORules;
import com.gtolib.api.adastra.PlanetTravel;
import com.gtolib.api.adastra.TravelSource;
import com.gtolib.api.misc.PlanetManagement;
import earth.terrarium.adastra.api.planets.Planet;
import earth.terrarium.adastra.common.config.AdAstraConfig;
import earth.terrarium.adastra.common.entities.vehicles.Lander;
import earth.terrarium.adastra.common.entities.vehicles.Rocket;
import earth.terrarium.adastra.common.menus.PlanetsMenu;
import earth.terrarium.adastra.common.registry.ModEntityTypes;
import earth.terrarium.adastra.common.utils.ModUtils;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ModUtils.class)
public final class ModUtilsMixin {
    @Overwrite(remap = false)
    public static boolean canTeleportToPlanet(Player var0, Planet var1) {
        if (GTORules.NO_SPACE_CHALLENGE.ㅤࣦࣵࣥ()) {
            return false;
        }

        if (GTCEu.isDev()) {
            var0.addTag("canTeleportToPlanet");
            return true;
        }

        AbstractContainerMenu var3 = var0.containerMenu;
        if (!(var0.containerMenu instanceof PlanetsMenu)) {
            return false;
        }

        PlanetsMenu var2 = (PlanetsMenu)var3;
        boolean var8;
        if (var8 = !var0.isCreative() && !var0.isSpectator()) {
            String[] var4;
            int var5 = (var4 = AdAstraConfig.disabledPlanets.split(",")).length;

            for (int var6 = 0; var6 < var5; var6++) {
                String var7;
                if ((var7 = var4[var6]).equals(var1.dimension().location().toString())) {
                    return false;
                }
            }
        }

        PlanetTravel var9 = PlanetTravel.of(var2);
        int var10 = PlanetManagement.requiredTier(var1, var0.level().dimension());
        if (var9 != null && var9.source() == TravelSource.SPACE_ELEVATOR) {
            if (var8 && var10 > var9.tier()) {
                return false;
            }

            var0.addTag("canTeleportToPlanet");
            return true;
        } else {
            if (!var8) {
                return true;
            }

            Rocket var11;
            Entity var12;
            return !((var12 = var0.getVehicle()) instanceof Rocket) || (var11 = (Rocket)var12).getY() < AdAstraConfig.atmosphereLeave
                ? false
                : var10 <= var11.tier();
        }
    }

    @Inject(method = "land", at = @At("HEAD"), remap = false, cancellable = true)
    private static void land(ServerPlayer var0, ServerLevel var1, Vec3 var2, CallbackInfo var3) {
        if (var0.removeTag("canTeleportToPlanet")) {
            var3.cancel();
            var0.moveTo(var2);
            Lander var4;
            if ((var4 = (Lander)((EntityType)ModEntityTypes.LANDER.get()).create(var1)) == null) {
                return;
            }

            var4.setPos(var2);
            var1.addFreshEntity(var4);
            ModUtils.teleportToDimension(var0, var1).startRiding(var4);
        }
    }
}
