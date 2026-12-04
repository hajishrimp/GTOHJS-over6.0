package com.gtolib.quest.client.book;

import com.gregtechceu.gtceu.uipro.styletemplate.UIStyleManager;
import com.gtolib.ㅤࣲ࣬ࣼ;
import com.gtolib.ㅤࣰࣲ࣫;
import com.gtolib.ㅤࣴࣻࣵ;
import com.gtolib.ㅤࣹࣣࣶ;
import com.gtolib.ㅤࣺࣷࣻ;
import com.gtolib.ㅤ࣭ࣻࣤ;
import com.gtolib.ㅤࣶࣾࣾ;
import com.gtolib.api.quest.QuestBook;
import com.lowdragmc.lowdraglib.gui.modular.IUIHolder;
import com.lowdragmc.lowdraglib.gui.modular.ModularUI;
import com.lowdragmc.lowdraglib.gui.modular.ModularUIGuiContainer;
import com.mojang.blaze3d.platform.Window;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.Nullable;

@OnlyIn(Dist.CLIENT)
public final class QuestBookScreen extends ModularUIGuiContainer {
    private final ㅤࣺࣷࣻ ㅤࣦࣵࣥ;
    private boolean ㅤࣺ࣬ࣾ;

    private QuestBookScreen(ㅤࣺࣷࣻ var1, ModularUI var2) {
        super(var2, -1);
        this.ㅤࣦࣵࣥ = var1;
        var2.initWidgets();
    }

    public static void open(int var0) {
        Minecraft.getInstance().tell(() -> ㅤࣺ࣬ࣾ(var0));
    }

    private static void ㅤࣺ࣬ࣾ(int var0) {
        Minecraft var1;
        LocalPlayer var2;
        if ((var2 = (var1 = Minecraft.getInstance()).player) != null && QuestBook.isReady()) {
            Screen var4 = var1.screen;
            if (var1.screen instanceof QuestBookScreen) {
                QuestBookScreen var9;
                (var9 = (QuestBookScreen)var4).ㅤࣦࣵࣥ.ㅤࣦࣵࣥ(var0);
            } else {
                Window var3;
                int var10 = (var3 = var1.getWindow()).getGuiScaledWidth();
                int var8 = var3.getGuiScaledHeight();
                ㅤࣺࣷࣻ var5;
                (var5 = new ㅤࣺࣷࣻ(var10, var8, var2.getUUID())).ㅤࣦࣵࣥ(var0);
                ModularUI var6 = new ModularUI(var10, var8, IUIHolder.EMPTY, var2).widget(var5);
                QuestBookScreen var7 = new QuestBookScreen(var5, var6);
                var5.ㅤࣦࣵࣥ(var7);
                var1.setScreen(var7);
            }
        }
    }

    @Nullable
    public static QuestBookScreen ㅤࣦࣵࣥ() {
        Screen var0;
        QuestBookScreen var1;
        return (var0 = Minecraft.getInstance().screen) instanceof QuestBookScreen ? (var1 = (QuestBookScreen)var0) : null;
    }

    public ㅤࣰࣲ࣫ ㅤࣺ࣬ࣾ() {
        return this.ㅤࣦࣵࣥ;
    }

    public void init() {
        this.modularUI.setSize(this.width, this.height);
        this.ㅤࣦࣵࣥ.ㅤࣦࣵࣥ(this.width, this.height);
        if (!this.ㅤࣺ࣬ࣾ) {
            QuestBookStyle var1;
            UIStyleManager.pushOverride((var1 = QuestBookStyle.ㅤࣦࣵࣥ()).ㅤࣲ࣮ࣺ(), var1.ㅤࣧࣴࣧ());
            this.ㅤࣺ࣬ࣾ = true;
        }

        super.init();
    }

    public void removed() {
        super.removed();
        this.ㅤࣦࣵࣥ.ㅤࣲࣶࣥ();
        if (this.ㅤࣺ࣬ࣾ) {
            UIStyleManager.popOverride();
            this.ㅤࣺ࣬ࣾ = false;
        }
    }

    public static void onBookEdited() {
        ㅤࣹࣣࣶ.ㅤࣦࣵࣥ();
        ㅤࣲ࣬ࣼ.ㅤࣦࣵࣥ();
        QuestBookScreen var0;
        if ((var0 = ㅤࣦࣵࣥ()) != null) {
            var0.ㅤࣦࣵࣥ.ㅤ࣭ࣩࣶ();
        }
    }

    public static void onBookRebuilt() {
        ㅤࣺࣷࣻ.ㅤ࣭ࣤࣳ();
        releaseCaches();
        QuestBookScreen var0;
        if ((var0 = ㅤࣦࣵࣥ()) != null) {
            var0.ㅤࣦࣵࣥ.ㅤࣰࣥࣳ();
        }
    }

    public static void releaseCaches() {
        ㅤࣴࣻࣵ.ㅤࣦࣨࣻ();
        ㅤ࣭ࣻࣤ.ㅤࣦࣵࣥ();
        ㅤࣶࣾࣾ.ㅤࣦࣵࣥ();
        ㅤࣲ࣬ࣼ.ㅤࣦࣵࣥ();
        ㅤࣹࣣࣶ.ㅤࣦࣵࣥ();
    }

    public boolean isPauseScreen() {
        return QuestBook.isReady() && QuestBook.ㅤࣦࣨࣻ().ㅤ࣭ࣤࣳ();
    }

    public void renderBackground(GuiGraphics var1) {
    }
}
