package com.gtolib;

import com.gregtechceu.gtceu.uipro.render.UIText;
import com.gtocore.common.quest.hot.QuestEditQueue;
import com.gtocore.common.quest.hot.QuestHot;
import com.gtocore.common.quest.hot.QuestHot.Result;
import com.gtolib.api.quest.Quest;
import com.gtolib.api.quest.QuestDependency;
import com.gtolib.api.quest.QuestLink;
import com.gtolib.api.quest.QuestScreenLang;
import com.gtolib.quest.client.book.QuestBookStyle;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.util.Collections;
import java.util.List;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.Nullable;

@OnlyIn(Dist.CLIENT)
final class ㅤ࣯ࣴࣷ extends ㅤࣱࣾ࣪ implements ㅤࣲ࣫ࣷ {
    private static final int ㅤ࣭ࣩࣶ = 16;
    private static final int ㅤࣹࣦ࣪ = 220;
    private static final int ㅤࣲࣶࣥ = 8;
    private static final byte ㅤࣩࣴࣻ = 0;
    private static final byte ㅤ࣮ࣽࣨ = 1;
    private static final byte ㅤࣹ࣪ࣵ = 2;
    private static final byte ㅤ࣫ࣼࣴ = 3;
    private static final byte ㅤࣱࣾࣧ = 4;
    private static final byte ㅤࣰࣶࣷ = 5;
    private static final byte ㅤࣩ࣭ࣨ = 6;
    private static final byte ㅤ࣬ࣾࣨ = 7;
    private static final byte ㅤࣲ࣮ࣤ = 8;
    private static final byte ㅤࣶࣵࣤ = 9;
    private static final byte ㅤࣲࣦࣵ = 10;
    private static final byte ㅤࣶࣾࣷ = 11;
    private final ㅤࣶ࣮ࣻ ㅤ࣬ࣻࣤ;
    @Nullable
    private QuestLink ㅤࣶࣻࣧ;
    @Nullable
    private final String ㅤࣳࣥࣸ;
    private final float ㅤࣺ࣪ࣼ;
    private final float ㅤࣶࣹࣳ;
    private final ObjectArrayList<ㅤ࣯ࣴࣷ.ㅤࣩࣸࣻ> ㅤ࣯࣫ࣼ = new ObjectArrayList();
    private int ㅤࣣࣻ࣬ = -1;
    private boolean ㅤࣩࣨࣴ;
    private final FormattedCharSequence ㅤ࣮࣮ࣷ = QuestScreenLang.ㅤ࣭ࣷࣨ.ㅤ࣮࣭ࣺ().getVisualOrderText();

    ㅤ࣯ࣴࣷ(ㅤࣰࣲ࣫ var1, ㅤࣶ࣮ࣻ var2, QuestLink var3, int var4, int var5) {
        super(var1, QuestScreenLang.ㅤ࣭ࣩࣹ.ㅤࣦࣵࣥ(ㅤࣱࣳࣴ.ㅤࣺ࣬ࣾ(var3.target())));
        this.ㅤ࣬ࣻࣤ = var2;
        this.ㅤࣶࣻࣧ = var3;
        this.ㅤࣳࣥࣸ = QuestHot.identity(var3);
        this.ㅤࣺ࣪ࣼ = 0.0F;
        this.ㅤࣶࣹࣳ = 0.0F;
        this.ㅤࣲࣶࣥ();
        this.ㅤࣺ࣬ࣾ(var4, var5, 220, this.ㅤࣺ࣬ࣾ(this.ㅤ࣯࣫ࣼ.size() << 4));
    }

    ㅤ࣯ࣴࣷ(ㅤࣰࣲ࣫ var1, ㅤࣶ࣮ࣻ var2, float var3, float var4, int var5, int var6) {
        super(var1, QuestScreenLang.ㅤࣺࣾ࣬.ㅤ࣮࣭ࣺ());
        this.ㅤ࣬ࣻࣤ = var2;
        this.ㅤࣶࣻࣧ = null;
        this.ㅤࣳࣥࣸ = null;
        this.ㅤࣺ࣪ࣼ = var3;
        this.ㅤࣶࣹࣳ = var4;
        this.ㅤࣲࣶࣥ();
        this.ㅤࣺ࣬ࣾ(var5, var6, 220, this.ㅤࣺ࣬ࣾ(this.ㅤ࣯࣫ࣼ.size() << 4));
    }

    @Override
    public boolean ㅤࣺ࣬ࣾ() {
        if (this.ㅤࣳࣥࣸ != null) {
            QuestDependency var1;
            if (!((var1 = QuestHot.objectOf(this.ㅤࣳࣥࣸ)) instanceof QuestLink)) {
                return false;
            }

            var1 = var1;
            this.ㅤࣶࣻࣧ = var1;
        }

        this.ㅤࣣࣻ࣬ = -1;
        return true;
    }

    private void ㅤࣲࣶࣥ() {
        this.ㅤࣣࣻ࣬ = QuestEditQueue.version();
        this.ㅤ࣯࣫ࣼ.clear();
        if (this.ㅤࣶࣻࣧ != null) {
            this.ㅤࣦࣵࣥ((byte)0, QuestScreenLang.ㅤࣲ࣮ࣳ.ㅤ࣮࣭ࣺ(), true);
            this.ㅤࣦࣵࣥ((byte)1, QuestScreenLang.ㅤࣹࣶࣸ.ㅤ࣮࣭ࣺ(), true);
            this.ㅤࣦࣵࣥ((byte)2, QuestScreenLang.ㅤࣤࣽࣤ.ㅤ࣮࣭ࣺ(), true);
            this.ㅤࣦࣵࣥ((byte)3, QuestScreenLang.ㅤ࣭ࣸࣧ.ㅤ࣮࣭ࣺ(), true);
            this.ㅤࣦࣵࣥ((byte)4, QuestScreenLang.ㅤࣲࣵࣳ.ㅤ࣮࣭ࣺ(), true);
        } else {
            int var1;
            if ((var1 = this.ㅤ࣬ࣻࣤ.ㅤ࣭ࣤࣳ()) > 1) {
                this.ㅤࣦࣵࣥ((byte)5, QuestScreenLang.ㅤ࣯ࣶ࣮.ㅤࣦࣵࣥ(var1), true);
            }

            this.ㅤࣦࣵࣥ((byte)6, QuestScreenLang.ㅤ࣬ࣸࣽ.ㅤ࣮࣭ࣺ(), true);
            String var2 = QuestEditQueue.undoLabel();
            this.ㅤࣦࣵࣥ((byte)7, (Component)(var2 == null ? QuestScreenLang.ㅤࣺࣸࣥ.ㅤ࣮࣭ࣺ() : QuestScreenLang.ㅤࣩࣶࣷ.ㅤࣦࣵࣥ(var2)), var2 != null);
            var2 = QuestEditQueue.redoLabel();
            this.ㅤࣦࣵࣥ((byte)8, (Component)(var2 == null ? QuestScreenLang.ㅤ࣭ࣥࣽ.ㅤ࣮࣭ࣺ() : QuestScreenLang.ㅤ࣮ࣹࣴ.ㅤࣦࣵࣥ(var2)), var2 != null);
            int var4 = QuestEditQueue.pendingCount();
            this.ㅤࣦࣵࣥ((byte)9, (Component)(var4 == 0 ? QuestScreenLang.ㅤࣩࣺ࣮.ㅤ࣮࣭ࣺ() : QuestScreenLang.ㅤࣹࣺ࣬.ㅤࣦࣵࣥ(var4)), var4 > 0);
            this.ㅤࣦࣵࣥ((byte)10, QuestScreenLang.ㅤࣣࣸࣥ.ㅤ࣮࣭ࣺ(), true);
            this.ㅤࣦࣵࣥ((byte)11, QuestScreenLang.ㅤࣵ࣫ࣷ.ㅤ࣮࣭ࣺ(), var1 > 0);
        }
    }

    private void ㅤࣦࣵࣥ(byte var1, Component var2, boolean var3) {
        String var4 = var1 == 7 ? "Ctrl+Z" : (var1 == 8 ? "Ctrl+Y" : "");
        int var5 = 206 - (var4.isEmpty() ? 0 : UIText.font().width(var4) + 6);
        this.ㅤ࣯࣫ࣼ.add(new ㅤ࣯ࣴࣷ.ㅤࣩࣸࣻ(var1, ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var2, var5), var3, var4));
    }

    @Override
    protected void ㅤࣺ࣬ࣾ(GuiGraphics var1, QuestBookStyle var2, ㅤࣰ࣭ࣼ var3, int var4, int var5, int var6) {
        if (this.ㅤࣣࣻ࣬ != QuestEditQueue.version()) {
            this.ㅤࣲࣶࣥ();
            this.ㅤࣺ࣬ࣾ(this.ㅤࣥࣼࣷ(), this.ㅤࣱࣳࣥ(), 220, this.ㅤࣺ࣬ࣾ(this.ㅤ࣯࣫ࣼ.size() << 4));
            this.ㅤࣹࣦ࣪();
        }

        Font var13 = UIText.font();
        int var7 = this.ㅤ࣭ࣩࣶ() - 2;

        for (int var8 = 0; var8 < this.ㅤ࣯࣫ࣼ.size(); var8++) {
            ㅤ࣯ࣴࣷ.ㅤࣩࣸࣻ var9 = (ㅤ࣯ࣴࣷ.ㅤࣩࣸࣻ)this.ㅤ࣯࣫ࣼ.get(var8);
            int var10 = var5 + (var8 << 4);
            ㅤࣵࣽࣼ.ㅤ࣮࣭ࣺ(var1, var4 + 2, var10, var7, 16, false, var9.enabled && var8 == var6);
            boolean var11;
            if ((var11 = var9.kind == 4 || var9.kind == 5) && var8 > 0) {
                ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var1, var3, var4 + 2 + 4, var4 + 2 + var7 - 4, var10 - 1);
            }

            FormattedCharSequence var12 = var11 && this.ㅤࣩࣨࣴ ? this.ㅤ࣮࣮ࣷ : var9.text;
            var1.drawString(var13, var12, var4 + 8, UIText.centerY(var10, 16), !var9.enabled ? var3.ㅤࣱࣳࣥ() : (var11 ? var3.ㅤ࣯࣫ࣼ() : var3.ㅤࣦࣨࣻ()), false);
            if (!var9.shortcut.isEmpty()) {
                var1.drawString(
                    var13,
                    var9.shortcut,
                    var4 + 2 + var7 - 4 - var13.width(var9.shortcut),
                    UIText.centerY(var10, 16),
                    var9.enabled ? var3.ㅤ࣯ࣴ࣪() : var3.ㅤࣱࣳࣥ(),
                    false
                );
            }
        }
    }

    @Override
    protected int ㅤࣦࣵࣥ(int var1, int var2) {
        var1 = var2 / 16;
        return var2 >= 0 && var1 < this.ㅤ࣯࣫ࣼ.size() ? var1 : -1;
    }

    @Override
    protected void ㅤࣦࣵࣥ(int var1, int var2, int var3, int var4) {
        if (var2 == 0) {
            ㅤ࣯ࣴࣷ.ㅤࣩࣸࣻ var5;
            if ((var5 = (ㅤ࣯ࣴࣷ.ㅤࣩࣸࣻ)this.ㅤ࣯࣫ࣼ.get(var1)).enabled) {
                if (var5.kind != 4 && var5.kind != 5) {
                    this.ㅤࣩࣨࣴ = false;
                }

                ㅤࣵࣽࣼ.ㅤࣦࣵࣥ();
                Quest var7 = this.ㅤࣶࣻࣧ == null ? null : this.ㅤࣶࣻࣧ.target();
                switch (var5.kind) {
                    case 0:
                        if (var7 != null) {
                            this.ㅤࣹࣳࣷ.ㅤࣦࣵࣥ(new ㅤࣲࣩࣣ(this.ㅤࣹࣳࣷ, this.ㅤ࣬ࣻࣤ, var7, new ObjectArrayList()));
                            return;
                        }
                        break;
                    case 1:
                        if (var7 == null) {
                            return;
                        }

                        this.ㅤࣹࣳࣷ.ㅤࣦࣨࣻ();
                        this.ㅤࣹࣳࣷ.ㅤࣦࣵࣥ(var7.chapter(), var7);
                        this.ㅤ࣬ࣻࣤ.ㅤࣦࣵࣥ((QuestDependency)var7);
                        return;
                    case 2:
                        if (var7 != null) {
                            this.ㅤ࣬ࣻࣤ.ㅤࣦࣵࣥ((byte)2, var7, null, QuestScreenLang.ㅤࣹࣼࣻ.ㅤ࣮࣭ࣺ(), null);
                            return;
                        }
                        break;
                    case 3:
                        if (this.ㅤࣶࣻࣧ != null) {
                            this.ㅤ࣬ࣻࣤ.ㅤࣦࣵࣥ(QuestHot.openInEditor(this.ㅤࣶࣻࣧ));
                            return;
                        }
                        break;
                    case 4:
                    case 5:
                        if (!this.ㅤࣩࣨࣴ) {
                            this.ㅤࣩࣨࣴ = true;
                            return;
                        }

                        this.ㅤࣹࣳࣷ.ㅤࣦࣨࣻ();
                        if (var5.kind == 5) {
                            this.ㅤ࣬ࣻࣤ.ㅤࣹࣳࣷ();
                            return;
                        }

                        Result var6 = QuestHot.delete(Collections.singletonList(this.ㅤࣶࣻࣧ));
                        this.ㅤ࣬ࣻࣤ.ㅤࣦࣵࣥ(var6);
                        if (var6.ok()) {
                            this.ㅤ࣬ࣻࣤ.ㅤࣲࣦࣻ();
                        }

                        return;
                    case 6:
                        this.ㅤࣹࣳࣷ.ㅤࣦࣵࣥ(new ㅤࣺࣼࣸ(this.ㅤࣹࣳࣷ, this, QuestScreenLang.ㅤ࣮ࣽࣾ.ㅤ࣮࣭ࣺ(), var1x -> {
                            this.ㅤࣹࣳࣷ.ㅤࣦࣨࣻ();
                            this.ㅤ࣬ࣻࣤ.ㅤࣦࣵࣥ(this.ㅤࣺ࣪ࣼ, this.ㅤࣶࣹࣳ, var1x);
                        }));
                        return;
                    case 7:
                        this.ㅤ࣬ࣻࣤ.ㅤࣦࣵࣥ(QuestHot.undo());
                        return;
                    case 8:
                        this.ㅤ࣬ࣻࣤ.ㅤࣦࣵࣥ(QuestHot.redo());
                        return;
                    case 9:
                        QuestHot.flushNow();
                        this.ㅤࣹࣳࣷ.ㅤࣦࣨࣻ();
                        return;
                    case 10:
                        this.ㅤ࣬ࣻࣤ.ㅤࣲ࣯ࣣ();
                        this.ㅤࣹࣳࣷ.ㅤࣦࣨࣻ();
                        return;
                    case 11:
                        this.ㅤ࣬ࣻࣤ.ㅤࣲࣦࣻ();
                        this.ㅤࣹࣳࣷ.ㅤࣦࣨࣻ();
                }
            }
        }
    }

    @Override
    protected ItemStack ㅤࣦࣵࣥ(int var1, List<Component> var2) {
        return ItemStack.EMPTY;
    }

    record ㅤࣩࣸࣻ(byte kind, FormattedCharSequence text, boolean enabled, String shortcut) {
        ㅤࣩࣸࣻ(byte kind, FormattedCharSequence text, boolean enabled, String shortcut) {
            this.kind = kind;
            this.text = text;
            this.enabled = enabled;
            this.shortcut = shortcut;
        }
    }
}
