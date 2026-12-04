package com.gtolib;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Pose;

public final class ㅤ࣭ࣸࣧ extends Entity {
    public ㅤ࣭ࣸࣧ(ClientLevel var1) {
        super(EntityType.MARKER, var1);
        this.noPhysics = true;
        this.setNoGravity(true);
    }

    protected void defineSynchedData() {
    }

    protected void readAdditionalSaveData(CompoundTag var1) {
    }

    protected void addAdditionalSaveData(CompoundTag var1) {
    }

    protected float getEyeHeight(Pose var1, EntityDimensions var2) {
        return 0.0F;
    }

    public boolean isSpectator() {
        return true;
    }

    public void ㅤࣦࣵࣥ() {
        this.xo = this.getX();
        this.yo = this.getY();
        this.zo = this.getZ();
        this.xOld = this.xo;
        this.yOld = this.yo;
        this.zOld = this.zo;
        this.yRotO = this.getYRot();
        this.xRotO = this.getXRot();
    }
}
