package com.gtolib;

import com.gregtechceu.gtceu.uipro.render.UIText;
import com.gtocore.common.quest.hot.QuestEditQueue;
import com.gtocore.common.quest.hot.QuestHot;
import com.gtocore.common.quest.hot.QuestHot.Amount;
import com.gtocore.common.quest.hot.QuestHot.Dependency;
import com.gtocore.common.quest.hot.QuestHot.Flag;
import com.gtocore.common.quest.hot.QuestHot.ItemRef;
import com.gtocore.common.quest.hot.QuestHot.MainLineInfo;
import com.gtocore.common.quest.hot.QuestHot.Result;
import com.gtocore.common.quest.hot.QuestHot.RewardRow;
import com.gtocore.common.quest.hot.QuestHot.TaskRow;
import com.gtocore.common.quest.hot.QuestKinds.RewardKind;
import com.gtocore.common.quest.hot.QuestKinds.TaskKind;
import com.gtolib.api.quest.Quest;
import com.gtolib.api.quest.QuestChapter;
import com.gtolib.api.quest.QuestDependency;
import com.gtolib.api.quest.QuestLang;
import com.gtolib.api.quest.QuestLink;
import com.gtolib.api.quest.QuestScreenLang;
import com.gtolib.api.quest.QuestStyle;
import com.gtolib.api.quest.reward.Reward;
import com.gtolib.api.quest.reward.TableReward;
import com.gtolib.api.quest.task.ItemTask;
import com.gtolib.api.quest.task.Task;
import com.gtolib.quest.client.book.QuestBookStyle;
import com.gtolib.quest.client.book.QuestIconRenderer;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectList;
import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import it.unimi.dsi.fastutil.objects.ObjectLists;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.Nullable;

@OnlyIn(Dist.CLIENT)
final class ㅤࣲࣩࣣ extends ㅤࣱࣾ࣪ implements ㅤࣲ࣫ࣷ {
    private static final int ㅤ࣭ࣩࣶ = 14;
    private static final int ㅤࣹࣦ࣪ = 2;
    private static final int ㅤࣲࣶࣥ = 10;
    private static final int ㅤࣩࣴࣻ = 20;
    private static final int ㅤ࣮ࣽࣨ = 11;
    private static final int ㅤࣹ࣪ࣵ = 13;
    private static final int ㅤ࣫ࣼࣴ = 600;
    private static final long ㅤࣱࣾࣧ = 5000L;
    private static final int ㅤࣰࣶࣷ = -600;
    private static final int ㅤࣩ࣭ࣨ = 13;
    private static final String[] ㅤ࣬ࣾࣨ = new String[]{
        "BLACK",
        "DARK_BLUE",
        "DARK_GREEN",
        "DARK_AQUA",
        "DARK_RED",
        "DARK_PURPLE",
        "GOLD",
        "GRAY",
        "DARK_GRAY",
        "BLUE",
        "GREEN",
        "AQUA",
        "RED",
        "LIGHT_PURPLE",
        "YELLOW",
        "WHITE"
    };
    private static final String[] ㅤࣲ࣮ࣤ = new String[]{"B", "I", "U", "S"};
    private static final ChatFormatting[] ㅤࣶࣵࣤ = new ChatFormatting[]{
        ChatFormatting.BOLD, ChatFormatting.ITALIC, ChatFormatting.UNDERLINE, ChatFormatting.STRIKETHROUGH
    };
    private static final int[] ㅤࣲࣦࣵ = new int[]{1, 2, 4, 8};
    private static final String[] ㅤࣶࣾࣷ = new String[]{"title", "subtitle", "desc"};
    private static final QuestLang[] ㅤ࣬ࣻࣤ = new QuestLang[]{QuestScreenLang.ㅤࣲࣶࣷ, QuestScreenLang.ㅤࣸࣧࣨ, QuestScreenLang.ㅤࣰࣺࣼ};
    private static final Component[] ㅤࣶࣻࣧ = new Component[0];
    private static final Quest[] ㅤࣳࣥࣸ = new Quest[0];
    private static final byte ㅤࣺ࣪ࣼ = 1;
    private static final byte ㅤࣶࣹࣳ = 2;
    private static final byte ㅤ࣯࣫ࣼ = 3;
    private static final byte ㅤࣣࣻ࣬ = 4;
    private static final byte ㅤࣩࣨࣴ = 5;
    private static final byte ㅤ࣮࣮ࣷ = 6;
    private static final byte ㅤࣲࣹ࣬ = 7;
    private static final byte ㅤࣾࣼࣼ = 8;
    private static final byte ㅤ࣮ࣩࣳ = 9;
    private static final byte ㅤࣥࣨࣻ = 10;
    private static final byte ㅤ࣯ࣸࣨ = 11;
    private static final byte ㅤࣼࣨࣽ = 12;
    private static final byte ㅤࣣࣸࣴ = 13;
    private static final byte ㅤࣦࣻࣧ = 14;
    private static final byte ㅤࣲ࣮࣭ = 15;
    private static final byte ㅤࣧࣼࣤ = 16;
    private static final byte ㅤࣰࣹࣳ = 17;
    private static final byte ㅤࣲࣺ࣬ = 18;
    private static final byte ㅤࣰࣱࣽ = 19;
    private static final byte ㅤ࣪ࣴ࣪ = 20;
    private static final byte ㅤࣲࣵࣴ = 21;
    private static final byte ㅤࣰࣦࣸ = 22;
    private static final byte ㅤࣣࣾࣤ = 23;
    private static final byte ㅤࣶࣶ࣫ = 1;
    private static final byte ㅤࣴ࣫ࣧ = 2;
    private static final byte ㅤ࣭ࣺࣧ = 3;
    private static final byte ㅤࣱࣲࣼ = 4;
    private static final byte ㅤࣲ࣭࣫ = 5;
    private static final byte ㅤࣹࣴࣼ = 6;
    private static final byte ㅤࣦ࣯࣫ = 7;
    private static final byte ㅤ࣭ࣵࣥ = 8;
    private static final byte ㅤࣴࣽࣽ = 0;
    private static final byte ㅤࣹࣸࣾ = 1;
    private final ㅤࣶ࣮ࣻ ㅤ࣭࣫࣫;
    private final String ㅤࣹࣷ࣪;
    private final ObjectArrayList<String> ㅤࣲࣦࣨ;
    private Quest ㅤࣺࣦࣦ;
    private final ㅤࣹࣵࣵ[] ㅤ࣬ࣨࣥ = new ㅤࣹࣵࣵ[3];
    private int ㅤ࣮ࣸࣥ = -1;
    private final ObjectArrayList<ㅤࣲࣩࣣ.ㅤࣩࣸࣻ> ㅤ࣮ࣦࣦ = new ObjectArrayList();
    private final ObjectArrayList<ㅤࣲࣩࣣ.ㅤ࣯ࣩࣥ> ㅤࣽࣾࣴ = new ObjectArrayList();
    private int ㅤ࣯ࣻࣽ = -1;
    private List<TaskRow> ㅤࣩࣹࣴ = Collections.emptyList();
    private List<RewardRow> ㅤࣰ࣮ࣷ = Collections.emptyList();
    private List<Dependency> ㅤ࣮ࣶࣹ = Collections.emptyList();
    private ObjectList<Quest> ㅤࣰ࣪࣫ = ObjectLists.emptyList();
    private Component[] ㅤࣩࣩࣦ = ㅤࣶࣻࣧ;
    private Component[] ㅤࣲ࣯ࣻ = ㅤࣶࣻࣧ;
    private Component[] ㅤࣰࣨ࣪ = ㅤࣶࣻࣧ;
    private Quest[] ㅤࣲࣴࣷ = ㅤࣳࣥࣸ;
    private Component[] ㅤ࣫ࣻࣥ = ㅤࣶࣻࣧ;
    private Component ㅤࣹࣸࣸ = Component.empty();
    private Component ㅤࣩࣷࣤ = Component.empty();
    private MainLineInfo ㅤࣺ࣯ࣤ = new MainLineInfo(false, -1, 0, null, null);
    private boolean[] ㅤࣱ࣭ࣻ = new boolean[0];
    private boolean ㅤࣱࣶࣳ;
    private boolean ㅤࣺࣴࣽ;
    private int ㅤ࣫ࣸࣽ;
    private String ㅤࣵࣽࣴ = "";
    @Nullable
    private EditBox ㅤࣰࣹࣤ;
    private int ㅤࣲ࣮ࣥ = -1;
    private int ㅤࣶ࣬ࣽ = -1;
    @Nullable
    private EditBox ㅤࣲࣩࣶ;
    private Component ㅤࣹࣼࣵ = Component.empty();
    private boolean ㅤࣻࣵࣷ;
    private long ㅤࣧࣥࣷ;

    ㅤࣲࣩࣣ(ㅤࣰࣲ࣫ var1, ㅤࣶ࣮ࣻ var2, Quest var3, ObjectArrayList<String> var4) {
        super(var1, QuestScreenLang.ㅤࣦࣵࣸ.ㅤࣦࣵࣥ(ㅤࣱࣳࣴ.ㅤࣺ࣬ࣾ(var3)));
        this.ㅤ࣭࣫࣫ = var2;
        this.ㅤࣺࣦࣦ = var3;
        this.ㅤࣲࣦࣨ = var4;
        this.ㅤࣹࣷ࣪ = "q:" + var3.key();

        for (int var5 = 0; var5 < 3; var5++) {
            this.ㅤ࣬ࣨࣥ[var5] = new ㅤࣹࣵࣵ(ㅤࣰࣨࣧ.ㅤࣦࣵࣥ(var3, ㅤࣶࣾࣷ[var5]), var5 == 2, var5 == 2);
        }

        int var6 = Math.min(var1.ㅤ࣯ࣴ࣪() - 20, 420);
        int var7 = var1.ㅤࣱࣳࣥ() - 16;
        this.ㅤࣺ࣬ࣾ(0, 0, var6, var7);
        this.ㅤࣦࣨࣻ((var1.ㅤ࣯ࣴ࣪() - this.ㅤࣲ࣯ࣣ) / 2, (var1.ㅤࣱࣳࣥ() - this.ㅤࣲࣦࣻ) / 2);
        this.ㅤ࣮ࣽࣨ();
    }

    @Override
    public void d_() {
        this.ㅤ࣫ࣼࣴ();
    }

    String ㅤࣲࣶࣥ() {
        return this.ㅤࣺࣦࣦ.key();
    }

    ObjectArrayList<String> ㅤࣩࣴࣻ() {
        return new ObjectArrayList(this.ㅤࣲࣦࣨ);
    }

    @Override
    public boolean ㅤࣺ࣬ࣾ() {
        QuestDependency var2;
        if ((var2 = QuestHot.objectOf(this.ㅤࣹࣷ࣪)) instanceof Quest) {
            Quest var1 = (Quest)var2;
            this.ㅤࣺࣦࣦ = var1;

            for (int var3 = 0; var3 < 3; var3++) {
                if (!this.ㅤ࣬ࣨࣥ[var3].ㅤࣺ࣬ࣾ() && var3 != this.ㅤ࣮ࣸࣥ) {
                    this.ㅤ࣬ࣨࣥ[var3].ㅤࣦࣵࣥ(ㅤࣰࣨࣧ.ㅤࣦࣵࣥ(var1, ㅤࣶࣾࣷ[var3]));
                }
            }

            this.ㅤ࣯ࣻࣽ = -1;
            return true;
        } else {
            return false;
        }
    }

    private void ㅤ࣮ࣽࣨ() {
        this.ㅤ࣯ࣻࣽ = QuestEditQueue.version();
        this.ㅤࣩࣹࣴ = QuestHot.tasks(this.ㅤࣺࣦࣦ);
        this.ㅤࣰ࣮ࣷ = QuestHot.rewards(this.ㅤࣺࣦࣦ);
        this.ㅤࣩࣩࣦ = new Component[this.ㅤࣩࣹࣴ.size()];

        for (int var1 = 0; var1 < this.ㅤࣩࣩࣦ.length; var1++) {
            this.ㅤࣩࣩࣦ[var1] = ㅤࣺ࣬ࣾ(this.ㅤࣩࣹࣴ.get(var1).name());
        }

        this.ㅤࣲ࣯ࣻ = new Component[this.ㅤࣰ࣮ࣷ.size()];

        for (int var5 = 0; var5 < this.ㅤࣲ࣯ࣻ.length; var5++) {
            this.ㅤࣲ࣯ࣻ[var5] = ㅤࣺ࣬ࣾ(ㅤࣦࣵࣥ(this.ㅤࣰ࣮ࣷ.get(var5)));
        }

        this.ㅤ࣮ࣶࣹ = QuestHot.dependencies(this.ㅤࣺࣦࣦ);
        this.ㅤࣰ࣪࣫ = this.ㅤࣺࣦࣦ.ㅤ࣬ࣻࣤ();
        this.ㅤࣺ࣯ࣤ = QuestHot.mainLine(this.ㅤࣺࣦࣦ);
        this.ㅤࣰࣨ࣪ = new Component[this.ㅤ࣮ࣶࣹ.size()];
        this.ㅤࣲࣴࣷ = new Quest[this.ㅤ࣮ࣶࣹ.size()];

        for (int var6 = 0; var6 < this.ㅤࣰࣨ࣪.length; var6++) {
            QuestDependency var2;
            Quest var3;
            QuestLink var4;
            var3 = (var2 = this.ㅤ࣮ࣶࣹ.get(var6).target()) instanceof Quest
                ? (var3 = (Quest)var2)
                : (var2 instanceof QuestLink ? (var4 = (QuestLink)var2).target() : null);
            this.ㅤࣲࣴࣷ[var6] = var3;
            QuestChapter var14;
            this.ㅤࣰࣨ࣪[var6] = (Component)(var3 != null
                ? this.ㅤࣦࣵࣥ(var3, var2 instanceof QuestLink)
                : (var2 instanceof QuestChapter ? (var14 = (QuestChapter)var2).ㅤࣲࣦࣻ() : Component.literal(this.ㅤ࣮ࣶࣹ.get(var6).label())));
        }

        this.ㅤ࣫ࣻࣥ = new Component[this.ㅤࣰ࣪࣫.size()];

        for (int var7 = 0; var7 < this.ㅤ࣫ࣻࣥ.length; var7++) {
            this.ㅤ࣫ࣻࣥ[var7] = this.ㅤࣦࣵࣥ((Quest)this.ㅤࣰ࣪࣫.get(var7), false);
        }

        if (this.ㅤࣺ࣯ࣤ.member()) {
            Component var8 = QuestScreenLang.ㅤ࣫࣫ࣻ.ㅤ࣮࣭ࣺ();
            this.ㅤࣹࣸࣸ = QuestScreenLang.ㅤࣹࣺࣨ.ㅤࣦࣵࣥ(this.ㅤࣺ࣯ࣤ.position() + 1, this.ㅤࣺ࣯ࣤ.size());
            this.ㅤࣩࣷࣤ = QuestScreenLang.ㅤࣱ࣫ࣳ
                .ㅤࣦࣵࣥ(this.ㅤࣺ࣯ࣤ.previous() == null ? var8 : ㅤࣱࣳࣴ.ㅤࣺ࣬ࣾ(this.ㅤࣺ࣯ࣤ.previous()), this.ㅤࣺ࣯ࣤ.next() == null ? var8 : ㅤࣱࣳࣴ.ㅤࣺ࣬ࣾ(this.ㅤࣺ࣯ࣤ.next()));
        }

        List var9 = QuestHot.FLAGS;
        this.ㅤࣱ࣭ࣻ = new boolean[var9.size()];

        for (int var10 = 0; var10 < this.ㅤࣱ࣭ࣻ.length; var10++) {
            this.ㅤࣱ࣭ࣻ[var10] = QuestHot.hasFlag(this.ㅤࣺࣦࣦ, (Flag)var9.get(var10));
        }

        boolean var11;
        if ((var11 = QuestHot.structuralPending(this.ㅤࣺࣦࣦ)) && !this.ㅤࣱࣶࣳ) {
            QuestHot.flushNow();
        }

        this.ㅤࣱࣶࣳ = var11;
        MutableComponent var13;
        String var15;
        if (!(var15 = (var13 = ㅤࣱࣳࣴ.ㅤࣺ࣬ࣾ(this.ㅤࣺࣦࣦ)).getString()).equals(this.ㅤࣵࣽࣴ)) {
            this.ㅤࣵࣽࣴ = var15;
            this.ㅤࣦࣵࣥ(QuestScreenLang.ㅤࣦࣵࣸ.ㅤࣦࣵࣥ(var13));
        }
    }

    private void ㅤࣦࣵࣥ(Component var1, boolean var2) {
        this.ㅤࣹࣼࣵ = var1;
        this.ㅤࣻࣵࣷ = var2;
        this.ㅤࣧࣥࣷ = System.currentTimeMillis() + 5000L;
    }

    private void ㅤࣦࣵࣥ(Result var1) {
        this.ㅤ࣭࣫࣫.ㅤࣦࣵࣥ(var1);
        if (!var1.message().isEmpty()) {
            this.ㅤࣦࣵࣥ(Component.literal(var1.message()), !var1.ok());
        }
    }

    @Nullable
    private ㅤࣹࣵࣵ ㅤࣹ࣪ࣵ() {
        return this.ㅤ࣮ࣸࣥ >= 0 ? this.ㅤ࣬ࣨࣥ[this.ㅤ࣮ࣸࣥ] : null;
    }

    private void ㅤ࣮࣭ࣺ(int var1) {
        if (this.ㅤ࣮ࣸࣥ != var1) {
            if (this.ㅤ࣮ࣸࣥ >= 0) {
                this.ㅤ࣬ࣨࣥ[this.ㅤ࣮ࣸࣥ].ㅤࣦࣵࣥ(false);
                this.ㅤࣦࣨࣻ(this.ㅤ࣮ࣸࣥ);
            }

            this.ㅤ࣮ࣸࣥ = var1;
            if (var1 >= 0) {
                this.ㅤ࣬ࣨࣥ[var1].ㅤࣦࣵࣥ(true);
            }

            this.ㅤࣲࣩࣶ = null;
        }
    }

    private void ㅤࣦࣨࣻ(int var1) {
        ㅤࣹࣵࣵ var2;
        if ((var2 = this.ㅤ࣬ࣨࣥ[var1]).ㅤࣺ࣬ࣾ()) {
            var2.ㅤࣦࣨࣻ();
            ㅤࣰࣨࣧ.ㅤࣩࣸࣻ var3 = var2.ㅤ࣯ࣴ࣪.ㅤࣺ࣬ࣾ(this.ㅤࣺࣦࣦ, ㅤࣶࣾࣷ[var1]);
            this.ㅤࣦࣵࣥ(QuestHot.setText(this.ㅤࣺࣦࣦ, ㅤࣶࣾࣷ[var1], var3.entries(), var3.imports(), var3.live()));
        }
    }

    private void ㅤ࣫ࣼࣴ() {
        for (int var1 = 0; var1 < 3; var1++) {
            this.ㅤࣦࣨࣻ(var1);
        }
    }

    private void ㅤࣦࣵࣥ(Quest var1) {
        this.ㅤ࣫ࣼࣴ();
        this.ㅤࣲࣦࣨ.add(this.ㅤࣹࣷ࣪);
        this.ㅤ࣭࣫࣫.ㅤࣦࣵࣥ(var1, this.ㅤࣲࣦࣨ);
    }

    private void ㅤࣱࣾࣧ() {
        this.ㅤ࣫ࣼࣴ();

        while (!this.ㅤࣲࣦࣨ.isEmpty()) {
            QuestDependency var1;
            if ((var1 = QuestHot.objectOf((String)this.ㅤࣲࣦࣨ.remove(this.ㅤࣲࣦࣨ.size() - 1))) instanceof Quest) {
                var1 = var1;
                this.ㅤ࣭࣫࣫.ㅤࣦࣵࣥ(var1, this.ㅤࣲࣦࣨ);
                return;
            }
        }
    }

    @Override
    protected int ㅤ࣮࣭ࣺ() {
        return 34;
    }

    @Override
    protected int ㅤࣦࣨࣻ() {
        return 16;
    }

    public void updateScreen() {
        super.updateScreen();
        long var1 = System.currentTimeMillis();

        for (int var3 = 0; var3 < 3; var3++) {
            if (this.ㅤ࣬ࣨࣥ[var3].ㅤࣺ࣬ࣾ() && var1 - this.ㅤ࣬ࣨࣥ[var3].ㅤ࣮࣭ࣺ() > 600L) {
                this.ㅤࣦࣨࣻ(var3);
            }
        }
    }

    private void ㅤࣰࣶࣷ() {
        this.ㅤࣽࣾࣴ.clear();
        Font var1 = UIText.font();
        int var2 = 6;
        int var3 = this.ㅤࣲ࣯ࣣ() + 2;

        for (int var4 = 0; var4 < ㅤ࣬ࣾࣨ.length; var4++) {
            this.ㅤࣽࣾࣴ.add(new ㅤࣲࣩࣣ.ㅤ࣯ࣩࣥ(var2, var3 + 2, 10, 10, (byte)1, var4));
            var2 += 11;
        }

        var2 += 4;

        for (int var12 = 0; var12 < ㅤࣲ࣮ࣤ.length; var12++) {
            this.ㅤࣽࣾࣴ.add(new ㅤࣲࣩࣣ.ㅤ࣯ࣩࣥ(var2, var3, 14, 14, (byte)2, var12));
            var2 += 16;
        }

        this.ㅤࣽࣾࣴ.add(new ㅤࣲࣩࣣ.ㅤ࣯ࣩࣥ(var2 + 4, var3, var1.width(QuestScreenLang.ㅤࣽࣴ࣫.ㅤ࣮࣭ࣺ()) + 10, 14, (byte)3, 0));
        var2 = 6;
        var3 += 16;
        Object[][] var13;
        int var5 = (
            var13 = new Object[][]{
                {(byte)4, QuestScreenLang.ㅤࣰࣹࣽ.ㅤ࣮࣭ࣺ()},
                {(byte)5, QuestScreenLang.ㅤࣧ࣬࣬.ㅤ࣮࣭ࣺ()},
                {(byte)6, QuestScreenLang.ㅤࣹࣴࣥ.ㅤ࣮࣭ࣺ()},
                {(byte)7, QuestScreenLang.ㅤࣲ࣬ࣳ.ㅤ࣮࣭ࣺ()}
            }
        ).length;

        for (int var6 = 0; var6 < var5; var6++) {
            Object[] var7 = var13[var6];
            int var8 = var1.width((Component)var7[1]) + 10;
            this.ㅤࣽࣾࣴ.add(new ㅤࣲࣩࣣ.ㅤ࣯ࣩࣥ(var2, var3, var8, 14, (Byte)var7[0], 0));
            var2 += var8 + 2;
        }

        if (this.ㅤࣲࣩࣶ != null) {
            this.ㅤࣽࣾࣴ.add(new ㅤࣲࣩࣣ.ㅤ࣯ࣩࣥ(this.ㅤࣲ࣯ࣣ - 2 - 4 - 30, var3, 30, 14, (byte)8, 0));
        }
    }

    private boolean ㅤࣦࣵࣥ(ㅤࣲࣩࣣ.ㅤ࣯ࣩࣥ var1) {
        if (this.ㅤࣹ࣪ࣵ() == null) {
            return false;
        }

        switch (var1.action) {
            case 6:
            case 7:
                if (this.ㅤ࣮ࣸࣥ != 2) {
                    return false;
                }
            default:
                return true;
        }
    }

    private int ㅤࣩ࣭ࣨ() {
        return 6;
    }

    private int ㅤ࣬ࣾࣨ() {
        return 4;
    }

    @Override
    protected int ㅤࣺ࣬ࣾ(int var1, int var2) {
        if (!this.ㅤࣲࣦࣨ.isEmpty() && ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var1, var2, this.ㅤࣩ࣭ࣨ(), this.ㅤ࣬ࣾࣨ(), 13, 13)) {
            return -600;
        }

        for (int var3 = 0; var3 < this.ㅤࣽࣾࣴ.size(); var3++) {
            ㅤࣲࣩࣣ.ㅤ࣯ࣩࣥ var4 = (ㅤࣲࣩࣣ.ㅤ࣯ࣩࣥ)this.ㅤࣽࣾࣴ.get(var3);
            if (ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var1, var2, var4.x, var4.y, var4.w, var4.h)) {
                return -101 - var3;
            }
        }

        return -1;
    }

    @Override
    protected void ㅤ࣮࣭ࣺ(int var1, int var2) {
        if (var2 == 0) {
            if (var1 == -600) {
                ㅤࣵࣽࣼ.ㅤࣦࣵࣥ();
                if (this.ㅤࣰࣹࣤ != null) {
                    this.ㅤࣶࣵࣤ();
                }

                this.ㅤࣱࣾࣧ();
            } else {
                ㅤࣲࣩࣣ.ㅤ࣯ࣩࣥ var4 = (ㅤࣲࣩࣣ.ㅤ࣯ࣩࣥ)this.ㅤࣽࣾࣴ.get(-101 - var1);
                ㅤࣹࣵࣵ var5;
                if ((var5 = this.ㅤࣹ࣪ࣵ()) != null && this.ㅤࣦࣵࣥ(var4)) {
                    ㅤࣵࣽࣼ.ㅤࣦࣵࣥ();
                    switch (var4.action) {
                        case 1:
                            ItemRef var8 = QuestHot.styleRef(this.ㅤࣺࣦࣦ, ㅤ࣬ࣾࣨ[var4.arg]);
                            var5.ㅤࣦࣵࣥ(var8.expression(), ㅤࣰࣨࣧ.ㅤࣦࣵࣥ(ㅤ࣬ࣾࣨ[var4.arg]));
                            var5.ㅤ࣯ࣴ࣪.ㅤࣲࣦࣻ.addAll(var8.imports());
                            return;
                        case 2:
                            var5.ㅤࣦࣨࣻ(ㅤࣲࣦࣵ[var4.arg]);
                            return;
                        case 3:
                            var5.ㅤ࣭ࣤࣳ();
                            return;
                        case 4:
                            int var7 = this.ㅤ࣮ࣸࣥ;
                            this.ㅤ࣭࣫࣫.ㅤࣦࣵࣥ((byte)3, this.ㅤࣺࣦࣦ, this, QuestScreenLang.ㅤࣼࣷ࣪.ㅤ࣮࣭ࣺ(), var2x -> {
                                String var3x;
                                if ((var3x = QuestHot.reference(this.ㅤࣺࣦࣦ, var2x.ㅤ࣫ࣼࣴ)) != null) {
                                    this.ㅤ࣮࣭ࣺ(var7);
                                    this.ㅤ࣬ࣨࣥ[var7].ㅤࣦࣵࣥ("link(" + var3x + ")", QuestStyle.ㅤࣦࣵࣥ(var2x.ㅤ࣫ࣼࣴ));
                                }
                            });
                            return;
                        case 5:
                            EditBox var6;
                            (var6 = new EditBox(UIText.font(), 0, 0, 100, 9, Component.empty())).setBordered(false);
                            var6.setMaxLength(300);
                            var6.setValue("https://");
                            var6.setFocused(true);
                            var6.setCanLoseFocus(false);
                            this.ㅤࣲࣩࣶ = var6;
                            return;
                        case 6:
                            int var3 = this.ㅤ࣮ࣸࣥ;
                            this.ㅤࣹࣳࣷ.ㅤࣦࣵࣥ(new ㅤࣺࣼࣸ(this.ㅤࣹࣳࣷ, this, QuestScreenLang.ㅤࣱ࣫ࣴ.ㅤ࣮࣭ࣺ(), var2x -> {
                                ItemRef var3x;
                                if ((var3x = QuestHot.itemRef(var2x)) == null) {
                                    this.ㅤࣦࣵࣥ(QuestScreenLang.ㅤࣽࣸ࣬.ㅤࣦࣵࣥ(var2x.getDescription()), true);
                                } else {
                                    this.ㅤ࣮࣭ࣺ(var3);
                                    this.ㅤ࣬ࣨࣥ[var3].ㅤ࣯ࣴ࣪.ㅤࣲࣦࣻ.addAll(var3x.imports());
                                    this.ㅤ࣬ࣨࣥ[var3].ㅤࣦࣵࣥ(QuestStyle.ㅤࣦࣵࣥ(var2x), var3x.expression());
                                }
                            }));
                            return;
                        case 7:
                            var5.ㅤࣥࣼࣷ();
                        default:
                            return;
                        case 8:
                            this.ㅤࣲ࣮ࣤ();
                    }
                } else {
                    this.ㅤࣦࣵࣥ(QuestScreenLang.ㅤࣧ࣪ࣴ.ㅤ࣮࣭ࣺ(), true);
                }
            }
        }
    }

    private void ㅤࣲ࣮ࣤ() {
        EditBox var1 = this.ㅤࣲࣩࣶ;
        this.ㅤࣲࣩࣶ = null;
        ㅤࣹࣵࣵ var2 = this.ㅤࣹ࣪ࣵ();
        if (var1 != null && var2 != null) {
            String var3;
            if (!(var3 = var1.getValue().strip()).startsWith("http://") && !var3.startsWith("https://")) {
                this.ㅤࣦࣵࣥ(QuestScreenLang.ㅤࣩࣸࣸ.ㅤ࣮࣭ࣺ(), true);
            } else {
                var2.ㅤࣦࣵࣥ("url(\"" + var3.replace("\\", "\\\\").replace("\"", "\\\"") + "\")", QuestStyle.ㅤࣦࣵࣥ(var3));
            }
        }
    }

    @Override
    protected void ㅤࣦࣵࣥ(GuiGraphics var1, QuestBookStyle var2, ㅤࣰ࣭ࣼ var3, int var4, int var5, int var6) {
        this.ㅤࣰࣶࣷ();
        Font var15 = UIText.font();
        if (!this.ㅤࣲࣦࣨ.isEmpty()) {
            int var7 = var4 + this.ㅤࣩ࣭ࣨ();
            int var8 = var5 + this.ㅤ࣬ࣾࣨ();
            if (var6 == -600) {
                ㅤࣵࣽࣼ.ㅤࣺ࣬ࣾ(var1, var3, var7, var8, 13, 13);
            }

            ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var1, var7 + 3, var8 + 3, ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(true, var6 == -600));
        }

        int var16 = this.ㅤࣲ࣯ࣣ() + 2 + 14 + 2;

        for (int var17 = 0; var17 < this.ㅤࣽࣾࣴ.size(); var17++) {
            ㅤࣲࣩࣣ.ㅤ࣯ࣩࣥ var9 = (ㅤࣲࣩࣣ.ㅤ࣯ࣩࣥ)this.ㅤࣽࣾࣴ.get(var17);
            int var10 = this.ㅤࣦࣵࣥ(var9);
            boolean var11 = var6 == -101 - var17 && var10;
            int var12 = var4 + var9.x;
            int var13 = var5 + var9.y;
            switch (var9.action) {
                case 1:
                    QuestStyle var29;
                    int var30 = (var29 = ㅤࣰࣨࣧ.ㅤࣦࣵࣥ(ㅤ࣬ࣾࣨ[var9.arg])) != null && var29.ㅤࣦࣵࣥ().getColor() != null ? var29.ㅤࣦࣵࣥ().getColor().getValue() : 16777215;
                    ㅤࣶࣤ࣫.ㅤࣦࣵࣥ(var1, var12 - 1, var13 - 1, var12 + var9.w + 1, var13 + var9.h + 1, var11 ? var3.ㅤࣦࣨࣻ() : var3.ㅤ࣫ࣼࣴ());
                    ㅤࣶࣤ࣫.ㅤࣦࣵࣥ(var1, var12, var13, var12 + var9.w, var13 + var9.h, 0xFF000000 | var30);
                    if (!var10) {
                        ㅤࣶࣤ࣫.ㅤࣦࣵࣥ(var1, var12, var13, var12 + var9.w, var13 + var9.h, var3.ㅤࣩ࣭ࣨ() & 16777215 | -1879048192);
                    }
                    break;
                case 2:
                    ㅤࣹࣵࣵ var27;
                    boolean var28;
                    if (var28 = (var27 = this.ㅤࣹ࣪ࣵ()) != null && var27.ㅤࣺ࣬ࣾ(ㅤࣲࣦࣵ[var9.arg])) {
                        ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var1, var12, var13, var9.w, var9.h, true, var11);
                    } else {
                        ㅤࣵࣽࣼ.ㅤࣺ࣬ࣾ(var1, var12, var13, var9.w, var9.h, (boolean)var10, var11);
                    }

                    MutableComponent var25 = Component.literal(ㅤࣲ࣮ࣤ[var9.arg]).withStyle(ㅤࣶࣵࣤ[var9.arg]);
                    var10 = var28 ? ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(true) : ㅤࣵࣽࣼ.ㅤࣺ࣬ࣾ((boolean)var10);
                    var1.drawString(var15, var25, var12 + (var9.w - var15.width(var25)) / 2, UIText.centerY(var13, var9.h), var10, false);
                    break;
                default:
                    if (this.ㅤࣲࣩࣶ == null || var9.action == 8 || var9.y != var16) {
                        Component var14 = switch (var9.action) {
                            case 3 -> QuestScreenLang.ㅤࣽࣴ࣫.ㅤ࣮࣭ࣺ();
                            case 4 -> QuestScreenLang.ㅤࣰࣹࣽ.ㅤ࣮࣭ࣺ();
                            case 5 -> QuestScreenLang.ㅤࣧ࣬࣬.ㅤ࣮࣭ࣺ();
                            case 6 -> QuestScreenLang.ㅤࣹࣴࣥ.ㅤ࣮࣭ࣺ();
                            case 7 -> QuestScreenLang.ㅤࣲ࣬ࣳ.ㅤ࣮࣭ࣺ();
                            default -> QuestScreenLang.ㅤࣦ࣮࣪.ㅤ࣮࣭ࣺ();
                        };
                        ㅤࣵࣽࣼ.ㅤࣺ࣬ࣾ(var1, var12, var13, var9.w, var9.h, (boolean)var10, var11);
                        var1.drawString(var15, var14, var12 + 5, UIText.centerY(var13, var9.h), ㅤࣵࣽࣼ.ㅤࣺ࣬ࣾ((boolean)var10), false);
                    }
            }
        }

        if (this.ㅤࣲࣩࣶ != null) {
            int var18 = var5 + var16;
            int var20 = var4 + 2 + 4;
            int var23 = this.ㅤࣲ࣯ࣣ - 12 - 34;
            ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var1, var3, var20 + 1, var18 + 1, var23 - 2, 12, true);
            this.ㅤࣲࣩࣶ.setX(var20 + 3);
            this.ㅤࣲࣩࣶ.setY(UIText.centerY(var18, 14));
            this.ㅤࣲࣩࣶ.setWidth(var23 - 6);
            this.ㅤࣲࣩࣶ.setTextColor(var3.ㅤࣦࣨࣻ());
            this.ㅤࣲࣩࣶ.render(var1, 0, 0, 0.0F);
        }

        ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var1, var3, var4 + 2 + 4, var4 + this.ㅤࣲ࣯ࣣ - 2 - 4, var5 + this.ㅤࣲࣦࣻ() - 3);
        int var19 = var5 + this.ㅤࣲࣦࣻ - 6 - 14;
        boolean var21;
        Component var24 = (var21 = System.currentTimeMillis() < this.ㅤࣧࣥࣷ)
            ? this.ㅤࣹࣼࣵ
            : (this.ㅤ࣮ࣸࣥ >= 0 ? QuestScreenLang.ㅤࣦࣾࣽ.ㅤ࣮࣭ࣺ() : QuestScreenLang.ㅤࣰࣲࣲ.ㅤ࣮࣭ࣺ());
        int var26 = !var21 ? var3.ㅤ࣯ࣴ࣪() : (this.ㅤࣻࣵࣷ ? var3.ㅤ࣯࣫ࣼ() : var3.ㅤࣦࣨࣻ());
        ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var1, var3, var4 + 2 + 4, var4 + this.ㅤࣲ࣯ࣣ - 2 - 4, var19 - 1);
        var1.drawString(var15, ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var24, this.ㅤࣲ࣯ࣣ - 12), var4 + 2 + 4, UIText.centerY(var19 + 1, 14), var26, false);
    }

    @Override
    protected void ㅤࣺ࣬ࣾ(GuiGraphics var1, QuestBookStyle var2, ㅤࣰ࣭ࣼ var3, int var4, int var5, int var6) {
        if (this.ㅤ࣯ࣻࣽ != QuestEditQueue.version()) {
            this.ㅤ࣮ࣽࣨ();
        }

        this.ㅤ࣮ࣦࣦ.clear();
        Font var17 = UIText.font();
        int var7 = var4 + 2 + 4;
        int var8 = this.ㅤ࣭ࣩࣶ() - 2 - 8;
        int var9 = var5;
        var9 = ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var1, var3, QuestScreenLang.ㅤࣦࣩࣽ.ㅤ࣮࣭ࣺ(), var7, var9, var8);

        for (int var10 = 0; var10 < 3; var10++) {
            var1.drawString(var17, ㅤ࣬ࣻࣤ[var10].ㅤ࣮࣭ࣺ(), var7, var9, var3.ㅤ࣯ࣴ࣪(), false);
            var9 += 11;
            ㅤࣹࣵࣵ var11;
            (var11 = this.ㅤ࣬ࣨࣥ[var10]).ㅤࣦࣵࣥ(var3.ㅤࣦࣨࣻ(), var3.ㅤࣥࣼࣷ());
            int var12 = var11.ㅤࣦࣵࣥ(var8);
            ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var1, var3, var7, var9, var8, var12, var10 == this.ㅤ࣮ࣸࣥ);
            var11.ㅤࣦࣵࣥ(var1, var3, var7, var9, var8);
            this.ㅤ࣮ࣦࣦ.add(new ㅤࣲࣩࣣ.ㅤࣩࣸࣻ(var7 - var4, var9 - var5, var8, var12, (byte)1, var10));
            var9 += var12 + 4;
        }

        var9 = ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var1, var3, QuestScreenLang.ㅤࣷࣳࣵ.ㅤ࣮࣭ࣺ(), var7, var9, var8);
        if (this.ㅤࣱࣶࣳ) {
            var9 = ㅤࣵࣽࣼ.ㅤࣺ࣬ࣾ(var1, var3, QuestScreenLang.ㅤࣲ࣫ࣧ.ㅤ࣮࣭ࣺ(), var7, var9, var8);
        }

        if (this.ㅤࣩࣹࣴ.isEmpty()) {
            var9 = ㅤࣵࣽࣼ.ㅤࣺ࣬ࣾ(var1, var3, QuestScreenLang.ㅤ࣭ࣾࣷ.ㅤ࣮࣭ࣺ(), var7, var9, var8);
        }

        for (TaskRow var42 : this.ㅤࣩࣹࣴ) {
            var9 = this.ㅤࣦࣵࣥ(var1, var3, var42, var4, var5, var7, var9, var8, var6);
        }

        var9 = this.ㅤࣦࣵࣥ(var1, QuestScreenLang.ㅤࣦࣼࣼ.ㅤ࣮࣭ࣺ(), (byte)7, var4, var5, var7, var9, var6);
        var9 = ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var1, var3, QuestScreenLang.ㅤࣣࣵࣥ.ㅤ࣮࣭ࣺ(), var7, var9, var8);
        if (this.ㅤࣰ࣮ࣷ.isEmpty()) {
            var9 = ㅤࣵࣽࣼ.ㅤࣺ࣬ࣾ(var1, var3, QuestScreenLang.ㅤࣦࣻࣾ.ㅤ࣮࣭ࣺ(), var7, var9, var8);
        }

        for (RewardRow var43 : this.ㅤࣰ࣮ࣷ) {
            var9 = this.ㅤࣦࣵࣥ(var1, var3, var43, var4, var5, var7, var9, var8, var6);
        }

        var9 = this.ㅤࣦࣵࣥ(var1, QuestScreenLang.ㅤ࣮ࣦ࣫.ㅤ࣮࣭ࣺ(), (byte)9, var4, var5, var7, var9, var6);
        var9 = ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var1, var3, QuestScreenLang.ㅤ࣪ࣵࣻ.ㅤ࣮࣭ࣺ(), var7, var9, var8);
        if (this.ㅤ࣮ࣶࣹ.isEmpty()) {
            var9 = ㅤࣵࣽࣼ.ㅤࣺ࣬ࣾ(var1, var3, QuestScreenLang.ㅤࣱ࣭ࣣ.ㅤ࣮࣭ࣺ(), var7, var9, var8);
        }

        for (int var39 = 0; var39 < this.ㅤࣰࣨ࣪.length; var39++) {
            boolean var44 = this.ㅤࣺ࣯ࣤ.previous() != null && this.ㅤࣲࣴࣷ[var39] == this.ㅤࣺ࣯ࣤ.previous();
            var9 = this.ㅤࣦࣵࣥ(
                var1, var3, this.ㅤࣰࣨ࣪[var39], this.ㅤࣲࣴࣷ[var39] != null, var44, (byte)19, (byte)(var44 ? 18 : 11), var39, var4, var5, var7, var9, var8, var6
            );
        }

        var9 = this.ㅤࣦࣵࣥ(var1, QuestScreenLang.ㅤࣩࣣࣽ.ㅤ࣮࣭ࣺ(), (byte)12, var4, var5, var7, var9, var6);
        var9 = ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var1, var3, QuestScreenLang.ㅤ࣯ࣶࣴ.ㅤ࣮࣭ࣺ(), var7, var9, var8);
        if (this.ㅤࣰ࣪࣫.isEmpty()) {
            var9 = ㅤࣵࣽࣼ.ㅤࣺ࣬ࣾ(var1, var3, QuestScreenLang.ㅤࣻࣧࣧ.ㅤ࣮࣭ࣺ(), var7, var9, var8);
        }

        for (int var40 = 0; var40 < this.ㅤ࣫ࣻࣥ.length; var40++) {
            boolean var45 = this.ㅤࣰ࣪࣫.get(var40) == this.ㅤࣺ࣯ࣤ.next();
            var9 = this.ㅤࣦࣵࣥ(var1, var3, this.ㅤ࣫ࣻࣥ[var40], true, var45, (byte)20, (byte)(var45 ? 18 : 21), var40, var4, var5, var7, var9, var8, var6);
        }

        var9 = this.ㅤࣦࣵࣥ(var1, QuestScreenLang.ㅤࣺࣶࣻ.ㅤ࣮࣭ࣺ(), (byte)22, var4, var5, var7, var9, var6);
        var9 = ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var1, var3, QuestScreenLang.ㅤࣲ࣫ࣴ.ㅤ࣮࣭ࣺ(), var7, var9, var8);
        if (!this.ㅤࣺ࣯ࣤ.available() && !this.ㅤࣺ࣯ࣤ.member()) {
            var9 = ㅤࣵࣽࣼ.ㅤࣺ࣬ࣾ(var1, var3, QuestScreenLang.ㅤࣩࣽࣻ.ㅤ࣮࣭ࣺ(), var7, var9, var8) + 2;
        } else if (this.ㅤࣺ࣯ࣤ.member()) {
            var1.drawString(var17, this.ㅤࣹࣸࣸ, var7, var9, var3.ㅤࣦࣨࣻ(), false);
            var9 += 11;
            var9 = ㅤࣵࣽࣼ.ㅤࣺ࣬ࣾ(var1, var3, this.ㅤࣩࣷࣤ, var7, var9, var8) + 2;
            var9 = this.ㅤࣦࣵࣥ(var1, QuestScreenLang.ㅤࣶࣷ࣬.ㅤ࣮࣭ࣺ(), (byte)17, var4, var5, var7, var9, var6);
        } else {
            var9 = ㅤࣵࣽࣼ.ㅤࣺ࣬ࣾ(var1, var3, QuestScreenLang.ㅤࣵࣴࣧ.ㅤ࣮࣭ࣺ(), var7, var9, var8) + 2;
            var9 = this.ㅤࣦࣵࣥ(var1, QuestScreenLang.ㅤࣣࣤࣴ.ㅤ࣮࣭ࣺ(), (byte)16, var4, var5, var7, var9, var6);
        }

        var9 = ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var1, var3, QuestScreenLang.ㅤࣵ࣬ࣳ.ㅤ࣮࣭ࣺ(), var7, var9, var8);
        List var41 = QuestHot.FLAGS;
        int var46 = var8 / 2;
        int var47 = 0;

        for (int var13 = 0; var13 < var41.size(); var13++) {
            if (!((Flag)var41.get(var13)).method().equals("milestone")) {
                int var14 = var7 + var47 % 2 * var46;
                int var15 = var9 + var47 / 2 * 13;
                var47++;
                int var16 = this.ㅤ࣮ࣦࣦ.size();
                this.ㅤ࣮ࣦࣦ.add(new ㅤࣲࣩࣣ.ㅤࣩࣸࣻ(var14 - var4, var15 - var5, var46 - 4, 12, (byte)10, var13));
                if (var16 == var6) {
                    ㅤࣵࣽࣼ.ㅤࣺ࣬ࣾ(var1, var3, var14, var15, var46 - 4, 12);
                }

                ㅤࣦࣵࣥ(var1, var3, var14 + 1, var15 + 2, this.ㅤࣱ࣭ࣻ[var13]);
                var1.drawString(
                    var17, ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(((Flag)var41.get(var13)).label().ㅤ࣮࣭ࣺ(), var46 - 18), var14 + 13, UIText.centerY(var15, 12), var3.ㅤࣦࣨࣻ(), false
                );
            }
        }

        var9 += (var47 + 1) / 2 * 13 + 4;
        var9 = ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var1, var3, QuestScreenLang.ㅤࣰࣲࣸ.ㅤ࣮࣭ࣺ(), var7, var9, var8);
        int var48 = var7;
        var48 = this.ㅤࣦࣵࣥ(var1, QuestScreenLang.ㅤ࣭ࣸࣧ.ㅤ࣮࣭ࣺ(), (byte)13, true, (byte)0, var4, var5, var48, var9, var6);
        this.ㅤࣦࣵࣥ(var1, QuestScreenLang.ㅤࣤࣽࣤ.ㅤ࣮࣭ࣺ(), (byte)14, true, (byte)0, var4, var5, var48, var9, var6);
        Component var50 = this.ㅤࣺࣴࣽ ? QuestScreenLang.ㅤ࣭ࣷࣨ.ㅤ࣮࣭ࣺ() : QuestScreenLang.ㅤࣲࣵࣳ.ㅤ࣮࣭ࣺ();
        this.ㅤࣦࣵࣥ(var1, var50, (byte)15, true, (byte)1, var4, var5, var7 + var8 - var17.width(var50) - 10, var9, var6);
        var9 += 20;
        this.ㅤ࣫ࣸࣽ = var9 - var5;
        this.ㅤࣰࣥࣳ = Math.max(0, this.ㅤ࣫ࣸࣽ - this.ㅤࣰࣥࣳ());
        if (this.ㅤ࣭ࣤࣳ > this.ㅤࣰࣥࣳ) {
            this.ㅤ࣭ࣤࣳ = this.ㅤࣰࣥࣳ;
        }

        if (this.ㅤࣰࣹࣤ != null && this.ㅤࣶ࣬ࣽ >= 0 && this.ㅤࣶ࣬ࣽ < this.ㅤ࣮ࣦࣦ.size()) {
            ㅤࣲࣩࣣ.ㅤࣩࣸࣻ var51 = (ㅤࣲࣩࣣ.ㅤࣩࣸࣻ)this.ㅤ࣮ࣦࣦ.get(this.ㅤࣶ࣬ࣽ);
            this.ㅤࣰࣹࣤ.setX(var4 + var51.x + 3);
            this.ㅤࣰࣹࣤ.setY(UIText.centerY(var5 + var51.y, var51.h));
            this.ㅤࣰࣹࣤ.setWidth(var51.w - 6);
            this.ㅤࣰࣹࣤ.setTextColor(var3.ㅤࣦࣨࣻ());
            this.ㅤࣰࣹࣤ.render(var1, 0, 0, 0.0F);
        }
    }

    private Component ㅤࣦࣵࣥ(Quest var1, boolean var2) {
        ㅤࣰ࣭ࣼ var3 = ㅤࣰ࣭ࣼ.ㅤࣦࣵࣥ();
        MutableComponent var4 = Component.literal(ㅤࣱࣳࣴ.ㅤࣺ࣬ࣾ(var1).getString() + (var2 ? " \u2197" : ""))
            .withStyle(Style.EMPTY.withColor(var3.ㅤࣥࣼࣷ() & 16777215));
        return var1.chapter() == this.ㅤࣺࣦࣦ.chapter()
            ? var4
            : QuestScreenLang.ㅤࣰ࣯ࣤ.ㅤࣦࣵࣥ(var4, var1.chapter().ㅤࣲࣦࣻ().getString()).withStyle(Style.EMPTY.withColor(var3.ㅤ࣯ࣴ࣪() & 16777215));
    }

    private int ㅤࣦࣵࣥ(
        GuiGraphics var1,
        ㅤࣰ࣭ࣼ var2,
        Component var3,
        boolean var4,
        boolean var5,
        byte var6,
        byte var7,
        int var8,
        int var9,
        int var10,
        int var11,
        int var12,
        int var13,
        int var14
    ) {
        Font var15 = UIText.font();
        int var16 = var13 - 18 - (var5 ? var15.width(QuestScreenLang.ㅤࣶࣴࣤ.ㅤ࣮࣭ࣺ()) : 0);
        FormattedCharSequence var18 = ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var3, var16);
        var16 = var15.width(var18);
        int var17 = this.ㅤ࣮ࣦࣦ.size();
        this.ㅤ࣮ࣦࣦ.add(new ㅤࣲࣩࣣ.ㅤࣩࣸࣻ(var11 - var9, var12 - var10, var13 - 14, 12, (byte)(var4 ? var6 : 0), var8));
        var6 = this.ㅤ࣮ࣦࣦ.size();
        this.ㅤ࣮ࣦࣦ.add(new ㅤࣲࣩࣣ.ㅤࣩࣸࣻ(var11 + var13 - 12 - var9, var12 - var10, 12, 12, var7, var8));
        boolean var21;
        if (var21 = (var4 = var4 && var17 == var14) || var6 == var14) {
            ㅤࣵࣽࣼ.ㅤࣺ࣬ࣾ(var1, var2, var11, var12, var13, 12);
        }

        var1.drawString(var15, var18, var11 + 2, UIText.centerY(var12, 12), var2.ㅤࣦࣨࣻ(), false);
        if (var4) {
            ㅤࣵࣽࣼ.ㅤࣦࣨࣻ(var1, var11 + 2, var11 + 2 + var16, var12 + 11, var2.ㅤࣥࣼࣷ());
        }

        if (var5) {
            var1.drawString(var15, QuestScreenLang.ㅤࣶࣴࣤ.ㅤ࣮࣭ࣺ(), var11 + 6 + var16, UIText.centerY(var12, 12), var2.ㅤ࣯ࣴ࣪(), false);
        } else {
            ㅤࣵࣽࣼ.ㅤ࣯ࣴ࣪(var1, var11 + var13 - 10, var12 + 3, var6 == var14 ? var2.ㅤ࣯࣫ࣼ() : (var21 ? var2.ㅤ࣯ࣴ࣪() : var2.ㅤࣱࣳࣥ()));
        }

        return var12 + 13;
    }

    private int ㅤࣦࣵࣥ(GuiGraphics var1, Component var2, byte var3, int var4, int var5, int var6, int var7, int var8) {
        boolean var9 = var3 == 12 || var3 == 22 || var3 == 16 || var3 == 17;
        this.ㅤࣦࣵࣥ(var1, var2, var3, !this.ㅤࣱࣶࣳ || var9, (byte)0, var4, var5, var6, var7 + 1, var8);
        return var7 + 14 + 5;
    }

    private int ㅤࣦࣵࣥ(GuiGraphics var1, Component var2, byte var3, boolean var4, byte var5, int var6, int var7, int var8, int var9, int var10) {
        ㅤࣰ࣭ࣼ var11 = ㅤࣰ࣭ࣼ.ㅤࣦࣵࣥ();
        int var12 = UIText.font().width(var2) + 10;
        int var13 = this.ㅤ࣮ࣦࣦ.size();
        this.ㅤ࣮ࣦࣦ.add(new ㅤࣲࣩࣣ.ㅤࣩࣸࣻ(var8 - var6, var9 - var7, var12, 14, var4 ? var3 : 0, 0));
        int var14 = var4 && var13 == var10;
        if (var5 == 1 && this.ㅤࣺࣴࣽ) {
            var1.fill(var8, var9, var8 + var12, var9 + 14, var11.ㅤ࣫ࣼࣴ());
            var1.fill(var8 + 1, var9 + 1, var8 + var12 - 1, var9 + 14 - 1, var11.ㅤ࣯࣫ࣼ());
            if (var14) {
                ㅤࣵࣽࣼ.ㅤࣺ࣬ࣾ(var1, var11, var8 + 1, var9 + 1, var12 - 2, 12);
            }

            var14 = var11.ㅤ࣮࣭ࣺ() ? var11.ㅤࣩ࣭ࣨ() : var11.ㅤࣾࣼࣼ();
        } else {
            ㅤࣵࣽࣼ.ㅤࣺ࣬ࣾ(var1, var8, var9, var12, 14, var4, (boolean)var14);
            var14 = var5 == 1 ? var11.ㅤ࣯࣫ࣼ() : ㅤࣵࣽࣼ.ㅤࣺ࣬ࣾ(var4);
        }

        var1.drawString(UIText.font(), var2, var8 + 5, UIText.centerY(var9, 14), var14, false);
        return var8 + var12 + 2;
    }

    private int ㅤࣦࣵࣥ(GuiGraphics var1, ㅤࣰ࣭ࣼ var2, TaskRow var3, int var4, int var5, int var6, int var7, int var8, int var9) {
        Font var10 = UIText.font();
        boolean var11 = !this.ㅤࣱࣶࣳ;
        ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var1, var2, var6, var7 + 1, 18, 18);
        if (var3.live() != null) {
            QuestIconRenderer.ㅤࣦࣵࣥ(var1, var3.live().ㅤࣩࣴࣻ(), var6 + 1, var7 + 2, 16.0F, this.ㅤࣹࣳࣷ.ㅤࣥࣼࣷ());
        }

        int var12 = this.ㅤ࣮ࣦࣦ.size();
        if (var3.item()) {
            this.ㅤ࣮ࣦࣦ.add(new ㅤࣲࣩࣣ.ㅤࣩࣸࣻ(var6 - var4, var7 + 1 - var5, 18, 18, (byte)(var11 ? 3 : 0), var3.index()));
        }

        if (var12 == var9 && var3.item() && var11) {
            ㅤࣵࣽࣼ.ㅤࣺ࣬ࣾ(var1, var2, var6, var7 + 1, 18, 18);
        }

        int var14;
        var8 = (var14 = var6 + var8) - 12;
        var12 = this.ㅤ࣮ࣦࣦ.size();
        this.ㅤ࣮ࣦࣦ.add(new ㅤࣲࣩࣣ.ㅤࣩࣸࣻ(var8 - var4, var7 + 4 - var5, 12, 12, (byte)(var11 ? 6 : 0), var3.index()));
        ㅤࣵࣽࣼ.ㅤ࣯ࣴ࣪(var1, var8 + 2, var7 + 7, var12 == var9 && var11 ? var2.ㅤ࣯࣫ࣼ() : var2.ㅤ࣯ࣴ࣪());
        var8 -= 4;
        var8 = this.ㅤࣦࣵࣥ(var1, var2, QuestScreenLang.ㅤࣸ࣫ࣼ.ㅤ࣮࣭ࣺ(), var3.optional(), (byte)5, var3.index(), var11, var4, var5, var8, var7, var9);
        if (var3.item()) {
            var8 = this.ㅤࣦࣵࣥ(var1, var2, QuestScreenLang.ㅤࣩࣧࣧ.ㅤ࣮࣭ࣺ(), var3.consume(), (byte)4, var3.index(), var11, var4, var5, var8, var7, var9);
        }

        if (var3.amountIndex() >= 0) {
            var8 = this.ㅤࣦࣵࣥ(var1, var2, var3.count(), var3.amountIndex(), var4, var5, var8, var7, var9);
        }

        var4 = var8 - (var6 + 22) - 4;
        var1.drawString(var10, ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(this.ㅤࣩࣩࣦ[var3.index()], Math.max(10, var4)), var6 + 22, UIText.centerY(var7, 20), var2.ㅤࣦࣨࣻ(), false);
        return var7 + 20 + 1;
    }

    private int ㅤࣦࣵࣥ(GuiGraphics var1, ㅤࣰ࣭ࣼ var2, RewardRow var3, int var4, int var5, int var6, int var7, int var8, int var9) {
        Font var10 = UIText.font();
        boolean var11 = !this.ㅤࣱࣶࣳ;
        ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var1, var2, var6, var7 + 1, 18, 18);
        if (var3.live() != null) {
            QuestIconRenderer.ㅤࣦࣵࣥ(var1, var3.live().ㅤ࣬ࣾࣨ(), var6 + 1, var7 + 2, 16.0F, this.ㅤࣹࣳࣷ.ㅤࣥࣼࣷ());
        }

        if (var3.live() instanceof TableReward) {
            int var12 = this.ㅤ࣮ࣦࣦ.size();
            this.ㅤ࣮ࣦࣦ.add(new ㅤࣲࣩࣣ.ㅤࣩࣸࣻ(var6 - var4, var7 + 1 - var5, 18, 18, (byte)23, var3.index()));
            if (var12 == var9) {
                ㅤࣵࣽࣼ.ㅤࣺ࣬ࣾ(var1, var2, var6, var7 + 1, 18, 18);
            }
        }

        int var14 = var6 + var8 - 12;
        var8 = this.ㅤ࣮ࣦࣦ.size();
        this.ㅤ࣮ࣦࣦ.add(new ㅤࣲࣩࣣ.ㅤࣩࣸࣻ(var14 - var4, var7 + 4 - var5, 12, 12, (byte)(var11 ? 8 : 0), var3.index()));
        ㅤࣵࣽࣼ.ㅤ࣯ࣴ࣪(var1, var14 + 2, var7 + 7, var8 == var9 && var11 ? var2.ㅤ࣯࣫ࣼ() : var2.ㅤ࣯ࣴ࣪());
        var14 -= 4;
        if (var3.amountIndex() >= 0) {
            var14 = this.ㅤࣦࣵࣥ(var1, var2, var3.count(), var3.amountIndex(), var4, var5, var14, var7, var9);
        }

        var1.drawString(
            var10, ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(this.ㅤࣲ࣯ࣻ[var3.index()], Math.max(10, var14 - (var6 + 22) - 4)), var6 + 22, UIText.centerY(var7, 20), var2.ㅤࣦࣨࣻ(), false
        );
        return var7 + 20 + 1;
    }

    private static Component ㅤࣺ࣬ࣾ(Component var0) {
        ㅤࣰ࣭ࣼ var1;
        if ((var1 = ㅤࣰ࣭ࣼ.ㅤࣦࣵࣥ()).ㅤ࣮࣭ࣺ()) {
            return var0;
        }

        MutableComponent var2 = Component.empty();
        var0.visit((var2x, var3) -> {
            TextColor var4 = var2x.getColor();
            var2.append(Component.literal(var3).withStyle(var4 == null ? var2x : var2x.withColor(TextColor.fromRgb(var1.ㅤࣦࣵࣥ(var4.getValue()) & 16777215))));
            return Optional.empty();
        }, Style.EMPTY);
        return var2;
    }

    private static Component ㅤࣦࣵࣥ(RewardRow var0) {
        switch (var0.group()) {
            case "scaledReward":
                return QuestScreenLang.ㅤࣦࣥࣳ.ㅤࣦࣵࣥ(var0.name());
            case "easySubsidy":
                return QuestScreenLang.ㅤ࣮ࣸࣴ.ㅤࣦࣵࣥ(var0.name());
            case "normalSubsidy":
                return QuestScreenLang.ㅤࣦ࣯ࣽ.ㅤࣦࣵࣥ(var0.name());
            case "expertSubsidy":
                return QuestScreenLang.ㅤࣥࣷࣨ.ㅤࣦࣵࣥ(var0.name());
            default:
                return var0.name();
        }
    }

    private int ㅤࣦࣵࣥ(
        GuiGraphics var1, ㅤࣰ࣭ࣼ var2, Component var3, boolean var4, byte var5, int var6, boolean var7, int var8, int var9, int var10, int var11, int var12
    ) {
        int var13 = UIText.font().width(var3) + 16;
        var10 -= var13;
        int var14 = this.ㅤ࣮ࣦࣦ.size();
        this.ㅤ࣮ࣦࣦ.add(new ㅤࣲࣩࣣ.ㅤࣩࣸࣻ(var10 - var8, var11 + 3 - var9, var13, 14, var7 ? var5 : 0, var6));
        if (var14 == var12 && var7) {
            ㅤࣵࣽࣼ.ㅤࣺ࣬ࣾ(var1, var2, var10, var11 + 3, var13, 14);
        }

        ㅤࣦࣵࣥ(var1, var2, var10 + 2, var11 + 5, var4);
        var1.drawString(UIText.font(), var3, var10 + 14, UIText.centerY(var11 + 3, 14), var7 ? var2.ㅤࣦࣨࣻ() : var2.ㅤࣱࣳࣥ(), false);
        return var10 - 3;
    }

    private static void ㅤࣦࣵࣥ(GuiGraphics var0, ㅤࣰ࣭ࣼ var1, int var2, int var3, boolean var4) {
        ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var0, var1, var2, var3, true);
        if (var4) {
            ㅤࣶࣤ࣫.ㅤࣦࣵࣥ(var0, var2 + 2, var3 + 2, var2 + 10 - 2, var3 + 10 - 2, var1.ㅤࣧࣼࣤ());
        }
    }

    private int ㅤࣦࣵࣥ(GuiGraphics var1, ㅤࣰ࣭ࣼ var2, long var3, int var5, int var6, int var7, int var8, int var9, int var10) {
        byte var11 = 46;
        var8 -= var11;
        int var12 = this.ㅤ࣮ࣦࣦ.size();
        this.ㅤ࣮ࣦࣦ.add(new ㅤࣲࣩࣣ.ㅤࣩࣸࣻ(var8 - var6, var9 + 3 - var7, var11, 14, (byte)(this.ㅤࣱࣶࣳ ? 0 : 2), var5));
        ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var1, var2, var8 + 1, var9 + 4, var11 - 2, 12, var12 == this.ㅤࣶ࣬ࣽ);
        if (var12 != this.ㅤࣶ࣬ࣽ) {
            MutableComponent var13 = Component.literal("\u00d7" + var3);
            var1.drawString(
                UIText.font(), var13, var8 + var11 - 3 - UIText.font().width(var13), UIText.centerY(var9 + 3, 14), this.ㅤࣱࣶࣳ ? var2.ㅤࣱࣳࣥ() : var2.ㅤࣦࣨࣻ(), false
            );
            if (var12 == var10 && !this.ㅤࣱࣶࣳ) {
                ㅤࣵࣽࣼ.ㅤࣺ࣬ࣾ(var1, var2, var8 + 1, var9 + 4, var11 - 2, 12);
            }
        }

        return var8 - 3;
    }

    @Override
    protected int ㅤࣦࣵࣥ(int var1, int var2) {
        for (int var3 = 0; var3 < this.ㅤ࣮ࣦࣦ.size(); var3++) {
            ㅤࣲࣩࣣ.ㅤࣩࣸࣻ var4 = (ㅤࣲࣩࣣ.ㅤࣩࣸࣻ)this.ㅤ࣮ࣦࣦ.get(var3);
            if (ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var1, var2, var4.x, var4.y, var4.w, var4.h)) {
                return var3;
            }
        }

        return -1;
    }

    private int ㅤࣦࣵࣥ(ㅤࣲࣩࣣ.ㅤࣩࣸࣻ var1) {
        return this.getPositionX() + var1.x;
    }

    private int ㅤࣺ࣬ࣾ(ㅤࣲࣩࣣ.ㅤࣩࣸࣻ var1) {
        return this.getPositionY() + this.ㅤࣲࣦࣻ() - this.ㅤ࣭ࣤࣳ + var1.y;
    }

    @Override
    public boolean mouseClicked(double var1, double var3, int var5) {
        if (!this.isMouseOverElement(var1, var3)) {
            return false;
        }

        int var6 = (int)var1 - this.getPositionX();
        int var7 = (int)var3 - this.getPositionY();
        if (this.ㅤࣺ࣬ࣾ(var6, var7) > -100) {
            int var10000 = var7 >= this.ㅤࣲࣦࣻ() && var7 < this.ㅤ࣭ࣤࣳ() ? this.ㅤࣦࣵࣥ(var6, var7 - this.ㅤࣲࣦࣻ() + this.ㅤ࣭ࣤࣳ) : -1;
            var6 = var10000;
            ㅤࣲࣩࣣ.ㅤࣩࣸࣻ var8;
            if ((var8 = var10000 >= 0 ? (ㅤࣲࣩࣣ.ㅤࣩࣸࣻ)this.ㅤ࣮ࣦࣦ.get(var6) : null) == null || var8.action != 1) {
                this.ㅤ࣮࣭ࣺ(-1);
            }

            if (this.ㅤࣰࣹࣤ != null && var6 != this.ㅤࣶ࣬ࣽ) {
                this.ㅤࣶࣵࣤ();
            }

            if (this.ㅤࣲࣩࣶ != null && var7 > this.ㅤࣲ࣯ࣣ() + 2 + 14 + 2 + 14) {
                this.ㅤࣲࣩࣶ = null;
            }
        }

        return super.mouseClicked(var1, var3, var5);
    }

    @Override
    protected void ㅤࣦࣵࣥ(int var1, int var2, int var3, int var4) {
        ㅤࣲࣩࣣ.ㅤࣩࣸࣻ var5;
        if ((var5 = (ㅤࣲࣩࣣ.ㅤࣩࣸࣻ)this.ㅤ࣮ࣦࣦ.get(var1)).action != 0) {
            if (var5.action == 1) {
                this.ㅤ࣮࣭ࣺ(var5.arg);
                this.ㅤ࣬ࣨࣥ[var5.arg].ㅤࣺ࣬ࣾ(var3 - this.ㅤࣦࣵࣥ(var5), var4 - this.ㅤࣺ࣬ࣾ(var5));
            } else if (var2 == 0) {
                ㅤࣵࣽࣼ.ㅤࣦࣵࣥ();
                if (var5.action != 15) {
                    this.ㅤࣺࣴࣽ = false;
                }

                switch (var5.action) {
                    case 2:
                        this.ㅤ࣯ࣴ࣪(var1, var5.arg);
                        break;
                    case 3:
                        this.ㅤࣦࣵࣥ(var2x -> this.ㅤࣦࣵࣥ(QuestHot.replaceTaskItem(this.ㅤࣺࣦࣦ, var5.arg, var2x)));
                        break;
                    case 4:
                        this.ㅤࣦࣵࣥ(QuestHot.setTaskOption(this.ㅤࣺࣦࣦ, var5.arg, "consume", !this.ㅤ࣯ࣴ࣪(var5.arg).consume()));
                        break;
                    case 5:
                        this.ㅤࣦࣵࣥ(QuestHot.setTaskOption(this.ㅤࣺࣦࣦ, var5.arg, "optional", !this.ㅤ࣯ࣴ࣪(var5.arg).optional()));
                        break;
                    case 6:
                        this.ㅤࣦࣵࣥ(QuestHot.removeTask(this.ㅤࣺࣦࣦ, var5.arg));
                        break;
                    case 7:
                        this.ㅤ࣫ࣼࣴ();
                        ㅤࣽࣻࣴ.ㅤࣦࣵࣥ(
                            this.ㅤࣹࣳࣷ,
                            this,
                            QuestScreenLang.ㅤࣤࣨࣨ.ㅤ࣮࣭ࣺ(),
                            List.of(TaskKind.values()),
                            (var1x, var2x) -> QuestHot.addTask(this.ㅤࣺࣦࣦ, var1x, var2x),
                            this::ㅤࣺ࣬ࣾ
                        );
                        break;
                    case 8:
                        this.ㅤࣦࣵࣥ(QuestHot.removeReward(this.ㅤࣺࣦࣦ, var5.arg));
                        break;
                    case 9:
                        this.ㅤ࣫ࣼࣴ();
                        ㅤࣽࣻࣴ.ㅤࣦࣵࣥ(
                            this.ㅤࣹࣳࣷ,
                            this,
                            QuestScreenLang.ㅤࣲࣩࣷ.ㅤ࣮࣭ࣺ(),
                            List.of(RewardKind.values()),
                            (var1x, var2x) -> QuestHot.addReward(this.ㅤࣺࣦࣦ, var1x, var2x),
                            this::ㅤࣺ࣬ࣾ
                        );
                        break;
                    case 10:
                        this.ㅤࣦࣵࣥ(QuestHot.setFlag(this.ㅤࣺࣦࣦ, (Flag)QuestHot.FLAGS.get(var5.arg), !this.ㅤࣱ࣭ࣻ[var5.arg]));
                        break;
                    case 11:
                        QuestDependency var12;
                        if ((var12 = this.ㅤ࣮ࣶࣹ.get(var5.arg).target()) instanceof Quest || var12 instanceof QuestLink) {
                            this.ㅤࣦࣵࣥ(QuestHot.toggleDependency(this.ㅤࣺࣦࣦ, var12));
                        }
                        break;
                    case 12:
                        this.ㅤ࣫ࣼࣴ();
                        this.ㅤ࣭࣫࣫
                            .ㅤࣦࣵࣥ((byte)1, this.ㅤࣺࣦࣦ, this, QuestScreenLang.ㅤࣶࣽࣽ.ㅤ࣮࣭ࣺ(), var1x -> this.ㅤࣦࣵࣥ(QuestHot.toggleDependency(this.ㅤࣺࣦࣦ, var1x.ㅤࣺ࣬ࣾ())));
                        break;
                    case 13:
                        this.ㅤࣦࣵࣥ(QuestHot.openInEditor(this.ㅤࣺࣦࣦ));
                        break;
                    case 14:
                        this.ㅤ࣫ࣼࣴ();
                        this.ㅤ࣭࣫࣫.ㅤࣦࣵࣥ((byte)2, this.ㅤࣺࣦࣦ, this, QuestScreenLang.ㅤࣹࣼࣻ.ㅤ࣮࣭ࣺ(), null);
                        break;
                    case 15:
                        if (!this.ㅤࣺࣴࣽ) {
                            this.ㅤࣺࣴࣽ = true;
                            return;
                        }

                        this.ㅤ࣫ࣼࣴ();
                        this.ㅤࣦࣵࣥ(QuestHot.delete(Collections.singletonList(this.ㅤࣺࣦࣦ)));
                        this.ㅤࣹࣳࣷ.ㅤࣦࣨࣻ();
                        break;
                    case 16:
                        this.ㅤ࣫ࣼࣴ();
                        this.ㅤ࣭࣫࣫.ㅤࣦࣵࣥ((byte)5, this.ㅤࣺࣦࣦ, this, QuestScreenLang.ㅤࣹࣹ࣪.ㅤ࣮࣭ࣺ(), var1x -> this.ㅤࣦࣵࣥ(QuestHot.joinMainLine(this.ㅤࣺࣦࣦ, var1x.ㅤ࣫ࣼࣴ)));
                        break;
                    case 17:
                        this.ㅤࣦࣵࣥ(QuestHot.leaveMainLine(this.ㅤࣺࣦࣦ));
                    case 18:
                    default:
                        break;
                    case 19:
                        QuestDependency var9;
                        if ((var9 = this.ㅤ࣮ࣶࣹ.get(var5.arg).target()) instanceof Quest) {
                            Quest var10 = (Quest)var9;
                            this.ㅤࣦࣵࣥ(var10);
                        } else if (var9 instanceof QuestLink var11) {
                            this.ㅤࣦࣵࣥ(var11.target());
                        }
                        break;
                    case 20:
                        this.ㅤࣦࣵࣥ((Quest)this.ㅤࣰ࣪࣫.get(var5.arg));
                        break;
                    case 21:
                        Quest var8 = (Quest)this.ㅤࣰ࣪࣫.get(var5.arg);
                        this.ㅤࣦࣵࣥ(QuestHot.toggleDependency(var8, ㅤࣶ࣮ࣻ.ㅤࣦࣵࣥ(var8, this.ㅤࣺࣦࣦ)));
                        break;
                    case 22:
                        this.ㅤ࣫ࣼࣴ();
                        this.ㅤ࣭࣫࣫
                            .ㅤࣦࣵࣥ(
                                (byte)4,
                                this.ㅤࣺࣦࣦ,
                                this,
                                QuestScreenLang.ㅤࣩࣦࣧ.ㅤ࣮࣭ࣺ(),
                                var1x -> this.ㅤࣦࣵࣥ(QuestHot.toggleDependency(var1x.ㅤ࣫ࣼࣴ, ㅤࣶ࣮ࣻ.ㅤࣦࣵࣥ(var1x.ㅤ࣫ࣼࣴ, this.ㅤࣺࣦࣦ)))
                            );
                        break;
                    case 23:
                        Reward var6;
                        TableReward var7;
                        if ((var6 = this.ㅤࣰ࣮ࣷ.get(var5.arg).live()) instanceof TableReward && (var7 = (TableReward)var6).ㅤࣱࣳࣥ() != null) {
                            this.ㅤ࣫ࣼࣴ();
                            this.ㅤࣹࣳࣷ.ㅤࣦࣵࣥ(new ㅤࣲ࣪ࣴ(this.ㅤࣹࣳࣷ, this, var7.ㅤࣱࣳࣥ().ㅤ࣮࣭ࣺ(), this::ㅤࣺ࣬ࣾ));
                        }
                }

                this.ㅤ࣯ࣻࣽ = -1;
            }
        }
    }

    private TaskRow ㅤ࣯ࣴ࣪(int var1) {
        Iterator var2 = this.ㅤࣩࣹࣴ.iterator();

        while (var2.hasNext()) {
            TaskRow var3;
            if ((var3 = (TaskRow)var2.next()).index() == var1) {
                return var3;
            }
        }

        return this.ㅤࣩࣹࣴ.get(0);
    }

    private void ㅤࣦࣵࣥ(Consumer<Item> var1) {
        this.ㅤ࣫ࣼࣴ();
        this.ㅤࣹࣳࣷ.ㅤࣦࣵࣥ(new ㅤࣺࣼࣸ(this.ㅤࣹࣳࣷ, this, QuestScreenLang.ㅤࣱ࣫ࣴ.ㅤ࣮࣭ࣺ(), var1));
    }

    private void ㅤࣺ࣬ࣾ(Result var1) {
        this.ㅤࣦࣵࣥ(var1);
        this.ㅤ࣯ࣻࣽ = -1;
    }

    private void ㅤ࣯ࣴ࣪(int var1, int var2) {
        List var3 = QuestHot.amounts(this.ㅤࣺࣦࣦ);
        if (var2 >= 0 && var2 < var3.size()) {
            EditBox var4;
            (var4 = new EditBox(UIText.font(), 0, 0, 40, 9, Component.empty())).setBordered(false);
            var4.setMaxLength(12);
            var4.setFilter(var0 -> var0.chars().allMatch(Character::isDigit));
            var4.setValue(Long.toString(((Amount)var3.get(var2)).value()));
            var4.setFocused(true);
            var4.setCanLoseFocus(false);
            var4.moveCursorToEnd();
            var4.setHighlightPos(0);
            this.ㅤࣰࣹࣤ = var4;
            this.ㅤࣲ࣮ࣥ = var2;
            this.ㅤࣶ࣬ࣽ = var1;
            this.ㅤ࣮࣭ࣺ(-1);
        }
    }

    private void ㅤࣱࣳࣥ(int var1) {
        EditBox var2 = this.ㅤࣰࣹࣤ;
        if (this.ㅤࣰࣹࣤ != null) {
            long var3 = var2.getValue().isEmpty() ? 0L : Long.parseLong(var2.getValue());
            var2.setValue(Long.toString(Math.max(1L, var3 + (Screen.hasShiftDown() ? 10L * var1 : var1))));
            var2.moveCursorToEnd();
        }
    }

    private void ㅤࣶࣵࣤ() {
        EditBox var1 = this.ㅤࣰࣹࣤ;
        this.ㅤࣰࣹࣤ = null;
        this.ㅤࣶ࣬ࣽ = -1;
        if (var1 != null && !var1.getValue().isEmpty()) {
            this.ㅤࣦࣵࣥ(QuestHot.setAmount(this.ㅤࣺࣦࣦ, this.ㅤࣲ࣮ࣥ, Long.parseLong(var1.getValue())));
            this.ㅤ࣯ࣻࣽ = -1;
        }
    }

    public boolean mouseDragged(double var1, double var3, int var5, double var6, double var8) {
        ㅤࣹࣵࣵ var10;
        if ((var10 = this.ㅤࣹ࣪ࣵ()) != null && var5 == 0) {
            ObjectListIterator var11 = this.ㅤ࣮ࣦࣦ.iterator();

            while (var11.hasNext()) {
                ㅤࣲࣩࣣ.ㅤࣩࣸࣻ var12;
                if ((var12 = (ㅤࣲࣩࣣ.ㅤࣩࣸࣻ)var11.next()).action == 1 && var12.arg == this.ㅤ࣮ࣸࣥ) {
                    var10.ㅤ࣮࣭ࣺ((int)var1 - this.ㅤࣦࣵࣥ(var12), (int)var3 - this.ㅤࣺ࣬ࣾ(var12));
                    return true;
                }
            }
        }

        return super.mouseDragged(var1, var3, var5, var6, var8);
    }

    public boolean mouseReleased(double var1, double var3, int var5) {
        ㅤࣹࣵࣵ var6;
        if ((var6 = this.ㅤࣹ࣪ࣵ()) != null) {
            var6.ㅤࣲࣦࣻ();
        }

        return super.mouseReleased(var1, var3, var5);
    }

    public boolean keyPressed(int var1, int var2, int var3) {
        if (this.ㅤࣰࣹࣤ != null) {
            if (var1 == 257 || var1 == 335) {
                this.ㅤࣶࣵࣤ();
            } else if (var1 == 256) {
                this.ㅤࣰࣹࣤ = null;
                this.ㅤࣶ࣬ࣽ = -1;
            } else if (var1 == 265) {
                this.ㅤࣱࣳࣥ(1);
            } else if (var1 == 264) {
                this.ㅤࣱࣳࣥ(-1);
            } else {
                this.ㅤࣰࣹࣤ.keyPressed(var1, var2, var3);
            }

            return true;
        } else if (this.ㅤࣲࣩࣶ == null) {
            ㅤࣹࣵࣵ var4;
            if ((var4 = this.ㅤࣹ࣪ࣵ()) != null) {
                if (var1 == 256) {
                    this.ㅤ࣮࣭ࣺ(-1);
                    return true;
                }

                if (var1 == 258) {
                    this.ㅤ࣮࣭ࣺ((this.ㅤ࣮ࣸࣥ + (Screen.hasShiftDown() ? 2 : 1)) % 3);
                    return true;
                }

                if (var4.ㅤ࣮࣭ࣺ(var1)) {
                    return true;
                }

                if (var1 != 257 && var1 != 335) {
                    return true;
                }

                this.ㅤ࣮࣭ࣺ(this.ㅤ࣮ࣸࣥ + 1);
                return true;
            } else {
                if (Screen.hasControlDown() && !Screen.hasAltDown()) {
                    if (var1 == 90) {
                        this.ㅤࣦࣵࣥ(Screen.hasShiftDown() ? QuestHot.redo() : QuestHot.undo());
                        this.ㅤ࣯ࣻࣽ = -1;
                        return true;
                    }

                    if (var1 == 89) {
                        this.ㅤࣦࣵࣥ(QuestHot.redo());
                        this.ㅤ࣯ࣻࣽ = -1;
                        return true;
                    }
                }

                if (var1 == 256) {
                    this.ㅤ࣫ࣼࣴ();
                }

                return false;
            }
        } else {
            if (var1 == 257 || var1 == 335) {
                this.ㅤࣲ࣮ࣤ();
            } else if (var1 == 256) {
                this.ㅤࣲࣩࣶ = null;
            } else {
                this.ㅤࣲࣩࣶ.keyPressed(var1, var2, var3);
            }

            return true;
        }
    }

    public boolean charTyped(char var1, int var2) {
        if (this.ㅤࣰࣹࣤ != null) {
            this.ㅤࣰࣹࣤ.charTyped(var1, var2);
            return true;
        } else if (this.ㅤࣲࣩࣶ != null) {
            this.ㅤࣲࣩࣶ.charTyped(var1, var2);
            return true;
        } else {
            ㅤࣹࣵࣵ var3;
            return (var3 = this.ㅤࣹ࣪ࣵ()) != null && var3.ㅤࣦࣵࣥ(var1);
        }
    }

    @Override
    protected ItemStack ㅤࣦࣵࣥ(int var1, List<Component> var2) {
        if (var1 == -600) {
            QuestDependency var6;
            if (!this.ㅤࣲࣦࣨ.isEmpty() && (var6 = QuestHot.objectOf((String)this.ㅤࣲࣦࣨ.get(this.ㅤࣲࣦࣨ.size() - 1))) instanceof Quest) {
                Quest var7 = (Quest)var6;
                var2.add(QuestScreenLang.ㅤࣧࣴࣧ.ㅤࣦࣵࣥ(ㅤࣱࣳࣴ.ㅤࣺ࣬ࣾ(var7)));
            }

            return ItemStack.EMPTY;
        } else if (var1 >= 0 && var1 < this.ㅤ࣮ࣦࣦ.size()) {
            ㅤࣲࣩࣣ.ㅤࣩࣸࣻ var3;
            switch ((var3 = (ㅤࣲࣩࣣ.ㅤࣩࣸࣻ)this.ㅤ࣮ࣦࣦ.get(var1)).action) {
                case 2:
                    var2.add(QuestScreenLang.ㅤ࣯࣯ࣷ.ㅤ࣮࣭ࣺ());
                    break;
                case 3:
                    var2.add(QuestScreenLang.ㅤࣱ࣫ࣼ.ㅤ࣮࣭ࣺ());
                    Task var4;
                    ItemTask var5;
                    if ((var4 = this.ㅤ࣯ࣴ࣪(var3.arg).live()) instanceof ItemTask && (var5 = (ItemTask)var4).ㅤࣹ࣪ࣵ() != null) {
                        return new ItemStack(var5.ㅤࣹ࣪ࣵ());
                    }

                    return ItemStack.EMPTY;
                case 4:
                    var2.add(QuestScreenLang.ㅤࣦࣩࣧ.ㅤ࣮࣭ࣺ());
                    break;
                case 5:
                    var2.add(QuestScreenLang.ㅤࣹ࣭ࣴ.ㅤ࣮࣭ࣺ());
                    break;
                case 6:
                case 8:
                case 11:
                case 21:
                    var2.add(QuestScreenLang.ㅤࣶࣥ࣫.ㅤ࣮࣭ࣺ());
                case 7:
                case 9:
                case 10:
                case 12:
                case 13:
                case 14:
                case 15:
                case 16:
                case 17:
                case 22:
                default:
                    break;
                case 18:
                    var2.add(QuestScreenLang.ㅤࣣࣹࣵ.ㅤ࣮࣭ࣺ());
                    break;
                case 19:
                case 20:
                    var2.add(QuestScreenLang.ㅤࣲ࣮ࣺ.ㅤ࣮࣭ࣺ());
                    break;
                case 23:
                    var2.add(QuestScreenLang.ㅤࣹࣦࣳ.ㅤ࣮࣭ࣺ());
            }

            return ItemStack.EMPTY;
        } else {
            return ItemStack.EMPTY;
        }
    }

    record ㅤ࣯ࣩࣥ(int x, int y, int w, int h, byte action, int arg) {
        ㅤ࣯ࣩࣥ(int x, int y, int w, int h, byte action, int arg) {
            this.x = x;
            this.y = y;
            this.w = w;
            this.h = h;
            this.action = action;
            this.arg = arg;
        }
    }

    record ㅤࣩࣸࣻ(int x, int y, int w, int h, byte action, int arg) {
        ㅤࣩࣸࣻ(int x, int y, int w, int h, byte action, int arg) {
            this.x = x;
            this.y = y;
            this.w = w;
            this.h = h;
            this.action = action;
            this.arg = arg;
        }
    }
}
