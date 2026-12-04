package com.gtolib;

import com.gtolib.api.rule.RuleManager;
import com.gtolib.api.rule.RuleSelection;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.AlertScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;

public final class ㅤࣥࣻࣷ {
    private ㅤࣥࣻࣷ() {
    }

    public static void ㅤࣦࣵࣥ(Screen var0) {
        Minecraft var1;
        (var1 = Minecraft.getInstance())
            .setScreen(
                new AlertScreen(
                    () -> var1.setScreen(var0),
                    Component.translatable("gtocore.rule.world.unreadable_title"),
                    Component.translatable("gtocore.rule.world.unreadable_message")
                )
            );
    }

    public static void ㅤࣦࣵࣥ(Screen var0, ㅤࣱࣾ࣫ var1) {
        ㅤࣱࣾ࣫ var2 = RuleManager.ㅤࣦࣵࣥ();
        List var3 = var1.ㅤࣦࣵࣥ(var2);
        MutableComponent var4 = Component.translatable("gtocore.rule.world.apply_message");

        for (Component var7 : RuleManager.ㅤࣦࣵࣥ(var3, var1, var2, "gtocore.rule.diff.line", 8)) {
            var4.append("\n").append(var7);
        }

        Minecraft var6;
        (var6 = Minecraft.getInstance())
            .setScreen(
                ㅤࣨࣳࣻ.ㅤࣦࣵࣥ(
                    Component.translatable("gtocore.rule.world.apply_title"),
                    var4,
                    Component.translatable("gui.cancel"),
                    () -> RuleManager.ㅤࣦࣵࣥ(RuleSelection.ㅤࣦࣵࣥ(var1)),
                    () -> var6.setScreen(var0)
                )
            );
    }
}
