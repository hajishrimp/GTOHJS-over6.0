package com.gtolib.implant;

import com.gtolib.ㅤࣦ࣬ࣳ;
import com.gtolib.ㅤ࣯ࣶࣺ;
import com.gtolib.ㅤࣾࣽ࣬;
import com.suried.gtoutils.schedule.Cadence;
import com.suried.gtoutils.schedule.Scope;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class ChargeCannon {
    public static final int RANGE = 64;
    public static final int FULL_CHARGE = 60;
    private static final int ㅤࣹࣳࣷ = 100;
    public static final int MIN_COST_DIVISOR = 8;
    public static final float MIN_DAMAGE = 20.0F;
    public static final float MAX_DAMAGE = 120.0F;
    public static final float MIN_RADIUS = 2.0F;
    public static final float MAX_RADIUS = 4.0F;

    private ChargeCannon() {
    }

    static void ㅤࣦࣵࣥ(Scope var0, ServerPlayer var1, ㅤࣦ࣬ࣳ.ㅤࣣࣵࣼ var2) {
        int[] var3 = new int[]{0};
        var0.repeat(Cadence.EVERY_TICK, () -> {
            if (var1.isAlive() && Implants.ㅤࣦࣵࣥ(var1, Implants.CANNON)) {
                if (++var3[0] >= 100) {
                    var2.ㅤ࣯ࣴ࣪();
                }
            } else {
                var2.ㅤࣱࣳࣥ();
            }
        });
        var0.onDispose(() -> {
            if (var2.ㅤ࣮࣭ࣺ() && var1.isAlive()) {
                ㅤࣦࣵࣥ(var1, Math.min(1.0F, var3[0] / 60.0F));
            }
        });
    }

    static void ㅤࣦࣵࣥ(Player var0, float var1, float var2, List<Entity> var3) {
        ㅤࣦࣵࣥ(var0, ㅤ࣯ࣶࣺ.ㅤࣺ࣬ࣾ(var0, 64.0, ㅤ࣯ࣶࣺ.ㅤࣦࣵࣥ, var1), ㅤࣦࣵࣥ(Math.min(1.0F, var2 / 60.0F)), var3);
    }

    private static float ㅤࣦࣵࣥ(float var0) {
        return 2.0F + var0 * 2.0F;
    }

    private static void ㅤࣦࣵࣥ(Player var0, Vec3 var1, float var2, List<? super LivingEntity> var3) {
        Iterator var4 = var0.level().getEntitiesOfClass(LivingEntity.class, new AABB(var1, var1).inflate(var2)).iterator();

        while (var4.hasNext()) {
            LivingEntity var5;
            if ((var5 = (LivingEntity)var4.next()) != var0
                && var5.isAlive()
                && !(var5 instanceof Player var6 && !var0.canHarmPlayer(var6))
                && var5.getBoundingBox().distanceToSqr(var1) <= var2 * var2) {
                var3.add(var5);
            }
        }
    }

    private static void ㅤࣦࣵࣥ(ServerPlayer var0, float var1) {
        long var2;
        long var4 = (var2 = Implants.CANNON.use()) / 8L;
        if (Implants.ㅤࣺ࣬ࣾ(var0, Implants.CANNON, var4 + (long)((float)(var2 - var4) * var1))) {
            ServerLevel var9 = var0.serverLevel();
            Vec3 var3 = ㅤ࣯ࣶࣺ.ㅤࣺ࣬ࣾ(var0, 64.0, ㅤ࣯ࣶࣺ.ㅤࣦࣵࣥ);
            float var10 = ㅤࣦࣵࣥ(var1);
            float var5 = 20.0F + 100.0F * var1;
            DamageSource var6 = var0.damageSources().explosion(var0, var0);
            ArrayList var7 = new ArrayList();
            ㅤࣦࣵࣥ(var0, var3, var10, var7);
            Iterator var11 = var7.iterator();

            while (var11.hasNext()) {
                LivingEntity var8;
                (var8 = (LivingEntity)var11.next()).invulnerableTime = 0;
                var8.hurt(var6, (float)(var5 * (1.0 - 0.5 * Math.sqrt(var8.getBoundingBox().distanceToSqr(var3)) / var10)));
            }

            var9.playSound(null, var3.x, var3.y, var3.z, SoundEvents.GENERIC_EXPLODE, SoundSource.PLAYERS, 1.2F, 1.5F - 0.4F * var1);
            ㅤࣾࣽ࣬.ㅤࣦࣵࣥ(var9, var3, var3x -> {
                var3x.writeByte(5);
                var3x.writeVarInt(var0.getId());
                ㅤࣾࣽ࣬.ㅤࣦࣵࣥ(var3x, var3);
                var3x.writeFloat(var1);
            });
        }
    }
}
