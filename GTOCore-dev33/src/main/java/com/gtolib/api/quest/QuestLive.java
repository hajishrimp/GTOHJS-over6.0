package com.gtolib.api.quest;

import com.gtolib.ㅤࣩ࣭࣬;
import com.gtolib.api.quest.reward.ItemReward;
import com.gtolib.api.quest.task.ItemTask;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectList;
import java.util.List;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.ApiStatus.Internal;

@Internal
public final class QuestLive {
    public static final Object ㅤࣦࣵࣥ = ㅤࣩ࣭࣬.ㅤࣦࣵࣥ;

    private QuestLive() {
    }

    public static void relocate(QuestDependency var0, double var1, double var3) {
        if (var0 instanceof Quest) {
            Quest var6;
            (var6 = (Quest)var0).ㅤࣦࣵࣥ(var1, var3);
        } else {
            if (var0 instanceof QuestLink) {
                QuestLink var5;
                (var5 = (QuestLink)var0).ㅤࣦࣵࣥ(var1, var3);
            }
        }
    }

    public static boolean setFlag(Quest var0, String var1, boolean var2) {
        return var0.ㅤࣦࣵࣥ(var1, var2);
    }

    public static List<QuestDependency> dependencies(Quest var0) {
        ObjectList var1 = var0.ㅤࣶࣾࣷ();
        ObjectArrayList var2 = new ObjectArrayList(var1.size());

        for (int var3 = 0; var3 < var1.size(); var3++) {
            QuestLink var4;
            if ((var4 = var0.ㅤࣦࣵࣥ(var3)) != null) {
                var2.add(var4);
            } else if ((var4 = (QuestDependency)var1.get(var3)) instanceof QuestDependency) {
                var4 = var4;
                var2.add(var4);
            }
        }

        return var2;
    }

    public static void setDependencies(Quest var0, List<? extends QuestDependency> var1) {
        var0.ㅤࣦࣵࣥ(var1);
        QuestBook.ㅤࣰࣥࣳ();
    }

    public static void setMainLine(QuestChapter var0, List<Quest> var1) {
        var0.ㅤࣦࣵࣥ(var1);
    }

    public static boolean ㅤࣦࣵࣥ(Quest var0, int var1, long var2, long var4) {
        ObjectList var6 = var0.ㅤࣩ࣭ࣨ();
        Object var7;
        if (var1 >= 0 && var1 < var6.size() && (var7 = (ItemTask)var6.get(var1)) instanceof ItemTask && (var7 = var7).count() == var2) {
            var7.ㅤࣦࣵࣥ(var4);
            return true;
        } else {
            return false;
        }
    }

    public static boolean ㅤࣦࣵࣥ(Quest var0, int var1, boolean var2, long var3, long var5) {
        ObjectList var8 = var0.ㅤ࣬ࣾࣨ();
        if (!var2) {
            ItemReward var10;
            Object var14;
            if (var1 >= 0 && var1 < var8.size() && (var14 = var8.get(var1)) instanceof ItemReward && (var10 = (ItemReward)var14).ㅤࣹࣳࣷ() == var3) {
                var10.ㅤࣦࣵࣥ(var5);
                return true;
            } else {
                return false;
            }
        } else {
            long[] var9 = new long[]{var3 << 5, var3 << 2, var3};
            long[] var7 = new long[]{var5 << 5, var5 << 2, var5};
            if (var1 >= 0 && var1 + 2 < var8.size()) {
                for (int var11 = 0; var11 < 3; var11++) {
                    Object var4;
                    if (!((var4 = (ItemReward)var8.get(var1 + var11)) instanceof ItemReward) || (var4 = var4).ㅤࣹࣳࣷ() != var9[var11]) {
                        return false;
                    }
                }

                for (int var12 = 0; var12 < 3; var12++) {
                    ((ItemReward)var8.get(var1 + var12)).ㅤࣦࣵࣥ(var7[var12]);
                }

                return true;
            } else {
                return false;
            }
        }
    }

    @Nullable
    public static QuestLine ㅤࣺ࣬ࣾ(Quest var0) {
        return var0.ㅤ࣮࣭ࣺ();
    }

    @Nullable
    public static QuestLine ㅤ࣮࣭ࣺ(Quest var0) {
        return var0.ㅤࣦࣨࣻ();
    }

    public static ObjectList<Object> description(Quest var0) {
        return ㅤࣩ࣭࣬.ㅤࣦࣵࣥ(var0.ㅤࣲࣶࣥ());
    }

    public static ObjectList<String> setTitle(Quest var0, @Nullable QuestLine var1) {
        ObjectArrayList var2 = new ObjectArrayList();
        var0.ㅤࣦࣵࣥ(var1, var2);
        return var2;
    }

    public static ObjectList<String> setSubtitle(Quest var0, @Nullable QuestLine var1) {
        ObjectArrayList var2 = new ObjectArrayList();
        var0.ㅤࣺ࣬ࣾ(var1, var2);
        return var2;
    }

    public static ObjectList<String> setDescription(Quest var0, List<Object> var1) {
        ObjectArrayList var2 = new ObjectArrayList();
        var0.ㅤࣦࣵࣥ(var1, var2);
        return var2;
    }
}
