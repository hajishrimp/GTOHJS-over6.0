package com.gtolib;

import appeng.menu.AEBaseMenu;
import appeng.menu.locator.MenuLocator;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableList.Builder;
import com.gtolib.api.ae2.gui.hooks.IWUTScreen;
import com.gtolib.api.ae2.wtlib.CycleTerminalButton;
import com.gtolib.api.network.NetworkPack;
import de.mari_023.ae2wtlib.terminal.WTMenuHost;
import de.mari_023.ae2wtlib.wut.ItemWUT;
import de.mari_023.ae2wtlib.wut.WUTHandler;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;

public class ㅤࣤ࣪ࣾ {
    public static final NetworkPack ㅤࣦࣵࣥ = NetworkPack.ㅤࣺ࣬ࣾ("select_terminal", (var0, var1) -> var1.writeUtf((String)var0[0]), (var0, var1) -> {
        AbstractContainerMenu var2 = var0.containerMenu;
        if (var0.containerMenu instanceof AEBaseMenu) {
            AEBaseMenu var5 = (AEBaseMenu)var2;
            WTMenuHost var3;
            MenuLocator var6;
            if ((var3 = (WTMenuHost)(var6 = var5.getLocator()).locate(var0, WTMenuHost.class)) != null) {
                ItemStack var7;
                if ((var7 = var3.getItemStack()).getItem() instanceof ItemWUT) {
                    String var4 = var1.readUtf();
                    WUTHandler.setCurrentTerminal(var0, var6, var7, var4);
                    WUTHandler.open(var0, var6, true);
                }
            }
        }
    });
    public static final NetworkPack ㅤࣺ࣬ࣾ = NetworkPack.registerS2C("return_terminal_list", ㅤࣤ࣪ࣾ.ㅤࣩࣸࣻ::ㅤࣦࣵࣥ);
    public static final NetworkPack ㅤ࣮࣭ࣺ = NetworkPack.registerC2S("fetch_terminal_list", (var0, var1) -> {
        AbstractContainerMenu var2 = var0.containerMenu;
        if (var0.containerMenu instanceof AEBaseMenu) {
            AEBaseMenu var3 = (AEBaseMenu)var2;
            WTMenuHost var4;
            if ((var4 = (WTMenuHost)var3.getLocator().locate(var0, WTMenuHost.class)) != null) {
                ItemStack var5;
                if ((var5 = var4.getItemStack()).getItem() instanceof ItemWUT) {
                    List var6 = ㅤࣦࣵࣥ(var5, false);
                    ㅤࣺ࣬ࣾ.send(var1x -> {
                        var1x.writeVarInt(var6.size());

                        for (String var2x : var6) {
                            var1x.writeUtf(var2x);
                        }
                    }, var0);
                }
            }
        }
    });

    public static List<String> ㅤࣦࣵࣥ(ItemStack var0, boolean var1) {
        if (var0.getTag() == null) {
            return ImmutableList.of();
        }

        Builder var2 = ImmutableList.builder();

        for (int var3 = 0; var3 < WUTHandler.terminalNames.size(); var3++) {
            String var4 = (String)WUTHandler.terminalNames.get(var3);
            if ((var1 || !var4.equals(WUTHandler.getCurrentTerminal(var0))) && var0.getTag().getBoolean(var4)) {
                var2.add(var4);
            }
        }

        return var2.build();
    }

    public static void ㅤࣦࣵࣥ() {
    }

    public static class ㅤࣩࣸࣻ {
        public static void ㅤࣦࣵࣥ(Player var0, FriendlyByteBuf var1) {
            int var4 = var1.readVarInt();
            ArrayList var2 = new ArrayList(var4);

            for (int var3 = 0; var3 < var4; var3++) {
                var2.add(var1.readUtf());
            }

            Screen var5;
            Minecraft var8;
            if ((var5 = (var8 = Minecraft.getInstance()).screen) instanceof IWUTScreen) {
                IWUTScreen var6;
                CycleTerminalButton var7;
                if ((var7 = (var6 = (IWUTScreen)var5).ㅤࣦࣵࣥ()) != null) {
                    var7.ㅤࣦࣵࣥ(var2);
                }

                var8.screen.init(var8, var8.getWindow().getGuiScaledWidth(), var8.getWindow().getGuiScaledHeight());
            }
        }
    }
}
