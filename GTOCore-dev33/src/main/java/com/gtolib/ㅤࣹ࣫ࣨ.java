package com.gtolib;

import com.gtolib.api.rule.RuleManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.DisconnectedScreen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraftforge.client.event.ScreenEvent.Opening;

public final class ㅤࣹ࣫ࣨ {
    private ㅤࣹ࣫ࣨ() {
    }

    public static void ㅤࣦࣵࣥ(Opening var0) {
        if (var0.getNewScreen() instanceof DisconnectedScreen) {
            RuleManager.ㅤࣩࣸࣻ var1;
            if ((var1 = RuleManager.ㅤ࣮࣭ࣺ()) != null && var1.written()) {
                MutableComponent var2 = Component.translatable("gtocore.rule.server.synced");

                for (Component var3 : RuleManager.ㅤࣦࣵࣥ(var1.differences(), var1.server(), var1.local(), "gtocore.rule.diff.line_server", 8)) {
                    var2.append("\n").append(var3);
                }

                var0.setNewScreen(
                    ㅤࣨࣳࣻ.ㅤࣦࣵࣥ(
                        Component.translatable("gtocore.rule.server.synced_title"),
                        var2,
                        Component.translatable("gui.toMenu"),
                        () -> {},
                        () -> Minecraft.getInstance().setScreen(new JoinMultiplayerScreen(new TitleScreen()))
                    )
                );
            }
        }
    }
}
