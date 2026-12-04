package com.gtolib.utils.explosion;

import com.gtolib.ㅤࣦࣧࣳ;
import com.gtolib.ㅤࣩࣣࣹ;
import java.util.Iterator;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.enchantment.ProtectionEnchantment;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.Explosion.BlockInteraction;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.ForgeEventFactory;

public final class LargeExplosion {
    private static final float ㅤࣦࣵࣥ = 40.0F;
    private final Level ㅤࣺ࣬ࣾ;
    private final BlockPos ㅤ࣮࣭ࣺ;
    private final ㅤࣩࣣࣹ ㅤࣦࣨࣻ;
    private boolean ㅤ࣯ࣴ࣪;
    private boolean ㅤࣱࣳࣥ = true;
    private boolean ㅤࣥࣼࣷ = true;

    private LargeExplosion(Level var1, BlockPos var2, ㅤࣩࣣࣹ var3) {
        this.ㅤࣺ࣬ࣾ = var1;
        this.ㅤ࣮࣭ࣺ = var2.immutable();
        this.ㅤࣦࣨࣻ = var3;
    }

    public static LargeExplosion sphere(Level var0, BlockPos var1, int var2) {
        return new LargeExplosion(var0, var1, new ㅤࣩࣣࣹ.ㅤ࣮ࣤ࣪(var1.getX(), var1.getY(), var1.getZ(), Math.max(0, var2)));
    }

    public static LargeExplosion ㅤࣺ࣬ࣾ(Level var0, BlockPos var1, int var2) {
        return new LargeExplosion(var0, var1, new ㅤࣩࣣࣹ.ㅤ࣯ࣩࣥ(var1.getX(), var1.getZ(), Math.max(0, var2)));
    }

    public static LargeExplosion ㅤ࣮࣭ࣺ(Level var0, BlockPos var1, int var2) {
        var2 = (Math.max(1, var2) - 1) / 2;
        int var3 = var1.getX() >> 4;
        int var4 = var1.getZ() >> 4;
        return new LargeExplosion(
            var0, var1, new ㅤࣩࣣࣹ.ㅤࣩࣸࣻ(var3 - var2 << 4, -2147483648, var4 - var2 << 4, (var3 + var2 << 4) + 15, 2147483647, (var4 + var2 << 4) + 15)
        );
    }

    public static LargeExplosion ㅤࣦࣵࣥ(Level var0, BlockPos var1, BlockPos var2, BlockPos var3) {
        return new LargeExplosion(
            var0,
            var1,
            new ㅤࣩࣣࣹ.ㅤࣩࣸࣻ(
                Math.min(var2.getX(), var3.getX()),
                Math.min(var2.getY(), var3.getY()),
                Math.min(var2.getZ(), var3.getZ()),
                Math.max(var2.getX(), var3.getX()),
                Math.max(var2.getY(), var3.getY()),
                Math.max(var2.getZ(), var3.getZ())
            )
        );
    }

    public LargeExplosion ㅤࣦࣵࣥ(boolean var1) {
        this.ㅤ࣯ࣴ࣪ = var1;
        return this;
    }

    public LargeExplosion ㅤࣺ࣬ࣾ(boolean var1) {
        this.ㅤࣱࣳࣥ = var1;
        return this;
    }

    public LargeExplosion ㅤ࣮࣭ࣺ(boolean var1) {
        this.ㅤࣥࣼࣷ = var1;
        return this;
    }

    public boolean ㅤࣦࣵࣥ() {
        Level var2 = this.ㅤࣺ࣬ࣾ;
        if (this.ㅤࣺ࣬ࣾ instanceof ServerLevel) {
            ServerLevel var1 = (ServerLevel)var2;
            double var9 = this.ㅤ࣮࣭ࣺ.getX() + 0.5;
            double var4 = this.ㅤ࣮࣭ࣺ.getY() + 0.5;
            double var6 = this.ㅤ࣮࣭ࣺ.getZ() + 0.5;
            float var8 = Math.max(1.0F, Math.max(this.ㅤࣦࣨࣻ.maxX() - this.ㅤࣦࣨࣻ.minX(), this.ㅤࣦࣨࣻ.maxZ() - this.ㅤࣦࣨࣻ.minZ()) / 2.0F);
            Explosion var10 = new Explosion(var1, null, var9, var4, var6, var8, false, BlockInteraction.DESTROY);
            if (ForgeEventFactory.onExplosionStart(var1, var10)) {
                return false;
            }

            if (this.ㅤࣱࣳࣥ) {
                var8 = (1.0F + (var1.random.nextFloat() - var1.random.nextFloat()) * 0.2F) * 0.7F;
                var1.playSound(null, var9, var4, var6, SoundEvents.GENERIC_EXPLODE, SoundSource.BLOCKS, 4.0F, var8);
                var1.sendParticles(ParticleTypes.EXPLOSION_EMITTER, var9, var4, var6, 1, 0.0, 0.0, 0.0, 0.0);
            }

            var1.gameEvent(null, GameEvent.EXPLODE, new Vec3(var9, var4, var6));
            if (this.ㅤࣥࣼࣷ) {
                this.ㅤࣦࣵࣥ(var1, new Vec3(var9, var4, var6));
            }

            ㅤࣦࣧࣳ.ㅤࣦࣵࣥ(var1).ㅤࣦࣵࣥ(this.ㅤࣦࣨࣻ, this.ㅤ࣯ࣴ࣪, this.ㅤ࣮࣭ࣺ.getX() >> 4, this.ㅤ࣮࣭ࣺ.getZ() >> 4);
            return true;
        } else {
            return false;
        }
    }

    private void ㅤࣦࣵࣥ(ServerLevel var1, Vec3 var2) {
        DamageSource var3 = var1.damageSources().explosion(null, null);
        ㅤࣩࣣࣹ var5 = this.ㅤࣦࣨࣻ;
        if (this.ㅤࣦࣨࣻ instanceof ㅤࣩࣣࣹ.ㅤࣩࣸࣻ) {
            ㅤࣩࣣࣹ.ㅤࣩࣸࣻ var22 = (ㅤࣩࣣࣹ.ㅤࣩࣸࣻ)var5;
            AABB var24 = new AABB(
                var22.minX(),
                Math.max(var22.minY(), var1.getMinBuildHeight()),
                var22.minZ(),
                var22.maxX() + 1,
                Math.min(var22.maxY(), var1.getMaxBuildHeight()) + 1,
                var22.maxZ() + 1
            );
            Iterator var6 = var1.getEntities(null, var24).iterator();

            while (var6.hasNext()) {
                Entity var26;
                if (!(var26 = (Entity)var6.next()).ignoreExplosion()) {
                    var26.hurt(var3, 40.0F);
                }
            }
        } else {
            boolean var4;
            double var23 = (var4 = this.ㅤࣦࣨࣻ instanceof ㅤࣩࣣࣹ.ㅤ࣯ࣩࣥ) ? ((ㅤࣩࣣࣹ.ㅤ࣯ࣩࣥ)this.ㅤࣦࣨࣻ).radius() + 1 : (((ㅤࣩࣣࣹ.ㅤ࣮ࣤ࣪)this.ㅤࣦࣨࣻ).radius() + 1) * 2.0;
            AABB var7 = var4
                ? new AABB(var2.x - var23, var1.getMinBuildHeight(), var2.z - var23, var2.x + var23, var1.getMaxBuildHeight(), var2.z + var23)
                : new AABB(var2, var2).inflate(var23);
            Iterator var21 = var1.getEntities(null, var7).iterator();

            while (var21.hasNext()) {
                Entity var25;
                if (!(var25 = (Entity)var21.next()).ignoreExplosion()) {
                    double var9 = var25.getX() - var2.x;
                    double var11 = var4 ? 0.0 : var25.getY() - var2.y;
                    double var13 = var25.getZ() - var2.z;
                    double var15;
                    if (!((var15 = Math.sqrt(var9 * var9 + var11 * var11 + var13 * var13)) > var23)) {
                        double var17 = 1.0 - var15 / var23;
                        var25.hurt(var3, (float)((var17 * var17 + var17) / 2.0 * 7.0 * var23 + 1.0));
                        LivingEntity var8;
                        double var19 = var25 instanceof LivingEntity
                            ? ProtectionEnchantment.getExplosionKnockbackAfterDampener(var8 = (LivingEntity)var25, var17)
                            : var17;
                        if (var15 > 0.0) {
                            var25.setDeltaMovement(
                                var25.getDeltaMovement().add(var9 / var15 * var19, (var4 ? 0.5 : var11 / var15) * var19, var13 / var15 * var19)
                            );
                        }
                    }
                }
            }
        }
    }
}
