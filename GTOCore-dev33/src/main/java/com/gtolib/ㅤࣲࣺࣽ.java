package com.gtolib;

import com.gregtechceu.gtceu.uipro.canvas.CanvasItem;
import com.gregtechceu.gtceu.uipro.canvas.CanvasRect;
import com.gregtechceu.gtceu.uipro.canvas.CanvasView;
import com.gtolib.api.quest.Quest;
import com.gtolib.api.quest.QuestBook;
import com.gtolib.api.quest.QuestChapter;
import com.gtolib.api.quest.QuestObject;
import com.gtolib.quest.QuestNetwork;
import com.gtolib.quest.client.book.QuestBookSession;
import java.util.function.IntSupplier;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.Nullable;

@OnlyIn(Dist.CLIENT)
final class ㅤࣲࣺࣽ {
    static final float ㅤࣦࣵࣥ = 0.25F;
    static final float ㅤࣺ࣬ࣾ = 3.0F;
    static final float ㅤ࣮࣭ࣺ = 1.0F;
    static final float ㅤࣦࣨࣻ = 0.45F;
    static final float ㅤ࣯ࣴ࣪ = 24.0F;
    private final ㅤࣺࣷࣻ ㅤࣥࣼࣷ;
    final ㅤࣲࣺࣽ.ㅤࣩࣸࣻ ㅤࣱࣳࣥ;
    @Nullable
    private ㅤࣲࣤ࣪ ㅤࣹࣳࣷ;
    private boolean ㅤࣲ࣯ࣣ;
    private float ㅤࣲࣦࣻ;
    private float ㅤ࣭ࣤࣳ;
    private float ㅤࣰࣥࣳ;
    @Nullable
    private Quest ㅤ࣭ࣩࣶ;

    ㅤࣲࣺࣽ(ㅤࣺࣷࣻ var1, int var2, int var3) {
        this.ㅤࣥࣼࣷ = var1;
        this.ㅤࣱࣳࣥ = new ㅤࣲࣺࣽ.ㅤࣩࣸࣻ(var2, var3, var1::ㅤࣰࣶࣷ, var1.ㅤࣹࣦ࣪());
        this.ㅤࣱࣳࣥ.setFrame(false, 0);
        this.ㅤࣱࣳࣥ.setResizable(false);
        this.ㅤࣱࣳࣥ.setRememberView(false);
        this.ㅤࣱࣳࣥ.setGrid(null);
        this.ㅤࣱࣳࣥ.setScaleRange(0.25F, 3.0F);
        this.ㅤࣱࣳࣥ.setDefaultScale(1.0F);
        this.ㅤࣱࣳࣥ.setMinScaleFits(false);
        this.ㅤࣱࣳࣥ.setLodThresholds(0.0F, 0.0F);
        this.ㅤࣱࣳࣥ.setObstructedLeft(var1::ㅤࣱࣾࣧ);
        this.ㅤࣱࣳࣥ.setInitialView(var1x -> this.ㅤ࣯ࣴ࣪());
        this.ㅤࣱࣳࣥ.setScene(this::ㅤࣦࣵࣥ);
        this.ㅤࣱࣳࣥ.setOnClientItemClick(this::ㅤࣦࣵࣥ);
        this.ㅤࣱࣳࣥ.setOnClientBackgroundClick((var1x, var2x, var3x) -> var1.ㅤࣹࣦ࣪().ㅤࣦࣵࣥ(var1x, var2x, var3x));
    }

    private void ㅤࣦࣵࣥ(CanvasView var1) {
        ㅤࣲࣤ࣪ var2 = this.ㅤࣹࣳࣷ;
        if (this.ㅤࣹࣳࣷ != null) {
            var1.addLayer(new ㅤࣱࣣࣨ(var2, var1))
                .addLayer(new ㅤ࣬ࣤࣳ(var2, var1))
                .addLayer(new ㅤࣩࣴࣨ(var2, var1, this.ㅤࣥࣼࣷ::ㅤࣹ࣪ࣵ))
                .addLayer(new ㅤࣱ࣬ࣻ(var2, var1, this.ㅤࣥࣼࣷ::ㅤࣹ࣪ࣵ))
                .addLayer(this.ㅤࣥࣼࣷ.ㅤࣹࣦ࣪().ㅤࣦࣵࣥ(var2));
        }
    }

    private void ㅤࣦࣵࣥ(CanvasItem var1, int var2, float var3, float var4) {
        if (var1 instanceof ㅤ࣯ࣤࣸ var5) {
            if (var2 == 0) {
                this.ㅤࣥࣼࣷ.ㅤࣺ࣬ࣾ(var5.ㅤ࣫ࣼࣴ);
                return;
            }

            if (var2 == 1) {
                ㅤࣵࣽࣼ.ㅤࣦࣵࣥ();
                QuestNetwork.ㅤ࣮࣭ࣺ(var5.ㅤ࣫ࣼࣴ.ㅤࣲࣵࣴ());
                return;
            }

            if (var2 == 2 && !this.ㅤࣥࣼࣷ.ㅤࣹࣦ࣪().ㅤࣦࣵࣥ(var5)) {
                this.ㅤࣥࣼࣷ.ㅤࣦࣵࣥ(var5);
                return;
            }
        } else if (var1 instanceof ㅤ࣬ࣤࣳ.ㅤࣩࣸࣻ var6 && var2 == 0) {
            var6.ㅤࣺ࣬ࣾ();
        }
    }

    @Nullable
    QuestChapter ㅤࣦࣵࣥ() {
        return this.ㅤࣹࣳࣷ == null ? null : this.ㅤࣹࣳࣷ.ㅤࣦࣵࣥ;
    }

    @Nullable
    ㅤࣲࣤ࣪ ㅤࣺ࣬ࣾ() {
        return this.ㅤࣹࣳࣷ;
    }

    boolean ㅤࣦࣵࣥ(Quest var1) {
        return this.ㅤࣹࣳࣷ != null && this.ㅤࣹࣳࣷ.ㅤࣺ࣬ࣾ(var1);
    }

    void ㅤࣦࣵࣥ(QuestChapter var1, @Nullable Quest var2) {
        if (this.ㅤࣹࣳࣷ != null && this.ㅤࣹࣳࣷ.ㅤࣦࣵࣥ == var1) {
            if (var2 != null) {
                this.ㅤࣦࣵࣥ(var2, true);
            }
        } else {
            this.ㅤ࣮࣭ࣺ();
            this.ㅤࣹࣳࣷ = new ㅤࣲࣤ࣪(this.ㅤࣥࣼࣷ, var1);
            this.ㅤࣹࣳࣷ.ㅤࣦࣵࣥ(true);
            this.ㅤࣱࣳࣥ.rebuildScene();
            QuestBookSession.ㅤࣦࣵࣥ(var1.ㅤࣲࣵࣴ());
            this.ㅤࣥࣼࣷ.ㅤ࣬ࣾࣨ();
            float[] var3 = QuestBookSession.ㅤࣺ࣬ࣾ(var1.ㅤࣲࣵࣴ());
            if (var2 != null) {
                this.ㅤ࣭ࣩࣶ = var2;
                this.ㅤࣦࣵࣥ(0.0F / 0.0F, 0.0F / 0.0F, var3 != null ? var3[2] : 1.0F);
            } else if (var3 != null) {
                this.ㅤࣦࣵࣥ(var3[0], var3[1], var3[2]);
            } else {
                this.ㅤࣦࣵࣥ(0.0F / 0.0F, 0.0F / 0.0F, 1.0F);
            }

            if (this.ㅤࣱࣳࣥ.isViewInitialized()) {
                this.ㅤ࣯ࣴ࣪();
            }
        }
    }

    void ㅤࣦࣵࣥ(@Nullable String var1) {
        boolean var2 = this.ㅤࣱࣳࣥ.isViewInitialized() && this.ㅤࣹࣳࣷ != null;
        float var3 = this.ㅤࣱࣳࣥ.offsetX();
        float var4 = this.ㅤࣱࣳࣥ.offsetY();
        float var5 = this.ㅤࣱࣳࣥ.scale();
        this.ㅤࣹࣳࣷ = null;
        QuestObject var6;
        QuestChapter var7;
        QuestChapter var10000 = var1 != null && (var6 = QuestBook.byKey(var1)) instanceof QuestChapter ? (var7 = (QuestChapter)var6) : null;
        QuestChapter var8 = var10000;
        if (var10000 == null) {
            this.ㅤࣱࣳࣥ.rebuildScene();
            this.ㅤࣥࣼࣷ.ㅤࣦࣵࣥ(0);
        } else {
            this.ㅤࣹࣳࣷ = new ㅤࣲࣤ࣪(this.ㅤࣥࣼࣷ, var8);
            this.ㅤࣹࣳࣷ.ㅤࣦࣵࣥ(true);
            this.ㅤࣱࣳࣥ.rebuildScene();
            QuestBookSession.ㅤࣦࣵࣥ(var8.ㅤࣲࣵࣴ());
            this.ㅤࣥࣼࣷ.ㅤ࣬ࣾࣨ();
            if (var2) {
                this.ㅤࣱࣳࣥ.setView(var3, var4, var5, false);
            } else {
                this.ㅤࣦࣵࣥ(0.0F / 0.0F, 0.0F / 0.0F, 1.0F);
            }
        }
    }

    private void ㅤࣦࣵࣥ(float var1, float var2, float var3) {
        this.ㅤࣲ࣯ࣣ = true;
        this.ㅤࣲࣦࣻ = var1;
        this.ㅤ࣭ࣤࣳ = var2;
        this.ㅤࣰࣥࣳ = var3;
    }

    private void ㅤ࣯ࣴ࣪() {
        if (this.ㅤࣲ࣯ࣣ && this.ㅤࣹࣳࣷ != null) {
            this.ㅤࣲ࣯ࣣ = false;
            Quest var1 = this.ㅤ࣭ࣩࣶ;
            this.ㅤ࣭ࣩࣶ = null;
            ㅤ࣯ࣤࣸ var2;
            if (var1 != null && (var2 = this.ㅤࣹࣳࣷ.ㅤࣦࣵࣥ(var1)) != null) {
                this.ㅤࣦࣵࣥ(var2.ㅤࣩ࣭ࣨ, var2.ㅤ࣬ࣾࣨ, this.ㅤࣰࣥࣳ, false);
            } else if (!Float.isNaN(this.ㅤࣲࣦࣻ)) {
                this.ㅤࣱࣳࣥ.setView(this.ㅤࣲࣦࣻ, this.ㅤ࣭ࣤࣳ, this.ㅤࣰࣥࣳ, false);
            } else {
                this.ㅤ࣮࣭ࣺ(false);
            }
        }
    }

    void ㅤࣦࣵࣥ(boolean var1) {
        if (this.ㅤࣹࣳࣷ != null) {
            CanvasRect var2;
            if ((var2 = this.ㅤࣹࣳࣷ.ㅤࣱࣳࣥ()) == null) {
                this.ㅤࣦࣵࣥ(0.0F, 0.0F, 1.0F, var1);
            } else {
                this.ㅤࣦࣵࣥ(var2, Math.max(0.25F, this.ㅤࣦࣵࣥ(var2)), var2.centerX(), var2.centerY(), var1);
            }
        }
    }

    private void ㅤ࣮࣭ࣺ(boolean var1) {
        if (this.ㅤࣹࣳࣷ != null) {
            CanvasRect var2;
            if ((var2 = this.ㅤࣹࣳࣷ.ㅤࣱࣳࣥ()) == null) {
                this.ㅤࣦࣵࣥ(0.0F, 0.0F, 1.0F, var1);
            } else {
                float var3;
                if ((var3 = this.ㅤࣦࣵࣥ(var2)) >= 0.45F) {
                    this.ㅤࣦࣵࣥ(var2, var3, var2.centerX(), var2.centerY(), var1);
                } else {
                    ㅤ࣯ࣤࣸ var4;
                    if ((var4 = this.ㅤࣹࣳࣷ.ㅤ࣮࣭ࣺ()) != null) {
                        this.ㅤࣦࣵࣥ(var2, 0.45F, var4.ㅤࣩ࣭ࣨ, var4.ㅤ࣬ࣾࣨ, var1);
                    } else {
                        this.ㅤࣦࣵࣥ(var2, 0.45F, var2.centerX(), var2.centerY(), var1);
                    }
                }
            }
        }
    }

    private float ㅤࣦࣵࣥ(CanvasRect var1) {
        float var2 = (this.ㅤࣱࣳࣥ.unobstructedWidth() - 48.0F) / Math.max(1.0F, var1.width());
        float var3 = (this.ㅤࣱࣳࣥ.viewportHeight() - 48.0F) / Math.max(1.0F, var1.height());
        return Math.min(1.0F, Math.min(var2, var3));
    }

    private void ㅤࣦࣵࣥ(CanvasRect var1, float var2, float var3, float var4, boolean var5) {
        var2 = Math.max(0.25F, Math.min(3.0F, var2));
        float var6 = 24.0F / var2;
        var3 = ㅤࣦࣵࣥ(var1.x() - var6, var1.right() + var6, this.ㅤࣱࣳࣥ.unobstructedWidth() / var2, var3);
        float var7 = ㅤࣦࣵࣥ(var1.y() - var6, var1.bottom() + var6, this.ㅤࣱࣳࣥ.viewportHeight() / var2, var4);
        this.ㅤࣦࣵࣥ(var3, var7, var2, var5);
    }

    private static float ㅤࣦࣵࣥ(float var0, float var1, float var2, float var3) {
        if (var1 - var0 <= var2) {
            return (var0 + var1) / 2.0F;
        }

        var2 /= 2.0F;
        return Math.max(var0 + var2, Math.min(var1 - var2, var3));
    }

    void ㅤ࣮࣭ࣺ() {
        if (this.ㅤࣹࣳࣷ != null && this.ㅤࣱࣳࣥ.isViewInitialized()) {
            QuestBookSession.ㅤࣦࣵࣥ(this.ㅤࣹࣳࣷ.ㅤࣦࣵࣥ.ㅤࣲࣵࣴ(), this.ㅤࣱࣳࣥ.offsetX(), this.ㅤࣱࣳࣥ.offsetY(), this.ㅤࣱࣳࣥ.scale());
        }
    }

    void ㅤࣦࣵࣥ(Quest var1, boolean var2) {
        if (this.ㅤࣹࣳࣷ != null) {
            ㅤ࣯ࣤࣸ var3;
            if ((var3 = this.ㅤࣹࣳࣷ.ㅤࣦࣵࣥ(var1)) != null) {
                if (!this.ㅤࣱࣳࣥ.isViewInitialized()) {
                    this.ㅤ࣭ࣩࣶ = var1;
                    this.ㅤࣦࣵࣥ(0.0F / 0.0F, 0.0F / 0.0F, this.ㅤࣱࣳࣥ.scale());
                } else {
                    this.ㅤࣦࣵࣥ(var3.ㅤࣩ࣭ࣨ, var3.ㅤ࣬ࣾࣨ, this.ㅤࣱࣳࣥ.scale(), var2);
                }
            }
        }
    }

    void ㅤࣦࣵࣥ(float var1, boolean var2) {
        if (this.ㅤࣹࣳࣷ != null) {
            CanvasRect var3;
            if ((var3 = this.ㅤࣹࣳࣷ.ㅤࣱࣳࣥ()) == null) {
                this.ㅤࣦࣵࣥ(0.0F, 0.0F, var1, var2);
            } else {
                this.ㅤࣦࣵࣥ(var3.centerX(), var3.centerY(), var1, var2);
            }
        }
    }

    void ㅤࣦࣵࣥ(float var1, float var2, float var3, boolean var4) {
        var3 = Math.max(0.25F, Math.min(3.0F, var3));
        var1 -= (this.ㅤࣱࣳࣥ.unobstructedLeft() + this.ㅤࣱࣳࣥ.unobstructedWidth() / 2.0F) / var3;
        var2 -= this.ㅤࣱࣳࣥ.viewportHeight() / (var3 * 2.0F);
        this.ㅤࣱࣳࣥ.setView(var1, var2, var3, var4);
    }

    void ㅤࣦࣨࣻ() {
        float var1;
        if (!(Math.abs((var1 = this.ㅤࣱࣳࣥ.scale()) - 1.0F) < 1.0E-4F)) {
            this.ㅤࣱࣳࣥ.zoomBy(1.0F / var1, true);
        }
    }

    void ㅤࣦࣵࣥ(int var1) {
        this.ㅤࣱࣳࣥ.zoomStep(var1);
    }

    void ㅤࣺ࣬ࣾ(boolean var1) {
        if (this.ㅤࣹࣳࣷ != null && this.ㅤࣹࣳࣷ.ㅤࣦࣵࣥ(var1)) {
            this.ㅤࣱࣳࣥ.invalidateContentBounds();
        }
    }

    void ㅤࣦࣵࣥ(int var1, int var2) {
        this.ㅤࣱࣳࣥ.setPreferredSize(var1, var2);
    }

    @OnlyIn(Dist.CLIENT)
    static final class ㅤࣩࣸࣻ extends CanvasView {
        private final IntSupplier ㅤࣦࣵࣥ;
        private final ㅤࣶ࣮ࣻ ㅤࣺ࣬ࣾ;
        private boolean ㅤ࣮࣭ࣺ;

        ㅤࣩࣸࣻ(int var1, int var2, IntSupplier var3, ㅤࣶ࣮ࣻ var4) {
            super("gtocore.questbook", var1, var2);
            this.ㅤࣦࣵࣥ = var3;
            this.ㅤࣺ࣬ࣾ = var4;
        }

        protected boolean onViewPress(double var1, double var3, int var5) {
            if (this.ㅤࣺ࣬ࣾ.ㅤࣺ࣬ࣾ() && !this.isOverChild(var1, var3) && this.ㅤࣺ࣬ࣾ.ㅤࣦࣵࣥ(this.itemAt(var1, var3), var5, this.toWorldX(var1), this.toWorldY(var3))) {
                this.ㅤ࣮࣭ࣺ = true;
                this.cancelViewAnimation();
                this.gesture.press(var5, var1, var3, this.offsetX(), this.offsetY());
                return true;
            } else {
                this.ㅤ࣮࣭ࣺ = false;
                return super.onViewPress(var1, var3, var5);
            }
        }

        protected void onViewDrag(double var1, double var3, int var5, double var6, double var8) {
            if (!this.ㅤ࣮࣭ࣺ) {
                super.onViewDrag(var1, var3, var5, var6, var8);
            } else {
                if (this.gesture.drag(var1, var3)) {
                    this.ㅤࣺ࣬ࣾ.ㅤࣦࣵࣥ(this.ㅤࣺ࣬ࣾ.ㅤ࣯ࣴ࣪() ? this.itemAt(var1, var3) : null, this.toWorldX(var1), this.toWorldY(var3));
                }
            }
        }

        protected void onViewRelease(double var1, double var3, int var5, boolean var6) {
            if (!this.ㅤ࣮࣭ࣺ) {
                super.onViewRelease(var1, var3, var5, var6);
            } else {
                this.ㅤ࣮࣭ࣺ = false;
                this.ㅤࣺ࣬ࣾ.ㅤࣦࣵࣥ(var5, var6, this.itemAt(var1, var3), this.toWorldX(var1), this.toWorldY(var3));
            }
        }

        protected int obstructedRight() {
            return Math.max(0, this.ㅤࣦࣵࣥ.getAsInt());
        }

        public boolean hasMinimap() {
            return false;
        }

        public boolean isMinimapAvailable() {
            return false;
        }

        @Nullable
        public Object getXEIIngredientOverMouse(double var1, double var3) {
            return !this.isPointerOver(var1, var3) ? null : super.getXEIIngredientOverMouse(var1, var3);
        }
    }
}
