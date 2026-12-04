package com.gtolib.mixin.mc.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.GlowSquid;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.animal.Squid;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

@Mixin(GlowSquid.class)
public abstract class GlowSquidMixin extends Squid {
    protected GlowSquidMixin(EntityType<? extends Squid> var1, Level var2) {
        super(var1, var2);
    }

    public void tick() {
        this.discard();
    }

    @Overwrite
    public static boolean m_217017_(EntityType<? extends LivingEntity> var0, ServerLevelAccessor var1, MobSpawnType var2, BlockPos var3, RandomSource var4) {
        return false;
    }
}
