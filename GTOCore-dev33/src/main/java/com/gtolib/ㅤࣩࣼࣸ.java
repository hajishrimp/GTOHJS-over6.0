package com.gtolib;

import com.gtolib.monitor.MonitorEditorFactory;
import com.gtolib.monitor.MonitorPanelType;
import com.gtolib.monitor.MonitorPartItem;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.UUID;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Direction.Axis;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.util.BlockSnapshot;
import net.minecraftforge.event.ForgeEventFactory;
import org.jetbrains.annotations.Nullable;

public final class ㅤࣩࣼࣸ {
    private static final Long2ObjectOpenHashMap<List<ㅤࣩࣼࣸ.ㅤࣩࣶࣤ>> ㅤࣦࣵࣥ = new Long2ObjectOpenHashMap();

    private ㅤࣩࣼࣸ() {
    }

    public static void ㅤࣦࣵࣥ(ServerLevel var0, BlockPos var1, Direction var2, @Nullable ㅤ࣯࣮ࣽ var3) {
        ㅤࣩࣼࣸ.ㅤࣩࣸࣻ var4;
        ㅤࣶࣽࣥ.ㅤࣦࣵࣥ(var4 = new ㅤࣩࣼࣸ.ㅤࣩࣸࣻ(var0), var1, var2);
        if (var3 != null) {
            ㅤࣰࣩࣧ var8 = ㅤࣰࣩࣧ.ㅤࣦࣵࣥ(var2, var3.ㅤࣹࣳࣷ);
            Direction[] var9;
            int var5 = (var9 = new Direction[]{var8.ㅤ࣮࣭ࣺ(), var8.ㅤࣦࣨࣻ(), var8.ㅤࣺ࣬ࣾ(), var8.ㅤࣦࣵࣥ()}).length;

            for (int var6 = 0; var6 < var5; var6++) {
                Direction var7 = var9[var6];
                ㅤࣶࣽࣥ.ㅤࣦࣵࣥ(var4, var1.relative(var7), var2);
            }
        }

        var4.ㅤࣺ࣬ࣾ();
        ㅤࣩࣵࣸ.ㅤࣦࣵࣥ(var0).ㅤࣦࣨࣻ();
    }

    public static ItemStack ㅤࣦࣵࣥ(ㅤ࣯࣮ࣽ var0) {
        return new ItemStack((ItemLike)(var0.ㅤࣺ࣬ࣾ() ? ㅤ࣭ࣦࣼ.ㅤࣥࣼࣷ().ㅤ࣮࣭ࣺ() : (ItemLike)var0.ㅤࣦࣵࣥ().item().get()));
    }

    public static InteractionResult ㅤࣦࣵࣥ(UseOnContext var0, MonitorPartItem var1) {
        Level var2 = var0.getLevel();
        Player var3 = var0.getPlayer();
        BlockPos var4 = var0.getClickedPos();
        Direction var5 = var0.getClickedFace();
        BlockEntity var7;
        if ((var7 = var2.getBlockEntity(var4)) instanceof ㅤ࣭ࣧ࣫) {
            ㅤ࣭ࣧ࣫ var6 = (ㅤ࣭ࣧ࣫)var7;
            int var8;
            Vec3 var12;
            if ((
                        var8 = ㅤࣣࣸࣴ.ㅤࣦࣵࣥ(
                            (var12 = var0.getClickLocation()).x - var4.getX(),
                            var12.y - var4.getY(),
                            var12.z - var4.getZ(),
                            ㅤ࣯ࣺࣴ.ㅤࣦࣵࣥ((Integer)var6.getBlockState().getValue(ㅤ࣯ࣺࣴ.ㅤࣦࣵࣥ)),
                            var6.ㅤࣦࣵࣥ()
                        )
                    )
                    >= 0
                && var8 == var5.get3DDataValue()
                && var6.ㅤࣦࣵࣥ()[var8] != null
                && var6.ㅤࣦࣵࣥ()[var8].ㅤࣺ࣬ࣾ()) {
                if (var3 instanceof ServerPlayer) {
                    ServerPlayer var10;
                    ㅤࣦࣵࣥ(var10 = (ServerPlayer)var3, var6, var5);
                }

                return InteractionResult.sidedSuccess(var2.isClientSide);
            }

            if (var6.ㅤࣦࣵࣥ(var5) == null) {
                if (ㅤࣦࣵࣥ(var0, var4, var5, var1)) {
                    return InteractionResult.sidedSuccess(var2.isClientSide);
                }

                return InteractionResult.FAIL;
            }
        }

        BlockPos var11 = var4.relative(var5);
        Direction var13 = var1.ㅤࣦࣵࣥ() == 2 ? var5.getOpposite() : var5;
        BlockEntity var9;
        if ((var9 = var2.getBlockEntity(var11)) instanceof ㅤ࣭ࣧ࣫) {
            ㅤ࣭ࣧ࣫ var15;
            if ((var15 = (ㅤ࣭ࣧ࣫)var9).ㅤࣦࣵࣥ(var13) != null) {
                return InteractionResult.FAIL;
            } else {
                return ㅤࣦࣵࣥ(var0, var11, var13, var1) ? InteractionResult.sidedSuccess(var2.isClientSide) : InteractionResult.FAIL;
            }
        } else if (!var2.getBlockState(var11).canBeReplaced()) {
            return InteractionResult.FAIL;
        } else if (var2.isClientSide) {
            return InteractionResult.SUCCESS;
        } else {
            BlockSnapshot var14 = BlockSnapshot.create(var2.dimension(), var2, var11);
            var2.setBlock(var11, ㅤ࣭ࣦࣼ.ㅤࣥࣼࣷ().ㅤࣦࣵࣥ().defaultBlockState(), 3);
            if (var3 != null && ForgeEventFactory.onBlockPlace(var3, var14, var5)) {
                var14.restore(true, false);
                return InteractionResult.FAIL;
            } else if (!ㅤࣦࣵࣥ(var0, var11, var13, var1)) {
                var2.removeBlock(var11, false);
                return InteractionResult.FAIL;
            } else {
                return InteractionResult.SUCCESS;
            }
        }
    }

    private static boolean ㅤࣦࣵࣥ(UseOnContext var0, BlockPos var1, Direction var2, MonitorPartItem var3) {
        Level var4 = var0.getLevel();
        Player var5;
        if ((var5 = var0.getPlayer()) != null && !var4.mayInteract(var5, var1)) {
            return false;
        }

        ㅤ࣭ࣧ࣫ var6;
        BlockEntity var7;
        if (!((var7 = var4.getBlockEntity(var1)) instanceof ㅤ࣭ࣧ࣫) || (var6 = (ㅤ࣭ࣧ࣫)var7).ㅤࣦࣵࣥ(var2) != null) {
            return false;
        }

        if (var4.isClientSide) {
            return true;
        }

        UUID var10 = var5 == null ? null : var5.getUUID();
        MonitorPanelType var8;
        ㅤ࣯࣮ࣽ var9;
        if ((var8 = var3.ㅤࣺ࣬ࣾ()) == null) {
            byte var11 = var2.getAxis() == Axis.Y && var5 != null ? (byte)var5.getDirection().get2DDataValue() : 0;
            var9 = ㅤ࣯࣮ࣽ.ㅤࣦࣵࣥ((byte)-1, var11, var10);
        } else {
            var9 = ㅤ࣯࣮ࣽ.ㅤࣦࣵࣥ(var8, (byte)-1, var10);
            if ((var8.ㅤࣦࣵࣥ() || var8.ㅤࣺ࣬ࣾ()) && var5 != null) {
                var9.ㅤ࣫ࣼࣴ.add(ㅤ࣯ࣦࣴ.ㅤ࣯ࣩࣥ.ㅤࣦࣵࣥ(var5));
            }
        }

        var6.ㅤࣦࣵࣥ(var2, var9);
        var6.ㅤ࣮࣭ࣺ();
        var4.updateNeighborsAt(var1, var6.getBlockState().getBlock());
        if (var9.ㅤࣥࣼࣷ()) {
            var6.getBlockState().updateNeighbourShapes(var4, var1, 3);
        }

        if (var5 == null || !var5.getAbilities().instabuild) {
            var0.getItemInHand().shrink(1);
        }

        ServerLevel var12 = (ServerLevel)var4;
        if (var9.ㅤࣺ࣬ࣾ()) {
            ㅤࣦࣵࣥ(var12, var1, var2, null);
        } else {
            ㅤࣩࣵࣸ.ㅤࣦࣵࣥ(var12).ㅤࣦࣨࣻ();
        }

        if (var9.ㅤࣦࣨࣻ()) {
            ㅤ࣯ࣦࣴ.ㅤࣦࣵࣥ(var12.getServer()).ㅤࣦࣵࣥ(var12, var1, var2, var9);
        }

        return true;
    }

    public static void ㅤࣦࣵࣥ(ServerLevel var0, BlockPos var1, ㅤ࣭ࣧ࣫ var2, int var3, Player var4) {
        if (var0.mayInteract(var4, var1)) {
            BlockState var5 = var2.getBlockState();
            ItemStack var9;
            if (var3 == -1) {
                int var6;
                if (!ㅤ࣯ࣺࣴ.ㅤࣦࣵࣥ(var6 = (Integer)var5.getValue(ㅤ࣯ࣺࣴ.ㅤࣦࣵࣥ))) {
                    return;
                }

                var9 = ㅤ࣯ࣺࣴ.ㅤ࣮࣭ࣺ(var6);
                if (var2.ㅤࣺ࣬ࣾ()) {
                    var0.removeBlock(var1, false);
                } else {
                    ㅤࣦࣵࣥ(var0, var2, 0);
                }
            } else {
                Direction var10 = Direction.from3DDataValue(var3);
                ㅤ࣯࣮ࣽ var7;
                if ((var7 = var2.ㅤࣦࣵࣥ(var10)) == null) {
                    return;
                }

                var9 = ㅤࣦࣵࣥ(var7);
                if (var7.ㅤࣦࣨࣻ()) {
                    ㅤ࣯ࣦࣴ.ㅤࣦࣵࣥ(var0.getServer()).ㅤ࣮࣭ࣺ(var7.ㅤࣲࣦࣻ);
                }

                ㅤࣩࣼࣸ.ㅤࣩࣸࣻ var8;
                ㅤࣶࣽࣥ.ㅤࣺ࣬ࣾ(var8 = new ㅤࣩࣼࣸ.ㅤࣩࣸࣻ(var0), var1, var10);
                var2.ㅤࣦࣵࣥ(var10, null);
                var2.ㅤ࣮࣭ࣺ();
                if (var2.ㅤࣺ࣬ࣾ() && !ㅤ࣯ࣺࣴ.ㅤࣦࣵࣥ((Integer)var5.getValue(ㅤ࣯ࣺࣴ.ㅤࣦࣵࣥ))) {
                    var0.removeBlock(var1, false);
                } else if (var7.ㅤࣥࣼࣷ()) {
                    ㅤࣦࣵࣥ(var0, var1, var10, var5.getBlock());
                    var5.updateNeighbourShapes(var0, var1, 3);
                } else {
                    var0.updateNeighborsAt(var1, var5.getBlock());
                }

                var8.ㅤࣺ࣬ࣾ();
                if (var7.ㅤࣺ࣬ࣾ()) {
                    ㅤࣦࣵࣥ(var0, var1, var10, var7);
                } else {
                    ㅤࣩࣵࣸ.ㅤࣦࣵࣥ(var0).ㅤࣦࣨࣻ();
                }
            }

            if (!var4.getInventory().add(var9)) {
                var4.drop(var9, false);
            }
        }
    }

    static void ㅤࣦࣵࣥ(ServerLevel var0, BlockPos var1, ㅤ࣭ࣧ࣫ var2) {
        ㅤࣩࣼࣸ.ㅤࣩࣸࣻ var3 = new ㅤࣩࣼࣸ.ㅤࣩࣸࣻ(var0);
        ArrayList var4 = new ArrayList();
        Direction[] var5;
        int var6 = (var5 = Direction.values()).length;

        for (int var7 = 0; var7 < var6; var7++) {
            Direction var8 = var5[var7];
            ㅤ࣯࣮ࣽ var9;
            if ((var9 = var2.ㅤࣦࣵࣥ(var8)) != null && var9.ㅤࣦࣨࣻ()) {
                ㅤ࣯ࣦࣴ.ㅤࣦࣵࣥ(var0.getServer()).ㅤ࣮࣭ࣺ(var9.ㅤࣲࣦࣻ);
            }

            if (var9 != null && var9.ㅤࣺ࣬ࣾ()) {
                ㅤࣶࣽࣥ.ㅤࣺ࣬ࣾ(var3, var1, var8);
                ㅤࣰࣩࣧ var13 = ㅤࣰࣩࣧ.ㅤࣦࣵࣥ(var8, var9.ㅤࣹࣳࣷ);
                Direction[] var14;
                int var10 = (var14 = new Direction[]{var13.ㅤ࣮࣭ࣺ(), var13.ㅤࣦࣨࣻ(), var13.ㅤࣺ࣬ࣾ(), var13.ㅤࣦࣵࣥ()}).length;

                for (int var11 = 0; var11 < var10; var11++) {
                    Direction var12 = var14[var11];
                    var4.add(new ㅤࣩࣼࣸ.ㅤࣩࣶࣤ(var1.relative(var12), var8));
                }
            }
        }

        var3.ㅤࣺ࣬ࣾ();
        if (!var4.isEmpty()) {
            ㅤࣦࣵࣥ.put(var1.asLong(), var4);
        }
    }

    static void ㅤࣦࣵࣥ(ServerLevel var0, BlockPos var1) {
        List var4;
        if ((var4 = (List)ㅤࣦࣵࣥ.remove(var1.asLong())) != null) {
            ㅤࣩࣼࣸ.ㅤࣩࣸࣻ var2 = new ㅤࣩࣼࣸ.ㅤࣩࣸࣻ(var0);

            for (ㅤࣩࣼࣸ.ㅤࣩࣶࣤ var3 : var4) {
                ㅤࣶࣽࣥ.ㅤࣦࣵࣥ(var2, var3.pos, var3.face);
            }

            var2.ㅤࣺ࣬ࣾ();
        }

        ㅤࣩࣵࣸ.ㅤࣦࣵࣥ(var0).ㅤࣦࣨࣻ();
    }

    public static void ㅤࣦࣵࣥ(ServerLevel var0, ㅤ࣭ࣧ࣫ var1, byte var2) {
        int var3 = (Integer)var1.getBlockState().getValue(ㅤ࣯ࣺࣴ.ㅤࣦࣵࣥ);
        ㅤࣦࣵࣥ(var0, var1, ㅤ࣯ࣺࣴ.ㅤࣦࣵࣥ(var3) ? ㅤ࣯ࣺࣴ.ㅤࣦࣵࣥ(var2) : var3, true, var2);
    }

    public static void ㅤࣦࣵࣥ(ServerLevel var0, ㅤ࣭ࣧ࣫ var1, int var2) {
        ㅤࣦࣵࣥ(var0, var1, var2, false, (byte)-1);
    }

    private static void ㅤࣦࣵࣥ(ServerLevel var0, ㅤ࣭ࣧ࣫ var1, int var2, boolean var3, byte var4) {
        BlockPos var5 = var1.getBlockPos();
        BlockState var6;
        boolean var7 = (Integer)(var6 = var1.getBlockState()).getValue(ㅤ࣯ࣺࣴ.ㅤࣦࣵࣥ) != var2;
        ㅤࣩࣼࣸ.ㅤࣩࣸࣻ var8 = new ㅤࣩࣼࣸ.ㅤࣩࣸࣻ(var0);
        ArrayList var9 = new ArrayList();
        Direction[] var10;
        int var11 = (var10 = Direction.values()).length;

        for (int var12 = 0; var12 < var11; var12++) {
            Direction var13 = var10[var12];
            ㅤ࣯࣮ࣽ var14;
            if ((var14 = var1.ㅤࣦࣵࣥ(var13)) != null) {
                boolean var15 = var3 && var14.ㅤࣥࣼࣷ != var4;
                if (var14.ㅤࣺ࣬ࣾ() && (var15 || var7)) {
                    if (var14.ㅤ࣭ࣩࣶ * var14.ㅤࣹࣦ࣪ > 1) {
                        ㅤࣶࣽࣥ.ㅤࣺ࣬ࣾ(var8, var5, var13);
                    }

                    var9.add(var13);
                }

                if (var15) {
                    var14.ㅤࣥࣼࣷ = var4;
                }
            }
        }

        var1.ㅤ࣮࣭ࣺ();
        var8.ㅤࣺ࣬ࣾ();
        if (var7) {
            var0.setBlock(var5, (BlockState)var6.setValue(ㅤ࣯ࣺࣴ.ㅤࣦࣵࣥ, var2), 3);
        }

        for (Direction var17 : var9) {
            ㅤࣦࣵࣥ(var0, var5, var17, var1.ㅤࣦࣵࣥ(var17));
        }

        ㅤࣩࣵࣸ.ㅤࣦࣵࣥ(var0).ㅤࣦࣨࣻ();
    }

    public static byte ㅤࣦࣵࣥ(ㅤ࣭ࣧ࣫ var0) {
        int var1;
        if (ㅤ࣯ࣺࣴ.ㅤࣦࣵࣥ(var1 = (Integer)var0.getBlockState().getValue(ㅤ࣯ࣺࣴ.ㅤࣦࣵࣥ))) {
            return ㅤ࣯ࣺࣴ.ㅤࣺ࣬ࣾ(var1);
        }

        ㅤ࣯࣮ࣽ[] var4;
        var1 = (var4 = var0.ㅤࣦࣵࣥ()).length;

        for (int var2 = 0; var2 < var1; var2++) {
            ㅤ࣯࣮ࣽ var3;
            if ((var3 = var4[var2]) != null) {
                return var3.ㅤࣥࣼࣷ;
            }
        }

        return -1;
    }

    @Nullable
    public static BlockPos ㅤࣦࣵࣥ(BlockPos var0, Direction var1, ㅤ࣯࣮ࣽ var2) {
        return !var2.ㅤࣹࣳࣷ() ? null : ㅤࣰࣩࣧ.ㅤࣦࣵࣥ(var1, var2.ㅤࣹࣳࣷ).ㅤࣦࣵࣥ(var0, -var2.ㅤ࣭ࣤࣳ, -var2.ㅤࣰࣥࣳ);
    }

    public static void ㅤࣦࣵࣥ(ServerPlayer var0, ㅤ࣭ࣧ࣫ var1, Direction var2) {
        ㅤ࣯࣮ࣽ var3;
        if ((var3 = var1.ㅤࣦࣵࣥ(var2)) != null && var3.ㅤࣺ࣬ࣾ()) {
            if (!var3.ㅤࣹࣳࣷ()) {
                var0.displayClientMessage(Component.translatable("gtocore.monitor.not_screen"), true);
            } else {
                BlockPos var4;
                if ((var4 = ㅤࣦࣵࣥ(var1.getBlockPos(), var2, var3)) != null) {
                    MonitorEditorFactory.ㅤࣦࣵࣥ(var0, var4, var2);
                }
            }
        }
    }

    static void ㅤࣦࣵࣥ(Level var0, BlockPos var1, Direction var2, Block var3) {
        var0.updateNeighborsAt(var1, var3);
        var0.updateNeighborsAtExceptFromFacing(var1.relative(var2), var3, var2.getOpposite());
    }

    @Nullable
    public static ㅤࣩࣼࣸ.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ(BlockGetter var0, BlockPos var1, Direction var2, Vec3 var3) {
        ㅤࣩࣼࣸ.ㅤ࣮ࣤ࣪ var4;
        return (var4 = ㅤࣩࣼࣸ.ㅤ࣮ࣤ࣪.ㅤࣦࣵࣥ(var0, var1, var2, var3)) == null ? null : var4.ㅤࣦࣵࣥ();
    }

    @Nullable
    public static InteractionResult ㅤࣦࣵࣥ(ServerPlayer var0, BlockPos var1, Direction var2, Vec3 var3) {
        ServerLevel var4;
        ㅤࣩࣼࣸ.ㅤ࣮ࣤ࣪ var8;
        if ((var8 = ㅤࣩࣼࣸ.ㅤ࣮ࣤ࣪.ㅤࣦࣵࣥ(var4 = var0.serverLevel(), var1, var2, var3)) == null) {
            return null;
        }

        int var5;
        ㅤࣩࣼࣸ.ㅤ࣯ࣩࣥ var6;
        if ((var6 = (var5 = ㅤࣩࣵࣸ.ㅤࣦࣵࣥ(var4).ㅤࣦࣵࣥ(var0.getUUID(), var8.anchor(), var2)) >= 0 ? var8.ㅤࣦࣵࣥ(var5) : null) == null
            || !var6.ㅤࣦࣵࣥ()
            || !var6.channel().kind().ㅤࣺ࣬ࣾ()) {
            ㅤ࣬ࣷࣾ var7 = (var6 = var8.ㅤࣦࣵࣥ()) == null ? null : ㅤࣩࣵࣸ.ㅤࣦࣵࣥ(var4).ㅤࣦࣵࣥ(var6.anchor(), var2, var6.card().id());
            if (var6 != null && var6.ㅤࣺ࣬ࣾ(var7) >= 0) {
                return InteractionResult.SUCCESS;
            }

            if (var6 == null || !var6.ㅤࣦࣵࣥ(var7)) {
                if (var5 >= 0) {
                    return InteractionResult.CONSUME;
                }

                return null;
            }
        }

        if (var0.canReach(var1, 1.5)) {
            ㅤࣦࣵࣥ(var0, var6);
        }

        return var6.channel().kind().ㅤࣺ࣬ࣾ() ? InteractionResult.CONSUME : InteractionResult.SUCCESS;
    }

    private static void ㅤࣦࣵࣥ(ServerPlayer var0, ㅤࣩࣼࣸ.ㅤ࣯ࣩࣥ var1) {
        ServerLevel var2;
        BlockEntity var3;
        if ((var2 = var0.serverLevel()).isLoaded(var1.anchor()) && (var3 = var2.getBlockEntity(var1.anchor())) instanceof ㅤ࣭ࣧ࣫) {
            var3 = var3;
            ㅤ࣯࣮ࣽ var5;
            if ((var5 = var3.ㅤࣦࣵࣥ(var1.side())) != null && var5.ㅤࣲࣦࣻ()) {
                if (!ㅤࣦࣵࣥ(var2, var0, var5.ㅤ࣮ࣽࣨ.ㅤࣱࣳࣥ)) {
                    var0.displayClientMessage(Component.translatable("gtocore.monitor.interact.denied"), true);
                } else {
                    ㅤࣩࣵࣸ.ㅤࣦࣵࣥ(var2).ㅤࣦࣵࣥ(var0.getUUID(), var1, var5);
                }
            }
        }
    }

    public static boolean ㅤࣦࣵࣥ(Level var0, Player var1, @Nullable UUID var2) {
        return var2 == null || var1.hasPermissions(2) || ㅤࣲࣸࣳ.ㅤࣦࣵࣥ(var0, var2, var1.getUUID());
    }

    record ㅤ࣮ࣤ࣪(BlockPos anchor, Direction side, ㅤࣺࣣࣻ data, double cu, double cv, int cellsWide, int cellsHigh) {
        private ㅤ࣮ࣤ࣪(BlockPos anchor, Direction side, ㅤࣺࣣࣻ data, double cu, double cv, int cellsWide, int cellsHigh) {
            this.anchor = anchor;
            this.side = side;
            this.data = data;
            this.cu = cu;
            this.cv = cv;
            this.cellsWide = cellsWide;
            this.cellsHigh = cellsHigh;
        }

        @Nullable
        static ㅤࣩࣼࣸ.ㅤ࣮ࣤ࣪ ㅤࣦࣵࣥ(BlockGetter var0, BlockPos var1, Direction var2, Vec3 var3) {
            BlockEntity var4;
            if ((var4 = var0.getBlockEntity(var1)) instanceof ㅤ࣭ࣧ࣫) {
                var4 = var4;
                ㅤ࣯࣮ࣽ var22;
                if ((var22 = var4.ㅤࣦࣵࣥ(var2)) != null && var22.ㅤࣹࣳࣷ()) {
                    BlockPos var5;
                    BlockEntity var18;
                    if ((var5 = ㅤࣩࣼࣸ.ㅤࣦࣵࣥ(var1, var2, var22)) != null && (var18 = var0.getBlockEntity(var5)) instanceof ㅤ࣭ࣧ࣫) {
                        ㅤ࣭ࣧ࣫ var19 = (ㅤ࣭ࣧ࣫)var18;
                        ㅤ࣯࣮ࣽ var20;
                        if ((var20 = var19.ㅤࣦࣵࣥ(var2)) != null && var20.ㅤࣲࣦࣻ() && var20.ㅤ࣭ࣩࣶ == var22.ㅤ࣭ࣩࣶ && var20.ㅤࣹࣦ࣪ == var22.ㅤࣹࣦ࣪) {
                            ㅤࣰࣩࣧ var6;
                            Direction var7 = (var6 = ㅤࣰࣩࣧ.ㅤࣦࣵࣥ(var2, var22.ㅤࣹࣳࣷ)).ㅤ࣮࣭ࣺ();
                            Direction var23 = var6.ㅤࣺ࣬ࣾ();
                            double var8 = var3.x - var1.getX() - 0.5;
                            double var10 = var3.y - var1.getY() - 0.5;
                            double var12 = var3.z - var1.getZ() - 0.5;
                            double var14 = Math.max(0.0, Math.min(1.0, var8 * var7.getStepX() + var10 * var7.getStepY() + var12 * var7.getStepZ() + 0.5));
                            double var16 = Math.max(0.0, Math.min(1.0, var8 * var23.getStepX() + var10 * var23.getStepY() + var12 * var23.getStepZ() + 0.5));
                            return new ㅤࣩࣼࣸ.ㅤ࣮ࣤ࣪(
                                var5, var2, var20.ㅤ࣮ࣽࣨ, (var22.ㅤ࣭ࣤࣳ + var14) * 4.0, (var22.ㅤࣰࣥࣳ + var16) * 4.0, var20.ㅤ࣭ࣩࣶ << 2, var20.ㅤࣹࣦ࣪ << 2
                            );
                        } else {
                            return null;
                        }
                    } else {
                        return null;
                    }
                } else {
                    return null;
                }
            } else {
                return null;
            }
        }

        @Nullable
        ㅤࣩࣼࣸ.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ() {
            Iterator var1 = this.data.ㅤ࣭ࣤࣳ.iterator();

            while (var1.hasNext()) {
                ㅤࣺࣣࣻ.ㅤࣩࣸࣻ var2;
                if (!(var2 = (ㅤࣺࣣࣻ.ㅤࣩࣸࣻ)var1.next()).ㅤࣦࣵࣥ()
                    && var2.ㅤࣦࣵࣥ(this.cellsWide, this.cellsHigh)
                    && !(this.cu < var2.x())
                    && !(this.cu >= var2.x() + var2.w())
                    && !(this.cv < var2.y())
                    && !(this.cv >= var2.y() + var2.h())) {
                    double var3 = this.cu * 40.0;
                    double var5 = this.cv * 40.0;
                    if (var3 >= ㅤࣱࣶࣶ.ㅤࣦࣵࣥ(var2.x())
                        && var3 <= ㅤࣱࣶࣶ.ㅤࣦࣵࣥ(var2.x() + var2.w(), this.cellsWide)
                        && var5 >= ㅤࣱࣶࣶ.ㅤࣦࣵࣥ(var2.y())
                        && var5 <= ㅤࣱࣶࣶ.ㅤࣦࣵࣥ(var2.y() + var2.h(), this.cellsHigh)) {
                        return this.ㅤࣦࣵࣥ(var2);
                    }

                    return null;
                }
            }

            return null;
        }

        @Nullable
        ㅤࣩࣼࣸ.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ(int var1) {
            ㅤࣺࣣࣻ.ㅤࣩࣸࣻ var2;
            return (var2 = this.data.ㅤࣦࣵࣥ(var1)) != null && var2.ㅤࣦࣵࣥ(this.cellsWide, this.cellsHigh) ? this.ㅤࣦࣵࣥ(var2) : null;
        }

        private ㅤࣩࣼࣸ.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ(ㅤࣺࣣࣻ.ㅤࣩࣸࣻ var1) {
            float var2 = ㅤࣱࣶࣶ.ㅤࣦࣵࣥ(this.cu * 40.0, ㅤࣱࣶࣶ.ㅤࣦࣵࣥ(var1.x()), ㅤࣱࣶࣶ.ㅤࣦࣵࣥ(var1.x() + var1.w(), this.cellsWide));
            float var3 = ㅤࣱࣶࣶ.ㅤࣦࣵࣥ(this.cv * 40.0, ㅤࣱࣶࣶ.ㅤࣦࣵࣥ(var1.y()), ㅤࣱࣶࣶ.ㅤࣦࣵࣥ(var1.y() + var1.h(), this.cellsHigh));
            int var4 = ㅤࣱࣶࣶ.ㅤࣦࣵࣥ(var1.x());
            int var5 = ㅤࣱࣶࣶ.ㅤࣦࣵࣥ(var1.y());
            int var6 = ㅤࣱࣶࣶ.ㅤࣦࣵࣥ(var1.x() + var1.w(), this.cellsWide);
            int var7 = ㅤࣱࣶࣶ.ㅤࣦࣵࣥ(var1.y() + var1.h(), this.cellsHigh);
            float var8 = (float)((this.cu * 40.0 - var4) / 2.0);
            float var9 = (float)((this.cv * 40.0 - var5) / 2.0);
            return new ㅤࣩࣼࣸ.ㅤ࣯ࣩࣥ(
                this.anchor,
                this.side,
                var1,
                ㅤࣩࣼࣨ.ㅤࣦࣵࣥ(var1),
                (float)((this.cu - var1.x()) / var1.w()),
                (float)((this.cv - var1.y()) / var1.h()),
                var2,
                var3,
                var8,
                var9,
                (var6 - var4) / 2,
                (var7 - var5) / 2
            );
        }
    }

    record ㅤࣩࣶࣤ(BlockPos pos, Direction face) {
        ㅤࣩࣶࣤ(BlockPos pos, Direction face) {
            this.pos = pos;
            this.face = face;
        }
    }

    public record ㅤ࣯ࣩࣥ(BlockPos anchor, Direction side, ㅤࣺࣣࣻ.ㅤࣩࣸࣻ card, @Nullable ㅤࣰࣤࣻ.ㅤࣩࣸࣻ channel, float u, float v, float contentU, float contentV, float px, float py, int bodyW, int bodyH) {
        public ㅤ࣯ࣩࣥ(BlockPos anchor, Direction side, ㅤࣺࣣࣻ.ㅤࣩࣸࣻ card, ㅤࣰࣤࣻ.ㅤࣩࣸࣻ channel, float u, float v, float contentU, float contentV, float px, float py, int bodyW, int bodyH) {
            this.anchor = anchor;
            this.side = side;
            this.card = card;
            this.channel = channel;
            this.u = u;
            this.v = v;
            this.contentU = contentU;
            this.contentV = contentV;
            this.px = px;
            this.py = py;
            this.bodyW = bodyW;
            this.bodyH = bodyH;
        }

        public boolean ㅤࣦࣵࣥ() {
            return this.channel != null && this.channel.kind().ㅤࣦࣵࣥ();
        }

        public boolean ㅤࣦࣵࣥ(@Nullable ㅤ࣬ࣷࣾ var1) {
            return this.ㅤࣦࣵࣥ() && ㅤࣹ࣯ࣼ.ㅤࣦࣵࣥ(this.card, var1, this.bodyW, this.bodyH, this.px, this.py);
        }

        public int ㅤࣺ࣬ࣾ(@Nullable ㅤ࣬ࣷࣾ var1) {
            return ㅤࣹ࣯ࣼ.ㅤࣦࣵࣥ(var1, this.bodyW, this.bodyH, this.px, this.py);
        }
    }

    static final class ㅤࣩࣸࣻ implements ㅤࣶࣽࣥ.ㅤࣩࣸࣻ {
        private final ServerLevel ㅤࣦࣵࣥ;
        private final LinkedHashSet<BlockPos> ㅤࣺ࣬ࣾ = new LinkedHashSet<>();

        ㅤࣩࣸࣻ(ServerLevel var1) {
            this.ㅤࣦࣵࣥ = var1;
        }

        @Nullable
        @Override
        public ㅤ࣯࣮ࣽ ㅤࣦࣵࣥ(BlockPos var1, Direction var2) {
            if (!this.ㅤࣦࣵࣥ.isLoaded(var1)) {
                return null;
            }

            BlockEntity var3;
            ㅤ࣭ࣧ࣫ var4;
            return (var3 = this.ㅤࣦࣵࣥ.getBlockEntity(var1)) instanceof ㅤ࣭ࣧ࣫ ? (var4 = (ㅤ࣭ࣧ࣫)var3).ㅤࣦࣵࣥ(var2) : null;
        }

        @Override
        public boolean ㅤࣦࣵࣥ(BlockPos var1) {
            return this.ㅤࣦࣵࣥ.isLoaded(var1);
        }

        @Override
        public int ㅤࣺ࣬ࣾ(BlockPos var1) {
            if (!this.ㅤࣦࣵࣥ.isLoaded(var1)) {
                return 0;
            }

            BlockState var2;
            return (var2 = this.ㅤࣦࣵࣥ.getBlockState(var1)).getBlock() instanceof ㅤ࣯ࣺࣴ ? (Integer)var2.getValue(ㅤ࣯ࣺࣴ.ㅤࣦࣵࣥ) : 0;
        }

        @Override
        public boolean ㅤࣦࣵࣥ(@Nullable UUID var1, @Nullable UUID var2) {
            return ㅤࣲࣸࣳ.ㅤࣦࣵࣥ(this.ㅤࣦࣵࣥ, var1, var2);
        }

        @Override
        public void ㅤ࣮࣭ࣺ(BlockPos var1) {
            this.ㅤࣺ࣬ࣾ.add(var1.immutable());
        }

        @Override
        public int ㅤࣦࣵࣥ() {
            return Math.max(1, ㅤ࣭ࣦࣼ.ㅤࣥࣼࣷ().ㅤࣦࣨࣻ());
        }

        void ㅤࣺ࣬ࣾ() {
            for (BlockPos var2 : this.ㅤࣺ࣬ࣾ) {
                BlockEntity var3;
                if ((var3 = this.ㅤࣦࣵࣥ.getBlockEntity(var2)) instanceof ㅤ࣭ࣧ࣫) {
                    ㅤ࣭ࣧ࣫ var4;
                    (var4 = (ㅤ࣭ࣧ࣫)var3).ㅤ࣮࣭ࣺ();
                    ㅤࣩࣵࣸ.ㅤࣦࣵࣥ(this.ㅤࣦࣵࣥ).ㅤ࣮࣭ࣺ(var4);
                }
            }

            this.ㅤࣺ࣬ࣾ.clear();
        }
    }
}
