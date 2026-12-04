package com.gtolib.api.quest;

import com.gto.fastcollection.fastutil.O2OOpenCacheHashMap;
import com.gtolib.ㅤ࣬ࣨࣽ;
import com.gtolib.ㅤࣩ࣭࣬;
import com.gtolib.api.quest.reward.Reward;
import com.gtolib.api.quest.reward.RewardTable;
import com.gtolib.api.quest.task.ItemTask;
import com.gtolib.api.quest.task.Task;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectList;
import it.unimi.dsi.fastutil.objects.ObjectLists;
import it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet;
import java.util.function.BiConsumer;
import net.minecraft.tags.TagKey;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.ApiStatus.Internal;

public final class QuestBook {
    private static final int ㅤࣦࣵࣥ = 20;
    @Nullable
    static QuestBookSettings ㅤࣺ࣬ࣾ;
    @Nullable
    static QuestGroup ㅤ࣮࣭ࣺ;
    static final ObjectArrayList<QuestGroup> ㅤࣦࣨࣻ = new ObjectArrayList();
    static final ObjectArrayList<QuestChapter> ㅤ࣯ࣴ࣪ = new ObjectArrayList();
    static final ObjectArrayList<RewardTable> ㅤࣱࣳࣥ = new ObjectArrayList();
    static final ObjectArrayList<QuestIcon> ㅤࣥࣼࣷ = new ObjectArrayList();
    static int ㅤࣹࣳࣷ;
    static boolean ㅤࣲ࣯ࣣ;
    static volatile boolean ㅤࣲࣦࣻ;
    static QuestBookSettings ㅤ࣭ࣤࣳ;
    static ObjectList<QuestGroup> ㅤࣰࣥࣳ = ObjectLists.emptyList();
    static ObjectList<QuestChapter> ㅤ࣭ࣩࣶ = ObjectLists.emptyList();
    static ObjectList<Quest> ㅤࣹࣦ࣪ = ObjectLists.emptyList();
    static ObjectList<Task> ㅤࣲࣶࣥ = ObjectLists.emptyList();
    static ObjectList<Reward> ㅤࣩࣴࣻ = ObjectLists.emptyList();
    static ObjectList<RewardTable> ㅤ࣮ࣽࣨ = ObjectLists.emptyList();
    static QuestObject[] ㅤࣹ࣪ࣵ = new QuestObject[0];
    static ObjectList<?>[] ㅤ࣫ࣼࣴ = new ObjectList[0];
    static volatile O2OOpenCacheHashMap<String, QuestObject> ㅤࣱࣾࣧ = new O2OOpenCacheHashMap();
    static volatile O2OOpenCacheHashMap<String, Reward> ㅤࣰࣶࣷ = new O2OOpenCacheHashMap();

    private QuestBook() {
    }

    static void ㅤࣦࣵࣥ() {
        if (ㅤࣲࣦࣻ) {
            throw new IllegalStateException("\u4efb\u52a1\u4e66\u5df2\u51bb\u7ed3\uff0c\u4e0d\u80fd\u518d\u767b\u8bb0\u65b0\u5185\u5bb9");
        }
    }

    static void ㅤࣦࣵࣥ(QuestBookSettings var0) {
        ㅤࣦࣵࣥ();
        if (ㅤࣺ࣬ࣾ != null) {
            throw new IllegalStateException("\u4efb\u52a1\u4e66\u8bbe\u7f6e\u53ea\u80fd\u58f0\u660e\u4e00\u6b21");
        }

        ㅤࣺ࣬ࣾ = var0;
    }

    static void ㅤࣦࣵࣥ(QuestGroup var0) {
        ㅤࣦࣵࣥ();
        if (var0.ㅤࣱࣳࣥ()) {
            if (ㅤ࣮࣭ࣺ != null) {
                throw new IllegalStateException("\u6839\u7ae0\u8282\u7ec4\u53ea\u80fd\u58f0\u660e\u4e00\u6b21");
            }

            ㅤ࣮࣭ࣺ = var0;
        } else {
            ㅤࣦࣨࣻ.add(var0);
        }
    }

    static void ㅤࣦࣵࣥ(QuestChapter var0) {
        ㅤࣦࣵࣥ();
        ㅤ࣯ࣴ࣪.add(var0);
    }

    static void ㅤࣦࣵࣥ(QuestIcon var0) {
        ㅤࣥࣼࣷ.add(var0);
    }

    @Internal
    public static void ㅤࣦࣵࣥ(RewardTable var0) {
        ㅤࣦࣵࣥ();
        ㅤࣱࣳࣥ.add(var0);
    }

    public static synchronized void build() {
        if (!ㅤࣲࣦࣻ) {
            if (ㅤࣲ࣯ࣣ) {
                throw new IllegalStateException("QuestBook.build() \u88ab\u91cd\u5165\uff0c\u6216\u6b64\u524d\u6784\u5efa\u5df2\u5931\u8d25");
            }

            ㅤࣲ࣯ࣣ = true;
            ObjectArrayList var0;
            ㅤࣦࣵࣥ(var0 = new ObjectArrayList());
            if (!var0.isEmpty()) {
                throw new IllegalStateException(
                    "\u4efb\u52a1\u4e66\u6784\u5efa\u5931\u8d25\uff08" + var0.size() + " \u5904\uff09\uff1a\n" + String.join("\n", var0)
                );
            }

            ㅤࣥࣼࣷ.clear();
            ㅤࣥࣼࣷ.trim();
            ㅤࣲࣦࣻ = true;
        }
    }

    @Internal
    public static synchronized void rebuild(Runnable var0) {
        if (!ㅤࣲࣦࣻ) {
            throw new IllegalStateException("\u4efb\u52a1\u4e66\u5c1a\u672a\u6784\u5efa\uff0c\u4e0d\u80fd\u91cd\u5efa");
        }

        QuestBook.ㅤࣩࣸࣻ var1 = new QuestBook.ㅤࣩࣸࣻ();
        ㅤࣺ࣬ࣾ = null;
        ㅤ࣮࣭ࣺ = null;
        ㅤࣦࣨࣻ.clear();
        ㅤ࣯ࣴ࣪.clear();
        ㅤࣱࣳࣥ.clear();
        ㅤࣥࣼࣷ.clear();
        ㅤࣹࣳࣷ = 0;
        ㅤࣲ࣯ࣣ = false;
        ㅤࣲࣦࣻ = false;
        QuestLine.ㅤࣦࣵࣥ();

        try {
            var0.run();
            build();
        } catch (Throwable var2) {
            var1.ㅤࣦࣵࣥ();
            throw var2;
        }
    }

    public static boolean isReady() {
        return ㅤࣲࣦࣻ;
    }

    public static QuestBookSettings ㅤࣦࣨࣻ() {
        return ㅤ࣭ࣤࣳ;
    }

    public static ObjectList<QuestGroup> ㅤ࣯ࣴ࣪() {
        return ㅤࣰࣥࣳ;
    }

    public static ObjectList<QuestChapter> chapters() {
        return ㅤ࣭ࣩࣶ;
    }

    public static ObjectList<Quest> ㅤࣥࣼࣷ() {
        return ㅤࣹࣦ࣪;
    }

    public static ObjectList<Task> ㅤࣹࣳࣷ() {
        return ㅤࣲࣶࣥ;
    }

    public static ObjectList<Reward> ㅤࣲ࣯ࣣ() {
        return ㅤࣩࣴࣻ;
    }

    public static ObjectList<RewardTable> rewardTables() {
        return ㅤ࣮ࣽࣨ;
    }

    public static int ㅤ࣭ࣤࣳ() {
        return ㅤࣹ࣪ࣵ.length;
    }

    public static QuestObject ㅤࣦࣵࣥ(int var0) {
        return ㅤࣹ࣪ࣵ[var0];
    }

    @Nullable
    public static QuestObject byKey(String var0) {
        return (QuestObject)ㅤࣱࣾࣧ.get(var0);
    }

    @Nullable
    public static Reward ㅤࣺ࣬ࣾ(String var0) {
        return (Reward)ㅤࣰࣶࣷ.get(var0);
    }

    public static ObjectList<Quest> ㅤࣦࣵࣥ(QuestObject var0) {
        return (ObjectList<Quest>)ㅤ࣫ࣼࣴ[var0.ㅤ࣭ࣩࣶ];
    }

    public static void collectLang(BiConsumer<String, String> var0) {
        build();
        var0 = (var2x, var3x) -> {
            if (var0x.add(var2x)) {
                var0.accept(var2x, var3x);
            }
        };
        ㅤࣦࣵࣥ(ㅤ࣭ࣤࣳ, var0);

        for (int var1 = 0; var1 < ㅤࣰࣥࣳ.size(); var1++) {
            ((QuestGroup)ㅤࣰࣥࣳ.get(var1)).ㅤࣦࣵࣥ(var0);
        }

        for (int var5 = 0; var5 < ㅤ࣭ࣩࣶ.size(); var5++) {
            ㅤࣦࣵࣥ((ㅤ࣬ࣨࣽ)ㅤ࣭ࣩࣶ.get(var5), var0);
        }

        for (int var6 = 0; var6 < ㅤࣹࣦ࣪.size(); var6++) {
            ㅤࣦࣵࣥ((ㅤ࣬ࣨࣽ)ㅤࣹࣦ࣪.get(var6), var0);
        }

        for (int var7 = 0; var7 < ㅤࣲࣶࣥ.size(); var7++) {
            ㅤࣦࣵࣥ((ㅤ࣬ࣨࣽ)ㅤࣲࣶࣥ.get(var7), var0);
        }

        for (int var8 = 0; var8 < ㅤࣩࣴࣻ.size(); var8++) {
            ㅤࣦࣵࣥ((ㅤ࣬ࣨࣽ)ㅤࣩࣴࣻ.get(var8), var0);
        }

        for (int var9 = 0; var9 < ㅤ࣮ࣽࣨ.size(); var9++) {
            RewardTable var2;
            ㅤࣦࣵࣥ(var2 = (RewardTable)ㅤ࣮ࣽࣨ.get(var9), var0);
            ObjectList var10 = var2.ㅤࣲࣦࣻ();

            for (int var3 = 0; var3 < var10.size(); var3++) {
                ㅤࣦࣵࣥ(((RewardTable.ㅤ࣯ࣩࣥ)var10.get(var3)).reward(), var0);
            }
        }

        QuestLang.ㅤࣦࣵࣥ(var0);
    }

    public static void forEachUsedTag(BiConsumer<TagKey<?>, String> var0) {
        build();

        for (int var1 = 0; var1 < ㅤࣲࣶࣥ.size(); var1++) {
            Object var2;
            if ((var2 = (ItemTask)ㅤࣲࣶࣥ.get(var1)) instanceof ItemTask && (var2 = var2).ㅤࣰࣶࣷ() && var2.ㅤࣱࣾࣧ() != null) {
                var0.accept(var2.ㅤࣱࣾࣧ(), var2.ㅤ࣬ࣻࣤ().key());
            }
        }

        for (int var3 = 0; var3 < ㅤࣹࣦ࣪.size(); var3++) {
            Quest var5;
            ㅤࣩ࣭࣬.ㅤࣦࣵࣥ((var5 = (Quest)ㅤࣹࣦ࣪.get(var3)).ㅤࣲࣶࣥ(), var2x -> var2x.ㅤࣦࣵࣥ(var2xx -> {
                if (var2xx.ㅤࣲࣦࣻ() != null) {
                    var0.accept(var2xx.ㅤࣲࣦࣻ(), var5.key());
                }
            }));
        }
    }

    static boolean ㅤ࣮࣭ࣺ(String var0) {
        if (var0 != null && !var0.isEmpty()) {
            for (int var1 = 0; var1 < var0.length(); var1++) {
                char var2;
                if (((var2 = var0.charAt(var1)) < 'a' || var2 > 'z') && (var2 < '0' || var2 > '9') && var2 != '_') {
                    return false;
                }
            }

            return true;
        } else {
            return false;
        }
    }

    static boolean ㅤࣦࣨࣻ(String var0) {
        return "group".equals(var0) || "table".equals(var0) || "book".equals(var0);
    }

    private static void ㅤࣦࣵࣥ(ㅤ࣬ࣨࣽ var0) {
        var0.ㅤࣦࣵࣥ();
    }

    private static void ㅤࣦࣵࣥ(ㅤ࣬ࣨࣽ var0, ObjectList<String> var1) {
        var0.ㅤࣦࣵࣥ(var1);
    }

    private static void ㅤࣦࣵࣥ(ㅤ࣬ࣨࣽ var0, BiConsumer<String, String> var1) {
        var0.ㅤࣦࣵࣥ(var1);
    }

    private static boolean ㅤࣦࣵࣥ(@Nullable ㅤ࣬ࣨࣽ var0, @Nullable ㅤ࣬ࣨࣽ var1, int var2, int var3, ObjectList<String> var4, String var5) {
        if (var0 == null) {
            var4.add(var5 + " \u4e3a\u7a7a\uff08\u591a\u534a\u662f\u5f15\u7528\u4e86\u5c1a\u672a\u521d\u59cb\u5316\u7684\u5b57\u6bb5\uff09");
            return false;
        } else if (var0.ㅤࣰࣥࣳ) {
            var4.add(
                var5
                    + " \u662f\u88ab\u91cd\u590d\u4f7f\u7528\u7684\u5bf9\u8c61\uff08\u540c\u4e00\u4e2a\u5b9e\u4f8b\u53ea\u80fd\u51fa\u73b0\u5728\u4e00\u5904\uff09"
            );
            return false;
        } else {
            var0.ㅤࣰࣥࣳ = true;
            var0.ㅤࣲ࣯ࣣ = var1;
            var0.ㅤࣲࣦࣻ = var2;
            var0.ㅤ࣭ࣤࣳ = var3;
            return true;
        }
    }

    private static void ㅤࣦࣵࣥ(ObjectArrayList<String> var0) {
        QuestBookSettings var1 = ㅤࣺ࣬ࣾ;
        if (ㅤࣺ࣬ࣾ == null) {
            var0.add("\u7f3a\u5c11 QuestBookSettings\uff1aQuestBookContents \u5fc5\u987b\u5148\u58f0\u660e\u4efb\u52a1\u4e66\u8bbe\u7f6e");
        } else {
            ㅤࣦࣵࣥ((ㅤ࣬ࣨࣽ)var1);
            ㅤ࣭ࣤࣳ = var1;
            QuestGroup var2;
            (var2 = ㅤ࣮࣭ࣺ != null ? ㅤ࣮࣭ࣺ : QuestGroup.ㅤࣦࣵࣥ()).ㅤࣺ࣬ࣾ();

            for (int var3 = 0; var3 < ㅤࣦࣨࣻ.size(); var3++) {
                ((QuestGroup)ㅤࣦࣨࣻ.get(var3)).ㅤࣺ࣬ࣾ();
            }

            ㅤ࣭ࣩࣶ();
            ObjectArrayList var18;
            (var18 = new ObjectArrayList(ㅤࣦࣨࣻ.size() + 1)).add(var2);
            var18.addAll(ㅤࣦࣨࣻ);
            ObjectArrayList var16 = new ObjectArrayList(var18.size());
            ObjectArrayList var4 = new ObjectArrayList(ㅤ࣯ࣴ࣪.size());
            ReferenceOpenHashSet var5 = new ReferenceOpenHashSet(ㅤ࣯ࣴ࣪.size());
            O2OOpenCacheHashMap var6 = new O2OOpenCacheHashMap();

            for (int var7 = 0; var7 < var18.size(); var7++) {
                QuestGroup var8;
                (var8 = (QuestGroup)var18.get(var7)).ㅤࣦࣵࣥ = var7;
                if (!var8.ㅤࣱࣳࣥ() && var6.put(var8.ㅤࣦࣨࣻ(), var8) != null) {
                    var0.add("\u7ae0\u8282\u7ec4 id \u91cd\u590d\uff1a" + var8.ㅤࣦࣨࣻ());
                }

                ObjectArrayList var9 = new ObjectArrayList(var8.ㅤ࣮࣭ࣺ().size());

                for (int var10 = 0; var10 < var8.ㅤ࣮࣭ࣺ().size(); var10++) {
                    QuestChapter var11;
                    if ((var11 = (QuestChapter)var8.ㅤ࣮࣭ࣺ().get(var10)) == null) {
                        var0.add("\u7ae0\u8282\u7ec4 " + var8 + " \u7684\u7b2c " + var10 + " \u4e2a\u7ae0\u8282\u4e3a\u7a7a");
                    } else if (!var5.add(var11)) {
                        var0.add("\u7ae0\u8282 " + var11.ㅤࣦࣨࣻ() + " \u88ab\u5217\u5165\u4e86\u591a\u4e2a\u7ae0\u8282\u7ec4\u6216\u91cd\u590d\u5217\u51fa");
                    } else {
                        var11.ㅤࣦࣨࣻ = var8;
                        var9.add(var11);
                        var4.add(var11);
                    }
                }

                var16.add(var9);
            }

            for (int var37 = 0; var37 < ㅤ࣯ࣴ࣪.size(); var37++) {
                QuestChapter var39 = (QuestChapter)ㅤ࣯ࣴ࣪.get(var37);
                if (!var5.contains(var39)) {
                    var0.add("\u7ae0\u8282 " + var39.ㅤࣦࣨࣻ() + "\uff08" + var39.ㅤࣹࣳࣷ.getName() + "\uff09\u6ca1\u6709\u5217\u5165\u4efb\u4f55\u7ae0\u8282\u7ec4");
                }
            }

            ObjectArrayList var38 = new ObjectArrayList();
            ㅤࣦࣵࣥ(var1, null, 0, 0, var0, "\u4efb\u52a1\u4e66");
            var1.ㅤ࣭ࣩࣶ = 0;
            var38.add(var1);

            for (int var40 = 0; var40 < var4.size(); var40++) {
                QuestChapter var42;
                ㅤࣦࣵࣥ(var42 = (QuestChapter)var4.get(var40), var1, var40, var40, var0, "\u7ae0\u8282 " + var42.ㅤࣦࣨࣻ());
                var42.ㅤ࣭ࣩࣶ = var38.size();
                var38.add(var42);
            }

            ObjectArrayList var41 = new ObjectArrayList();

            for (int var43 = 0; var43 < var4.size(); var43++) {
                QuestChapter var45 = (QuestChapter)var4.get(var43);

                for (int var47 = 0; var47 < var45.ㅤࣦࣵࣥ.size(); var47++) {
                    Quest var19;
                    ㅤࣦࣵࣥ(var19 = (Quest)var45.ㅤࣦࣵࣥ.get(var47), var45, var41.size(), var47, var0, "\u4efb\u52a1 " + var45.ㅤࣦࣨࣻ() + "/" + var19.ㅤࣥࣼࣷ);
                    var19.ㅤ࣭ࣩࣶ = var38.size();
                    var19.ㅤ࣯ࣴ࣪();
                    var38.add(var19);
                    var41.add(var19);
                }
            }

            ObjectArrayList var44 = new ObjectArrayList();
            ObjectArrayList var46 = new ObjectArrayList();

            for (int var48 = 0; var48 < var41.size(); var48++) {
                Quest var20 = (Quest)var41.get(var48);

                for (int var31 = 0; var31 < var20.ㅤࣦࣨࣻ.size(); var31++) {
                    Task var12;
                    if (ㅤࣦࣵࣥ(
                        var12 = (Task)var20.ㅤࣦࣨࣻ.get(var31),
                        var20,
                        var44.size(),
                        var31,
                        var0,
                        "\u4efb\u52a1 " + var20.key() + " \u7684\u7b2c " + var31 + " \u4e2a\u5b50\u4efb\u52a1"
                    )) {
                        var12.ㅤ࣭ࣩࣶ = var38.size();
                        var38.add(var12);
                        var44.add(var12);
                    }
                }
            }

            for (int var49 = 0; var49 < var41.size(); var49++) {
                Quest var21 = (Quest)var41.get(var49);

                for (int var32 = 0; var32 < var21.ㅤ࣯ࣴ࣪.size(); var32++) {
                    Reward var51;
                    if (ㅤࣦࣵࣥ(
                        var51 = (Reward)var21.ㅤ࣯ࣴ࣪.get(var32),
                        var21,
                        var46.size(),
                        var32,
                        var0,
                        "\u4efb\u52a1 " + var21.key() + " \u7684\u7b2c " + var32 + " \u4e2a\u5956\u52b1"
                    )) {
                        var46.add(var51);
                    }
                }
            }

            O2OOpenCacheHashMap var50 = new O2OOpenCacheHashMap();

            for (int var22 = 0; var22 < ㅤࣱࣳࣥ.size(); var22++) {
                RewardTable var33;
                ㅤࣦࣵࣥ(var33 = (RewardTable)ㅤࣱࣳࣥ.get(var22), null, var22, var22, var0, "\u5956\u52b1\u8868 " + var33.ㅤ࣮࣭ࣺ());
                if (!ㅤ࣮࣭ࣺ(var33.ㅤ࣮࣭ࣺ())) {
                    var0.add("\u5956\u52b1\u8868 id \u4e0d\u5408\u6cd5\uff1a\"" + var33.ㅤ࣮࣭ࣺ() + "\"");
                } else if (var50.put(var33.ㅤ࣮࣭ࣺ(), var33) != null) {
                    var0.add("\u5956\u52b1\u8868 id \u91cd\u590d\uff1a" + var33.ㅤ࣮࣭ࣺ());
                }

                ObjectList var52 = var33.ㅤࣲࣦࣻ();

                for (int var13 = 0; var13 < var52.size(); var13++) {
                    ㅤࣦࣵࣥ(
                        ((RewardTable.ㅤ࣯ࣩࣥ)var52.get(var13)).reward(),
                        var33,
                        -1,
                        var13,
                        var0,
                        "\u5956\u52b1\u8868 " + var33.ㅤ࣮࣭ࣺ() + " \u7684\u7b2c " + var13 + " \u6761\u5956\u52b1"
                    );
                }
            }

            ㅤࣦࣵࣥ(var1, var0);

            for (int var23 = 0; var23 < var18.size(); var23++) {
                ((QuestGroup)var18.get(var23)).ㅤࣦࣵࣥ((ObjectArrayList<QuestChapter>)var16.get(var23), var0);
            }

            for (int var24 = 0; var24 < var4.size(); var24++) {
                ㅤࣦࣵࣥ((ㅤ࣬ࣨࣽ)var4.get(var24), var0);
            }

            for (int var25 = 0; var25 < ㅤࣱࣳࣥ.size(); var25++) {
                RewardTable var34;
                ObjectList var53 = (var34 = (RewardTable)ㅤࣱࣳࣥ.get(var25)).ㅤࣲࣦࣻ();

                for (int var56 = 0; var56 < var53.size(); var56++) {
                    Reward var14;
                    if ((var14 = ((RewardTable.ㅤ࣯ࣩࣥ)var53.get(var56)).reward()) != null && var14.ㅤࣹ࣪ࣵ() == var34) {
                        ㅤࣦࣵࣥ(var14, var0);
                    }
                }

                ㅤࣦࣵࣥ(var34, var0);
            }

            for (int var26 = 0; var26 < var44.size(); var26++) {
                ㅤࣦࣵࣥ((ㅤ࣬ࣨࣽ)var44.get(var26), var0);
            }

            for (int var27 = 0; var27 < var46.size(); var27++) {
                ㅤࣦࣵࣥ((ㅤ࣬ࣨࣽ)var46.get(var27), var0);
            }

            for (int var28 = 0; var28 < var41.size(); var28++) {
                ㅤࣦࣵࣥ((ㅤ࣬ࣨࣽ)var41.get(var28), var0);
            }

            for (int var29 = 0; var29 < ㅤࣥࣼࣷ.size(); var29++) {
                QuestIcon var35;
                if (!(var35 = (QuestIcon)ㅤࣥࣼࣷ.get(var29)).ㅤࣦࣵࣥ() && !var35.ㅤࣺ࣬ࣾ()) {
                    var0.add("\u56fe\u6807\u7269\u54c1\u89e3\u6790\u4e3a\u7a7a\u6c14\uff1a" + var35.ㅤ࣮࣭ࣺ());
                }
            }

            ㅤࣹ࣪ࣵ = (QuestObject[])var38.toArray(new QuestObject[0]);
            O2OOpenCacheHashMap var30 = new O2OOpenCacheHashMap(ㅤࣹ࣪ࣵ.length);
            var6 = new O2OOpenCacheHashMap(var46.size());
            QuestObject[] var54 = ㅤࣹ࣪ࣵ;
            int var57 = ㅤࣹ࣪ࣵ.length;

            for (int var15 = 0; var15 < var57; var15++) {
                QuestObject var17 = var54[var15];
                if (var30.put(var17.key(), var17) != null) {
                    var0.add("\u5b58\u76d8\u952e\u91cd\u590d\uff1a" + var17.key());
                }
            }

            for (int var55 = 0; var55 < var46.size(); var55++) {
                Reward var58 = (Reward)var46.get(var55);
                if (var6.put(var58.ㅤࣱࣾࣧ(), var58) != null) {
                    var0.add("\u5956\u52b1\u5b58\u76d8\u952e\u91cd\u590d\uff1a" + var58.ㅤࣱࣾࣧ());
                }
            }

            ㅤࣱࣾࣧ = var30;
            ㅤࣰࣶࣷ = var6;
            ㅤ࣫ࣼࣴ = ㅤࣦࣵࣥ(var41, ㅤࣹ࣪ࣵ);
            ㅤࣦࣵࣥ(var41, var0);
            ㅤࣰࣥࣳ = ObjectLists.unmodifiable(var18);
            ㅤ࣭ࣩࣶ = ObjectLists.unmodifiable(var4);
            ㅤࣹࣦ࣪ = ObjectLists.unmodifiable(var41);
            ㅤࣲࣶࣥ = ObjectLists.unmodifiable(var44);
            ㅤࣩࣴࣻ = ObjectLists.unmodifiable(var46);
            ㅤ࣮ࣽࣨ = ObjectLists.unmodifiable(new ObjectArrayList(ㅤࣱࣳࣥ));
        }
    }

    static void ㅤࣰࣥࣳ() {
        ㅤ࣫ࣼࣴ = ㅤࣦࣵࣥ(ㅤࣹࣦ࣪, ㅤࣹ࣪ࣵ);
    }

    private static ObjectList<?>[] ㅤࣦࣵࣥ(ObjectList<Quest> var0, QuestObject[] var1) {
        ObjectArrayList[] var2 = new ObjectArrayList[var1.length];

        for (int var3 = 0; var3 < var0.size(); var3++) {
            Quest var4;
            ObjectList var5 = (var4 = (Quest)var0.get(var3)).ㅤࣶࣾࣷ();

            for (int var6 = 0; var6 < var5.size(); var6++) {
                QuestObject var7;
                if ((var7 = (QuestObject)var5.get(var6)) != null && var7.ㅤ࣭ࣩࣶ >= 0 && var7.ㅤ࣭ࣩࣶ < var1.length && var1[var7.ㅤ࣭ࣩࣶ] == var7) {
                    ObjectArrayList var8;
                    if ((var8 = var2[var7.ㅤ࣭ࣩࣶ]) == null) {
                        var8 = new ObjectArrayList();
                        var2[var7.ㅤ࣭ࣩࣶ] = var8;
                    }

                    if (!var8.contains(var4)) {
                        var8.add(var4);
                    }
                }
            }
        }

        ObjectList[] var9 = new ObjectList[var1.length];

        for (int var10 = 0; var10 < var1.length; var10++) {
            ObjectArrayList var11;
            ObjectList var12;
            if ((var11 = var2[var10]) != null && !var11.isEmpty()) {
                var11.trim();
                var12 = ObjectLists.unmodifiable(var11);
            } else {
                var12 = ObjectLists.emptyList();
            }

            var9[var10] = var12;
            QuestObject var14;
            if ((var14 = var1[var10]) instanceof Quest) {
                Quest var13;
                (var13 = (Quest)var14).ㅤࣱࣳࣥ = var12;
            }
        }

        return var9;
    }

    private static void ㅤ࣭ࣩࣶ() {
        boolean var0 = true;

        while (var0) {
            var0 = false;

            for (int var1 = 0; var1 < ㅤ࣯ࣴ࣪.size(); var1++) {
                QuestChapter var2;
                if (!(var2 = (QuestChapter)ㅤ࣯ࣴ࣪.get(var1)).ㅤࣺ࣬ࣾ) {
                    var2.ㅤࣺ࣬ࣾ = true;
                    ㅤࣦࣵࣥ((ㅤ࣬ࣨࣽ)var2);
                    var0 = true;
                }
            }

            for (int var5 = 0; var5 < ㅤ࣯ࣴ࣪.size(); var5++) {
                QuestChapter var7 = (QuestChapter)ㅤ࣯ࣴ࣪.get(var5);

                for (int var3 = 0; var3 < var7.ㅤࣦࣵࣥ.size(); var3++) {
                    Quest var4;
                    if (!(var4 = (Quest)var7.ㅤࣦࣵࣥ.get(var3)).ㅤࣦࣵࣥ) {
                        var4.ㅤࣦࣵࣥ = true;
                        ㅤࣦࣵࣥ(var4);
                        var0 = true;
                    }
                }
            }

            for (int var6 = 0; var6 < ㅤ࣯ࣴ࣪.size(); var6++) {
                if (((QuestChapter)ㅤ࣯ࣴ࣪.get(var6)).ㅤࣺ࣬ࣾ()) {
                    var0 = true;
                }
            }

            while (ㅤࣹࣳࣷ < ㅤࣱࣳࣥ.size()) {
                ㅤࣦࣵࣥ((ㅤ࣬ࣨࣽ)ㅤࣱࣳࣥ.get(ㅤࣹࣳࣷ++));
                var0 = true;
            }
        }
    }

    private static void ㅤࣦࣵࣥ(ObjectList<Quest> var0, ObjectList<String> var1) {
        int var2;
        int[][] var3 = new int[var2 = var0.size()][];

        for (int var4 = 0; var4 < var2; var4++) {
            ObjectList var6 = ((Quest)var0.get(var4)).ㅤࣶࣾࣷ();
            IntArrayList var7 = new IntArrayList(var6.size());

            for (int var8 = 0; var8 < var6.size(); var8++) {
                QuestObject var9;
                if ((var9 = (QuestObject)var6.get(var8)) instanceof Quest) {
                    Quest var21;
                    if ((var21 = (Quest)var9).ㅤࣲࣦࣻ >= 0) {
                        var7.add(var21.ㅤࣲࣦࣻ);
                    }
                } else if (var9 instanceof Task) {
                    Task var11;
                    ㅤ࣬ࣨࣽ var13;
                    Quest var20;
                    if ((var13 = (var11 = (Task)var9).ㅤࣲ࣯ࣣ) instanceof Quest && (var20 = (Quest)var13).ㅤࣲࣦࣻ >= 0) {
                        var7.add(var20.ㅤࣲࣦࣻ);
                    }
                } else if (var9 instanceof QuestChapter var5) {
                    for (int var18 = 0; var18 < var5.ㅤࣦࣵࣥ.size(); var18++) {
                        Quest var10;
                        if ((var10 = (Quest)var5.ㅤࣦࣵࣥ.get(var18)).ㅤࣲࣦࣻ >= 0) {
                            var7.add(var10.ㅤࣲࣦࣻ);
                        }
                    }
                }
            }

            var3[var4] = var7.toIntArray();
        }

        byte[] var12 = new byte[var2];
        int[] var14 = new int[var2];
        int[] var15 = new int[var2];
        int var16 = 0;

        for (int var17 = 0; var17 < var2 && var16 < 20; var17++) {
            if (var12[var17] == 0) {
                int var19 = 0;
                var14[0] = var17;
                var15[0] = 0;
                var12[var17] = 1;

                while (var19 >= 0) {
                    int var22 = var14[var19];
                    if (var15[var19] < var3[var22].length) {
                        int var23 = var3[var22][var15[var19]++];
                        if (var12[var23] == 0) {
                            var12[var23] = 1;
                            var14[++var19] = var23;
                            var15[var19] = 0;
                        } else if (var12[var23] == 1 && var16++ < 20) {
                            var1.add("\u4f9d\u8d56\u6210\u73af\uff1a" + ((Quest)var0.get(var22)).key() + " \u2192 " + ((Quest)var0.get(var23)).key());
                        }
                    } else {
                        var12[var22] = 2;
                        var19--;
                    }
                }
            }
        }
    }

    static final class ㅤࣩࣸࣻ {
        private final QuestBookSettings ㅤࣦࣵࣥ = QuestBook.ㅤࣺ࣬ࣾ;
        private final QuestGroup ㅤࣺ࣬ࣾ = QuestBook.ㅤ࣮࣭ࣺ;
        private final QuestGroup[] ㅤ࣮࣭ࣺ = (QuestGroup[])QuestBook.ㅤࣦࣨࣻ.toArray(new QuestGroup[0]);
        private final QuestChapter[] ㅤࣦࣨࣻ = (QuestChapter[])QuestBook.ㅤ࣯ࣴ࣪.toArray(new QuestChapter[0]);
        private final RewardTable[] ㅤ࣯ࣴ࣪ = (RewardTable[])QuestBook.ㅤࣱࣳࣥ.toArray(new RewardTable[0]);
        private final int ㅤࣱࣳࣥ = QuestBook.ㅤࣹࣳࣷ;
        private final QuestBookSettings ㅤࣥࣼࣷ = QuestBook.ㅤ࣭ࣤࣳ;
        private final ObjectList<QuestGroup> ㅤࣹࣳࣷ;
        private final ObjectList<QuestChapter> ㅤࣲ࣯ࣣ;
        private final ObjectList<Quest> ㅤࣲࣦࣻ;
        private final ObjectList<Task> ㅤ࣭ࣤࣳ;
        private final ObjectList<Reward> ㅤࣰࣥࣳ;
        private final ObjectList<RewardTable> ㅤ࣭ࣩࣶ;
        private final QuestObject[] ㅤࣹࣦ࣪;
        private final ObjectList<?>[] ㅤࣲࣶࣥ;
        private final O2OOpenCacheHashMap<String, QuestObject> ㅤࣩࣴࣻ;
        private final O2OOpenCacheHashMap<String, Reward> ㅤ࣮ࣽࣨ;
        private final O2OOpenCacheHashMap<String, QuestLine> ㅤࣹ࣪ࣵ;

        ㅤࣩࣸࣻ() {
            this.ㅤࣹࣳࣷ = QuestBook.ㅤࣰࣥࣳ;
            this.ㅤࣲ࣯ࣣ = QuestBook.ㅤ࣭ࣩࣶ;
            this.ㅤࣲࣦࣻ = QuestBook.ㅤࣹࣦ࣪;
            this.ㅤ࣭ࣤࣳ = QuestBook.ㅤࣲࣶࣥ;
            this.ㅤࣰࣥࣳ = QuestBook.ㅤࣩࣴࣻ;
            this.ㅤ࣭ࣩࣶ = QuestBook.ㅤ࣮ࣽࣨ;
            this.ㅤࣹࣦ࣪ = QuestBook.ㅤࣹ࣪ࣵ;
            this.ㅤࣲࣶࣥ = QuestBook.ㅤ࣫ࣼࣴ;
            this.ㅤࣩࣴࣻ = QuestBook.ㅤࣱࣾࣧ;
            this.ㅤ࣮ࣽࣨ = QuestBook.ㅤࣰࣶࣷ;
            this.ㅤࣹ࣪ࣵ = QuestLine.ㅤࣺ࣬ࣾ();
        }

        void ㅤࣦࣵࣥ() {
            QuestBook.ㅤࣺ࣬ࣾ = this.ㅤࣦࣵࣥ;
            QuestBook.ㅤ࣮࣭ࣺ = this.ㅤࣺ࣬ࣾ;
            QuestBook.ㅤࣦࣨࣻ.clear();
            QuestBook.ㅤࣦࣨࣻ.addElements(0, this.ㅤ࣮࣭ࣺ);
            QuestBook.ㅤ࣯ࣴ࣪.clear();
            QuestBook.ㅤ࣯ࣴ࣪.addElements(0, this.ㅤࣦࣨࣻ);
            QuestBook.ㅤࣱࣳࣥ.clear();
            QuestBook.ㅤࣱࣳࣥ.addElements(0, this.ㅤ࣯ࣴ࣪);
            QuestBook.ㅤࣥࣼࣷ.clear();
            QuestBook.ㅤࣹࣳࣷ = this.ㅤࣱࣳࣥ;
            QuestBook.ㅤ࣭ࣤࣳ = this.ㅤࣥࣼࣷ;
            ㅤࣰࣥࣳ = this.ㅤࣹࣳࣷ;
            ㅤ࣭ࣩࣶ = this.ㅤࣲ࣯ࣣ;
            QuestBook.ㅤࣹࣦ࣪ = this.ㅤࣲࣦࣻ;
            QuestBook.ㅤࣲࣶࣥ = this.ㅤ࣭ࣤࣳ;
            QuestBook.ㅤࣩࣴࣻ = this.ㅤࣰࣥࣳ;
            QuestBook.ㅤ࣮ࣽࣨ = this.ㅤ࣭ࣩࣶ;
            QuestBook.ㅤࣹ࣪ࣵ = this.ㅤࣹࣦ࣪;
            QuestBook.ㅤ࣫ࣼࣴ = this.ㅤࣲࣶࣥ;
            QuestBook.ㅤࣱࣾࣧ = this.ㅤࣩࣴࣻ;
            QuestBook.ㅤࣰࣶࣷ = this.ㅤ࣮ࣽࣨ;
            QuestLine.ㅤࣦࣵࣥ(this.ㅤࣹ࣪ࣵ);
            QuestBook.ㅤࣲ࣯ࣣ = false;
            QuestBook.ㅤࣲࣦࣻ = true;
        }
    }
}
