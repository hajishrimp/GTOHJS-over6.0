package com.gtolib.implant;

import com.gtolib.ㅤࣦ࣬ࣳ;
import com.suried.gtoutils.schedule.Cadence;
import com.suried.gtoutils.schedule.Scope;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.Tags.EntityTypes;

public final class Tether {
    public static final int RANGE = 16;
    private static final double ㅤ࣮࣭ࣺ = 2.5;
    private static final double ㅤࣦࣨࣻ = 8.0;
    private static final double ㅤ࣯ࣴ࣪ = 0.4;
    private static final double ㅤࣱࣳࣥ = 1.5;
    private static final double ㅤࣥࣼࣷ = 2.2;
    public static final int MAX_TICKS = 200;
    private static final int ㅤࣹࣳࣷ = 10;

    private Tether() {
    }

    static void ㅤࣦࣵࣥ(Scope var0, ServerPlayer var1, ㅤࣦ࣬ࣳ.ㅤࣣࣵࣼ var2) {
        Entity var4;
        if ((var4 = var2.ㅤࣺ࣬ࣾ().entity()) instanceof LivingEntity) {
            LivingEntity var3 = (LivingEntity)var4;
            if (ㅤࣦࣵࣥ(var1, var3) && Implants.ㅤࣺ࣬ࣾ(var1, Implants.TETHER, Implants.TETHER.active() * 10L)) {
                double var7 = Mth.clamp(var1.getEyePosition().distanceTo(var3.getBoundingBox().getCenter()), 2.5, 8.0);
                int[] var6 = new int[]{0};
                var0.repeat(
                    Cadence.EVERY_TICK,
                    () -> {
                        int var7x = ++var6[0];
                        if (var1.isAlive()
                            && var3.isAlive()
                            && var3.level() == var1.level()
                            && var7x <= 200
                            && !(var3.distanceToSqr(var1) > 1024.0)
                            && (var7x % 10 != 0 || Implants.ㅤࣺ࣬ࣾ(var1, Implants.TETHER, Implants.TETHER.active() * 10L))) {
                            Vec3 var8;
                            if ((var8 = var1.getEyePosition()
                                        .add(var1.getLookAngle().scale(var7))
                                        .subtract(0.0, var3.getBbHeight() / 2.0F, 0.0)
                                        .subtract(var3.position())
                                        .scale(0.4))
                                    .lengthSqr()
                                > 2.25) {
                                var8 = var8.normalize().scale(1.5);
                            }

                            ㅤࣦࣵࣥ(var3, var8);
                        } else {
                            var2.ㅤࣱࣳࣥ();
                        }
                    }
                );
                var0.onDispose(() -> {
                    if (var3.isAlive() && var2.ㅤࣦࣨࣻ() && var1.isAlive()) {
                        if (Implants.ㅤࣺ࣬ࣾ(var1, Implants.TETHER, Implants.TETHER.use())) {
                            ㅤࣦࣵࣥ(var3, var1.getLookAngle().scale(2.2).add(0.0, 0.25, 0.0));
                        }
                    }
                });
                return;
            }
        }

        var2.ㅤࣱࣳࣥ();
    }

    private static boolean ㅤࣦࣵࣥ(ServerPlayer var0, LivingEntity var1) {
        Player var2;
        return var1.getType().is(EntityTypes.BOSSES)
            ? false
            : !(var1 instanceof Player) || !(var2 = (Player)var1).isCreative() && !var2.isSpectator() && var0.canHarmPlayer(var2);
    }

    private static void ㅤࣦࣵࣥ(LivingEntity var0, Vec3 var1) {
        var0.setDeltaMovement(var1);
        var0.hurtMarked = true;
        var0.fallDistance = 0.0F;
    }
}
