package com.gtolib;

import com.gtolib.drone.DroneServer;
import com.suried.gtoutils.spatial.LevelSections;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.ArrayList;
import java.util.function.Predicate;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public final class ㅤࣱ࣪ࣴ {
    private static final int ㅤࣦࣵࣥ = 2048;
    private static final int ㅤࣺ࣬ࣾ = 256;
    private static final int ㅤ࣮࣭ࣺ = 4;
    private static final int ㅤࣦࣨࣻ = 200;
    private final Long2ObjectOpenHashMap<ㅤࣱ࣪ࣴ.ㅤࣩࣸࣻ> ㅤ࣯ࣴ࣪ = new Long2ObjectOpenHashMap();
    private final LongArrayList ㅤࣱࣳࣥ = new LongArrayList();
    private final LongOpenHashSet ㅤࣥࣼࣷ = new LongOpenHashSet();
    private final Long2IntOpenHashMap ㅤࣹࣳࣷ = new Long2IntOpenHashMap(2048);
    private final LongArrayList ㅤࣲ࣯ࣣ = new LongArrayList(2048);
    private final ArrayList<BlockPos> ㅤࣲࣦࣻ = new ArrayList<>(256);
    @Nullable
    private Predicate<BlockState> ㅤ࣭ࣤࣳ;
    private int ㅤࣰࣥࣳ;
    private boolean ㅤ࣭ࣩࣶ;
    private long ㅤࣹࣦ࣪ = -9223372036854775808L;

    public void ㅤࣦࣵࣥ(ㅤࣻࣻࣻ var1) {
        this.ㅤ࣯ࣴ࣪.clear();
        this.ㅤࣱࣳࣥ.clear();
        this.ㅤࣥࣼࣷ.clear();
        this.ㅤࣹࣳࣷ.clear();
        this.ㅤࣰࣥࣳ = 0;
        this.ㅤ࣭ࣩࣶ = false;
        this.ㅤࣹࣦ࣪ = -9223372036854775808L;
        if (!var1.ㅤࣦࣵࣥ()) {
            this.ㅤ࣭ࣤࣳ = null;
        } else if (var1.tagMode()) {
            this.ㅤ࣭ࣤࣳ = var1x -> var1x.is(var0);
        } else {
            Block var2 = (Block)BuiltInRegistries.BLOCK.get(var1.block());
            this.ㅤ࣭ࣤࣳ = var1x -> var1x.getBlock() == var2;
        }
    }

    public void ㅤࣦࣵࣥ(BlockPos var1) {
        long var2 = ChunkPos.asLong(var1.getX() >> 4, var1.getZ() >> 4);
        if (this.ㅤ࣯ࣴ࣪.containsKey(var2)) {
            this.ㅤࣥࣼࣷ.add(var2);
        }
    }

    public void ㅤࣦࣵࣥ(ServerPlayer var1, DroneServer.ㅤࣩࣸࣻ var2) {
        if (this.ㅤ࣭ࣤࣳ != null && var2.ㅤࣰࣥࣳ == ㅤࣲ࣭࣫.OBSERVE) {
            int var3 = var2.ㅤࣩ࣭ࣨ;
            long var4;
            boolean var6;
            if (var6 = (var4 = ChunkPos.asLong(Mth.floor(var2.ㅤࣲ࣯ࣣ.x) >> 4, Mth.floor(var2.ㅤࣲ࣯ࣣ.z) >> 4)) != this.ㅤࣹࣦ࣪) {
                this.ㅤࣹࣦ࣪ = var4;
                this.ㅤࣱࣳࣥ.clear();
                this.ㅤࣰࣥࣳ = 0;
            }

            if (var3 % 40 == 1 || !this.ㅤ࣭ࣩࣶ || var6) {
                this.ㅤࣦࣵࣥ(var2);
                this.ㅤ࣭ࣩࣶ = true;
            }

            int var10 = 0;

            for (LongIterator var7 = this.ㅤࣥࣼࣷ.iterator(); var7.hasNext() && var10 < 4; var10++) {
                long var8 = var7.nextLong();
                var7.remove();
                this.ㅤࣦࣵࣥ(var2, var8, var3);
            }

            while (var10 < 4 && this.ㅤࣰࣥࣳ < this.ㅤࣱࣳࣥ.size()) {
                long var11 = this.ㅤࣱࣳࣥ.getLong(this.ㅤࣰࣥࣳ++);
                ㅤࣱ࣪ࣴ.ㅤࣩࣸࣻ var9;
                if ((var9 = (ㅤࣱ࣪ࣴ.ㅤࣩࣸࣻ)this.ㅤ࣯ࣴ࣪.get(var11)) == null || var3 - var9.tick >= 200) {
                    this.ㅤࣦࣵࣥ(var2, var11, var3);
                    var10++;
                }
            }

            if (var3 % 40 == 0) {
                this.ㅤࣺ࣬ࣾ(var1, var2);
            }
        }
    }

    private void ㅤࣦࣵࣥ(DroneServer.ㅤࣩࣸࣻ var1) {
        if (this.ㅤࣰࣥࣳ >= this.ㅤࣱࣳࣥ.size()) {
            this.ㅤࣱࣳࣥ.clear();
            this.ㅤࣰࣥࣳ = 0;
            int var2 = ㅤࣦࣵࣥ(var1.ㅤࣦࣨࣻ);
            BlockPos var3;
            int var4 = (var3 = BlockPos.containing(var1.ㅤࣲ࣯ࣣ)).getX();
            int var5 = var3.getZ();
            int var14 = var3.getY();
            int var15 = Math.max(0, Math.max(var1.ㅤࣦࣵࣥ.getMinBuildHeight() - var14, var14 - var1.ㅤࣦࣵࣥ.getMaxBuildHeight() + 1));

            for (int var6 = var5 - var2 >> 4; var6 <= var5 + var2 >> 4; var6++) {
                for (int var7 = var4 - var2 >> 4; var7 <= var4 + var2 >> 4; var7++) {
                    int var8 = Math.max(0, Math.max((var7 << 4) - var4, var4 - ((var7 << 4) + 15)));
                    int var9 = Math.max(0, Math.max((var6 << 4) - var5, var5 - ((var6 << 4) + 15)));
                    if (var8 + var15 + var9 <= var2 && var1.ㅤࣦࣵࣥ.hasChunk(var7, var6)) {
                        long var10 = ChunkPos.asLong(var7, var6);
                        ㅤࣱ࣪ࣴ.ㅤࣩࣸࣻ var12;
                        if ((var12 = (ㅤࣱ࣪ࣴ.ㅤࣩࣸࣻ)this.ㅤ࣯ࣴ࣪.get(var10)) == null || var1.ㅤࣩ࣭ࣨ - var12.tick >= 200) {
                            this.ㅤࣱࣳࣥ.add(var10);
                        }
                    }
                }
            }

            if (this.ㅤ࣯ࣴ࣪.size() > 512) {
                ObjectIterator var17 = this.ㅤ࣯ࣴ࣪.long2ObjectEntrySet().fastIterator();
                int var18 = var4 - var2 >> 4;
                int var19 = var4 + var2 >> 4;
                int var20 = var5 - var2 >> 4;
                int var21 = var5 + var2 >> 4;

                while (var17.hasNext()) {
                    long var11;
                    var2 = ChunkPos.getX(var11 = ((Entry)var17.next()).getLongKey());
                    int var16 = ChunkPos.getZ(var11);
                    if (var2 < var18 || var2 > var19 || var16 < var20 || var16 > var21 || !var1.ㅤࣦࣵࣥ.hasChunk(var2, var16)) {
                        var17.remove();
                        this.ㅤࣥࣼࣷ.remove(var11);
                    }
                }
            }
        }
    }

    private void ㅤࣦࣵࣥ(DroneServer.ㅤࣩࣸࣻ var1, long var2, int var4) {
        int var5 = ChunkPos.getX(var2);
        int var6 = ChunkPos.getZ(var2);
        if (var1.ㅤࣦࣵࣥ.hasChunk(var5, var6)) {
            this.ㅤࣲࣦࣻ.clear();
            int var7 = var1.ㅤࣦࣵࣥ.getMinBuildHeight();
            int var8 = var1.ㅤࣦࣵࣥ.getMaxBuildHeight() - 1;
            LevelSections.betweenClosed(
                var1.ㅤࣦࣵࣥ, new BlockPos(var5 << 4, var7, var6 << 4), new BlockPos((var5 << 4) + 15, var8, (var6 << 4) + 15), this.ㅤ࣭ࣤࣳ, 2048, this.ㅤࣲࣦࣻ
            );
            LongArrayList var9 = new LongArrayList(this.ㅤࣲࣦࣻ.size());
            IntArrayList var10 = new IntArrayList(this.ㅤࣲࣦࣻ.size());

            for (BlockPos var12 : this.ㅤࣲࣦࣻ) {
                var9.add(var12.asLong());
                var10.add(BuiltInRegistries.BLOCK.getId(var1.ㅤࣦࣵࣥ.getBlockState(var12).getBlock()));
            }

            this.ㅤ࣯ࣴ࣪.put(var2, new ㅤࣱ࣪ࣴ.ㅤࣩࣸࣻ(var4, var9, var10));
        }
    }

    private void ㅤࣺ࣬ࣾ(ServerPlayer var1, DroneServer.ㅤࣩࣸࣻ var2) {
        this.ㅤࣹࣳࣷ.clear();
        int var3 = ㅤࣦࣵࣥ(var2.ㅤࣦࣨࣻ);
        BlockPos var4;
        int var5 = (var4 = BlockPos.containing(var2.ㅤࣲ࣯ࣣ)).getX();
        int var6 = var4.getY();
        int var18 = var4.getZ();
        ObjectIterator var7 = this.ㅤ࣯ࣴ࣪.long2ObjectEntrySet().fastIterator();

        while (var7.hasNext()) {
            Entry var8;
            ㅤࣱ࣪ࣴ.ㅤࣩࣸࣻ var9 = (ㅤࣱ࣪ࣴ.ㅤࣩࣸࣻ)(var8 = (Entry)var7.next()).getValue();
            if (var2.ㅤࣦࣵࣥ.hasChunk(ChunkPos.getX(var8.getLongKey()), ChunkPos.getZ(var8.getLongKey()))) {
                for (int var11 = 0; var11 < var9.positions.size() && this.ㅤࣹࣳࣷ.size() < 2048; var11++) {
                    long var12;
                    if (Math.abs(BlockPos.getX(var12 = var9.positions.getLong(var11)) - var5)
                            + Math.abs(BlockPos.getY(var12) - var6)
                            + Math.abs(BlockPos.getZ(var12) - var18)
                        <= var3) {
                        this.ㅤࣹࣳࣷ.put(var12, var9.blocks.getInt(var11));
                    }
                }
            }
        }

        ArrayList var22 = new ArrayList(Math.min(this.ㅤࣹࣳࣷ.size(), 256));

        while (!this.ㅤࣹࣳࣷ.isEmpty() && var22.size() < 256) {
            ObjectIterator var23;
            it.unimi.dsi.fastutil.longs.Long2IntMap.Entry var25;
            long var27 = (var25 = (it.unimi.dsi.fastutil.longs.Long2IntMap.Entry)(var23 = this.ㅤࣹࣳࣷ.long2IntEntrySet().fastIterator()).next()).getLongKey();
            int var13 = var25.getIntValue();
            var23.remove();
            int var16;
            var3 = var16 = BlockPos.getX(var27);
            int var19;
            var5 = var19 = BlockPos.getY(var27);
            int var24 = var6 = BlockPos.getZ(var27);
            this.ㅤࣲ࣯ࣣ.clear();
            this.ㅤࣲ࣯ࣣ.add(var27);

            for (int var26 = 0; var26 < this.ㅤࣲ࣯ࣣ.size(); var26++) {
                long var14;
                int var10 = BlockPos.getX(var14 = this.ㅤࣲ࣯ࣣ.getLong(var26));
                int var28 = BlockPos.getY(var14);
                int var29 = BlockPos.getZ(var14);
                var16 = Math.min(var16, var10);
                var3 = Math.max(var3, var10);
                var19 = Math.min(var19, var28);
                var5 = Math.max(var5, var28);
                var6 = Math.min(var6, var29);
                var24 = Math.max(var24, var29);
                this.ㅤࣦࣵࣥ(var10 + 1, var28, var29, var13);
                this.ㅤࣦࣵࣥ(var10 - 1, var28, var29, var13);
                this.ㅤࣦࣵࣥ(var10, var28 + 1, var29, var13);
                this.ㅤࣦࣵࣥ(var10, var28 - 1, var29, var13);
                this.ㅤࣦࣵࣥ(var10, var28, var29 + 1, var13);
                this.ㅤࣦࣵࣥ(var10, var28, var29 - 1, var13);
            }

            var22.add(new ㅤࣱ࣪ࣴ.ㅤ࣯ࣩࣥ(var16, var19, var6, var3 + 1, var5 + 1, var24 + 1, var13));
        }

        ㅤࣻࣽࣨ.ㅤࣱࣳࣥ.send(var1x -> {
            var1x.writeVarInt(var22.size());

            for (ㅤࣱ࣪ࣴ.ㅤ࣯ࣩࣥ var2x : var22) {
                var1x.writeVarInt(var2x.minX);
                var1x.writeVarInt(var2x.minY);
                var1x.writeVarInt(var2x.minZ);
                var1x.writeVarInt(var2x.maxX);
                var1x.writeVarInt(var2x.maxY);
                var1x.writeVarInt(var2x.maxZ);
                var1x.writeVarInt(var2x.block);
            }
        }, var1);
    }

    private void ㅤࣦࣵࣥ(int var1, int var2, int var3, int var4) {
        long var5 = BlockPos.asLong(var1, var2, var3);
        if (this.ㅤࣹࣳࣷ.getOrDefault(var5, -1) == var4) {
            this.ㅤࣹࣳࣷ.remove(var5);
            this.ㅤࣲ࣯ࣣ.add(var5);
        }
    }

    static int ㅤࣦࣵࣥ(int var0) {
        if (var0 >= 10) {
            return 128;
        } else if (var0 >= 5) {
            return 96;
        } else {
            return var0 >= 4 ? 72 : 48;
        }
    }

    record ㅤ࣯ࣩࣥ(int minX, int minY, int minZ, int maxX, int maxY, int maxZ, int block) {
        ㅤ࣯ࣩࣥ(int minX, int minY, int minZ, int maxX, int maxY, int maxZ, int block) {
            this.minX = minX;
            this.minY = minY;
            this.minZ = minZ;
            this.maxX = maxX;
            this.maxY = maxY;
            this.maxZ = maxZ;
            this.block = block;
        }
    }

    record ㅤࣩࣸࣻ(int tick, LongArrayList positions, IntArrayList blocks) {
        ㅤࣩࣸࣻ(int tick, LongArrayList positions, IntArrayList blocks) {
            this.tick = tick;
            this.positions = positions;
            this.blocks = blocks;
        }
    }
}
