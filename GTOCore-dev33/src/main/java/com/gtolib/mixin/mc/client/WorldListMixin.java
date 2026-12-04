package com.gtolib.mixin.mc.client;

import com.gtolib.ㅤࣲ࣭ࣶ;
import com.llamalad7.mixinextras.sugar.Local;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.worldselection.WorldSelectionList;
import net.minecraft.client.gui.screens.worldselection.WorldSelectionList.WorldListEntry;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.storage.LevelStorageSource;
import net.minecraft.world.level.storage.LevelSummary;
import net.minecraft.world.level.storage.LevelStorageSource.LevelCandidates;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(WorldSelectionList.class)
public class WorldListMixin {
    @Redirect(
        method = "loadLevels",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/gui/screens/worldselection/CreateWorldScreen;openFresh(Lnet/minecraft/client/Minecraft;Lnet/minecraft/client/gui/screens/Screen;)V"
        )
    )
    private void redirectLoadLevels(Minecraft var1, Screen var2) {
    }

    @Redirect(
        method = "loadLevels",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/world/level/storage/LevelStorageSource;loadLevelSummaries(Lnet/minecraft/world/level/storage/LevelStorageSource$LevelCandidates;)Ljava/util/concurrent/CompletableFuture;"
        )
    )
    private CompletableFuture<List<LevelSummary>> redirectLevelCandidates(LevelStorageSource var1, LevelCandidates var2) {
        return ㅤࣲ࣭ࣶ.ㅤࣦࣵࣥ(var1, var2);
    }

    @Mixin(WorldListEntry.class)
    public static class WorldListEntryMixin {
        @Inject(method = "joinWorld", at = @At("HEAD"), cancellable = true)
        private void gtolib$checkRules(CallbackInfo var1) {
            ㅤࣲ࣭ࣶ.ㅤࣦࣵࣥ((WorldListEntry)this, var1);
        }

        @Redirect(
            method = "render",
            at = @At(
                value = "INVOKE",
                target = "Lnet/minecraft/client/gui/GuiGraphics;drawString(Lnet/minecraft/client/gui/Font;Lnet/minecraft/network/chat/Component;IIIZ)I"
            )
        )
        private int redirectDrawString(
            GuiGraphics var1,
            Font var2,
            Component var3,
            int var4,
            int var5,
            int var6,
            boolean var7,
            @Local(argsOnly = true, ordinal = 3) int var8,
            @Local(argsOnly = true, ordinal = 0) float var9
        ) {
            return ㅤࣲ࣭ࣶ.ㅤࣦࣵࣥ(var1, var2, var3, var4, var5, var6, var7, var8);
        }
    }
}
