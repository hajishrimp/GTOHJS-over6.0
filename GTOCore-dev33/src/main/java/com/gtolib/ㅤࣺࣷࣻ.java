package com.gtolib;

import com.gregtechceu.gtceu.uipro.ILayoutHost;
import com.gregtechceu.gtceu.uipro.ILocalUI;
import com.gregtechceu.gtceu.uipro.UIElement;
import com.gtocore.common.quest.hot.QuestHot;
import com.gtocore.common.quest.hot.QuestHotProgress;
import com.gtolib.api.quest.Quest;
import com.gtolib.api.quest.QuestBook;
import com.gtolib.api.quest.QuestChapter;
import com.gtolib.api.quest.QuestLink;
import com.gtolib.api.quest.QuestObject;
import com.gtolib.api.quest.task.Task;
import com.gtolib.quest.client.ClientQuestData;
import com.gtolib.quest.client.book.QuestBookSession;
import com.gtolib.quest.client.book.QuestBookStyle;
import com.gtolib.quest.client.book.QuestRefreshBar;
import com.lowdragmc.lowdraglib.gui.widget.Widget;
import com.mojang.blaze3d.platform.Window;
import com.mojang.blaze3d.vertex.PoseStack;
import dev.emi.emi.api.stack.EmiIngredient;
import dev.emi.emi.api.stack.EmiStackInteraction;
import dev.emi.emi.screen.EmiScreenManager;
import dev.vfyjxf.taffy.style.AlignContent;
import dev.vfyjxf.taffy.style.TaffyPosition;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectList;
import java.util.UUID;
import net.minecraft.Util;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.Nullable;

@OnlyIn(Dist.CLIENT)
public final class ㅤࣺࣷࣻ extends UIElement implements ILayoutHost, ILocalUI, ㅤࣰࣲ࣫ {
    static final int ㅤࣦࣵࣥ = 220;
    static final int ㅤࣺ࣬ࣾ = 230;
    static final int ㅤ࣮࣭ࣺ = 400;
    private static final int ㅤࣦࣨࣻ = 64;
    @Nullable
    private static ㅤࣱࣤࣸ ㅤ࣯ࣴ࣪;
    private final UUID ㅤࣱࣳࣥ;
    private int ㅤࣥࣼࣷ;
    private int ㅤࣹࣳࣷ;
    private final ㅤࣶ࣮ࣻ ㅤࣲ࣯ࣣ;
    private final ㅤࣲࣺࣽ ㅤࣲࣦࣻ;
    private final ㅤࣹࣷࣻ ㅤ࣭ࣤࣳ;
    private final ㅤࣾࣳࣼ ㅤࣰࣥࣳ;
    private final ㅤࣺࣷࣻ.ㅤࣩࣸࣻ ㅤ࣭ࣩࣶ;
    private final ㅤࣺࣷࣻ.ㅤࣩࣸࣻ ㅤࣹࣦ࣪;
    private final ㅤࣺࣷࣻ.ㅤࣩࣶࣤ ㅤࣲࣶࣥ;
    @Nullable
    private Quest ㅤࣩࣴࣻ;
    @Nullable
    private UIElement ㅤ࣮ࣽࣨ;
    @Nullable
    private UIElement ㅤࣹ࣪ࣵ;
    @Nullable
    private Screen ㅤ࣫ࣼࣴ;
    @Nullable
    private ㅤࣱࣤࣸ ㅤࣱࣾࣧ;
    private int ㅤࣰࣶࣷ = -1;
    private final ObjectArrayList<ㅤࣺࣷࣻ.ㅤ࣯ࣩࣥ> ㅤࣩ࣭ࣨ = new ObjectArrayList();
    private final ObjectArrayList<ㅤࣺࣷࣻ.ㅤ࣯ࣩࣥ> ㅤ࣬ࣾࣨ = new ObjectArrayList();
    @Nullable
    private ㅤࣺࣷࣻ.ㅤ࣯ࣩࣥ ㅤࣲ࣮ࣤ;
    @Nullable
    private QuestChapter ㅤࣶࣵࣤ;
    @Nullable
    private Quest ㅤࣲࣦࣵ;
    @Nullable
    private ㅤࣲࣩࣣ ㅤࣶࣾࣷ;

    public ㅤࣺࣷࣻ(int var1, int var2, UUID var3) {
        this.ㅤࣱࣳࣥ = var3;
        this.ㅤࣥࣼࣷ = var1;
        this.ㅤࣹࣳࣷ = var2;
        this.setClientSideWidget();
        this.layout(var2x -> var2x.size(var1, var2));
        this.ㅤࣲ࣯ࣣ = new ㅤࣶ࣮ࣻ(this);
        this.ㅤࣲࣦࣻ = new ㅤࣲࣺࣽ(this, var1, var2);
        this.ㅤࣲࣦࣻ.ㅤࣱࣳࣥ.layout(var0 -> var0.positionType(TaffyPosition.ABSOLUTE).left(0.0F).top(0.0F));
        this.ㅤ࣭ࣤࣳ = new ㅤࣹࣷࣻ(this, var2);
        this.ㅤࣰࣥࣳ = new ㅤࣾࣳࣼ(this, var2);
        this.ㅤ࣭ࣩࣶ = new ㅤࣺࣷࣻ.ㅤࣩࣸࣻ(this, var1, var2, 230, false);
        this.ㅤࣹࣦ࣪ = new ㅤࣺࣷࣻ.ㅤࣩࣸࣻ(this, var1, var2, 400, true);
        this.ㅤ࣭ࣩࣶ.setDisplay(false);
        this.ㅤࣹࣦ࣪.setDisplay(false);
        this.ㅤࣲࣶࣥ = new ㅤࣺࣷࣻ.ㅤࣩࣶࣤ(var1, var2);
        this.addChildren(new Widget[]{this.ㅤࣲࣦࣻ.ㅤࣱࣳࣥ, this.ㅤ࣭ࣤࣳ, this.ㅤࣰࣥࣳ, this.ㅤ࣭ࣩࣶ, this.ㅤࣹࣦ࣪, this.ㅤࣲࣶࣥ});
        this.ㅤ࣭ࣤࣳ.ㅤࣦࣵࣥ(true);
        this.ㅤࣰࣥࣳ.ㅤࣦࣵࣥ();
        this.ㅤࣱࣾࣧ = this.ㅤࣦࣵࣥ();
        this.ㅤࣰࣶࣷ = this.ㅤࣱࣾࣧ.ㅤࣲࣦࣻ();
    }

    public void ㅤࣦࣵࣥ(Screen var1) {
        this.ㅤ࣫ࣼࣴ = var1;
    }

    public static void ㅤ࣭ࣤࣳ() {
        ㅤ࣯ࣴ࣪ = null;
    }

    public void ㅤࣰࣥࣳ() {
        QuestChapter var1 = this.ㅤࣲࣦࣻ.ㅤࣦࣵࣥ();
        UIElement var2 = this.ㅤࣹ࣪ࣵ;
        ㅤࣲ࣫ࣷ var3;
        ㅤࣲ࣫ࣷ var4;
        if ((var4 = this.ㅤࣹ࣪ࣵ instanceof ㅤࣲ࣫ࣷ ? (var3 = (ㅤࣲ࣫ࣷ)var2) : null) == null) {
            this.ㅤ࣮࣭ࣺ();
        } else if (this.ㅤ࣮ࣽࣨ != null) {
            this.ㅤ࣭ࣩࣶ.removeWidget(this.ㅤ࣮ࣽࣨ);
            this.ㅤ࣮ࣽࣨ = null;
            this.ㅤࣩࣴࣻ = null;
            this.ㅤ࣭ࣩࣶ.setDisplay(false);
        }

        this.ㅤࣲࣦࣻ.ㅤࣦࣵࣥ(var1 == null ? null : var1.ㅤࣦࣨࣻ());
        this.ㅤ࣭ࣤࣳ.ㅤࣦࣵࣥ(true);
        this.ㅤࣰࣥࣳ.ㅤࣦࣵࣥ();
        this.ㅤࣱࣾࣧ = null;
        this.ㅤࣰࣶࣷ = -1;
        this.ㅤࣲ࣯ࣣ.ㅤࣰࣥࣳ();
        if (var4 != null && !var4.ㅤࣺ࣬ࣾ()) {
            this.ㅤࣦࣨࣻ();
        }
    }

    public void ㅤ࣭ࣩࣶ() {
        QuestChapter var1 = this.ㅤࣲࣦࣻ.ㅤࣦࣵࣥ();
        this.ㅤࣲࣦࣻ.ㅤࣦࣵࣥ(var1 == null ? null : var1.ㅤࣦࣨࣻ());
        if (this.ㅤࣩࣴࣻ != null && this.ㅤ࣮ࣽࣨ != null) {
            this.ㅤ࣮࣭ࣺ(this.ㅤࣩࣴࣻ);
        }

        this.ㅤࣱࣾࣧ = null;
        this.ㅤࣰࣶࣷ = -1;
    }

    ㅤࣶ࣮ࣻ ㅤࣹࣦ࣪() {
        return this.ㅤࣲ࣯ࣣ;
    }

    public void ㅤࣦࣵࣥ(int var1, int var2) {
        if (this.ㅤࣥࣼࣷ != var1 || this.ㅤࣹࣳࣷ != var2) {
            this.ㅤࣥࣼࣷ = var1;
            this.ㅤࣹࣳࣷ = var2;
            this.layout(var2x -> var2x.size(var1, var2));
            this.ㅤࣲࣦࣻ.ㅤࣦࣵࣥ(var1, var2);
            this.ㅤ࣭ࣤࣳ.ㅤࣦࣵࣥ(var2);
            this.ㅤࣰࣥࣳ.ㅤࣦࣵࣥ(var2);
            this.ㅤ࣭ࣩࣶ.ㅤࣦࣵࣥ(var1, var2);
            this.ㅤࣹࣦ࣪.ㅤࣦࣵࣥ(var1, var2);
            this.ㅤࣲࣶࣥ.ㅤࣦࣵࣥ(var1, var2);
            if (this.ㅤࣩࣴࣻ != null) {
                Quest var3 = this.ㅤࣩࣴࣻ;
                this.ㅤࣦࣨࣻ();
                this.ㅤ࣮࣭ࣺ(var3);
            }
        }
    }

    public void ㅤࣲࣶࣥ() {
        this.ㅤࣲ࣯ࣣ.ㅤࣦࣨࣻ();
        this.ㅤࣲࣦࣻ.ㅤ࣮࣭ࣺ();
    }

    public void ㅤࣦࣵࣥ(int var1) {
        if (QuestBook.isReady()) {
            if (var1 > 0 && var1 < QuestBook.ㅤ࣭ࣤࣳ()) {
                QuestObject var5;
                if ((var5 = QuestBook.ㅤࣦࣵࣥ(var1)) instanceof QuestChapter) {
                    QuestChapter var10 = (QuestChapter)var5;
                    this.ㅤ࣮࣭ࣺ();
                    this.ㅤࣦࣵࣥ(var10, null);
                    return;
                }

                if (var5 instanceof Quest var9) {
                    this.ㅤࣦࣵࣥ(var9);
                    return;
                }

                if (var5 instanceof Task var8) {
                    this.ㅤࣦࣵࣥ(var8.ㅤ࣬ࣻࣤ());
                    return;
                }
            }

            if (this.ㅤࣲࣦࣻ.ㅤࣦࣵࣥ() == null) {
                ObjectList var6 = QuestBook.chapters();
                int var2;
                if ((var2 = QuestBookSession.ㅤࣦࣵࣥ()) >= 0 && var2 < var6.size()) {
                    this.ㅤࣦࣵࣥ((QuestChapter)var6.get(var2), null);
                } else {
                    ㅤࣱࣤࣸ var7 = this.ㅤࣦࣵࣥ();

                    for (int var3 = 0; var3 < var6.size(); var3++) {
                        QuestChapter var4 = (QuestChapter)var6.get(var3);
                        if (ㅤࣱࣱ࣬.ㅤࣦࣵࣥ(var7, var4) && ㅤࣦࣵࣥ(var7, var4)) {
                            this.ㅤࣦࣵࣥ(var4, null);
                            return;
                        }
                    }

                    if (!var6.isEmpty()) {
                        this.ㅤࣦࣵࣥ((QuestChapter)var6.get(0), null);
                    }
                }
            }
        }
    }

    static boolean ㅤࣦࣵࣥ(ㅤࣱࣤࣸ var0, QuestChapter var1) {
        ObjectList var2 = var1.ㅤࣹࣳࣷ();

        for (int var3 = 0; var3 < var2.size(); var3++) {
            if (ㅤࣱࣱ࣬.ㅤࣦࣨࣻ(var0, (Quest)var2.get(var3))) {
                return true;
            }
        }

        ObjectList var6 = var1.ㅤ࣭ࣤࣳ();

        for (int var4 = 0; var4 < var6.size(); var4++) {
            Quest var5;
            if ((var5 = ((QuestLink)var6.get(var4)).target()) != null && ㅤࣱࣱ࣬.ㅤࣦࣨࣻ(var0, var5)) {
                return true;
            }
        }

        return false;
    }

    ㅤࣲࣺࣽ ㅤࣩࣴࣻ() {
        return this.ㅤࣲࣦࣻ;
    }

    @Nullable
    QuestChapter ㅤ࣮ࣽࣨ() {
        return this.ㅤࣲࣦࣻ.ㅤࣦࣵࣥ();
    }

    @Nullable
    Quest ㅤࣹ࣪ࣵ() {
        return this.ㅤࣩࣴࣻ;
    }

    boolean ㅤ࣫ࣼࣴ() {
        return this.ㅤࣩࣴࣻ != null;
    }

    int ㅤࣱࣾࣧ() {
        return this.ㅤ࣭ࣤࣳ.ㅤࣦࣵࣥ();
    }

    int ㅤࣰࣶࣷ() {
        return QuestBookStyle.ㅤࣦࣵࣥ().ㅤࣺࣶࣻ();
    }

    private boolean ㅤࣺ࣬ࣾ(int var1, int var2) {
        Minecraft var3;
        Window var4 = (var3 = Minecraft.getInstance()).getWindow();
        double var5 = var3.mouseHandler.xpos() * var4.getGuiScaledWidth() / var4.getScreenWidth();
        double var7 = var3.mouseHandler.ypos() * var4.getGuiScaledHeight() / var4.getScreenHeight();
        Object var9;
        EmiStackInteraction var10;
        EmiStackInteraction var12;
        return (
                        var12 = (var9 = this.getXEIIngredientOverMouse(var5, var7)) instanceof EmiStackInteraction
                            ? (var10 = (EmiStackInteraction)var9)
                            : (var9 instanceof EmiIngredient var11 ? new EmiStackInteraction(var11) : null)
                    )
                    != null
                && !var12.isEmpty()
            ? EmiScreenManager.stackInteraction(var12, var2x -> var2x.matchesKey(var1, var2))
            : false;
    }

    void ㅤࣦࣵࣥ(ㅤ࣯ࣤࣸ var1) {
        LocalPlayer var2;
        if ((var2 = Minecraft.getInstance().player) != null && var2.hasPermissions(2)) {
            ㅤࣲࣤ࣪ var6;
            if ((var6 = this.ㅤࣲࣦࣻ.ㅤࣺ࣬ࣾ()) != null) {
                double var4 = var6.ㅤࣺ࣬ࣾ().ㅤࣹࣳࣷ;
                int var7 = (int)Math.round((var1.ㅤࣶࣹࣳ + var1.ㅤࣺ࣪ࣼ) / var4);
                int var3 = (int)Math.round(var1.ㅤ࣯࣫ࣼ / var4);
                this.ㅤ࣮࣭ࣺ();
                this.ㅤࣦࣵࣥ(new ㅤࣣࣶࣵ(this, var1.ㅤ࣫ࣼࣴ, var7, var3));
            }
        }
    }

    public void ㅤࣦࣵࣥ(@Nullable String var1) {
        if (QuestBook.isReady()) {
            this.ㅤࣦࣵࣥ(new ㅤࣲ࣬ࣼ(this, var1));
        }
    }

    void ㅤࣩ࣭ࣨ() {
        this.ㅤࣲࣦࣻ.ㅤࣦࣵࣥ(true);
    }

    void ㅤ࣬ࣾࣨ() {
        this.ㅤ࣭ࣤࣳ.ㅤࣺ࣬ࣾ();
    }

    @Override
    public ㅤࣱࣤࣸ ㅤࣦࣵࣥ() {
        ㅤࣱࣤࣸ var1;
        if ((var1 = ClientQuestData.ㅤࣺ࣬ࣾ()) != null) {
            return var1;
        }

        var1 = ㅤ࣯ࣴ࣪;
        if (ㅤ࣯ࣴ࣪ == null) {
            ㅤ࣯ࣴ࣪ = var1 = new ㅤࣱࣤࣸ(Util.NIL_UUID);
        }

        return var1;
    }

    @Override
    public UUID ㅤࣺ࣬ࣾ() {
        return this.ㅤࣱࣳࣥ;
    }

    @Nullable
    @Override
    public ㅤ࣭ࣶࣩ ㅤࣹࣳࣷ() {
        return this.ㅤࣲ࣯ࣣ.ㅤ࣭ࣩࣶ();
    }

    @Override
    public boolean ㅤࣲ࣯ࣣ() {
        return this.ㅤࣲ࣯ࣣ.ㅤࣺ࣬ࣾ();
    }

    @Override
    public boolean ㅤࣲࣦࣻ() {
        return this.ㅤࣲ࣯ࣣ.ㅤࣱࣳࣥ();
    }

    @Override
    public void ㅤࣦࣵࣥ(Quest var1) {
        if (!this.ㅤࣲࣦࣻ.ㅤࣦࣵࣥ(var1)) {
            this.ㅤࣲࣦࣻ.ㅤࣦࣵࣥ(var1.chapter(), var1);
        } else {
            this.ㅤࣲࣦࣻ.ㅤࣦࣵࣥ(var1, true);
        }

        this.ㅤࣺ࣬ࣾ(var1);
    }

    @Override
    public void ㅤࣦࣵࣥ(QuestChapter var1, @Nullable Quest var2) {
        this.ㅤࣲࣦࣻ.ㅤࣦࣵࣥ(var1, var2);
    }

    void ㅤࣺ࣬ࣾ(Quest var1) {
        if (ㅤࣱࣱ࣬.ㅤࣦࣨࣻ(this.ㅤࣦࣵࣥ(), var1, this.ㅤࣥࣼࣷ())) {
            this.ㅤࣦࣨࣻ();
            this.ㅤ࣮࣭ࣺ(var1);
        }
    }

    private void ㅤ࣮࣭ࣺ(Quest var1) {
        if (this.ㅤ࣮ࣽࣨ != null) {
            this.ㅤ࣭ࣩࣶ.removeWidget(this.ㅤ࣮ࣽࣨ);
        }

        this.ㅤࣩࣴࣻ = var1;
        ㅤࣹࣣࣶ var2 = new ㅤࣹࣣࣶ(this, var1, this.ㅤࣲࣦࣻ.ㅤࣦࣵࣥ());
        this.ㅤ࣮ࣽࣨ = var2;
        this.ㅤ࣭ࣩࣶ.addChild(var2);
        this.ㅤ࣭ࣩࣶ.setDisplay(true);
    }

    @Override
    public void ㅤ࣮࣭ࣺ() {
        this.ㅤࣦࣨࣻ();
        if (this.ㅤ࣮ࣽࣨ != null) {
            this.ㅤ࣭ࣩࣶ.removeWidget(this.ㅤ࣮ࣽࣨ);
        }

        this.ㅤ࣮ࣽࣨ = null;
        this.ㅤࣩࣴࣻ = null;
        this.ㅤ࣭ࣩࣶ.setDisplay(false);
    }

    @Override
    public void ㅤࣦࣵࣥ(UIElement var1) {
        if (this.ㅤࣹ࣪ࣵ != null) {
            this.ㅤࣹࣦ࣪.removeWidget(this.ㅤࣹ࣪ࣵ);
        }

        this.ㅤࣹ࣪ࣵ = var1;
        this.ㅤࣹࣦ࣪.addChild(var1);
        this.ㅤࣹࣦ࣪.setDisplay(true);
    }

    @Override
    public void ㅤࣦࣨࣻ() {
        UIElement var1 = this.ㅤࣹ࣪ࣵ;
        if (this.ㅤࣹ࣪ࣵ instanceof ㅤࣲ࣫ࣷ) {
            ㅤࣲ࣫ࣷ var2;
            (var2 = (ㅤࣲ࣫ࣷ)var1).d_();
        }

        var1 = this.ㅤࣹ࣪ࣵ;
        ㅤࣲ࣫ࣷ var4;
        var1 = this.ㅤࣹ࣪ࣵ instanceof ㅤࣲ࣫ࣷ ? (var4 = (ㅤࣲ࣫ࣷ)var1).ㅤࣦࣵࣥ() : null;
        if (this.ㅤࣹ࣪ࣵ != null) {
            this.ㅤࣹࣦ࣪.removeWidget(this.ㅤࣹ࣪ࣵ);
        }

        this.ㅤࣹ࣪ࣵ = null;
        this.ㅤࣹࣦ࣪.setDisplay(false);
        if (var1 != null) {
            this.ㅤࣦࣵࣥ(var1);
        }
    }

    boolean ㅤࣲ࣮ࣤ() {
        return this.ㅤࣹ࣪ࣵ != null;
    }

    @Nullable
    private ㅤࣲࣩࣣ ㅤࣶࣵࣤ() {
        UIElement var1 = this.ㅤࣹ࣪ࣵ;

        while (var1 != null) {
            if (var1 instanceof ㅤࣲࣩࣣ) {
                ㅤࣲࣩࣣ var3;
                return var3 = (ㅤࣲࣩࣣ)var1;
            }

            ㅤࣲ࣫ࣷ var2;
            var1 = var1 instanceof ㅤࣲ࣫ࣷ ? (var2 = (ㅤࣲ࣫ࣷ)var1).ㅤࣦࣵࣥ() : null;
        }

        return null;
    }

    private void ㅤࣲࣦࣵ() {
        QuestChapter var1;
        if ((var1 = this.ㅤࣲࣦࣻ.ㅤࣦࣵࣥ()) != null && !this.ㅤࣲ࣯ࣣ.ㅤࣱࣳࣥ()) {
            ㅤࣲࣩࣣ var2 = this.ㅤࣶࣵࣤ();
            if (var1 != this.ㅤࣶࣵࣤ || this.ㅤࣩࣴࣻ != this.ㅤࣲࣦࣵ || var2 != this.ㅤࣶࣾࣷ) {
                this.ㅤࣶࣵࣤ = var1;
                this.ㅤࣲࣦࣵ = this.ㅤࣩࣴࣻ;
                this.ㅤࣶࣾࣷ = var2;
                ㅤࣺࣷࣻ.ㅤ࣯ࣩࣥ var3;
                if (!(var3 = new ㅤࣺࣷࣻ.ㅤ࣯ࣩࣥ(
                        var1.ㅤࣦࣨࣻ(),
                        this.ㅤࣩࣴࣻ == null ? null : this.ㅤࣩࣴࣻ.key(),
                        var2 == null ? null : var2.ㅤࣲࣶࣥ(),
                        var2 == null ? new ObjectArrayList() : var2.ㅤࣩࣴࣻ()
                    ))
                    .equals(this.ㅤࣲ࣮ࣤ)) {
                    if (this.ㅤࣲ࣮ࣤ != null) {
                        this.ㅤࣩ࣭ࣨ.add(this.ㅤࣲ࣮ࣤ);
                        if (this.ㅤࣩ࣭ࣨ.size() > 64) {
                            this.ㅤࣩ࣭ࣨ.remove(0);
                        }

                        this.ㅤ࣬ࣾࣨ.clear();
                    }

                    this.ㅤࣲ࣮ࣤ = var3;
                }
            }
        }
    }

    private void ㅤࣶࣾࣷ() {
        UIElement var1 = this.ㅤࣹ࣪ࣵ;
        if (this.ㅤࣹ࣪ࣵ != null) {
            this.ㅤࣹࣦ࣪.removeWidget(var1);
            this.ㅤࣹ࣪ࣵ = null;
            this.ㅤࣹࣦ࣪.setDisplay(false);

            while (var1 instanceof ㅤࣲ࣫ࣷ) {
                ㅤࣲ࣫ࣷ var2;
                (var2 = (ㅤࣲ࣫ࣷ)var1).d_();
                var1 = var2.ㅤࣦࣵࣥ();
            }
        }
    }

    void ㅤࣦࣵࣥ(boolean var1) {
        this.ㅤࣲࣦࣵ();
        ㅤࣺࣷࣻ.ㅤ࣯ࣩࣥ var2 = this.ㅤࣲ࣮ࣤ;
        if (this.ㅤࣲ࣮ࣤ != null) {
            if (!var1) {
                if (this.ㅤࣲ࣯ࣣ.ㅤࣥࣼࣷ()) {
                    return;
                }

                if (this.ㅤࣹ࣪ࣵ != null && this.ㅤࣹ࣪ࣵ != this.ㅤࣶࣵࣤ()) {
                    this.ㅤࣦࣨࣻ();
                    return;
                }
            }

            ObjectArrayList var3;
            ㅤࣺࣷࣻ.ㅤ࣯ࣩࣥ var11;
            if (!(var3 = var1 ? this.ㅤ࣬ࣾࣨ : this.ㅤࣩ࣭ࣨ).isEmpty()) {
                var11 = (ㅤࣺࣷࣻ.ㅤ࣯ࣩࣥ)var3.pop();
            } else {
                if (var1 || var2.detail == null && var2.edit == null) {
                    return;
                }

                var11 = new ㅤࣺࣷࣻ.ㅤ࣯ࣩࣥ(var2.chapter, null, null, new ObjectArrayList());
            }

            (var1 ? this.ㅤࣩ࣭ࣨ : this.ㅤ࣬ࣾࣨ).add(var2);
            this.ㅤࣶࣾࣷ();
            QuestChapter var5;
            QuestObject var7;
            if ((var7 = QuestBook.byKey(var11.chapter)) instanceof QuestChapter && (var5 = (QuestChapter)var7) != this.ㅤࣲࣦࣻ.ㅤࣦࣵࣥ()) {
                this.ㅤࣲࣦࣻ.ㅤࣦࣵࣥ(var5, null);
            }

            QuestObject var4;
            Quest var8;
            Quest var6 = var11.detail != null && (var4 = QuestBook.byKey(var11.detail)) instanceof Quest ? (var8 = var4) : null;
            QuestObject var9;
            Quest var10 = var11.edit != null && this.ㅤࣲ࣯ࣣ.ㅤࣺ࣬ࣾ() && (var9 = QuestBook.byKey(var11.edit)) instanceof Quest ? (var4 = (Quest)var9) : null;
            if (var6 == null) {
                this.ㅤ࣮࣭ࣺ();
            } else if (var6 != this.ㅤࣩࣴࣻ) {
                this.ㅤࣺ࣬ࣾ(var6);
            }

            if ((var4 = var10 != null ? var10 : var6) != null && this.ㅤࣲࣦࣻ.ㅤࣦࣵࣥ(var4)) {
                this.ㅤࣲࣦࣻ.ㅤࣦࣵࣥ(var4, true);
            }

            if (var10 != null) {
                this.ㅤࣦࣵࣥ(new ㅤࣲࣩࣣ(this, this.ㅤࣲ࣯ࣣ, var10, new ObjectArrayList(var11.trail)));
            }

            this.ㅤࣲ࣮ࣤ = null;
            this.ㅤࣶࣵࣤ = null;
            this.ㅤࣲࣦࣵ();
        }
    }

    @Override
    public int ㅤ࣯ࣴ࣪() {
        return this.ㅤࣥࣼࣷ;
    }

    @Override
    public int ㅤࣱࣳࣥ() {
        return this.ㅤࣹࣳࣷ;
    }

    @Override
    public long ㅤࣥࣼࣷ() {
        return System.currentTimeMillis();
    }

    private void ㅤࣺ࣬ࣾ(int var1) {
        ObjectList var2;
        int var3;
        if ((var3 = (var2 = QuestBook.chapters()).size()) != 0) {
            QuestChapter var4;
            int var5 = (var4 = this.ㅤࣲࣦࣻ.ㅤࣦࣵࣥ()) == null ? (var1 > 0 ? -1 : 0) : var4.ㅤࣲࣵࣴ();
            ㅤࣱࣤࣸ var6 = this.ㅤࣦࣵࣥ();

            for (int var7 = 1; var7 <= var3; var7++) {
                QuestChapter var8;
                if ((var8 = (QuestChapter)var2.get(Math.floorMod(var5 + var1 * var7, var3))) == var4) {
                    return;
                }

                if (ㅤࣱࣱ࣬.ㅤࣦࣵࣥ(var6, var8) && ㅤࣦࣵࣥ(var6, var8)) {
                    this.ㅤࣦࣵࣥ(var8, null);
                    return;
                }
            }
        }
    }

    private void ㅤ࣬ࣻࣤ() {
        if (this.ㅤ࣫ࣼࣴ != null) {
            this.ㅤ࣫ࣼࣴ.onClose();
        }
    }

    @OnlyIn(Dist.CLIENT)
    public boolean keyPressed(int var1, int var2, int var3) {
        if (QuestHotProgress.blocking()) {
            return true;
        }

        if (super.keyPressed(var1, var2, var3)) {
            return true;
        }

        if (var1 == 256) {
            if (this.ㅤࣹ࣪ࣵ != null) {
                this.ㅤࣦࣨࣻ();
                return true;
            } else if (this.ㅤࣲ࣯ࣣ.ㅤࣥࣼࣷ()) {
                return true;
            } else if (this.ㅤࣩࣴࣻ != null) {
                this.ㅤ࣮࣭ࣺ();
                return true;
            } else {
                return false;
            }
        } else if (this.ㅤࣹ࣪ࣵ != null || !this.ㅤࣲ࣯ࣣ.ㅤࣺ࣬ࣾ() || !Screen.hasControlDown() || Screen.hasAltDown() || var1 != 90 && var1 != 89) {
            if (var1 == 70 && Screen.hasControlDown() && !Screen.hasShiftDown() && !Screen.hasAltDown()) {
                this.ㅤࣦࣵࣥ((String)null);
                return true;
            }

            Options var5 = Minecraft.getInstance().options;
            boolean var4 = this.ㅤࣹ࣪ࣵ == null && this.ㅤࣩࣴࣻ == null;
            boolean var6 = var5.keyUp.matches(var1, var2)
                || var5.keyDown.matches(var1, var2)
                || var5.keyLeft.matches(var1, var2)
                || var5.keyRight.matches(var1, var2);
            if ((!var4 || !var6) && this.ㅤࣺ࣬ࣾ(var1, var2)) {
                return true;
            }

            if (!var4) {
                return false;
            }

            if (var6) {
                return true;
            }

            switch (var1) {
                case 32:
                    this.ㅤࣲࣦࣻ.ㅤࣦࣵࣥ(this.ㅤࣲࣦࣻ.ㅤࣱࣳࣥ.scale(), true);
                    return true;
                case 45:
                case 333:
                    this.ㅤࣲࣦࣻ.ㅤࣦࣵࣥ(-1);
                    return true;
                case 48:
                case 320:
                    this.ㅤࣲࣦࣻ.ㅤࣦࣨࣻ();
                    return true;
                case 61:
                case 334:
                    this.ㅤࣲࣦࣻ.ㅤࣦࣵࣥ(1);
                    return true;
                case 258:
                    this.ㅤࣺ࣬ࣾ(Screen.hasShiftDown() ? -1 : 1);
                    return true;
                default:
                    return false;
            }
        } else {
            this.ㅤࣲ࣯ࣣ.ㅤࣦࣵࣥ(var1 != 89 && !Screen.hasShiftDown() ? QuestHot.undo() : QuestHot.redo());
            return true;
        }
    }

    @OnlyIn(Dist.CLIENT)
    public void drawInBackground(GuiGraphics var1, int var2, int var3, float var4) {
        super.drawInBackground(var1, var2, var3, var4);
        if (this.ㅤࣲ࣯ࣣ.ㅤࣦࣵࣥ(var1, this.ㅤ࣭ࣤࣳ.ㅤࣦࣵࣥ(), this.ㅤࣥࣼࣷ - this.ㅤࣰࣶࣷ()) == 0 && QuestHotProgress.active() && !QuestHotProgress.blocking()) {
            QuestRefreshBar.drawCorner(var1, this.ㅤࣥࣼࣷ);
        }
    }

    @OnlyIn(Dist.CLIENT)
    public void updateScreen() {
        super.updateScreen();
        ㅤࣱࣤࣸ var1;
        boolean var2 = (var1 = this.ㅤࣦࣵࣥ()) != this.ㅤࣱࣾࣧ || var1.ㅤࣲࣦࣻ() != this.ㅤࣰࣶࣷ;
        this.ㅤࣱࣾࣧ = var1;
        this.ㅤࣰࣶࣷ = var1.ㅤࣲࣦࣻ();
        this.ㅤࣲࣦࣵ();
        this.ㅤࣲࣦࣻ.ㅤࣺ࣬ࣾ(false);
        if (var2) {
            this.ㅤ࣭ࣤࣳ.ㅤࣦࣵࣥ(false);
            this.ㅤࣰࣥࣳ.ㅤࣦࣵࣥ();
        }
    }

    @OnlyIn(Dist.CLIENT)
    public boolean mouseClicked(double var1, double var3, int var5) {
        if (QuestHotProgress.blocking()) {
            return true;
        }

        if (var5 != 3 && var5 != 4) {
            return super.mouseClicked(var1, var3, var5);
        }

        this.ㅤࣦࣵࣥ(var5 == 4);
        return true;
    }

    @OnlyIn(Dist.CLIENT)
    public boolean mouseReleased(double var1, double var3, int var5) {
        return QuestHotProgress.blocking() || super.mouseReleased(var1, var3, var5);
    }

    @OnlyIn(Dist.CLIENT)
    public boolean mouseDragged(double var1, double var3, int var5, double var6, double var8) {
        return QuestHotProgress.blocking() || super.mouseDragged(var1, var3, var5, var6, var8);
    }

    @OnlyIn(Dist.CLIENT)
    public boolean mouseWheelMove(double var1, double var3, double var5) {
        return QuestHotProgress.blocking() || super.mouseWheelMove(var1, var3, var5);
    }

    public void onContentResized(Widget var1) {
    }

    @OnlyIn(Dist.CLIENT)
    static final class ㅤࣩࣶࣤ extends UIElement {
        ㅤࣩࣶࣤ(int var1, int var2) {
            this.layout(var2x -> var2x.positionType(TaffyPosition.ABSOLUTE).left(0.0F).top(0.0F).size(var1, var2));
        }

        void ㅤࣦࣵࣥ(int var1, int var2) {
            this.layout(var2x -> var2x.size(var1, var2));
        }

        public boolean isMouseOverElement(double var1, double var3) {
            return QuestHotProgress.blocking() && super.isMouseOverElement(var1, var3);
        }

        @OnlyIn(Dist.CLIENT)
        public void drawInBackground(GuiGraphics var1, int var2, int var3, float var4) {
            if (QuestHotProgress.blocking()) {
                QuestRefreshBar.ㅤࣦࣵࣥ(var1, this.getSizeWidth(), this.getSizeHeight());
            }
        }

        @OnlyIn(Dist.CLIENT)
        public boolean mouseClicked(double var1, double var3, int var5) {
            return QuestHotProgress.blocking();
        }

        @OnlyIn(Dist.CLIENT)
        public boolean mouseReleased(double var1, double var3, int var5) {
            return QuestHotProgress.blocking();
        }

        @OnlyIn(Dist.CLIENT)
        public boolean mouseDragged(double var1, double var3, int var5, double var6, double var8) {
            return QuestHotProgress.blocking();
        }

        @OnlyIn(Dist.CLIENT)
        public boolean mouseWheelMove(double var1, double var3, double var5) {
            return QuestHotProgress.blocking();
        }
    }

    record ㅤ࣯ࣩࣥ(String chapter, @Nullable String detail, @Nullable String edit, ObjectArrayList<String> trail) {
        ㅤ࣯ࣩࣥ(String chapter, String detail, String edit, ObjectArrayList<String> trail) {
            this.chapter = chapter;
            this.detail = detail;
            this.edit = edit;
            this.trail = trail;
        }
    }

    @OnlyIn(Dist.CLIENT)
    static final class ㅤࣩࣸࣻ extends UIElement {
        private final ㅤࣺࣷࣻ ㅤࣦࣵࣥ;
        private final int ㅤࣺ࣬ࣾ;
        private final boolean ㅤ࣮࣭ࣺ;

        ㅤࣩࣸࣻ(ㅤࣺࣷࣻ var1, int var2, int var3, int var4, boolean var5) {
            this.ㅤࣦࣵࣥ = var1;
            this.ㅤࣺ࣬ࣾ = var4;
            this.ㅤ࣮࣭ࣺ = var5;
            this.layout(
                var2x -> var2x.positionType(TaffyPosition.ABSOLUTE)
                    .left(0.0F)
                    .top(0.0F)
                    .size(var2, var3)
                    .column()
                    .justifyContent(AlignContent.CENTER)
                    .alignCenter()
            );
        }

        void ㅤࣦࣵࣥ(int var1, int var2) {
            this.layout(var2x -> var2x.size(var1, var2));
        }

        private int ㅤࣦࣵࣥ() {
            return this.ㅤ࣮࣭ࣺ && this.ㅤࣦࣵࣥ.ㅤ࣫ࣼࣴ() ? ㅤࣰ࣭ࣼ.ㅤࣦࣵࣥ().ㅤ࣬ࣻࣤ() : QuestBookStyle.ㅤࣦࣵࣥ().ㅤࣩࣴࣻ();
        }

        public boolean isMouseOverElement(double var1, double var3) {
            return this.isVisible() && super.isMouseOverElement(var1, var3);
        }

        private boolean ㅤࣦࣵࣥ(double var1, double var3) {
            for (int var5 = this.widgets.size() - 1; var5 >= 0; var5--) {
                Widget var6;
                if ((var6 = (Widget)this.widgets.get(var5)).isVisible() && var6.isMouseOverElement(var1, var3)) {
                    return true;
                }
            }

            return false;
        }

        @OnlyIn(Dist.CLIENT)
        public void drawInBackground(GuiGraphics var1, int var2, int var3, float var4) {
            PoseStack var5;
            (var5 = var1.pose()).pushPose();
            var5.translate(0.0F, 0.0F, this.ㅤࣺ࣬ࣾ);
            ㅤࣶࣤ࣫.ㅤࣦࣵࣥ(
                var1,
                this.getPositionX(),
                this.getPositionY(),
                this.getPositionX() + this.getSizeWidth(),
                this.getPositionY() + this.getSizeHeight(),
                this.ㅤࣦࣵࣥ()
            );
            var1.flush();
            super.drawInBackground(var1, var2, var3, var4);
            var5.popPose();
        }

        @OnlyIn(Dist.CLIENT)
        public void drawInForeground(GuiGraphics var1, int var2, int var3, float var4) {
            PoseStack var5;
            (var5 = var1.pose()).pushPose();
            var5.translate(0.0F, 0.0F, this.ㅤࣺ࣬ࣾ);
            super.drawInForeground(var1, var2, var3, var4);
            var5.popPose();
        }

        @Nullable
        public Object getXEIIngredientOverMouse(double var1, double var3) {
            return !this.ㅤ࣮࣭ࣺ && this.ㅤࣦࣵࣥ.ㅤࣲ࣮ࣤ() ? null : super.getXEIIngredientOverMouse(var1, var3);
        }

        @OnlyIn(Dist.CLIENT)
        public boolean mouseClicked(double var1, double var3, int var5) {
            if (!this.isVisible() || !this.isActive()) {
                return false;
            }

            if (super.mouseClicked(var1, var3, var5)) {
                return true;
            }

            if (!this.ㅤࣦࣵࣥ(var1, var3)) {
                if (this.ㅤ࣮࣭ࣺ) {
                    this.ㅤࣦࣵࣥ.ㅤࣦࣨࣻ();
                } else {
                    this.ㅤࣦࣵࣥ.ㅤ࣮࣭ࣺ();
                }
            }

            return true;
        }

        @OnlyIn(Dist.CLIENT)
        public boolean mouseReleased(double var1, double var3, int var5) {
            if (this.isVisible() && this.isActive()) {
                super.mouseReleased(var1, var3, var5);
                return true;
            } else {
                return false;
            }
        }

        @OnlyIn(Dist.CLIENT)
        public boolean mouseDragged(double var1, double var3, int var5, double var6, double var8) {
            if (this.isVisible() && this.isActive()) {
                super.mouseDragged(var1, var3, var5, var6, var8);
                return true;
            } else {
                return false;
            }
        }

        @OnlyIn(Dist.CLIENT)
        public boolean mouseWheelMove(double var1, double var3, double var5) {
            if (this.isVisible() && this.isActive()) {
                super.mouseWheelMove(var1, var3, var5);
                return true;
            } else {
                return false;
            }
        }
    }
}
