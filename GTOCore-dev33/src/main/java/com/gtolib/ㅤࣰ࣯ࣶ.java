package com.gtolib;

import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity;
import com.gregtechceu.gtceu.api.machine.MetaMachine;
import com.gregtechceu.gtceu.api.machine.feature.multiblock.IMultiController;
import com.gregtechceu.gtceu.api.machine.feature.multiblock.IMultiPart;
import com.gregtechceu.gtceu.api.machine.multiblockpro.Assembly;
import com.gregtechceu.gtceu.api.pattern.MultiblockState;
import com.gregtechceu.gtceu.api.pattern.MultiblockWorldData;
import com.gtolib.drone.DroneServer;
import com.suried.gtoutils.level.LoadedChunks;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import org.jetbrains.annotations.Nullable;
import snownee.jade.api.BlockAccessor;
import snownee.jade.api.IServerDataProvider;
import snownee.jade.impl.WailaCommonRegistration;
import snownee.jade.impl.BlockAccessorImpl.Builder;
import snownee.jade.util.CommonProxy;
import snownee.jade.util.WailaExceptionHandler;

public final class ㅤࣰ࣯ࣶ {
    private static final int ㅤࣦࣵࣥ = 2048;
    @Nullable
    private BlockPos ㅤࣺ࣬ࣾ;
    @Nullable
    private Object ㅤ࣮࣭ࣺ;
    private boolean ㅤࣦࣨࣻ;
    private int ㅤ࣯ࣴ࣪;

    private static BlockHitResult ㅤࣦࣵࣥ(Vec3 var0, Vec3 var1) {
        return BlockHitResult.miss(var1, Direction.getNearest(var0.x - var1.x, var0.y - var1.y, var0.z - var1.z), BlockPos.containing(var1));
    }

    @Nullable
    public static MetaMachine ㅤࣦࣵࣥ(ServerLevel var0, Vec3 var1, Vec3 var2) {
        BlockHitResult var3;
        return (var3 = ㅤࣺ࣬ࣾ(var0, var1, var2)).getType() == Type.BLOCK ? ㅤࣦࣵࣥ(var0, var3.getBlockPos()) : null;
    }

    private static BlockHitResult ㅤࣺ࣬ࣾ(ServerLevel var0, Vec3 var1, Vec3 var2) {
        ClipContext var3 = new ClipContext(var1, var2, Block.OUTLINE, Fluid.NONE, null);
        return (BlockHitResult)BlockGetter.traverseBlocks(var1, var2, var3, (var3x, var4) -> {
            LevelChunk var5;
            if ((var5 = LoadedChunks.chunk(var0, var4.getX() >> 4, var4.getZ() >> 4)) == null) {
                return ㅤࣦࣵࣥ(var1, var2);
            }

            BlockState var6 = var5.getBlockState(var4);
            return var0.clipWithInteractionOverride(var1, var2, var4, var3x.getBlockShape(var6, var0, var4), var6);
        }, var2x -> ㅤࣦࣵࣥ(var1, var2));
    }

    @Nullable
    private static MetaMachine ㅤࣦࣵࣥ(ServerLevel var0, BlockPos var1) {
        MetaMachine var2;
        if ((var2 = MetaMachine.getMachine(var0, var1)) instanceof IMultiController) {
            return var2;
        }

        IMultiPart var3;
        IMultiController var9;
        if (var2 instanceof IMultiPart && (var9 = (var3 = (IMultiPart)var2).getController()) != null) {
            return var9.self();
        }

        MultiblockWorldData var10;
        MultiblockState[] var11;
        if ((var11 = (var10 = MultiblockWorldData.get(var0)) == null ? null : var10.getControllersInChunk(ChunkPos.asLong(var1.getX() >> 4, var1.getZ() >> 4)))
            != null) {
            long var5 = var1.asLong();
            MultiblockState[] var7 = var11;
            int var8 = var11.length;

            for (int var12 = 0; var12 < var8; var12++) {
                MultiblockState var4;
                if ((var4 = var7[var12]).controller.isFormed() && var4.inStructure(var5)) {
                    return var4.controller.self();
                }
            }
        }

        return var2;
    }

    public void ㅤࣦࣵࣥ(ServerPlayer var1) {
        if (this.ㅤࣺ࣬ࣾ != null) {
            this.ㅤࣺ࣬ࣾ = null;
            this.ㅤ࣮࣭ࣺ = null;
            int var2 = ++this.ㅤ࣯ࣴ࣪;
            ㅤࣻࣽࣨ.ㅤࣥࣼࣷ.send(var1x -> {
                var1x.writeVarInt(var2);
                var1x.writeByte(0);
            }, var1);
        }
    }

    public void ㅤࣦࣵࣥ(ServerPlayer var1, DroneServer.ㅤࣩࣸࣻ var2) {
        if (var2.ㅤࣰࣥࣳ != ㅤࣲ࣭࣫.OBSERVE) {
            this.ㅤࣦࣵࣥ(var1);
        } else if (var2.ㅤࣩ࣭ࣨ % 5 == 0) {
            int var3 = var1.server.getPlayerList().getViewDistance() << 4;
            Vec3 var8 = var2.ㅤࣲ࣯ࣣ.add(Vec3.directionFromRotation(var2.ㅤ࣭ࣤࣳ, var2.ㅤࣲࣦࣻ).scale(var3));
            MetaMachine var4;
            BlockHitResult var9;
            if ((var4 = (var9 = ㅤࣺ࣬ࣾ(var2.ㅤࣦࣵࣥ, var2.ㅤࣲ࣯ࣣ, var8)).getType() == Type.BLOCK ? ㅤࣦࣵࣥ(var2.ㅤࣦࣵࣥ, var9.getBlockPos()) : null) == null) {
                this.ㅤࣦࣵࣥ(var1);
            } else {
                IMultiController var6;
                boolean var5 = var4 instanceof IMultiController && (var6 = (IMultiController)var4).isFormed();
                Assembly var12 = var4 instanceof IMultiController ? (var6 = (IMultiController)var4).getMultiblockState().getAssembly() : null;
                if (!var4.getPos().equals(this.ㅤࣺ࣬ࣾ) || var5 != this.ㅤࣦࣨࣻ || this.ㅤ࣮࣭ࣺ != var12) {
                    this.ㅤࣺ࣬ࣾ = var4.getPos();
                    this.ㅤࣦࣨࣻ = var5;
                    this.ㅤ࣮࣭ࣺ = var12;
                    this.ㅤࣦࣵࣥ(var1, var4);
                }

                BlockHitResult var13 = var4.getPos().equals(var9.getBlockPos())
                    ? var9
                    : new BlockHitResult(Vec3.atCenterOf(var4.getPos()), var9.getDirection(), var4.getPos(), false);
                ㅤࣰ࣯ࣶ.ㅤࣩࣸࣻ var7 = ㅤࣰ࣯ࣶ.ㅤࣩࣸࣻ.ㅤࣦࣵࣥ(var1, var4, var13, var2.ㅤ࣮ࣽࣨ);
                var3 = this.ㅤ࣯ࣴ࣪;
                ㅤࣻࣽࣨ.ㅤࣥࣼࣷ.send(var2x -> {
                    var2x.writeVarInt(var3);
                    var2x.writeByte(3);
                    var7.ㅤࣦࣵࣥ(var2x);
                }, var1);
            }
        }
    }

    private void ㅤࣦࣵࣥ(ServerPlayer var1, MetaMachine var2) {
        int var3 = ++this.ㅤ࣯ࣴ࣪;
        BlockPos var4 = var2.getPos();
        LongArrayList var5 = new LongArrayList(256);
        IMultiController var8;
        if (var2 instanceof IMultiController && (var8 = (IMultiController)var2).isFormed()) {
            var8.getMultiblockState().forEachStructurePos(var5::add);
        }

        if (var5.isEmpty()) {
            var5.add(var4.asLong());
        }

        ㅤࣻࣽࣨ.ㅤࣥࣼࣷ.send(var3x -> {
            var3x.writeVarInt(var3);
            var3x.writeByte(1);
            var3x.writeBlockPos(var4);
            var3x.writeVarInt(var5.size());
        }, var1);

        for (short var9 = 0; var9 < var5.size(); var9 += 2048) {
            short var6 = var9;
            int var7 = Math.min(2048, var5.size() - var9);
            ㅤࣻࣽࣨ.ㅤࣥࣼࣷ.send(var5x -> {
                var5x.writeVarInt(var3);
                var5x.writeByte(2);
                var5x.writeVarInt(var7);

                for (int var8x = var6; var8x < var6 + var7; var8x++) {
                    long var6x = var5.getLong(var8x);
                    var5x.writeVarInt(BlockPos.getX(var6x) - var4.getX());
                    var5x.writeVarInt(BlockPos.getY(var6x) - var4.getY());
                    var5x.writeVarInt(BlockPos.getZ(var6x) - var4.getZ());
                }
            }, var1);
        }
    }

    public record ㅤࣩࣸࣻ(BlockState blockState, BlockHitResult hit, CompoundTag data) {
        public ㅤࣩࣸࣻ(BlockState blockState, BlockHitResult hit, CompoundTag data) {
            this.blockState = blockState;
            this.hit = hit;
            this.data = data;
        }

        public static ㅤࣰ࣯ࣶ.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(ServerPlayer var0, MetaMachine var1, BlockHitResult var2, boolean var3) {
            MetaMachineBlockEntity var4 = var1.getHolder();
            BlockAccessor var9;
            CompoundTag var10 = (var9 = new Builder()
                    .level(var0.serverLevel())
                    .player(var0)
                    .blockState(var4.getBlockState())
                    .blockEntity(() -> var4)
                    .hit(var2)
                    .showDetails(var3)
                    .build())
                .getServerData();

            for (IServerDataProvider var6 : WailaCommonRegistration.INSTANCE.getBlockNBTProviders(var4)) {
                try {
                    var6.appendServerData(var10, var9);
                } catch (Exception var8) {
                    WailaExceptionHandler.handleErr(var8, var6, null);
                }
            }

            BlockPos var11 = var1.getPos();
            var10.putInt("x", var11.getX());
            var10.putInt("y", var11.getY());
            var10.putInt("z", var11.getZ());
            var10.putString("id", CommonProxy.getId(var4.getType()).toString());
            return new ㅤࣰ࣯ࣶ.ㅤࣩࣸࣻ(var4.getBlockState(), var2, var10);
        }

        public void ㅤࣦࣵࣥ(FriendlyByteBuf var1) {
            var1.writeVarInt(net.minecraft.world.level.block.Block.getId(this.blockState));
            var1.writeBlockHitResult(this.hit);
            var1.writeNbt(this.data);
        }

        public static ㅤࣰ࣯ࣶ.ㅤࣩࣸࣻ ㅤࣺ࣬ࣾ(FriendlyByteBuf var0) {
            return new ㅤࣰ࣯ࣶ.ㅤࣩࣸࣻ(net.minecraft.world.level.block.Block.stateById(var0.readVarInt()), var0.readBlockHitResult(), var0.readNbt());
        }
    }
}
