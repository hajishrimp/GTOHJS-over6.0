package com.gtolib;

import net.minecraft.core.Direction;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public final class ㅤࣣࣣࣨ {
    private static final Matrix4f[] ㅤࣦࣵࣥ = new Matrix4f[24];
    private static final Matrix4f[] ㅤࣺ࣬ࣾ = new Matrix4f[24];

    private ㅤࣣࣣࣨ() {
    }

    public static Matrix4f ㅤࣦࣵࣥ(Direction var0, Direction var1) {
        return ㅤࣦࣵࣥ[(var0.ordinal() << 2) + var1.get2DDataValue()];
    }

    public static Matrix4f ㅤࣺ࣬ࣾ(Direction var0, Direction var1) {
        return ㅤࣺ࣬ࣾ[(var0.ordinal() << 2) + var1.get2DDataValue()];
    }

    static {
        Direction[] var0;
        int var1 = (var0 = Direction.values()).length;

        for (int var2 = 0; var2 < var1; var2++) {
            Direction var3 = var0[var2];

            for (int var4 = 0; var4 < 4; var4++) {
                Direction var5 = Direction.from2DDataValue(var4);
                Matrix4f var6 = new Matrix4f();
                Vector3f var7 = var3.step();
                Vector3f var8 = Direction.NORTH.step();
                Vector3f var9 = var3.step();
                if (var3 == Direction.SOUTH) {
                    var6.rotate(3.1415927F, 0.0F, 1.0F, 0.0F);
                    var7.rotateAxis(3.1415927F, 0.0F, 1.0F, 0.0F);
                } else if (var3 != Direction.NORTH) {
                    float var10 = (float)Math.acos(var8.dot(var9));
                    var8.cross(var9);
                    var6.rotate(var10, var8.x, var8.y, var8.z);
                    var7.rotateAxis(var10, var8.x, var8.y, var8.z);
                }

                var7.absolute();

                float var12 = switch (var5) {
                    case NORTH -> 0.0F;
                    case SOUTH -> 2.0F;
                    case WEST -> 3.0F;
                    case EAST -> 1.0F;
                    default -> throw new IllegalStateException();
                } * 1.5707964F;
                var6.rotate(var12, var7.x, var7.y, var7.z);
                int var11 = (var3.ordinal() << 2) + var4;
                ㅤࣦࣵࣥ[var11] = var6;
                ㅤࣺ࣬ࣾ[var11] = new Matrix4f(var6).invert();
            }
        }
    }
}
