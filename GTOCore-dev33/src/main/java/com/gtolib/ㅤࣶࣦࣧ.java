package com.gtolib;

import java.util.UUID;
import net.minecraft.core.BlockPos;
import net.minecraft.core.SectionPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.TicketType;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.LevelChunkSection;
import org.jetbrains.annotations.Nullable;

public final class ㅤࣶࣦࣧ {
    private static final TicketType<UUID> ㅤࣦࣵࣥ = TicketType.create("gtocore_drone_preview", UUID::compareTo);
    private final ServerPlayer ㅤࣺ࣬ࣾ;
    private final ServerLevel ㅤ࣮࣭ࣺ;
    private final int ㅤࣦࣨࣻ;
    private final ㅤࣱࣣ࣪ ㅤ࣯ࣴ࣪;
    private final int ㅤࣱࣳࣥ;
    private final int ㅤࣥࣼࣷ;
    private final int ㅤࣹࣳࣷ;
    private final long ㅤࣲ࣯ࣣ;
    private final short[] ㅤࣲࣦࣻ = new short[4096];
    private final int[] ㅤ࣭ࣤࣳ = new int[4096];
    private int ㅤࣰࣥࣳ;
    private int ㅤ࣭ࣩࣶ;
    private int ㅤࣹࣦ࣪;
    private int ㅤࣲࣶࣥ = -1;
    private int ㅤࣩࣴࣻ;
    private int ㅤ࣮ࣽࣨ;
    private int ㅤࣹ࣪ࣵ;
    private int ㅤ࣫ࣼࣴ;
    private long ㅤࣱࣾࣧ;
    @Nullable
    private ChunkPos ㅤࣰࣶࣷ;

    public ㅤࣶࣦࣧ(ServerPlayer var1, int var2, ㅤࣱࣣ࣪ var3) {
        this.ㅤࣺ࣬ࣾ = var1;
        this.ㅤ࣮࣭ࣺ = var1.serverLevel();
        this.ㅤࣦࣨࣻ = var2;
        this.ㅤ࣯ࣴ࣪ = var3;
        this.ㅤࣱࣳࣥ = this.ㅤࣰࣥࣳ = SectionPos.blockToSectionCoord(var3.ㅤ࣮࣭ࣺ());
        this.ㅤ࣭ࣩࣶ = SectionPos.blockToSectionCoord(var3.ㅤ࣯ࣴ࣪());
        this.ㅤࣥࣼࣷ = SectionPos.blockToSectionCoord(var3.ㅤࣦࣨࣻ());
        this.ㅤࣹࣳࣷ = SectionPos.blockToSectionCoord(var3.ㅤࣱࣳࣥ());
        this.ㅤࣲ࣯ࣣ = ((long)this.ㅤࣥࣼࣷ - this.ㅤࣱࣳࣥ + 1L) * ((long)this.ㅤࣹࣳࣷ - this.ㅤ࣭ࣩࣶ + 1L);
        ㅤࣻࣽࣨ.ㅤࣦࣨࣻ.send(var2x -> {
            var2x.writeVarInt(var2);
            var2x.writeByte(0);
            var2x.writeVarLong(this.ㅤࣲ࣯ࣣ);
        }, var1);
    }

    public int ㅤࣦࣵࣥ() {
        return this.ㅤࣦࣨࣻ;
    }

    public boolean ㅤࣺ࣬ࣾ() {
        if (this.ㅤ࣯ࣴ࣪.ㅤࣥࣼࣷ() < this.ㅤ࣮࣭ࣺ.getMaxBuildHeight() && this.ㅤ࣯ࣴ࣪.ㅤࣹࣳࣷ() >= this.ㅤ࣮࣭ࣺ.getMinBuildHeight()) {
            if (this.ㅤࣰࣶࣷ == null) {
                this.ㅤࣰࣶࣷ = new ChunkPos(this.ㅤࣰࣥࣳ, this.ㅤ࣭ࣩࣶ);
                this.ㅤ࣮࣭ࣺ.getChunkSource().addRegionTicket(ㅤࣦࣵࣥ, this.ㅤࣰࣶࣷ, 0, this.ㅤࣺ࣬ࣾ.getUUID());
                this.ㅤࣹࣦ࣪ = Math.max(0, this.ㅤ࣮࣭ࣺ.getSectionIndex(this.ㅤ࣯ࣴ࣪.ㅤࣥࣼࣷ()));
                this.ㅤࣩࣴࣻ = 0;
            }

            LevelChunk var1;
            if ((var1 = this.ㅤ࣮࣭ࣺ.getChunkSource().getChunkNow(this.ㅤࣰࣥࣳ, this.ㅤ࣭ࣩࣶ)) != null) {
                long var2 = System.nanoTime() + 3000000L;
                int var4 = 0;
                LevelChunkSection[] var5 = var1.getSections();
                if (this.ㅤࣲࣶࣥ < 0) {
                    this.ㅤࣲࣶࣥ = Math.clamp(this.ㅤ࣮࣭ࣺ.getSectionIndex(this.ㅤ࣯ࣴ࣪.ㅤࣹࣳࣷ()) + 1, 0, var5.length);
                }

                while (var4 < 16 && System.nanoTime() < var2) {
                    if (this.ㅤࣹ࣪ࣵ < this.ㅤ࣮ࣽࣨ) {
                        int var9 = this.ㅤࣹ࣪ࣵ++;
                        BlockState var13;
                        if ((var13 = Block.stateById(this.ㅤ࣭ࣤࣳ[var9])).hasBlockEntity()) {
                            var9 = this.ㅤࣲࣦࣻ[var9] & '\uffff';
                            BlockPos var11 = new BlockPos((this.ㅤࣰࣥࣳ << 4) + (var9 & 15), this.ㅤ࣫ࣼࣴ + (var9 >> 8 & 15), (this.ㅤ࣭ࣩࣶ << 4) + (var9 >> 4 & 15));
                            BlockEntity var14;
                            if (var1.getBlockState(var11) == var13 && (var14 = var1.getBlockEntity(var11)) != null) {
                                CompoundTag var15 = var14.getUpdateTag();
                                ㅤࣻࣽࣨ.ㅤࣦࣨࣻ.send(var3 -> {
                                    var3.writeVarInt(this.ㅤࣦࣨࣻ);
                                    var3.writeByte(5);
                                    var3.writeBlockPos(var11);
                                    var3.writeNbt(var15);
                                }, this.ㅤࣺ࣬ࣾ);
                                var4++;
                            }
                        }
                    } else {
                        if (this.ㅤࣹࣦ࣪ >= this.ㅤࣲࣶࣥ) {
                            break;
                        }

                        LevelChunkSection var6 = var5[this.ㅤࣹࣦ࣪];
                        int var7 = this.ㅤ࣮࣭ࣺ.getSectionYFromSectionIndex(this.ㅤࣹࣦ࣪++);
                        int var8;
                        if (!var6.hasOnlyAir() && (var8 = this.ㅤࣦࣵࣥ(var6, this.ㅤࣰࣥࣳ << 4, var7 << 4, this.ㅤ࣭ࣩࣶ << 4)) != 0) {
                            this.ㅤ࣮ࣽࣨ = var8;
                            this.ㅤࣹ࣪ࣵ = 0;
                            this.ㅤ࣫ࣼࣴ = var7 << 4;
                            var4++;
                            ㅤࣻࣽࣨ.ㅤࣦࣨࣻ.send(var3 -> {
                                var3.writeVarInt(this.ㅤࣦࣨࣻ);
                                var3.writeByte(1);
                                var3.writeLong(SectionPos.asLong(this.ㅤࣰࣥࣳ, var7, this.ㅤ࣭ࣩࣶ));
                                var3.writeVarInt(var8);

                                for (int var4x = 0; var4x < var8; var4x++) {
                                    var3.writeShort(this.ㅤࣲࣦࣻ[var4x]);
                                    var3.writeVarInt(this.ㅤ࣭ࣤࣳ[var4x]);
                                }
                            }, this.ㅤࣺ࣬ࣾ);
                        }
                    }
                }

                if (this.ㅤࣹࣦ࣪ >= this.ㅤࣲࣶࣥ && this.ㅤࣹ࣪ࣵ >= this.ㅤ࣮ࣽࣨ) {
                    this.ㅤ࣮࣭ࣺ();
                    this.ㅤࣱࣾࣧ++;
                    boolean var12 = this.ㅤࣰࣥࣳ == this.ㅤࣥࣼࣷ && this.ㅤ࣭ࣩࣶ == this.ㅤࣹࣳࣷ;
                    ㅤࣻࣽࣨ.ㅤࣦࣨࣻ.send(var2x -> {
                        var2x.writeVarInt(this.ㅤࣦࣨࣻ);
                        var2x.writeByte(var12 ? 3 : 2);
                        var2x.writeVarLong(this.ㅤࣱࣾࣧ);
                    }, this.ㅤࣺ࣬ࣾ);
                    if (++this.ㅤࣰࣥࣳ > this.ㅤࣥࣼࣷ) {
                        this.ㅤࣰࣥࣳ = this.ㅤࣱࣳࣥ;
                        this.ㅤ࣭ࣩࣶ++;
                    }

                    return var12;
                } else {
                    return false;
                }
            } else {
                if (++this.ㅤࣩࣴࣻ < 600) {
                    return false;
                }

                this.ㅤ࣮࣭ࣺ();
                ㅤࣻࣽࣨ.ㅤࣦࣨࣻ.send(var1x -> {
                    var1x.writeVarInt(this.ㅤࣦࣨࣻ);
                    var1x.writeByte(4);
                }, this.ㅤࣺ࣬ࣾ);
                return true;
            }
        } else {
            ㅤࣻࣽࣨ.ㅤࣦࣨࣻ.send(var1x -> {
                var1x.writeVarInt(this.ㅤࣦࣨࣻ);
                var1x.writeByte(3);
                var1x.writeVarLong(this.ㅤࣲ࣯ࣣ);
            }, this.ㅤࣺ࣬ࣾ);
            return true;
        }
    }

    private int ㅤࣦࣵࣥ(LevelChunkSection var1, int var2, int var3, int var4) {
        int var5 = 0;
        int var6 = Math.max(0, this.ㅤ࣯ࣴ࣪.ㅤࣥࣼࣷ() - var3);
        var3 = Math.min(15, this.ㅤ࣯ࣴ࣪.ㅤࣹࣳࣷ() - var3);

        for (int var7 = 0; var7 < 16; var7++) {
            for (int var8 = 0; var8 < 16; var8++) {
                if (this.ㅤ࣯ࣴ࣪.ㅤࣦࣵࣥ(var2 + var7, var4 + var8)) {
                    for (int var9 = var6; var9 <= var3; var9++) {
                        BlockState var10;
                        if (!(var10 = var1.getBlockState(var7, var9, var8)).isAir()) {
                            this.ㅤࣲࣦࣻ[var5] = (short)(var9 << 8 | var8 << 4 | var7);
                            this.ㅤ࣭ࣤࣳ[var5++] = Block.getId(var10);
                        }
                    }
                }
            }
        }

        return var5;
    }

    public void ㅤ࣮࣭ࣺ() {
        if (this.ㅤࣰࣶࣷ != null) {
            this.ㅤ࣮࣭ࣺ.getChunkSource().removeRegionTicket(ㅤࣦࣵࣥ, this.ㅤࣰࣶࣷ, 0, this.ㅤࣺ࣬ࣾ.getUUID());
            this.ㅤࣰࣶࣷ = null;
            this.ㅤࣲࣶࣥ = -1;
        }
    }
}
