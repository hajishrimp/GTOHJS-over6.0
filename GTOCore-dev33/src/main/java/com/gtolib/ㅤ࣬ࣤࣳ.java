package com.gtolib;

import com.gregtechceu.gtceu.uipro.canvas.CanvasItem;
import com.gregtechceu.gtceu.uipro.canvas.CanvasLayer;
import com.gregtechceu.gtceu.uipro.canvas.CanvasPainter;
import com.gregtechceu.gtceu.uipro.canvas.CanvasRect;
import com.gregtechceu.gtceu.uipro.canvas.ScreenPen;
import com.gregtechceu.gtceu.uipro.render.ImageRef;
import com.gregtechceu.gtceu.uipro.render.UIImage;
import com.gregtechceu.gtceu.uipro.view.PlanarView;
import com.gtolib.api.quest.QuestImage;
import com.gtolib.api.quest.QuestTexture;
import com.gtolib.quest.client.book.QuestBookStyle;
import com.gtolib.quest.client.book.QuestIconRenderer;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectList;
import it.unimi.dsi.fastutil.objects.ObjectLists;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;

@OnlyIn(Dist.CLIENT)
final class ㅤ࣬ࣤࣳ implements CanvasLayer {
    private static final int ㅤࣦࣵࣥ = 64;
    private static final int ㅤࣺ࣬ࣾ = 32;
    private final ㅤࣲࣤ࣪ ㅤ࣮࣭ࣺ;
    private final PlanarView ㅤࣦࣨࣻ;
    private final ScreenPen ㅤ࣯ࣴ࣪ = new ScreenPen();
    private final ㅤࣴࣻࣵ.ㅤࣩࣸࣻ ㅤࣱࣳࣥ = new ㅤࣴࣻࣵ.ㅤࣩࣸࣻ();

    ㅤ࣬ࣤࣳ(ㅤࣲࣤ࣪ var1, PlanarView var2) {
        this.ㅤ࣮࣭ࣺ = var1;
        this.ㅤࣦࣨࣻ = var2;
    }

    @OnlyIn(Dist.CLIENT)
    public void draw(CanvasPainter var1, @Nullable CanvasItem var2) {
        ㅤ࣬ࣤࣳ.ㅤࣩࣸࣻ[] var3 = this.ㅤ࣮࣭ࣺ.ㅤ࣭ࣩࣶ;
        if (this.ㅤ࣮࣭ࣺ.ㅤ࣭ࣩࣶ.length != 0) {
            GuiGraphics var12 = var1.graphics();
            this.ㅤ࣯ࣴ࣪.begin(var12, this.ㅤࣦࣨࣻ);
            this.ㅤ࣮࣭ࣺ.ㅤࣦࣵࣥ(this.ㅤ࣯ࣴ࣪);
            ㅤࣣࣴ࣬ var4 = this.ㅤ࣮࣭ࣺ.ㅤࣺ࣬ࣾ();
            QuestBookStyle var5 = QuestBookStyle.ㅤࣦࣵࣥ();
            Matrix4f var6 = var12.pose().last().pose();
            double var8 = QuestIconRenderer.ㅤࣦࣵࣥ();

            for (int var13 = 0; var13 < var3.length; var13++) {
                if (this.ㅤ࣮࣭ࣺ.ㅤࣰࣥࣳ[var13]) {
                    ㅤ࣬ࣤࣳ.ㅤࣩࣸࣻ var7;
                    (var7 = var3[var13]).ㅤࣦࣵࣥ(var4, var8);
                    if (!var7.ㅤ࣭ࣤࣳ && var7.ㅤࣺ࣬ࣾ(var4)) {
                        QuestImage var10 = var7.ㅤࣺ࣬ࣾ;
                        int var11 = Math.max(0, Math.min(255, var10.ㅤࣲࣦࣻ())) << 24 | var10.ㅤࣲ࣯ࣣ();
                        if (var7.ㅤࣦࣨࣻ != null) {
                            this.ㅤࣱࣳࣥ.ㅤࣦࣵࣥ();
                            var7.ㅤࣦࣵࣥ(var4);
                            UIImage.draw(var12, var7.ㅤࣦࣨࣻ, var7.ㅤࣰࣥࣳ, var7.ㅤ࣭ࣩࣶ, var7.ㅤࣹࣦ࣪, var7.ㅤࣲࣶࣥ, (float)var10.ㅤࣹࣳࣷ(), false, var11);
                        }

                        if (var7 == var2 && var7.ㅤ࣮࣭ࣺ && var10.ㅤࣹࣳࣷ() == 0.0) {
                            this.ㅤࣱࣳࣥ.ㅤࣦࣵࣥ();
                            ㅤࣶࣤ࣫.ㅤࣺ࣬ࣾ(var12, var7.ㅤ࣯ࣴ࣪ - 1, var7.ㅤࣱࣳࣥ - 1, var7.ㅤࣥࣼࣷ + 2, var7.ㅤࣹࣳࣷ + 2, var5.ㅤࣧ࣪ࣴ());
                        }
                    }
                }
            }

            this.ㅤࣱࣳࣥ.ㅤࣦࣵࣥ();
            this.ㅤ࣯ࣴ࣪.end();
        }
    }

    @Nullable
    public CanvasItem pick(float var1, float var2) {
        ㅤ࣬ࣤࣳ.ㅤࣩࣸࣻ[] var3 = this.ㅤ࣮࣭ࣺ.ㅤ࣭ࣩࣶ;

        for (int var4 = this.ㅤ࣮࣭ࣺ.ㅤ࣭ࣩࣶ.length - 1; var4 >= 0; var4--) {
            ㅤ࣬ࣤࣳ.ㅤࣩࣸࣻ var5;
            if ((var5 = var3[var4]).ㅤ࣮࣭ࣺ && !var5.ㅤ࣭ࣤࣳ && this.ㅤ࣮࣭ࣺ.ㅤࣰࣥࣳ[var4] && var5.hitTest(var1, var2)) {
                return var5;
            }
        }

        return null;
    }

    @Nullable
    public CanvasRect bounds() {
        return this.ㅤ࣮࣭ࣺ.ㅤ࣯ࣴ࣪();
    }

    @OnlyIn(Dist.CLIENT)
    static final class ㅤࣩࣸࣻ implements CanvasItem {
        final ㅤࣲࣤ࣪ ㅤࣦࣵࣥ;
        final QuestImage ㅤࣺ࣬ࣾ;
        final boolean ㅤ࣮࣭ࣺ;
        @Nullable
        final ImageRef ㅤࣦࣨࣻ;
        private final float ㅤࣩࣴࣻ;
        private final float ㅤ࣮ࣽࣨ;
        private final float ㅤࣹ࣪ࣵ;
        private final float ㅤ࣫ࣼࣴ;
        private final float ㅤࣱࣾࣧ;
        private final float ㅤࣰࣶࣷ;
        private final CanvasRect ㅤࣩ࣭ࣨ;
        private final CanvasRect ㅤ࣬ࣾࣨ;
        private final double ㅤࣲ࣮ࣤ;
        private final double ㅤࣶࣵࣤ;
        private List<Component> ㅤࣲࣦࣵ = ObjectLists.emptyList();
        private boolean ㅤࣶࣾࣷ;
        int ㅤ࣯ࣴ࣪;
        int ㅤࣱࣳࣥ;
        int ㅤࣥࣼࣷ;
        int ㅤࣹࣳࣷ;
        int ㅤࣲ࣯ࣣ;
        int ㅤࣲࣦࣻ;
        boolean ㅤ࣭ࣤࣳ;
        float ㅤࣰࣥࣳ;
        float ㅤ࣭ࣩࣶ;
        float ㅤࣹࣦ࣪;
        float ㅤࣲࣶࣥ;
        private int ㅤ࣬ࣻࣤ = -1;
        private int ㅤࣶࣻࣧ = -1;

        ㅤࣩࣸࣻ(ㅤࣲࣤ࣪ var1, QuestImage var2) {
            this.ㅤࣦࣵࣥ = var1;
            this.ㅤࣺ࣬ࣾ = var2;
            this.ㅤ࣮࣭ࣺ = var2.ㅤࣩࣴࣻ();
            QuestTexture var11 = var2.ㅤ࣮࣭ࣺ();
            this.ㅤࣦࣨࣻ = var11 != null ? QuestIconRenderer.ㅤࣦࣵࣥ(var11) : null;
            this.ㅤࣩࣴࣻ = (float)(var2.ㅤࣦࣨࣻ() * 28.0);
            this.ㅤ࣮ࣽࣨ = (float)(var2.ㅤ࣯ࣴ࣪() * 28.0);
            this.ㅤࣹ࣪ࣵ = (float)(var2.ㅤࣱࣳࣥ() * 24.0);
            this.ㅤ࣫ࣼࣴ = (float)(var2.ㅤࣥࣼࣷ() * 24.0);
            this.ㅤࣩ࣭ࣨ = CanvasRect.of(this.ㅤࣩࣴࣻ - this.ㅤࣹ࣪ࣵ / 2.0F, this.ㅤ࣮ࣽࣨ - this.ㅤ࣫ࣼࣴ / 2.0F, this.ㅤࣹ࣪ࣵ, this.ㅤ࣫ࣼࣴ);
            double var4 = Math.toRadians(var2.ㅤࣹࣳࣷ());
            this.ㅤࣲ࣮ࣤ = Math.cos(var4);
            this.ㅤࣶࣵࣤ = Math.sin(var4);
            if (var2.ㅤࣹࣳࣷ() != 0.0 && var2.ㅤࣰࣥࣳ()) {
                float var12 = this.ㅤࣹ࣪ࣵ / 2.0F;
                float var3 = this.ㅤ࣫ࣼࣴ / 2.0F;
                this.ㅤࣱࣾࣧ = (float)(this.ㅤࣩ࣭ࣨ.x() + var12 * this.ㅤࣲ࣮ࣤ - var3 * this.ㅤࣶࣵࣤ);
                this.ㅤࣰࣶࣷ = (float)(this.ㅤࣩ࣭ࣨ.y() + var12 * this.ㅤࣶࣵࣤ + var3 * this.ㅤࣲ࣮ࣤ);
            } else {
                this.ㅤࣱࣾࣧ = this.ㅤࣩࣴࣻ;
                this.ㅤࣰࣶࣷ = this.ㅤ࣮ࣽࣨ;
            }

            if (var2.ㅤࣹࣳࣷ() == 0.0) {
                this.ㅤ࣬ࣾࣨ = this.ㅤࣩ࣭ࣨ;
            } else {
                float var13 = var2.ㅤࣰࣥࣳ() ? this.ㅤࣩ࣭ࣨ.x() : this.ㅤࣩࣴࣻ;
                float var15 = var2.ㅤࣰࣥࣳ() ? this.ㅤࣩ࣭ࣨ.y() : this.ㅤ࣮ࣽࣨ;
                float var14 = 3.4028235E38F;
                float var16 = 3.4028235E38F;
                float var5 = -3.4028235E38F;
                float var6 = -3.4028235E38F;

                for (int var7 = 0; var7 < 4; var7++) {
                    float var8 = (var7 & 1) == 0 ? this.ㅤࣩ࣭ࣨ.x() : this.ㅤࣩ࣭ࣨ.right();
                    float var9 = (var7 & 2) == 0 ? this.ㅤࣩ࣭ࣨ.y() : this.ㅤࣩ࣭ࣨ.bottom();
                    var8 -= var13;
                    var9 -= var15;
                    float var10 = (float)(var13 + var8 * this.ㅤࣲ࣮ࣤ - var9 * this.ㅤࣶࣵࣤ);
                    var8 = (float)(var15 + var8 * this.ㅤࣶࣵࣤ + var9 * this.ㅤࣲ࣮ࣤ);
                    var14 = Math.min(var14, var10);
                    var16 = Math.min(var16, var8);
                    var5 = Math.max(var5, var10);
                    var6 = Math.max(var6, var8);
                }

                this.ㅤ࣬ࣾࣨ = CanvasRect.of(var14, var16, var5 - var14, var6 - var16);
            }
        }

        CanvasRect ㅤࣦࣵࣥ() {
            return this.ㅤ࣬ࣾࣨ;
        }

        void ㅤࣦࣵࣥ(ㅤࣣࣴ࣬ var1, double var2) {
            this.ㅤࣥࣼࣷ = Math.max(1, (int)Math.round(this.ㅤࣹ࣪ࣵ * var1.ㅤ࣮࣭ࣺ));
            this.ㅤࣹࣳࣷ = Math.max(1, (int)Math.round(this.ㅤ࣫ࣼࣴ * var1.ㅤ࣮࣭ࣺ));
            this.ㅤࣲ࣯ࣣ = var1.ㅤࣦࣵࣥ(this.ㅤࣱࣾࣧ);
            this.ㅤࣲࣦࣻ = var1.ㅤࣺ࣬ࣾ(this.ㅤࣰࣶࣷ);
            this.ㅤ࣯ࣴ࣪ = this.ㅤࣲ࣯ࣣ - this.ㅤࣥࣼࣷ / 2;
            this.ㅤࣱࣳࣥ = this.ㅤࣲࣦࣻ - this.ㅤࣹࣳࣷ / 2;
            this.ㅤ࣭ࣤࣳ = this.ㅤ࣯ࣴ࣪() && Math.min(this.ㅤࣹ࣪ࣵ * var1.ㅤ࣮࣭ࣺ * var2 / this.ㅤ࣬ࣻࣤ, this.ㅤ࣫ࣼࣴ * var1.ㅤ࣮࣭ࣺ * var2 / this.ㅤࣶࣻࣧ) < 1.0;
        }

        private void ㅤ࣮࣭ࣺ() {
            if (this.ㅤ࣬ࣻࣤ < 0) {
                ImageRef var1 = this.ㅤࣦࣨࣻ;
                if (this.ㅤࣦࣨࣻ != null && UIImage.exists(var1)) {
                    this.ㅤ࣬ࣻࣤ = UIImage.width(var1);
                    this.ㅤࣶࣻࣧ = UIImage.height(var1);
                } else {
                    this.ㅤ࣬ࣻࣤ = 0;
                    this.ㅤࣶࣻࣧ = 0;
                }
            }
        }

        private boolean ㅤࣦࣨࣻ() {
            this.ㅤ࣮࣭ࣺ();
            return this.ㅤ࣬ࣻࣤ > 0 && this.ㅤࣶࣻࣧ > 0 && this.ㅤ࣬ࣻࣤ <= 64 && this.ㅤࣶࣻࣧ <= 64;
        }

        private boolean ㅤ࣯ࣴ࣪() {
            return this.ㅤࣦࣨࣻ != null && this.ㅤࣦࣨࣻ() && this.ㅤ࣬ࣻࣤ <= 32 && this.ㅤࣶࣻࣧ <= 32;
        }

        void ㅤࣦࣵࣥ(ㅤࣣࣴ࣬ var1) {
            int var2 = (int)Math.round(var1.ㅤ࣮࣭ࣺ(this.ㅤࣱࣾࣧ - this.ㅤࣹ࣪ࣵ / 2.0F));
            int var3 = (int)Math.round(var1.ㅤࣦࣨࣻ(this.ㅤࣰࣶࣷ - this.ㅤ࣫ࣼࣴ / 2.0F));
            int var4 = Math.max(var2 + 1, (int)Math.round(var1.ㅤ࣮࣭ࣺ(this.ㅤࣱࣾࣧ + this.ㅤࣹ࣪ࣵ / 2.0F)));
            int var5 = Math.max(var3 + 1, (int)Math.round(var1.ㅤࣦࣨࣻ(this.ㅤࣰࣶࣷ + this.ㅤ࣫ࣼࣴ / 2.0F)));
            this.ㅤࣰࣥࣳ = var1.ㅤࣥࣼࣷ(var2);
            this.ㅤ࣭ࣩࣶ = var1.ㅤࣹࣳࣷ(var3);
            this.ㅤࣹࣦ࣪ = (float)((var4 - var2) / var1.ㅤࣹࣳࣷ);
            this.ㅤࣲࣶࣥ = (float)((var5 - var3) / var1.ㅤࣹࣳࣷ);
        }

        boolean ㅤࣺ࣬ࣾ(ㅤࣣࣴ࣬ var1) {
            int var2 = 0;
            if (this.ㅤࣺ࣬ࣾ.ㅤࣹࣳࣷ() == 0.0) {
                return this.ㅤ࣯ࣴ࣪ + this.ㅤࣥࣼࣷ + var2 > var1.ㅤࣦࣨࣻ
                    && this.ㅤ࣯ࣴ࣪ - var2 < var1.ㅤࣱࣳࣥ
                    && this.ㅤࣱࣳࣥ + this.ㅤࣹࣳࣷ + var2 > var1.ㅤ࣯ࣴ࣪
                    && this.ㅤࣱࣳࣥ - var2 < var1.ㅤࣥࣼࣷ;
            }

            var2 = (int)Math.ceil(Math.hypot(this.ㅤࣥࣼࣷ, this.ㅤࣹࣳࣷ) / 2.0) + 1 + var2;
            return this.ㅤࣲ࣯ࣣ + var2 > var1.ㅤࣦࣨࣻ && this.ㅤࣲ࣯ࣣ - var2 < var1.ㅤࣱࣳࣥ && this.ㅤࣲࣦࣻ + var2 > var1.ㅤ࣯ࣴ࣪ && this.ㅤࣲࣦࣻ - var2 < var1.ㅤࣥࣼࣷ;
        }

        public CanvasRect bounds() {
            return this.ㅤ࣬ࣾࣨ;
        }

        public boolean hitTest(float var1, float var2) {
            if (!this.ㅤ࣬ࣾࣨ.contains(var1, var2)) {
                return false;
            }

            if (this.ㅤࣺ࣬ࣾ.ㅤࣹࣳࣷ() == 0.0) {
                return this.ㅤࣩ࣭ࣨ.contains(var1, var2);
            }

            float var3 = this.ㅤࣺ࣬ࣾ.ㅤࣰࣥࣳ() ? this.ㅤࣩ࣭ࣨ.x() : this.ㅤࣩࣴࣻ;
            float var4 = this.ㅤࣺ࣬ࣾ.ㅤࣰࣥࣳ() ? this.ㅤࣩ࣭ࣨ.y() : this.ㅤ࣮ࣽࣨ;
            var1 -= var3;
            var2 -= var4;
            var3 = (float)(var3 + var1 * this.ㅤࣲ࣮ࣤ + var2 * this.ㅤࣶࣵࣤ);
            var1 = (float)(var4 - var1 * this.ㅤࣶࣵࣤ + var2 * this.ㅤࣲ࣮ࣤ);
            return this.ㅤࣩ࣭ࣨ.contains(var3, var1);
        }

        @OnlyIn(Dist.CLIENT)
        public void drawShape(CanvasPainter var1, boolean var2) {
        }

        public List<Component> tooltip() {
            if (this.ㅤ࣭ࣤࣳ) {
                return ObjectLists.emptyList();
            }

            if (!this.ㅤࣶࣾࣷ) {
                this.ㅤࣶࣾࣷ = true;
                ObjectList var1;
                if (!(var1 = this.ㅤࣺ࣬ࣾ.ㅤ࣭ࣩࣶ()).isEmpty()) {
                    ObjectArrayList var2 = new ObjectArrayList(var1.size());

                    for (int var3 = 0; var3 < var1.size(); var3++) {
                        var2.add((Component)var1.get(var3));
                    }

                    this.ㅤࣲࣦࣵ = var2;
                }
            }

            return this.ㅤࣲࣦࣵ;
        }

        void ㅤࣺ࣬ࣾ() {
            if (!this.ㅤ࣭ࣤࣳ) {
                String var1 = this.ㅤࣺ࣬ࣾ.ㅤࣹࣦ࣪();
                LocalPlayer var2 = Minecraft.getInstance().player;
                if (var1 != null && !var1.isBlank() && var2 != null) {
                    if ((var1 = var1.trim()).startsWith("/")) {
                        var1 = var1.substring(1);
                    }

                    if (!var1.isEmpty()) {
                        var2.connection.sendCommand(var1);
                    }
                }
            }
        }
    }
}
