package com.gtolib;

import com.mojang.authlib.GameProfile;
import dev.shadowsoffire.apotheosis.util.BlockUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CommandBlock;
import net.minecraft.world.level.block.JigsawBlock;
import net.minecraft.world.level.block.StructureBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.common.ForgeHooks;
import net.minecraftforge.common.UsernameCache;
import net.minecraftforge.common.util.FakePlayer;
import net.minecraftforge.common.util.FakePlayerFactory;
import net.minecraftforge.event.ForgeEventFactory;

public final class ㅤ࣮ࣨ࣪ {
    private ㅤ࣮ࣨ࣪() {
    }

    public static boolean ㅤࣦࣵࣥ(ServerLevel var0, BlockPos var1, ItemStack var2, @Nullable UUID var3) {
        BlockState var4 = var0.getBlockState(var1);
        Player var6 = null;
        FakePlayer var5;
        if (var3 != null) {
            var5 = FakePlayerFactory.get(var0, new GameProfile(var3, UsernameCache.getLastKnownUsername(var3)));
            if ((var6 = var0.getPlayerByUUID(var3)) != null) {
                var5.setPos(var6.position());
            }
        } else {
            var5 = FakePlayerFactory.getMinecraft(var0);
        }

        var5.getInventory().items.set(var5.getInventory().selected, var2);
        if (!(var4.getDestroySpeed(var0, var1) < 0.0F) && var4.canHarvestBlock(var0, var1, var5)) {
            GameType var11 = var5.getAbilities().instabuild ? GameType.CREATIVE : GameType.SURVIVAL;
            int var13;
            if ((var13 = ForgeHooks.onBlockBreakEvent(var0, var11, var5, var1)) == -1) {
                return false;
            }

            BlockEntity var7 = var0.getBlockEntity(var1);
            Block var8;
            if (((var8 = var4.getBlock()) instanceof CommandBlock || var8 instanceof StructureBlock || var8 instanceof JigsawBlock)
                && !var5.canUseGameMasterBlocks()) {
                var0.sendBlockUpdated(var1, var4, var4, 3);
                return false;
            }

            if (var5.getMainHandItem().onBlockStartBreak(var1, var5)) {
                return false;
            }

            if (var5.blockActionRestricted(var0, var1, var11)) {
                return false;
            }

            if (var5.getAbilities().instabuild) {
                BlockUtil.removeBlock(var0, var5, var1, false);
                return true;
            }

            ItemStack var9 = (var2 = var5.getMainHandItem()).copy();
            boolean var10 = var4.canHarvestBlock(var0, var1, var5);
            var2.mineBlock(var0, var4, var1, var5);
            if (var2.isEmpty() && !var9.isEmpty()) {
                ForgeEventFactory.onPlayerDestroyItem(var5, var9, InteractionHand.MAIN_HAND);
            }

            boolean var14;
            if ((var14 = BlockUtil.removeBlock(var0, var5, var1, var10)) && var10) {
                var8.playerDestroy(var0, var5, var1, var4, var7, var2);
            }

            ㅤࣦࣵࣥ(var5, (ServerPlayer)var6, var0, var1, var2);
            if (var14 && var13 > 0) {
                var4.getBlock().popExperience(var0, var1, var13);
            }

            return true;
        } else {
            return false;
        }
    }

    private static void ㅤࣦࣵࣥ(FakePlayer var0, @Nullable ServerPlayer var1, ServerLevel var2, BlockPos var3, ItemStack var4) {
        ArrayList var5 = new ArrayList();
        if (var1 != null) {
            Iterator var6 = var0.getInventory().items.iterator();

            while (var6.hasNext()) {
                ItemStack var7;
                if ((var7 = (ItemStack)var6.next()) != null && !var7.isEmpty() && !var7.equals(var4)) {
                    if (var1.getInventory().add(var7)) {
                        var0.getInventory().removeItem(var7);
                    } else {
                        var5.add(new ItemEntity(var2, 0.0, 0.0, 0.0, var7));
                    }
                }
            }
        } else {
            Iterator var8 = var0.getInventory().items.iterator();

            while (var8.hasNext()) {
                ItemStack var9;
                if ((var9 = (ItemStack)var8.next()) != null && !var9.isEmpty() && !var9.equals(var4)) {
                    var5.add(new ItemEntity(var2, 0.0, 0.0, 0.0, var9));
                }
            }
        }

        var5.stream().filter(Objects::nonNull).forEach(var2x -> {
            var2x.setNoPickUpDelay();
            var2x.setPos(var3.getX() + 0.5, var3.getY() + 0.5, var3.getZ() + 0.5);
            var2.addFreshEntity(var2x);
        });
    }
}
