package com.gtolib;

import appeng.api.stacks.GenericStack;
import appeng.client.gui.StackWithBounds;
import appeng.client.gui.me.crafting.CraftingCPUScreen;
import appeng.integration.modules.emi.EmiStackHelper;
import com.glodblock.github.extendedae.network.EPPNetworkHandler;
import com.glodblock.github.glodium.network.packet.CGenericPacket;
import com.gregtechceu.gtceu.common.data.GTItems;
import com.gtocore.config.GTOConfig;
import com.gtolib.api.emi.stack.EmiSearchTextStack;
import com.gtolib.utils.FluidUtils;
import dev.emi.emi.EmiPort;
import dev.emi.emi.EmiRenderHelper;
import dev.emi.emi.api.EmiApi;
import dev.emi.emi.api.stack.EmiIngredient;
import dev.emi.emi.api.stack.EmiStack;
import dev.emi.emi.api.stack.EmiStackInteraction;
import dev.emi.emi.api.stack.FluidEmiStack;
import dev.emi.emi.api.stack.ItemEmiStack;
import dev.emi.emi.config.EmiConfig;
import dev.emi.emi.config.SidebarType;
import dev.emi.emi.input.EmiBind;
import dev.emi.emi.runtime.EmiDrawContext;
import dev.emi.emi.screen.EmiScreenBase;
import dev.emi.emi.screen.EmiScreenManager;
import dev.emi.emi.screen.RecipeScreen;
import dev.emi.emi.screen.EmiScreenManager.ScreenSpace;
import dev.emi.emi.screen.EmiScreenManager.SidebarEmiStackInteraction;
import java.util.Iterator;
import java.util.List;
import java.util.function.Function;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.material.Fluid;
import net.minecraftforge.fluids.FluidStack;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

public final class ㅤ࣭ࣴࣧ {
    private ㅤ࣭ࣴࣧ() {
    }

    public static EmiStack ㅤࣦࣵࣥ(EmiStack var0) {
        if (!(var0 instanceof FluidEmiStack)) {
            return var0;
        }

        Fluid var1 = (Fluid)var0.getKey();
        FluidStack var2 = new FluidStack(var1, 1000, var0.getNbt());
        ItemStack var3 = FluidUtils.ㅤࣦࣵࣥ(GTItems.FLUID_CELL, var2);
        return new ItemEmiStack(var3);
    }

    public static void ㅤࣦࣵࣥ(Minecraft var0, double var1, double var3, int var5, CallbackInfoReturnable<Boolean> var6) {
        Screen var7 = var0.screen;
        if (Screen.hasShiftDown() && var5 == 0 && var7 instanceof CraftingCPUScreen) {
            CraftingCPUScreen var8;
            StackWithBounds var9;
            if ((var9 = (var8 = (CraftingCPUScreen)var7).getStackUnderMouse(var1, var3)) == null) {
                return;
            }

            var6.setReturnValue(Boolean.FALSE);
            EPPNetworkHandler.INSTANCE.sendToServer(new CGenericPacket("requestPendingBlocks", new Object[]{GenericStack.wrapInItemStack(var9.stack())}));
            Minecraft.getInstance().getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, 1.0F));
        }
    }

    public static EmiIngredient ㅤࣦࣵࣥ(EmiStackInteraction var0) {
        Iterator var1 = var0.getStack().getEmiStacks().iterator();

        while (var1.hasNext()) {
            if ((EmiStack)var1.next() instanceof EmiSearchTextStack) {
                return EmiStack.EMPTY;
            }
        }

        return var0.getStack();
    }

    public static void ㅤࣦࣵࣥ(Minecraft var0, int var1) {
        Screen var2 = var0.screen;
        if (var0.screen != null) {
            if (!EmiApi.isCheatMode()) {
                if (var0.options.keyPickItem.matchesMouse(var1)) {
                    Object var6 = var2;

                    AbstractContainerMenu var10000 = switch (var6) {
                        case AbstractContainerScreen var10 -> {
                            AbstractContainerScreen var4;
                            yield (var4 = (AbstractContainerScreen)var6).getMenu();
                        }
                        case RecipeScreen var11 -> {
                            RecipeScreen var3;
                            yield (var3 = (RecipeScreen)var6).old.getMenu();
                        }
                        default -> null;
                    };
                    AbstractContainerMenu var5 = var10000;
                    if (var10000 == null) {
                        return;
                    }

                    List var7;
                    GenericStack var9;
                    if ((
                            var9 = EmiStackHelper.toGenericStack(
                                (var7 = EmiScreenManager.pressedStack.getEmiStacks()).isEmpty() ? EmiStack.EMPTY : (EmiStack)var7.getFirst()
                            )
                        )
                        == null) {
                        return;
                    }

                    ㅤࣺࣦ࣫.ㅤࣺ࣬ࣾ.send(var2x -> {
                        var2x.writeVarInt(var5.containerId);
                        GenericStack.writeBuffer(var9, var2x);
                    });
                }
            }
        }
    }

    public static boolean ㅤࣦࣵࣥ(Minecraft var0, EmiStackInteraction var1, Function<EmiBind, Boolean> var2, EmiIngredient var3) {
        if (ㅤࣦࣵࣥ()) {
            GTOCore.LOGGER.debug("Non-cheat EMI interaction triggered");
            if (var3.getEmiStacks().size() == 1 && var1 instanceof SidebarEmiStackInteraction) {
                if ((Boolean)var2.apply(EmiConfig.cheatOneToInventory)) {
                    ㅤࣦࣵࣥ(var0, (EmiStack)var3.getEmiStacks().getFirst(), 1, 0);
                } else if ((Boolean)var2.apply(EmiConfig.cheatStackToInventory)) {
                    ㅤࣦࣵࣥ(var0, (EmiStack)var3.getEmiStacks().getFirst(), ((EmiStack)var3.getEmiStacks().getFirst()).getItemStack().getMaxStackSize(), 0);
                } else if ((Boolean)var2.apply(EmiConfig.cheatOneToCursor)) {
                    ㅤࣦࣵࣥ(var0, (EmiStack)var3.getEmiStacks().getFirst(), 1, 1);
                } else if ((Boolean)var2.apply(EmiConfig.cheatStackToCursor)) {
                    ㅤࣦࣵࣥ(var0, (EmiStack)var3.getEmiStacks().getFirst(), ((EmiStack)var3.getEmiStacks().getFirst()).getItemStack().getMaxStackSize(), 1);
                }
            }
        }

        return EmiApi.isCheatMode();
    }

    private static void ㅤࣦࣵࣥ(Minecraft var0, EmiStack var1, int var2, int var3) {
        Screen var4;
        if ((var4 = var0.screen) instanceof AbstractContainerScreen) {
            AbstractContainerScreen var5 = (AbstractContainerScreen)var4;
            ㅤࣺࣦ࣫.ㅤࣦࣵࣥ.send(var4x -> {
                var4x.writeVarInt(var5.getMenu().containerId);
                GenericStack.writeBuffer(EmiStackHelper.toGenericStack(var1.copy().setAmount(var2)), var4x);
                var4x.writeVarInt(var3);
            });
        }
    }

    public static void ㅤࣦࣵࣥ(Minecraft var0, int var1, int var2, CallbackInfoReturnable<Boolean> var3) {
        if (ㅤࣦࣵࣥ() && EmiConfig.deleteCursorStack.matchesKey(var1, var2) && ㅤࣦࣵࣥ(var0, EmiScreenManager.lastMouseX, EmiScreenManager.lastMouseY)) {
            var3.setReturnValue(Boolean.TRUE);
        }
    }

    public static void ㅤࣦࣵࣥ(Minecraft var0, int var1, CallbackInfoReturnable<Boolean> var2) {
        if (ㅤࣦࣵࣥ() && EmiConfig.deleteCursorStack.matchesMouse(var1) && ㅤࣦࣵࣥ(var0, EmiScreenManager.lastMouseX, EmiScreenManager.lastMouseY)) {
            var2.setReturnValue(Boolean.FALSE);
        }
    }

    public static void ㅤࣦࣵࣥ(EmiDrawContext var0, int var1, int var2, EmiScreenBase var3, CallbackInfo var4, ItemStack var5, ScreenSpace var6) {
        if (ㅤࣦࣵࣥ() && !var5.isEmpty() && var6 != null && var6.getType() == SidebarType.INDEX && EmiConfig.deleteCursorStack.isBound()) {
            var4.cancel();
            List var7 = List.of(
                ClientTooltipComponent.create(EmiPort.ordered(EmiPort.translatable("gtocore.emi.insert_item_into_ae"))),
                ClientTooltipComponent.create(EmiPort.ordered(EmiConfig.deleteCursorStack.getBindText()))
            );
            if (var6.rtl) {
                EmiRenderHelper.drawLeftTooltip(var3.screen(), var0, var7, var1, var2);
                return;
            }

            EmiRenderHelper.drawTooltip(var3.screen(), var0, var7, var1, var2);
        }
    }

    private static boolean ㅤࣦࣵࣥ(Minecraft var0, int var1, int var2) {
        Screen var3 = var0.screen;
        if (var0.screen instanceof AbstractContainerScreen) {
            AbstractContainerScreen var4;
            ItemStack var6 = (var4 = (AbstractContainerScreen)var3).getMenu().getCarried();
            ScreenSpace var5 = EmiScreenManager.getHoveredSpace(var1, var2);
            if (!var6.isEmpty() && var5 != null && var5.getType() == SidebarType.INDEX) {
                var4.getMenu().setCarried(ItemStack.EMPTY);
                ㅤࣺࣦ࣫.ㅤࣦࣵࣥ.send(var2x -> {
                    var2x.writeVarInt(var4.getMenu().containerId);
                    GenericStack.writeBuffer(GenericStack.fromItemStack(var6), var2x);
                    var2x.writeVarInt(2);
                });
                return true;
            }
        }

        return false;
    }

    private static boolean ㅤࣦࣵࣥ() {
        return !EmiApi.isCheatMode() && GTOConfig.INSTANCE.gamePlay.nonCheatEmiInteraction;
    }
}
