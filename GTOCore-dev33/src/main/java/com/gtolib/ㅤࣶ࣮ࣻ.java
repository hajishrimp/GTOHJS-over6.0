package com.gtolib;

import com.gregtechceu.gtceu.uipro.UIElement;
import com.gregtechceu.gtceu.uipro.canvas.CanvasItem;
import com.gregtechceu.gtceu.uipro.canvas.CanvasLayer;
import com.gregtechceu.gtceu.uipro.canvas.CanvasPainter;
import com.gregtechceu.gtceu.uipro.render.UIText;
import com.gto.fastcollection.fastutil.O2OOpenCacheHashMap;
import com.gto.fastcollection.fastutil.OpenCacheHashSet;
import com.gtocore.common.quest.hot.QuestEditQueue;
import com.gtocore.common.quest.hot.QuestHot;
import com.gtocore.common.quest.hot.QuestHotConfig;
import com.gtocore.common.quest.hot.QuestHotProgress;
import com.gtocore.common.quest.hot.QuestEdits.Op;
import com.gtocore.common.quest.hot.QuestHot.DependencyCheck;
import com.gtocore.common.quest.hot.QuestHot.Placement;
import com.gtocore.common.quest.hot.QuestHot.Result;
import com.gtolib.api.quest.Quest;
import com.gtolib.api.quest.QuestChapter;
import com.gtolib.api.quest.QuestDependency;
import com.gtolib.api.quest.QuestLang;
import com.gtolib.api.quest.QuestLink;
import com.gtolib.api.quest.QuestLive;
import com.gtolib.api.quest.QuestScreenLang;
import com.gtolib.quest.QuestNetwork;
import com.gtolib.quest.client.book.QuestBookSession;
import com.gtolib.quest.client.book.QuestBookStyle;
import com.mojang.blaze3d.platform.Window;
import com.mojang.blaze3d.vertex.PoseStack;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;
import net.minecraft.ChatFormatting;
import net.minecraft.Util;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.world.item.Item;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.Nullable;

@OnlyIn(Dist.CLIENT)
final class ㅤࣶ࣮ࣻ implements ㅤ࣭ࣶࣩ {
    private static final float ㅤࣱࣳࣥ = 0.5F;
    private static final float ㅤࣥࣼࣷ = 0.01F;
    private static final long ㅤࣹࣳࣷ = 6000L;
    private static final long ㅤࣲ࣯ࣣ = 350L;
    private static final int ㅤࣲࣦࣻ = 6;
    private static final int ㅤ࣭ࣤࣳ = 10;
    private static final int ㅤࣰࣥࣳ = 14;
    private static final int ㅤ࣭ࣩࣶ = 28;
    private static final int ㅤࣹࣦ࣪ = 16;
    private static final int ㅤࣲࣶࣥ = 2;
    private static final int ㅤࣩࣴࣻ = 5;
    private static final int ㅤ࣮ࣽࣨ = -1879048192;
    private static final byte ㅤࣹ࣪ࣵ = 0;
    private static final byte ㅤ࣫ࣼࣴ = 1;
    private static final byte ㅤࣱࣾࣧ = 2;
    private static final byte ㅤࣰࣶࣷ = 3;
    private static final byte ㅤࣩ࣭ࣨ = 4;
    static final byte ㅤࣦࣵࣥ = 1;
    static final byte ㅤࣺ࣬ࣾ = 2;
    static final byte ㅤ࣮࣭ࣺ = 3;
    static final byte ㅤࣦࣨࣻ = 4;
    static final byte ㅤ࣯ࣴ࣪ = 5;
    private static final byte ㅤ࣬ࣾࣨ = 0;
    private static final byte ㅤࣲ࣮ࣤ = 0;
    private static final byte ㅤࣶࣵࣤ = 1;
    private static final byte ㅤࣲࣦࣵ = 2;
    private static final byte ㅤࣶࣾࣷ = 3;
    final ㅤࣺࣷࣻ ㅤ࣬ࣻࣤ;
    private final ObjectArrayList<ㅤࣶ࣮ࣻ.ㅤ࣯ࣩࣥ> ㅤࣶࣻࣧ = new ObjectArrayList();
    private final ObjectArrayList<ㅤ࣯ࣤࣸ> ㅤࣳࣥࣸ = new ObjectArrayList();
    @Nullable
    private ㅤࣲࣤ࣪ ㅤࣺ࣪ࣼ;
    private int ㅤࣶࣹࣳ;
    private int ㅤ࣯࣫ࣼ = -1;
    byte ㅤࣣࣻ࣬ = 0;
    @Nullable
    ㅤ࣯ࣤࣸ ㅤࣩࣨࣴ;
    @Nullable
    ㅤ࣯ࣤࣸ ㅤ࣮࣮ࣷ;
    boolean ㅤࣲࣹ࣬;
    private boolean ㅤࣾࣼࣼ;
    private int ㅤ࣮ࣩࣳ;
    float ㅤࣥࣨࣻ;
    float ㅤ࣯ࣸࣨ;
    float ㅤࣼࣨࣽ;
    float ㅤࣣࣸࣴ;
    final float[] ㅤࣦࣻࣧ = new float[6];
    @Nullable
    private ㅤࣶ࣮ࣻ.ㅤ࣯ࣩࣥ ㅤࣲ࣮࣭;
    private long ㅤࣧࣼࣤ;
    byte ㅤࣰࣹࣳ;
    @Nullable
    Quest ㅤࣲࣺ࣬;
    private String ㅤࣰࣱࣽ = "";
    @Nullable
    private UIElement ㅤ࣪ࣴ࣪;
    @Nullable
    private Consumer<ㅤ࣯ࣤࣸ> ㅤࣲࣵࣴ;
    private Component ㅤࣰࣦࣸ = Component.empty();
    @Nullable
    private ㅤ࣯ࣤࣸ ㅤࣣࣾࣤ;
    private byte ㅤࣶࣶ࣫ = -1;
    private int ㅤࣴ࣫ࣧ = -1;
    private byte ㅤ࣭ࣺࣧ;
    private Component ㅤࣱࣲࣼ = Component.empty();
    private Component ㅤࣲ࣭࣫ = Component.empty();
    private boolean ㅤࣹࣴࣼ;
    private long ㅤࣦ࣯࣫;
    private int ㅤ࣭ࣵࣥ;
    private boolean ㅤࣴࣽࣽ;
    private long ㅤࣹࣸࣾ;
    private long ㅤ࣭࣫࣫ = -9223372036854775808L;
    private int ㅤࣹࣷ࣪ = -1;
    private int ㅤࣲࣦࣨ;
    private FormattedCharSequence ㅤࣺࣦࣦ = FormattedCharSequence.EMPTY;
    private FormattedCharSequence ㅤ࣬ࣨࣥ = FormattedCharSequence.EMPTY;
    private int ㅤ࣮ࣸࣥ;
    private int ㅤ࣮ࣦࣦ;
    private int ㅤࣽࣾࣴ = -1;
    private int ㅤ࣯ࣻࣽ = -1;
    private final Reference2ObjectOpenHashMap<QuestLink, String> ㅤࣩࣹࣴ = new Reference2ObjectOpenHashMap();
    private final O2OOpenCacheHashMap<String, double[]> ㅤࣰ࣮ࣷ = new O2OOpenCacheHashMap();
    private final OpenCacheHashSet<String> ㅤ࣮ࣶࣹ = new OpenCacheHashSet();
    private final OpenCacheHashSet<String> ㅤࣰ࣪࣫ = new OpenCacheHashSet();
    private final O2OOpenCacheHashMap<String, ObjectArrayList<QuestDependency>> ㅤࣩࣩࣦ = new O2OOpenCacheHashMap();
    final ObjectArrayList<Op> ㅤࣲ࣯ࣻ = new ObjectArrayList();

    ㅤࣶ࣮ࣻ(ㅤࣺࣷࣻ var1) {
        this.ㅤ࣬ࣻࣤ = var1;
        if (this.ㅤࣺ࣬ࣾ()) {
            QuestHot.warm();
        }
    }

    static boolean ㅤࣦࣵࣥ() {
        return QuestHotConfig.enabled();
    }

    boolean ㅤࣺ࣬ࣾ() {
        return QuestBookSession.ㅤ࣮࣭ࣺ() && ㅤࣦࣵࣥ();
    }

    void ㅤ࣮࣭ࣺ() {
        this.ㅤࣦࣨࣻ();
        QuestBookSession.ㅤࣺ࣬ࣾ(!QuestBookSession.ㅤ࣮࣭ࣺ());
        this.ㅤࣲࣦࣻ();
        this.ㅤࣲࣦࣨ = 0;
        if (this.ㅤࣺ࣬ࣾ()) {
            QuestHot.warm();
            if (!QuestHot.editable()) {
                this.ㅤࣦࣵࣥ(Result.fail(QuestHot.problem()));
            }
        }

        this.ㅤࣱࣾࣧ();
    }

    void ㅤࣦࣨࣻ() {
        UIElement var1 = this.ㅤ࣪ࣴ࣪;
        if (this.ㅤ࣪ࣴ࣪ instanceof ㅤࣲ࣫ࣷ) {
            ㅤࣲ࣫ࣷ var2;
            (var2 = (ㅤࣲ࣫ࣷ)var1).d_();
        }

        this.ㅤࣲࣶࣥ();
        this.ㅤࣹࣦ࣪();
    }

    private void ㅤࣹࣦ࣪() {
        this.ㅤࣣࣻ࣬ = 0;
        this.ㅤࣩࣨࣴ = null;
        this.ㅤ࣮࣮ࣷ = null;
        this.ㅤࣲࣹ࣬ = false;
    }

    void ㅤࣦࣵࣥ(float var1, float var2, int var3) {
        if (this.ㅤࣺ࣬ࣾ() && this.ㅤࣰࣹࣳ == 0 && var3 == 2) {
            this.ㅤࣦࣵࣥ(var1, var2);
        }
    }

    boolean ㅤࣦࣵࣥ(ㅤ࣯ࣤࣸ var1) {
        if (!this.ㅤࣺ࣬ࣾ()) {
            return false;
        }

        if (this.ㅤࣰࣹࣳ == 0) {
            this.ㅤࣦࣨࣻ(var1);
        }

        return true;
    }

    boolean ㅤ࣯ࣴ࣪() {
        return this.ㅤࣣࣻ࣬ == 3;
    }

    boolean ㅤࣱࣳࣥ() {
        return this.ㅤࣰࣹࣳ != 0;
    }

    boolean ㅤࣦࣵࣥ(@Nullable CanvasItem var1, int var2, float var3, float var4) {
        if (!this.ㅤࣺ࣬ࣾ()) {
            return false;
        }

        this.ㅤࣥࣨࣻ = this.ㅤࣼࣨࣽ = var3;
        this.ㅤ࣯ࣸࣨ = this.ㅤࣣࣸࣴ = var4;
        this.ㅤࣲࣹ࣬ = false;
        this.ㅤ࣮࣮ࣷ = null;
        this.ㅤ࣮ࣩࣳ = 0;
        this.ㅤࣾࣼࣼ = Screen.hasShiftDown() || Screen.hasControlDown();
        this.ㅤࣩ࣭ࣨ();
        if (this.ㅤࣰࣹࣳ != 0) {
            if (var2 != 0 && var2 != 1) {
                return false;
            }

            this.ㅤࣣࣻ࣬ = 4;
            ㅤ࣯ࣤࣸ var7;
            this.ㅤࣩࣨࣴ = var1 instanceof ㅤ࣯ࣤࣸ ? (var7 = (ㅤ࣯ࣤࣸ)var1) : null;
            return true;
        } else if (var2 == 0 && var1 instanceof ㅤ࣯ࣤࣸ var6) {
            this.ㅤࣣࣻ࣬ = 1;
            this.ㅤࣩࣨࣴ = var6;
            return true;
        } else if (var2 == 0 && var1 == null) {
            this.ㅤࣣࣻ࣬ = 2;
            this.ㅤࣩࣨࣴ = null;
            return true;
        } else if (var2 == 1 && var1 instanceof ㅤ࣯ࣤࣸ var5) {
            this.ㅤࣣࣻ࣬ = 3;
            this.ㅤࣩࣨࣴ = var5;
            return true;
        } else {
            return false;
        }
    }

    void ㅤࣦࣵࣥ(@Nullable CanvasItem var1, float var2, float var3) {
        this.ㅤࣼࣨࣽ = var2;
        this.ㅤࣣࣸࣴ = var3;
        this.ㅤࣲࣹ࣬ = true;
        if (this.ㅤࣣࣻ࣬ != 3) {
            if (this.ㅤࣣࣻ࣬ == 2) {
                this.ㅤ࣮ࣩࣳ = this.ㅤ࣮ࣽࣨ();
            }
        } else {
            ㅤ࣯ࣤࣸ var4;
            this.ㅤ࣮࣮ࣷ = var1 instanceof ㅤ࣯ࣤࣸ && (var4 = (ㅤ࣯ࣤࣸ)var1) != this.ㅤࣩࣨࣴ ? var4 : null;
        }
    }

    void ㅤࣦࣵࣥ(int var1, boolean var2, @Nullable CanvasItem var3, float var4, float var5) {
        byte var6 = this.ㅤࣣࣻ࣬;
        ㅤ࣯ࣤࣸ var7 = this.ㅤࣩࣨࣴ;
        this.ㅤࣹࣦ࣪();
        this.ㅤࣼࣨࣽ = var4;
        this.ㅤࣣࣸࣴ = var5;
        switch (var6) {
            case 1:
                if (var7 == null) {
                    return;
                }

                if (!var2) {
                    this.ㅤ࣯ࣴ࣪(var7);
                    return;
                }

                if (this.ㅤࣾࣼࣼ) {
                    this.ㅤࣥࣼࣷ(var7);
                    return;
                }

                long var12 = Util.getMillis();
                ㅤࣶ࣮ࣻ.ㅤ࣯ࣩࣥ var10;
                var2 = (var10 = ㅤࣶ࣮ࣻ.ㅤ࣯ࣩࣥ.ㅤࣦࣵࣥ(var7)).equals(this.ㅤࣲ࣮࣭) && var12 - this.ㅤࣧࣼࣤ <= 350L;
                this.ㅤࣲ࣮࣭ = var2 ? null : var10;
                this.ㅤࣧࣼࣤ = var12;
                this.ㅤࣺ࣬ࣾ(var7);
                if (var2) {
                    this.ㅤࣦࣨࣻ(var7);
                }

                return;
            case 2:
                if (!var2) {
                    this.ㅤࣹ࣪ࣵ();
                    return;
                }

                if (!this.ㅤࣾࣼࣼ) {
                    this.ㅤࣲࣦࣻ();
                    return;
                }
                break;
            case 3:
                if (var7 == null) {
                    return;
                }

                if (var2) {
                    ㅤࣵࣽࣼ.ㅤࣦࣵࣥ();
                    QuestNetwork.ㅤ࣮࣭ࣺ(var7.ㅤ࣫ࣼࣴ.ㅤࣲࣵࣴ());
                    return;
                }

                ㅤ࣯ࣤࣸ var8;
                if (var3 instanceof ㅤ࣯ࣤࣸ && (var8 = (ㅤ࣯ࣤࣸ)var3) != var7) {
                    this.ㅤࣦࣵࣥ(QuestHot.toggleDependency(var8.ㅤ࣫ࣼࣴ, var7.ㅤࣺ࣬ࣾ()));
                }

                return;
            case 4:
                if (var2) {
                    this.ㅤࣦࣵࣥ(var1, var3, var4, var5);
                }
        }
    }

    void ㅤࣦࣵࣥ(byte var1, Quest var2, @Nullable UIElement var3, Component var4, @Nullable Consumer<ㅤ࣯ࣤࣸ> var5) {
        this.ㅤࣰࣹࣳ = var1;
        this.ㅤࣲࣺ࣬ = var2;
        this.ㅤࣰࣱࣽ = "q:" + var2.key();
        this.ㅤ࣪ࣴ࣪ = var3;
        this.ㅤࣲࣵࣴ = var5;
        this.ㅤࣰࣦࣸ = var4;
        this.ㅤࣹࣦ࣪();
        this.ㅤࣩ࣭ࣨ();
        this.ㅤ࣬ࣻࣤ.ㅤࣦࣨࣻ();
    }

    private void ㅤࣲࣶࣥ() {
        this.ㅤࣰࣹࣳ = 0;
        this.ㅤࣲࣺ࣬ = null;
        this.ㅤ࣪ࣴ࣪ = null;
        this.ㅤࣲࣵࣴ = null;
        this.ㅤࣩ࣭ࣨ();
    }

    private void ㅤࣩࣴࣻ() {
        UIElement var1 = this.ㅤ࣪ࣴ࣪;
        this.ㅤࣲࣶࣥ();
        this.ㅤࣹࣦ࣪();
        if (var1 != null) {
            this.ㅤ࣬ࣻࣤ.ㅤࣦࣵࣥ(var1);
        }
    }

    private void ㅤࣦࣵࣥ(int var1, @Nullable CanvasItem var2, float var3, float var4) {
        byte var5 = this.ㅤࣰࣹࣳ;
        Quest var6 = this.ㅤࣲࣺ࣬;
        if (var1 != 0 || var6 == null) {
            this.ㅤࣩࣴࣻ();
        } else if (var5 == 2) {
            this.ㅤࣩࣴࣻ();
            ㅤࣲࣤ࣪ var8;
            if ((var8 = this.ㅤ࣬ࣻࣤ.ㅤࣩࣴࣻ().ㅤࣺ࣬ࣾ()) != null) {
                this.ㅤࣦࣵࣥ(QuestHot.createCopy(var8.ㅤࣦࣵࣥ, var6, ㅤࣺ࣬ࣾ(var3), ㅤࣺ࣬ࣾ(var4)));
            }
        } else if (!(var2 instanceof ㅤ࣯ࣤࣸ var7)) {
            this.ㅤࣩࣴࣻ();
        } else if (var7.ㅤ࣫ࣼࣴ != var6) {
            this.ㅤࣦࣵࣥ(var7, var5);
            if (this.ㅤ࣭ࣺࣧ == 3) {
                this.ㅤࣦࣵࣥ(this.ㅤࣱࣲࣼ, true);
            } else {
                Consumer var9 = this.ㅤࣲࣵࣴ;
                if (var5 != 1 && var5 != 4) {
                    this.ㅤࣩࣴࣻ();
                }

                if (var9 != null) {
                    var9.accept(var7);
                }

                this.ㅤࣩ࣭ࣨ();
            }
        }
    }

    boolean ㅤࣥࣼࣷ() {
        if (this.ㅤࣰࣹࣳ != 0) {
            this.ㅤࣩࣴࣻ();
            return true;
        }

        if (this.ㅤࣣࣻ࣬ == 0) {
            return false;
        }

        this.ㅤࣹࣦ࣪();
        return true;
    }

    static QuestDependency ㅤࣦࣵࣥ(Quest var0, Quest var1) {
        List var5 = QuestLive.dependencies(var0);

        for (int var2 = 0; var2 < var5.size(); var2++) {
            QuestDependency var3;
            QuestLink var4;
            if ((var3 = (QuestDependency)var5.get(var2)) == var1 || var3 instanceof QuestLink && (var4 = (QuestLink)var3).target() == var1) {
                return var3;
            }
        }

        return var1;
    }

    static float ㅤࣺ࣬ࣾ(float var0) {
        return Math.round(var0 / 28.0F / 0.5F) * 0.5F;
    }

    static float ㅤ࣮࣭ࣺ(float var0) {
        return Math.round(var0 / 28.0F / 0.5F) * 0.5F;
    }

    private void ㅤ࣯ࣴ࣪(ㅤ࣯ࣤࣸ var1) {
        if (!this.ㅤ࣮࣭ࣺ(var1)) {
            this.ㅤࣺ࣬ࣾ(var1);
        }

        float var7 = ㅤ࣮࣭ࣺ(this.ㅤࣼࣨࣽ - this.ㅤࣥࣨࣻ);
        float var2 = ㅤ࣮࣭ࣺ(this.ㅤࣣࣸࣴ - this.ㅤ࣯ࣸࣨ);
        if (var7 != 0.0F || var2 != 0.0F) {
            ObjectArrayList var3 = this.ㅤ࣫ࣼࣴ();
            ObjectArrayList var4 = new ObjectArrayList(var3.size());

            for (int var5 = 0; var5 < var3.size(); var5++) {
                ㅤ࣯ࣤࣸ var6 = (ㅤ࣯ࣤࣸ)var3.get(var5);
                var4.add(new Placement(var6.ㅤࣺ࣬ࣾ(), var6.ㅤࣩ࣭ࣨ / 28.0F + var7, var6.ㅤ࣬ࣾࣨ / 28.0F + var2));
            }

            this.ㅤࣦࣵࣥ(QuestHot.move(var4));
        }
    }

    private boolean ㅤࣱࣳࣥ(ㅤ࣯ࣤࣸ var1) {
        float var2 = Math.min(this.ㅤࣥࣨࣻ, this.ㅤࣼࣨࣽ);
        float var3 = Math.max(this.ㅤࣥࣨࣻ, this.ㅤࣼࣨࣽ);
        float var4 = Math.min(this.ㅤ࣯ࣸࣨ, this.ㅤࣣࣸࣴ);
        float var5 = Math.max(this.ㅤ࣯ࣸࣨ, this.ㅤࣣࣸࣴ);
        return var1.ㅤࣶࣾࣷ && var1.ㅤࣩ࣭ࣨ >= var2 && var1.ㅤࣩ࣭ࣨ <= var3 && var1.ㅤ࣬ࣾࣨ >= var4 && var1.ㅤ࣬ࣾࣨ <= var5;
    }

    private int ㅤ࣮ࣽࣨ() {
        ㅤࣲࣤ࣪ var1;
        if ((var1 = this.ㅤ࣬ࣻࣤ.ㅤࣩࣴࣻ().ㅤࣺ࣬ࣾ()) == null) {
            return 0;
        }

        int var2 = 0;

        for (int var3 = 0; var3 < var1.ㅤ࣮࣭ࣺ.size(); var3++) {
            if (this.ㅤࣱࣳࣥ((ㅤ࣯ࣤࣸ)var1.ㅤ࣮࣭ࣺ.get(var3))) {
                var2++;
            }
        }

        return var2;
    }

    private void ㅤࣹ࣪ࣵ() {
        ㅤࣲࣤ࣪ var1;
        if ((var1 = this.ㅤ࣬ࣻࣤ.ㅤࣩࣴࣻ().ㅤࣺ࣬ࣾ()) != null) {
            if (!this.ㅤࣾࣼࣼ) {
                this.ㅤࣶࣻࣧ.clear();
            }

            for (int var2 = 0; var2 < var1.ㅤ࣮࣭ࣺ.size(); var2++) {
                ㅤ࣯ࣤࣸ var3 = (ㅤ࣯ࣤࣸ)var1.ㅤ࣮࣭ࣺ.get(var2);
                if (this.ㅤࣱࣳࣥ(var3)) {
                    ㅤࣶ࣮ࣻ.ㅤ࣯ࣩࣥ var4 = ㅤࣶ࣮ࣻ.ㅤ࣯ࣩࣥ.ㅤࣦࣵࣥ(var3);
                    if (!this.ㅤࣶࣻࣧ.contains(var4)) {
                        this.ㅤࣶࣻࣧ.add(var4);
                    }
                }
            }

            this.ㅤࣶࣹࣳ++;
        }
    }

    void ㅤࣦࣵࣥ(float var1, float var2, Item var3) {
        ㅤࣲࣤ࣪ var4;
        if ((var4 = this.ㅤ࣬ࣻࣤ.ㅤࣩࣴࣻ().ㅤࣺ࣬ࣾ()) != null) {
            this.ㅤࣦࣵࣥ(QuestHot.createQuest(var4.ㅤࣦࣵࣥ, ㅤࣺ࣬ࣾ(var1), ㅤࣺ࣬ࣾ(var2), var3));
        }
    }

    void ㅤࣹࣳࣷ() {
        ObjectArrayList var1;
        if (!(var1 = this.ㅤ࣫ࣼࣴ()).isEmpty()) {
            ObjectArrayList var2 = new ObjectArrayList(var1.size());

            for (int var3 = 0; var3 < var1.size(); var3++) {
                var2.add(((ㅤ࣯ࣤࣸ)var1.get(var3)).ㅤࣺ࣬ࣾ());
            }

            Result var4;
            if ((var4 = QuestHot.delete(var2)).ok()) {
                this.ㅤࣲࣦࣻ();
            }

            this.ㅤࣦࣵࣥ(var4);
        }
    }

    void ㅤࣲ࣯ࣣ() {
        ㅤࣲࣤ࣪ var1;
        if ((var1 = this.ㅤ࣬ࣻࣤ.ㅤࣩࣴࣻ().ㅤࣺ࣬ࣾ()) != null) {
            this.ㅤࣶࣻࣧ.clear();

            for (int var2 = 0; var2 < var1.ㅤ࣮࣭ࣺ.size(); var2++) {
                if (((ㅤ࣯ࣤࣸ)var1.ㅤ࣮࣭ࣺ.get(var2)).ㅤࣶࣾࣷ) {
                    this.ㅤࣶࣻࣧ.add(ㅤࣶ࣮ࣻ.ㅤ࣯ࣩࣥ.ㅤࣦࣵࣥ((ㅤ࣯ࣤࣸ)var1.ㅤ࣮࣭ࣺ.get(var2)));
                }
            }

            this.ㅤࣶࣹࣳ++;
        }
    }

    void ㅤࣺ࣬ࣾ(ㅤ࣯ࣤࣸ var1) {
        this.ㅤࣶࣻࣧ.clear();
        this.ㅤࣶࣻࣧ.add(ㅤࣶ࣮ࣻ.ㅤ࣯ࣩࣥ.ㅤࣦࣵࣥ(var1));
        this.ㅤࣶࣹࣳ++;
    }

    void ㅤࣦࣵࣥ(QuestDependency var1) {
        this.ㅤࣶࣻࣧ.clear();
        this.ㅤࣶࣻࣧ.add(ㅤࣶ࣮ࣻ.ㅤ࣯ࣩࣥ.ㅤࣦࣵࣥ(var1));
        this.ㅤࣶࣹࣳ++;
    }

    private void ㅤࣥࣼࣷ(ㅤ࣯ࣤࣸ var1) {
        ㅤࣶ࣮ࣻ.ㅤ࣯ࣩࣥ var2 = ㅤࣶ࣮ࣻ.ㅤ࣯ࣩࣥ.ㅤࣦࣵࣥ(var1);
        if (!this.ㅤࣶࣻࣧ.remove(var2)) {
            this.ㅤࣶࣻࣧ.add(var2);
        }

        this.ㅤࣶࣹࣳ++;
    }

    void ㅤࣲࣦࣻ() {
        if (!this.ㅤࣶࣻࣧ.isEmpty()) {
            this.ㅤࣶࣻࣧ.clear();
            this.ㅤࣶࣹࣳ++;
        }
    }

    boolean ㅤ࣮࣭ࣺ(ㅤ࣯ࣤࣸ var1) {
        ObjectArrayList var2 = this.ㅤ࣫ࣼࣴ();

        for (int var3 = 0; var3 < var2.size(); var3++) {
            if (var2.get(var3) == var1) {
                return true;
            }
        }

        return false;
    }

    int ㅤ࣭ࣤࣳ() {
        return this.ㅤ࣫ࣼࣴ().size();
    }

    ObjectArrayList<ㅤ࣯ࣤࣸ> ㅤ࣫ࣼࣴ() {
        ㅤࣲࣤ࣪ var1;
        if ((var1 = this.ㅤ࣬ࣻࣤ.ㅤࣩࣴࣻ().ㅤࣺ࣬ࣾ()) == this.ㅤࣺ࣪ࣼ && this.ㅤ࣯࣫ࣼ == this.ㅤࣶࣹࣳ) {
            return this.ㅤࣳࣥࣸ;
        }

        this.ㅤࣺ࣪ࣼ = var1;
        this.ㅤ࣯࣫ࣼ = this.ㅤࣶࣹࣳ;
        this.ㅤࣳࣥࣸ.clear();
        if (var1 != null && !this.ㅤࣶࣻࣧ.isEmpty()) {
            for (int var2 = 0; var2 < var1.ㅤ࣮࣭ࣺ.size(); var2++) {
                ㅤ࣯ࣤࣸ var3 = (ㅤ࣯ࣤࣸ)var1.ㅤ࣮࣭ࣺ.get(var2);
                if (this.ㅤࣶࣻࣧ.contains(ㅤࣶ࣮ࣻ.ㅤ࣯ࣩࣥ.ㅤࣦࣵࣥ(var3))) {
                    this.ㅤࣳࣥࣸ.add(var3);
                }
            }

            return this.ㅤࣳࣥࣸ;
        } else {
            return this.ㅤࣳࣥࣸ;
        }
    }

    void ㅤࣦࣨࣻ(ㅤ࣯ࣤࣸ var1) {
        QuestDependency var3;
        if ((var3 = var1.ㅤࣺ࣬ࣾ()) instanceof Quest) {
            Quest var6 = (Quest)var3;
            this.ㅤ࣬ࣻࣤ.ㅤࣦࣵࣥ(new ㅤࣲࣩࣣ(this.ㅤ࣬ࣻࣤ, this, var6, new ObjectArrayList()));
        } else {
            ㅤࣲࣤ࣪ var2;
            double var7 = (var2 = this.ㅤ࣬ࣻࣤ.ㅤࣩࣴࣻ().ㅤࣺ࣬ࣾ()) == null ? 1.0 : var2.ㅤࣺ࣬ࣾ().ㅤࣹࣳࣷ;
            int var5 = (int)Math.round((var1.ㅤࣶࣹࣳ + var1.ㅤࣺ࣪ࣼ) / var7);
            int var8 = (int)Math.round(var1.ㅤ࣯࣫ࣼ / var7);
            this.ㅤ࣬ࣻࣤ.ㅤࣦࣵࣥ(new ㅤ࣯ࣴࣷ(this.ㅤ࣬ࣻࣤ, this, (QuestLink)var1.ㅤࣺ࣬ࣾ(), var5, var8));
        }
    }

    void ㅤࣦࣵࣥ(Quest var1, ObjectArrayList<String> var2) {
        if (this.ㅤ࣬ࣻࣤ.ㅤࣩࣴࣻ().ㅤࣦࣵࣥ(var1)) {
            this.ㅤ࣬ࣻࣤ.ㅤࣩࣴࣻ().ㅤࣦࣵࣥ(var1, true);
        } else {
            this.ㅤ࣬ࣻࣤ.ㅤࣦࣵࣥ(var1.chapter(), var1);
        }

        this.ㅤࣦࣵࣥ((QuestDependency)var1);
        this.ㅤ࣬ࣻࣤ.ㅤࣦࣵࣥ(new ㅤࣲࣩࣣ(this.ㅤ࣬ࣻࣤ, this, var1, var2));
    }

    private void ㅤࣦࣵࣥ(float var1, float var2) {
        Minecraft var3;
        Window var4 = (var3 = Minecraft.getInstance()).getWindow();
        int var5 = (int)(var3.mouseHandler.xpos() * var4.getGuiScaledWidth() / var4.getScreenWidth());
        int var6 = (int)(var3.mouseHandler.ypos() * var4.getGuiScaledHeight() / var4.getScreenHeight());
        this.ㅤ࣬ࣻࣤ.ㅤࣦࣵࣥ(new ㅤ࣯ࣴࣷ(this.ㅤ࣬ࣻࣤ, this, var1, var2, var5, var6));
    }

    void ㅤࣰࣥࣳ() {
        this.ㅤࣩࣹࣴ.clear();
        this.ㅤ࣯ࣻࣽ = -1;
        this.ㅤࣶࣹࣳ++;
        this.ㅤࣹࣦ࣪();
        this.ㅤࣩ࣭ࣨ();
        if (this.ㅤࣰࣹࣳ != 0) {
            Quest var1;
            QuestDependency var2;
            if ((var1 = (var2 = QuestHot.objectOf(this.ㅤࣰࣱࣽ)) instanceof Quest ? (var2 = var2) : null) != null) {
                UIElement var4 = this.ㅤ࣪ࣴ࣪;
                ㅤࣲ࣫ࣷ var5;
                if (!(this.ㅤ࣪ࣴ࣪ instanceof ㅤࣲ࣫ࣷ) || (var5 = (ㅤࣲ࣫ࣷ)var4).ㅤࣺ࣬ࣾ()) {
                    this.ㅤࣲࣺ࣬ = var1;
                    return;
                }
            }

            this.ㅤࣲࣶࣥ();
        }
    }

    void ㅤࣦࣵࣥ(Result var1) {
        if (!var1.message().isEmpty()) {
            this.ㅤࣦࣵࣥ(Component.literal(ㅤࣦࣵࣥ(var1.message())), !var1.ok());
            LocalPlayer var2 = Minecraft.getInstance().player;
            if (!var1.ok() && var2 != null) {
                var2.sendSystemMessage(Component.literal("[\u4efb\u52a1\u7f16\u8f91] " + var1.message()).withStyle(ChatFormatting.RED));
            }
        }
    }

    private void ㅤࣦࣵࣥ(Component var1, boolean var2) {
        this.ㅤࣲ࣭࣫ = var1;
        this.ㅤࣹࣴࣼ = var2;
        this.ㅤࣦ࣯࣫ = System.currentTimeMillis() + 6000L;
        this.ㅤ࣭ࣵࣥ++;
    }

    private static String ㅤࣦࣵࣥ(String var0) {
        int var1;
        return (var1 = var0.indexOf(10)) < 0 ? var0 : var0.substring(0, var1) + " \u2026";
    }

    @Nullable
    ㅤ࣭ࣶࣩ ㅤ࣭ࣩࣶ() {
        if (ㅤࣦࣵࣥ() && QuestEditQueue.pendingCount() != 0) {
            this.ㅤࣰࣶࣷ();
            return this;
        } else {
            return null;
        }
    }

    private void ㅤࣱࣾࣧ() {
        this.ㅤࣩ࣭ࣨ();
        QuestChapter var1;
        if ((var1 = this.ㅤ࣬ࣻࣤ.ㅤࣩࣴࣻ().ㅤࣦࣵࣥ()) != null) {
            this.ㅤ࣬ࣻࣤ.ㅤࣩࣴࣻ().ㅤࣦࣵࣥ(var1.ㅤࣦࣨࣻ());
        }
    }

    private void ㅤࣰࣶࣷ() {
        int var1;
        if ((var1 = QuestEditQueue.version()) != this.ㅤ࣯ࣻࣽ) {
            this.ㅤ࣯ࣻࣽ = var1;
            this.ㅤࣰ࣮ࣷ.clear();
            this.ㅤ࣮ࣶࣹ.clear();
            this.ㅤࣰ࣪࣫.clear();
            this.ㅤࣩࣩࣦ.clear();
            this.ㅤࣲ࣯ࣻ.clear();
            Iterator var5 = QuestEditQueue.pending().iterator();

            while (var5.hasNext()) {
                Op var2;
                if (!(var2 = (Op)var5.next()).live()) {
                    switch (var2.type()) {
                        case "move":
                            this.ㅤࣰ࣮ࣷ.put(var2.target(), new double[]{var2.x(), var2.y()});
                            break;
                        case "delete":
                            this.ㅤ࣮ࣶࣹ.add(var2.target());
                            break;
                        case "dep":
                            if (var2.on()) {
                                QuestDependency var6;
                                if ((var6 = QuestHot.objectOf(var2.arg())) != null) {
                                    ObjectArrayList var7;
                                    if ((var7 = (ObjectArrayList)this.ㅤࣩࣩࣦ.get(var2.target())) == null) {
                                        var7 = new ObjectArrayList();
                                        this.ㅤࣩࣩࣦ.put(var2.target(), var7);
                                    }

                                    var7.add(var6);
                                }
                            } else {
                                this.ㅤࣰ࣪࣫.add(var2.target() + "|" + var2.arg());
                            }
                            break;
                        case "create":
                        case "copy":
                            this.ㅤࣲ࣯ࣻ.add(var2);
                    }
                }
            }
        }
    }

    private String ㅤ࣮࣭ࣺ(Quest var1, @Nullable QuestLink var2) {
        if (var2 == null) {
            return "q:" + var1.key();
        }

        String var3;
        if ((var3 = (String)this.ㅤࣩࣹࣴ.get(var2)) == null) {
            if ((var3 = QuestHot.identity(var2)) == null) {
                var3 = "";
            }

            this.ㅤࣩࣹࣴ.put(var2, var3);
        }

        return var3;
    }

    @Override
    public double @Nullable [] ㅤࣦࣵࣥ(Quest var1, @Nullable QuestLink var2) {
        return this.ㅤࣰ࣮ࣷ.isEmpty() ? null : (double[])this.ㅤࣰ࣮ࣷ.get(this.ㅤ࣮࣭ࣺ(var1, var2));
    }

    @Override
    public boolean ㅤࣺ࣬ࣾ(Quest var1, @Nullable QuestLink var2) {
        return !this.ㅤ࣮ࣶࣹ.isEmpty() && this.ㅤ࣮ࣶࣹ.contains(this.ㅤ࣮࣭ࣺ(var1, var2));
    }

    @Override
    public boolean ㅤࣦࣵࣥ(Quest var1, Quest var2, @Nullable QuestLink var3) {
        if (this.ㅤࣰ࣪࣫.isEmpty()) {
            return false;
        }

        String var4 = "q:" + var1.key() + "|";
        return this.ㅤࣰ࣪࣫.contains(var4 + "q:" + var2.key()) ? true : var3 != null && this.ㅤࣰ࣪࣫.contains(var4 + this.ㅤ࣮࣭ࣺ(var2, var3));
    }

    @Override
    public List<QuestDependency> ㅤࣦࣵࣥ(Quest var1) {
        ObjectArrayList var2;
        return (List<QuestDependency>)((var2 = (ObjectArrayList)this.ㅤࣩࣩࣦ.get("q:" + var1.key())) == null ? Collections.emptyList() : var2);
    }

    CanvasLayer ㅤࣦࣵࣥ(ㅤࣲࣤ࣪ var1) {
        return new ㅤࣶ࣮ࣻ.ㅤࣩࣸࣻ(var1);
    }

    private void ㅤࣩ࣭ࣨ() {
        this.ㅤࣣࣾࣤ = null;
        this.ㅤࣶࣶ࣫ = -1;
        this.ㅤ࣭ࣺࣧ = 0;
        this.ㅤࣱࣲࣼ = Component.empty();
    }

    void ㅤࣦࣵࣥ(@Nullable ㅤ࣯ࣤࣸ var1, byte var2) {
        int var3 = QuestEditQueue.version();
        if (var1 != this.ㅤࣣࣾࣤ || var2 != this.ㅤࣶࣶ࣫ || var3 != this.ㅤࣴ࣫ࣧ) {
            this.ㅤࣣࣾࣤ = var1;
            this.ㅤࣶࣶ࣫ = var2;
            this.ㅤࣴ࣫ࣧ = var3;
            this.ㅤ࣭ࣺࣧ = 0;
            this.ㅤࣱࣲࣼ = Component.empty();
            if (var1 != null) {
                Quest var5 = this.ㅤࣲࣺ࣬;
                switch (var2) {
                    case 0:
                        if (this.ㅤࣩࣨࣴ != null) {
                            this.ㅤࣦࣵࣥ(var1.ㅤ࣫ࣼࣴ, this.ㅤࣩࣨࣴ.ㅤࣺ࣬ࣾ(), this.ㅤࣩࣨࣴ.ㅤ࣫ࣼࣴ);
                            return;
                        }
                        break;
                    case 1:
                        if (var5 == null) {
                            return;
                        }

                        this.ㅤࣦࣵࣥ(var5, var1.ㅤࣺ࣬ࣾ(), var1.ㅤ࣫ࣼࣴ);
                        this.ㅤࣦࣵࣥ(QuestScreenLang.ㅤ࣭࣫ࣸ);
                        return;
                    case 2:
                    default:
                        break;
                    case 3:
                        this.ㅤ࣭ࣺࣧ = 1;
                        this.ㅤࣱࣲࣼ = QuestScreenLang.ㅤ࣮ࣻࣾ.ㅤࣦࣵࣥ(ㅤࣱࣳࣴ.ㅤࣺ࣬ࣾ(var1.ㅤ࣫ࣼࣴ));
                        break;
                    case 4:
                        if (var5 == null) {
                            return;
                        }

                        this.ㅤࣦࣵࣥ(var1.ㅤ࣫ࣼࣴ, ㅤࣦࣵࣥ(var1.ㅤ࣫ࣼࣴ, var5), var5);
                        this.ㅤࣦࣵࣥ(QuestScreenLang.ㅤࣣࣸࣳ);
                        return;
                    case 5:
                        boolean var4 = var5 != null && var5.chapter().ㅤࣰࣥࣳ().contains(var1.ㅤ࣫ࣼࣴ);
                        this.ㅤ࣭ࣺࣧ = (byte)(var4 ? 1 : 3);
                        this.ㅤࣱࣲࣼ = (Component)(var4 ? QuestScreenLang.ㅤ࣭ࣳࣨ.ㅤࣦࣵࣥ(ㅤࣱࣳࣴ.ㅤࣺ࣬ࣾ(var1.ㅤ࣫ࣼࣴ)) : QuestScreenLang.ㅤࣻ࣪ࣤ.ㅤ࣮࣭ࣺ());
                        return;
                }
            }
        }
    }

    private void ㅤࣦࣵࣥ(Quest var1, QuestDependency var2, Quest var3) {
        DependencyCheck var4;
        if (!(var4 = QuestHot.checkDependency(var1, var2)).allowed()) {
            this.ㅤ࣭ࣺࣧ = 3;
            this.ㅤࣱࣲࣼ = Component.literal(ㅤࣦࣵࣥ(var4.error()));
        } else {
            this.ㅤ࣭ࣺࣧ = (byte)(var4.present() ? 2 : 1);
            this.ㅤࣱࣲࣼ = (var4.present() ? QuestScreenLang.ㅤࣹࣴࣽ : QuestScreenLang.ㅤࣹࣹ࣬).ㅤࣦࣵࣥ(ㅤࣱࣳࣴ.ㅤࣺ࣬ࣾ(var3), ㅤࣱࣳࣴ.ㅤࣺ࣬ࣾ(var1));
        }
    }

    private void ㅤࣦࣵࣥ(QuestLang var1) {
        if (this.ㅤ࣭ࣺࣧ == 2) {
            this.ㅤ࣭ࣺࣧ = 3;
            this.ㅤࣱࣲࣼ = var1.ㅤ࣮࣭ࣺ();
        }
    }

    int ㅤࣦࣵࣥ(ㅤࣰ࣭ࣼ var1) {
        switch (this.ㅤ࣭ࣺࣧ) {
            case 1:
                return var1.ㅤࣥࣼࣷ();
            case 2:
            case 3:
                return var1.ㅤ࣯࣫ࣼ();
            default:
                return var1.ㅤ࣯ࣴ࣪();
        }
    }

    private static Style ㅤࣦࣵࣥ(int var0) {
        return Style.EMPTY.withColor(var0 & 16777215);
    }

    static String ㅤࣦࣵࣥ(float var0) {
        float var1;
        return (var1 = var0 / 28.0F) == Math.rint(var1) ? Integer.toString((int)var1) : Float.toString(var1);
    }

    int ㅤࣦࣵࣥ(GuiGraphics var1, int var2, int var3) {
        if (!ㅤࣦࣵࣥ()) {
            return 0;
        }

        int var4;
        if ((var4 = QuestEditQueue.version()) != this.ㅤࣽࣾࣴ && this.ㅤࣣࣻ࣬ == 0) {
            this.ㅤࣽࣾࣴ = var4;
            this.ㅤࣱࣾࣧ();
        }

        if (!this.ㅤࣺ࣬ࣾ()) {
            return 0;
        }

        long var5 = System.currentTimeMillis();
        var4 = this.ㅤ࣫ࣼࣴ().size();
        int var7 = QuestEditQueue.pendingCount();
        boolean var8 = QuestHotProgress.active();
        if (this.ㅤࣴࣽࣽ && !var8 && var7 == 0) {
            this.ㅤࣹࣸࣾ = var5 + 6000L;
        }

        this.ㅤࣴࣽࣽ = var8;
        boolean var9 = var5 < this.ㅤࣹࣸࣾ;
        boolean var10 = !QuestHot.editable();
        boolean var21 = var5 < this.ㅤࣦ࣯࣫;
        int var6;
        if ((var6 = Math.max(20, var3 - var2 - 8 - 12)) != this.ㅤࣹࣷ࣪) {
            this.ㅤࣹࣷ࣪ = var6;
            this.ㅤࣲࣦࣨ = 0;
            this.ㅤ࣭࣫࣫ = -9223372036854775808L;
        }

        CanvasItem var10000 = !this.ㅤ࣬ࣻࣤ.ㅤࣲ࣮ࣤ() && !this.ㅤ࣬ࣻࣤ.ㅤ࣫ࣼࣴ() ? this.ㅤ࣬ࣻࣤ.ㅤࣩࣴࣻ().ㅤࣱࣳࣥ.getHovered() : null;
        CanvasItem var11 = var10000;
        ㅤ࣯ࣤࣸ var12;
        int var24 = var10000 instanceof ㅤ࣯ࣤࣸ ? ((var12 = (ㅤ࣯ࣤࣸ)var11).ㅤࣰࣶࣷ != null ? 2 : 1) : 0;
        boolean var25 = this.ㅤࣲࣹ࣬ && this.ㅤࣣࣻ࣬ != 0 && this.ㅤࣣࣻ࣬ != 4;
        long var14;
        var14 = (
                    (
                                (
                                            (
                                                        (
                                                                    (
                                                                                (
                                                                                            (
                                                                                                        (
                                                                                                                    (
                                                                                                                                ((var14 = var4) * 31L + var7)
                                                                                                                                        * 31L
                                                                                                                                    + (var8 ? 1 : 0)
                                                                                                                            )
                                                                                                                            * 31L
                                                                                                                        + (var9 ? 1 : 0)
                                                                                                                )
                                                                                                                * 31L
                                                                                                            + (var10 ? 1 : 0)
                                                                                                    )
                                                                                                    * 31L
                                                                                                + (var21 ? this.ㅤ࣭ࣵࣥ : 0)
                                                                                        )
                                                                                        * 31L
                                                                                    + this.ㅤࣰࣹࣳ
                                                                            )
                                                                            * 31L
                                                                        + (var25 ? this.ㅤࣣࣻ࣬ : 0)
                                                                )
                                                                * 31L
                                                            + (!var25 && this.ㅤࣰࣹࣳ == 0 ? var24 : 0)
                                                    )
                                                    * 31L
                                                + this.ㅤ࣭ࣺࣧ
                                        )
                                        * 31L
                                    + System.identityHashCode(this.ㅤࣣࣾࣤ)
                            )
                            * 31L
                        + this.ㅤࣴ࣫ࣧ
                )
                * 31L
            + this.ㅤ࣮ࣩࣳ;
        if (var25 && this.ㅤࣣࣻ࣬ == 1) {
            var14 = (var14 * 31L + Float.floatToIntBits(ㅤ࣮࣭ࣺ(this.ㅤࣼࣨࣽ - this.ㅤࣥࣨࣻ))) * 31L + Float.floatToIntBits(ㅤ࣮࣭ࣺ(this.ㅤࣣࣸࣴ - this.ㅤ࣯ࣸࣨ));
        }

        var14 = var14 * 31L + (QuestBookSession.ㅤࣺ࣬ࣾ() ? 1 : 0);
        ㅤࣰ࣭ࣼ var13 = ㅤࣰ࣭ࣼ.ㅤࣦࣵࣥ();
        if (var14 != this.ㅤ࣭࣫࣫) {
            this.ㅤ࣭࣫࣫ = var14;
            this.ㅤࣦࣵࣥ(var13, var4, var7, var8, var9, var10, var21, var25, var24, var6);
            var4 = Math.max(this.ㅤ࣮ࣸࣥ, this.ㅤ࣮ࣦࣦ) + 12;
            this.ㅤࣲࣦࣨ = Math.max(this.ㅤࣲࣦࣨ, (var4 + 16 - 1) / 16 << 4);
        }

        Font var20 = UIText.font();
        int var22 = Math.min(var3 - var2 - 8, this.ㅤࣲࣦࣨ);
        var2 += (var3 - var2 - var22) / 2;
        PoseStack var17;
        (var17 = var1.pose()).pushPose();
        var17.translate(0.0F, 0.0F, 220.0F);
        ㅤࣶࣤ࣫.ㅤࣦࣵࣥ(var1, var2 - 1, 0, var2 + var22 + 1, 29, var13.ㅤ࣫ࣼࣴ());
        ㅤࣶࣤ࣫.ㅤࣦࣵࣥ(var1, var2, 0, var2 + var22, 14, var13.ㅤ࣬ࣾࣨ());
        ㅤࣶࣤ࣫.ㅤࣦࣵࣥ(var1, var2, 14, var2 + var22, 15, var13.ㅤࣲ࣮ࣤ());
        ㅤࣶࣤ࣫.ㅤࣦࣵࣥ(var1, var2, 15, var2 + var22, 28, var13.ㅤࣩ࣭ࣨ());
        if (var8) {
            var6 = Math.round(var22 * Math.max(0.0F, Math.min(1.0F, QuestHotProgress.fraction())));
            ㅤࣶࣤ࣫.ㅤࣦࣵࣥ(var1, var2, 26, var2 + var6, 28, var13.ㅤࣥࣼࣷ());
        }

        var1.drawString(var20, this.ㅤࣺࣦࣦ, var2 + (var22 - this.ㅤ࣮ࣸࣥ) / 2, UIText.centerY(0, 14), var13.ㅤࣦࣨࣻ(), false);
        var1.drawString(var20, this.ㅤ࣬ࣨࣥ, var2 + (var22 - this.ㅤ࣮ࣦࣦ) / 2, 17, var13.ㅤ࣯ࣴ࣪(), false);
        var17.popPose();
        return 29;
    }

    private void ㅤࣦࣵࣥ(ㅤࣰ࣭ࣼ var1, int var2, int var3, boolean var4, boolean var5, boolean var6, boolean var7, boolean var8, int var9, int var10) {
        Font var11 = UIText.font();
        MutableComponent var12 = Component.literal(" \u00b7 ").withStyle(ㅤࣦࣵࣥ(var1.ㅤࣱࣳࣥ()));
        MutableComponent var13 = Component.empty().append(QuestScreenLang.ㅤࣣࣷ࣬.ㅤ࣮࣭ࣺ());
        if (var2 > 0) {
            var13.append(var12).append(QuestScreenLang.ㅤࣣ࣮ࣾ.ㅤࣦࣵࣥ(var2));
        }

        if (var4) {
            var13.append(var12).append(QuestScreenLang.ㅤ࣯ࣳࣵ.ㅤ࣮࣭ࣺ().copy().withStyle(ㅤࣦࣵࣥ(var1.ㅤࣥࣼࣷ())));
        } else if (var3 > 0) {
            var13.append(var12).append(QuestScreenLang.ㅤ࣮ࣦࣸ.ㅤࣦࣵࣥ(var3));
        } else if (var5) {
            var13.append(var12).append(QuestScreenLang.ㅤࣦࣩࣷ.ㅤ࣮࣭ࣺ().copy().withStyle(ㅤࣦࣵࣥ(var1.ㅤ࣯ࣴ࣪())));
        }

        this.ㅤࣺࣦࣦ = ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var13, var10);
        this.ㅤ࣮ࣸࣥ = var11.width(this.ㅤࣺࣦࣦ);
        Object var14;
        if (var6) {
            var14 = QuestScreenLang.ㅤ࣭ࣴࣻ.ㅤ࣮࣭ࣺ().copy().withStyle(ㅤࣦࣵࣥ(var1.ㅤ࣯࣫ࣼ()));
        } else if (var8 && this.ㅤࣣࣻ࣬ == 3) {
            var14 = this.ㅤ࣮࣮ࣷ == null ? QuestScreenLang.ㅤࣥࣽࣧ.ㅤ࣮࣭ࣺ() : this.ㅤࣱࣲࣼ.copy().withStyle(ㅤࣦࣵࣥ(this.ㅤࣦࣵࣥ(var1)));
        } else if (var8 && this.ㅤࣣࣻ࣬ == 1 && this.ㅤࣩࣨࣴ != null) {
            var2 = this.ㅤ࣮࣭ࣺ(this.ㅤࣩࣨࣴ) ? this.ㅤ࣫ࣼࣴ().size() : 1;
            var14 = QuestScreenLang.ㅤࣰࣦ࣪
                .ㅤࣦࣵࣥ(var2, ㅤࣦࣵࣥ(this.ㅤࣩࣨࣴ.ㅤࣩ࣭ࣨ + ㅤ࣮࣭ࣺ(this.ㅤࣼࣨࣽ - this.ㅤࣥࣨࣻ) * 28.0F), ㅤࣦࣵࣥ(this.ㅤࣩࣨࣴ.ㅤ࣬ࣾࣨ + ㅤ࣮࣭ࣺ(this.ㅤࣣࣸࣴ - this.ㅤ࣯ࣸࣨ) * 28.0F));
        } else if (var8 && this.ㅤࣣࣻ࣬ == 2) {
            var14 = QuestScreenLang.ㅤ࣯࣮ࣼ.ㅤࣦࣵࣥ(this.ㅤ࣮ࣩࣳ);
        } else if (this.ㅤࣰࣹࣳ != 0 && this.ㅤ࣭ࣺࣧ != 0) {
            QuestLang var15 = this.ㅤࣰࣹࣳ != 1 && this.ㅤࣰࣹࣳ != 4 ? QuestScreenLang.ㅤ࣭ࣻࣻ : QuestScreenLang.ㅤࣶࣶࣧ;
            var14 = Component.empty().append(this.ㅤࣱࣲࣼ.copy().withStyle(ㅤࣦࣵࣥ(this.ㅤࣦࣵࣥ(var1)))).append(var12).append(var15.ㅤ࣮࣭ࣺ());
        } else if (var7) {
            var14 = this.ㅤࣲ࣭࣫.copy().withStyle(ㅤࣦࣵࣥ(this.ㅤࣹࣴࣼ ? var1.ㅤ࣯࣫ࣼ() : var1.ㅤࣦࣵࣥ(-11141291)));
        } else if (this.ㅤࣰࣹࣳ != 0) {
            var14 = this.ㅤࣰࣦࣸ.copy().withStyle(ㅤࣦࣵࣥ(var1.ㅤࣦࣨࣻ()));
        } else {
            var14 = (var9 == 1 ? QuestScreenLang.ㅤࣩࣧࣨ : (var9 == 2 ? QuestScreenLang.ㅤࣣࣥࣷ : (var2 > 1 ? QuestScreenLang.ㅤࣣࣩࣸ : QuestScreenLang.ㅤࣩ࣫ࣳ))).ㅤ࣮࣭ࣺ();
        }

        this.ㅤ࣬ࣨࣥ = ㅤࣵࣽࣼ.ㅤࣦࣵࣥ((Component)var14, var10);
        this.ㅤ࣮ࣦࣦ = var11.width(this.ㅤ࣬ࣨࣥ);
    }

    record ㅤ࣯ࣩࣥ(String quest, boolean link, double x, double y) {
        ㅤ࣯ࣩࣥ(String quest, boolean link, double x, double y) {
            this.quest = quest;
            this.link = link;
            this.x = x;
            this.y = y;
        }

        static ㅤࣶ࣮ࣻ.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ(ㅤ࣯ࣤࣸ var0) {
            return var0.ㅤࣰࣶࣷ != null
                ? new ㅤࣶ࣮ࣻ.ㅤ࣯ࣩࣥ(var0.ㅤࣰࣶࣷ.target().key(), true, var0.ㅤࣰࣶࣷ.ㅤ࣮࣭ࣺ(), var0.ㅤࣰࣶࣷ.ㅤࣦࣨࣻ())
                : new ㅤࣶ࣮ࣻ.ㅤ࣯ࣩࣥ(var0.ㅤ࣫ࣼࣴ.key(), false, 0.0, 0.0);
        }

        static ㅤࣶ࣮ࣻ.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ(QuestDependency var0) {
            return var0 instanceof QuestLink var1
                ? new ㅤࣶ࣮ࣻ.ㅤ࣯ࣩࣥ(var1.target().key(), true, var1.ㅤ࣮࣭ࣺ(), var1.ㅤࣦࣨࣻ())
                : new ㅤࣶ࣮ࣻ.ㅤ࣯ࣩࣥ(((Quest)var0).key(), false, 0.0, 0.0);
        }
    }

    @OnlyIn(Dist.CLIENT)
    final class ㅤࣩࣸࣻ implements CanvasLayer {
        private final ㅤࣲࣤ࣪ ㅤࣺ࣬ࣾ;

        ㅤࣩࣸࣻ(ㅤࣲࣤ࣪ var2) {
            this.ㅤࣺ࣬ࣾ = var2;
        }

        public void draw(CanvasPainter var1, @Nullable CanvasItem var2) {
            if (ㅤࣶ࣮ࣻ.ㅤࣦࣵࣥ() && ㅤࣶ࣮ࣻ.this.ㅤ࣬ࣻࣤ.ㅤࣩࣴࣻ().ㅤࣺ࣬ࣾ() == this.ㅤࣺ࣬ࣾ) {
                ㅤࣰ࣭ࣼ var3 = QuestBookStyle.ㅤࣦࣵࣥ().ㅤࣦࣵࣥ(QuestBookSession.ㅤࣺ࣬ࣾ() || this.ㅤࣺ࣬ࣾ.ㅤࣺ࣬ࣾ);
                float var4 = var1.px(2.0F);
                int var5 = var3.ㅤࣹࣦ࣪();
                int var6 = var3.ㅤࣥࣼࣷ();

                for (int var7 = 0; var7 < ㅤࣶ࣮ࣻ.this.ㅤࣲ࣯ࣻ.size(); var7++) {
                    Op var8 = (Op)ㅤࣶ࣮ࣻ.this.ㅤࣲ࣯ࣻ.get(var7);
                    if (this.ㅤࣺ࣬ࣾ.ㅤࣦࣵࣥ.ㅤࣦࣨࣻ().equals(var8.chapter())) {
                        this.ㅤࣦࣵࣥ(var1, (float)(var8.x() * 28.0), (float)(var8.y() * 28.0), var4, var6);
                    }
                }

                if (ㅤࣶ࣮ࣻ.this.ㅤࣺ࣬ࣾ()) {
                    ObjectArrayList var13 = ㅤࣶ࣮ࣻ.this.ㅤ࣫ࣼࣴ();

                    for (int var14 = 0; var14 < var13.size(); var14++) {
                        this.ㅤࣦࣵࣥ(var1, (ㅤ࣯ࣤࣸ)var13.get(var14), 0.0F, 0.0F, var4, var5);
                    }

                    if (ㅤࣶ࣮ࣻ.this.ㅤࣰࣹࣳ != 0) {
                        ㅤ࣯ࣤࣸ var17;
                        this.ㅤࣦࣵࣥ(var1, var3, var2 instanceof ㅤ࣯ࣤࣸ ? (var17 = (ㅤ࣯ࣤࣸ)var2) : null, var4, var5, var6);
                    } else if (ㅤࣶ࣮ࣻ.this.ㅤࣲࣹ࣬) {
                        if (ㅤࣶ࣮ࣻ.this.ㅤࣣࣻ࣬ == 1 && ㅤࣶ࣮ࣻ.this.ㅤࣩࣨࣴ != null) {
                            float var16 = ㅤࣶ࣮ࣻ.ㅤ࣮࣭ࣺ(ㅤࣶ࣮ࣻ.this.ㅤࣼࣨࣽ - ㅤࣶ࣮ࣻ.this.ㅤࣥࣨࣻ) * 28.0F;
                            float var10 = ㅤࣶ࣮ࣻ.ㅤ࣮࣭ࣺ(ㅤࣶ࣮ࣻ.this.ㅤࣣࣸࣴ - ㅤࣶ࣮ࣻ.this.ㅤ࣯ࣸࣨ) * 28.0F;
                            boolean var11;
                            if (!(var11 = ㅤࣶ࣮ࣻ.this.ㅤ࣮࣭ࣺ(ㅤࣶ࣮ࣻ.this.ㅤࣩࣨࣴ))) {
                                this.ㅤࣦࣵࣥ(var1, ㅤࣶ࣮ࣻ.this.ㅤࣩࣨࣴ, var16, var10, var4, var6);
                            } else {
                                for (int var12 = 0; var12 < var13.size(); var12++) {
                                    this.ㅤࣦࣵࣥ(var1, (ㅤ࣯ࣤࣸ)var13.get(var12), var16, var10, var4, var6);
                                }
                            }

                            this.ㅤࣦࣵࣥ(var1, ㅤࣶ࣮ࣻ.this.ㅤࣩࣨࣴ.ㅤࣩ࣭ࣨ + var16, ㅤࣶ࣮ࣻ.this.ㅤࣩࣨࣴ.ㅤ࣬ࣾࣨ + var10, var11, var6 & 16777215 | -1879048192);
                        } else if (ㅤࣶ࣮ࣻ.this.ㅤࣣࣻ࣬ == 3 && ㅤࣶ࣮ࣻ.this.ㅤࣩࣨࣴ != null) {
                            ㅤ࣯ࣤࣸ var15 = ㅤࣶ࣮ࣻ.this.ㅤ࣮࣮ࣷ;
                            ㅤࣶ࣮ࣻ.this.ㅤࣦࣵࣥ(var15, (byte)0);
                            this.ㅤࣦࣵࣥ(var1, ㅤࣶ࣮ࣻ.this.ㅤࣩࣨࣴ, 0.0F, 0.0F, var4, var5);
                            if (var15 == null) {
                                this.ㅤࣦࣵࣥ(var1, ㅤࣶ࣮ࣻ.this.ㅤࣩࣨࣴ.ㅤࣩ࣭ࣨ, ㅤࣶ࣮ࣻ.this.ㅤࣩࣨࣴ.ㅤ࣬ࣾࣨ, ㅤࣶ࣮ࣻ.this.ㅤࣼࣨࣽ, ㅤࣶ࣮ࣻ.this.ㅤࣣࣸࣴ, 0.0F, var4, var3.ㅤ࣯ࣴ࣪());
                            } else {
                                int var9 = ㅤࣶ࣮ࣻ.this.ㅤࣦࣵࣥ(var3);
                                this.ㅤࣦࣵࣥ(var1, var15, 0.0F, 0.0F, var4, var9);
                                this.ㅤࣦࣵࣥ(var1, ㅤࣶ࣮ࣻ.this.ㅤࣩࣨࣴ.ㅤࣩ࣭ࣨ, ㅤࣶ࣮ࣻ.this.ㅤࣩࣨࣴ.ㅤ࣬ࣾࣨ, var15.ㅤࣩ࣭ࣨ, var15.ㅤ࣬ࣾࣨ, var15.ㅤࣲ࣮ࣤ + var4 * 3.0F, var4, var9);
                            }
                        } else {
                            if (ㅤࣶ࣮ࣻ.this.ㅤࣣࣻ࣬ == 2) {
                                this.ㅤࣦࣵࣥ(
                                    var1,
                                    Math.min(ㅤࣶ࣮ࣻ.this.ㅤࣥࣨࣻ, ㅤࣶ࣮ࣻ.this.ㅤࣼࣨࣽ),
                                    Math.min(ㅤࣶ࣮ࣻ.this.ㅤ࣯ࣸࣨ, ㅤࣶ࣮ࣻ.this.ㅤࣣࣸࣴ),
                                    Math.max(ㅤࣶ࣮ࣻ.this.ㅤࣥࣨࣻ, ㅤࣶ࣮ࣻ.this.ㅤࣼࣨࣽ),
                                    Math.max(ㅤࣶ࣮ࣻ.this.ㅤ࣯ࣸࣨ, ㅤࣶ࣮ࣻ.this.ㅤࣣࣸࣴ),
                                    var1.px(1.0F),
                                    var3.ㅤ࣯ࣴ࣪()
                                );
                            }
                        }
                    }
                }
            }
        }

        private void ㅤࣦࣵࣥ(CanvasPainter var1, ㅤࣰ࣭ࣼ var2, @Nullable ㅤ࣯ࣤࣸ var3, float var4, int var5, int var6) {
            ㅤ࣯ࣤࣸ var7;
            if ((var7 = ㅤࣶ࣮ࣻ.this.ㅤࣲࣺ࣬ == null ? null : this.ㅤࣺ࣬ࣾ.ㅤࣦࣵࣥ(ㅤࣶ࣮ࣻ.this.ㅤࣲࣺ࣬)) != null) {
                this.ㅤࣦࣵࣥ(var1, var7, 0.0F, 0.0F, var4, var5);
            }

            if (ㅤࣶ࣮ࣻ.this.ㅤࣰࣹࣳ == 2) {
                if (!Float.isNaN(var1.mouseX())) {
                    this.ㅤࣦࣵࣥ(var1, ㅤࣶ࣮ࣻ.ㅤࣺ࣬ࣾ(var1.mouseX()) * 28.0F, ㅤࣶ࣮ࣻ.ㅤࣺ࣬ࣾ(var1.mouseY()) * 28.0F, var4, var6);
                }
            } else {
                if (var3 != null && var3.ㅤ࣫ࣼࣴ == ㅤࣶ࣮ࣻ.this.ㅤࣲࣺ࣬) {
                    var3 = null;
                }

                ㅤࣶ࣮ࣻ.this.ㅤࣦࣵࣥ(var3, ㅤࣶ࣮ࣻ.this.ㅤࣰࣹࣳ);
                if (var3 != null) {
                    int var8 = ㅤࣶ࣮ࣻ.this.ㅤࣦࣵࣥ(var2);
                    this.ㅤࣦࣵࣥ(var1, var3, 0.0F, 0.0F, var4, var8);
                    if (var7 != null && ㅤࣶ࣮ࣻ.this.ㅤࣰࣹࣳ != 3) {
                        float var9 = var4 * 3.0F;
                        if (ㅤࣶ࣮ࣻ.this.ㅤࣰࣹࣳ == 4) {
                            this.ㅤࣦࣵࣥ(var1, var7.ㅤࣩ࣭ࣨ, var7.ㅤ࣬ࣾࣨ, var3.ㅤࣩ࣭ࣨ, var3.ㅤ࣬ࣾࣨ, var3.ㅤࣲ࣮ࣤ + var9, var4, var8);
                        } else {
                            this.ㅤࣦࣵࣥ(var1, var3.ㅤࣩ࣭ࣨ, var3.ㅤ࣬ࣾࣨ, var7.ㅤࣩ࣭ࣨ, var7.ㅤ࣬ࣾࣨ, var7.ㅤࣲ࣮ࣤ + var9, var4, var8);
                        }
                    }
                }
            }
        }

        private void ㅤࣦࣵࣥ(CanvasPainter var1, float var2, float var3, boolean var4, int var5) {
            float var6 = var2;
            float var7 = var2;
            float var8 = var3;
            float var9 = var3;
            boolean var10 = false;
            boolean var11 = false;

            for (int var12 = 0; var12 < this.ㅤࣺ࣬ࣾ.ㅤ࣮࣭ࣺ.size(); var12++) {
                ㅤ࣯ࣤࣸ var13;
                if ((var13 = (ㅤ࣯ࣤࣸ)this.ㅤࣺ࣬ࣾ.ㅤ࣮࣭ࣺ.get(var12)).ㅤࣶࣾࣷ && var13 != ㅤࣶ࣮ࣻ.this.ㅤࣩࣨࣴ && (!var4 || !ㅤࣶ࣮ࣻ.this.ㅤ࣮࣭ࣺ(var13))) {
                    if (Math.abs(var13.ㅤࣩ࣭ࣨ - var2) < 0.01F) {
                        var10 = true;
                        var8 = Math.min(var8, var13.ㅤ࣬ࣾࣨ);
                        var9 = Math.max(var9, var13.ㅤ࣬ࣾࣨ);
                    }

                    if (Math.abs(var13.ㅤ࣬ࣾࣨ - var3) < 0.01F) {
                        var11 = true;
                        var6 = Math.min(var6, var13.ㅤࣩ࣭ࣨ);
                        var7 = Math.max(var7, var13.ㅤࣩ࣭ࣨ);
                    }
                }
            }

            float var14 = var1.px(1.0F);
            if (var10) {
                var1.vLine(var2, var8, var9, var14, var5);
            }

            if (var11) {
                var1.hLine(var6, var7, var3, var14, var5);
            }
        }

        private void ㅤࣦࣵࣥ(CanvasPainter var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8) {
            float var9 = var1.px(5.0F);
            boolean var10;
            int var11 = (var10 = Math.abs(var5 - var3) > var6 + var9) ? 0 : (var4 >= var2 ? 1 : -1);
            int var12 = var10 ? (var5 >= var3 ? 1 : -1) : 0;
            float var13 = var4 - var11 * var6;
            var6 = var5 - var12 * var6;
            ㅤࣶ࣮ࣻ.this.ㅤࣦࣻࣧ[0] = var2;
            ㅤࣶ࣮ࣻ.this.ㅤࣦࣻࣧ[1] = var3;
            ㅤࣶ࣮ࣻ.this.ㅤࣦࣻࣧ[2] = var10 ? var4 : var13 - var11 * var9;
            ㅤࣶ࣮ࣻ.this.ㅤࣦࣻࣧ[3] = var3;
            ㅤࣶ࣮ࣻ.this.ㅤࣦࣻࣧ[4] = ㅤࣶ࣮ࣻ.this.ㅤࣦࣻࣧ[2];
            ㅤࣶ࣮ࣻ.this.ㅤࣦࣻࣧ[5] = var10 ? var6 - var12 * var9 : var3;
            var1.path(ㅤࣶ࣮ࣻ.this.ㅤࣦࣻࣧ, var7, var8);
            if (!var10 && Math.abs(var5 - var3) > 0.01F) {
                var1.vLine(ㅤࣶ࣮ࣻ.this.ㅤࣦࣻࣧ[2], var3, var5, var7, var8);
            }

            var1.arrow(var10 ? var4 : var13, var10 ? var6 : var5, var11, var12, var7, 5, var8);
        }

        private void ㅤࣦࣵࣥ(CanvasPainter var1, float var2, float var3, float var4, int var5) {
            float var6 = 12.0F;
            this.ㅤࣦࣵࣥ(var1, var2 - var6, var3 - var6, var2 + var6, var3 + var6, var4, var5);
            var1.hLine(var2 - var6 / 2.0F, var2 + var6 / 2.0F, var3, var4, var5);
            var1.vLine(var2, var3 - var6 / 2.0F, var3 + var6 / 2.0F, var4, var5);
        }

        private void ㅤࣦࣵࣥ(CanvasPainter var1, ㅤ࣯ࣤࣸ var2, float var3, float var4, float var5, int var6) {
            float var7 = var2.ㅤࣲ࣮ࣤ + var5 * 2.0F;
            var3 = var2.ㅤࣩ࣭ࣨ + var3;
            float var8 = var2.ㅤ࣬ࣾࣨ + var4;
            this.ㅤࣦࣵࣥ(var1, var3 - var7, var8 - var7, var3 + var7, var8 + var7, var5, var6);
        }

        private void ㅤࣦࣵࣥ(CanvasPainter var1, float var2, float var3, float var4, float var5, float var6, int var7) {
            var1.hLine(var2, var4, var3, var6, var7);
            var1.hLine(var2, var4, var5, var6, var7);
            var1.vLine(var2, var3, var5, var6, var7);
            var1.vLine(var4, var3, var5, var6, var7);
        }
    }
}
