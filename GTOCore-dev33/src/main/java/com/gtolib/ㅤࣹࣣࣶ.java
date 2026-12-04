package com.gtolib;

import com.gregtechceu.gtceu.uipro.UIElement;
import com.gregtechceu.gtceu.uipro.render.UIClip;
import com.gregtechceu.gtceu.uipro.render.UIText;
import com.gtolib.api.quest.Quest;
import com.gtolib.api.quest.QuestChapter;
import com.gtolib.api.quest.QuestDetailLang;
import com.gtolib.api.quest.QuestLang;
import com.gtolib.api.quest.QuestObject;
import com.gtolib.api.quest.reward.Reward;
import com.gtolib.api.quest.task.Task;
import com.gtolib.quest.QuestNetwork;
import com.gtolib.quest.client.ClientQuestData;
import com.gtolib.quest.client.book.QuestBookStyle;
import com.gtolib.quest.client.book.QuestIconRenderer;
import it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectList;
import java.util.List;
import java.util.UUID;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.Nullable;

@OnlyIn(Dist.CLIENT)
public final class ㅤࣹࣣࣶ extends UIElement {
    private static final int ㅤࣦࣵࣥ = 200;
    private static final int ㅤࣺ࣬ࣾ = 150;
    private static final int ㅤ࣮࣭ࣺ = 500;
    private static final int ㅤࣦࣨࣻ = 2;
    private static final int ㅤ࣯ࣴ࣪ = 4;
    private static final int ㅤࣱࣳࣥ = 3;
    private static final int ㅤࣥࣼࣷ = 10;
    private static final int ㅤࣹࣳࣷ = 16;
    private static final int ㅤࣲ࣯ࣣ = 13;
    private static final int ㅤࣲࣦࣻ = 2;
    private static final int ㅤ࣭ࣤࣳ = 12;
    private static final int ㅤࣰࣥࣳ = 6;
    private static final int ㅤ࣭ࣩࣶ = 14;
    private static final int ㅤࣹࣦ࣪ = 4;
    private static final int ㅤࣲࣶࣥ = 16;
    private static final int ㅤࣩࣴࣻ = 4;
    private static final int ㅤ࣮ࣽࣨ = 8;
    private static final int ㅤࣹ࣪ࣵ = 6;
    private static final int ㅤ࣫ࣼࣴ = 4;
    private static final int ㅤࣱࣾࣧ = 15;
    private static final int ㅤࣰࣶࣷ = 3;
    private static final int ㅤࣩ࣭ࣨ = 10;
    private static final int ㅤ࣬ࣾࣨ = 5;
    private static final long ㅤࣲ࣮ࣤ = 500L;
    private static final int[][] ㅤࣶࣵࣤ = new int[][]{
        {1}, {2}, {3}, {4}, {3, 2}, {3, 3}, {4, 3}, {4, 4}, {3, 3, 3}, {3, 4, 3}, {4, 3, 4}, {4, 4, 4}, {4, 3, 3, 3}, {3, 4, 4, 3}, {4, 4, 4, 3}, {4, 4, 4, 4}
    };
    private static final int[] ㅤࣲࣦࣵ = new int[0];
    private static final int ㅤࣶࣾࣷ = 4;
    private static final int ㅤ࣬ࣻࣤ = -1;
    private static final int ㅤࣶࣻࣧ = 0;
    private static final int ㅤࣳࣥࣸ = 1;
    private static final int ㅤࣺ࣪ࣼ = 2;
    private static final int ㅤࣶࣹࣳ = 3;
    private static final int ㅤ࣯࣫ࣼ = 4;
    private static final int ㅤࣣࣻ࣬ = 5;
    private static final int ㅤࣩࣨࣴ = 6;
    private static final int ㅤ࣮࣮ࣷ = 7;
    private static final int ㅤࣲࣹ࣬ = 8;
    private static final int ㅤࣾࣼࣼ = 9;
    private static final int ㅤ࣮ࣩࣳ = 10;
    private static final int ㅤࣥࣨࣻ = 1000;
    private static final int ㅤ࣯ࣸࣨ = 2000;
    private static final int ㅤࣼࣨࣽ = 3000;
    private static final Int2IntOpenHashMap ㅤࣣࣸࣴ = new Int2IntOpenHashMap();
    private final ㅤࣰࣲ࣫ ㅤࣦࣻࣧ;
    private final Quest ㅤࣲ࣮࣭;
    @Nullable
    private final QuestChapter ㅤࣧࣼࣤ;
    private final ㅤࣱ࣬ࣨ ㅤࣰࣹࣳ;
    private final ObjectArrayList<ㅤࣦ࣮ࣨ> ㅤࣲࣺ࣬;
    private final ObjectArrayList<ㅤࣽࣸࣧ> ㅤࣰࣱࣽ;
    private final ObjectArrayList<ㅤࣦ࣮ࣨ> ㅤ࣪ࣴ࣪ = new ObjectArrayList();
    private final ObjectArrayList<ㅤࣽࣸࣧ> ㅤࣲࣵࣴ = new ObjectArrayList();
    private final ObjectArrayList<FormattedCharSequence> ㅤࣰࣦࣸ = new ObjectArrayList();
    private final IntArrayList ㅤࣣࣾࣤ = new IntArrayList();
    private final ObjectArrayList<Component> ㅤࣶࣶ࣫ = new ObjectArrayList();
    private final ObjectArrayList<QuestObject> ㅤࣴ࣫ࣧ = new ObjectArrayList();
    private FormattedCharSequence ㅤ࣭ࣺࣧ = FormattedCharSequence.EMPTY;
    private FormattedCharSequence ㅤࣱࣲࣼ = FormattedCharSequence.EMPTY;
    private FormattedCharSequence ㅤࣲ࣭࣫ = FormattedCharSequence.EMPTY;
    private FormattedCharSequence ㅤࣹࣴࣼ = FormattedCharSequence.EMPTY;
    private FormattedCharSequence ㅤࣦ࣯࣫ = FormattedCharSequence.EMPTY;
    private FormattedCharSequence ㅤ࣭ࣵࣥ = FormattedCharSequence.EMPTY;
    private FormattedCharSequence ㅤࣴࣽࣽ = FormattedCharSequence.EMPTY;
    private FormattedCharSequence ㅤࣹࣸࣾ = FormattedCharSequence.EMPTY;
    @Nullable
    private Component ㅤ࣭࣫࣫;
    private int ㅤࣹࣷ࣪;
    @Nullable
    private QuestObject ㅤࣲࣦࣨ;
    @Nullable
    private QuestObject ㅤࣺࣦࣦ;
    private boolean ㅤ࣬ࣨࣥ;
    private boolean ㅤ࣮ࣸࣥ;
    private byte ㅤ࣮ࣦࣦ;
    private boolean ㅤࣽࣾࣴ;
    private long ㅤ࣯ࣻࣽ;
    private int ㅤࣩࣹࣴ;
    private int ㅤࣰ࣮ࣷ;
    private int ㅤ࣮ࣶࣹ;
    private int ㅤࣰ࣪࣫;
    private int ㅤࣩࣩࣦ;
    private int ㅤࣲ࣯ࣻ;
    @Nullable
    private String ㅤࣰࣨ࣪;
    private int ㅤࣲࣴࣷ;
    private boolean ㅤ࣫ࣻࣥ;
    private int ㅤࣹࣸࣸ;
    private int ㅤࣩࣷࣤ;
    private int ㅤࣺ࣯ࣤ;
    private int ㅤࣱ࣭ࣻ;
    private int ㅤࣱࣶࣳ;
    private int ㅤࣺࣴࣽ;
    private int ㅤ࣫ࣸࣽ;
    private int ㅤࣵࣽࣴ;
    private int ㅤࣰࣹࣤ;
    private int ㅤࣲ࣮ࣥ;
    private int ㅤࣶ࣬ࣽ;
    private int ㅤࣲࣩࣶ;
    private int ㅤࣹࣼࣵ;
    private boolean ㅤࣻࣵࣷ;
    private boolean ㅤࣧࣥࣷ;
    private int ㅤࣦ࣭ࣸ;
    private int ㅤࣩࣾࣸ;
    private int ㅤࣴࣳࣧ;
    private int ㅤࣺࣹࣵ;
    private int ㅤࣦࣥ࣬;
    private int ㅤࣣࣵࣤ;
    private int ㅤࣶ࣮࣫;
    private int ㅤࣻࣳࣨ;
    private boolean ㅤࣦ࣮ࣸ;
    private int ㅤࣺࣾ࣬;
    private int ㅤ࣮ࣣࣾ;
    private int ㅤ࣭ࣼ࣫;
    private int ㅤ࣭ࣴࣻ;
    private int ㅤࣣࣷ࣬;
    private int ㅤࣣ࣮ࣾ;
    private int ㅤ࣮ࣦࣸ;
    private int ㅤ࣯ࣳࣵ;
    private long ㅤࣦࣩࣷ;
    @Nullable
    private ㅤࣱࣤࣸ ㅤࣩ࣫ࣳ;
    private int ㅤࣩࣧࣨ = -1;
    private int ㅤࣣࣥࣷ = -1;
    private int ㅤࣣࣩࣸ = -1;
    private int ㅤࣰࣦ࣪ = -1;
    @Nullable
    private ㅤࣰ࣭ࣼ ㅤ࣯࣮ࣼ;
    private int ㅤࣥࣽࣧ = -1;
    private int ㅤࣹࣹ࣬;
    private boolean ㅤࣹࣴࣽ;
    private ItemStack ㅤࣶࣽࣽ = ItemStack.EMPTY;

    public static void ㅤࣦࣵࣥ() {
        ㅤࣣࣸࣴ.clear();
    }

    public ㅤࣹࣣࣶ(ㅤࣰࣲ࣫ var1, Quest var2) {
        this(var1, var2, null);
    }

    public ㅤࣹࣣࣶ(ㅤࣰࣲ࣫ var1, Quest var2, @Nullable QuestChapter var3) {
        this.ㅤࣦࣻࣧ = var1;
        this.ㅤࣲ࣮࣭ = var2;
        this.ㅤࣧࣼࣤ = var3;
        this.ㅤࣰࣹࣳ = new ㅤࣱ࣬ࣨ(var1, var2);
        this.setClientSideWidget();
        ObjectList var4 = var2.ㅤࣩ࣭ࣨ();
        this.ㅤࣲࣺ࣬ = new ObjectArrayList(var4.size());

        for (int var6 = 0; var6 < var4.size(); var6++) {
            this.ㅤࣲࣺ࣬.add(new ㅤࣦ࣮ࣨ((Task)var4.get(var6)));
        }

        ObjectList var7 = var2.ㅤ࣬ࣾࣨ();
        this.ㅤࣰࣱࣽ = new ObjectArrayList(var7.size());

        for (int var5 = 0; var5 < var7.size(); var5++) {
            this.ㅤࣰࣱࣽ.add(new ㅤࣽࣸࣧ((Reward)var7.get(var5)));
        }

        this.ㅤ࣮ࣣࣾ = ㅤࣣࣸࣴ.get(var2.ㅤࣲࣵࣴ());
        this.ㅤࣱࣳࣥ();
    }

    public Quest ㅤࣺ࣬ࣾ() {
        return this.ㅤࣲ࣮࣭;
    }

    public int ㅤ࣮࣭ࣺ() {
        return this.ㅤࣹࣸࣸ;
    }

    public int ㅤࣦࣨࣻ() {
        return this.ㅤࣩࣷࣤ;
    }

    private void ㅤ࣯ࣴ࣪() {
        ㅤࣱࣤࣸ var1;
        if ((var1 = this.ㅤࣦࣻࣧ.ㅤࣦࣵࣥ()) != this.ㅤࣩ࣫ࣳ
            || var1.ㅤࣲࣦࣻ() != this.ㅤࣩࣧࣨ
            || UIText.generation() != this.ㅤࣣࣥࣷ
            || this.ㅤࣦࣻࣧ.ㅤ࣯ࣴ࣪() != this.ㅤࣣࣩࣸ
            || this.ㅤࣦࣻࣧ.ㅤࣱࣳࣥ() != this.ㅤࣰࣦ࣪
            || ㅤࣰ࣭ࣼ.ㅤࣦࣵࣥ() != this.ㅤ࣯࣮ࣼ
            || this.ㅤࣽࣾࣴ && this.ㅤࣦࣻࣧ.ㅤࣥࣼࣷ() / 1000L != this.ㅤ࣯ࣻࣽ) {
            this.ㅤࣱࣳࣥ();
        }
    }

    private void ㅤࣱࣳࣥ() {
        Font var1 = UIText.font();
        ㅤࣱࣤࣸ var2 = this.ㅤࣦࣻࣧ.ㅤࣦࣵࣥ();
        UUID var3 = this.ㅤࣦࣻࣧ.ㅤࣺ࣬ࣾ();
        long var4 = this.ㅤࣦࣻࣧ.ㅤࣥࣼࣷ();
        this.ㅤࣩ࣫ࣳ = var2;
        this.ㅤࣩࣧࣨ = var2.ㅤࣲࣦࣻ();
        this.ㅤࣣࣥࣷ = UIText.generation();
        this.ㅤࣣࣩࣸ = this.ㅤࣦࣻࣧ.ㅤ࣯ࣴ࣪();
        this.ㅤࣰࣦ࣪ = this.ㅤࣦࣻࣧ.ㅤࣱࣳࣥ();
        this.ㅤ࣯࣮ࣼ = ㅤࣰ࣭ࣼ.ㅤࣦࣵࣥ();
        this.ㅤࣥࣽࣧ = -1;
        this.ㅤ࣮ࣦࣦ = ㅤࣺࣸࣳ.ㅤࣦࣵࣥ(var2, this.ㅤࣲ࣮࣭, var4);
        this.ㅤࣽࣾࣴ = ㅤࣺࣸࣳ.ㅤࣺ࣬ࣾ(var2, this.ㅤࣲ࣮࣭, var4);
        this.ㅤ࣯ࣻࣽ = var4 / 1000L;
        MutableComponent var6 = null;
        Component var7 = null;
        this.ㅤࣴ࣫ࣧ.clear();
        this.ㅤࣹࣷ࣪ = 0;
        if (ㅤࣱࣳࣴ.ㅤࣦࣵࣥ(var2, var3, this.ㅤࣲ࣮࣭, this.ㅤ࣮ࣦࣦ)) {
            var6 = QuestDetailLang.ㅤࣥࣨࣻ.ㅤ࣮࣭ࣺ().copy().append(QuestDetailLang.ㅤ࣬ࣻࣤ.ㅤ࣮࣭ࣺ());
            var7 = QuestDetailLang.ㅤ࣮ࣩࣳ.ㅤ࣮࣭ࣺ();
        } else if (ㅤࣱࣳࣴ.ㅤࣦࣵࣥ(var2, this.ㅤࣲ࣮࣭, var4, this.ㅤ࣮ࣦࣦ)) {
            this.ㅤࣹࣷ࣪ = ㅤࣱࣳࣴ.ㅤࣦࣵࣥ(var2, this.ㅤࣲ࣮࣭, this.ㅤࣴ࣫ࣧ);
            if (this.ㅤࣹࣷ࣪ > 0) {
                var6 = ㅤࣱࣳࣴ.ㅤࣦࣵࣥ(this.ㅤࣹࣷ࣪, this.ㅤࣴ࣫ࣧ, ㅤࣰ࣭ࣼ.ㅤࣦࣵࣥ());
            }
        }

        this.ㅤ࣮ࣸࣥ = var2.ㅤࣺ࣬ࣾ() || this.ㅤ࣮ࣦࣦ == 3;
        this.ㅤ࣬ࣨࣥ = !this.ㅤࣲ࣮࣭.ㅤࣶࣾࣷ().isEmpty() && !this.ㅤࣲ࣮࣭.ㅤࣰࣹࣳ() && !ㅤࣱࣱ࣬.ㅤࣺ࣬ࣾ(var2, this.ㅤࣲ࣮࣭);
        this.ㅤࣲࣦࣨ = ㅤࣦࣵࣥ(var2, this.ㅤࣲ࣮࣭.ㅤࣶࣾࣷ());
        this.ㅤࣺࣦࣦ = ㅤࣦࣵࣥ(var2, this.ㅤࣲ࣮࣭.ㅤ࣬ࣻࣤ());
        if (var6 == null) {
            var6 = ㅤࣺࣸࣳ.ㅤࣦࣵࣥ(var2, var3, this.ㅤࣲ࣮࣭, var4, this.ㅤ࣮ࣦࣦ);
        }

        boolean var8 = this.ㅤࣹࣷ࣪ > 0;
        int var9 = var7 == null ? 0 : var1.width(var7);
        MutableComponent var10 = ㅤࣺࣸࣳ.ㅤࣦࣵࣥ(var2, this.ㅤࣲ࣮࣭);
        this.ㅤࣴࣽࣽ = var10 == null ? FormattedCharSequence.EMPTY : var10.getVisualOrderText();
        int var34 = var10 == null ? 0 : var1.width(var10);
        int var11 = var1.width(var6) + var9;
        this.ㅤ࣪ࣴ࣪.clear();
        int var12 = 0;

        for (int var13 = 0; var13 < this.ㅤࣲࣺ࣬.size(); var13++) {
            ㅤࣦ࣮ࣨ var14 = (ㅤࣦ࣮ࣨ)this.ㅤࣲࣺ࣬.get(var13);
            this.ㅤ࣪ࣴ࣪.add(var14);
            var14.ㅤࣦࣵࣥ(var2);
            var12 = Math.max(var12, var14.ㅤࣺ࣬ࣾ());
            if (this.ㅤࣲ࣮࣭.ㅤࣰࣱࣽ() && !var2.ㅤࣺ࣬ࣾ(var14.ㅤ࣮࣭ࣺ)) {
                break;
            }
        }

        int var45 = Math.max(20, var12 + 3);
        this.ㅤࣲࣵࣴ.clear();
        int var46 = 0;
        this.ㅤࣦ࣭ࣸ = 0;
        this.ㅤࣩࣾࣸ = 0;

        for (int var38 = 0; var38 < this.ㅤࣰࣱࣽ.size(); var38++) {
            ㅤࣽࣸࣧ var15;
            if (ㅤࣱࣱ࣬.ㅤࣦࣵࣥ((var15 = (ㅤࣽࣸࣧ)this.ㅤࣰࣱࣽ.get(var38)).ㅤࣺ࣬ࣾ) && ㅤࣱࣱ࣬.ㅤࣦࣵࣥ(var2, var15.ㅤࣺ࣬ࣾ) && !ㅤࣱࣱ࣬.ㅤࣺ࣬ࣾ(var2, var15.ㅤࣺ࣬ࣾ)) {
                this.ㅤࣲࣵࣴ.add(var15);
                boolean var16 = ㅤࣱࣱ࣬.ㅤࣦࣵࣥ(var2, var3, var15.ㅤࣺ࣬ࣾ);
                if (var15.ㅤࣺ࣬ࣾ()) {
                    if (var16) {
                        this.ㅤࣩࣾࣸ++;
                    }
                } else {
                    var46 = 1;
                    if (var16) {
                        this.ㅤࣦ࣭ࣸ++;
                    }
                }
            }
        }

        this.ㅤࣻࣵࣷ = var46 && var2.ㅤࣺ࣬ࣾ((QuestObject)this.ㅤࣲ࣮࣭);
        this.ㅤࣧࣥࣷ = this.ㅤࣦ࣭ࣸ > 0;
        Component var39 = (!this.ㅤࣧࣥࣷ && this.ㅤࣦࣵࣥ(var2, var3) ? QuestDetailLang.ㅤࣩࣨࣴ : QuestDetailLang.ㅤࣣࣻ࣬).ㅤ࣮࣭ࣺ();
        this.ㅤࣹࣸࣾ = var39.getVisualOrderText();
        int var53 = var1.width(var39);
        this.ㅤࣦࣥ࣬ = var53 + 16;
        this.ㅤ࣭ࣺࣧ = QuestDetailLang.ㅤࣦࣵࣥ.ㅤ࣮࣭ࣺ().getVisualOrderText();
        this.ㅤࣱࣲࣼ = QuestDetailLang.ㅤࣺ࣬ࣾ.ㅤ࣮࣭ࣺ().getVisualOrderText();
        this.ㅤࣲ࣭࣫ = QuestDetailLang.ㅤ࣮࣭ࣺ.ㅤ࣮࣭ࣺ().getVisualOrderText();
        this.ㅤࣹࣴࣼ = QuestDetailLang.ㅤࣦࣨࣻ.ㅤ࣮࣭ࣺ().getVisualOrderText();
        MutableComponent var54 = this.ㅤࣲ࣮࣭.ㅤࣲࣦࣻ().copy();
        this.ㅤ࣫ࣻࣥ = this.ㅤࣧࣼࣤ != null && this.ㅤࣧࣼࣤ != this.ㅤࣲ࣮࣭.chapter();
        var12 = 26 + (this.ㅤ࣫ࣻࣥ ? 15 : 0);
        var46 = (byte)83;
        var12 = Math.max(var12, var46);
        var46 = Math.max(150, Math.min(500, var1.width(var54)));
        var46 = Math.max(200, var46 + 2 * var12);
        int var17 = 26 + (var8 ? 0 : var11) + (var34 > 0 ? var34 + 8 : 0);
        var46 = Math.max(var46, Math.min(var17, 500 + 2 * var12));
        int[] var58 = ㅤࣦࣵࣥ(this.ㅤ࣪ࣴ࣪.size(), 4);
        int[] var18 = ㅤࣦࣵࣥ(this.ㅤࣲࣵࣴ.size(), 4);
        var17 = Math.max(
            Math.max(Math.max(ㅤࣦࣵࣥ(var58, var45), ㅤࣦࣵࣥ(var18, 20)) + 8, Math.max(var1.width(this.ㅤ࣭ࣺࣧ), var1.width(this.ㅤࣱࣲࣼ)) + 8),
            Math.max(var1.width(this.ㅤࣲ࣭࣫), var1.width(this.ㅤࣹࣴࣼ)) + 8
        );
        if (this.ㅤࣻࣵࣷ) {
            var17 = Math.max(var17, this.ㅤࣦࣥ࣬ + 8);
        }

        var46 = Math.max(var46, 2 * (var17 + 1 + 2));
        if (this.ㅤࣲ࣮࣭.ㅤࣰࣶࣷ() > 0) {
            var46 = Math.max(var46, this.ㅤࣲ࣮࣭.ㅤࣰࣶࣷ());
        }

        if (((var46 = Math.min(var46, Math.max(2 * var12 + 40, this.ㅤࣦࣻࣧ.ㅤ࣯ࣴ࣪() - 10))) & 1) == 1) {
            var46--;
        }

        this.ㅤࣹࣸࣸ = var46;
        this.ㅤࣺ࣯ࣤ = var46 / 2;
        int var19 = this.ㅤࣺ࣯ࣤ - 1 - 2;
        int var20 = this.ㅤࣺ࣯ࣤ + 1;
        this.ㅤࣰࣦࣸ.clear();
        this.ㅤࣣࣾࣤ.clear();
        List var42 = var1.split(var54, Math.max(20, var46 - 2 * var12));

        for (int var55 = 0; var55 < var42.size(); var55++) {
            this.ㅤࣰࣦࣸ.add((FormattedCharSequence)var42.get(var55));
            this.ㅤࣣࣾࣤ.add((var46 - var1.width((FormattedCharSequence)var42.get(var55))) / 2);
        }

        int var56 = Math.max(1, this.ㅤࣰࣦࣸ.size()) * 10 - 2;
        var12 = Math.max(16, var56);
        this.ㅤࣱ࣭ࣻ = var12 + 6;
        this.ㅤࣱࣶࣳ = 5 + (var12 - var56) / 2;
        this.ㅤࣺࣴࣽ = 5 + (var12 - 16) / 2;
        this.ㅤ࣫ࣸࣽ = 2 + (this.ㅤࣱ࣭ࣻ - 13) / 2;
        this.ㅤࣵࣽࣴ = 2 + this.ㅤࣱ࣭ࣻ + 1;
        var12 = var46 - 2 - 6;
        this.ㅤࣰ࣮ࣷ = var12 - var34;
        byte var57 = 18;
        int var35 = (var34 > 0 ? this.ㅤࣰ࣮ࣷ - 8 : var12) - var57;
        if (var11 > var35) {
            var11 = var9 < var35 ? var35 - var9 : var35;
            if (var9 >= var35) {
                var7 = null;
            }

            this.ㅤࣦ࣯࣫ = ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var6, Math.max(0, var11));
            this.ㅤ࣭࣫࣫ = var8 ? null : ㅤࣺࣸࣳ.ㅤࣦࣵࣥ(var2, var3, this.ㅤࣲ࣮࣭, var4, this.ㅤ࣮ࣦࣦ);
        } else {
            this.ㅤࣦ࣯࣫ = var6.getVisualOrderText();
            this.ㅤ࣭࣫࣫ = null;
        }

        this.ㅤ࣭ࣵࣥ = var7 == null ? FormattedCharSequence.EMPTY : var7.getVisualOrderText();
        this.ㅤࣩࣹࣴ = var57 + var1.width(this.ㅤࣦ࣯࣫);
        this.ㅤࣰࣹࣤ = this.ㅤࣵࣽࣴ + 12 + 2;
        this.ㅤࣲ࣮ࣥ = this.ㅤࣰࣹࣤ + 2;
        this.ㅤࣶ࣬ࣽ = this.ㅤࣲ࣮ࣥ + 14;
        this.ㅤ࣮ࣶࣹ = 2 + (var19 - var1.width(this.ㅤ࣭ࣺࣧ)) / 2;
        this.ㅤࣰ࣪࣫ = var20 + (var19 - var1.width(this.ㅤࣱࣲࣼ)) / 2;
        this.ㅤࣩࣩࣦ = 2 + (var19 - var1.width(this.ㅤࣲ࣭࣫)) / 2;
        this.ㅤࣲ࣯ࣻ = var20 + (var19 - var1.width(this.ㅤࣹࣴࣼ)) / 2;
        var11 = Math.max(1, (var19 - 8 + var45 - 18) / var45);
        int var26 = Math.max(1, (var19 - 8 + 20 - 18) / 20);
        int[] var60 = ㅤࣦࣵࣥ(this.ㅤ࣪ࣴ࣪.size(), var11);
        var18 = ㅤࣦࣵࣥ(this.ㅤࣲࣵࣴ.size(), var26);
        int var27 = ㅤࣺ࣬ࣾ(var60);
        int var31;
        int var5 = (var31 = ㅤࣺ࣬ࣾ(var18)) + (this.ㅤࣻࣵࣷ ? (this.ㅤࣲࣵࣴ.isEmpty() ? 0 : 4) + 16 : 0);
        int var28 = Math.max(18, Math.max(var27, var5));
        ㅤࣦࣵࣥ(this.ㅤ࣪ࣴ࣪, null, var60, var45, 2 + (var19 - ㅤࣦࣵࣥ(var60, var45)) / 2, this.ㅤࣶ࣬ࣽ);
        ㅤࣦࣵࣥ(null, this.ㅤࣲࣵࣴ, var18, 20, var20 + (var19 - ㅤࣦࣵࣥ(var18, 20)) / 2, this.ㅤࣶ࣬ࣽ);
        this.ㅤࣴࣳࣧ = var20 + (var19 - this.ㅤࣦࣥ࣬) / 2;
        this.ㅤࣺࣹࣵ = this.ㅤࣶ࣬ࣽ + var31 + (this.ㅤࣲࣵࣴ.isEmpty() ? 0 : 4);
        this.ㅤࣣࣵࣤ = this.ㅤࣴࣳࣧ + (this.ㅤࣦࣥ࣬ - var53) / 2;
        this.ㅤࣹࣼࣵ = this.ㅤࣶ࣬ࣽ + 5;
        this.ㅤࣲࣩࣶ = this.ㅤࣶ࣬ࣽ + var28 + 4;
        ObjectList var29 = this.ㅤࣲ࣮࣭.ㅤࣲࣶࣥ();
        this.ㅤࣺࣾ࣬ = ㅤࣱࣱ࣬.ㅤࣥࣼࣷ(var2, this.ㅤࣲ࣮࣭) ? var29.size() : 0;
        this.ㅤ࣮ࣣࣾ = Math.max(0, Math.min(this.ㅤ࣮ࣣࣾ, this.ㅤࣺࣾ࣬ - 1));
        int var23 = var46 - 16;
        this.ㅤࣰࣹࣳ.ㅤࣦࣵࣥ(this.ㅤࣲ࣮࣭.ㅤࣹࣦ࣪() ? this.ㅤࣲ࣮࣭.ㅤ࣭ࣩࣶ() : null, this.ㅤࣺࣾ࣬ > 0 ? (ㅤࣹࣽࣾ.ㅤ࣮ࣤ࣪)var29.get(this.ㅤ࣮ࣣࣾ) : null, var23);
        boolean var24 = this.ㅤࣺࣾ࣬ > 1;
        this.ㅤࣦ࣮ࣸ = this.ㅤࣰࣹࣳ.ㅤࣦࣵࣥ() > 0 || var24;
        int var30 = var24 ? 19 : 4;
        this.ㅤࣶ࣮࣫ = this.ㅤࣲࣩࣶ + 2 + 4;
        int var32 = this.ㅤࣦ࣮ࣸ ? this.ㅤࣶ࣮࣫ + this.ㅤࣰࣹࣳ.ㅤࣦࣵࣥ() + var30 + 2 : this.ㅤࣲࣩࣶ + 2;
        var5 = this.ㅤࣦ࣮ࣸ ? this.ㅤࣶ࣮࣫ + 22 + var30 + 2 : var32;
        this.ㅤࣩࣷࣤ = Math.max(var5, Math.min(var32, this.ㅤࣦࣻࣧ.ㅤࣱࣳࣥ() - 10));
        this.ㅤࣻࣳࣨ = this.ㅤࣦ࣮ࣸ ? Math.max(0, this.ㅤࣩࣷࣤ - 2 - var30 - this.ㅤࣶ࣮࣫) : 0;
        this.ㅤ࣯ࣳࣵ = Math.max(0, this.ㅤࣰࣹࣳ.ㅤࣦࣵࣥ() - this.ㅤࣻࣳࣨ);
        this.ㅤ࣮ࣦࣸ = Math.max(0, Math.min(this.ㅤ࣮ࣦࣸ, this.ㅤ࣯ࣳࣵ));
        if (var24) {
            this.ㅤࣰࣨ࣪ = QuestDetailLang.ㅤࣶࣾࣷ.ㅤࣦࣵࣥ(this.ㅤ࣮ࣣࣾ + 1, this.ㅤࣺࣾ࣬).getString();
            this.ㅤࣲࣴࣷ = var1.width(this.ㅤࣰࣨ࣪);
            this.ㅤ࣭ࣼ࣫ = this.ㅤࣩࣷࣤ - 2 - 15 - 1;
            int var21 = 17 + this.ㅤࣲࣴࣷ + 2 + 15;
            this.ㅤ࣭ࣴࣻ = (var46 - var21) / 2;
            this.ㅤࣣ࣮ࣾ = this.ㅤ࣭ࣴࣻ + 15 + 2;
            this.ㅤࣣࣷ࣬ = this.ㅤࣣ࣮ࣾ + this.ㅤࣲࣴࣷ + 2;
        } else {
            this.ㅤࣰࣨ࣪ = null;
        }

        int var22 = this.ㅤࣹࣸࣸ;
        int var25 = this.ㅤࣩࣷࣤ;
        this.layout(var2x -> var2x.size(var22, var25));
    }

    private boolean ㅤࣦࣵࣥ(ㅤࣱࣤࣸ var1, UUID var2) {
        for (int var3 = 0; var3 < this.ㅤࣲࣵࣴ.size(); var3++) {
            ㅤࣽࣸࣧ var4;
            if (!(var4 = (ㅤࣽࣸࣧ)this.ㅤࣲࣵࣴ.get(var3)).ㅤࣺ࣬ࣾ() && !var1.ㅤࣦࣵࣥ(var2, var4.ㅤࣺ࣬ࣾ)) {
                return false;
            }
        }

        return true;
    }

    private static int[] ㅤࣦࣵࣥ(int var0, int var1) {
        if (var0 == 0) {
            return ㅤࣲࣦࣵ;
        }

        var1 = Math.max(1, Math.min(4, var1));
        int[] var2;
        if (var0 <= ㅤࣶࣵࣤ.length && ㅤࣦࣵࣥ(var2 = ㅤࣶࣵࣤ[var0 - 1]) <= var1) {
            return var2;
        }

        int var6;
        int[] var3 = new int[var6 = (var0 + var1 - 1) / var1];

        for (int var4 = 0; var4 < var6; var4++) {
            var3[var4] = Math.min(var1, var0 - var4 * var1);
        }

        return var3;
    }

    private static int ㅤࣦࣵࣥ(int[] var0) {
        int var1 = 0;

        for (int var4 : var0) {
            var1 = Math.max(var1, var4);
        }

        return var1;
    }

    private static int ㅤࣦࣵࣥ(int[] var0, int var1) {
        int var2;
        return (var2 = ㅤࣦࣵࣥ(var0)) == 0 ? 0 : (var2 - 1) * var1 + 18;
    }

    private static int ㅤࣺ࣬ࣾ(int[] var0) {
        return var0.length == 0 ? 0 : (var0.length - 1) * 20 + 18;
    }

    private static void ㅤࣦࣵࣥ(@Nullable ObjectArrayList<ㅤࣦ࣮ࣨ> var0, @Nullable ObjectArrayList<ㅤࣽࣸࣧ> var1, int[] var2, int var3, int var4, int var5) {
        int var6 = ㅤࣦࣵࣥ(var2);
        int var7 = 0;

        for (int var8 = 0; var8 < var2.length; var8++) {
            int var9 = (var6 - var2[var8]) * var3 / 2;

            for (int var10 = 0; var10 < var2[var8]; var7++) {
                int var11 = var4 + var9 + var10 * var3;
                int var12 = var5 + var8 * 20;
                if (var0 != null) {
                    ((ㅤࣦ࣮ࣨ)var0.get(var7)).ㅤࣦࣨࣻ = var11;
                    ((ㅤࣦ࣮ࣨ)var0.get(var7)).ㅤ࣯ࣴ࣪ = var12;
                } else if (var1 != null) {
                    ((ㅤࣽࣸࣧ)var1.get(var7)).ㅤ࣮࣭ࣺ = var11;
                    ((ㅤࣽࣸࣧ)var1.get(var7)).ㅤࣦࣨࣻ = var12;
                }

                var10++;
            }
        }
    }

    @Nullable
    private static QuestObject ㅤࣦࣵࣥ(ㅤࣱࣤࣸ var0, List<? extends QuestObject> var1) {
        if (var1.size() != 1) {
            return null;
        }

        QuestObject var2 = (QuestObject)var1.get(0);
        return ㅤࣱࣳࣴ.ㅤࣦࣵࣥ(var0, var2) ? var2 : null;
    }

    private int ㅤࣥࣼࣷ() {
        return this.ㅤࣹࣸࣸ - 2 - 4 - 13;
    }

    private int ㅤࣹࣳࣷ() {
        return this.ㅤࣥࣼࣷ() - 2 - 13;
    }

    private int ㅤࣲ࣯ࣣ() {
        return this.ㅤࣹࣳࣷ() - 2 - 13;
    }

    private int ㅤࣲࣦࣻ() {
        return this.ㅤࣲ࣯ࣣ() - 2 - 13;
    }

    private int ㅤ࣭ࣤࣳ() {
        return this.ㅤࣲࣦࣻ() - 2 - 13;
    }

    private int ㅤࣰࣥࣳ() {
        return 26;
    }

    private int ㅤࣦࣵࣥ(double var1, double var3) {
        if (!this.isMouseOverElement(var1, var3)) {
            return -1;
        }

        int var5 = (int)Math.floor(var1) - this.getPositionX();
        int var2 = (int)Math.floor(var3) - this.getPositionY();
        if (ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var5, var2, this.ㅤࣥࣼࣷ(), this.ㅤ࣫ࣸࣽ, 13, 13)) {
            return 1;
        }

        if (ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var5, var2, this.ㅤࣹࣳࣷ(), this.ㅤ࣫ࣸࣽ, 13, 13)) {
            return 2;
        }

        if (ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var5, var2, this.ㅤࣲ࣯ࣣ(), this.ㅤ࣫ࣸࣽ, 13, 13)) {
            return 5;
        }

        if (ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var5, var2, this.ㅤࣲࣦࣻ(), this.ㅤ࣫ࣸࣽ, 13, 13)) {
            return 4;
        }

        if (ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var5, var2, this.ㅤ࣭ࣤࣳ(), this.ㅤ࣫ࣸࣽ, 13, 13)) {
            return 10;
        }

        if (this.ㅤ࣫ࣻࣥ && ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var5, var2, this.ㅤࣰࣥࣳ(), this.ㅤ࣫ࣸࣽ, 13, 13)) {
            return 3;
        }

        if ((this.ㅤ࣭࣫࣫ != null || this.ㅤࣹࣷ࣪ > 0) && ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var5, var2, 2, this.ㅤࣵࣽࣴ, this.ㅤࣹࣸࣸ - 4, 12)) {
            return 8;
        }

        for (int var7 = 0; var7 < this.ㅤ࣪ࣴ࣪.size(); var7++) {
            if (((ㅤࣦ࣮ࣨ)this.ㅤ࣪ࣴ࣪.get(var7)).ㅤࣦࣵࣥ(var5, var2)) {
                return var7 + 1000;
            }
        }

        for (int var8 = 0; var8 < this.ㅤࣲࣵࣴ.size(); var8++) {
            if (((ㅤࣽࣸࣧ)this.ㅤࣲࣵࣴ.get(var8)).ㅤࣦࣵࣥ(var5, var2)) {
                return var8 + 2000;
            }
        }

        if (this.ㅤࣻࣵࣷ && ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var5, var2, this.ㅤࣴࣳࣧ, this.ㅤࣺࣹࣵ, this.ㅤࣦࣥ࣬, 16)) {
            return 9;
        }

        if (this.ㅤࣰࣨ࣪ != null) {
            int var9 = this.ㅤ࣭ࣼ࣫ + 1;
            if (ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var5, var2, this.ㅤ࣭ࣴࣻ, var9, 15, 15)) {
                return 6;
            }

            if (ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var5, var2, this.ㅤࣣࣷ࣬, var9, 15, 15)) {
                return 7;
            }
        }

        byte var10 = 8;
        int var6;
        return this.ㅤࣻࣳࣨ > 0
                && ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var5, var2, var10, this.ㅤࣶ࣮࣫, this.ㅤࣹࣸࣸ - 2 * var10, this.ㅤࣻࣳࣨ)
                && (var6 = this.ㅤࣰࣹࣳ.ㅤࣦࣵࣥ(var5 - var10, var2 - this.ㅤࣶ࣮࣫ + this.ㅤ࣮ࣦࣸ)) >= 0
            ? var6 + 3000
            : 0;
    }

    public void drawInBackground(GuiGraphics var1, int var2, int var3, float var4) {
        this.ㅤ࣯ࣴ࣪();
        QuestBookStyle var32 = QuestBookStyle.ㅤࣦࣵࣥ();
        ㅤࣰ࣭ࣼ var5 = ㅤࣰ࣭ࣼ.ㅤࣦࣵࣥ();
        Font var6 = UIText.font();
        ㅤࣱࣤࣸ var7 = this.ㅤࣦࣻࣧ.ㅤࣦࣵࣥ();
        long var9 = this.ㅤࣦࣻࣧ.ㅤࣥࣼࣷ();
        int var8 = this.getPositionX();
        int var11 = this.getPositionY();
        int var12 = this.ㅤࣹࣸࣸ;
        int var13 = this.ㅤࣩࣷࣤ;
        var2 = this.ㅤࣦࣵࣥ((double)var2, (double)var3);
        ㅤࣵࣽࣼ.ㅤࣺ࣬ࣾ(var1, var8, var11, var12, var13);
        ㅤࣵࣽࣼ.ㅤ࣮࣭ࣺ(var1, var8, var11, var12, this.ㅤࣱ࣭ࣻ);
        QuestIconRenderer.ㅤࣦࣵࣥ(var1, this.ㅤࣲ࣮࣭.ㅤࣩࣴࣻ(), var8 + 2 + 4, var11 + this.ㅤࣺࣴࣽ, 16.0F, var9);

        for (int var23 = 0; var23 < this.ㅤࣰࣦࣸ.size(); var23++) {
            var1.drawString(
                var6, (FormattedCharSequence)this.ㅤࣰࣦࣸ.get(var23), var8 + this.ㅤࣣࣾࣤ.getInt(var23), var11 + this.ㅤࣱࣶࣳ + var23 * 10, var5.ㅤࣦࣨࣻ(), false
            );
        }

        var3 = var11 + this.ㅤ࣫ࣸࣽ;
        ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var1, var8 + this.ㅤࣥࣼࣷ(), var3, var2 == 1);
        int var14 = var7.ㅤࣦࣵࣥ(this.ㅤࣦࣻࣧ.ㅤࣺ࣬ࣾ()).ㅤࣦࣵࣥ(this.ㅤࣲ࣮࣭);
        boolean var15;
        if (var15 = var2 == 2) {
            ㅤࣵࣽࣼ.ㅤࣺ࣬ࣾ(var1, var5, var8 + this.ㅤࣹࣳࣷ(), var3, 13, 13);
        }

        ㅤࣶࣤ࣫.ㅤࣩࣸࣻ var16 = ㅤࣶࣤ࣫.ㅤࣦࣨࣻ;
        var14 = var14 ? var32.ㅤࣶࣵࣤ() : (var15 ? var5.ㅤࣲ࣮࣭() : var5.ㅤࣦࣻࣧ());
        ㅤࣶࣤ࣫.ㅤࣦࣵࣥ(var1, var16, var8 + this.ㅤࣹࣳࣷ() + (13 - var16.ㅤࣦࣵࣥ()) / 2, var3 + (13 - var16.ㅤࣺ࣬ࣾ()) / 2, 1, var14);
        int var44 = !this.ㅤࣲ࣮࣭.ㅤࣶࣾࣷ().isEmpty();
        var15 = !this.ㅤࣲ࣮࣭.ㅤ࣬ࣻࣤ().isEmpty();
        byte var51 = 3;
        int var17 = var8 + this.ㅤࣲࣦࣻ();
        int var18 = var8 + this.ㅤࣲ࣯ࣣ();
        boolean var19 = var44 && var2 == 4;
        boolean var20 = var15 && var2 == 5;
        if (var19) {
            ㅤࣵࣽࣼ.ㅤࣺ࣬ࣾ(var1, var5, var17, var3, 13, 13);
        }

        if (var20) {
            ㅤࣵࣽࣼ.ㅤࣺ࣬ࣾ(var1, var5, var18, var3, 13, 13);
        }

        var44 = this.ㅤ࣬ࣨࣥ && !var19 ? var5.ㅤࣲࣶࣥ() : ㅤࣵࣽࣼ.ㅤࣦࣵࣥ((boolean)var44, var19);
        ㅤࣵࣽࣼ.ㅤ࣮࣭ࣺ(var1, var17 + var51, var3 + var51, var44);
        ㅤࣵࣽࣼ.ㅤࣦࣨࣻ(var1, var18 + var51, var3 + var51, ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var15, var20));
        boolean var46;
        if (var46 = var2 == 10) {
            ㅤࣵࣽࣼ.ㅤࣺ࣬ࣾ(var1, var5, var8 + this.ㅤ࣭ࣤࣳ(), var3, 13, 13);
        }

        ㅤࣶࣤ࣫.ㅤࣩࣸࣻ var49 = ㅤࣶࣤ࣫.ㅤ࣮࣭ࣺ;
        ㅤࣶࣤ࣫.ㅤࣦࣵࣥ(var1, var49, var8 + this.ㅤ࣭ࣤࣳ() + (13 - var49.ㅤࣦࣵࣥ()) / 2, var3 + (13 - var49.ㅤࣺ࣬ࣾ()) / 2, 1, var46 ? var5.ㅤࣲ࣮࣭() : var5.ㅤࣦࣻࣧ());
        if (this.ㅤ࣫ࣻࣥ) {
            if (var2 == 3) {
                ㅤࣵࣽࣼ.ㅤࣺ࣬ࣾ(var1, var5, var8 + this.ㅤࣰࣥࣳ(), var3, 13, 13);
            }

            ㅤࣵࣽࣼ.ㅤࣱࣳࣥ(var1, var8 + this.ㅤࣰࣥࣳ() + 2, var3 + 3, var5.ㅤࣥࣼࣷ());
        }

        var3 = var11 + this.ㅤࣵࣽࣴ;
        var46 = var5.ㅤࣦࣵࣥ(ㅤࣺࣸࣳ.ㅤࣦࣵࣥ(var32, this.ㅤ࣮ࣦࣦ));
        var15 = var8 + 2 + 6;
        int var52 = UIText.centerY(var3, 12);
        var1.fill(var15, var3 + 3, var15 + 6, var3 + 3 + 6, var46);
        var1.drawString(var6, this.ㅤࣦ࣯࣫, var15 + 6 + 4, var52, this.ㅤࣹࣷ࣪ > 0 ? var5.ㅤ࣯ࣴ࣪() : var46, false);
        if (this.ㅤ࣭ࣵࣥ != FormattedCharSequence.EMPTY) {
            var1.drawString(var6, this.ㅤ࣭ࣵࣥ, var8 + this.ㅤࣩࣹࣴ, var52, var5.ㅤ࣯࣫ࣼ(), false);
        }

        if (this.ㅤࣴࣽࣽ != FormattedCharSequence.EMPTY) {
            var1.drawString(var6, this.ㅤࣴࣽࣽ, var8 + this.ㅤࣰ࣮ࣷ, var52, var5.ㅤ࣯ࣴ࣪(), false);
        }

        ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var1, var5, var8 + 2, var8 + var12 - 2, var3 + 12);
        var3 = UIText.centerY(var11 + this.ㅤࣲ࣮ࣥ, 14);
        var1.drawString(var6, this.ㅤ࣭ࣺࣧ, var8 + this.ㅤ࣮ࣶࣹ, var3, var5.ㅤࣶࣻࣧ(), false);
        var1.drawString(var6, this.ㅤࣱࣲࣼ, var8 + this.ㅤࣰ࣪࣫, var3, var5.ㅤࣰࣥࣳ(), false);
        ㅤࣵࣽࣼ.ㅤࣺ࣬ࣾ(var1, var5, var8 + this.ㅤࣺ࣯ࣤ - 1, var11 + this.ㅤࣰࣹࣤ, var11 + (this.ㅤࣦ࣮ࣸ ? this.ㅤࣲࣩࣶ : var13 - 2));
        if (this.ㅤ࣪ࣴ࣪.isEmpty()) {
            var1.drawString(var6, this.ㅤࣲ࣭࣫, var8 + this.ㅤࣩࣩࣦ, var11 + this.ㅤࣹࣼࣵ, var5.ㅤࣳࣥࣸ(), false);
        }

        if (this.ㅤࣲࣵࣴ.isEmpty() && !this.ㅤࣻࣵࣷ) {
            var1.drawString(var6, this.ㅤࣹࣴࣼ, var8 + this.ㅤࣲ࣯ࣻ, var11 + this.ㅤࣹࣼࣵ, var5.ㅤࣳࣥࣸ(), false);
        }

        for (int var27 = 0; var27 < this.ㅤ࣪ࣴ࣪.size(); var27++) {
            ((ㅤࣦ࣮ࣨ)this.ㅤ࣪ࣴ࣪.get(var27)).ㅤࣦࣵࣥ(var1, var32, var5, var8, var11, var2 == var27 + 1000, this.ㅤ࣮ࣸࣥ, var9);
        }

        UUID var28 = this.ㅤࣦࣻࣧ.ㅤࣺ࣬ࣾ();

        for (int var40 = 0; var40 < this.ㅤࣲࣵࣴ.size(); var40++) {
            ((ㅤࣽࣸࣧ)this.ㅤࣲࣵࣴ.get(var40)).ㅤࣦࣵࣥ(var1, var32, var7, var28, var8, var11, var2 == var40 + 2000, var9);
        }

        if (this.ㅤࣻࣵࣷ) {
            var13 = var8 + this.ㅤࣴࣳࣧ;
            var3 = var11 + this.ㅤࣺࣹࣵ;
            ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var1, var13, var3, this.ㅤࣦࣥ࣬, 16, this.ㅤࣧࣥࣷ, var2 == 9);
            var1.drawString(var6, this.ㅤࣹࣸࣾ, var8 + this.ㅤࣣࣵࣤ, UIText.centerY(var3, 16), ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(this.ㅤࣧࣥࣷ), false);
        }

        if (this.ㅤࣦ࣮ࣸ) {
            ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var1, var5, var8 + 2, var8 + var12 - 2, var11 + this.ㅤࣲࣩࣶ);
            var13 = var8 + 2 + 6;
            var3 = var8 + var12 - 2 - 6;
            if (this.ㅤࣻࣳࣨ > 0 && this.ㅤࣰࣹࣳ.ㅤࣦࣵࣥ() > 0) {
                int var33 = var11 + this.ㅤࣶ࣮࣫;
                UIClip.push(var1, var13, var33, var3 - var13, this.ㅤࣻࣳࣨ);
                this.ㅤࣰࣹࣳ.ㅤࣦࣵࣥ(var1, var13, var33 - this.ㅤ࣮ࣦࣸ, var33, var33 + this.ㅤࣻࣳࣨ);
                UIClip.pop(var1);
                if (this.ㅤ࣯ࣳࣵ > 0) {
                    ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var1, var5, var8 + var12 - 2 - 2 - 2, var33, this.ㅤࣻࣳࣨ, this.ㅤ࣮ࣦࣸ, this.ㅤ࣯ࣳࣵ);
                }
            }

            if (this.ㅤࣰࣨ࣪ != null) {
                int var34 = var11 + this.ㅤ࣭ࣼ࣫;
                ㅤࣵࣽࣼ.ㅤࣦࣨࣻ(var1, var13, var3, var34, var5.ㅤࣲࣦࣵ());
                var3 = var34 + 1;
                boolean var35 = this.ㅤ࣮ࣣࣾ > 0;
                boolean var36 = this.ㅤ࣮ࣣࣾ < this.ㅤࣺࣾ࣬ - 1;
                boolean var37 = var35 && var2 == 6;
                boolean var22 = var36 && var2 == 7;
                int var10 = var8 + this.ㅤ࣭ࣴࣻ;
                var11 = var8 + this.ㅤࣣࣷ࣬;
                if (var37) {
                    ㅤࣵࣽࣼ.ㅤࣺ࣬ࣾ(var1, var5, var10, var3, 15, 15);
                }

                if (var22) {
                    ㅤࣵࣽࣼ.ㅤࣺ࣬ࣾ(var1, var5, var11, var3, 15, 15);
                }

                byte var39 = 4;
                ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var1, var10 + var39, var3 + var39, ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var35, var37));
                ㅤࣵࣽࣼ.ㅤࣺ࣬ࣾ(var1, var11 + var39, var3 + var39, ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var36, var22));
                var1.drawString(var6, this.ㅤࣰࣨ࣪, var8 + this.ㅤࣣ࣮ࣾ, UIText.centerY(var3, 15), var5.ㅤ࣯ࣴ࣪(), false);
            }
        }
    }

    public void drawInForeground(GuiGraphics var1, int var2, int var3, float var4) {
        if (this.gui != null && this.gui.getModularUIGui() != null) {
            int var5;
            if ((var5 = this.ㅤࣦࣵࣥ((double)var2, (double)var3)) > 0) {
                boolean var6 = Screen.hasShiftDown();
                var3 = ClientQuestData.ㅤ࣮࣭ࣺ();
                if (var5 != this.ㅤࣥࣽࣧ || var3 != this.ㅤࣹࣹ࣬ || var6 != this.ㅤࣹࣴࣽ) {
                    this.ㅤࣥࣽࣧ = var5;
                    this.ㅤࣹࣹ࣬ = var3;
                    this.ㅤࣹࣴࣽ = var6;
                    this.ㅤࣶࣶ࣫.clear();
                    this.ㅤࣶࣽࣽ = this.ㅤࣦࣵࣥ(var5, var6);
                }

                if (!this.ㅤࣶࣶ࣫.isEmpty()) {
                    this.gui.getModularUIGui().setHoverTooltip(this.ㅤࣶࣶ࣫, this.ㅤࣶࣽࣽ, null, null);
                }
            }
        }
    }

    private ItemStack ㅤࣦࣵࣥ(int var1, boolean var2) {
        ㅤࣱࣤࣸ var3 = this.ㅤࣦࣻࣧ.ㅤࣦࣵࣥ();
        long var4 = this.ㅤࣦࣻࣧ.ㅤࣥࣼࣷ();
        if (var1 >= 3000) {
            this.ㅤࣶࣶ࣫.addAll(this.ㅤࣰࣹࣳ.ㅤࣦࣵࣥ(var1 - 3000));
            return ItemStack.EMPTY;
        }

        if (var1 >= 2000) {
            ㅤࣽࣸࣧ var7;
            (var7 = (ㅤࣽࣸࣧ)this.ㅤࣲࣵࣴ.get(var1 - 2000)).ㅤࣦࣵࣥ(this.ㅤࣶࣶ࣫, var3, this.ㅤࣦࣻࣧ.ㅤࣺ࣬ࣾ());
            return var7.ㅤ࣮࣭ࣺ();
        }

        if (var1 >= 1000) {
            ㅤࣦ࣮ࣨ var6;
            (var6 = (ㅤࣦ࣮ࣨ)this.ㅤ࣪ࣴ࣪.get(var1 - 1000)).ㅤࣦࣵࣥ(this.ㅤࣶࣶ࣫, var3, var4, var2);
            return var6.ㅤ࣮࣭ࣺ();
        }

        switch (var1) {
            case 1:
                this.ㅤࣶࣶ࣫.add(QuestDetailLang.ㅤ࣯ࣴ࣪.ㅤ࣮࣭ࣺ());
                break;
            case 2:
                this.ㅤࣶࣶ࣫.add((var3.ㅤࣦࣵࣥ(this.ㅤࣦࣻࣧ.ㅤࣺ࣬ࣾ()).ㅤࣦࣵࣥ(this.ㅤࣲ࣮࣭) ? QuestDetailLang.ㅤࣲ࣯ࣣ : QuestDetailLang.ㅤࣱࣳࣥ).ㅤ࣮࣭ࣺ());
                break;
            case 3:
                this.ㅤࣶࣶ࣫.add(QuestDetailLang.ㅤࣲࣦࣻ.ㅤࣦࣵࣥ(ㅤࣱࣳࣴ.ㅤࣦࣵࣥ(this.ㅤࣲ࣮࣭.chapter())));
                break;
            case 4:
                this.ㅤࣦࣵࣥ(var3, true);
                break;
            case 5:
                this.ㅤࣦࣵࣥ(var3, false);
            case 6:
            case 7:
            default:
                break;
            case 8:
                this.ㅤ࣭ࣩࣶ();
                break;
            case 9:
                this.ㅤࣶࣶ࣫.add(QuestDetailLang.ㅤ࣮࣮ࣷ.ㅤ࣮࣭ࣺ().copy().withStyle(ChatFormatting.GRAY));
                if (this.ㅤࣩࣾࣸ > 0) {
                    this.ㅤࣶࣶ࣫.add(QuestDetailLang.ㅤࣲࣹ࣬.ㅤࣦࣵࣥ(this.ㅤࣩࣾࣸ).withStyle(ChatFormatting.GOLD));
                }
                break;
            case 10:
                this.ㅤࣶࣶ࣫.add(QuestDetailLang.ㅤࣥࣼࣷ.ㅤࣦࣵࣥ(this.ㅤࣲ࣮࣭.key()));
        }

        return ItemStack.EMPTY;
    }

    private void ㅤ࣭ࣩࣶ() {
        if (this.ㅤࣹࣷ࣪ == 0) {
            if (this.ㅤ࣭࣫࣫ != null) {
                this.ㅤࣶࣶ࣫.add(this.ㅤ࣭࣫࣫);
            }
        } else {
            Style var1 = ㅤࣱࣳࣴ.ㅤࣦࣵࣥ(QuestBookStyle.ㅤࣦࣵࣥ().ㅤ࣭ࣤࣳ());
            this.ㅤࣶࣶ࣫.add(QuestLang.ㅤࣲ࣯ࣣ.ㅤ࣮࣭ࣺ().copy().withStyle(var1));

            for (int var2 = 0; var2 < this.ㅤࣴ࣫ࣧ.size(); var2++) {
                this.ㅤࣶࣶ࣫.add(QuestDetailLang.ㅤ࣯࣫ࣼ.ㅤࣦࣵࣥ(ㅤࣱࣳࣴ.ㅤࣦࣵࣥ(ㅤࣱࣳࣴ.ㅤࣦࣵࣥ((QuestObject)this.ㅤࣴ࣫ࣧ.get(var2)), ㅤࣰ࣭ࣼ.ㅤࣺ࣬ࣾ())).withStyle(var1));
            }

            int var4;
            if ((var4 = this.ㅤࣹࣷ࣪ - this.ㅤࣴ࣫ࣧ.size()) > 0) {
                this.ㅤࣶࣶ࣫.add(QuestDetailLang.ㅤ࣬ࣾࣨ.ㅤࣦࣵࣥ(var4).withStyle(ChatFormatting.DARK_GRAY));
            }

            int var3;
            if ((var3 = ㅤࣱࣳࣴ.ㅤࣦࣵࣥ(this.ㅤࣲ࣮࣭)) > 0) {
                this.ㅤࣶࣶ࣫.add(QuestDetailLang.ㅤࣩ࣭ࣨ.ㅤࣦࣵࣥ(var3).withStyle(ChatFormatting.GRAY));
            }
        }
    }

    private void ㅤࣦࣵࣥ(ㅤࣱࣤࣸ var1, boolean var2) {
        ObjectList var3;
        int var4;
        if ((var4 = (var3 = var2 ? this.ㅤࣲ࣮࣭.ㅤࣶࣾࣷ() : this.ㅤࣲ࣮࣭.ㅤ࣬ࣻࣤ()).size()) == 0) {
            this.ㅤࣶࣶ࣫.add((var2 ? QuestDetailLang.ㅤࣱࣾࣧ : QuestDetailLang.ㅤࣰࣶࣷ).ㅤ࣮࣭ࣺ().copy().withStyle(ChatFormatting.GRAY));
        } else {
            QuestObject var5;
            if ((var5 = var2 ? this.ㅤࣲࣦࣨ : this.ㅤࣺࣦࣦ) != null) {
                this.ㅤࣶࣶ࣫.add((var2 ? QuestDetailLang.ㅤࣹ࣪ࣵ : QuestDetailLang.ㅤ࣫ࣼࣴ).ㅤࣦࣵࣥ(ㅤࣱࣳࣴ.ㅤࣺ࣬ࣾ(var5)));
                QuestChapter var8;
                Task var10;
                Quest var11;
                if ((var8 = var5 instanceof Quest ? (var11 = (Quest)var5).chapter() : (var5 instanceof Task ? (var10 = (Task)var5).ㅤ࣬ࣻࣤ().chapter() : null))
                        != null
                    && var8 != this.ㅤࣲ࣮࣭.chapter()) {
                    this.ㅤࣶࣶ࣫.add(QuestDetailLang.ㅤࣶࣵࣤ.ㅤࣦࣵࣥ(ㅤࣱࣳࣴ.ㅤࣦࣵࣥ(var8)).withStyle(ChatFormatting.DARK_GRAY));
                }
            } else {
                this.ㅤࣶࣶ࣫.add((var2 ? QuestDetailLang.ㅤࣳࣥࣸ : QuestDetailLang.ㅤࣺ࣪ࣼ).ㅤࣦࣵࣥ(var4));
                var2 = 0;

                for (int var9 = 0; var9 < var4; var9++) {
                    QuestObject var6 = (QuestObject)var3.get(var9);
                    if (ㅤࣱࣳࣴ.ㅤࣦࣵࣥ(var1, var6)) {
                        if (var2 < 5) {
                            this.ㅤࣶࣶ࣫.add(QuestDetailLang.ㅤ࣯࣫ࣼ.ㅤࣦࣵࣥ(ㅤࣱࣳࣴ.ㅤࣺ࣬ࣾ(var6)).withStyle(ChatFormatting.GRAY));
                        }

                        var2++;
                    }
                }

                if (var2 > 5) {
                    this.ㅤࣶࣶ࣫.add(QuestDetailLang.ㅤࣩࣩࣦ.ㅤࣦࣵࣥ(var2 - 5).withStyle(ChatFormatting.DARK_GRAY));
                }

                if (var2 < var4) {
                    this.ㅤࣶࣶ࣫.add(QuestDetailLang.ㅤ࣬ࣾࣨ.ㅤࣦࣵࣥ(var4 - var2).withStyle(ChatFormatting.DARK_GRAY));
                }

                if (var2 > 0) {
                    this.ㅤࣶࣶ࣫.add(QuestDetailLang.ㅤࣶࣹࣳ.ㅤ࣮࣭ࣺ().copy().withStyle(ChatFormatting.DARK_GRAY));
                }
            }
        }
    }

    public boolean mouseClicked(double var1, double var3, int var5) {
        if (!this.isMouseOverElement(var1, var3)) {
            return false;
        }

        this.ㅤ࣯ࣴ࣪();
        int var6 = this.ㅤࣦࣵࣥ(var1, var3);
        if (var5 != 0) {
            return true;
        }

        int var2 = this.getPositionX();
        var5 = this.getPositionY();
        if (var6 >= 3000) {
            if (this.ㅤࣰࣹࣳ.ㅤࣦࣵࣥ(var6 - 3000, var2 + this.ㅤࣺ࣯ࣤ, (int)var3 + 6)) {
                ㅤࣵࣽࣼ.ㅤࣦࣵࣥ();
            }
        } else if (var6 >= 2000) {
            ㅤࣽࣸࣧ var7;
            (var7 = (ㅤࣽࣸࣧ)this.ㅤࣲࣵࣴ.get(var6 - 2000)).ㅤࣦࣵࣥ(this.ㅤࣦࣻࣧ, var2 + this.ㅤࣺ࣯ࣤ, var5 + var7.ㅤࣦࣨࣻ + 18 + 1);
        } else if (var6 >= 1000) {
            ㅤࣦ࣮ࣨ var8;
            (var8 = (ㅤࣦ࣮ࣨ)this.ㅤ࣪ࣴ࣪.get(var6 - 1000)).ㅤࣦࣵࣥ(this.ㅤࣦࣻࣧ, var2 + this.ㅤࣺ࣯ࣤ, var5 + var8.ㅤ࣯ࣴ࣪ + 18 + 1);
        } else {
            switch (var6) {
                case 1:
                    ㅤࣵࣽࣼ.ㅤࣦࣵࣥ();
                    this.ㅤࣦࣻࣧ.ㅤ࣮࣭ࣺ();
                    break;
                case 2:
                    ㅤࣵࣽࣼ.ㅤࣦࣵࣥ();
                    QuestNetwork.ㅤ࣮࣭ࣺ(this.ㅤࣲ࣮࣭.ㅤࣲࣵࣴ());
                    break;
                case 3:
                    ㅤࣵࣽࣼ.ㅤࣦࣵࣥ();
                    this.ㅤࣦࣻࣧ.ㅤࣦࣵࣥ(this.ㅤࣲ࣮࣭.chapter(), this.ㅤࣲ࣮࣭);
                    break;
                case 4:
                    if (!this.ㅤࣲ࣮࣭.ㅤࣶࣾࣷ().isEmpty()) {
                        this.ㅤࣦࣵࣥ(true, var2 + this.ㅤࣲࣦࣻ(), var5);
                    }
                    break;
                case 5:
                    if (!this.ㅤࣲ࣮࣭.ㅤ࣬ࣻࣤ().isEmpty()) {
                        this.ㅤࣦࣵࣥ(false, var2 + this.ㅤࣲ࣯ࣣ(), var5);
                    }
                    break;
                case 6:
                    this.ㅤࣦࣵࣥ(-1);
                    break;
                case 7:
                    this.ㅤࣦࣵࣥ(1);
                case 8:
                default:
                    break;
                case 9:
                    this.ㅤࣹࣦ࣪();
                    break;
                case 10:
                    ㅤࣵࣽࣼ.ㅤࣦࣵࣥ();
                    Minecraft var9;
                    (var9 = Minecraft.getInstance()).keyboardHandler.setClipboard(this.ㅤࣲ࣮࣭.key());
                    if (var9.player != null) {
                        var9.player.displayClientMessage(QuestDetailLang.ㅤࣹࣳࣷ.ㅤࣦࣵࣥ(this.ㅤࣲ࣮࣭.key()), true);
                    }
            }
        }

        return true;
    }

    private void ㅤࣦࣵࣥ(boolean var1, int var2, int var3) {
        ㅤࣵࣽࣼ.ㅤࣦࣵࣥ();
        QuestObject var4;
        if ((var4 = var1 ? this.ㅤࣲࣦࣨ : this.ㅤࣺࣦࣦ) != null) {
            ㅤࣱࣨࣸ.ㅤࣦࣵࣥ(this.ㅤࣦࣻࣧ, var4);
        } else {
            var3 = var3 + this.ㅤ࣫ࣸࣽ + 13 + 1;
            ㅤࣱࣨࣸ var5;
            (var5 = new ㅤࣱࣨࣸ(this.ㅤࣦࣻࣧ, this.ㅤࣲ࣮࣭, var1, var2, var3)).ㅤࣦࣨࣻ(var2 + 13 - var5.b_(), var3);
            this.ㅤࣦࣻࣧ.ㅤࣦࣵࣥ(var5);
        }
    }

    private void ㅤࣹࣦ࣪() {
        ㅤࣱࣤࣸ var1 = this.ㅤࣦࣻࣧ.ㅤࣦࣵࣥ();
        UUID var2 = this.ㅤࣦࣻࣧ.ㅤࣺ࣬ࣾ();
        boolean var3 = false;

        for (int var4 = 0; var4 < this.ㅤࣲࣵࣴ.size(); var4++) {
            ㅤࣽࣸࣧ var5;
            if (!(var5 = (ㅤࣽࣸࣧ)this.ㅤࣲࣵࣴ.get(var4)).ㅤࣺ࣬ࣾ() && ㅤࣱࣱ࣬.ㅤࣦࣵࣥ(var1, var2, var5.ㅤࣺ࣬ࣾ)) {
                QuestNetwork.ㅤࣦࣵࣥ(var5.ㅤࣺ࣬ࣾ.ㅤࣲࣵࣴ());
                var3 = true;
            }
        }

        if (var3) {
            ㅤࣵࣽࣼ.ㅤࣦࣵࣥ();
        }
    }

    private void ㅤࣦࣵࣥ(int var1) {
        if ((var1 = Math.max(0, Math.min(this.ㅤࣺࣾ࣬ - 1, this.ㅤ࣮ࣣࣾ + var1))) != this.ㅤ࣮ࣣࣾ) {
            this.ㅤ࣮ࣣࣾ = var1;
            ㅤࣣࣸࣴ.put(this.ㅤࣲ࣮࣭.ㅤࣲࣵࣴ(), this.ㅤ࣮ࣣࣾ);
            this.ㅤ࣮ࣦࣸ = 0;
            ㅤࣵࣽࣼ.ㅤࣦࣵࣥ();
            this.ㅤࣱࣳࣥ();
        }
    }

    public boolean mouseWheelMove(double var1, double var3, double var5) {
        if (!this.isMouseOverElement(var1, var3)) {
            return false;
        }

        if (this.ㅤ࣯ࣳࣵ > 0) {
            this.ㅤ࣮ࣦࣸ = Math.max(0, Math.min(this.ㅤ࣯ࣳࣵ, this.ㅤ࣮ࣦࣸ - ((int)Math.signum(var5) * 11 << 1)));
            this.ㅤࣥࣽࣧ = -1;
        } else {
            long var7;
            if (this.ㅤࣺࣾ࣬ > 1 && (var7 = this.ㅤࣦࣻࣧ.ㅤࣥࣼࣷ()) - this.ㅤࣦࣩࣷ >= 500L) {
                this.ㅤࣦࣩࣷ = var7;
                this.ㅤࣦࣵࣥ(var5 > 0.0 ? -1 : 1);
            }
        }

        return true;
    }

    public boolean keyPressed(int var1, int var2, int var3) {
        if (this.ㅤࣺࣾ࣬ <= 1) {
            return false;
        }

        if (var1 == 266 || var1 == 263) {
            this.ㅤࣦࣵࣥ(-1);
            return true;
        }

        if (var1 != 267 && var1 != 262) {
            return false;
        }

        this.ㅤࣦࣵࣥ(1);
        return true;
    }

    @Nullable
    public Object getXEIIngredientOverMouse(double var1, double var3) {
        int var5;
        if ((var5 = this.ㅤࣦࣵࣥ(var1, var3)) >= 3000) {
            return this.ㅤࣰࣹࣳ.ㅤࣺ࣬ࣾ(var5 - 3000);
        } else if (var5 >= 2000) {
            return ((ㅤࣽࣸࣧ)this.ㅤࣲࣵࣴ.get(var5 - 2000)).ㅤࣦࣨࣻ();
        } else {
            return var5 >= 1000 ? ((ㅤࣦ࣮ࣨ)this.ㅤ࣪ࣴ࣪.get(var5 - 1000)).ㅤࣦࣨࣻ() : null;
        }
    }

    public void updateScreen() {
        super.updateScreen();
        this.ㅤ࣯ࣴ࣪();
    }
}
