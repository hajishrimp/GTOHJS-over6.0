package com.gtolib;

import com.gtocore.config.GTORules;
import com.gtolib.api.quest.Quest;
import com.gtolib.api.quest.QuestBook;
import com.gtolib.api.quest.QuestBookSettings;
import com.gtolib.api.quest.QuestChapter;
import com.gtolib.api.quest.QuestGroup;
import com.gtolib.api.quest.QuestImage;
import com.gtolib.api.quest.QuestLang;
import com.gtolib.api.quest.QuestLink;
import com.gtolib.api.quest.QuestObject;
import com.gtolib.api.quest.reward.Reward;
import com.gtolib.api.quest.task.Task;
import com.gtolib.api.rule.RulePreset;
import it.unimi.dsi.fastutil.objects.ObjectList;
import java.util.Arrays;
import java.util.UUID;
import net.minecraft.network.chat.Component;
import org.apache.commons.lang3.time.DurationFormatUtils;

public final class ㅤࣱࣱ࣬ {
    private static final byte ㅤࣦࣵࣥ = 0;
    private static final byte ㅤࣺ࣬ࣾ = 1;
    private static final byte ㅤ࣮࣭ࣺ = 2;

    private ㅤࣱࣱ࣬() {
    }

    private static ㅤࣱࣱ࣬.ㅤࣩࣸࣻ ㅤࣺ࣬ࣾ(ㅤࣱࣤࣸ var0) {
        ㅤࣱࣱ࣬.ㅤࣩࣸࣻ var1 = var0.ㅤࣰࣥࣳ;
        if (var0.ㅤࣰࣥࣳ == null) {
            var1 = new ㅤࣱࣱ࣬.ㅤࣩࣸࣻ();
            var0.ㅤࣰࣥࣳ = var1;
        }

        if (var1.ㅤࣦࣵࣥ != var0.ㅤ࣭ࣤࣳ) {
            var1.ㅤࣦࣵࣥ(var0.ㅤ࣭ࣤࣳ);
        }

        return var1;
    }

    private static ㅤࣱࣱ࣬.ㅤࣩࣸࣻ ㅤࣺ࣬ࣾ(ㅤࣱࣤࣸ var0, UUID var1) {
        ㅤࣱࣱ࣬.ㅤࣩࣸࣻ var2;
        if ((var2 = ㅤࣺ࣬ࣾ(var0)).ㅤࣥࣼࣷ != var0.ㅤ࣭ࣤࣳ || !var1.equals(var2.ㅤࣹࣳࣷ)) {
            var2.ㅤࣦࣵࣥ(var0.ㅤ࣭ࣤࣳ, var1);
        }

        return var2;
    }

    private static boolean ㅤࣦࣵࣥ(ㅤࣱࣤࣸ var0, QuestObject var1, boolean var2) {
        if (var2) {
            return var0.ㅤࣦࣵࣥ(var1);
        } else {
            return var1 instanceof Quest var3 ? ㅤࣹࣳࣷ(var0, var3) : var0.ㅤࣺ࣬ࣾ(var1);
        }
    }

    private static boolean ㅤࣹࣳࣷ(ㅤࣱࣤࣸ var0, Quest var1) {
        RulePreset var2;
        return (var2 = var0.ㅤࣲ࣯ࣣ()) != null && var1.ㅤࣶࣵࣤ() ? var1.ㅤࣺ࣬ࣾ(var2) || !var1.ㅤࣲࣦࣵ() && var0.ㅤࣺ࣬ࣾ((QuestObject)var1) : var0.ㅤࣺ࣬ࣾ((QuestObject)var1);
    }

    public static RulePreset ㅤࣦࣵࣥ(ㅤࣱࣤࣸ var0) {
        RulePreset var1;
        return (var1 = var0.ㅤࣲ࣯ࣣ()) != null ? var1 : GTORules.QUEST_SUBSIDY.ㅤࣦࣵࣥ();
    }

    public static ObjectList<Reward> ㅤࣦࣵࣥ(ㅤࣱࣤࣸ var0, Quest var1) {
        return var1.ㅤࣦࣵࣥ(ㅤࣦࣵࣥ(var0));
    }

    public static boolean ㅤࣦࣵࣥ(ㅤࣱࣤࣸ var0, Reward var1) {
        Quest var2;
        return (var2 = var1.ㅤ࣮ࣽࣨ()) != null && (!var2.ㅤࣲ࣮ࣤ() || ㅤࣦࣵࣥ(var0, var2).contains(var1));
    }

    public static boolean ㅤࣺ࣬ࣾ(ㅤࣱࣤࣸ var0, Quest var1) {
        if (var1.ㅤࣶࣾࣷ().isEmpty()) {
            return true;
        }

        ㅤࣱࣱ࣬.ㅤࣩࣸࣻ var2;
        byte var3;
        if ((var3 = (var2 = ㅤࣺ࣬ࣾ(var0)).ㅤࣺ࣬ࣾ[var1.ㅤࣲࣵࣴ()]) != 0) {
            return var3 == 2;
        }

        boolean var4 = ㅤࣲ࣯ࣣ(var0, var1);
        var2.ㅤࣺ࣬ࣾ[var1.ㅤࣲࣵࣴ()] = (byte)(var4 ? 2 : 1);
        return var4;
    }

    private static boolean ㅤࣲ࣯ࣣ(ㅤࣱࣤࣸ var0, Quest var1) {
        ObjectList var2 = var1.ㅤࣶࣾࣷ();
        boolean var3 = var1.ㅤࣶࣻࣧ().ㅤ࣮࣭ࣺ();
        int var4;
        if ((var4 = var1.ㅤࣳࣥࣸ()) > 0) {
            int var8 = 0;

            for (int var5 = 0; var5 < var2.size(); var5++) {
                if (ㅤࣦࣵࣥ(var0, (QuestObject)var2.get(var5), var3)) {
                    if (++var8 >= var4) {
                        return true;
                    }
                }
            }

            return false;
        } else if (var1.ㅤࣶࣻࣧ().ㅤࣺ࣬ࣾ()) {
            for (int var7 = 0; var7 < var2.size(); var7++) {
                if (ㅤࣦࣵࣥ(var0, (QuestObject)var2.get(var7), var3)) {
                    return true;
                }
            }

            return false;
        } else {
            for (int var6 = 0; var6 < var2.size(); var6++) {
                if (!ㅤࣦࣵࣥ(var0, (QuestObject)var2.get(var6), var3)) {
                    return false;
                }
            }

            return true;
        }
    }

    public static boolean ㅤ࣮࣭ࣺ(ㅤࣱࣤࣸ var0, Quest var1) {
        if (var1.ㅤࣶࣾࣷ().isEmpty()) {
            return true;
        }

        ㅤࣱࣱ࣬.ㅤࣩࣸࣻ var2;
        byte var3;
        if ((var3 = (var2 = ㅤࣺ࣬ࣾ(var0)).ㅤ࣮࣭ࣺ[var1.ㅤࣲࣵࣴ()]) != 0) {
            return var3 == 2;
        }

        boolean var4 = ㅤࣲࣦࣻ(var0, var1);
        var2.ㅤ࣮࣭ࣺ[var1.ㅤࣲࣵࣴ()] = (byte)(var4 ? 2 : 1);
        return var4;
    }

    private static boolean ㅤ࣮࣭ࣺ(ㅤࣱࣤࣸ var0, QuestObject var1) {
        if (var1 instanceof Quest var3) {
            return ㅤࣦࣨࣻ(var0, var3);
        } else {
            return var1 instanceof QuestChapter var2 ? ㅤࣦࣵࣥ(var0, var2) : true;
        }
    }

    private static boolean ㅤࣲࣦࣻ(ㅤࣱࣤࣸ var0, Quest var1) {
        ObjectList var2 = var1.ㅤࣶࣾࣷ();
        int var3;
        if ((var3 = var1.ㅤࣳࣥࣸ()) > 0) {
            int var7 = 0;

            for (int var4 = 0; var4 < var2.size(); var4++) {
                if (ㅤ࣮࣭ࣺ(var0, (QuestObject)var2.get(var4))) {
                    if (++var7 >= var3) {
                        return true;
                    }
                }
            }

            return false;
        } else if (var1.ㅤࣶࣻࣧ().ㅤࣺ࣬ࣾ()) {
            for (int var6 = 0; var6 < var2.size(); var6++) {
                if (ㅤ࣮࣭ࣺ(var0, (QuestObject)var2.get(var6))) {
                    return true;
                }
            }

            return false;
        } else {
            for (int var5 = 0; var5 < var2.size(); var5++) {
                if (!ㅤ࣮࣭ࣺ(var0, (QuestObject)var2.get(var5))) {
                    return false;
                }
            }

            return true;
        }
    }

    public static boolean ㅤࣦࣵࣥ(ㅤࣱࣤࣸ var0, Quest var1, long var2) {
        return var0.ㅤࣺ࣬ࣾ(var1) > var2;
    }

    public static boolean ㅤࣺ࣬ࣾ(ㅤࣱࣤࣸ var0, Quest var1, long var2) {
        return (var1.ㅤࣰࣹࣳ() || ㅤࣺ࣬ࣾ(var0, var1)) && !ㅤࣦࣵࣥ(var0, var1, var2);
    }

    public static boolean ㅤࣦࣨࣻ(ㅤࣱࣤࣸ var0, Quest var1) {
        ㅤࣱࣱ࣬.ㅤࣩࣸࣻ var2;
        byte var3;
        if ((var3 = (var2 = ㅤࣺ࣬ࣾ(var0)).ㅤࣦࣨࣻ[var1.ㅤࣲࣵࣴ()]) != 0) {
            return var3 == 2;
        }

        boolean var4 = ㅤ࣭ࣤࣳ(var0, var1);
        var2.ㅤࣦࣨࣻ[var1.ㅤࣲࣵࣴ()] = (byte)(var4 ? 2 : 1);
        return var4;
    }

    private static boolean ㅤ࣭ࣤࣳ(ㅤࣱࣤࣸ var0, Quest var1) {
        if (var1.ㅤࣲ࣮ࣤ() && ㅤࣦࣵࣥ(var0, var1).isEmpty()) {
            return false;
        }

        int var2;
        if (!var1.ㅤࣲࣹ࣬() || ㅤࣹࣳࣷ(var0, var1) || (var2 = var1.ㅤࣾࣼࣼ()) != 0 && ㅤ࣯ࣴ࣪(var0, var1) >= var2) {
            if (var1.ㅤࣶࣾࣷ().isEmpty()) {
                return true;
            } else if (var1.ㅤ࣮࣮ࣷ()) {
                return ㅤࣺ࣬ࣾ(var0, var1);
            } else {
                return var1.ㅤࣩࣨࣴ() ? ㅤ࣮࣭ࣺ(var0, var1) : true;
            }
        } else {
            return false;
        }
    }

    public static boolean ㅤࣦࣵࣥ(ㅤࣱࣤࣸ var0, QuestChapter var1) {
        ㅤࣱࣱ࣬.ㅤࣩࣸࣻ var2;
        byte var3;
        if ((var3 = (var2 = ㅤࣺ࣬ࣾ(var0)).ㅤ࣯ࣴ࣪[var1.ㅤࣲࣵࣴ()]) != 0) {
            return var3 == 2;
        }

        boolean var4 = ㅤࣺ࣬ࣾ(var0, var1);
        var2.ㅤ࣯ࣴ࣪[var1.ㅤࣲࣵࣴ()] = (byte)(var4 ? 2 : 1);
        return var4;
    }

    private static boolean ㅤࣺ࣬ࣾ(ㅤࣱࣤࣸ var0, QuestChapter var1) {
        if (!var1.ㅤࣰࣶࣷ() && !var1.ㅤࣩ࣭ࣨ()) {
            ObjectList var2 = var1.ㅤࣹࣳࣷ();
            ObjectList var4 = var1.ㅤ࣭ࣤࣳ();
            if (var2.isEmpty() && var4.isEmpty()) {
                return true;
            }

            for (int var3 = 0; var3 < var2.size(); var3++) {
                if (ㅤࣦࣨࣻ(var0, (Quest)var2.get(var3))) {
                    return true;
                }
            }

            for (int var5 = 0; var5 < var4.size(); var5++) {
                if (ㅤࣦࣨࣻ(var0, ((QuestLink)var4.get(var5)).target())) {
                    return true;
                }
            }

            return false;
        } else {
            return false;
        }
    }

    public static boolean ㅤࣦࣵࣥ(ㅤࣱࣤࣸ var0, QuestGroup var1) {
        ObjectList var3 = var1.ㅤࣲ࣯ࣣ();

        for (int var2 = 0; var2 < var3.size(); var2++) {
            if (ㅤࣦࣵࣥ(var0, (QuestChapter)var3.get(var2))) {
                return true;
            }
        }

        return false;
    }

    public static boolean ㅤࣦࣵࣥ(ㅤࣱࣤࣸ var0, QuestImage var1) {
        Quest var2;
        return (var2 = var1.ㅤࣲࣶࣥ()) == null || var0.ㅤࣺ࣬ࣾ((QuestObject)var2);
    }

    public static int ㅤ࣯ࣴ࣪(ㅤࣱࣤࣸ var0, Quest var1) {
        ObjectList var4 = var1.ㅤࣩ࣭ࣨ();
        int var2 = 0;

        for (int var3 = 0; var3 < var4.size(); var3++) {
            if (var0.ㅤࣺ࣬ࣾ((QuestObject)var4.get(var3))) {
                var2++;
            }
        }

        return var2;
    }

    public static boolean ㅤࣱࣳࣥ(ㅤࣱࣤࣸ var0, Quest var1) {
        ObjectList var4 = var1.ㅤࣩ࣭ࣨ();

        for (int var2 = 0; var2 < var4.size(); var2++) {
            Task var3 = (Task)var4.get(var2);
            if (var0.ㅤࣦࣵࣥ(var3) < var3.ㅤ࣮࣭ࣺ()) {
                return false;
            }
        }

        return true;
    }

    public static boolean ㅤࣦࣵࣥ(ㅤࣱࣤࣸ var0, Task var1) {
        Quest var2;
        if (!(var2 = var1.ㅤ࣬ࣻࣤ()).ㅤࣰࣱࣽ()) {
            return true;
        }

        ObjectList var4 = var2.ㅤࣩ࣭ࣨ();

        for (int var3 = 0; var3 < var1.ㅤࣶࣻࣧ(); var3++) {
            if (!var0.ㅤࣺ࣬ࣾ((QuestObject)var4.get(var3))) {
                return false;
            }
        }

        return true;
    }

    public static boolean ㅤࣺ࣬ࣾ(ㅤࣱࣤࣸ var0, Task var1) {
        return ㅤࣦࣵࣥ(var0, var1);
    }

    public static boolean ㅤࣦࣵࣥ(ㅤࣱࣤࣸ var0, Task var1, long var2) {
        return !var0.ㅤࣺ࣬ࣾ() && !var0.ㅤࣺ࣬ࣾ(var1) && ㅤࣺ࣬ࣾ(var0, var1.ㅤ࣬ࣻࣤ(), var2) && ㅤࣦࣵࣥ(var0, var1);
    }

    public static boolean ㅤࣦࣵࣥ(ㅤࣱࣤࣸ var0, QuestObject var1) {
        if (var1 instanceof Task var4) {
            return var0.ㅤࣦࣵࣥ(var4) >= var4.ㅤ࣮࣭ࣺ();
        } else if (var1 instanceof Quest var3) {
            return ㅤࣺ࣬ࣾ(var0, var3, System.currentTimeMillis()) && ㅤࣰࣥࣳ(var0, var3);
        } else if (var1 instanceof QuestChapter var2) {
            return ㅤ࣮࣭ࣺ(var0, var2);
        } else {
            return var1 instanceof QuestBookSettings ? ㅤ࣮࣭ࣺ(var0) : false;
        }
    }

    private static boolean ㅤࣰࣥࣳ(ㅤࣱࣤࣸ var0, Quest var1) {
        ObjectList var5 = var1.ㅤࣩ࣭ࣨ();
        int var2 = 0;

        for (int var3 = 0; var3 < var5.size(); var3++) {
            Task var4 = (Task)var5.get(var3);
            if (var0.ㅤࣺ࣬ࣾ(var4)) {
                var2++;
            } else if (!var4.ㅤࣳࣥࣸ()) {
                return false;
            }
        }

        return var5.isEmpty() || var2 > 0;
    }

    private static boolean ㅤ࣮࣭ࣺ(ㅤࣱࣤࣸ var0, QuestChapter var1) {
        ObjectList var5 = var1.ㅤࣹࣳࣷ();
        int var2 = 0;

        for (int var3 = 0; var3 < var5.size(); var3++) {
            Quest var4 = (Quest)var5.get(var3);
            if (var0.ㅤࣺ࣬ࣾ((QuestObject)var4)) {
                var2++;
            } else if (!var4.ㅤ࣯࣫ࣼ()) {
                return false;
            }
        }

        return var5.isEmpty() || var2 > 0;
    }

    private static boolean ㅤ࣮࣭ࣺ(ㅤࣱࣤࣸ var0) {
        ObjectList var1 = QuestBook.chapters();

        for (int var2 = 0; var2 < var1.size(); var2++) {
            if (!var0.ㅤࣺ࣬ࣾ((QuestObject)var1.get(var2))) {
                return false;
            }
        }

        return true;
    }

    public static int ㅤࣺ࣬ࣾ(ㅤࣱࣤࣸ var0, QuestObject var1) {
        ㅤࣱࣱ࣬.ㅤࣩࣸࣻ var2 = ㅤࣺ࣬ࣾ(var0);
        int var3 = var1.ㅤࣴ࣫ࣧ();
        int var4;
        if ((var4 = var2.ㅤࣱࣳࣥ[var3]) >= 0) {
            return var4;
        }

        var4 = ㅤࣦࣨࣻ(var0, var1);
        var2.ㅤࣱࣳࣥ[var3] = var4;
        return var4;
    }

    public static int ㅤࣺ࣬ࣾ(ㅤࣱࣤࣸ var0, QuestGroup var1) {
        ObjectList var3 = var1.ㅤࣲ࣯ࣣ();

        for (int var2 = 0; var2 < var3.size(); var2++) {
            if (!var0.ㅤࣺ࣬ࣾ((QuestObject)var3.get(var2))) {
                return 0;
            }
        }

        return 100;
    }

    private static int ㅤࣦࣨࣻ(ㅤࣱࣤࣸ var0, QuestObject var1) {
        if (var0.ㅤࣺ࣬ࣾ(var1)) {
            return 100;
        } else if (!var0.ㅤࣦࣵࣥ(var1)) {
            return 0;
        } else if (var1 instanceof Task var10) {
            return ㅤࣦࣵࣥ(var0.ㅤࣦࣵࣥ(var10), var10.ㅤ࣮࣭ࣺ());
        } else if (var1 instanceof Quest var9) {
            if (var0.ㅤࣦࣵࣥ(var9) > 0) {
                return 100;
            }

            ObjectList var12;
            if ((var12 = var9.ㅤࣩ࣭ࣨ()).isEmpty()) {
                return ㅤࣺ࣬ࣾ(var0, var9) ? 100 : 0;
            }

            int var14 = 0;

            for (int var15 = 0; var15 < var12.size(); var15++) {
                var14 += ㅤࣺ࣬ࣾ(var0, (QuestObject)var12.get(var15));
            }

            return var14 > 0 && !ㅤࣺ࣬ࣾ(var0, var9) ? 0 : ㅤࣦࣵࣥ(var14, var12.size());
        } else if (var1 instanceof QuestChapter) {
            if ((var1 = var1).ㅤࣰࣶࣷ()) {
                return 100;
            }

            ObjectList var11;
            if ((var11 = var1.ㅤࣹࣳࣷ()).isEmpty()) {
                return 100;
            }

            int var13 = 0;
            int var4 = 0;

            for (int var8 = 0; var8 < var11.size(); var8++) {
                Quest var5;
                if (!(var5 = (Quest)var11.get(var8)).ㅤ࣯࣫ࣼ()) {
                    var13 += ㅤࣺ࣬ࣾ(var0, (QuestObject)var5);
                    var4++;
                }
            }

            return var4 == 0 ? 100 : ㅤࣦࣵࣥ(var13, var4);
        } else {
            ObjectList var6 = QuestBook.chapters();
            int var2 = 0;

            for (int var3 = 0; var3 < var6.size(); var3++) {
                var2 += ㅤࣺ࣬ࣾ(var0, (QuestObject)var6.get(var3));
            }

            return ㅤࣦࣵࣥ(var2, var6.size());
        }
    }

    private static int ㅤࣦࣵࣥ(long var0, long var2) {
        if (var0 <= 0L) {
            return 0;
        }

        if (var0 >= var2) {
            return 100;
        }

        long var4 = var0 <= 92233720368547758L ? var0 * 100L / var2 : (long)((double)var0 / var2 * 100.0);
        return (int)Math.max(1L, var4);
    }

    private static int ㅤࣦࣵࣥ(int var0, int var1) {
        if (var1 <= 0 || var0 <= 0) {
            return 0;
        } else {
            return var0 >= var1 * 100 ? 100 : Math.max(1, var0 / var1);
        }
    }

    public static boolean ㅤࣺ࣬ࣾ(ㅤࣱࣤࣸ var0, Reward var1) {
        return var0.ㅤ࣮࣭ࣺ() && !var1.ㅤࣶࣾࣷ();
    }

    public static boolean ㅤࣦࣵࣥ(Reward var0) {
        return var0.ㅤࣶࣵࣤ().ㅤࣦࣨࣻ();
    }

    public static boolean ㅤࣦࣵࣥ(ㅤࣱࣤࣸ var0, UUID var1, Reward var2) {
        Quest var3;
        return (var3 = var2.ㅤ࣮ࣽࣨ()) != null && !var0.ㅤࣺ࣬ࣾ() && var0.ㅤࣺ࣬ࣾ((QuestObject)var3) && !ㅤࣺ࣬ࣾ(var0, var2) && !var0.ㅤࣦࣵࣥ(var1, var2);
    }

    public static boolean ㅤࣦࣵࣥ(ㅤࣱࣤࣸ var0, UUID var1, Quest var2) {
        ㅤࣱࣱ࣬.ㅤࣩࣸࣻ var3;
        byte var4;
        if ((var4 = (var3 = ㅤࣺ࣬ࣾ(var0, var1)).ㅤࣲ࣯ࣣ[var2.ㅤࣲࣵࣴ()]) != 0) {
            return var4 == 2;
        }

        boolean var5 = ㅤࣺ࣬ࣾ(var0, var1, var2);
        var3.ㅤࣲ࣯ࣣ[var2.ㅤࣲࣵࣴ()] = (byte)(var5 ? 2 : 1);
        return var5;
    }

    private static boolean ㅤࣺ࣬ࣾ(ㅤࣱࣤࣸ var0, UUID var1, Quest var2) {
        if (!var0.ㅤࣺ࣬ࣾ((QuestObject)var2)) {
            return false;
        }

        ObjectList var5 = ㅤࣦࣵࣥ(var0, var2);

        for (int var3 = 0; var3 < var5.size(); var3++) {
            Reward var4 = (Reward)var5.get(var3);
            if (!ㅤࣺ࣬ࣾ(var0, var4) && !var0.ㅤࣦࣵࣥ(var1, var4)) {
                return true;
            }
        }

        return false;
    }

    public static boolean ㅤࣦࣵࣥ(ㅤࣱࣤࣸ var0, UUID var1, QuestChapter var2) {
        ㅤࣱࣱ࣬.ㅤࣩࣸࣻ var3;
        byte var4;
        if ((var4 = (var3 = ㅤࣺ࣬ࣾ(var0, var1)).ㅤࣲࣦࣻ[var2.ㅤࣲࣵࣴ()]) != 0) {
            return var4 == 2;
        }

        boolean var7 = false;
        ObjectList var5 = var2.ㅤࣹࣳࣷ();

        for (int var6 = 0; var6 < var5.size() && !var7; var6++) {
            var7 = ㅤࣦࣵࣥ(var0, var1, (Quest)var5.get(var6));
        }

        var3.ㅤࣲࣦࣻ[var2.ㅤࣲࣵࣴ()] = (byte)(var7 ? 2 : 1);
        return var7;
    }

    public static boolean ㅤࣦࣵࣥ(ㅤࣱࣤࣸ var0, UUID var1, QuestGroup var2) {
        ObjectList var4 = var2.ㅤࣲ࣯ࣣ();

        for (int var3 = 0; var3 < var4.size(); var3++) {
            if (ㅤࣦࣵࣥ(var0, var1, (QuestChapter)var4.get(var3))) {
                return true;
            }
        }

        return false;
    }

    public static boolean ㅤࣦࣵࣥ(ㅤࣱࣤࣸ var0, UUID var1) {
        ㅤࣱࣱ࣬.ㅤࣩࣸࣻ var2;
        if ((var2 = ㅤࣺ࣬ࣾ(var0, var1)).ㅤ࣭ࣤࣳ != 0) {
            return var2.ㅤ࣭ࣤࣳ == 2;
        }

        boolean var3 = false;
        ObjectList var4 = QuestBook.chapters();

        for (int var5 = 0; var5 < var4.size() && !var3; var5++) {
            var3 = ㅤࣦࣵࣥ(var0, var1, (QuestChapter)var4.get(var5));
        }

        var2.ㅤ࣭ࣤࣳ = (byte)(var3 ? 2 : 1);
        return var3;
    }

    public static boolean ㅤ࣮࣭ࣺ(ㅤࣱࣤࣸ var0, Quest var1, long var2) {
        return QuestBook.ㅤࣦࣨࣻ().ㅤࣹࣳࣷ() && !var1.ㅤࣧࣼࣤ() && (!ㅤࣺ࣬ࣾ(var0, var1, var2) || !ㅤࣺ࣬ࣾ(var0, var1));
    }

    public static boolean ㅤࣦࣨࣻ(ㅤࣱࣤࣸ var0, Quest var1, long var2) {
        return !var1.ㅤ࣮ࣩࣳ() || ㅤࣺ࣬ࣾ(var0, var1, var2);
    }

    public static boolean ㅤࣥࣼࣷ(ㅤࣱࣤࣸ var0, Quest var1) {
        return !var1.ㅤࣥࣨࣻ() || var0.ㅤࣺ࣬ࣾ((QuestObject)var1);
    }

    public static boolean ㅤ࣯ࣴ࣪(ㅤࣱࣤࣸ var0, Quest var1, long var2) {
        return !var0.ㅤࣺ࣬ࣾ((QuestObject)var1) && ㅤࣺ࣬ࣾ(var0, var1, var2) && ㅤࣦࣨࣻ(var0, var1);
    }

    public static Component ㅤࣱࣳࣥ(ㅤࣱࣤࣸ var0, Quest var1, long var2) {
        if (var0.ㅤࣺ࣬ࣾ()) {
            return QuestLang.ㅤ࣭ࣤࣳ.ㅤ࣮࣭ࣺ();
        } else {
            long var4;
            if ((var4 = var0.ㅤࣺ࣬ࣾ(var1) - var2) > 0L) {
                return QuestLang.ㅤࣲࣦࣻ.ㅤࣦࣵࣥ(Component.literal(DurationFormatUtils.formatDuration(var4, "[d'd'H'h'm'm']s's'")));
            } else {
                return !var1.ㅤࣰࣹࣳ() && !ㅤࣺ࣬ࣾ(var0, var1) ? QuestLang.ㅤࣲ࣯ࣣ.ㅤ࣮࣭ࣺ() : QuestLang.ㅤࣹࣳࣷ.ㅤ࣮࣭ࣺ();
            }
        }
    }

    static final class ㅤࣩࣸࣻ {
        int ㅤࣦࣵࣥ = -1;
        final byte[] ㅤࣺ࣬ࣾ;
        final byte[] ㅤ࣮࣭ࣺ;
        final byte[] ㅤࣦࣨࣻ;
        final byte[] ㅤ࣯ࣴ࣪;
        final int[] ㅤࣱࣳࣥ;
        int ㅤࣥࣼࣷ = -1;
        UUID ㅤࣹࣳࣷ;
        final byte[] ㅤࣲ࣯ࣣ;
        final byte[] ㅤࣲࣦࣻ;
        byte ㅤ࣭ࣤࣳ;

        ㅤࣩࣸࣻ() {
            int var1 = QuestBook.ㅤࣥࣼࣷ().size();
            int var2 = QuestBook.chapters().size();
            this.ㅤࣺ࣬ࣾ = new byte[var1];
            this.ㅤ࣮࣭ࣺ = new byte[var1];
            this.ㅤࣦࣨࣻ = new byte[var1];
            this.ㅤ࣯ࣴ࣪ = new byte[var2];
            this.ㅤࣱࣳࣥ = new int[QuestBook.ㅤ࣭ࣤࣳ()];
            this.ㅤࣲ࣯ࣣ = new byte[var1];
            this.ㅤࣲࣦࣻ = new byte[var2];
        }

        void ㅤࣦࣵࣥ(int var1) {
            Arrays.fill(this.ㅤࣺ࣬ࣾ, (byte)0);
            Arrays.fill(this.ㅤ࣮࣭ࣺ, (byte)0);
            Arrays.fill(this.ㅤࣦࣨࣻ, (byte)0);
            Arrays.fill(this.ㅤ࣯ࣴ࣪, (byte)0);
            Arrays.fill(this.ㅤࣱࣳࣥ, -1);
            this.ㅤࣦࣵࣥ = var1;
        }

        void ㅤࣦࣵࣥ(int var1, UUID var2) {
            Arrays.fill(this.ㅤࣲ࣯ࣣ, (byte)0);
            Arrays.fill(this.ㅤࣲࣦࣻ, (byte)0);
            this.ㅤ࣭ࣤࣳ = 0;
            this.ㅤࣥࣼࣷ = var1;
            this.ㅤࣹࣳࣷ = var2;
        }
    }
}
