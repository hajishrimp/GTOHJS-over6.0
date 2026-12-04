package com.gtolib;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.worldselection.SelectWorldScreen;
import net.minecraft.client.gui.screens.worldselection.WorldSelectionList.Entry;
import net.minecraft.client.gui.screens.worldselection.WorldSelectionList.WorldListEntry;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.LevelSettings;
import net.minecraft.world.level.storage.LevelStorageSource;
import net.minecraft.world.level.storage.LevelSummary;
import net.minecraft.world.level.storage.LevelStorageSource.LevelCandidates;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

public final class ㅤࣲ࣭ࣶ {
    private ㅤࣲ࣭ࣶ() {
    }

    public static CompletableFuture<List<LevelSummary>> ㅤࣦࣵࣥ(LevelStorageSource var0, LevelCandidates var1) {
        return var0.loadLevelSummaries(var1).thenApply(var0x -> var0x.stream().map(ㅤࣲ࣫࣬::ㅤࣦࣵࣥ).sorted((var0xx, var1x) -> {
            boolean var2 = ㅤࣩ࣯ࣧ.ㅤ࣮࣭ࣺ(var0xx.getSettings());
            boolean var3 = ㅤࣩ࣯ࣧ.ㅤ࣮࣭ࣺ(var1x.getSettings());
            if (var2 && !var3) {
                return -1;
            } else {
                return !var2 && var3 ? 1 : var0xx.compareTo(var1x);
            }
        }).toList());
    }

    public static void ㅤࣦࣵࣥ(WorldListEntry var0, CallbackInfo var1) {
        LevelSettings var2 = var0.summary.getSettings();
        if (!var0.summary.isDisabled()) {
            ㅤࣱࣾ࣫ var3;
            if ((var3 = ㅤࣩ࣯ࣧ.ㅤࣦࣵࣥ(var2)) == null) {
                var1.cancel();
                ㅤࣥࣻࣷ.ㅤࣦࣵࣥ(Minecraft.getInstance().screen);
            } else {
                if (!ㅤࣩ࣯ࣧ.ㅤ࣮࣭ࣺ(var2)) {
                    var1.cancel();
                    ㅤࣥࣻࣷ.ㅤࣦࣵࣥ(Minecraft.getInstance().screen, var3);
                }
            }
        }
    }

    public static void ㅤࣦࣵࣥ(SelectWorldScreen var0, Entry var1) {
        if (var1 instanceof WorldListEntry var3) {
            Button var2 = var0.selectButton;
            LevelSettings var4;
            if (ㅤࣩ࣯ࣧ.ㅤࣦࣵࣥ(var4 = var3.summary.getSettings()) == null) {
                var2.active = false;
                var2.setMessage(Component.translatable("gtocore.tooltip.unknown"));
                return;
            }

            if (!ㅤࣩ࣯ࣧ.ㅤ࣮࣭ࣺ(var4)) {
                var2.setMessage(Component.translatable("gtocore.rule.world.apply"));
                return;
            }

            var2.setMessage(Component.translatable("selectWorld.select"));
        }
    }

    public static int ㅤࣦࣵࣥ(GuiGraphics var0, Font var1, Component var2, int var3, int var4, int var5, boolean var6, int var7) {
        if (var1.width(var2) > var7 - 30) {
            var0.enableScissor(var3, var4, var3 + var7 - 30, var4 + 9 + 1);
            var7 = Math.toIntExact(System.currentTimeMillis() / 100L % (var1.width(var2) + 30));
            int var8 = var0.drawString(var1, var2, var3 - var7, var4, var5, var6);
            var0.drawString(var1, var2, var3 + var1.width(var2) + 30 - var7, var4, var5, var6);
            var0.drawString(var1, var2, var3 - var1.width(var2) - 30 - var7, var4, var5, var6);
            var0.disableScissor();
            return var8;
        } else {
            return var0.drawString(var1, var2, var3, var4, var5, var6);
        }
    }
}
