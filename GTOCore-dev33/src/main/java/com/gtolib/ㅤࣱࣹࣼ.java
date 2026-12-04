package com.gtolib;

import com.gregtechceu.gtceu.uipro.render.StateTexture;
import com.gregtechceu.gtceu.uipro.render.UIClip;
import com.gregtechceu.gtceu.uipro.render.UIDraw;
import com.gregtechceu.gtceu.uipro.render.UIText;
import com.gregtechceu.gtceu.uipro.styletemplate.OreSprites;
import com.gregtechceu.gtceu.uipro.styletemplate.UIStyleManager;
import com.gregtechceu.gtceu.uipro.styletemplate.OreSprites.Bevel;
import com.gregtechceu.gtceu.uipro.styletemplate.OreSprites.Refilled;
import com.gregtechceu.gtceu.uipro.styletemplate.UIStyleManager.ColorScheme;
import com.gregtechceu.gtceu.uipro.styletemplate.UIStyleManager.TexturePack;
import com.lowdragmc.lowdraglib.gui.texture.IGuiTexture;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.Rect2i;
import net.minecraft.locale.Language;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public final class ㅤࣱࣹࣼ {
    public static final int ㅤࣦࣵࣥ = 191;
    private static final ResourceLocation ㅤࣹࣳࣷ = new ResourceLocation("gtceu", "textures/gui/uipro/starfield/ore_styles.png");
    private static final ㅤࣱࣹࣼ[] ㅤࣲ࣯ࣣ = new ㅤࣱࣹࣼ[256];
    private final ColorScheme ㅤࣲࣦࣻ;
    private final TexturePack ㅤ࣭ࣤࣳ;
    private final int ㅤࣰࣥࣳ;
    private final ResourceLocation ㅤ࣭ࣩࣶ;
    private final IGuiTexture ㅤࣹࣦ࣪;
    private final IGuiTexture ㅤࣲࣶࣥ;
    private final IGuiTexture ㅤࣩࣴࣻ;
    private final StateTexture ㅤ࣮ࣽࣨ;
    private final StateTexture ㅤࣹ࣪ࣵ;
    private final StateTexture ㅤ࣫ࣼࣴ;
    private final int ㅤࣱࣾࣧ;
    private final int ㅤࣰࣶࣷ;
    private final int ㅤࣩ࣭ࣨ;
    public final int ㅤࣺ࣬ࣾ;
    public final int ㅤ࣮࣭ࣺ;
    public final int ㅤࣦࣨࣻ;
    public final int ㅤ࣯ࣴ࣪;
    public final int ㅤࣱࣳࣥ;
    public final int ㅤࣥࣼࣷ;

    private ㅤࣱࣹࣼ(ColorScheme var1, TexturePack var2, int var3) {
        this.ㅤࣲࣦࣻ = var1;
        this.ㅤ࣭ࣤࣳ = var2;
        this.ㅤࣰࣥࣳ = var3;
        this.ㅤ࣭ࣩࣶ = var2 == null ? ㅤࣹࣳࣷ : var2.atlas();
        this.ㅤࣺ࣬ࣾ = this.ㅤࣦࣵࣥ("text", -1643265);
        this.ㅤ࣮࣭ࣺ = this.ㅤࣦࣵࣥ("text_secondary", -7431228);
        this.ㅤࣦࣨࣻ = this.ㅤࣦࣵࣥ("selection_color", -8399617);
        this.ㅤ࣯ࣴ࣪ = ㅤࣺ࣬ࣾ(this.ㅤࣦࣵࣥ("divider", -14273442));
        this.ㅤࣱࣳࣥ = this.ㅤࣦࣵࣥ("button_text_disabled", -11116161);
        this.ㅤࣥࣼࣷ = this.ㅤࣦࣵࣥ("status_text_good", -11141291);
        this.ㅤࣰࣶࣷ = ㅤࣺ࣬ࣾ(this.ㅤࣦࣵࣥ("flow_amber_light", -1259922));
        int var4 = this.ㅤࣰࣶࣷ >> 16 & 0xFF;
        int var6 = this.ㅤࣰࣶࣷ >> 8 & 0xFF;
        var3 = this.ㅤࣰࣶࣷ & 0xFF;
        this.ㅤࣩ࣭ࣨ = var4 * 299 + var6 * 587 + var3 * 114 > 140000 ? -14671840 : -1;
        this.ㅤࣱࣾࣧ = ㅤࣺ࣬ࣾ(this.ㅤࣦࣵࣥ("bevel_dark", -16315880));
        this.ㅤࣹࣦ࣪ = new Refilled(OreSprites.BORDER_7.tinted(this.ㅤ࣮࣭ࣺ(-1)), this.ㅤ࣮࣭ࣺ(this.ㅤࣦࣵࣥ("window_fill", -15854544)), 2, 2, 2, 4);
        int var5 = this.ㅤ࣮࣭ࣺ(this.ㅤࣦࣵࣥ("panel_outline", -14273442));
        this.ㅤࣲࣶࣥ = new Bevel(var5, var5, this.ㅤ࣮࣭ࣺ(this.ㅤࣦࣵࣥ("panel_fill", -15459272)));
        this.ㅤࣩࣴࣻ = new Bevel(this.ㅤࣱࣾࣧ, this.ㅤ࣮࣭ࣺ(this.ㅤࣦࣵࣥ("bevel_light", -13351302)), this.ㅤ࣮࣭ࣺ(this.ㅤࣦࣵࣥ("progress_track_fill", -15985879)));
        this.ㅤ࣮ࣽࣨ = StateTexture.builder()
            .add(8, OreSprites.BTN_DISABLED.tinted(this.ㅤ࣮࣭ࣺ(-1)))
            .add(1, OreSprites.BTN_PRESSED.tinted(this.ㅤ࣮࣭ࣺ(-1)))
            .build(OreSprites.BTN_DEFAULT.tinted(this.ㅤ࣮࣭ࣺ(-1)));
        this.ㅤࣹ࣪ࣵ = StateTexture.builder().add(1, OreSprites.BTN_PRESSED_RED.tinted(this.ㅤ࣮࣭ࣺ(-1))).build(OreSprites.BTN_DEFAULT_RED.tinted(this.ㅤ࣮࣭ࣺ(-1)));
        this.ㅤ࣫ࣼࣴ = StateTexture.builder()
            .add(33, OreSprites.SWITCH_ON.tinted(ㅤࣺ࣬ࣾ(-2236963)))
            .add(32, OreSprites.SWITCH_ON.tinted(ㅤࣺ࣬ࣾ(-1)))
            .add(1, OreSprites.SWITCH_OFF.tinted(ㅤࣺ࣬ࣾ(-2236963)))
            .build(OreSprites.SWITCH_OFF.tinted(ㅤࣺ࣬ࣾ(-1)));
    }

    public static ㅤࣱࣹࣼ ㅤࣦࣵࣥ() {
        return ㅤࣦࣵࣥ(204);
    }

    public static ㅤࣱࣹࣼ ㅤࣦࣵࣥ(int var0) {
        ColorScheme var1 = (ColorScheme)UIStyleManager.colorSchemes().get(UIStyleManager.STARFIELD_ID);
        TexturePack var2 = (TexturePack)UIStyleManager.texturePacks().get(UIStyleManager.STARFIELD_ID);
        ㅤࣱࣹࣼ var3;
        if ((var3 = ㅤࣲ࣯ࣣ[var0]) == null || var3.ㅤࣲࣦࣻ != var1 || var3.ㅤ࣭ࣤࣳ != var2 || var3.ㅤࣰࣥࣳ != var0) {
            var3 = new ㅤࣱࣹࣼ(var1, var2, var0);
        }

        ㅤࣲ࣯ࣣ[var0] = var3;
        return var3;
    }

    private int ㅤ࣮࣭ࣺ(int var1) {
        return this.ㅤࣰࣥࣳ << 24 | var1 & 16777215;
    }

    private int ㅤࣦࣵࣥ(String var1, int var2) {
        return this.ㅤࣲࣦࣻ == null ? var2 : this.ㅤࣲࣦࣻ.colors().getOrDefault(var1, var2);
    }

    public static int ㅤࣺ࣬ࣾ(int var0) {
        return -1090519040 | var0 & 16777215;
    }

    public void ㅤࣦࣵࣥ(GuiGraphics var1, Rect2i var2) {
        this.ㅤࣦࣵࣥ(var1, this.ㅤࣹࣦ࣪, var2);
    }

    public void ㅤࣺ࣬ࣾ(GuiGraphics var1, Rect2i var2) {
        if (var2.getWidth() > 0 && var2.getHeight() > 0) {
            int var3 = Math.min(4, Math.min(var2.getWidth(), var2.getHeight()) / 2);

            for (int var4 = 0; var4 < 4; var4++) {
                boolean var5 = (var4 & 1) == 0;
                boolean var6 = (var4 & 2) == 0;
                int var7 = var2.getX() + (var5 ? 1 : var2.getWidth() - 2);
                int var8 = var2.getY() + (var6 ? 1 : var2.getHeight() - 2);
                var1.hLine(var5 ? var7 : var7 - var3, var5 ? var7 + var3 : var7, var8, this.ㅤࣦࣨࣻ);
                var1.vLine(var7, var6 ? var8 : var8 - var3, var6 ? var8 + var3 : var8, this.ㅤࣦࣨࣻ);
            }
        }
    }

    public void ㅤࣦࣵࣥ(GuiGraphics var1, int var2, int var3, int var4, int var5) {
        this.ㅤࣲࣶࣥ.draw(var1, 0, 0, var2, var3, var4, var5);
    }

    public void ㅤࣦࣵࣥ(GuiGraphics var1, Rect2i var2, boolean var3, boolean var4, boolean var5) {
        var3 = !var4 ? 8 : (var3 ? 1 : 0);
        this.ㅤࣦࣵࣥ(var1, (var5 ? this.ㅤࣹ࣪ࣵ : this.ㅤ࣮ࣽࣨ).select(var3), var2);
    }

    public void ㅤࣦࣵࣥ(GuiGraphics var1, Rect2i var2, boolean var3, boolean var4) {
        var3 = (var3 ? 32 : 0) | (var4 ? 1 : 0);
        this.ㅤࣦࣵࣥ(var1, this.ㅤ࣫ࣼࣴ.select(var3), var2);
    }

    public void ㅤࣦࣵࣥ(GuiGraphics var1, Rect2i var2, int var3, int var4, int var5, boolean var6) {
        this.ㅤࣩࣴࣻ.draw(var1, 0, 0, var2.getX(), var2.getY(), var2.getWidth(), var2.getHeight());
        UIDraw.fillRect(var1, var2.getX(), var2.getY() + 1, var3, Math.max(1, var2.getHeight() - 2), ㅤࣺ࣬ࣾ(this.ㅤࣦࣨࣻ));
        UIDraw.bevel(var1, var4, var2.getY() - 2, var5, var2.getHeight() + 4, ㅤࣺ࣬ࣾ(var6 ? this.ㅤࣺ࣬ࣾ : this.ㅤࣦࣨࣻ), this.ㅤࣱࣾࣧ, ㅤࣺ࣬ࣾ(this.ㅤ࣮࣭ࣺ));
    }

    private void ㅤࣦࣵࣥ(GuiGraphics var1, IGuiTexture var2, Rect2i var3) {
        ResourceLocation var4 = OreSprites.TEXTURE;
        OreSprites.setTexture(this.ㅤ࣭ࣩࣶ);
        var2.draw(var1, 0, 0, var3.getX(), var3.getY(), var3.getWidth(), var3.getHeight());
        OreSprites.setTexture(var4);
    }

    public void ㅤࣦࣵࣥ(GuiGraphics var1, int var2, int var3, int var4, float var5, String var6) {
        byte var7 = 12;
        this.ㅤࣩࣴࣻ.draw(var1, 0, 0, var2, var3, var4, var7);
        int var8 = UIDraw.progressFill(var1, var2, var3, var4, var7, 0, var5, this.ㅤࣰࣶࣷ);
        String var9 = Language.getInstance().getOrDefault("gtceu.gui.multiblock.energy");
        int var10 = var5 >= 1.0F ? this.ㅤࣥࣼࣷ : this.ㅤࣺ࣬ࣾ;
        if (var8 <= 0) {
            UIText.drawLabelValue(var1, var2, var3, var4, var7, var9, var6, this.ㅤࣺ࣬ࣾ, var10);
        } else {
            var8 = var2 + 1 + var8;
            UIClip.push(var1, var2, var3, var8 - var2, var7);
            UIText.drawLabelValue(var1, var2, var3, var4, var7, var9, var6, this.ㅤࣩ࣭ࣨ, var5 >= 1.0F ? this.ㅤࣥࣼࣷ : this.ㅤࣩ࣭ࣨ);
            UIClip.pop(var1);
            UIClip.push(var1, var8, var3, var2 + var4 - var8, var7);
            UIText.drawLabelValue(var1, var2, var3, var4, var7, var9, var6, this.ㅤࣺ࣬ࣾ, var10);
            UIClip.pop(var1);
        }
    }
}
