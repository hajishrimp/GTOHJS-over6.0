package com.gtolib;

import com.gregtechceu.gtceu.uipro.ElementState;
import com.gregtechceu.gtceu.uipro.UIElement;
import com.gregtechceu.gtceu.uipro.data.RPC;
import com.gregtechceu.gtceu.uipro.data.SyncValue;
import com.gregtechceu.gtceu.uipro.data.UICodecs;
import com.gregtechceu.gtceu.uipro.styletemplate.UITheme;
import com.gto.datasynclib.datastream.codec.ByteBufCodecs;
import com.gto.datasynclib.datastream.codec.StreamCodec;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.util.function.Consumer;
import java.util.function.Supplier;
import net.minecraft.SharedConstants;
import net.minecraft.client.KeyboardHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.font.TextFieldHelper;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.network.chat.Style;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.util.Mth;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

public final class ㅤࣵࣳࣧ extends UIElement {
    final int ㅤࣦࣵࣥ;
    private final SyncValue<ㅤࣵࣳࣧ.ㅤࣩࣶࣤ> ㅤࣺ࣬ࣾ;
    final RPC<ㅤࣵࣳࣧ.ㅤࣩࣶࣤ> ㅤ࣮࣭ࣺ;
    private ㅤࣵࣳࣧ.ㅤࣩࣶࣤ ㅤࣦࣨࣻ = new ㅤࣵࣳࣧ.ㅤࣩࣶࣤ(0, "");
    @OnlyIn(Dist.CLIENT)
    private ㅤࣵࣳࣧ.ㅤࣩࣸࣻ ㅤ࣯ࣴ࣪;

    public ㅤࣵࣳࣧ(int var1, int var2, int var3, Supplier<String> var4, Consumer<String> var5) {
        this.ㅤࣦࣵࣥ = var3;
        StreamCodec var6 = StreamCodec.composite(ByteBufCodecs.INT, ㅤࣵࣳࣧ.ㅤࣩࣶࣤ::revision, UICodecs.utf(var3), ㅤࣵࣳࣧ.ㅤࣩࣶࣤ::text, ㅤࣵࣳࣧ.ㅤࣩࣶࣤ::new);
        this.ㅤࣺ࣬ࣾ = this.addSyncValue(SyncValue.of(() -> this.ㅤࣦࣵࣥ(var4), var6, this.ㅤࣦࣨࣻ).onChanged(var1x -> {
            if (this.isRemote()) {
                this.ㅤ࣯ࣴ࣪.ㅤࣦࣵࣥ(var1x);
            }
        }));
        this.ㅤ࣮࣭ࣺ = this.addRPC(var6, (var2x, var3x) -> {
            var5.accept(var3x.text);
            this.ㅤࣦࣨࣻ = var3x;
        }).onRejected(() -> {
            if (this.isRemote()) {
                this.ㅤ࣯ࣴ࣪.ㅤࣹࣳࣷ = false;
                this.ㅤ࣯ࣴ࣪.ㅤࣦࣵࣥ((ㅤࣵࣳࣧ.ㅤࣩࣶࣤ)this.ㅤࣺ࣬ࣾ.getValue());
            }
        });
        this.layout(var2x -> var2x.size(var1, var2));
        if (this.isRemote()) {
            this.ㅤ࣯ࣴ࣪ = new ㅤࣵࣳࣧ.ㅤࣩࣸࣻ();
        }
    }

    private ㅤࣵࣳࣧ.ㅤࣩࣶࣤ ㅤࣦࣵࣥ(Supplier<String> var1) {
        String var2 = (String)var1.get();
        if (!this.ㅤࣦࣨࣻ.text.equals(var2)) {
            this.ㅤࣦࣨࣻ = new ㅤࣵࣳࣧ.ㅤࣩࣶࣤ(this.ㅤࣦࣨࣻ.revision, var2);
        }

        return this.ㅤࣦࣨࣻ;
    }

    @OnlyIn(Dist.CLIENT)
    public boolean mouseClicked(double var1, double var3, int var5) {
        boolean var6 = this.isMouseOverElement(var1, var3) && !ElementState.isDisabled(this);
        this.setFocus(var6);
        if (var6 && var5 == 0) {
            this.ㅤ࣯ࣴ࣪.ㅤࣦࣵࣥ();
            this.ㅤ࣯ࣴ࣪.ㅤ࣮࣭ࣺ.setCursorPos(this.ㅤ࣯ࣴ࣪.ㅤࣦࣵࣥ(var1, var3), Screen.hasShiftDown());
            this.ㅤ࣯ࣴ࣪.ㅤࣦࣨࣻ();
            return true;
        } else {
            return false;
        }
    }

    @OnlyIn(Dist.CLIENT)
    public boolean mouseDragged(double var1, double var3, int var5, double var6, double var8) {
        if (this.ㅤࣦࣵࣥ() && var5 == 0) {
            this.ㅤ࣯ࣴ࣪.ㅤࣦࣵࣥ();
            this.ㅤ࣯ࣴ࣪.ㅤ࣮࣭ࣺ.setCursorPos(this.ㅤ࣯ࣴ࣪.ㅤࣦࣵࣥ(var1, var3), true);
            this.ㅤ࣯ࣴ࣪.ㅤࣦࣨࣻ();
            return true;
        } else {
            return false;
        }
    }

    @OnlyIn(Dist.CLIENT)
    public boolean mouseWheelMove(double var1, double var3, double var5) {
        if (!this.isMouseOverElement(var1, var3)) {
            return false;
        }

        this.ㅤ࣯ࣴ࣪.ㅤࣦࣵࣥ();
        this.ㅤ࣯ࣴ࣪.ㅤࣱࣳࣥ = Mth.clamp(this.ㅤ࣯ࣴ࣪.ㅤࣱࣳࣥ - (int)Math.signum(var5), 0, Math.max(0, this.ㅤ࣯ࣴ࣪.ㅤࣺ࣬ࣾ.size() - this.ㅤ࣯ࣴ࣪.ㅤࣺ࣬ࣾ()));
        return true;
    }

    @OnlyIn(Dist.CLIENT)
    public boolean keyPressed(int var1, int var2, int var3) {
        if (this.ㅤࣦࣵࣥ() && var1 != 256) {
            this.ㅤ࣯ࣴ࣪.ㅤࣦࣵࣥ();
            var2 = this.ㅤ࣯ࣴ࣪.ㅤ࣮࣭ࣺ();
            ㅤࣵࣳࣧ.ㅤ࣯ࣩࣥ var6 = (ㅤࣵࣳࣧ.ㅤ࣯ࣩࣥ)this.ㅤ࣯ࣴ࣪.ㅤࣺ࣬ࣾ.get(var2);
            switch (var1) {
                case 257:
                case 335:
                    this.ㅤ࣯ࣴ࣪.ㅤ࣮࣭ࣺ.insertText("\n");
                    break;
                case 264:
                case 265:
                    var1 = Mth.clamp(var2 + (var1 == 265 ? -1 : 1), 0, this.ㅤ࣯ࣴ࣪.ㅤࣺ࣬ࣾ.size() - 1);
                    this.ㅤ࣯ࣴ࣪.ㅤ࣮࣭ࣺ.setCursorPos(((ㅤࣵࣳࣧ.ㅤ࣯ࣩࣥ)this.ㅤ࣯ࣴ࣪.ㅤࣺ࣬ࣾ.get(var1)).ㅤࣦࣵࣥ(var6.ㅤࣦࣵࣥ(this.ㅤ࣯ࣴ࣪.ㅤ࣮࣭ࣺ.getCursorPos())), Screen.hasShiftDown());
                    break;
                case 268:
                    this.ㅤ࣯ࣴ࣪.ㅤ࣮࣭ࣺ.setCursorPos(Screen.hasControlDown() ? 0 : var6.ㅤࣦࣵࣥ, Screen.hasShiftDown());
                    break;
                case 269:
                    this.ㅤ࣯ࣴ࣪.ㅤ࣮࣭ࣺ.setCursorPos(Screen.hasControlDown() ? this.ㅤ࣯ࣴ࣪.ㅤࣦࣨࣻ.length() : var6.ㅤࣺ࣬ࣾ, Screen.hasShiftDown());
                    break;
                default:
                    this.ㅤ࣯ࣴ࣪.ㅤ࣮࣭ࣺ.keyPressed(var1);
            }

            this.ㅤ࣯ࣴ࣪.ㅤࣦࣨࣻ();
            return true;
        } else {
            return false;
        }
    }

    @OnlyIn(Dist.CLIENT)
    public boolean charTyped(char var1, int var2) {
        if (!this.ㅤࣦࣵࣥ()) {
            return false;
        }

        if (SharedConstants.isAllowedChatCharacter(var1) || var1 == 167) {
            this.ㅤ࣯ࣴ࣪.ㅤ࣮࣭ࣺ.insertText(String.valueOf(var1));
            this.ㅤ࣯ࣴ࣪.ㅤࣦࣨࣻ();
        }

        return true;
    }

    @OnlyIn(Dist.CLIENT)
    private boolean ㅤࣦࣵࣥ() {
        return this.isVisible() && this.isActive() && this.isFocus() && !ElementState.isDisabled(this);
    }

    @OnlyIn(Dist.CLIENT)
    public void drawInBackground(GuiGraphics var1, int var2, int var3, float var4) {
        super.drawInBackground(var1, var2, var3, var4);
        this.ㅤ࣯ࣴ࣪.ㅤࣦࣵࣥ();
        var2 = this.getPositionX();
        var3 = this.getPositionY();
        int var18 = this.getSizeWidth();
        int var5 = this.getSizeHeight();
        UITheme.INSET.draw(var1, this.ㅤࣦࣵࣥ() ? 16 : 0, var2, var3, var18, var5);
        int var6 = var2 + 2;
        int var7 = var3 + 2;
        Font var8 = Minecraft.getInstance().font;
        int var9 = this.ㅤ࣯ࣴ࣪.ㅤ࣮࣭ࣺ.getCursorPos();
        int var10 = this.ㅤ࣯ࣴ࣪.ㅤ࣮࣭ࣺ.getSelectionPos();
        int var11 = Math.min(var9, var10);
        var10 = Math.max(var9, var10);
        int var12 = this.ㅤ࣯ࣴ࣪.ㅤ࣮࣭ࣺ();
        var1.enableScissor(var6, var7, var2 + var18 - 2, var3 + var5 - 2);

        for (int var15 = this.ㅤ࣯ࣴ࣪.ㅤࣱࣳࣥ; var15 < Math.min(this.ㅤ࣯ࣴ࣪.ㅤࣺ࣬ࣾ.size(), this.ㅤ࣯ࣴ࣪.ㅤࣱࣳࣥ + this.ㅤ࣯ࣴ࣪.ㅤࣺ࣬ࣾ()); var15++) {
            ㅤࣵࣳࣧ.ㅤ࣯ࣩࣥ var17 = (ㅤࣵࣳࣧ.ㅤ࣯ࣩࣥ)this.ㅤ࣯ࣴ࣪.ㅤࣺ࣬ࣾ.get(var15);
            var5 = var7 + (var15 - this.ㅤ࣯ࣴ࣪.ㅤࣱࣳࣥ) * 9;
            if (this.ㅤࣦࣵࣥ() && var11 < var10 && var11 <= var17.ㅤࣺ࣬ࣾ && var10 > var17.ㅤࣦࣵࣥ) {
                int var13 = var10 > var17.ㅤࣺ࣬ࣾ ? var18 - 4 : Math.round(var17.ㅤࣦࣵࣥ(var10));
                var1.fill(RenderType.guiTextHighlight(), var6 + Math.round(var17.ㅤࣦࣵࣥ(var11)), var5, var6 + var13, var5 + 9, -16776961);
            }

            var1.drawString(var8, var17.ㅤ࣮࣭ࣺ, var6, var5, UITheme.FIELD_TEXT, false);
            if (this.ㅤࣦࣵࣥ() && var15 == var12 && (System.currentTimeMillis() / 300L & 1L) == 0L) {
                int var21 = var6 + Math.round(var17.ㅤࣦࣵࣥ(var9));
                var1.fill(var21, var5, var21 + 1, var5 + 9, UITheme.FIELD_TEXT);
            }
        }

        var1.disableScissor();
    }

    record ㅤࣩࣶࣤ(int revision, String text) {
        ㅤࣩࣶࣤ(int revision, String text) {
            this.revision = revision;
            this.text = text;
        }
    }

    @OnlyIn(Dist.CLIENT)
    static final class ㅤ࣯ࣩࣥ {
        final int ㅤࣦࣵࣥ;
        final int ㅤࣺ࣬ࣾ;
        final FormattedCharSequence ㅤ࣮࣭ࣺ;
        private final float[] ㅤࣦࣨࣻ;
        private final String ㅤ࣯ࣴ࣪;

        ㅤ࣯ࣩࣥ(int var1, int var2, String var3) {
            this.ㅤࣦࣵࣥ = var1;
            this.ㅤࣺ࣬ࣾ = var2;
            this.ㅤ࣯ࣴ࣪ = var3;
            this.ㅤ࣮࣭ࣺ = FormattedCharSequence.forward(var3.substring(var1, var2), Style.EMPTY);
            this.ㅤࣦࣨࣻ = new float[var2 - var1 + 1];
            int var4 = var1;

            while (var4 < var2) {
                int var5 = var3.codePointAt(var4);
                int var6 = var4 + Character.charCount(var5);
                float var8 = Minecraft.getInstance().font.width(FormattedCharSequence.codepoint(var5, Style.EMPTY));

                for (int var7 = var4 + 1; var7 <= var6; var7++) {
                    this.ㅤࣦࣨࣻ[var7 - var1] = this.ㅤࣦࣨࣻ[var4 - var1] + var8;
                }

                var4 = var6;
            }
        }

        float ㅤࣦࣵࣥ(int var1) {
            return this.ㅤࣦࣨࣻ[Mth.clamp(var1 - this.ㅤࣦࣵࣥ, 0, this.ㅤࣺ࣬ࣾ - this.ㅤࣦࣵࣥ)];
        }

        int ㅤࣦࣵࣥ(float var1) {
            int var2 = this.ㅤࣦࣵࣥ;

            while (var2 < this.ㅤࣺ࣬ࣾ) {
                int var3 = var2 + Character.charCount(this.ㅤ࣯ࣴ࣪.codePointAt(var2));
                if (var1 < (this.ㅤࣦࣵࣥ(var2) + this.ㅤࣦࣵࣥ(var3)) / 2.0F) {
                    return var2;
                }

                var2 = var3;
            }

            return this.ㅤࣺ࣬ࣾ;
        }
    }

    @OnlyIn(Dist.CLIENT)
    final class ㅤࣩࣸࣻ {
        final ObjectArrayList<ㅤࣵࣳࣧ.ㅤ࣯ࣩࣥ> ㅤࣺ࣬ࣾ = new ObjectArrayList(8);
        final TextFieldHelper ㅤ࣮࣭ࣺ;
        String ㅤࣦࣨࣻ = "";
        private int ㅤ࣯ࣴ࣪ = -1;
        int ㅤࣱࣳࣥ;
        private int ㅤࣥࣼࣷ;
        boolean ㅤࣹࣳࣷ;

        ㅤࣩࣸࣻ() {
            KeyboardHandler var2 = Minecraft.getInstance().keyboardHandler;
            this.ㅤ࣮࣭ࣺ = new TextFieldHelper(() -> this.ㅤࣦࣨࣻ, var1x -> {
                this.ㅤࣦࣨࣻ = var1x;
                this.ㅤ࣯ࣴ࣪ = -1;
                this.ㅤࣹࣳࣷ = true;
                ㅤࣵࣳࣧ.this.ㅤ࣮࣭ࣺ.send(new ㅤࣵࣳࣧ.ㅤࣩࣶࣤ(++this.ㅤࣥࣼࣷ, var1x));
            }, () -> this.ㅤࣦࣵࣥ(var2.getClipboard()), var2::setClipboard, var1x -> var1x.length() <= ㅤࣵࣳࣧ.this.ㅤࣦࣵࣥ);
        }

        private String ㅤࣦࣵࣥ(String var1) {
            int var2 = Math.abs(this.ㅤ࣮࣭ࣺ.getSelectionPos() - this.ㅤ࣮࣭ࣺ.getCursorPos());
            var2 = ㅤࣵࣳࣧ.this.ㅤࣦࣵࣥ - this.ㅤࣦࣨࣻ.length() + var2;
            StringBuilder var3 = new StringBuilder(Math.min(var1.length(), var2));

            for (int var4 = 0; var4 < var1.length() && var3.length() < var2; var4++) {
                char var5;
                if (SharedConstants.isAllowedChatCharacter(var5 = var1.charAt(var4)) || var5 == 167 || var5 == '\n') {
                    var3.append(var5);
                }
            }

            return var3.toString();
        }

        void ㅤࣦࣵࣥ(ㅤࣵࣳࣧ.ㅤࣩࣶࣤ var1) {
            if (!this.ㅤࣹࣳࣷ || this.ㅤࣥࣼࣷ == var1.revision) {
                this.ㅤࣹࣳࣷ = false;
                this.ㅤࣥࣼࣷ = var1.revision;
                if (!this.ㅤࣦࣨࣻ.equals(var1.text)) {
                    this.ㅤࣦࣨࣻ = var1.text;
                    this.ㅤ࣯ࣴ࣪ = -1;
                    this.ㅤ࣮࣭ࣺ.setCursorPos(Math.min(this.ㅤ࣮࣭ࣺ.getCursorPos(), this.ㅤࣦࣨࣻ.length()), false);
                }
            }
        }

        void ㅤࣦࣵࣥ() {
            int var1 = Math.max(1, ㅤࣵࣳࣧ.this.getSizeWidth() - 4);
            if (this.ㅤ࣯ࣴ࣪ != var1) {
                this.ㅤ࣯ࣴ࣪ = var1;
                this.ㅤࣺ࣬ࣾ.clear();
                Font var2 = Minecraft.getInstance().font;
                byte var3 = 0;

                while (var3 < this.ㅤࣦࣨࣻ.length()) {
                    int var4;
                    int var5 = (var4 = this.ㅤࣦࣨࣻ.indexOf(10, var3)) < 0 ? this.ㅤࣦࣨࣻ.length() : var4;
                    int var6;
                    if ((var6 = var3 + var2.getSplitter().plainIndexAtWidth(this.ㅤࣦࣨࣻ.substring(var3, var5), var1, Style.EMPTY)) < var5) {
                        if (var6 == var3) {
                            var6 += Character.charCount(this.ㅤࣦࣨࣻ.codePointAt(var3));
                        }

                        int var7;
                        if ((var7 = this.ㅤࣦࣨࣻ.lastIndexOf(32, var6 - 1)) > var3) {
                            var6 = var7 + 1;
                        }
                    }

                    this.ㅤࣺ࣬ࣾ.add(new ㅤࣵࣳࣧ.ㅤ࣯ࣩࣥ(var3, var6, this.ㅤࣦࣨࣻ));
                    var3 = (byte)(var6 == var5 && var4 >= 0 ? var6 + 1 : var6);
                }

                if (this.ㅤࣦࣨࣻ.isEmpty() || this.ㅤࣦࣨࣻ.endsWith("\n")) {
                    this.ㅤࣺ࣬ࣾ.add(new ㅤࣵࣳࣧ.ㅤ࣯ࣩࣥ(this.ㅤࣦࣨࣻ.length(), this.ㅤࣦࣨࣻ.length(), this.ㅤࣦࣨࣻ));
                }

                this.ㅤࣱࣳࣥ = Mth.clamp(this.ㅤࣱࣳࣥ, 0, Math.max(0, this.ㅤࣺ࣬ࣾ.size() - this.ㅤࣺ࣬ࣾ()));
            }
        }

        int ㅤࣺ࣬ࣾ() {
            return Math.max(1, (ㅤࣵࣳࣧ.this.getSizeHeight() - 4) / 9);
        }

        int ㅤ࣮࣭ࣺ() {
            int var1 = this.ㅤ࣮࣭ࣺ.getCursorPos();

            for (int var2 = 0; var2 < this.ㅤࣺ࣬ࣾ.size(); var2++) {
                if (var1 < ((ㅤࣵࣳࣧ.ㅤ࣯ࣩࣥ)this.ㅤࣺ࣬ࣾ.get(var2)).ㅤࣺ࣬ࣾ || var2 + 1 == this.ㅤࣺ࣬ࣾ.size() || ((ㅤࣵࣳࣧ.ㅤ࣯ࣩࣥ)this.ㅤࣺ࣬ࣾ.get(var2 + 1)).ㅤࣦࣵࣥ > var1) {
                    return var2;
                }
            }

            return this.ㅤࣺ࣬ࣾ.size() - 1;
        }

        int ㅤࣦࣵࣥ(double var1, double var3) {
            int var5 = Mth.clamp((int)Math.floor((var3 - ㅤࣵࣳࣧ.this.getPositionY() - 2.0) / 9.0) + this.ㅤࣱࣳࣥ, 0, this.ㅤࣺ࣬ࣾ.size() - 1);
            return ((ㅤࣵࣳࣧ.ㅤ࣯ࣩࣥ)this.ㅤࣺ࣬ࣾ.get(var5)).ㅤࣦࣵࣥ((float)(var1 - ㅤࣵࣳࣧ.this.getPositionX() - 2.0));
        }

        void ㅤࣦࣨࣻ() {
            this.ㅤࣦࣵࣥ();
            int var1;
            if ((var1 = this.ㅤ࣮࣭ࣺ()) < this.ㅤࣱࣳࣥ) {
                this.ㅤࣱࣳࣥ = var1;
            } else {
                if (var1 >= this.ㅤࣱࣳࣥ + this.ㅤࣺ࣬ࣾ()) {
                    this.ㅤࣱࣳࣥ = var1 - this.ㅤࣺ࣬ࣾ() + 1;
                }
            }
        }
    }
}
