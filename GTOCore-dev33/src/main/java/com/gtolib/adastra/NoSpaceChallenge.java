package com.gtolib.adastra;

import com.gregtechceu.gtceu.api.machine.MetaMachine;
import com.gtocore.config.GTORules;
import com.gtolib.api.annotation.DataGeneratorScanned;
import com.gtolib.api.annotation.KeepName;
import com.gtolib.api.annotation.language.RegisterLanguage;
import earth.terrarium.adastra.api.systems.GravityApi;
import earth.terrarium.adastra.common.entities.vehicles.Rocket;
import earth.terrarium.adastra.common.menus.base.PlanetsMenuProvider;
import earth.terrarium.botarium.common.menu.ExtraDataMenuProvider;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.EntityMountEvent;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@DataGeneratorScanned
public final class NoSpaceChallenge {
    @RegisterLanguage(
        cn = "\u4e0d\u4e0a\u5929\u6311\u6218\u5df2\u5f00\u542f\uff0c\u65e0\u6cd5\u4e58\u5750\u706b\u7bad\u6216\u6253\u5f00\u661f\u56fe",
        en = "No Space Challenge is enabled: riding rockets and opening the star map are disabled"
    )
    @KeepName
    public static final String TRAVEL_DISABLED = "gtocore.rule.research.no_space_challenge.travel_disabled";

    private NoSpaceChallenge() {
    }

    public static void ㅤࣦࣵࣥ() {
        MinecraftForge.EVENT_BUS.addListener(NoSpaceChallenge::ㅤࣦࣵࣥ);
    }

    private static void ㅤࣦࣵࣥ(EntityMountEvent var0) {
        Entity var1;
        Player var2;
        if (var0.isMounting()
            && var0.getEntityBeingMounted() instanceof Rocket
            && (var1 = var0.getEntityMounting()) instanceof Player
            && ㅤࣦࣵࣥ(var2 = (Player)var1)) {
            var0.setCanceled(true);
        }
    }

    public static void ㅤࣦࣵࣥ(Player var0, ExtraDataMenuProvider var1, CallbackInfo var2) {
        if (var1 instanceof PlanetsMenuProvider && ㅤࣦࣵࣥ(var0)) {
            var2.cancel();
        }
    }

    private static boolean ㅤࣦࣵࣥ(Player var0) {
        if (!GTORules.NO_SPACE_CHALLENGE.ㅤࣦࣵࣥ()) {
            return false;
        }

        if (!var0.level().isClientSide) {
            var0.displayClientMessage(Component.translatable("gtocore.rule.research.no_space_challenge.travel_disabled"), true);
        }

        return true;
    }

    public static boolean testGravity(MetaMachine var0, boolean var1) {
        if (!GTORules.NO_SPACE_CHALLENGE.ㅤࣦࣵࣥ()) {
            return false;
        }

        float var2 = GravityApi.API.getGravity(var0.getLevel(), var0.getPos().relative(var0.getFrontFacing()));
        return var1 ? var2 == 0.0F : var2 > 15.0F;
    }
}
