package com.gtolib;

import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

public final class ㅤࣣࣸࣴ {
    public static final int ㅤࣦࣵࣥ = -1;
    private static final ConcurrentHashMap<Integer, VoxelShape> ㅤࣺ࣬ࣾ = new ConcurrentHashMap<>();
    private static final VoxelShape ㅤ࣮࣭ࣺ = Block.box(6.0, 6.0, 6.0, 10.0, 10.0, 10.0);
    private static final VoxelShape[] ㅤࣦࣨࣻ = new VoxelShape[6];
    private static final VoxelShape[] ㅤ࣯ࣴ࣪ = new VoxelShape[6];
    private static final VoxelShape[] ㅤࣱࣳࣥ = new VoxelShape[6];
    private static final AABB[] ㅤࣥࣼࣷ = new AABB[6];
    private static final AABB[] ㅤࣹࣳࣷ = new AABB[6];

    private ㅤࣣࣸࣴ() {
    }

    private static VoxelShape ㅤࣦࣵࣥ(Direction var0, double var1, double var3, double var5, double var7) {
        switch (var0) {
            case DOWN:
                return Block.box(var1, var5, var1, var3, var7, var3);
            case UP:
                return Block.box(var1, 16.0 - var7, var1, var3, 16.0 - var5, var3);
            case NORTH:
                return Block.box(var1, var1, var5, var3, var3, var7);
            case SOUTH:
                return Block.box(var1, var1, 16.0 - var7, var3, var3, 16.0 - var5);
            case WEST:
                return Block.box(var5, var1, var1, var7, var3, var3);
            case EAST:
                return Block.box(16.0 - var7, var1, var1, 16.0 - var5, var3, var3);
            default:
                throw new MatchException(null, null);
        }
    }

    public static VoxelShape ㅤࣦࣵࣥ(Direction var0, byte var1) {
        return var1 == 1 ? ㅤ࣯ࣴ࣪[var0.get3DDataValue()] : ㅤࣱࣳࣥ[var0.get3DDataValue()];
    }

    public static int ㅤࣦࣵࣥ(BlockGetter var0, BlockPos var1, BlockState var2, @Nullable ㅤ࣯࣮ࣽ[] var3) {
        int var10;
        if ((var10 = (Integer)var2.getValue(ㅤ࣯ࣺࣴ.ㅤࣦࣵࣥ)) == 0) {
            return 0;
        }

        int var4 = 0;
        Direction[] var5;
        int var6 = (var5 = Direction.values()).length;

        for (int var7 = 0; var7 < var6; var7++) {
            Direction var8;
            int var9 = (var8 = var5[var7]).get3DDataValue();
            if (var3 != null && var3[var9] != null) {
                var4 |= 1 << var9;
            } else {
                BlockState var11;
                if ((var11 = var0.getBlockState(var1.relative(var8))).getBlock() instanceof ㅤ࣯ࣺࣴ && ㅤ࣯ࣺࣴ.ㅤࣦࣵࣥ(var10, (Integer)var11.getValue(ㅤ࣯ࣺࣴ.ㅤࣦࣵࣥ))) {
                    var4 |= 1 << var9;
                }
            }
        }

        return var4;
    }

    public static int ㅤࣦࣵࣥ(boolean var0, int var1, @Nullable ㅤ࣯࣮ࣽ[] var2) {
        var0 = (var0 ? 1 : 0) | var1 << 1;
        if (var2 != null) {
            for (int var4 = 0; var4 < 6; var4++) {
                if (var2[var4] != null) {
                    var0 |= var2[var4].ㅤ࣯ࣴ࣪ << 7 + (var4 << 1);
                }
            }
        }

        return var0;
    }

    public static VoxelShape ㅤࣺ࣬ࣾ(boolean var0, int var1, @Nullable ㅤ࣯࣮ࣽ[] var2) {
        return ㅤࣺ࣬ࣾ.computeIfAbsent(ㅤࣦࣵࣥ(var0, var1, var2), var0x -> ㅤࣦࣵࣥ(var0x.intValue()));
    }

    private static VoxelShape ㅤࣦࣵࣥ(int var0) {
        VoxelShape var1 = Shapes.empty();
        if ((var0 & 1) != 0) {
            var1 = ㅤ࣮࣭ࣺ;

            for (int var2 = 0; var2 < 6; var2++) {
                if ((var0 >> var2 + 1 & 1) != 0) {
                    var1 = Shapes.or(var1, ㅤࣦࣨࣻ[var2]);
                }
            }
        }

        for (int var4 = 0; var4 < 6; var4++) {
            int var3;
            if ((var3 = var0 >> 7 + (var4 << 1) & 3) == 1) {
                var1 = Shapes.or(var1, ㅤ࣯ࣴ࣪[var4]);
            } else if (var3 == 2) {
                var1 = Shapes.or(var1, ㅤࣱࣳࣥ[var4]);
            }
        }

        return var1.isEmpty() ? ㅤ࣮࣭ࣺ : var1.optimize();
    }

    public static int ㅤࣦࣵࣥ(Vec3 var0, boolean var1, @Nullable ㅤ࣯࣮ࣽ[] var2) {
        return ㅤࣦࣵࣥ(var0.x, var0.y, var0.z, var1, var2);
    }

    public static int ㅤࣦࣵࣥ(double var0, double var2, double var4, boolean var6, @Nullable ㅤ࣯࣮ࣽ[] var7) {
        int var8 = -2147483648;
        double var9 = 1.7976931348623157E308;
        if (var7 != null) {
            for (int var11 = 0; var11 < 6; var11++) {
                ㅤ࣯࣮ࣽ var12;
                AABB var21;
                if ((var12 = var7[var11]) != null && (var21 = var12.ㅤ࣯ࣴ࣪ == 1 ? ㅤࣥࣼࣷ[var11] : ㅤࣹࣳࣷ[var11]).contains(var0, var2, var4)) {
                    double var13 = (var21.minX + var21.maxX) * 0.5 - var0;
                    double var15 = (var21.minY + var21.maxY) * 0.5 - var2;
                    double var17 = (var21.minZ + var21.maxZ) * 0.5 - var4;
                    double var19;
                    if ((var19 = var13 * var13 + var15 * var15 + var17 * var17) < var9) {
                        var9 = var19;
                        var8 = var11;
                    }
                }
            }
        }

        if (var8 != -2147483648) {
            return var8;
        } else {
            return var6 ? -1 : -2147483648;
        }
    }

    static {
        Direction[] var0;
        int var1 = (var0 = Direction.values()).length;

        for (int var2 = 0; var2 < var1; var2++) {
            Direction var3;
            int var4 = (var3 = var0[var2]).get3DDataValue();
            ㅤࣦࣨࣻ[var4] = ㅤࣦࣵࣥ(var3, 6.0, 10.0, 0.0, 6.0);
            ㅤ࣯ࣴ࣪[var4] = Shapes.or(ㅤࣦࣵࣥ(var3, 0.0, 16.0, 0.0, 1.0), ㅤࣦࣵࣥ(var3, 4.0, 12.0, 1.0, 2.0));
            ㅤࣱࣳࣥ[var4] = Shapes.or(ㅤࣦࣵࣥ(var3, 2.0, 14.0, 0.0, 1.0), ㅤࣦࣵࣥ(var3, 4.0, 12.0, 1.0, 2.0));
            ㅤࣥࣼࣷ[var4] = ㅤ࣯ࣴ࣪[var4].bounds().inflate(0.002);
            ㅤࣹࣳࣷ[var4] = ㅤࣱࣳࣥ[var4].bounds().inflate(0.002);
        }
    }
}
