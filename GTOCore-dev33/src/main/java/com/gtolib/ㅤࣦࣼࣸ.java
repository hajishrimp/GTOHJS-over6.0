package com.gtolib;

import com.gregtechceu.gtceu.uipro.UIElement;
import com.gregtechceu.gtceu.uipro.data.RPC;
import com.gregtechceu.gtceu.uipro.data.UICodecs;
import java.util.Arrays;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.Nullable;

final class ㅤࣦࣼࣸ extends UIElement {
    private static final int ㅤࣦࣵࣥ = 168;
    private static final int ㅤࣺ࣬ࣾ = 168;
    private static final int ㅤ࣮࣭ࣺ = -6645094;
    private static final int ㅤࣦࣨࣻ = -8750470;
    private static final int ㅤ࣯ࣴ࣪ = 1627389951;
    private final ㅤࣦࣦ࣪.ㅤࣩࣶࣤ ㅤࣱࣳࣥ;
    private final int ㅤࣥࣼࣷ;
    private final int ㅤࣹࣳࣷ;
    private final int ㅤࣲ࣯ࣣ;
    private final int ㅤࣲࣦࣻ;
    private final RPC<String> ㅤ࣭ࣤࣳ;
    @Nullable
    private char[] ㅤࣰࣥࣳ;
    private String ㅤ࣭ࣩࣶ;
    private String ㅤࣹࣦ࣪;
    private int ㅤࣲࣶࣥ = 15;
    private boolean ㅤࣩࣴࣻ;
    private char ㅤ࣮ࣽࣨ;
    private int ㅤࣹ࣪ࣵ = -1;
    private int ㅤ࣫ࣼࣴ = -1;

    ㅤࣦࣼࣸ(ㅤࣦࣦ࣪.ㅤࣩࣶࣤ var1, int var2, int var3) {
        this.ㅤࣱࣳࣥ = var1;
        this.ㅤࣥࣼࣷ = ㅤࣲࣣ࣫.ㅤࣦࣵࣥ(var2);
        this.ㅤࣹࣳࣷ = ㅤࣲࣣ࣫.ㅤࣦࣵࣥ(var3);
        this.ㅤࣲ࣯ࣣ = Math.max(1, Math.min(168 / this.ㅤࣥࣼࣷ, 168 / this.ㅤࣹࣳࣷ));
        this.ㅤࣲࣦࣻ = (168 - this.ㅤࣥࣼࣷ * this.ㅤࣲ࣯ࣣ) / 2;
        this.ㅤ࣭ࣩࣶ = this.ㅤࣹࣦ࣪ = var1.ㅤࣦࣵࣥ().pixels();
        this.layout(var1x -> var1x.width(168.0F).height(this.ㅤࣹࣳࣷ * this.ㅤࣲ࣯ࣣ));
        this.ㅤ࣭ࣤࣳ = this.addRPC(UICodecs.utf(4104), (var2x, var3x) -> {
            if (ㅤࣲࣣ࣫.ㅤ࣮࣭ࣺ(var3x)) {
                if (var3x.isEmpty() || ㅤࣲࣣ࣫.ㅤࣦࣵࣥ(var3x) == this.ㅤࣥࣼࣷ && ㅤࣲࣣ࣫.ㅤࣺ࣬ࣾ(var3x) == this.ㅤࣹࣳࣷ) {
                    var1.ㅤࣦࣵࣥ(var1xx -> var1xx.ㅤࣦࣨࣻ(var3x));
                }
            }
        }).limit(8);
    }

    int ㅤࣦࣵࣥ() {
        return this.ㅤࣲࣶࣥ;
    }

    void ㅤࣦࣵࣥ(int var1) {
        this.ㅤࣲࣶࣥ = var1;
    }

    void ㅤࣺ࣬ࣾ() {
        Arrays.fill(this.ㅤࣦࣨࣻ(), ㅤࣲࣣ࣫.ㅤࣺ࣬ࣾ(this.ㅤࣲࣶࣥ));
        this.ㅤ࣯ࣴ࣪();
    }

    void ㅤ࣮࣭ࣺ() {
        Arrays.fill(this.ㅤࣦࣨࣻ(), '.');
        this.ㅤ࣯ࣴ࣪();
    }

    private char[] ㅤࣦࣨࣻ() {
        String var1 = this.ㅤࣱࣳࣥ.ㅤࣦࣵࣥ().pixels();
        if (!this.ㅤࣩࣴࣻ && !var1.equals(this.ㅤࣹࣦ࣪)) {
            this.ㅤࣹࣦ࣪ = var1;
            this.ㅤ࣭ࣩࣶ = var1;
            this.ㅤࣰࣥࣳ = null;
        }

        if (this.ㅤࣰࣥࣳ == null) {
            this.ㅤࣰࣥࣳ = ㅤࣲࣣ࣫.ㅤࣦࣵࣥ(this.ㅤ࣭ࣩࣶ, this.ㅤࣥࣼࣷ, this.ㅤࣹࣳࣷ);
        }

        return this.ㅤࣰࣥࣳ;
    }

    private void ㅤ࣯ࣴ࣪() {
        this.ㅤ࣭ࣩࣶ = ㅤࣲࣣ࣫.ㅤࣦࣵࣥ(this.ㅤࣥࣼࣷ, this.ㅤࣹࣳࣷ, this.ㅤࣦࣨࣻ());
        this.ㅤ࣭ࣤࣳ.send(this.ㅤ࣭ࣩࣶ);
    }

    @OnlyIn(Dist.CLIENT)
    private int ㅤࣦࣵࣥ(double var1) {
        return (int)Math.floor((var1 - this.getPositionX() - this.ㅤࣲࣦࣻ) / this.ㅤࣲ࣯ࣣ);
    }

    @OnlyIn(Dist.CLIENT)
    private int ㅤࣺ࣬ࣾ(double var1) {
        return (int)Math.floor((var1 - this.getPositionY()) / this.ㅤࣲ࣯ࣣ);
    }

    @OnlyIn(Dist.CLIENT)
    private void ㅤࣦࣵࣥ(int var1, int var2) {
        char[] var3 = this.ㅤࣦࣨࣻ();
        int var4 = Math.abs(var1 - this.ㅤࣹ࣪ࣵ);
        int var5 = -Math.abs(var2 - this.ㅤ࣫ࣼࣴ);
        int var6 = this.ㅤࣹ࣪ࣵ < var1 ? 1 : -1;
        int var7 = this.ㅤ࣫ࣼࣴ < var2 ? 1 : -1;
        int var8 = var4 + var5;
        int var9 = this.ㅤࣹ࣪ࣵ < 0 ? var1 : this.ㅤࣹ࣪ࣵ;
        int var10 = this.ㅤ࣫ࣼࣴ < 0 ? var2 : this.ㅤ࣫ࣼࣴ;

        while (true) {
            if (var9 >= 0 && var10 >= 0 && var9 < this.ㅤࣥࣼࣷ && var10 < this.ㅤࣹࣳࣷ) {
                var3[var10 * this.ㅤࣥࣼࣷ + var9] = this.ㅤ࣮ࣽࣨ;
            }

            if (var9 == var1 && var10 == var2) {
                this.ㅤࣹ࣪ࣵ = var1;
                this.ㅤ࣫ࣼࣴ = var2;
                return;
            }

            int var11;
            if ((var11 = 2 * var8) >= var5) {
                var8 += var5;
                var9 += var6;
            }

            if (var11 <= var4) {
                var8 += var4;
                var10 += var7;
            }
        }
    }

    @OnlyIn(Dist.CLIENT)
    public boolean mouseClicked(double var1, double var3, int var5) {
        int var6 = this.ㅤࣦࣵࣥ(var1);
        int var7 = this.ㅤࣺ࣬ࣾ(var3);
        if ((var5 == 0 || var5 == 1) && var6 >= 0 && var7 >= 0 && var6 < this.ㅤࣥࣼࣷ && var7 < this.ㅤࣹࣳࣷ) {
            this.ㅤࣦࣨࣻ();
            this.ㅤࣩࣴࣻ = true;
            this.ㅤ࣮ࣽࣨ = var5 == 1 ? '.' : ㅤࣲࣣ࣫.ㅤࣺ࣬ࣾ(this.ㅤࣲࣶࣥ);
            this.ㅤࣹ࣪ࣵ = -1;
            this.ㅤ࣫ࣼࣴ = -1;
            this.ㅤࣦࣵࣥ(var6, var7);
            return true;
        } else {
            return super.mouseClicked(var1, var3, var5);
        }
    }

    @OnlyIn(Dist.CLIENT)
    public boolean mouseDragged(double var1, double var3, int var5, double var6, double var8) {
        if (!this.ㅤࣩࣴࣻ) {
            return super.mouseDragged(var1, var3, var5, var6, var8);
        }

        this.ㅤࣦࣵࣥ(Math.max(-1, Math.min(this.ㅤࣥࣼࣷ, this.ㅤࣦࣵࣥ(var1))), Math.max(-1, Math.min(this.ㅤࣹࣳࣷ, this.ㅤࣺ࣬ࣾ(var3))));
        return true;
    }

    @OnlyIn(Dist.CLIENT)
    public boolean mouseReleased(double var1, double var3, int var5) {
        if (!this.ㅤࣩࣴࣻ) {
            return super.mouseReleased(var1, var3, var5);
        }

        this.ㅤࣩࣴࣻ = false;
        this.ㅤ࣯ࣴ࣪();
        return true;
    }

    @OnlyIn(Dist.CLIENT)
    public void drawInBackground(GuiGraphics var1, int var2, int var3, float var4) {
        super.drawInBackground(var1, var2, var3, var4);
        int var11 = this.getPositionX() + this.ㅤࣲࣦࣻ;
        int var5 = this.getPositionY();
        int var6 = 4 * this.ㅤࣲ࣯ࣣ;

        for (int var7 = 0; var7 << 2 < this.ㅤࣹࣳࣷ; var7++) {
            for (int var8 = 0; var8 << 2 < this.ㅤࣥࣼࣷ; var8++) {
                var1.fill(
                    var11 + var8 * var6, var5 + var7 * var6, var11 + (var8 + 1) * var6, var5 + (var7 + 1) * var6, (var8 + var7) % 2 == 0 ? -6645094 : -8750470
                );
            }
        }

        char[] var14 = this.ㅤࣦࣨࣻ();

        for (int var15 = 0; var15 < this.ㅤࣹࣳࣷ; var15++) {
            var6 = 0;

            while (var6 < this.ㅤࣥࣼࣷ) {
                char var9 = var14[var15 * this.ㅤࣥࣼࣷ + var6];
                int var10 = var6 + 1;

                while (var10 < this.ㅤࣥࣼࣷ && var14[var15 * this.ㅤࣥࣼࣷ + var10] == var9) {
                    var10++;
                }

                if (var9 != '.') {
                    var1.fill(var11 + var6 * this.ㅤࣲ࣯ࣣ, var5 + var15 * this.ㅤࣲ࣯ࣣ, var11 + var10 * this.ㅤࣲ࣯ࣣ, var5 + (var15 + 1) * this.ㅤࣲ࣯ࣣ, ㅤࣲࣣ࣫.ㅤࣺ࣬ࣾ(var9));
                }

                var6 = var10;
            }
        }

        int var16 = this.ㅤࣦࣵࣥ((double)var2);
        var6 = this.ㅤࣺ࣬ࣾ(var3);
        if (this.isMouseOverElement(var2, var3) && var16 >= 0 && var6 >= 0 && var16 < this.ㅤࣥࣼࣷ && var6 < this.ㅤࣹࣳࣷ) {
            var1.fill(var11 + var16 * this.ㅤࣲ࣯ࣣ, var5 + var6 * this.ㅤࣲ࣯ࣣ, var11 + (var16 + 1) * this.ㅤࣲ࣯ࣣ, var5 + (var6 + 1) * this.ㅤࣲ࣯ࣣ, 1627389951);
        }
    }
}
