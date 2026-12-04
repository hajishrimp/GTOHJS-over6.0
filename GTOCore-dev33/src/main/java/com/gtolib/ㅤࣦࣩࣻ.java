package com.gtolib;

import com.gtolib.api.quest.AutoClaim;
import com.gtolib.api.quest.Quest;
import com.gtolib.api.quest.QuestBook;
import com.gtolib.api.quest.QuestBookSettings;
import com.gtolib.api.quest.QuestChapter;
import com.gtolib.api.quest.QuestObject;
import com.gtolib.api.quest.reward.Reward;
import com.gtolib.api.quest.reward.TableReward;
import com.gtolib.api.quest.task.Task;
import com.gtolib.quest.QuestLedger;
import com.gtolib.quest.QuestNetwork;
import com.gtolib.quest.QuestServer;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.ObjectList;
import it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet;
import it.unimi.dsi.fastutil.objects.Object2ObjectMap.Entry;
import java.util.Collection;
import java.util.Iterator;
import java.util.UUID;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;

public final class ㅤࣦࣩࣻ {
    static final byte ㅤࣦࣵࣥ = 0;
    static final byte ㅤࣺ࣬ࣾ = 1;
    static final byte ㅤ࣮࣭ࣺ = 2;
    private static final int ㅤࣦࣨࣻ = 4096;
    private static final int ㅤ࣯ࣴ࣪ = 256;
    private static final ObjectArrayList<ㅤࣦࣩࣻ.ㅤࣩࣸࣻ> ㅤࣱࣳࣥ = new ObjectArrayList();
    private static int ㅤࣥࣼࣷ;
    private static boolean ㅤࣹࣳࣷ;
    @Nullable
    private static UUID ㅤࣲ࣯ࣣ;
    private static final Reference2ObjectOpenHashMap<ㅤࣱࣤࣸ, ㅤࣦࣩࣻ.ㅤ࣯ࣩࣥ> ㅤࣲࣦࣻ = new Reference2ObjectOpenHashMap();
    private static final ObjectArrayList<ㅤࣦࣩࣻ.ㅤ࣯ࣩࣥ> ㅤ࣭ࣤࣳ = new ObjectArrayList();
    private static final ObjectArrayList<UUID> ㅤࣰࣥࣳ = new ObjectArrayList();
    private static final IntArrayList ㅤ࣭ࣩࣶ = new IntArrayList();

    private ㅤࣦࣩࣻ() {
    }

    public static ㅤࣦࣩࣻ.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(ServerPlayer var0, ㅤࣱࣤࣸ var1, byte var2) {
        return ㅤࣦࣵࣥ(var0, var1, var2, QuestLedger.Source.DETECT);
    }

    public static ㅤࣦࣩࣻ.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(ServerPlayer var0, ㅤࣱࣤࣸ var1, byte var2, QuestLedger.Source var3) {
        ㅤࣦࣩࣻ.ㅤࣩࣸࣻ var4;
        (var4 = ㅤࣦࣵࣥ(var0 == null ? null : var0.getUUID(), var1, var2, var3)).ㅤࣦࣵࣥ = var0;
        return var4;
    }

    public static ㅤࣦࣩࣻ.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(@Nullable UUID var0, ㅤࣱࣤࣸ var1, byte var2, QuestLedger.Source var3) {
        ㅤࣦࣩࣻ.ㅤࣩࣸࣻ var4;
        if (ㅤࣥࣼࣷ < ㅤࣱࣳࣥ.size()) {
            var4 = (ㅤࣦࣩࣻ.ㅤࣩࣸࣻ)ㅤࣱࣳࣥ.get(ㅤࣥࣼࣷ);
        } else {
            var4 = new ㅤࣦࣩࣻ.ㅤࣩࣸࣻ();
            ㅤࣱࣳࣥ.add(var4);
        }

        ㅤࣥࣼࣷ++;
        var4.ㅤࣦࣵࣥ = null;
        var4.ㅤࣺ࣬ࣾ = var1;
        var4.ㅤ࣮࣭ࣺ = var2;
        var4.ㅤࣦࣨࣻ = var3;
        var4.ㅤ࣯ࣴ࣪ = var0;
        return var4;
    }

    public static void ㅤࣦࣵࣥ(ㅤࣦࣩࣻ.ㅤࣩࣸࣻ var0) {
        if (ㅤࣥࣼࣷ > 0) {
            ㅤࣥࣼࣷ--;
        }

        var0.ㅤࣦࣵࣥ = null;
        var0.ㅤࣺ࣬ࣾ = null;
        var0.ㅤ࣯ࣴ࣪ = null;
        var0.ㅤࣦࣨࣻ = QuestLedger.Source.DETECT;
    }

    public static void ㅤࣦࣵࣥ() {
        ㅤࣲࣦࣻ.clear();
        ㅤ࣭ࣤࣳ.clear();
        ㅤࣱࣳࣥ.clear();
        ㅤࣥࣼࣷ = 0;
    }

    private static ㅤࣦࣩࣻ.ㅤ࣯ࣩࣥ ㅤࣺ࣬ࣾ(ㅤࣱࣤࣸ var0) {
        ㅤࣦࣩࣻ.ㅤ࣯ࣩࣥ var1;
        if ((var1 = (ㅤࣦࣩࣻ.ㅤ࣯ࣩࣥ)ㅤࣲࣦࣻ.get(var0)) == null) {
            var1 = new ㅤࣦࣩࣻ.ㅤ࣯ࣩࣥ(var0);
            ㅤࣲࣦࣻ.put(var0, var1);
        }

        if (!var1.ㅤࣱࣳࣥ) {
            var1.ㅤࣱࣳࣥ = true;
            ㅤ࣭ࣤࣳ.add(var1);
        }

        return var1;
    }

    private static void ㅤࣦࣵࣥ(ㅤࣱࣤࣸ var0, ㅤ࣮ࣣ࣪ var1) {
        ㅤࣱࣤࣸ var10000;
        ㅤ࣮ࣣ࣪ var10001;
        UUID var10002;
        QuestLedger.Source var10003;
        if (ㅤࣹࣳࣷ) {
            var10000 = var0;
            var10001 = var1;
            var10002 = ㅤࣲ࣯ࣣ;
            var10003 = QuestLedger.Source.TEAM_SYNC;
        } else {
            ㅤࣦࣩࣻ.ㅤࣩࣸࣻ var2 = null;

            for (int var3 = ㅤࣥࣼࣷ - 1; var3 >= 0; var3--) {
                ㅤࣦࣩࣻ.ㅤࣩࣸࣻ var4;
                if ((var4 = (ㅤࣦࣩࣻ.ㅤࣩࣸࣻ)ㅤࣱࣳࣥ.get(var3)).ㅤࣺ࣬ࣾ == var0) {
                    var2 = var4;
                    break;
                }
            }

            var10000 = var0;
            var10001 = var1;
            var10002 = var2 == null ? null : var2.ㅤ࣯ࣴ࣪;
            var10003 = var2 == null ? QuestLedger.Source.OTHER : var2.ㅤࣦࣨࣻ;
        }

        QuestLedger.ㅤࣦࣵࣥ(var10000, var10001, var10002, var10003);
        var0.ㅤࣦࣵࣥ(var1);
        ㅤࣺ࣬ࣾ(var0).ㅤࣺ࣬ࣾ.add(var1);
        QuestServer.ㅤࣱࣳࣥ();
    }

    public static void ㅤࣦࣵࣥ(ㅤࣱࣤࣸ var0) {
        ㅤࣺ࣬ࣾ(var0).ㅤ࣯ࣴ࣪ = true;
    }

    public static void ㅤࣺ࣬ࣾ() {
        ㅤࣥࣼࣷ = 0;

        for (int var0 = 0; var0 < ㅤ࣭ࣤࣳ.size(); var0++) {
            ㅤࣦࣩࣻ.ㅤ࣯ࣩࣥ var1;
            Collection var2;
            if (!(var2 = ㅤࣲ࣯ࣣ.ㅤࣺ࣬ࣾ((var1 = (ㅤࣦࣩࣻ.ㅤ࣯ࣩࣥ)ㅤ࣭ࣤࣳ.get(var0)).ㅤࣦࣵࣥ.ㅤࣦࣵࣥ())).isEmpty()) {
                if (var1.ㅤ࣯ࣴ࣪ || var1.ㅤࣺ࣬ࣾ.size() > 4096) {
                    QuestNetwork.ㅤࣦࣵࣥ(var2, var1.ㅤࣦࣵࣥ);
                } else if (!var1.ㅤࣺ࣬ࣾ.isEmpty()) {
                    QuestNetwork.ㅤࣦࣵࣥ(var2, var1.ㅤࣺ࣬ࣾ);
                }

                ㅤࣦࣵࣥ(var1, var2);
            }

            var1.ㅤࣦࣵࣥ();
        }

        ㅤ࣭ࣤࣳ.clear();
    }

    private static void ㅤࣦࣵࣥ(ㅤࣦࣩࣻ.ㅤ࣯ࣩࣥ var0, Collection<ServerPlayer> var1) {
        if (!var0.ㅤ࣮࣭ࣺ.isEmpty()) {
            ㅤ࣭ࣩࣶ.clear();

            for (int var2 = 0; var2 < var0.ㅤ࣮࣭ࣺ.size(); var2++) {
                if (var0.ㅤࣦࣨࣻ.get(var2) == null) {
                    ㅤ࣭ࣩࣶ.add(var0.ㅤ࣮࣭ࣺ.getInt(var2));
                }
            }

            if (!ㅤ࣭ࣩࣶ.isEmpty()) {
                QuestNetwork.ㅤࣦࣵࣥ(var1, ㅤ࣭ࣩࣶ);
            }

            for (int var4 = 0; var4 < var0.ㅤ࣮࣭ࣺ.size(); var4++) {
                ServerPlayer var3;
                if ((var3 = (ServerPlayer)var0.ㅤࣦࣨࣻ.get(var4)) != null && !var3.hasDisconnected()) {
                    ㅤ࣭ࣩࣶ.clear();
                    ㅤ࣭ࣩࣶ.add(var0.ㅤ࣮࣭ࣺ.getInt(var4));
                    QuestNetwork.ㅤࣦࣵࣥ(var3, ㅤ࣭ࣩࣶ);
                }
            }
        }
    }

    private static void ㅤ࣮࣭ࣺ(ㅤࣦࣩࣻ.ㅤࣩࣸࣻ var0, QuestObject var1) {
        if (var0.ㅤ࣮࣭ࣺ != 0 && !var1.ㅤ࣮ࣽࣨ() && !ㅤࣦࣵࣥ(var1)) {
            ㅤࣦࣩࣻ.ㅤ࣯ࣩࣥ var2;
            (var2 = ㅤࣺ࣬ࣾ(var0.ㅤࣺ࣬ࣾ)).ㅤ࣮࣭ࣺ.add(var1.ㅤࣴ࣫ࣧ());
            var2.ㅤࣦࣨࣻ.add(var0.ㅤ࣮࣭ࣺ == 2 ? var0.ㅤࣦࣵࣥ : null);
        }
    }

    private static boolean ㅤࣦࣵࣥ(QuestObject var0) {
        Task var1;
        Quest var2;
        QuestChapter var3;
        QuestChapter var4;
        return (
                    var4 = var0 instanceof Task
                        ? (var1 = (Task)var0).ㅤ࣬ࣻࣤ().chapter()
                        : (var0 instanceof Quest ? (var2 = (Quest)var0).chapter() : (var0 instanceof QuestChapter ? (var3 = (QuestChapter)var0) : null))
                )
                != null
            && (var4.ㅤࣰࣶࣷ() || var4.ㅤࣩ࣭ࣨ());
    }

    private static void ㅤࣦࣵࣥ(ㅤࣱࣤࣸ var0, QuestObject var1, long var2) {
        if (!var0.ㅤࣦࣵࣥ(var1)) {
            ㅤࣦࣵࣥ(var0, ㅤ࣮ࣣ࣪.ㅤࣦࣵࣥ(var1, var2));
        }
    }

    static void ㅤࣦࣵࣥ(ㅤࣦࣩࣻ.ㅤࣩࣸࣻ var0, Task var1, long var2) {
        ㅤࣱࣤࣸ var4 = var0.ㅤࣺ࣬ࣾ;
        if (!var0.ㅤࣺ࣬ࣾ.ㅤࣺ࣬ࣾ()) {
            long var5 = var1.ㅤ࣮࣭ࣺ();
            long var7 = var2 <= 0L ? 0L : Math.min(var2, var5);
            long var9 = var4.ㅤࣦࣵࣥ(var1);
            if (var7 != var9 || var7 == 0L && var4.ㅤࣦࣵࣥ((QuestObject)var1)) {
                if (var7 == 0L) {
                    if (var9 != 0L) {
                        ㅤࣦࣵࣥ(var4, ㅤ࣮ࣣ࣪.ㅤࣦࣵࣥ(var1, 0L));
                    }

                    if (var4.ㅤࣦࣵࣥ((QuestObject)var1)) {
                        ㅤࣦࣵࣥ(var4, ㅤ࣮ࣣ࣪.ㅤࣦࣵࣥ(var1));
                    }

                    if (var4.ㅤࣺ࣬ࣾ(var1)) {
                        ㅤࣦࣵࣥ(var4, ㅤ࣮ࣣ࣪.ㅤࣺ࣬ࣾ(var1));
                    }
                } else {
                    ㅤࣦࣵࣥ(var4, ㅤ࣮ࣣ࣪.ㅤࣦࣵࣥ(var1, var7));
                    if (var9 == 0L) {
                        long var11 = System.currentTimeMillis();
                        Quest var13 = var1.ㅤ࣬ࣻࣤ();
                        ㅤࣦࣵࣥ(var4, var1, var11);
                        ㅤࣦࣵࣥ(var4, var13, var11);
                        QuestChapter var14 = var13.chapter();
                        if (!var4.ㅤࣦࣵࣥ(var14)) {
                            ㅤࣦࣵࣥ(var4, var14, var11);
                            ㅤࣦࣵࣥ(var4, QuestBook.ㅤࣦࣨࣻ(), var11);
                        }
                    }

                    if (var7 >= var5 && ㅤࣱࣱ࣬.ㅤࣺ࣬ࣾ(var4, var1.ㅤ࣬ࣻࣤ())) {
                        ㅤࣺ࣬ࣾ(var0, var1);
                    }
                }
            }
        }
    }

    private static void ㅤࣺ࣬ࣾ(ㅤࣦࣩࣻ.ㅤࣩࣸࣻ var0, Task var1) {
        ㅤࣱࣤࣸ var2 = var0.ㅤࣺ࣬ࣾ;
        if (!var0.ㅤࣺ࣬ࣾ.ㅤࣺ࣬ࣾ() && !var2.ㅤࣺ࣬ࣾ(var1)) {
            long var3 = System.currentTimeMillis();
            ㅤࣦࣵࣥ(var2, ㅤ࣮ࣣ࣪.ㅤࣺ࣬ࣾ(var1, var3));
            Quest var5 = var1.ㅤ࣬ࣻࣤ();
            boolean var6 = ㅤࣱࣱ࣬.ㅤࣦࣵࣥ(var2, (QuestObject)var5);
            if (var5.ㅤࣩ࣭ࣨ().size() > 1 && !var6) {
                ㅤ࣮࣭ࣺ(var0, var1);
            }

            if (var6) {
                ㅤࣦࣵࣥ(var0, var5, var3);
            }

            ㅤ࣫ࣻࣥ.ㅤࣦࣵࣥ(var2);
            ㅤ࣪࣫ࣻ.ㅤࣦࣵࣥ(var2, var1);
            if (var2.ㅤࣺ࣬ࣾ((QuestObject)var5)) {
                ㅤࣦࣵࣥ(var2, var5);
            }
        }
    }

    private static void ㅤࣦࣵࣥ(ㅤࣦࣩࣻ.ㅤࣩࣸࣻ var0, Quest var1, long var2) {
        ㅤࣱࣤࣸ var4 = var0.ㅤࣺ࣬ࣾ;
        if (!var0.ㅤࣺ࣬ࣾ.ㅤࣺ࣬ࣾ() && !var4.ㅤࣺ࣬ࣾ((QuestObject)var1)) {
            ㅤࣦࣵࣥ(var4, ㅤ࣮ࣣ࣪.ㅤࣺ࣬ࣾ(var1, var2));
            ㅤ࣮࣭ࣺ(var0, (QuestObject)var1);
            QuestChapter var5 = var1.chapter();
            if (!var4.ㅤࣺ࣬ࣾ(var5) && ㅤࣱࣱ࣬.ㅤࣦࣵࣥ(var4, (QuestObject)var5)) {
                ㅤࣦࣵࣥ(var0, var5, var2);
            }

            ㅤ࣮࣭ࣺ(var0, var1);
            ObjectList var9 = var1.ㅤ࣬ࣻࣤ();

            for (int var10 = 0; var10 < var9.size(); var10++) {
                Quest var3;
                if ((var3 = (Quest)var9.get(var10)).ㅤࣰࣹࣳ() && ㅤࣱࣱ࣬.ㅤࣺ࣬ࣾ(var4, var3)) {
                    QuestLedger.Source var11 = var0.ㅤࣦࣨࣻ;
                    var0.ㅤࣦࣨࣻ = QuestLedger.Source.UNLOCK;
                    ObjectList var6 = var3.ㅤࣩ࣭ࣨ();

                    for (int var7 = 0; var7 < var6.size(); var7++) {
                        Task var8 = (Task)var6.get(var7);
                        if (var4.ㅤࣦࣵࣥ(var8) >= var8.ㅤ࣮࣭ࣺ()) {
                            ㅤࣺ࣬ࣾ(var0, var8);
                        }
                    }

                    var0.ㅤࣦࣨࣻ = var11;
                }

                ㅤ࣮࣭ࣺ(var0, var3);
            }
        }
    }

    private static void ㅤࣦࣵࣥ(ㅤࣦࣩࣻ.ㅤࣩࣸࣻ var0, QuestChapter var1, long var2) {
        ㅤࣱࣤࣸ var4;
        ㅤࣦࣵࣥ(var4 = var0.ㅤࣺ࣬ࣾ, ㅤ࣮ࣣ࣪.ㅤࣺ࣬ࣾ(var1, var2));
        ㅤ࣮࣭ࣺ(var0, var1);
        ObjectList var6 = QuestBook.ㅤࣦࣵࣥ(var1);

        for (int var5 = 0; var5 < var6.size(); var5++) {
            ㅤ࣮࣭ࣺ(var0, (Quest)var6.get(var5));
        }

        QuestBookSettings var7 = QuestBook.ㅤࣦࣨࣻ();
        if (!var4.ㅤࣺ࣬ࣾ(var7) && ㅤࣱࣱ࣬.ㅤࣦࣵࣥ(var4, var7)) {
            ㅤࣦࣵࣥ(var4, ㅤ࣮ࣣ࣪.ㅤࣺ࣬ࣾ(var7, var2));
            ㅤ࣮࣭ࣺ(var0, var7);
        }
    }

    private static void ㅤࣦࣵࣥ(ㅤࣱࣤࣸ var0, Quest var1) {
        ㅤࣰࣥࣳ.clear();
        ObjectIterator var2 = var0.ㅤࣱࣳࣥ().object2ObjectEntrySet().fastIterator();

        while (var2.hasNext()) {
            Entry var3;
            if (((ㅤࣲ࣭ࣵ)(var3 = (Entry)var2.next()).getValue()).ㅤࣦࣵࣥ(var1)) {
                ㅤࣰࣥࣳ.add((UUID)var3.getKey());
            }
        }

        for (int var4 = 0; var4 < ㅤࣰࣥࣳ.size(); var4++) {
            ㅤࣦࣵࣥ(var0, ㅤ࣮ࣣ࣪.ㅤࣦࣵࣥ((UUID)ㅤࣰࣥࣳ.get(var4), var1, false));
        }

        ㅤࣰࣥࣳ.clear();
    }

    private static void ㅤ࣮࣭ࣺ(ㅤࣦࣩࣻ.ㅤࣩࣸࣻ var0, Quest var1) {
        ㅤࣱࣤࣸ var2 = var0.ㅤࣺ࣬ࣾ;
        ObjectList var3;
        if (!(var3 = ㅤࣱࣱ࣬.ㅤࣦࣵࣥ(var0.ㅤࣺ࣬ࣾ, var1)).isEmpty() && var2.ㅤࣺ࣬ࣾ((QuestObject)var1)) {
            Collection var4 = null;
            boolean var10 = var1.chapter().ㅤࣩ࣭ࣨ();

            for (int var5 = 0; var5 < var3.size(); var5++) {
                Reward var6;
                AutoClaim var7;
                TableReward var8;
                if ((var7 = (var6 = (Reward)var3.get(var5)).ㅤࣶࣵࣤ()).ㅤࣺ࣬ࣾ()
                    && (!(var6 instanceof TableReward) || !(var8 = (TableReward)var6).ㅤࣲࣦࣻ())
                    && (!var10 || var7 != AutoClaim.INVISIBLE)) {
                    boolean var12 = var7.ㅤ࣮࣭ࣺ();
                    if (var6.ㅤࣲ࣮ࣤ() && var0.ㅤࣦࣵࣥ != null) {
                        ㅤࣦࣵࣥ(var0, var6, var12);
                    } else {
                        if (var4 == null) {
                            var4 = ㅤࣲ࣯ࣣ.ㅤࣺ࣬ࣾ(var2.ㅤࣦࣵࣥ());
                        }

                        Iterator var11 = var4.iterator();

                        while (var11.hasNext()) {
                            ㅤࣦࣩࣻ.ㅤࣩࣸࣻ var9;
                            ㅤࣦࣵࣥ(var9 = ㅤࣦࣵࣥ((ServerPlayer)var11.next(), var2, var0.ㅤ࣮࣭ࣺ), var6, var12);
                            ㅤࣦࣵࣥ(var9);
                        }
                    }
                }
            }
        }
    }

    private static boolean ㅤࣦࣵࣥ(ㅤࣱࣤࣸ var0, UUID var1, Reward var2) {
        return !var0.ㅤࣺ࣬ࣾ() && !ㅤࣱࣱ࣬.ㅤࣺ࣬ࣾ(var0, var2) && !var0.ㅤࣦࣵࣥ(var1, var2);
    }

    public static boolean ㅤࣦࣵࣥ(ㅤࣦࣩࣻ.ㅤࣩࣸࣻ var0, Reward var1, boolean var2) {
        if (!ㅤࣦࣵࣥ(var0.ㅤࣺ࣬ࣾ, var0.ㅤࣦࣵࣥ.getUUID(), var1)) {
            return false;
        }

        ㅤࣦࣵࣥ(var0, var1);
        var1.ㅤࣦࣵࣥ(var0, var2);
        return true;
    }

    public static boolean ㅤࣦࣵࣥ(ㅤࣦࣩࣻ.ㅤࣩࣸࣻ var0, TableReward var1, int var2) {
        if (var1.ㅤࣲࣦࣻ() && var2 >= 0 && var2 < var1.ㅤࣱࣳࣥ().ㅤࣲࣦࣻ().size()) {
            if (!ㅤࣦࣵࣥ(var0.ㅤࣺ࣬ࣾ, var0.ㅤࣦࣵࣥ.getUUID(), var1)) {
                return false;
            }

            ㅤࣦࣵࣥ(var0, var1);
            var1.ㅤࣦࣵࣥ(var0, var2, true);
            return true;
        } else {
            return false;
        }
    }

    private static void ㅤࣦࣵࣥ(ㅤࣦࣩࣻ.ㅤࣩࣸࣻ var0, Reward var1) {
        ㅤࣱࣤࣸ var2 = var0.ㅤࣺ࣬ࣾ;
        UUID var3 = var0.ㅤࣦࣵࣥ.getUUID();
        ㅤࣦࣵࣥ(var2, ㅤ࣮ࣣ࣪.ㅤࣦࣵࣥ(var1, var3));
        Quest var4;
        if ((var4 = var1.ㅤ࣮ࣽࣨ()) != null && var4.ㅤࣶࣹࣳ() && ㅤࣦࣵࣥ(var2, var3, var4)) {
            ㅤࣦࣵࣥ(var0, var4, var3, false);
            ㅤࣦࣵࣥ(var2, ㅤ࣮ࣣ࣪.ㅤࣦࣵࣥ(var4, var2.ㅤࣦࣵࣥ(var4) + 1));
            if (var4.ㅤࣣࣻ࣬() > 0) {
                ㅤࣦࣵࣥ(var2, ㅤ࣮ࣣ࣪.ㅤࣦࣵࣥ(var4, System.currentTimeMillis() + var4.ㅤࣣࣻ࣬() * 1000L));
            }
        }
    }

    private static boolean ㅤࣦࣵࣥ(ㅤࣱࣤࣸ var0, UUID var1, Quest var2) {
        ObjectList var4 = ㅤࣱࣱ࣬.ㅤࣦࣵࣥ(var0, var2);

        for (int var3 = 0; var3 < var4.size(); var3++) {
            if (!var0.ㅤࣦࣵࣥ(var1, (Reward)var4.get(var3))) {
                return false;
            }
        }

        return true;
    }

    public static void ㅤࣺ࣬ࣾ(ㅤࣦࣩࣻ.ㅤࣩࣸࣻ var0) {
        ㅤࣱࣤࣸ var1 = var0.ㅤࣺ࣬ࣾ;
        if (!var0.ㅤࣺ࣬ࣾ.ㅤࣺ࣬ࣾ()) {
            ObjectList var2 = QuestBook.ㅤࣥࣼࣷ();

            for (int var3 = 0; var3 < var2.size(); var3++) {
                Quest var4 = (Quest)var2.get(var3);
                ObjectList var5;
                if (!(var5 = ㅤࣱࣱ࣬.ㅤࣦࣵࣥ(var1, var4)).isEmpty() && var1.ㅤࣺ࣬ࣾ((QuestObject)var4) && ㅤࣱࣱ࣬.ㅤࣦࣨࣻ(var1, var4)) {
                    for (int var6 = 0; var6 < var5.size() && var1.ㅤࣺ࣬ࣾ((QuestObject)var4); var6++) {
                        Reward var7;
                        if (!(var7 = (Reward)var5.get(var6)).ㅤࣲࣦࣵ()) {
                            ㅤࣦࣵࣥ(var0, var7, true);
                        }
                    }
                }
            }
        }
    }

    public static void ㅤࣦࣵࣥ(ㅤࣦࣩࣻ.ㅤࣩࣸࣻ var0, Task var1) {
        if (!var0.ㅤࣺ࣬ࣾ.ㅤࣺ࣬ࣾ() && !var0.ㅤࣺ࣬ࣾ.ㅤࣺ࣬ࣾ(var1)) {
            var1.ㅤࣦࣵࣥ(var0);
        }
    }

    public static void ㅤࣦࣵࣥ(ServerPlayer var0, ㅤࣱࣤࣸ var1) {
        if (!var1.ㅤࣺ࣬ࣾ()) {
            ㅤࣦࣩࣻ.ㅤࣩࣸࣻ var2 = ㅤࣦࣵࣥ(var0, var1, (byte)1);
            ㅤࣦࣩࣻ.ㅤࣩࣸࣻ var9 = ㅤࣦࣵࣥ(var0, var1, (byte)2, QuestLedger.Source.UNLOCK);
            ObjectList var3 = QuestBook.ㅤࣥࣼࣷ();

            for (int var4 = 0; var4 < var3.size(); var4++) {
                Quest var5 = (Quest)var3.get(var4);
                if (!var1.ㅤࣺ࣬ࣾ((QuestObject)var5) && var5.ㅤࣰࣹࣳ() && ㅤࣱࣱ࣬.ㅤࣺ࣬ࣾ(var1, var5)) {
                    ObjectList var6 = var5.ㅤࣩ࣭ࣨ();

                    for (int var7 = 0; var7 < var6.size(); var7++) {
                        Task var8 = (Task)var6.get(var7);
                        if (!var1.ㅤࣺ࣬ࣾ(var8) && var1.ㅤࣦࣵࣥ(var8) >= var8.ㅤ࣮࣭ࣺ()) {
                            ㅤࣺ࣬ࣾ(var9, var8);
                        }
                    }
                }

                if (!var1.ㅤࣺ࣬ࣾ((QuestObject)var5) && ㅤࣱࣱ࣬.ㅤࣦࣵࣥ(var1, (QuestObject)var5)) {
                    ㅤࣦࣵࣥ(var9, var5, System.currentTimeMillis());
                }

                ㅤ࣮࣭ࣺ(var2, var5);
                if (ㅤࣱࣱ࣬.ㅤࣺ࣬ࣾ(var1, var5, System.currentTimeMillis())) {
                    ObjectList var10 = var5.ㅤࣩ࣭ࣨ();

                    for (int var11 = 0; var11 < var10.size(); var11++) {
                        Task var12;
                        if ((var12 = (Task)var10.get(var11)).ㅤࣦࣨࣻ() && !var1.ㅤࣺ࣬ࣾ(var12)) {
                            var12.ㅤࣺ࣬ࣾ(var2);
                        }
                    }
                }
            }

            ㅤࣦࣵࣥ(var9);
            ㅤࣦࣵࣥ(var2);
        }
    }

    public static void ㅤࣦࣵࣥ(ㅤࣦࣩࣻ.ㅤࣩࣸࣻ var0, QuestObject var1) {
        long var2 = System.currentTimeMillis();
        switch (var1) {
            case Task var10:
                ㅤࣦࣵࣥ(var0, var10, var10.ㅤ࣮࣭ࣺ());
                return;
            case Quest var9:
                ㅤࣺ࣬ࣾ(var0, var9, var2);
                return;
            case QuestChapter var8:
                ㅤࣺ࣬ࣾ(var0, var8, var2);
                return;
            case QuestBookSettings var6:
                ㅤࣦࣵࣥ(var0, var6, var2);
                ObjectList var7 = QuestBook.chapters();

                for (int var11 = 0; var11 < var7.size(); var11++) {
                    ㅤࣺ࣬ࣾ(var0, (QuestChapter)var7.get(var11), var2);
                }
            default:
        }
    }

    private static void ㅤࣦࣵࣥ(ㅤࣦࣩࣻ.ㅤࣩࣸࣻ var0, QuestObject var1, long var2) {
        ㅤࣱࣤࣸ var4;
        if (!(var4 = var0.ㅤࣺ࣬ࣾ).ㅤࣺ࣬ࣾ()) {
            ㅤࣦࣵࣥ(var4, var1, var2);
            if (!var4.ㅤࣺ࣬ࣾ(var1)) {
                ㅤࣦࣵࣥ(var4, ㅤ࣮ࣣ࣪.ㅤࣺ࣬ࣾ(var1, var2));
            }
        }
    }

    private static void ㅤࣺ࣬ࣾ(ㅤࣦࣩࣻ.ㅤࣩࣸࣻ var0, QuestChapter var1, long var2) {
        ㅤࣦࣵࣥ(var0, (QuestObject)var1, (long)var2);
        ObjectList var5 = var1.ㅤࣹࣳࣷ();

        for (int var4 = 0; var4 < var5.size(); var4++) {
            ㅤࣺ࣬ࣾ(var0, (Quest)var5.get(var4), var2);
        }
    }

    private static void ㅤࣺ࣬ࣾ(ㅤࣦࣩࣻ.ㅤࣩࣸࣻ var0, Quest var1, long var2) {
        ㅤࣦࣵࣥ(var0, (QuestObject)var1, (long)var2);
        ObjectList var5 = var1.ㅤࣩ࣭ࣨ();

        for (int var3 = 0; var3 < var5.size(); var3++) {
            Task var4 = (Task)var5.get(var3);
            ㅤࣦࣵࣥ(var0, var4, var4.ㅤ࣮࣭ࣺ());
        }

        ㅤ࣮࣭ࣺ(var0, var1);
    }

    public static void ㅤࣦࣵࣥ(ㅤࣦࣩࣻ.ㅤࣩࣸࣻ var0, Quest var1) {
        ObjectArrayList var2 = new ObjectArrayList();
        ObjectArrayList var3 = new ObjectArrayList();
        ReferenceOpenHashSet var4 = new ReferenceOpenHashSet();
        var3.push(var1);

        while (!var3.isEmpty()) {
            var1 = (QuestObject)var3.pop();
            if (var4.add(var1)) {
                var2.add(var1);
                if (var1 instanceof Quest) {
                    Quest var5;
                    ObjectList var8 = (var5 = var1).ㅤࣶࣾࣷ();

                    for (int var10 = 0; var10 < var8.size(); var10++) {
                        QuestObject var6 = (QuestObject)var8.get(var10);
                        Task var12;
                        var3.push(var6 instanceof Task ? (var12 = (Task)var6).ㅤ࣬ࣻࣤ() : var6);
                    }
                }
            }
        }

        for (int var9 = var2.size() - 1; var9 >= 0; var9--) {
            QuestObject var11 = (QuestObject)var2.get(var9);
            if (!var0.ㅤࣺ࣬ࣾ.ㅤࣺ࣬ࣾ(var11)) {
                ㅤࣦࣵࣥ(var0, var11);
            }
        }
    }

    public static void ㅤࣺ࣬ࣾ(ㅤࣦࣩࣻ.ㅤࣩࣸࣻ var0, Quest var1) {
        ObjectArrayList var2 = new ObjectArrayList();
        ReferenceOpenHashSet var3 = new ReferenceOpenHashSet();
        var2.add(var1);
        var3.add(var1);

        for (int var7 = 0; var7 < var2.size(); var7++) {
            ObjectList var4 = ((Quest)var2.get(var7)).ㅤ࣬ࣻࣤ();

            for (int var5 = 0; var5 < var4.size(); var5++) {
                Quest var6 = (Quest)var4.get(var5);
                if (var3.add(var6)) {
                    var2.add(var6);
                }
            }
        }

        for (int var8 = var2.size() - 1; var8 >= 0; var8--) {
            ㅤࣺ࣬ࣾ(var0, (QuestObject)var2.get(var8));
        }
    }

    public static void ㅤࣺ࣬ࣾ(ㅤࣦࣩࣻ.ㅤࣩࣸࣻ var0, QuestObject var1) {
        UUID var2 = var0.ㅤࣦࣵࣥ.getUUID();
        switch (var1) {
            case Task var9:
                ㅤࣦࣵࣥ(var0, var9, 0L);
                return;
            case Quest var8:
                ㅤࣦࣵࣥ(var0, var8, var2, true);
                return;
            case QuestChapter var7:
                ㅤࣦࣵࣥ(var0, var7, var2);
                return;
            case QuestBookSettings var5:
                ㅤࣦࣵࣥ(var0.ㅤࣺ࣬ࣾ, var5);
                ObjectList var6 = QuestBook.chapters();

                for (int var10 = 0; var10 < var6.size(); var10++) {
                    ㅤࣦࣵࣥ(var0, (QuestChapter)var6.get(var10), var2);
                }
            default:
        }
    }

    private static void ㅤࣦࣵࣥ(ㅤࣱࣤࣸ var0, QuestObject var1) {
        if (!var0.ㅤࣺ࣬ࣾ()) {
            if (var0.ㅤࣦࣵࣥ(var1)) {
                ㅤࣦࣵࣥ(var0, ㅤ࣮ࣣ࣪.ㅤࣦࣵࣥ(var1));
            }

            if (var0.ㅤࣺ࣬ࣾ(var1)) {
                ㅤࣦࣵࣥ(var0, ㅤ࣮ࣣ࣪.ㅤࣺ࣬ࣾ(var1));
            }
        }
    }

    private static void ㅤࣦࣵࣥ(ㅤࣦࣩࣻ.ㅤࣩࣸࣻ var0, QuestChapter var1, UUID var2) {
        ㅤࣦࣵࣥ(var0.ㅤࣺ࣬ࣾ, var1);
        ObjectList var4 = var1.ㅤࣹࣳࣷ();

        for (int var3 = 0; var3 < var4.size(); var3++) {
            ㅤࣦࣵࣥ(var0, (Quest)var4.get(var3), var2, false);
        }
    }

    private static void ㅤࣦࣵࣥ(ㅤࣦࣩࣻ.ㅤࣩࣸࣻ var0, Quest var1, UUID var2, boolean var3) {
        ㅤࣱࣤࣸ var4 = var0.ㅤࣺ࣬ࣾ;
        if (!var0.ㅤࣺ࣬ࣾ.ㅤࣺ࣬ࣾ()) {
            ㅤࣦࣵࣥ(var4, (QuestObject)var1);
            ObjectList var5 = var1.ㅤࣩ࣭ࣨ();

            for (int var6 = 0; var6 < var5.size(); var6++) {
                ㅤࣦࣵࣥ(var0, (Task)var5.get(var6), 0L);
            }

            ObjectList var9 = var1.ㅤ࣬ࣾࣨ();

            for (int var7 = 0; var7 < var9.size(); var7++) {
                Reward var8 = (Reward)var9.get(var7);
                if (var4.ㅤࣦࣵࣥ(var2, var8)) {
                    ㅤࣦࣵࣥ(var4, ㅤ࣮ࣣ࣪.ㅤࣺ࣬ࣾ(var8, var2));
                }
            }

            if (var3 && var4.ㅤࣺ࣬ࣾ(var1) != 0L) {
                ㅤࣦࣵࣥ(var4, ㅤ࣮ࣣ࣪.ㅤࣦࣵࣥ(var1, 0L));
            }
        }
    }

    public static boolean ㅤࣦࣵࣥ(ㅤࣱࣤࣸ var0, boolean var1) {
        if (var0.ㅤࣺ࣬ࣾ() == var1) {
            return false;
        }

        ㅤࣦࣵࣥ(var0, ㅤ࣮ࣣ࣪.ㅤࣦࣵࣥ(var1));
        return true;
    }

    public static boolean ㅤࣺ࣬ࣾ(ㅤࣱࣤࣸ var0, boolean var1) {
        if (var0.ㅤ࣮࣭ࣺ() == var1) {
            return false;
        }

        ㅤࣦࣵࣥ(var0, ㅤ࣮ࣣ࣪.ㅤࣺ࣬ࣾ(var1));
        return true;
    }

    public static void ㅤࣦࣵࣥ(ㅤࣱࣤࣸ var0, UUID var1, Quest var2, boolean var3) {
        if (var0.ㅤࣦࣵࣥ(var1).ㅤࣦࣵࣥ(var2) != var3) {
            ㅤࣦࣵࣥ(var0, ㅤ࣮ࣣ࣪.ㅤࣦࣵࣥ(var1, var2, var3));
        }
    }

    public static void ㅤࣦࣵࣥ(ㅤࣱࣤࣸ var0, UUID var1, boolean var2) {
        if (var0.ㅤࣦࣵࣥ(var1).ㅤࣺ࣬ࣾ() != var2) {
            ㅤࣦࣵࣥ(var0, ㅤ࣮ࣣ࣪.ㅤࣦࣵࣥ(var1, var2));
        }
    }

    public static void ㅤࣦࣵࣥ(ㅤࣱࣤࣸ var0, ㅤࣱࣤࣸ var1, @Nullable UUID var2) {
        ㅤࣦࣵࣥ(var1, var0.ㅤ࣭ࣤࣳ(), var2);
    }

    public static void ㅤࣦࣵࣥ(ㅤࣱࣤࣸ var0, ㅤࣱࣤࣸ var1, @Nullable ServerPlayer var2) {
        ㅤࣦࣵࣥ(var1, var1.ㅤࣦࣵࣥ(var0), var2 == null ? null : var2.getUUID());
        if (var2 != null) {
            ㅤࣦࣩࣻ.ㅤࣩࣸࣻ var3 = ㅤࣦࣵࣥ(var2, var1, (byte)1);
            ObjectList var4 = QuestBook.ㅤࣥࣼࣷ();

            for (int var5 = 0; var5 < var4.size(); var5++) {
                ㅤ࣮࣭ࣺ(var3, (Quest)var4.get(var5));
            }

            ㅤࣦࣵࣥ(var3);
        }
    }

    public static void ㅤࣺ࣬ࣾ(ㅤࣱࣤࣸ var0, ㅤࣱࣤࣸ var1, UUID var2) {
        ㅤࣦࣵࣥ(var1, var1.ㅤࣦࣵࣥ(var0, var2), var2);
    }

    private static void ㅤࣦࣵࣥ(ㅤࣱࣤࣸ var0, ObjectList<ㅤ࣮ࣣ࣪> var1, @Nullable UUID var2) {
        boolean var3 = false;
        ㅤࣹࣳࣷ = true;
        ㅤࣲ࣯ࣣ = var2;

        for (int var5 = 0; var5 < var1.size(); var5++) {
            ㅤ࣮ࣣ࣪ var4 = (ㅤ࣮ࣣ࣪)var1.get(var5);
            var3 |= var4.ㅤࣦࣵࣥ() == 2 && !var0.ㅤ࣮࣭ࣺ(var4.ㅤࣺ࣬ࣾ());
            ㅤࣦࣵࣥ(var0, var4);
        }

        ㅤࣹࣳࣷ = false;
        ㅤࣲ࣯ࣣ = null;
        if (var3) {
            ㅤ࣪࣫ࣻ.ㅤࣦࣵࣥ(var0);
        }
    }

    static final class ㅤ࣯ࣩࣥ {
        final ㅤࣱࣤࣸ ㅤࣦࣵࣥ;
        final ObjectArrayList<ㅤ࣮ࣣ࣪> ㅤࣺ࣬ࣾ = new ObjectArrayList();
        final IntArrayList ㅤ࣮࣭ࣺ = new IntArrayList();
        final ObjectArrayList<ServerPlayer> ㅤࣦࣨࣻ = new ObjectArrayList();
        boolean ㅤ࣯ࣴ࣪;
        boolean ㅤࣱࣳࣥ;

        ㅤ࣯ࣩࣥ(ㅤࣱࣤࣸ var1) {
            this.ㅤࣦࣵࣥ = var1;
        }

        void ㅤࣦࣵࣥ() {
            boolean var1 = this.ㅤࣺ࣬ࣾ.size() > 256;
            this.ㅤࣺ࣬ࣾ.clear();
            if (var1) {
                this.ㅤࣺ࣬ࣾ.trim(256);
            }

            this.ㅤ࣮࣭ࣺ.clear();
            this.ㅤࣦࣨࣻ.clear();
            this.ㅤ࣯ࣴ࣪ = false;
            this.ㅤࣱࣳࣥ = false;
        }
    }

    static final class ㅤࣩࣸࣻ implements ㅤࣳࣷࣼ, ㅤ࣭ࣣࣷ {
        ServerPlayer ㅤࣦࣵࣥ;
        ㅤࣱࣤࣸ ㅤࣺ࣬ࣾ;
        byte ㅤ࣮࣭ࣺ;
        QuestLedger.Source ㅤࣦࣨࣻ = QuestLedger.Source.DETECT;
        @Nullable
        public UUID ㅤ࣯ࣴ࣪;

        @Override
        public ㅤࣱࣤࣸ ㅤࣺ࣬ࣾ() {
            return this.ㅤࣺ࣬ࣾ;
        }

        @Override
        public ServerPlayer ㅤࣦࣵࣥ() {
            return this.ㅤࣦࣵࣥ;
        }

        @Override
        public boolean ㅤࣦࣵࣥ(Task var1) {
            return ㅤࣱࣱ࣬.ㅤࣦࣵࣥ(this.ㅤࣺ࣬ࣾ, var1, System.currentTimeMillis());
        }

        @Override
        public void ㅤࣦࣵࣥ(Task var1, long var2) {
            ㅤࣦࣩࣻ.ㅤࣦࣵࣥ(this, var1, var2);
        }

        @Override
        public void ㅤࣺ࣬ࣾ(Task var1, long var2) {
            long var4 = this.ㅤࣺ࣬ࣾ.ㅤࣦࣵࣥ(var1);
            long var6 = var2 > 0L && var4 > 9223372036854775807L - var2 ? 9223372036854775807L : var4 + var2;
            ㅤࣦࣩࣻ.ㅤࣦࣵࣥ(this, var1, var6);
        }

        @Override
        public void ㅤࣦࣵࣥ(ItemStack var1) {
            QuestServer.ㅤࣦࣵࣥ(this.ㅤࣦࣵࣥ.getUUID(), var1);
        }

        @Override
        public void ㅤࣦࣵࣥ(ItemStack var1, Component var2) {
            QuestNetwork.ㅤࣦࣵࣥ(this.ㅤࣦࣵࣥ, var1, var2);
        }

        @Override
        public String ㅤ࣮࣭ࣺ() {
            return ㅤࣲ࣯ࣣ.ㅤࣦࣵࣥ(this.ㅤࣺ࣬ࣾ.ㅤࣦࣵࣥ(), this.ㅤࣦࣵࣥ);
        }

        @Override
        public String ㅤࣦࣨࣻ() {
            return ㅤࣲ࣯ࣣ.ㅤࣺ࣬ࣾ(this.ㅤࣺ࣬ࣾ.ㅤࣦࣵࣥ(), this.ㅤࣦࣵࣥ);
        }

        @Override
        public int ㅤ࣯ࣴ࣪() {
            return ㅤࣲ࣯ࣣ.ㅤ࣮࣭ࣺ(this.ㅤࣺ࣬ࣾ.ㅤࣦࣵࣥ());
        }

        @Override
        public int ㅤࣱࣳࣥ() {
            return ㅤࣲ࣯ࣣ.ㅤࣺ࣬ࣾ(this.ㅤࣺ࣬ࣾ.ㅤࣦࣵࣥ()).size();
        }
    }
}
