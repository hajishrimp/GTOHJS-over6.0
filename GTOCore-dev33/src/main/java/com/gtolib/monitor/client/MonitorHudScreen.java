package com.gtolib.monitor.client;

import com.gregtechceu.gtceu.uipro.render.UIText;
import com.gregtechceu.gtceu.uipro.styletemplate.UITheme;
import com.gtolib.monitor.HudBoard;
import com.gtolib.monitor.HudPanels;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.renderer.Rect2i;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@OnlyIn(Dist.CLIENT)
public final class MonitorHudScreen extends Screen {
    private static final long ㅤࣦࣵࣥ = 50L;
    private static final Component ㅤࣺ࣬ࣾ = Component.translatable("gtocore.monitor.hud.hint.locate");
    private static final Component ㅤ࣮࣭ࣺ = Component.translatable("gtocore.monitor.hud.hint.unlocate");
    private final String ㅤࣦࣨࣻ;
    private int ㅤ࣯ࣴ࣪ = -1;
    @Nullable
    private HudPanelClient ㅤࣱࣳࣥ;
    @Nullable
    private HudPanelClient ㅤࣥࣼࣷ;
    private final Rect2i ㅤࣹࣳࣷ = new Rect2i(0, 0, 0, 0);
    private long ㅤࣲ࣯ࣣ;

    public MonitorHudScreen(Component var1) {
        super(Component.translatable("gtocore.monitor.hud.interact"));
        this.ㅤࣦࣨࣻ = Component.translatable("gtocore.monitor.hud.hint.layout", new Object[]{var1}).getString();
    }

    public boolean isPauseScreen() {
        return false;
    }

    public void render(@NotNull GuiGraphics var1, int var2, int var3, float var4) {
        MonitorHudClient.ㅤࣦࣵࣥ(var1, this.width, this.height, var2, var3, var4);
        HudBoard.Entry var5;
        int var6 = (var5 = this.ㅤ࣯ࣴ࣪ >= 0 ? ㅤࣦࣵࣥ(this.ㅤ࣯ࣴ࣪) : MonitorHudClient.ㅤࣦࣵࣥ(var2, var3, this.width, this.height)) != null && this.ㅤ࣯ࣴ࣪ < 0
            ? MonitorHudClient.ㅤࣺ࣬ࣾ(var5, var2, var3, this.width, this.height)
            : -1;
        boolean var7 = var5 != null
            && !HudPanels.isPanel(var5.card())
            && (this.ㅤ࣯ࣴ࣪ >= 0 || var6 >= 0 || MonitorHudClient.ㅤࣦࣵࣥ(var5, var2, var3, this.width, this.height));
        MonitorHudClient.ㅤࣺ࣬ࣾ(-1);
        if (var7) {
            MonitorHudClient.ㅤࣦࣵࣥ(var1, var5, var6, this.width, this.height);
        }

        String var8 = var6 < 0 ? this.ㅤࣦࣨࣻ : (MonitorHudClient.ㅤࣦࣵࣥ(var5, var6) ? ㅤ࣮࣭ࣺ : ㅤࣺ࣬ࣾ).getString();
        UIText.drawLeft(var1, var8, (this.width - UIText.width(var8)) / 2, this.height - 52, var6 < 0 ? UITheme.TEXT_SECONDARY : UITheme.SELECTION_COLOR);
        super.render(var1, var2, var3, var4);
    }

    public boolean mouseClicked(double var1, double var3, int var5) {
        HudBoard.Entry var6;
        HudPanelClient var7 = (var6 = MonitorHudClient.ㅤࣦࣵࣥ(var1, var3, this.width, this.height)) == null ? null : MonitorHudClient.ㅤࣦࣵࣥ(var6);
        this.ㅤࣦࣵࣥ(var7);
        if (var7 != null) {
            MonitorHudClient.ㅤࣦࣵࣥ(var6, this.width, this.height, this.ㅤࣹࣳࣷ);
            if (var7.ㅤࣦࣵࣥ(this.ㅤࣹࣳࣷ, var1, var3, var5)) {
                this.ㅤࣱࣳࣥ = var7;
            }

            return true;
        } else {
            int var10000 = var5 == 0 && var6 != null ? MonitorHudClient.ㅤࣺ࣬ࣾ(var6, var1, var3, this.width, this.height) : -1;
            int var8 = var10000;
            if (var10000 >= 0) {
                MonitorHudClient.ㅤࣺ࣬ࣾ(var6, var8);
                Minecraft.getInstance().getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, 1.0F));
                return true;
            } else if (var5 == 0 && var6 != null && MonitorHudClient.ㅤࣦࣵࣥ(var6, var1, var3, this.width, this.height)) {
                MonitorHudClient.ㅤࣦࣵࣥ(var6, var1, var3, this.width, this.height, false);
                this.ㅤ࣯ࣴ࣪ = MonitorHudClient.ㅤࣦࣨࣻ(var6) ? var6.card().id() : -1;
                this.ㅤࣲ࣯ࣣ = System.currentTimeMillis();
                return true;
            } else {
                return super.mouseClicked(var1, var3, var5);
            }
        }
    }

    public boolean mouseDragged(double var1, double var3, int var5, double var6, double var8) {
        if (this.ㅤࣱࣳࣥ != null) {
            return this.ㅤࣱࣳࣥ.ㅤࣦࣵࣥ(this.ㅤࣹࣳࣷ, var1, var3, var5, var6, var8);
        }

        if (this.ㅤ࣯ࣴ࣪ >= 0 && var5 == 0) {
            long var10;
            if ((var10 = System.currentTimeMillis()) - this.ㅤࣲ࣯ࣣ < 50L) {
                return true;
            } else {
                HudBoard.Entry var12;
                if ((var12 = ㅤࣦࣵࣥ(this.ㅤ࣯ࣴ࣪)) == null) {
                    this.ㅤ࣯ࣴ࣪ = -1;
                    return true;
                } else {
                    this.ㅤࣲ࣯ࣣ = var10;
                    MonitorHudClient.ㅤࣦࣵࣥ(var12, var1, var3, this.width, this.height, true);
                    return true;
                }
            }
        } else {
            return super.mouseDragged(var1, var3, var5, var6, var8);
        }
    }

    public boolean mouseReleased(double var1, double var3, int var5) {
        if (this.ㅤࣱࣳࣥ != null) {
            HudPanelClient var7 = this.ㅤࣱࣳࣥ;
            this.ㅤࣱࣳࣥ = null;
            return var7.ㅤࣺ࣬ࣾ(this.ㅤࣹࣳࣷ, var1, var3, var5);
        }

        if (var5 == 0 && this.ㅤ࣯ࣴ࣪ >= 0) {
            HudBoard.Entry var6;
            if ((var6 = ㅤࣦࣵࣥ(this.ㅤ࣯ࣴ࣪)) != null) {
                MonitorHudClient.ㅤࣦࣵࣥ(var6, var1, var3, this.width, this.height, true);
            }

            this.ㅤ࣯ࣴ࣪ = -1;
            return true;
        } else {
            return super.mouseReleased(var1, var3, var5);
        }
    }

    public boolean mouseScrolled(double var1, double var3, double var5) {
        HudBoard.Entry var7;
        HudPanelClient var8;
        return (var8 = (var7 = MonitorHudClient.ㅤࣦࣵࣥ(var1, var3, this.width, this.height)) == null ? null : MonitorHudClient.ㅤࣦࣵࣥ(var7)) != null
            ? var8.ㅤࣦࣵࣥ(MonitorHudClient.ㅤࣦࣵࣥ(var7, this.width, this.height, new Rect2i(0, 0, 0, 0)), var1, var3, var5)
            : super.mouseScrolled(var1, var3, var5);
    }

    private void ㅤࣦࣵࣥ(@Nullable HudPanelClient var1) {
        if (this.ㅤࣥࣼࣷ != var1) {
            if (this.ㅤࣥࣼࣷ != null) {
                this.ㅤࣥࣼࣷ.ㅤࣦࣵࣥ(false);
            }

            this.ㅤࣥࣼࣷ = var1;
            if (var1 != null) {
                var1.ㅤࣦࣵࣥ(true);
            }
        }
    }

    @Nullable
    private static HudBoard.Entry ㅤࣦࣵࣥ(int var0) {
        return MonitorHudClient.board().ㅤࣦࣵࣥ(var0);
    }

    public void removed() {
        MonitorHudClient.ㅤࣺ࣬ࣾ(-1);
        this.ㅤࣦࣵࣥ(null);
        super.removed();
    }
}
