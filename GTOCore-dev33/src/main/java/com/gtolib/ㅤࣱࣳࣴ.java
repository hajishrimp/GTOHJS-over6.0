package com.gtolib;

import com.gtolib.api.quest.Quest;
import com.gtolib.api.quest.QuestChapter;
import com.gtolib.api.quest.QuestDetailLang;
import com.gtolib.api.quest.QuestLang;
import com.gtolib.api.quest.QuestObject;
import com.gtolib.api.quest.reward.Reward;
import com.gtolib.api.quest.task.Task;
import com.gtolib.quest.client.book.QuestBookStyle;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.Nullable;

@OnlyIn(Dist.CLIENT)
public final class ㅤࣱࣳࣴ {
    private static final int ㅤࣦࣵࣥ = 2;

    private ㅤࣱࣳࣴ() {
    }

    public static void ㅤࣦࣵࣥ(List<Component> var0, ㅤࣱࣤࣸ var1, UUID var2, Quest var3, long var4) {
        ㅤࣦࣵࣥ(var0, var1, var2, var3, var4, null, false);
    }

    public static void ㅤࣦࣵࣥ(List<Component> var0, ㅤࣱࣤࣸ var1, UUID var2, Quest var3, long var4, @Nullable QuestChapter var6) {
        ㅤࣦࣵࣥ(var0, var1, var2, var3, var4, var6, true);
    }

    public static void ㅤࣦࣵࣥ(List<Component> var0, ㅤࣱࣤࣸ var1, UUID var2, Quest var3, long var4, @Nullable QuestChapter var6, boolean var7) {
        ㅤࣰ࣭ࣼ var8 = QuestBookStyle.ㅤࣦࣵࣥ().ㅤࣦࣵࣥ(true);
        int var9 = var0.size();
        ㅤࣦࣵࣥ(var0, var3.ㅤࣲࣦࣻ());
        if (var0.size() == var9) {
            var0.add(Component.literal(var3.key()));
        }

        if (var3.ㅤࣹࣦ࣪()) {
            var9 = var0.size();
            ㅤࣦࣵࣥ(var0, var3.ㅤ࣭ࣩࣶ());
            Style var10 = ㅤࣦࣵࣥ(var8.ㅤ࣪ࣴ࣪());

            for (int var11 = var9; var11 < var0.size(); var11++) {
                var0.set(var11, Component.empty().append((Component)var0.get(var11)).withStyle(var10));
            }
        }

        int var13 = ㅤࣺࣸࣳ.ㅤࣦࣵࣥ(var1, var3, var4);
        ObjectArrayList var18;
        int var21 = (var18 = ㅤࣦࣵࣥ(var1, var3, var4, (byte)var13) ? new ObjectArrayList() : null) == null ? 0 : ㅤࣦࣵࣥ(var1, var3, var18);
        if (var18 != null && var21 > 0) {
            var0.add(ㅤࣦࣵࣥ(var21, var18, ㅤࣰ࣭ࣼ.ㅤࣺ࣬ࣾ()));
            if ((var13 = ㅤࣦࣵࣥ(var3)) > 0) {
                var0.add(QuestDetailLang.ㅤࣩ࣭ࣨ.ㅤࣦࣵࣥ(var13).withStyle(ChatFormatting.GRAY));
            }
        } else {
            var0.add(ㅤࣦࣵࣥ(var1, var2, var3, var4, (byte)var13));
        }

        ObjectList var15;
        if (!(var15 = var3.ㅤࣩ࣭ࣨ()).isEmpty()) {
            MutableComponent var16 = QuestDetailLang.ㅤࣰࣹࣳ.ㅤࣦࣵࣥ(ㅤࣱࣱ࣬.ㅤ࣯ࣴ࣪(var1, var3), var15.size());
            int var19;
            if ((var19 = ㅤࣱࣱ࣬.ㅤࣺ࣬ࣾ(var1, (QuestObject)var3)) > 0 && var19 < 100) {
                var16.append(QuestDetailLang.ㅤ࣬ࣻࣤ.ㅤ࣮࣭ࣺ()).append(QuestDetailLang.ㅤࣲࣺ࣬.ㅤࣦࣵࣥ(var19));
            }

            var0.add(var16.withStyle(ChatFormatting.GRAY));
        }

        ㅤࣦࣵࣥ(var0, var1, var2, var3);
        MutableComponent var17;
        if ((var17 = ㅤࣺࣸࣳ.ㅤࣦࣵࣥ(var1, var3)) != null) {
            var0.add(var17.withStyle(ChatFormatting.GRAY));
        }

        if (var6 != null && var6 != var3.chapter()) {
            var0.add(QuestDetailLang.ㅤࣶࣵࣤ.ㅤࣦࣵࣥ(ㅤࣦࣵࣥ(var3.chapter())).withStyle(ChatFormatting.DARK_GRAY));
        }

        if (var7 && ㅤࣱࣱ࣬.ㅤࣦࣨࣻ(var1, var3, var4)) {
            QuestLang var20 = var1.ㅤࣦࣵࣥ(var2).ㅤࣦࣵࣥ(var3) ? QuestDetailLang.ㅤࣣࣾࣤ : QuestDetailLang.ㅤࣰࣦࣸ;
            var0.add(var20.ㅤ࣮࣭ࣺ().copy().withStyle(ㅤࣦࣵࣥ(var8.ㅤࣲࣵࣴ())));
        }
    }

    public static boolean ㅤࣦࣵࣥ(ㅤࣱࣤࣸ var0, UUID var1, Quest var2, byte var3) {
        return var3 == 0 && ㅤࣱࣱ࣬.ㅤࣦࣵࣥ(var0, var1, var2);
    }

    private static MutableComponent ㅤࣦࣵࣥ(ㅤࣱࣤࣸ var0, UUID var1, Quest var2, long var3, byte var5) {
        QuestBookStyle var6;
        Style var7 = ㅤࣦࣵࣥ(ㅤࣺࣸࣳ.ㅤࣦࣵࣥ(var6 = QuestBookStyle.ㅤࣦࣵࣥ(), var5));
        return !ㅤࣦࣵࣥ(var0, var1, var2, var5)
            ? ㅤࣺࣸࣳ.ㅤࣦࣵࣥ(var0, var1, var2, var3, var5).withStyle(var7)
            : Component.empty()
                .append(QuestDetailLang.ㅤࣥࣨࣻ.ㅤ࣮࣭ࣺ().copy().withStyle(var7))
                .append(QuestDetailLang.ㅤ࣬ࣻࣤ.ㅤ࣮࣭ࣺ().copy().withStyle(var7))
                .append(QuestDetailLang.ㅤ࣮ࣩࣳ.ㅤ࣮࣭ࣺ().copy().withStyle(ㅤࣦࣵࣥ(var6.ㅤࣦࣵࣥ(true).ㅤ࣯࣫ࣼ())));
    }

    private static void ㅤࣦࣵࣥ(List<Component> var0, ㅤࣱࣤࣸ var1, UUID var2, Quest var3) {
        ObjectList var9 = ㅤࣱࣱ࣬.ㅤࣦࣵࣥ(var1, var3);
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;

        for (int var7 = 0; var7 < var9.size(); var7++) {
            Reward var8;
            if (ㅤࣱࣱ࣬.ㅤࣦࣵࣥ(var8 = (Reward)var9.get(var7))) {
                var4++;
                if (var1.ㅤࣦࣵࣥ(var2, var8)) {
                    var6++;
                } else if (ㅤࣱࣱ࣬.ㅤࣦࣵࣥ(var1, var2, var8)) {
                    var5++;
                }
            }
        }

        if (var4 != 0) {
            MutableComponent var10 = QuestDetailLang.ㅤࣰࣱࣽ.ㅤࣦࣵࣥ(var4).withStyle(ChatFormatting.GRAY);
            if (var5 > 0) {
                var10.append(QuestDetailLang.ㅤ࣬ࣻࣤ.ㅤ࣮࣭ࣺ().copy().withStyle(ChatFormatting.GRAY));
                var10.append(QuestDetailLang.ㅤ࣪ࣴ࣪.ㅤࣦࣵࣥ(var5).withStyle(ChatFormatting.GOLD));
            } else if (var6 == var4) {
                var10.append(QuestDetailLang.ㅤ࣬ࣻࣤ.ㅤ࣮࣭ࣺ().copy().withStyle(ChatFormatting.GRAY));
                var10.append(QuestDetailLang.ㅤࣲࣵࣴ.ㅤ࣮࣭ࣺ().copy().withStyle(ChatFormatting.GREEN));
            }

            var0.add(var10);
        }
    }

    static boolean ㅤࣦࣵࣥ(ㅤࣱࣤࣸ var0, Quest var1, long var2, byte var4) {
        return var4 == 3 && ㅤࣱࣱ࣬.ㅤࣱࣳࣥ(var0, var1, var2) == QuestLang.ㅤࣲ࣯ࣣ.ㅤ࣮࣭ࣺ();
    }

    static int ㅤࣦࣵࣥ(ㅤࣱࣤࣸ var0, Quest var1, List<QuestObject> var2) {
        ObjectList var3 = var1.ㅤࣶࣾࣷ();
        boolean var7 = var1.ㅤࣶࣻࣧ().ㅤ࣮࣭ࣺ();
        int var4 = 0;

        for (int var5 = 0; var5 < var3.size(); var5++) {
            QuestObject var6 = (QuestObject)var3.get(var5);
            if (var7 ? !var0.ㅤࣦࣵࣥ(var6) : !var0.ㅤࣺ࣬ࣾ(var6)) {
                var4++;
                if (ㅤࣦࣵࣥ(var0, var6)) {
                    var2.add(var6);
                }
            }
        }

        return var4;
    }

    static int ㅤࣦࣵࣥ(Quest var0) {
        int var1;
        if ((var1 = var0.ㅤࣳࣥࣸ()) <= 0 && var0.ㅤࣶࣻࣧ().ㅤࣺ࣬ࣾ() && var0.ㅤࣶࣾࣷ().size() > 1) {
            var1 = 1;
        }

        return var1;
    }

    static MutableComponent ㅤࣦࣵࣥ(int var0, List<QuestObject> var1, ㅤࣰ࣭ࣼ var2) {
        Style var3 = ㅤࣦࣵࣥ(var2.ㅤ࣯ࣴ࣪());
        int var4;
        if ((var4 = Math.min(2, var1.size())) == 0) {
            return QuestDetailLang.ㅤࣧࣼࣤ.ㅤࣦࣵࣥ(var0).withStyle(var3);
        }

        StringBuilder var5 = new StringBuilder(ㅤࣦࣵࣥ((QuestObject)var1.get(0)));
        String var6 = QuestDetailLang.ㅤࣶࣻࣧ.ㅤ࣮࣭ࣺ().getString();

        for (int var7 = 1; var7 < var4; var7++) {
            var5.append(var6).append(ㅤࣦࣵࣥ((QuestObject)var1.get(var7)));
        }

        MutableComponent var8 = ㅤࣦࣵࣥ(var5.toString(), var2);
        return (var0 > var4 ? QuestDetailLang.ㅤࣲ࣮࣭.ㅤࣦࣵࣥ(var8, var0) : QuestDetailLang.ㅤࣦࣻࣧ.ㅤࣦࣵࣥ(var8)).withStyle(var3);
    }

    static MutableComponent ㅤࣦࣵࣥ(String var0, ㅤࣰ࣭ࣼ var1) {
        return Component.literal(var0).withStyle(ㅤࣦࣵࣥ(var1.ㅤࣰࣹࣳ()));
    }

    static String ㅤࣦࣵࣥ(QuestObject var0) {
        return ㅤࣺ࣬ࣾ(var0).getString();
    }

    static Style ㅤࣦࣵࣥ(int var0) {
        return Style.EMPTY.withColor(TextColor.fromRgb(var0 & 16777215));
    }

    static boolean ㅤࣦࣵࣥ(ㅤࣱࣤࣸ var0, QuestObject var1) {
        if (var1 instanceof Quest var4) {
            return ㅤࣱࣱ࣬.ㅤࣦࣨࣻ(var0, var4);
        } else if (var1 instanceof Task var3) {
            return ㅤࣱࣱ࣬.ㅤࣦࣨࣻ(var0, var3.ㅤ࣬ࣻࣤ());
        } else {
            return var1 instanceof QuestChapter var2 ? ㅤࣱࣱ࣬.ㅤࣦࣵࣥ(var0, var2) : false;
        }
    }

    static MutableComponent ㅤࣺ࣬ࣾ(QuestObject var0) {
        if (var0 instanceof Quest) {
            Quest var3;
            return ㅤࣺ࣬ࣾ(var3 = (Quest)var0);
        } else if (var0 instanceof Task) {
            Task var2;
            return ㅤࣺ࣬ࣾ((var2 = (Task)var0).ㅤ࣬ࣻࣤ()).append(Component.literal(" / ").withStyle(ChatFormatting.DARK_GRAY)).append(var2.ㅤࣲࣦࣻ());
        } else {
            QuestChapter var1;
            return var0 instanceof QuestChapter ? ㅤࣦࣵࣥ(var1 = (QuestChapter)var0) : var0.ㅤࣲࣦࣻ().copy();
        }
    }

    public static MutableComponent ㅤࣺ࣬ࣾ(Quest var0) {
        return var0.ㅤࣲࣦࣻ().copy();
    }

    public static MutableComponent ㅤࣦࣵࣥ(QuestChapter var0) {
        return var0.ㅤࣲࣦࣻ().copy();
    }

    public static void ㅤࣦࣵࣥ(List<Component> var0, Component var1) {
        MutableComponent var2 = Component.empty();
        var1.visit((var2x, var3) -> {
            int var4 = 0;

            for (int var5 = 0; var5 < var3.length(); var5++) {
                if (var3.charAt(var5) == '\n') {
                    if (var5 > var4) {
                        var2.append(Component.literal(var3.substring(var4, var5)).setStyle(var2x));
                    }

                    var0.add(var2.copy());
                    var2.getSiblings().clear();
                    var4 = var5 + 1;
                }
            }

            if (var4 < var3.length()) {
                var2.append(Component.literal(var3.substring(var4)).setStyle(var2x));
            }

            return Optional.empty();
        }, Style.EMPTY);
        if (!var2.getSiblings().isEmpty()) {
            var0.add(var2);
        }
    }
}
