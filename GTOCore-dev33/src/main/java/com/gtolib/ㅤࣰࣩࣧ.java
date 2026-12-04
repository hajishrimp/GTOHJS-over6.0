package com.gtolib;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Direction.Axis;

public record ㅤࣰࣩࣧ(Direction facing, int spin) {
    public ㅤࣰࣩࣧ(Direction facing, int spin) {
        this.facing = facing;
        this.spin = spin;
    }

    public static ㅤࣰࣩࣧ ㅤࣦࣵࣥ(Direction var0, int var1) {
        return new ㅤࣰࣩࣧ(var0, var0.getAxis() == Axis.Y ? var1 & 3 : 0);
    }

    public Direction ㅤࣦࣵࣥ() {
        return this.facing.getAxis() == Axis.Y ? Direction.from2DDataValue(this.spin) : Direction.UP;
    }

    public Direction ㅤࣺ࣬ࣾ() {
        return this.ㅤࣦࣵࣥ().getOpposite();
    }

    public Direction ㅤ࣮࣭ࣺ() {
        switch (this.facing) {
            case UP:
                return this.ㅤࣦࣵࣥ().getClockWise();
            case DOWN:
                return this.ㅤࣦࣵࣥ().getCounterClockWise();
            default:
                return this.facing.getCounterClockWise();
        }
    }

    public Direction ㅤࣦࣨࣻ() {
        return this.ㅤ࣮࣭ࣺ().getOpposite();
    }

    public int ㅤࣦࣵࣥ(BlockPos var1) {
        return ㅤࣦࣵࣥ(var1, this.ㅤ࣮࣭ࣺ());
    }

    public int ㅤࣺ࣬ࣾ(BlockPos var1) {
        return ㅤࣦࣵࣥ(var1, this.ㅤࣺ࣬ࣾ());
    }

    public int ㅤ࣮࣭ࣺ(BlockPos var1) {
        return ㅤࣦࣵࣥ(var1, this.facing);
    }

    public BlockPos ㅤࣦࣵࣥ(BlockPos var1, int var2, int var3) {
        return var1.relative(this.ㅤ࣮࣭ࣺ(), var2).relative(this.ㅤࣺ࣬ࣾ(), var3);
    }

    private static int ㅤࣦࣵࣥ(BlockPos var0, Direction var1) {
        return var0.getX() * var1.getStepX() + var0.getY() * var1.getStepY() + var0.getZ() * var1.getStepZ();
    }
}
