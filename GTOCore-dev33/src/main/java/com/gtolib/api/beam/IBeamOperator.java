package com.gtolib.api.beam;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

public interface IBeamOperator {
    void ㅤࣦࣵࣥ(BeamRay var1, Vec3 var2, BeamRoutes var3);

    void ㅤࣦࣵࣥ(BeamBatch var1);

    default double ㅤࣦࣵࣥ(BeamRay var1, BlockPos var2, double var3, double var5) {
        return var3;
    }

    default boolean ㅤࣦࣵࣥ() {
        return false;
    }

    default boolean ㅤࣺ࣬ࣾ() {
        return false;
    }

    default void ㅤࣺ࣬ࣾ(BeamBatch var1) {
    }

    default void ㅤ࣮࣭ࣺ() {
    }

    @Nullable
    default Vec3 ㅤࣦࣨࣻ() {
        return null;
    }

    default void ㅤࣦࣵࣥ(Level var1, BlockPos var2) {
        BeamManager.ㅤࣦࣵࣥ(var1, var2);
    }

    default void ㅤࣺ࣬ࣾ(Level var1, BlockPos var2) {
        BeamManager.ㅤࣺ࣬ࣾ(var1, var2);
    }
}
