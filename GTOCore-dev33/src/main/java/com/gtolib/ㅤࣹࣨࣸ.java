package com.gtolib;

import it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public final class ㅤࣹࣨࣸ {
    private static final int ㅤࣦࣵࣥ = 8192;

    private ㅤࣹࣨࣸ() {
    }

    public static Map<UUID, ㅤࣹࣨࣸ.ㅤࣩࣸࣻ> ㅤࣦࣵࣥ(ServerLevel var0, BlockPos var1, Direction var2, ㅤ࣯࣮ࣽ var3) {
        return ㅤࣦࣵࣥ(var0, var1, var2, var3, null);
    }

    public static Map<UUID, ㅤࣹࣨࣸ.ㅤࣩࣸࣻ> ㅤࣦࣵࣥ(ServerLevel var0, BlockPos var1, Direction var2, ㅤ࣯࣮ࣽ var3, @Nullable LongArrayList var4) {
        LinkedHashMap var5 = new LinkedHashMap();
        ㅤࣰࣩࣧ var14 = ㅤࣰࣩࣧ.ㅤࣦࣵࣥ(var2, var3.ㅤࣹࣳࣷ);
        LongOpenHashSet var6 = new LongOpenHashSet();
        LongArrayFIFOQueue var7 = new LongArrayFIFOQueue();
        int var8 = 0;

        for (int var9 = Math.max(1, var3.ㅤ࣭ࣩࣶ); var8 < var9; var8++) {
            int var10 = 0;

            for (int var11 = Math.max(1, var3.ㅤࣹࣦ࣪); var10 < var11; var10++) {
                BlockPos var12 = var14.ㅤࣦࣵࣥ(var1, var8, var10);
                if (var6.add(var12.asLong())) {
                    var7.enqueue(var12.asLong());
                }
            }
        }

        while (!var7.isEmpty() && var6.size() <= 8192) {
            BlockPos var18 = BlockPos.of(var7.dequeueLong());
            BlockEntity var20;
            if (var0.isLoaded(var18) && (var20 = var0.getBlockEntity(var18)) instanceof ㅤ࣭ࣧ࣫) {
                ㅤ࣭ࣧ࣫ var19 = (ㅤ࣭ࣧ࣫)var20;

                for (int var21 = 0; var21 < 6; var21++) {
                    ㅤ࣯࣮ࣽ var23;
                    if ((var23 = var19.ㅤࣦࣵࣥ()[var21]) != null && var23.ㅤ࣮࣭ࣺ() && var23.ㅤࣲࣦࣻ != null) {
                        var5.putIfAbsent(var23.ㅤࣲࣦࣻ, new ㅤࣹࣨࣸ.ㅤࣩࣸࣻ(var18, Direction.from3DDataValue(var21), var23));
                    }
                }

                int var22;
                if (ㅤ࣯ࣺࣴ.ㅤࣦࣵࣥ(var22 = (Integer)var19.getBlockState().getValue(ㅤ࣯ࣺࣴ.ㅤࣦࣵࣥ))) {
                    if (var4 != null) {
                        var4.add(var18.asLong());
                    }

                    Direction[] var24;
                    int var25 = (var24 = Direction.values()).length;

                    for (int var13 = 0; var13 < var25; var13++) {
                        var2 = var24[var13];
                        BlockPos var16 = var18.relative(var2);
                        BlockState var17;
                        if (!var6.contains(var16.asLong())
                            && var0.isLoaded(var16)
                            && (var17 = var0.getBlockState(var16)).getBlock() instanceof ㅤ࣯ࣺࣴ
                            && ㅤ࣯ࣺࣴ.ㅤࣦࣵࣥ(var22, (Integer)var17.getValue(ㅤ࣯ࣺࣴ.ㅤࣦࣵࣥ))) {
                            var6.add(var16.asLong());
                            var7.enqueue(var16.asLong());
                        }
                    }
                }
            }
        }

        return var5;
    }

    public static int ㅤࣦࣵࣥ(ServerLevel var0, BlockPos var1) {
        LongOpenHashSet var2 = new LongOpenHashSet();
        LongOpenHashSet var3 = new LongOpenHashSet();
        LongArrayFIFOQueue var4 = new LongArrayFIFOQueue();
        var3.add(var1.asLong());
        var4.enqueue(var1.asLong());

        while (!var4.isEmpty() && var3.size() <= 8192) {
            var1 = BlockPos.of(var4.dequeueLong());
            BlockEntity var6;
            if (var0.isLoaded(var1) && (var6 = var0.getBlockEntity(var1)) instanceof ㅤ࣭ࣧ࣫) {
                ㅤ࣭ࣧ࣫ var5 = (ㅤ࣭ࣧ࣫)var6;

                for (int var13 = 0; var13 < 6; var13++) {
                    ㅤ࣯࣮ࣽ var7;
                    if ((var7 = var5.ㅤࣦࣵࣥ()[var13]) != null && var7.ㅤࣹࣳࣷ()) {
                        BlockPos var8 = ㅤࣰࣩࣧ.ㅤࣦࣵࣥ(Direction.from3DDataValue(var13), var7.ㅤࣹࣳࣷ).ㅤࣦࣵࣥ(var1, -var7.ㅤ࣭ࣤࣳ, -var7.ㅤࣰࣥࣳ);
                        var2.add(var8.asLong() * 6L + var13);
                    }
                }

                int var14;
                if (ㅤ࣯ࣺࣴ.ㅤࣦࣵࣥ(var14 = (Integer)var5.getBlockState().getValue(ㅤ࣯ࣺࣴ.ㅤࣦࣵࣥ))) {
                    Direction[] var15;
                    int var16 = (var15 = Direction.values()).length;

                    for (int var12 = 0; var12 < var16; var12++) {
                        Direction var9 = var15[var12];
                        BlockPos var17 = var1.relative(var9);
                        BlockState var10;
                        if (!var3.contains(var17.asLong())
                            && var0.isLoaded(var17)
                            && (var10 = var0.getBlockState(var17)).getBlock() instanceof ㅤ࣯ࣺࣴ
                            && ㅤ࣯ࣺࣴ.ㅤࣦࣵࣥ(var14, (Integer)var10.getValue(ㅤ࣯ࣺࣴ.ㅤࣦࣵࣥ))) {
                            var3.add(var17.asLong());
                            var4.enqueue(var17.asLong());
                        }
                    }
                }
            }
        }

        return var2.size();
    }

    public record ㅤࣩࣸࣻ(BlockPos pos, Direction side, ㅤ࣯࣮ࣽ part) {
        public ㅤࣩࣸࣻ(BlockPos pos, Direction side, ㅤ࣯࣮ࣽ part) {
            this.pos = pos;
            this.side = side;
            this.part = part;
        }
    }
}
