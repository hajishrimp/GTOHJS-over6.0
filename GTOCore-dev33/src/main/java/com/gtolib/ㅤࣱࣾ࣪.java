package com.gtolib;

import com.gregtechceu.gtceu.uipro.UIElement;
import com.gregtechceu.gtceu.uipro.render.UIClip;
import com.gregtechceu.gtceu.uipro.render.UIText;
import com.gtolib.api.quest.QuestDetailLang;
import com.gtolib.quest.client.ClientQuestData;
import com.gtolib.quest.client.book.QuestBookStyle;
import dev.vfyjxf.taffy.style.TaffyPosition;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.util.List;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.Nullable;

@OnlyIn(Dist.CLIENT)
abstract class ㅤࣱࣾ࣪ extends UIElement {
    static final int ㅤࣦࣵࣥ = 2;
    static final int ㅤࣺ࣬ࣾ = 4;
    static final int ㅤ࣮࣭ࣺ = 17;
    static final int ㅤࣦࣨࣻ = 6;
    static final int ㅤ࣯ࣴ࣪ = 3;
    static final int ㅤࣱࣳࣥ = -100;
    static final int ㅤࣥࣼࣷ = -1;
    private static final int ㅤ࣭ࣩࣶ = 13;
    private static final int ㅤࣹࣦ࣪ = 5;
    private static final int ㅤࣲࣶࣥ = -2;
    protected final ㅤࣰࣲ࣫ ㅤࣹࣳࣷ;
    @Nullable
    private FormattedCharSequence ㅤࣩࣴࣻ;
    private int ㅤ࣮ࣽࣨ;
    private final ObjectArrayList<Component> ㅤࣹ࣪ࣵ = new ObjectArrayList();
    private int ㅤ࣫ࣼࣴ = -2147483648;
    private int ㅤࣱࣾࣧ;
    private boolean ㅤࣰࣶࣷ;
    private ItemStack ㅤࣩ࣭ࣨ = ItemStack.EMPTY;
    private int ㅤ࣬ࣾࣨ;
    private int ㅤࣲ࣮ࣤ;
    protected int ㅤࣲ࣯ࣣ;
    protected int ㅤࣲࣦࣻ;
    protected int ㅤ࣭ࣤࣳ;
    protected int ㅤࣰࣥࣳ;

    protected ㅤࣱࣾ࣪(ㅤࣰࣲ࣫ var1, @Nullable Component var2) {
        this.ㅤࣹࣳࣷ = var1;
        this.ㅤࣩࣴࣻ = var2 == null ? null : var2.getVisualOrderText();
        this.ㅤ࣮ࣽࣨ = var2 == null ? 0 : UIText.font().width(var2);
        this.setClientSideWidget();
    }

    protected final void ㅤࣦࣵࣥ(Component var1) {
        this.ㅤࣩࣴࣻ = ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var1, Math.max(20, this.ㅤࣲ࣯ࣣ - 42));
        this.ㅤ࣮ࣽࣨ = UIText.font().width(this.ㅤࣩࣴࣻ);
    }

    protected final int ㅤࣹࣳࣷ() {
        return this.ㅤࣩࣴࣻ == null ? 0 : this.ㅤ࣮ࣽࣨ + 38;
    }

    protected int ㅤ࣮࣭ࣺ() {
        return 0;
    }

    protected int ㅤࣦࣨࣻ() {
        return 0;
    }

    protected final int ㅤࣲ࣯ࣣ() {
        return this.ㅤࣩࣴࣻ == null ? 2 : 20;
    }

    protected final int ㅤࣲࣦࣻ() {
        return this.ㅤࣲ࣯ࣣ() + 4 + this.ㅤ࣮࣭ࣺ();
    }

    protected final int ㅤ࣭ࣤࣳ() {
        return this.ㅤࣲࣦࣻ - 6 - this.ㅤࣦࣨࣻ();
    }

    protected final int ㅤࣺ࣬ࣾ(int var1) {
        return this.ㅤࣲࣦࣻ() + var1 + this.ㅤࣦࣨࣻ() + 6;
    }

    protected final int ㅤࣰࣥࣳ() {
        return this.ㅤ࣭ࣤࣳ() - this.ㅤࣲࣦࣻ();
    }

    protected final int ㅤ࣭ࣩࣶ() {
        return this.ㅤࣲ࣯ࣣ - 2 - (this.ㅤࣰࣥࣳ > 0 ? 3 : 0);
    }

    private int ㅤ࣮࣭ࣺ(int var1) {
        return Math.min(Math.max(var1, this.ㅤࣹࣳࣷ() + 4), Math.max(40, this.ㅤࣹࣳࣷ.ㅤ࣯ࣴ࣪() - 10));
    }

    protected final void ㅤࣺ࣬ࣾ(int var1, int var2, int var3, int var4) {
        int var5 = Math.max(30, this.ㅤࣹࣳࣷ.ㅤࣱࣳࣥ() - 10);
        this.ㅤࣲ࣯ࣣ = this.ㅤ࣮࣭ࣺ(var3);
        this.ㅤࣲࣦࣻ = Math.min(var4, var5);
        this.ㅤ࣬ࣾࣨ = Math.max(5, Math.min(var1, this.ㅤࣹࣳࣷ.ㅤ࣯ࣴ࣪() - 5 - this.ㅤࣲ࣯ࣣ));
        this.ㅤࣲ࣮ࣤ = Math.max(5, Math.min(var2, this.ㅤࣹࣳࣷ.ㅤࣱࣳࣥ() - 5 - this.ㅤࣲࣦࣻ));
        this.layout(var1x -> var1x.positionType(TaffyPosition.ABSOLUTE).left(this.ㅤ࣬ࣾࣨ).top(this.ㅤࣲ࣮ࣤ).size(this.ㅤࣲ࣯ࣣ, this.ㅤࣲࣦࣻ));
    }

    protected final void ㅤ࣮࣭ࣺ(int var1, int var2, int var3, int var4) {
        int var10000 = this.ㅤ࣮࣭ࣺ(var3);
        var3 = var10000 + (var10000 & 1);
        this.ㅤࣺ࣬ࣾ(var1 - var3 / 2, var2, var3, var4);
    }

    public final void ㅤࣦࣨࣻ(int var1, int var2) {
        this.ㅤࣺ࣬ࣾ(var1, var2, this.ㅤࣲ࣯ࣣ, this.ㅤࣲࣦࣻ);
    }

    public int ㅤࣥࣼࣷ() {
        return this.ㅤ࣬ࣾࣨ;
    }

    public int ㅤࣱࣳࣥ() {
        return this.ㅤࣲ࣮ࣤ;
    }

    public int b_() {
        return this.ㅤࣲ࣯ࣣ;
    }

    public int c_() {
        return this.ㅤࣲࣦࣻ;
    }

    private int ㅤࣲࣶࣥ() {
        return this.ㅤࣲ࣯ࣣ - 2 - 4 - 13;
    }

    private int ㅤࣩࣴࣻ() {
        return 4;
    }

    public void drawInBackground(GuiGraphics var1, int var2, int var3, float var4) {
        QuestBookStyle var11 = QuestBookStyle.ㅤࣦࣵࣥ();
        ㅤࣰ࣭ࣼ var5 = ㅤࣰ࣭ࣼ.ㅤࣦࣵࣥ();
        int var6 = this.getPositionX();
        int var7 = this.getPositionY();
        var2 = this.ㅤࣦࣵࣥ((double)var2, (double)var3);
        ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var1, var6, var7, this.ㅤࣲ࣯ࣣ, this.ㅤࣲࣦࣻ, this.ㅤࣩࣴࣻ == null ? 0 : 17);
        if (this.ㅤࣩࣴࣻ != null) {
            var1.drawString(UIText.font(), this.ㅤࣩࣴࣻ, var6 + (this.ㅤࣲ࣯ࣣ - this.ㅤ࣮ࣽࣨ) / 2, UIText.centerY(var7 + 2, 17), var5.ㅤࣦࣨࣻ(), false);
            ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var1, var6 + this.ㅤࣲࣶࣥ(), var7 + this.ㅤࣩࣴࣻ(), var2 == -2);
        }

        var3 = var7 + this.ㅤࣲࣦࣻ();
        int var8 = var7 + this.ㅤ࣭ࣤࣳ();
        UIClip.push(var1, var6 + 2, var3, this.ㅤࣲ࣯ࣣ - 4, var8 - var3);
        this.ㅤࣺ࣬ࣾ(var1, var11, var5, var6, var3 - this.ㅤ࣭ࣤࣳ, var2 >= 0 ? var2 : -1);
        UIClip.pop(var1);
        if (this.ㅤࣰࣥࣳ > 0) {
            ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var1, var5, var6 + this.ㅤ࣭ࣩࣶ(), var3, var8 - var3, this.ㅤ࣭ࣤࣳ, this.ㅤࣰࣥࣳ);
        }

        this.ㅤࣦࣵࣥ(var1, var11, var5, var6, var7, var2);
    }

    protected abstract void ㅤࣺ࣬ࣾ(GuiGraphics var1, QuestBookStyle var2, ㅤࣰ࣭ࣼ var3, int var4, int var5, int var6);

    protected void ㅤࣦࣵࣥ(GuiGraphics var1, QuestBookStyle var2, ㅤࣰ࣭ࣼ var3, int var4, int var5, int var6) {
    }

    protected abstract int ㅤࣦࣵࣥ(int var1, int var2);

    protected int ㅤࣺ࣬ࣾ(int var1, int var2) {
        return -1;
    }

    protected abstract void ㅤࣦࣵࣥ(int var1, int var2, int var3, int var4);

    protected void ㅤ࣮࣭ࣺ(int var1, int var2) {
    }

    protected abstract ItemStack ㅤࣦࣵࣥ(int var1, List<Component> var2);

    @Nullable
    protected Object ㅤࣦࣵࣥ(int var1) {
        return null;
    }

    protected int ㅤ࣯ࣴ࣪() {
        return 18;
    }

    protected final void ㅤࣹࣦ࣪() {
        this.ㅤ࣫ࣼࣴ = -2147483648;
    }

    private int ㅤࣦࣵࣥ(double var1, double var3) {
        if (!this.isMouseOverElement(var1, var3)) {
            return -1;
        } else {
            int var5 = (int)Math.floor(var1) - this.getPositionX();
            int var2 = (int)Math.floor(var3) - this.getPositionY();
            if (this.ㅤࣩࣴࣻ != null && ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var5, var2, this.ㅤࣲࣶࣥ(), this.ㅤࣩࣴࣻ(), 13, 13)) {
                return -2;
            } else {
                int var7;
                if ((var7 = this.ㅤࣺ࣬ࣾ(var5, var2)) <= -100) {
                    return var7;
                } else if (var2 < this.ㅤࣲࣦࣻ() || var2 >= this.ㅤ࣭ࣤࣳ()) {
                    return -1;
                } else if (var5 >= 2 && var5 < this.ㅤ࣭ࣩࣶ()) {
                    int var6;
                    return (var6 = this.ㅤࣦࣵࣥ(var5, var2 - this.ㅤࣲࣦࣻ() + this.ㅤ࣭ࣤࣳ)) < 0 ? -1 : var6;
                } else {
                    return -1;
                }
            }
        }
    }

    public void drawInForeground(GuiGraphics var1, int var2, int var3, float var4) {
        if (this.gui != null && this.gui.getModularUIGui() != null) {
            int var5;
            if ((var5 = this.ㅤࣦࣵࣥ((double)var2, (double)var3)) != -1) {
                boolean var6 = Screen.hasShiftDown();
                var3 = ClientQuestData.ㅤ࣮࣭ࣺ();
                if (var5 != this.ㅤ࣫ࣼࣴ || var3 != this.ㅤࣱࣾࣧ || var6 != this.ㅤࣰࣶࣷ) {
                    this.ㅤ࣫ࣼࣴ = var5;
                    this.ㅤࣱࣾࣧ = var3;
                    this.ㅤࣰࣶࣷ = var6;
                    this.ㅤࣹ࣪ࣵ.clear();
                    if (var5 == -2) {
                        this.ㅤࣹ࣪ࣵ.add(QuestDetailLang.ㅤ࣯ࣴ࣪.ㅤ࣮࣭ࣺ());
                        this.ㅤࣩ࣭ࣨ = ItemStack.EMPTY;
                    } else {
                        this.ㅤࣩ࣭ࣨ = this.ㅤࣦࣵࣥ(var5, this.ㅤࣹ࣪ࣵ);
                    }
                }

                if (!this.ㅤࣹ࣪ࣵ.isEmpty()) {
                    this.gui.getModularUIGui().setHoverTooltip(this.ㅤࣹ࣪ࣵ, this.ㅤࣩ࣭ࣨ, null, null);
                }
            }
        }
    }

    public boolean mouseClicked(double var1, double var3, int var5) {
        if (!this.isMouseOverElement(var1, var3)) {
            return false;
        }

        int var6;
        if ((var6 = this.ㅤࣦࣵࣥ(var1, var3)) == -2) {
            if (var5 == 0) {
                ㅤࣵࣽࣼ.ㅤࣦࣵࣥ();
                this.ㅤࣹࣳࣷ.ㅤࣦࣨࣻ();
            }
        } else if (var6 <= -100) {
            this.ㅤ࣮࣭ࣺ(var6, var5);
        } else if (var6 >= 0) {
            this.ㅤࣦࣵࣥ(var6, var5, (int)var1, (int)var3);
        }

        return true;
    }

    public boolean mouseWheelMove(double var1, double var3, double var5) {
        if (!this.isMouseOverElement(var1, var3)) {
            return false;
        }

        if (this.ㅤࣰࣥࣳ > 0) {
            this.ㅤ࣭ࣤࣳ = Math.max(0, Math.min(this.ㅤࣰࣥࣳ, this.ㅤ࣭ࣤࣳ - (int)Math.signum(var5) * this.ㅤ࣯ࣴ࣪()));
            this.ㅤ࣫ࣼࣴ = -2147483648;
        }

        return true;
    }

    @Nullable
    public Object getXEIIngredientOverMouse(double var1, double var3) {
        int var5;
        return (var5 = this.ㅤࣦࣵࣥ(var1, var3)) < 0 ? null : this.ㅤࣦࣵࣥ(var5);
    }
}
