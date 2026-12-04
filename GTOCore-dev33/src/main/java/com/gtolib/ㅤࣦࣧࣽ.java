package com.gtolib;

import com.gtolib.api.player.PlayerData;
import com.gtolib.api.player.attribute.PlayerAttributes;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.player.Abilities;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.material.Fluids;

public final class ㅤࣦࣧࣽ {
    private ㅤࣦࣧࣽ() {
    }

    public static int ㅤࣦࣵࣥ(LivingEntity var0, RandomSource var1, int var2) {
        int var3;
        return (var3 = EnchantmentHelper.getRespiration(var0)) > 0 && var1.nextInt(var3 + 1) > 0 ? var2 : var2 - 1;
    }

    public static void ㅤࣦࣵࣥ(LivingEntity var0, PlayerData var1) {
        if (var0.xxa == 0.0F && var0.zza == 0.0F && var1.ㅤࣲ࣯ࣣ().ㅤࣺ࣬ࣾ(PlayerAttributes.ㅤ࣭ࣩࣶ)) {
            var0.setDeltaMovement(var0.getDeltaMovement().multiply(0.5, 1.0, 0.5));
        }
    }

    public static void ㅤࣦࣵࣥ(Player var0, PlayerData var1, Abilities var2) {
        if (var1.ㅤࣲ࣯ࣣ().ㅤࣺ࣬ࣾ(PlayerAttributes.ㅤࣹ࣪ࣵ) && var2.flying) {
            var0.noPhysics = true;
            var0.setForcedPose(Pose.STANDING);
        }
    }

    public static void ㅤࣦࣵࣥ(LivingEntity var0, PlayerData var1, boolean var2) {
        if (var2 && var0.isAffectedByFluids() && var1.ㅤࣥࣼࣷ()) {
            var0.jumpInFluid(Fluids.WATER.getFluidType());
        }
    }

    public static void ㅤࣺ࣬ࣾ(LivingEntity var0, PlayerData var1) {
        if (var1.ㅤࣥࣼࣷ()) {
            var0.resetFallDistance();
        }
    }

    public static void ㅤࣦࣵࣥ(
        PlayerData var0, Level var1, Player var2, double var3, double var5, double var7, SoundEvent var9, SoundSource var10, float var11, float var12
    ) {
        boolean var13 = var9 == SoundEvents.PLAYER_SWIM || var9 == SoundEvents.PLAYER_SPLASH || var9 == SoundEvents.PLAYER_SPLASH_HIGH_SPEED;
        if (!var0.ㅤࣥࣼࣷ() || !var13) {
            var1.playSound(var2, var3, var5, var7, var9, var10, var11, var12);
        }
    }
}
