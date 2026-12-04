package com.gtolib;

import com.gregtechceu.gtceu.uipro.UIElement;
import com.gregtechceu.gtceu.uipro.render.UIText;
import com.gtocore.common.quest.hot.QuestKinds.Choice;
import com.gtolib.api.quest.QuestIcon;
import com.gtolib.api.quest.QuestScreenLang;
import com.gtolib.quest.client.book.QuestBookStyle;
import com.gtolib.quest.client.book.QuestIconRenderer;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.function.Consumer;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.network.chat.Component;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.Nullable;

@OnlyIn(Dist.CLIENT)
final class ㅤ࣮ࣽ࣫ extends ㅤࣱࣾ࣪ implements ㅤࣲ࣫ࣷ {
    private static final int ㅤ࣭ࣩࣶ = 18;
    private static final int ㅤࣹࣦ࣪ = 16;
    private static final int ㅤࣲࣶࣥ = 14;
    private static final int ㅤࣩࣴࣻ = 300;
    private static final int ㅤ࣮ࣽࣨ = 12;
    private static final int ㅤࣹ࣪ࣵ = 45;
    private final UIElement ㅤ࣫ࣼࣴ;
    private final List<Choice> ㅤࣱࣾࣧ;
    private final String[] ㅤࣰࣶࣷ;
    private final boolean[] ㅤࣩ࣭ࣨ;
    private final QuestIcon[] ㅤ࣬ࣾࣨ;
    private final FormattedCharSequence[] ㅤࣲ࣮ࣤ;
    private final FormattedCharSequence[] ㅤࣶࣵࣤ;
    private final boolean ㅤࣲࣦࣵ;
    private final Consumer<Choice> ㅤࣶࣾࣷ;
    @Nullable
    private final Consumer<String> ㅤ࣬ࣻࣤ;
    private final Component ㅤࣶࣻࣧ;
    @Nullable
    private final EditBox ㅤࣳࣥࣸ;
    private final IntArrayList ㅤࣺ࣪ࣼ = new IntArrayList();
    private String ㅤࣶࣹࣳ = "";
    private FormattedCharSequence ㅤ࣯࣫ࣼ = FormattedCharSequence.EMPTY;

    ㅤ࣮ࣽ࣫(ㅤࣰࣲ࣫ var1, UIElement var2, Component var3, List<Choice> var4, boolean var5, Consumer<Choice> var6) {
        this(var1, var2, var3, QuestScreenLang.ㅤࣺࣴࣳ.ㅤ࣮࣭ࣺ(), var4, var5, var6, null);
    }

    private ㅤ࣮ࣽ࣫(
        ㅤࣰࣲ࣫ var1, UIElement var2, Component var3, Component var4, List<Choice> var5, boolean var6, Consumer<Choice> var7, @Nullable Consumer<String> var8
    ) {
        super(var1, var3);
        this.ㅤ࣫ࣼࣴ = var2;
        this.ㅤࣱࣾࣧ = var5;
        this.ㅤࣶࣾࣷ = var7;
        this.ㅤ࣬ࣻࣤ = var8;
        this.ㅤࣶࣻࣧ = var4;
        int var9 = var5.size();
        this.ㅤࣰࣶࣷ = new String[var9];
        this.ㅤࣩ࣭ࣨ = new boolean[var9];
        this.ㅤ࣬ࣾࣨ = new QuestIcon[var9];
        this.ㅤࣲ࣮ࣤ = new FormattedCharSequence[var9];
        this.ㅤࣶࣵࣤ = new FormattedCharSequence[var9];
        boolean var10 = false;

        for (int var11 = 0; var11 < var9; var11++) {
            Choice var13 = (Choice)var5.get(var11);
            this.ㅤࣰࣶࣷ[var11] = (var13.label().getString() + "\u0000" + var13.detail()).toLowerCase(Locale.ROOT);
            this.ㅤࣩ࣭ࣨ[var11] = ㅤࣨ࣪ࣾ.ㅤࣦࣵࣥ(this.ㅤࣰࣶࣷ[var11]);
            var10 |= var13.icon() != null;
        }

        this.ㅤࣲࣦࣵ = var10;
        if (var6) {
            this.ㅤࣳࣥࣸ = new EditBox(UIText.font(), 0, 0, 100, 9, Component.empty());
            this.ㅤࣳࣥࣸ.setBordered(false);
            this.ㅤࣳࣥࣸ.setMaxLength(var8 == null ? 64 : 256);
            this.ㅤࣳࣥࣸ.setCanLoseFocus(false);
            this.ㅤࣳࣥࣸ.setFocused(true);
        } else {
            this.ㅤࣳࣥࣸ = null;
        }

        int var12 = var8 != null ? 0 : Math.max(1, Math.min(12, var9));
        this.ㅤࣺ࣬ࣾ(0, 0, 300, this.ㅤࣺ࣬ࣾ(var12 * 18));
        this.ㅤࣦࣨࣻ((var1.ㅤ࣯ࣴ࣪() - this.ㅤࣲ࣯ࣣ) / 2, (var1.ㅤࣱࣳࣥ() - this.ㅤࣲࣦࣻ) / 2);
        this.ㅤࣲࣶࣥ();
    }

    static ㅤ࣮ࣽ࣫ ㅤࣦࣵࣥ(ㅤࣰࣲ࣫ var0, UIElement var1, Component var2, Component var3, Consumer<String> var4) {
        return new ㅤ࣮ࣽ࣫(var0, var1, var2, var3, Collections.emptyList(), true, var0x -> {}, var4);
    }

    @Nullable
    @Override
    public UIElement ㅤࣦࣵࣥ() {
        return this.ㅤ࣫ࣼࣴ;
    }

    @Override
    public boolean ㅤࣺ࣬ࣾ() {
        UIElement var1 = this.ㅤ࣫ࣼࣴ;
        ㅤࣲ࣫ࣷ var2;
        return !(this.ㅤ࣫ࣼࣴ instanceof ㅤࣲ࣫ࣷ) || (var2 = (ㅤࣲ࣫ࣷ)var1).ㅤࣺ࣬ࣾ();
    }

    private void ㅤࣲࣶࣥ() {
        this.ㅤࣶࣹࣳ = this.ㅤࣳࣥࣸ == null ? "" : this.ㅤࣳࣥࣸ.getValue();
        String var1;
        boolean var2 = !ㅤࣨ࣪ࣾ.ㅤࣦࣵࣥ(var1 = this.ㅤࣶࣹࣳ.strip().toLowerCase(Locale.ROOT));
        this.ㅤࣺ࣪ࣼ.clear();

        for (int var3 = 0; var3 < this.ㅤࣰࣶࣷ.length; var3++) {
            if (var1.isEmpty() || ㅤࣨ࣪ࣾ.ㅤࣦࣵࣥ(this.ㅤࣰࣶࣷ[var3], var1, var2 && this.ㅤࣩ࣭ࣨ[var3])) {
                this.ㅤࣺ࣪ࣼ.add(var3);
            }
        }

        this.ㅤࣰࣥࣳ = Math.max(0, this.ㅤࣺ࣪ࣼ.size() * 18 - this.ㅤࣰࣥࣳ());
        this.ㅤ࣭ࣤࣳ = Math.min(this.ㅤ࣭ࣤࣳ, this.ㅤࣰࣥࣳ);
        Object var4 = this.ㅤ࣬ࣻࣤ != null ? this.ㅤࣶࣻࣧ : (this.ㅤࣺ࣪ࣼ.isEmpty() ? QuestScreenLang.ㅤࣰࣩࣴ.ㅤ࣮࣭ࣺ() : QuestScreenLang.ㅤࣲ࣪ࣼ.ㅤࣦࣵࣥ(this.ㅤࣺ࣪ࣼ.size()));
        this.ㅤ࣯࣫ࣼ = ㅤࣵࣽࣼ.ㅤࣦࣵࣥ((Component)var4, this.ㅤࣲ࣯ࣣ - 12);
        this.ㅤࣹࣦ࣪();
    }

    private boolean ㅤࣩࣴࣻ() {
        return !this.ㅤࣺ࣪ࣼ.isEmpty() && !this.ㅤࣶࣹࣳ.isBlank();
    }

    private void ㅤ࣮࣭ࣺ(int var1) {
        ㅤࣵࣽࣼ.ㅤࣦࣵࣥ();
        Choice var2 = this.ㅤࣱࣾࣧ.get(this.ㅤࣺ࣪ࣼ.getInt(var1));
        this.ㅤࣹࣳࣷ.ㅤࣦࣵࣥ(this.ㅤ࣫ࣼࣴ);
        this.ㅤࣶࣾࣷ.accept(var2);
    }

    @Override
    protected int ㅤ࣮࣭ࣺ() {
        return this.ㅤࣳࣥࣸ == null ? 0 : 18;
    }

    @Override
    protected int ㅤࣦࣨࣻ() {
        return this.ㅤࣳࣥࣸ != null && this.ㅤ࣬ࣻࣤ == null ? 14 : 0;
    }

    @Override
    protected int ㅤ࣯ࣴ࣪() {
        return 18;
    }

    @Override
    protected void ㅤࣦࣵࣥ(GuiGraphics var1, QuestBookStyle var2, ㅤࣰ࣭ࣼ var3, int var4, int var5, int var6) {
        if (this.ㅤࣳࣥࣸ != null) {
            Font var9 = UIText.font();
            var6 = var5 + this.ㅤࣲ࣯ࣣ() + 2;
            int var7 = var4 + 2 + 4;
            int var8 = this.ㅤࣲ࣯ࣣ - 12;
            ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var1, var3, var7 + 1, var6 + 1, var8 - 2, 12, true);
            if (!this.ㅤࣳࣥࣸ.getValue().equals(this.ㅤࣶࣹࣳ)) {
                this.ㅤࣲࣶࣥ();
            }

            this.ㅤࣳࣥࣸ.setX(var7 + 3);
            this.ㅤࣳࣥࣸ.setY(UIText.centerY(var6, 14));
            this.ㅤࣳࣥࣸ.setWidth(var8 - 6);
            this.ㅤࣳࣥࣸ.setTextColor(var3.ㅤࣦࣨࣻ());
            if (this.ㅤࣳࣥࣸ.getValue().isEmpty()) {
                var1.drawString(var9, this.ㅤࣶࣻࣧ, var7 + 3, UIText.centerY(var6, 14), var3.ㅤࣱࣳࣥ(), false);
            }

            this.ㅤࣳࣥࣸ.render(var1, 0, 0, 0.0F);
            if (this.ㅤ࣬ࣻࣤ == null && !this.ㅤࣺ࣪ࣼ.isEmpty()) {
                var5 = var5 + this.ㅤࣲࣦࣻ - 6 - 14;
                ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var1, var3, var7, var4 + this.ㅤࣲ࣯ࣣ - 2 - 4, var5);
                var1.drawString(var9, this.ㅤ࣯࣫ࣼ, var7, UIText.centerY(var5 + 2, 12), var3.ㅤ࣯ࣴ࣪(), false);
            }
        }
    }

    @Override
    protected void ㅤࣺ࣬ࣾ(GuiGraphics var1, QuestBookStyle var2, ㅤࣰ࣭ࣼ var3, int var4, int var5, int var6) {
        Font var20 = UIText.font();
        var4 += 2;
        int var7 = this.ㅤ࣭ࣩࣶ() - 2;
        if (this.ㅤ࣬ࣻࣤ == null) {
            if (this.ㅤࣺ࣪ࣼ.isEmpty()) {
                var1.drawString(var20, this.ㅤ࣯࣫ࣼ, var4 + 4, UIText.centerY(var5, 18), var3.ㅤࣱࣳࣥ(), false);
            } else {
                int var8 = var4 + 4 + (this.ㅤࣲࣦࣵ ? 20 : 0);
                int var9 = var4 + var7 - 4 - var8;
                int var10 = this.ㅤ࣭ࣤࣳ / 18;
                int var11 = Math.min(this.ㅤࣺ࣪ࣼ.size() - 1, (this.ㅤ࣭ࣤࣳ + this.ㅤࣰࣥࣳ()) / 18);
                long var14 = this.ㅤࣹࣳࣷ.ㅤࣥࣼࣷ();

                while (var10 <= var11) {
                    int var12 = this.ㅤࣺ࣪ࣼ.getInt(var10);
                    int var13 = var5 + var10 * 18;
                    ㅤࣵࣽࣼ.ㅤ࣮࣭ࣺ(var1, var4, var13, var7, 18, var10 == 0 && this.ㅤࣩࣴࣻ(), var10 == var6);
                    Choice var16;
                    if ((var16 = this.ㅤࣱࣾࣧ.get(var12)).icon() != null) {
                        QuestIcon var17;
                        if ((var17 = this.ㅤ࣬ࣾࣨ[var12]) == null) {
                            this.ㅤ࣬ࣾࣨ[var12] = var17 = (QuestIcon)var16.icon().get();
                        }

                        QuestIconRenderer.ㅤࣦࣵࣥ(var1, var17, var4 + 4, var13 + 1, 16.0F, var14);
                    }

                    FormattedCharSequence var22;
                    if ((var22 = this.ㅤࣶࣵࣤ[var12]) == null) {
                        this.ㅤࣶࣵࣤ[var12] = var22 = ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(Component.literal(var16.detail()), var9 * 45 / 100);
                    }

                    int var18 = var16.detail().isEmpty() ? 0 : var20.width(var22);
                    FormattedCharSequence var19;
                    if ((var19 = this.ㅤࣲ࣮ࣤ[var12]) == null) {
                        this.ㅤࣲ࣮ࣤ[var12] = var19 = ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var16.label(), var9 - (var18 == 0 ? 0 : var18 + 8));
                    }

                    var1.drawString(var20, var19, var8, UIText.centerY(var13, 18), var3.ㅤࣦࣨࣻ(), false);
                    if (var18 > 0) {
                        var1.drawString(var20, var22, var4 + var7 - 4 - var18, UIText.centerY(var13, 18), var3.ㅤ࣯ࣴ࣪(), false);
                    }

                    var10++;
                }
            }
        }
    }

    @Override
    protected int ㅤࣦࣵࣥ(int var1, int var2) {
        var1 = var2 / 18;
        return this.ㅤ࣬ࣻࣤ == null && var2 >= 0 && var1 < this.ㅤࣺ࣪ࣼ.size() ? var1 : -1;
    }

    @Override
    protected void ㅤࣦࣵࣥ(int var1, int var2, int var3, int var4) {
        if (var2 == 0) {
            this.ㅤ࣮࣭ࣺ(var1);
        }
    }

    @Override
    protected ItemStack ㅤࣦࣵࣥ(int var1, List<Component> var2) {
        if (var1 >= 0 && var1 < this.ㅤࣺ࣪ࣼ.size()) {
            Choice var3 = this.ㅤࣱࣾࣧ.get(this.ㅤࣺ࣪ࣼ.getInt(var1));
            var2.add(var3.label());
            if (!var3.detail().isEmpty()) {
                var2.add(Component.literal(var3.detail()).withStyle(ChatFormatting.DARK_GRAY));
            }

            return ItemStack.EMPTY;
        } else {
            return ItemStack.EMPTY;
        }
    }

    public boolean keyPressed(int var1, int var2, int var3) {
        if (var1 == 256) {
            return false;
        }

        if (var1 != 257 && var1 != 335) {
            if (this.ㅤࣳࣥࣸ != null) {
                this.ㅤࣳࣥࣸ.keyPressed(var1, var2, var3);
            }

            return true;
        } else {
            if (this.ㅤ࣬ࣻࣤ != null) {
                String var4;
                if ((var4 = this.ㅤࣳࣥࣸ == null ? "" : this.ㅤࣳࣥࣸ.getValue().strip()).isEmpty()) {
                    return true;
                }

                ㅤࣵࣽࣼ.ㅤࣦࣵࣥ();
                this.ㅤࣹࣳࣷ.ㅤࣦࣵࣥ(this.ㅤ࣫ࣼࣴ);
                this.ㅤ࣬ࣻࣤ.accept(var4);
            } else if (this.ㅤࣩࣴࣻ()) {
                this.ㅤ࣮࣭ࣺ(0);
            }

            return true;
        }
    }

    public boolean charTyped(char var1, int var2) {
        if (this.ㅤࣳࣥࣸ != null) {
            this.ㅤࣳࣥࣸ.charTyped(var1, var2);
        }

        return true;
    }
}
