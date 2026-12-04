package com.gtolib;

import appeng.api.config.Actionable;
import appeng.api.networking.IGrid;
import appeng.api.networking.IGridNode;
import appeng.api.stacks.AEFluidKey;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.GenericStack;
import appeng.api.storage.MEStorage;
import appeng.helpers.IMenuCraftingPacket;
import appeng.me.helpers.PlayerSource;
import appeng.menu.AEBaseMenu;
import appeng.menu.locator.MenuLocator;
import appeng.menu.me.common.MEStorageMenu;
import appeng.menu.me.crafting.CraftAmountMenu;
import appeng.menu.me.items.PatternEncodingTermMenu;
import com.gregtechceu.gtceu.common.data.GTItems;
import com.gtolib.api.ae2.me2in1.Me2in1Menu;
import com.gtolib.api.network.NetworkPack;
import com.gtolib.utils.FluidUtils;
import de.mari_023.ae2wtlib.wct.CraftingTerminalHandler;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;

public final class ㅤࣺࣦ࣫ {
    public static final NetworkPack ㅤࣦࣵࣥ = NetworkPack.registerC2S(
        "emiInteraction",
        (var0, var1) -> {
            if (var1.readVarInt() == var0.containerMenu.containerId) {
                MEStorage var2 = null;
                Object var3 = var0.containerMenu;
                switch (var3) {
                    case PatternEncodingTermMenu var24:
                        return;
                    case Me2in1Menu var6:
                        return;
                    case MEStorageMenu var30:
                        MEStorageMenu var18;
                        var2 = (var18 = (MEStorageMenu)var3).getHost().getInventory();
                        break;
                    default:
                }

                if (var2 == null) {
                    CraftingTerminalHandler var19;
                    if ((var19 = CraftingTerminalHandler.getCraftingTerminalHandler(var0)).getLocator() == null || var19.getTargetGrid() == null) {
                        return;
                    }

                    if (var19.getTargetGrid().getStorageService() == null) {
                        return;
                    }

                    var2 = var19.getTargetGrid().getStorageService().getInventory();
                }

                if (var2 != null) {
                    GenericStack var20;
                    if ((var20 = GenericStack.readBuffer(var1)) != null) {
                        AEKey var22 = var20.what();
                        long var5 = var20.amount();
                        PlayerSource var21 = new PlayerSource(var0, null);
                        Inventory var7 = var0.getInventory();
                        int var8 = var1.readVarInt();
                        AEItemKey var16;
                        if (var22 instanceof AEItemKey) {
                            AEItemKey var9;
                            var16 = var9 = (AEItemKey)var22;
                            if (var8 == 2) {
                                long var10;
                                if ((var10 = var2.insert(var16, var5, Actionable.MODULATE, var21)) < var5) {
                                    ItemStack var12 = var16.toStack((int)(var5 - var10));
                                    var0.containerMenu.setCarried(var12);
                                    return;
                                }

                                var0.containerMenu.setCarried(ItemStack.EMPTY);
                                return;
                            }

                            var5 = var2.extract(var22, var5, Actionable.MODULATE, var21);
                        } else {
                            if (!(var22 instanceof AEFluidKey var17)) {
                                return;
                            }

                            long var27 = var2.extract(AEItemKey.of(GTItems.FLUID_CELL.asItem()), var5, Actionable.MODULATE, var21);
                            long var14;
                            if ((var14 = var2.extract(var22, var27 * 1000L, Actionable.SIMULATE, var21) / 1000L) <= 0L) {
                                return;
                            }

                            var16 = AEItemKey.of(FluidUtils.ㅤࣦࣵࣥ(GTItems.FLUID_CELL, var17.toStack(1000)));
                            var5 = var14;
                            var2.extract(var22, var14 * 1000L, Actionable.MODULATE, var21);
                            if (var27 > var14) {
                                var2.insert(AEItemKey.of(GTItems.FLUID_CELL.asItem()), var27 - var14, Actionable.MODULATE, var21);
                            }
                        }

                        var0.playNotifySound(
                            SoundEvents.ITEM_PICKUP,
                            SoundSource.PLAYERS,
                            0.2F,
                            ((var0.getRandom().nextFloat() - var0.getRandom().nextFloat()) * 0.7F + 1.0F) * 2.0F
                        );
                        if (var8 == 1) {
                            ItemStack var25;
                            if ((var25 = var0.containerMenu.getCarried()).isEmpty()) {
                                ItemStack var28 = var16.toStack((int)var5);
                                var0.containerMenu.setCarried(var28);
                                return;
                            }

                            if (ItemStack.isSameItemSameTags(var25, var16.toStack(1))) {
                                long var29 = Math.min(var25.getMaxStackSize() - var25.getCount(), var5);
                                var25.grow((int)var29);
                                var0.containerMenu.setCarried(var25);
                                var5 -= var29;
                            }

                            if (var5 <= 0L) {
                                return;
                            }
                        }

                        if (!var7.add(var16.toStack((int)var5))) {
                            ItemStack var26 = var16.toStack((int)var5);
                            var0.drop(var26, false);
                        }
                    }
                }
            }
        }
    );
    public static final NetworkPack ㅤࣺ࣬ࣾ = NetworkPack.registerC2S("emiAutoCraft", (var0, var1) -> {
        if (var1.readVarInt() == var0.containerMenu.containerId) {
            IGrid var2 = null;
            MenuLocator var3 = null;
            AbstractContainerMenu var5 = var0.containerMenu;
            if (var0.containerMenu instanceof IMenuCraftingPacket) {
                IMenuCraftingPacket var4;
                IGridNode var11;
                if ((var11 = (var4 = (IMenuCraftingPacket)var5).getNetworkNode()) == null) {
                    return;
                }

                var2 = var11.getGrid();
            }

            var5 = var0.containerMenu;
            if (var0.containerMenu instanceof AEBaseMenu) {
                AEBaseMenu var8;
                var3 = (var8 = (AEBaseMenu)var5).getLocator();
            }

            if (var2 == null) {
                CraftingTerminalHandler var9;
                if ((var9 = CraftingTerminalHandler.getCraftingTerminalHandler(var0)).getLocator() == null || var9.getTargetGrid() == null) {
                    return;
                }

                var3 = var9.getLocator();
                var2 = var9.getTargetGrid();
            }

            if (var2 != null && var3 != null) {
                GenericStack var10;
                if ((var10 = GenericStack.readBuffer(var1)) != null) {
                    AEKey var13 = var10.what();
                    long var6 = var10.amount();
                    if (!var2.getCraftingService().getCraftingFor(var13).isEmpty()) {
                        CraftAmountMenu.open(var0, var3, var13, var6);
                    }
                }
            }
        }
    });

    public static void ㅤࣦࣵࣥ() {
    }
}
