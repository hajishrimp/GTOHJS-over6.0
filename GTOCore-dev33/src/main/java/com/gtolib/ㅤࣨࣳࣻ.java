package com.gtolib;

import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.ConfirmScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;

final class ㅤࣨࣳࣻ {
    private ㅤࣨࣳࣻ() {
    }

    static Screen ㅤࣦࣵࣥ(Component var0, MutableComponent var1, Component var2, Runnable var3, Runnable var4) {
        var1.append("\n\n").append(Component.translatable("gtocore.rule.quit.tooltip").withStyle(ChatFormatting.GRAY));
        return new ConfirmScreen(var2x -> {
            if (var2x) {
                var3.run();
                Minecraft.getInstance().stop();
            } else {
                var4.run();
            }
        }, var0, var1, Component.translatable("gtocore.rule.quit"), var2);
    }
}
