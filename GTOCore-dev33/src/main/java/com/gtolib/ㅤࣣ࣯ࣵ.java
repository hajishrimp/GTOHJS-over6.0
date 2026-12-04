package com.gtolib;

import com.gtolib.api.rule.RuleManager;
import com.gtolib.api.rule.RulePreset;
import com.gtolib.api.rule.RuleSelection;
import com.gtolib.api.rule.client.RulesScreen;
import dev.toma.configuration.client.ConfigurationClient;
import java.util.concurrent.atomic.AtomicReference;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.CycleButton;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.layouts.GridLayout;
import net.minecraft.client.gui.layouts.GridLayout.RowHelper;
import net.minecraft.client.gui.screens.worldselection.CreateWorldScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;

public final class ㅤࣣ࣯ࣵ {
    private ㅤࣣ࣯ࣵ() {
    }

    public static void ㅤࣦࣵࣥ(CreateWorldScreen var0, RowHelper var1) {
        AtomicReference var2 = new AtomicReference();
        Button var3;
        ㅤࣦࣵࣥ(var3 = Button.builder(Component.empty(), var2x -> var0.getMinecraft().setScreen(RulesScreen.ㅤࣦࣵࣥ(var0, RuleManager.ㅤࣺ࣬ࣾ(), var3x -> {
            RuleManager.ㅤࣦࣵࣥ(var3x);
            ((CycleButton)var2.get()).setValue(var3x.ㅤࣺ࣬ࣾ());
            ㅤࣦࣵࣥ(var2x, var3x.ㅤࣺ࣬ࣾ());
            ((ㅤࣶ࣮ࣥ)var0).gtolib$refreshCreateWorldButton();
        }))).bounds(0, 0, 104, 20).build(), RuleManager.ㅤࣺ࣬ࣾ().ㅤࣺ࣬ࣾ());
        CycleButton var4 = CycleButton.builder(ㅤࣣ࣯ࣵ::ㅤࣺ࣬ࣾ)
            .withTooltip(ㅤࣣ࣯ࣵ::ㅤ࣮࣭ࣺ)
            .withValues(RulePreset.values())
            .withInitialValue(RuleManager.ㅤࣺ࣬ࣾ().ㅤࣺ࣬ࣾ())
            .create(0, 0, 210, 20, Component.translatable("selectWorld.gto_difficulty.no_suffix"), (var2x, var3x) -> {
                RuleSelection var4x;
                (var4x = RuleManager.ㅤࣺ࣬ࣾ()).ㅤࣦࣵࣥ(var3x);
                RuleManager.ㅤࣦࣵࣥ(var4x);
                ㅤࣦࣵࣥ(var3, var3x);
                ((ㅤࣶ࣮ࣥ)var0).gtolib$refreshCreateWorldButton();
            });
        var2.set(var4);
        Button var5 = Button.builder(
                Component.translatable("gtocore.rule.config_button"),
                var1x -> var0.getMinecraft().setScreen(ConfigurationClient.getConfigScreen("gtocore", var0))
            )
            .bounds(0, 0, 104, 20)
            .tooltip(Tooltip.create(Component.translatable("gui.open").append(Component.translatable("config.screen.gtocore"))))
            .build();
        var1.addChild(var4);
        GridLayout var6;
        (var6 = new GridLayout().columnSpacing(2)).addChild(var3, 0, 0);
        var6.addChild(var5, 0, 1);
        var1.addChild(var6);
    }

    private static void ㅤࣦࣵࣥ(Button var0, RulePreset var1) {
        var0.setMessage(Component.translatable(var1.ㅤࣦࣵࣥ() ? "gtocore.rule.button.edit" : "gtocore.rule.button"));
        var0.setTooltip(Tooltip.create(Component.translatable(var1.ㅤࣦࣵࣥ() ? "gtocore.rule.button.edit.tooltip" : "gtocore.rule.button.tooltip")));
    }

    private static RuleSelection ㅤࣦࣵࣥ(RulePreset var0) {
        RuleSelection var1;
        (var1 = RuleManager.ㅤࣺ࣬ࣾ()).ㅤࣦࣵࣥ(var0);
        return var1;
    }

    private static Component ㅤࣺ࣬ࣾ(RulePreset var0) {
        int var1;
        return (var1 = ㅤࣦࣵࣥ(var0).ㅤࣦࣨࣻ()) == 0 ? var0.ㅤ࣯ࣴ࣪() : Component.translatable("gtocore.rule.customized", new Object[]{var0.ㅤ࣯ࣴ࣪(), var1});
    }

    private static Tooltip ㅤ࣮࣭ࣺ(RulePreset var0) {
        RuleSelection var1 = ㅤࣦࣵࣥ(var0);
        MutableComponent var2 = Component.translatable(var0.descriptionKey)
            .append("\n")
            .append(Component.translatable("selectWorld.gto_difficulty.tooltip.generic"));
        if (var1.ㅤࣦࣨࣻ() > 0) {
            var2.append("\n\n").append(Component.translatable("gtocore.rule.preset.changed", new Object[]{var1.ㅤࣦࣨࣻ()}).withStyle(ChatFormatting.GRAY));
        }

        var2.append("\n\n").append(Component.translatable("gtocore.rule.locked_hint").withStyle(ChatFormatting.GRAY));
        if (RuleManager.ㅤࣺ࣬ࣾ(var1)) {
            var2.append("\n").append(Component.translatable("gtocore.rule.screen.restart").withStyle(ChatFormatting.YELLOW));
        }

        return Tooltip.create(var2);
    }
}
