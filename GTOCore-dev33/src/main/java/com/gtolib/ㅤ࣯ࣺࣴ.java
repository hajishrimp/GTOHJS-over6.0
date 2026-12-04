package com.gtolib;

import com.gregtechceu.gtceu.api.item.tool.GTToolType;
import com.gregtechceu.gtceu.api.item.tool.ToolHelper;
import com.gtolib.monitor.MonitorControlFactory;
import com.gtolib.monitor.MonitorPartItem;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.block.state.StateDefinition.Builder;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

public class ㅤ࣯ࣺࣴ extends Block implements EntityBlock {
    public static final IntegerProperty ㅤࣦࣵࣥ = IntegerProperty.create("cable", 0, 17);

    public ㅤ࣯ࣺࣴ(Properties var1) {
        super(var1);
        this.registerDefaultState((BlockState)((BlockState)this.stateDefinition.any()).setValue(ㅤࣦࣵࣥ, 0));
    }

    public static boolean ㅤࣦࣵࣥ(int var0) {
        return var0 > 0;
    }

    public static byte ㅤࣺ࣬ࣾ(int var0) {
        return var0 <= 1 ? -1 : (byte)(var0 - 2);
    }

    public static int ㅤࣦࣵࣥ(byte var0) {
        return var0 < 0 ? 1 : var0 + 2;
    }

    public static boolean ㅤࣦࣵࣥ(int var0, int var1) {
        return var0 != 0 && var0 == var1;
    }

    protected void createBlockStateDefinition(Builder<Block, BlockState> var1) {
        var1.add(new Property[]{ㅤࣦࣵࣥ});
    }

    public BlockEntity newBlockEntity(BlockPos var1, BlockState var2) {
        return new ㅤ࣭ࣧ࣫(ㅤ࣭ࣦࣼ.ㅤࣥࣼࣷ().ㅤࣺ࣬ࣾ(), var1, var2);
    }

    public RenderShape getRenderShape(BlockState var1) {
        return RenderShape.MODEL;
    }

    public PushReaction getPistonPushReaction(BlockState var1) {
        return PushReaction.BLOCK;
    }

    public boolean propagatesSkylightDown(BlockState var1, BlockGetter var2, BlockPos var3) {
        return true;
    }

    private static ㅤ࣯࣮ࣽ[] ㅤࣦࣵࣥ(BlockGetter var0, BlockPos var1) {
        BlockEntity var2;
        ㅤ࣭ࣧ࣫ var3;
        return (var2 = var0.getBlockEntity(var1)) instanceof ㅤ࣭ࣧ࣫ ? (var3 = (ㅤ࣭ࣧ࣫)var2).ㅤࣦࣵࣥ() : null;
    }

    public VoxelShape getShape(BlockState var1, BlockGetter var2, BlockPos var3, CollisionContext var4) {
        ㅤ࣯࣮ࣽ[] var5 = ㅤࣦࣵࣥ(var2, var3);
        return ㅤࣣࣸࣴ.ㅤࣺ࣬ࣾ(ㅤࣦࣵࣥ((Integer)var1.getValue(ㅤࣦࣵࣥ)), ㅤࣣࣸࣴ.ㅤࣦࣵࣥ(var2, var3, var1, var5), var5);
    }

    public VoxelShape getCollisionShape(BlockState var1, BlockGetter var2, BlockPos var3, CollisionContext var4) {
        return this.getShape(var1, var2, var3, var4);
    }

    public InteractionResult use(BlockState var1, Level var2, BlockPos var3, Player var4, InteractionHand var5, BlockHitResult var6) {
        ItemStack var13;
        if (!((var13 = var4.getItemInHand(var5)).getItem() instanceof MonitorPartItem) && !(var13.getItem() instanceof ㅤࣹࣩࣴ)) {
            BlockEntity var8;
            if ((var8 = var2.getBlockEntity(var3)) instanceof ㅤ࣭ࣧ࣫) {
                ㅤ࣭ࣧ࣫ var7 = (ㅤ࣭ࣧ࣫)var8;
                Vec3 var21;
                int var9 = ㅤࣣࣸࣴ.ㅤࣦࣵࣥ(
                    (var21 = var6.getLocation()).x - var3.getX(), var21.y - var3.getY(), var21.z - var3.getZ(), ㅤࣦࣵࣥ((Integer)var1.getValue(ㅤࣦࣵࣥ)), var7.ㅤࣦࣵࣥ()
                );
                if (var4.isShiftKeyDown() && ToolHelper.is(var13, GTToolType.WRENCH)) {
                    if (var2 instanceof ServerLevel var19 && var9 != -2147483648) {
                        ㅤࣩࣼࣸ.ㅤࣦࣵࣥ(var19, var3, var7, var9, var4);
                    }

                    return InteractionResult.sidedSuccess(var2.isClientSide);
                } else {
                    if (var9 < 0) {
                        return InteractionResult.PASS;
                    }

                    ㅤ࣯࣮ࣽ var14;
                    if ((var14 = var7.ㅤࣦࣵࣥ()[var9]) == null) {
                        return InteractionResult.PASS;
                    }

                    Direction var10 = Direction.from3DDataValue(var9);
                    if (var14.ㅤ࣮࣭ࣺ()) {
                        if (var4 instanceof ServerPlayer) {
                            ServerPlayer var18;
                            MonitorControlFactory.ㅤࣦࣵࣥ(var18 = (ServerPlayer)var4, var3, var10);
                        }

                        return InteractionResult.sidedSuccess(var2.isClientSide);
                    } else {
                        if (!var14.ㅤࣺ࣬ࣾ()) {
                            return InteractionResult.PASS;
                        }

                        if (!var4.isShiftKeyDown() && var6.getDirection() == var10) {
                            if (var4 instanceof ServerPlayer) {
                                InteractionResult var11;
                                ServerPlayer var15;
                                if ((var11 = ㅤࣩࣼࣸ.ㅤࣦࣵࣥ(var15 = (ServerPlayer)var4, var3, var10, var21)) != null) {
                                    return var11;
                                }
                            } else if (var2.isClientSide) {
                                ㅤࣩࣼࣸ.ㅤ࣯ࣩࣥ var12;
                                ㅤ࣬ࣷࣾ var16 = (var12 = ㅤࣩࣼࣸ.ㅤࣦࣵࣥ(var2, var3, var10, var21)) == null ? null : ㅤࣱࣶࣽ.ㅤࣦࣵࣥ(var12.anchor(), var10, var12.card().id());
                                int var20;
                                if ((var20 = var12 == null ? -1 : var12.ㅤࣺ࣬ࣾ(var16)) >= 0) {
                                    ㅤࣱࣶࣽ.ㅤࣦࣵࣥ(var16, var20, false);
                                    return InteractionResult.SUCCESS;
                                }

                                if (var12 != null && var12.ㅤࣦࣵࣥ(var16)) {
                                    if (var12.channel().kind().ㅤࣺ࣬ࣾ()) {
                                        return InteractionResult.CONSUME;
                                    }

                                    return InteractionResult.SUCCESS;
                                }
                            }
                        }

                        if (var4 instanceof ServerPlayer) {
                            ServerPlayer var17;
                            ㅤࣩࣼࣸ.ㅤࣦࣵࣥ(var17 = (ServerPlayer)var4, var7, var10);
                        }

                        return InteractionResult.sidedSuccess(var2.isClientSide);
                    }
                }
            } else {
                return InteractionResult.PASS;
            }
        } else {
            return InteractionResult.PASS;
        }
    }

    public boolean isSignalSource(BlockState var1) {
        return true;
    }

    public int getSignal(BlockState var1, BlockGetter var2, BlockPos var3, Direction var4) {
        BlockEntity var5;
        ㅤ࣭ࣧ࣫ var6;
        return (var5 = var2.getBlockEntity(var3)) instanceof ㅤ࣭ࣧ࣫ ? (var6 = (ㅤ࣭ࣧ࣫)var5).ㅤࣺ࣬ࣾ(var4.getOpposite()) : 0;
    }

    public boolean canConnectRedstone(BlockState var1, BlockGetter var2, BlockPos var3, @Nullable Direction var4) {
        BlockEntity var5;
        ㅤ࣭ࣧ࣫ var6;
        return var4 != null && (var5 = var2.getBlockEntity(var3)) instanceof ㅤ࣭ࣧ࣫ && (var6 = (ㅤ࣭ࣧ࣫)var5).ㅤ࣮࣭ࣺ(var4.getOpposite());
    }

    public void onRemove(BlockState var1, Level var2, BlockPos var3, BlockState var4, boolean var5) {
        BlockEntity var7;
        if (!var1.is(var4.getBlock()) && var2 instanceof ServerLevel var6 && (var7 = var2.getBlockEntity(var3)) instanceof ㅤ࣭ࣧ࣫) {
            var7 = var7;
            ㅤࣩࣼࣸ.ㅤࣦࣵࣥ(var6, var3, var7);
        }

        super.onRemove(var1, var2, var3, var4, var5);
        if (!var1.is(var4.getBlock()) && var2 instanceof ServerLevel) {
            ServerLevel var8;
            ㅤࣩࣼࣸ.ㅤࣦࣵࣥ(var8 = (ServerLevel)var2, var3);
        }
    }

    public void neighborChanged(BlockState var1, Level var2, BlockPos var3, Block var4, BlockPos var5, boolean var6) {
        super.neighborChanged(var1, var2, var3, var4, var5, var6);
        if (var2 instanceof ServerLevel var7 && !var2.getBlockState(var5).is(var4)) {
            ㅤࣩࣵࣸ.ㅤࣦࣵࣥ(var7).ㅤ࣯ࣴ࣪();
        }
    }

    public static ItemStack ㅤ࣮࣭ࣺ(int var0) {
        return new ItemStack(ㅤ࣭ࣦࣼ.ㅤࣥࣼࣷ().ㅤࣦࣵࣥ(ㅤࣺ࣬ࣾ(var0)));
    }

    public List<ItemStack> getDrops(BlockState var1, net.minecraft.world.level.storage.loot.LootParams.Builder var2) {
        ArrayList var3 = new ArrayList();
        int var6;
        if (ㅤࣦࣵࣥ(var6 = (Integer)var1.getValue(ㅤࣦࣵࣥ))) {
            var3.add(ㅤ࣮࣭ࣺ(var6));
        }

        Object var7;
        if ((var7 = var2.getOptionalParameter(LootContextParams.BLOCK_ENTITY)) instanceof ㅤ࣭ࣧ࣫) {
            ㅤ࣭ࣧ࣫ var8;
            ㅤ࣯࣮ࣽ[] var9;
            int var10 = (var9 = (var8 = (ㅤ࣭ࣧ࣫)var7).ㅤࣦࣵࣥ()).length;

            for (int var4 = 0; var4 < var10; var4++) {
                ㅤ࣯࣮ࣽ var5;
                if ((var5 = var9[var4]) != null) {
                    var3.add(ㅤࣩࣼࣸ.ㅤࣦࣵࣥ(var5));
                }
            }
        }

        return var3;
    }

    public ItemStack getCloneItemStack(BlockState var1, HitResult var2, BlockGetter var3, BlockPos var4, Player var5) {
        int var9 = (Integer)var1.getValue(ㅤࣦࣵࣥ);
        ㅤ࣯࣮ࣽ[] var6;
        Vec3 var7;
        int var8;
        return (var6 = ㅤࣦࣵࣥ(var3, var4)) != null
                && (var8 = ㅤࣣࣸࣴ.ㅤࣦࣵࣥ((var7 = var2.getLocation()).x - var4.getX(), var7.y - var4.getY(), var7.z - var4.getZ(), ㅤࣦࣵࣥ(var9), var6)) >= 0
            ? ㅤࣩࣼࣸ.ㅤࣦࣵࣥ(var6[var8])
            : this.getCloneItemStack(var3, var4, var1);
    }

    public ItemStack getCloneItemStack(BlockGetter var1, BlockPos var2, BlockState var3) {
        ㅤ࣯࣮ࣽ[] var6;
        int var8;
        if (!ㅤࣦࣵࣥ(var8 = (Integer)var3.getValue(ㅤࣦࣵࣥ)) && (var6 = ㅤࣦࣵࣥ(var1, var2)) != null) {
            int var7 = var6.length;

            for (int var4 = 0; var4 < var7; var4++) {
                ㅤ࣯࣮ࣽ var5;
                if ((var5 = var6[var4]) != null) {
                    return ㅤࣩࣼࣸ.ㅤࣦࣵࣥ(var5);
                }
            }
        }

        return ㅤ࣮࣭ࣺ(var8);
    }
}
