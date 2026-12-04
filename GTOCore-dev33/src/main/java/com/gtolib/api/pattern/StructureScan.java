package com.gtolib.api.pattern;

import com.gregtechceu.gtceu.api.pattern.util.RelativeDirection;
import it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

public final class StructureScan {
    private RelativeDirection[] ㅤ࣮࣭ࣺ;
    public String[][] ㅤࣦࣵࣥ;
    public final Reference2CharLinkedOpenHashMap<Block> ㅤࣺ࣬ࣾ = new Reference2CharLinkedOpenHashMap();

    public StructureScan(Level var1, int var2, int var3, int var4, int var5, int var6, int var7) {
        this.ㅤ࣮࣭ࣺ = new RelativeDirection[]{RelativeDirection.LEFT, RelativeDirection.UP, RelativeDirection.FRONT};
        this.ㅤࣦࣵࣥ = new String[var5 + 1 - var2][var6 + 1 - var3];
        this.ㅤࣺ࣬ࣾ.put(Blocks.AIR, ' ');
        char var8 = 'A';

        for (int var9 = var2; var9 <= var5; var9++) {
            for (int var10 = var3; var10 <= var6; var10++) {
                StringBuilder var11 = new StringBuilder();

                for (int var12 = var4; var12 <= var7; var12++) {
                    Block var13 = var1.getBlockState(new BlockPos(var9, var10, var12)).getBlock();
                    if (!this.ㅤࣺ࣬ࣾ.containsKey(var13)) {
                        this.ㅤࣺ࣬ࣾ.put(var13, var8);
                        var8++;
                    }

                    var11.append(this.ㅤࣺ࣬ࣾ.getChar(var13));
                }

                this.ㅤࣦࣵࣥ[var9 - var2][var10 - var3] = var11.toString();
            }
        }

        RelativeDirection[] var14 = getDir(Direction.NORTH);
        this.changeDir(var14[0], var14[1], var14[2]);
    }

    public static RelativeDirection[] getDir(Direction var0) {
        if (var0 == Direction.WEST) {
            return new RelativeDirection[]{RelativeDirection.LEFT, RelativeDirection.UP, RelativeDirection.BACK};
        } else if (var0 == Direction.EAST) {
            return new RelativeDirection[]{RelativeDirection.RIGHT, RelativeDirection.UP, RelativeDirection.FRONT};
        } else if (var0 == Direction.NORTH) {
            return new RelativeDirection[]{RelativeDirection.BACK, RelativeDirection.UP, RelativeDirection.RIGHT};
        } else if (var0 == Direction.SOUTH) {
            return new RelativeDirection[]{RelativeDirection.FRONT, RelativeDirection.UP, RelativeDirection.LEFT};
        } else {
            return var0 == Direction.DOWN
                ? new RelativeDirection[]{RelativeDirection.RIGHT, RelativeDirection.BACK, RelativeDirection.UP}
                : new RelativeDirection[]{RelativeDirection.LEFT, RelativeDirection.FRONT, RelativeDirection.UP};
        }
    }

    public void changeDir(RelativeDirection var1, RelativeDirection var2, RelativeDirection var3) {
        if (!var1.isSameAxis(var2) && !var2.isSameAxis(var3) && !var3.isSameAxis(var1)) {
            char[][][] var4 = new char[this.ㅤ࣮࣭ࣺ[0].isSameAxis(var3)
                ? this.ㅤࣦࣵࣥ[0][0].length()
                : (this.ㅤ࣮࣭ࣺ[1].isSameAxis(var3) ? this.ㅤࣦࣵࣥ[0].length : this.ㅤࣦࣵࣥ.length)][this.ㅤ࣮࣭ࣺ[0].isSameAxis(var2)
                ? this.ㅤࣦࣵࣥ[0][0].length()
                : (this.ㅤ࣮࣭ࣺ[1].isSameAxis(var2) ? this.ㅤࣦࣵࣥ[0].length : this.ㅤࣦࣵࣥ.length)][this.ㅤ࣮࣭ࣺ[0].isSameAxis(var1)
                ? this.ㅤࣦࣵࣥ[0][0].length()
                : (this.ㅤ࣮࣭ࣺ[1].isSameAxis(var1) ? this.ㅤࣦࣵࣥ[0].length : this.ㅤࣦࣵࣥ.length)];

            for (int var5 = 0; var5 < this.ㅤࣦࣵࣥ.length; var5++) {
                for (int var6 = 0; var6 < this.ㅤࣦࣵࣥ[0].length; var6++) {
                    int var7 = this.ㅤࣦࣵࣥ[0][0].length();

                    for (int var8 = 0; var8 < var7; var8++) {
                        char var9 = this.ㅤࣦࣵࣥ[var5][var6].charAt(var8);
                        int var10 = 0;
                        int var11 = 0;
                        int var12 = 0;
                        if (this.ㅤ࣮࣭ࣺ[2].isSameAxis(var3)) {
                            if (this.ㅤ࣮࣭ࣺ[2] == var3) {
                                var10 = var5;
                            } else {
                                var10 = this.ㅤࣦࣵࣥ.length - var5 - 1;
                            }
                        } else if (this.ㅤ࣮࣭ࣺ[2].isSameAxis(var2)) {
                            if (this.ㅤ࣮࣭ࣺ[2] == var2) {
                                var11 = var5;
                            } else {
                                var11 = this.ㅤࣦࣵࣥ.length - var5 - 1;
                            }
                        } else if (this.ㅤ࣮࣭ࣺ[2].isSameAxis(var1)) {
                            if (this.ㅤ࣮࣭ࣺ[2] == var1) {
                                var12 = var5;
                            } else {
                                var12 = this.ㅤࣦࣵࣥ.length - var5 - 1;
                            }
                        }

                        if (this.ㅤ࣮࣭ࣺ[1].isSameAxis(var3)) {
                            if (this.ㅤ࣮࣭ࣺ[1] == var3) {
                                var10 = var6;
                            } else {
                                var10 = this.ㅤࣦࣵࣥ[0].length - var6 - 1;
                            }
                        } else if (this.ㅤ࣮࣭ࣺ[1].isSameAxis(var2)) {
                            if (this.ㅤ࣮࣭ࣺ[1] == var2) {
                                var11 = var6;
                            } else {
                                var11 = this.ㅤࣦࣵࣥ[0].length - var6 - 1;
                            }
                        } else if (this.ㅤ࣮࣭ࣺ[1].isSameAxis(var1)) {
                            if (this.ㅤ࣮࣭ࣺ[1] == var1) {
                                var12 = var6;
                            } else {
                                var12 = this.ㅤࣦࣵࣥ[0].length - var6 - 1;
                            }
                        }

                        if (this.ㅤ࣮࣭ࣺ[0].isSameAxis(var3)) {
                            if (this.ㅤ࣮࣭ࣺ[0] == var3) {
                                var10 = var8;
                            } else {
                                var10 = this.ㅤࣦࣵࣥ[0][0].length() - var8 - 1;
                            }
                        } else if (this.ㅤ࣮࣭ࣺ[0].isSameAxis(var2)) {
                            if (this.ㅤ࣮࣭ࣺ[0] == var2) {
                                var11 = var8;
                            } else {
                                var11 = this.ㅤࣦࣵࣥ[0][0].length() - var8 - 1;
                            }
                        } else if (this.ㅤ࣮࣭ࣺ[0].isSameAxis(var1)) {
                            if (this.ㅤ࣮࣭ࣺ[0] == var1) {
                                var12 = var8;
                            } else {
                                var12 = this.ㅤࣦࣵࣥ[0][0].length() - var8 - 1;
                            }
                        }

                        var4[var10][var11][var12] = var9;
                    }
                }
            }

            this.ㅤࣦࣵࣥ = new String[var4.length][var4[0].length];

            for (int var13 = 0; var13 < this.ㅤࣦࣵࣥ.length; var13++) {
                for (int var14 = 0; var14 < this.ㅤࣦࣵࣥ[0].length; var14++) {
                    StringBuilder var15 = new StringBuilder();
                    char[] var16;
                    int var17 = (var16 = var4[var13][var14]).length;

                    for (int var18 = 0; var18 < var17; var18++) {
                        char var19 = var16[var18];
                        var15.append(var19);
                    }

                    this.ㅤࣦࣵࣥ[var13][var14] = var15.toString();
                }
            }

            this.ㅤ࣮࣭ࣺ = new RelativeDirection[]{var1, var2, var3};
        }
    }
}
