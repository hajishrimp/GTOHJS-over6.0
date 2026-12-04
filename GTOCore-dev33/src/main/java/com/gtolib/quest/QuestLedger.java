package com.gtolib.quest;

import com.gto.datasynclib.datastream.codec.ByteBufCodecs;
import com.gto.datasynclib.datastream.codec.StreamCodec;
import com.gto.fastcollection.fastutil.O2OOpenCacheHashMap;
import com.gto.fastcollection.fastutil.OpenCacheHashSet;
import com.gtolib.GTOCore;
import com.gtolib.ㅤࣰࣣࣥ;
import com.gtolib.ㅤࣱࣤࣸ;
import com.gtolib.ㅤࣦࣧࣷ;
import com.gtolib.ㅤ࣪ࣸࣤ;
import com.gtolib.ㅤ࣮ࣣ࣪;
import com.gtolib.ㅤࣩࣸࣤ;
import com.gtolib.ㅤࣺ࣭ࣽ;
import com.gtolib.ㅤࣣࣾࣽ;
import com.gtolib.api.quest.Quest;
import com.gtolib.api.quest.QuestBook;
import com.gtolib.api.quest.QuestObject;
import com.gtolib.api.quest.reward.Reward;
import com.gtolib.api.quest.task.ItemTask;
import com.gtolib.api.quest.task.Task;
import io.netty.buffer.Unpooled;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.ObjectList;
import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import it.unimi.dsi.fastutil.objects.Object2ObjectMap.Entry;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;
import java.util.UUID;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import net.minecraft.Util;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.MinecraftServer;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.ApiStatus.ScheduledForRemoval;

public final class QuestLedger implements ㅤࣺ࣭ࣽ.ㅤࣩࣸࣻ {
    public static final ㅤࣺ࣭ࣽ.ㅤࣩࣶࣤ<QuestLedger> ㅤࣦࣵࣥ = ㅤࣺ࣭ࣽ.ㅤࣦࣵࣥ("quest_ledger", QuestLedger::new);
    private static final int ㅤࣱࣾࣧ = 2;
    private static final int ㅤࣰࣶࣷ = 16;
    static final byte[] ㅤࣩ࣭ࣨ = new byte[16];
    private static final ObjectArrayList<QuestLedger.ㅤ࣯ࣩࣥ> ㅤ࣬ࣾࣨ = new ObjectArrayList(0);
    public static final byte ㅤࣺ࣬ࣾ = 0;
    public static final byte ㅤ࣮࣭ࣺ = 1;
    public static final byte ㅤࣦࣨࣻ = 2;
    public static final byte ㅤ࣯ࣴ࣪ = 3;
    public static final byte ㅤࣱࣳࣥ = 4;
    public static final byte ㅤࣥࣼࣷ = 5;
    public static final byte ㅤࣹࣳࣷ = 6;
    public static final byte ㅤࣲ࣯ࣣ = 7;
    public static final byte ㅤࣲࣦࣻ = 8;
    public static final byte ㅤ࣭ࣤࣳ = 9;
    public static final byte ㅤࣰࣥࣳ = 10;
    public static final byte ㅤ࣭ࣩࣶ = 11;
    public static final byte ㅤࣹࣦ࣪ = 12;
    public static final byte ㅤࣲࣶࣥ = 13;
    public static final byte ㅤࣩࣴࣻ = 14;
    public static final byte ㅤ࣮ࣽࣨ = 15;
    public static final byte ㅤࣹ࣪ࣵ = 16;
    public static final byte ㅤ࣫ࣼࣴ = 17;
    private static final StreamCodec<FriendlyByteBuf, QuestLedger.ㅤࣺࣾࣴ> ㅤࣲ࣮ࣤ = StreamCodec.composite(
        ByteBufCodecs.BYTE,
        QuestLedger.ㅤࣺࣾࣴ::kind,
        ByteBufCodecs.VAR_INT,
        QuestLedger.ㅤࣺࣾࣴ::team,
        ByteBufCodecs.VAR_INT,
        QuestLedger.ㅤࣺࣾࣴ::key,
        ByteBufCodecs.VAR_INT,
        QuestLedger.ㅤࣺࣾࣴ::subject,
        ByteBufCodecs.VAR_INT,
        QuestLedger.ㅤࣺࣾࣴ::actor,
        ByteBufCodecs.BYTE,
        QuestLedger.ㅤࣺࣾࣴ::source,
        ByteBufCodecs.VAR_LONG,
        QuestLedger.ㅤࣺࣾࣴ::gameTime,
        ByteBufCodecs.LONG,
        QuestLedger.ㅤࣺࣾࣴ::realTime,
        ByteBufCodecs.VAR_LONG,
        QuestLedger.ㅤࣺࣾࣴ::day,
        ByteBufCodecs.VAR_LONG,
        QuestLedger.ㅤࣺࣾࣴ::playtime,
        ByteBufCodecs.byteArray(16),
        QuestLedger.ㅤࣺࣾࣴ::tag,
        QuestLedger.ㅤࣺࣾࣴ::new
    );
    @Deprecated(since = "0.6.0", forRemoval = true)
    @ScheduledForRemoval(inVersion = "0.7.0")
    private static final StreamCodec<FriendlyByteBuf, QuestLedger.ㅤࣺࣾࣴ> ㅤࣶࣵࣤ = StreamCodec.composite(
        ByteBufCodecs.BYTE,
        QuestLedger.ㅤࣺࣾࣴ::kind,
        ByteBufCodecs.VAR_INT,
        QuestLedger.ㅤࣺࣾࣴ::team,
        ByteBufCodecs.VAR_INT,
        QuestLedger.ㅤࣺࣾࣴ::key,
        ByteBufCodecs.VAR_INT,
        QuestLedger.ㅤࣺࣾࣴ::subject,
        ByteBufCodecs.VAR_INT,
        QuestLedger.ㅤࣺࣾࣴ::actor,
        ByteBufCodecs.BYTE,
        QuestLedger.ㅤࣺࣾࣴ::source,
        ByteBufCodecs.VAR_LONG,
        QuestLedger.ㅤࣺࣾࣴ::gameTime,
        ByteBufCodecs.LONG,
        QuestLedger.ㅤࣺࣾࣴ::realTime,
        ByteBufCodecs.byteArray(16),
        QuestLedger.ㅤࣺࣾࣴ::tag,
        (var0, var1, var2, var3, var4, var5, var6, var7, var8) -> new QuestLedger.ㅤࣺࣾࣴ(var0, var1, var2, var3, var4, var5, var6, var7, 0L, 0L, var8)
    );
    private static final StreamCodec<FriendlyByteBuf, QuestLedger.ㅤࣩࣻࣤ> ㅤࣲࣦࣵ = ㅤࣦࣵࣥ(ㅤࣲ࣮ࣤ);
    @Deprecated(since = "0.6.0", forRemoval = true)
    @ScheduledForRemoval(inVersion = "0.7.0")
    private static final StreamCodec<FriendlyByteBuf, QuestLedger.ㅤࣩࣻࣤ> ㅤࣶࣾࣷ = ㅤࣦࣵࣥ(ㅤࣶࣵࣤ);
    private byte[] ㅤ࣬ࣻࣤ;
    private final ObjectArrayList<QuestLedger.ㅤ࣯ࣩࣥ> ㅤࣶࣻࣧ = new ObjectArrayList();
    private final BitSet ㅤࣳࣥࣸ = new BitSet();
    private final O2OOpenCacheHashMap<UUID, O2OOpenCacheHashMap<String, QuestLedger.ㅤࣩࣶࣤ>> ㅤࣺ࣪ࣼ = new O2OOpenCacheHashMap();
    private final O2OOpenCacheHashMap<UUID, ObjectArrayList<QuestLedger.ㅤ࣯ࣩࣥ>> ㅤࣶࣹࣳ = new O2OOpenCacheHashMap();
    private final O2OOpenCacheHashMap<UUID, OpenCacheHashSet<String>> ㅤ࣯࣫ࣼ = new O2OOpenCacheHashMap();
    private final FriendlyByteBuf ㅤࣣࣻ࣬ = new FriendlyByteBuf(Unpooled.buffer(256));
    @Nullable
    private Mac ㅤࣩࣨࣴ;
    private long ㅤ࣮࣮ࣷ;

    private static StreamCodec<FriendlyByteBuf, QuestLedger.ㅤࣩࣻࣤ> ㅤࣦࣵࣥ(StreamCodec<FriendlyByteBuf, QuestLedger.ㅤࣺࣾࣴ> var0) {
        return StreamCodec.composite(
            ByteBufCodecs.byteArray(16),
            QuestLedger.ㅤࣩࣻࣤ::salt,
            ByteBufCodecs.collection(ObjectArrayList::new, ByteBufCodecs.STRING_UTF8),
            QuestLedger.ㅤࣩࣻࣤ::keys,
            ByteBufCodecs.collection(ObjectArrayList::new, ByteBufCodecs.UUID),
            QuestLedger.ㅤࣩࣻࣤ::ids,
            ByteBufCodecs.collection(ObjectArrayList::new, var0),
            QuestLedger.ㅤࣩࣻࣤ::rows,
            QuestLedger.ㅤࣩࣻࣤ::new
        );
    }

    private QuestLedger() {
    }

    static void ㅤ࣮࣭ࣺ() {
    }

    @Nullable
    private static QuestLedger ㅤࣹࣳࣷ() {
        QuestLedger var0;
        return (var0 = ㅤࣺ࣭ࣽ.ㅤࣦࣵࣥ(ㅤࣦࣵࣥ)) != null && var0.ㅤࣩࣨࣴ != null ? var0 : null;
    }

    static void ㅤࣦࣵࣥ(MinecraftServer var0, ㅤࣣࣾࣽ var1, long var2) {
        QuestLedger var4;
        if ((var4 = ㅤࣺ࣭ࣽ.ㅤࣦࣵࣥ(ㅤࣦࣵࣥ)) != null && var1.ㅤࣺ࣬ࣾ) {
            if (var4.ㅤ࣬ࣻࣤ == null) {
                var4.ㅤ࣬ࣻࣤ = new byte[16];
                new SecureRandom().nextBytes(var4.ㅤ࣬ࣻࣤ);
            }

            var4.ㅤࣩࣨࣴ = ㅤࣦࣵࣥ(var0.getWorldData().worldGenOptions().seed(), var4.ㅤ࣬ࣻࣤ);
            var4.ㅤࣦࣵࣥ(var1, var2);
            QuestMilestones.ㅤࣦࣵࣥ(var2);
            QuestLedger.ㅤ࣮ࣤ࣪ var5;
            if ((var5 = var4.ㅤࣲ࣯ࣣ()).playtime() > 0) {
                GTOCore.LOGGER.error("[\u4efb\u52a1] \u961f\u4f0d\u6e38\u620f\u65f6\u957f\u8bb0\u5f55\u88ab\u4fee\u6539 {} \u6b21", var5.playtime());
            }

            if (var5.ㅤࣦࣵࣥ()) {
                GTOCore.LOGGER.info("[\u4efb\u52a1] \u8bb0\u5f55\u94fe\u6821\u9a8c\u901a\u8fc7\uff1a{} \u6761\u8bb0\u5f55", var5.entries());
            } else {
                GTOCore.LOGGER
                    .error(
                        "[\u4efb\u52a1] \u8bb0\u5f55\u94fe\u6821\u9a8c\u53d1\u73b0\u5b58\u6863\u88ab\u4fee\u6539\uff1a\u7b7e\u540d\u4e0d\u7b26 {} \u6761\uff0c\u8bb0\u5f55\u88ab\u622a\u65ad {} \u6b21\uff0c\u8fdb\u5ea6\u5b58\u6863\u91cc\u65e0\u8bb0\u5f55\u6765\u6e90\u7684\u5b8c\u6210\u6216\u9886\u5956 {} \u9879",
                        new Object[]{var5.broken() + var5.unsigned(), var5.truncated(), var5.forged()}
                    );
            }
        }
    }

    public static QuestLedger.ㅤࣩࣸࣻ ㅤࣦࣨࣻ() {
        QuestLedger var0;
        return (var0 = ㅤࣹࣳࣷ()) != null && !var0.ㅤࣶࣻࣧ.isEmpty()
            ? new QuestLedger.ㅤࣩࣸࣻ(var0.ㅤࣶࣻࣧ.size(), ((QuestLedger.ㅤ࣯ࣩࣥ)var0.ㅤࣶࣻࣧ.top()).tag())
            : QuestLedger.ㅤࣩࣸࣻ.ㅤࣦࣵࣥ;
    }

    public static void ㅤࣦࣵࣥ(ㅤࣱࣤࣸ var0, ㅤ࣮ࣣ࣪ var1, @Nullable UUID var2, QuestLedger.Source var3) {
        QuestLedger var4;
        if ((var4 = ㅤࣹࣳࣷ()) != null) {
            UUID var6 = Util.NIL_UUID;
            QuestObject var7 = null;
            int var5;
            String var9;
            switch (var1.ㅤࣦࣵࣥ()) {
                case 2:
                case 4:
                    if (!((var7 = QuestBook.ㅤࣦࣵࣥ(var1.ㅤࣺ࣬ࣾ())) instanceof Task) && !(var7 instanceof Quest)) {
                        return;
                    }

                    boolean var12 = var0.ㅤ࣮࣭ࣺ(var1.ㅤࣺ࣬ࣾ());
                    if (var1.ㅤࣦࣵࣥ() == 2) {
                        if (var12) {
                            return;
                        }
                    } else if (!var12) {
                        return;
                    }

                    var5 = var1.ㅤࣦࣵࣥ() == 2 ? 0 : 1;
                    var9 = var7.key();
                    break;
                case 3:
                case 7:
                case 8:
                default:
                    return;
                case 5:
                case 6:
                    ObjectList var8 = QuestBook.ㅤࣲ࣯ࣣ();
                    if (var1.ㅤࣺ࣬ࣾ() < 0 || var1.ㅤࣺ࣬ࣾ() >= var8.size()) {
                        return;
                    }

                    var6 = var1.ㅤ࣯ࣴ࣪();
                    boolean var10 = Util.NIL_UUID.equals(var6) ? var0.ㅤࣦࣨࣻ(var1.ㅤࣺ࣬ࣾ()) : var0.ㅤࣦࣵࣥ(var6, var1.ㅤࣺ࣬ࣾ());
                    if (var1.ㅤࣦࣵࣥ() == 5) {
                        if (var10) {
                            return;
                        }
                    } else if (!var10) {
                        return;
                    }

                    var5 = var1.ㅤࣦࣵࣥ() == 5 ? 2 : 3;
                    var9 = ((Reward)var8.get(var1.ㅤࣺ࣬ࣾ())).ㅤࣱࣾࣧ();
                    break;
                case 9:
                    if (var0.ㅤࣺ࣬ࣾ() == var1.ㅤࣦࣨࣻ()) {
                        return;
                    }

                    var5 = var1.ㅤࣦࣨࣻ() ? 4 : 5;
                    var9 = "";
                    break;
                case 10:
                    if (var0.ㅤ࣮࣭ࣺ() == var1.ㅤࣦࣨࣻ()) {
                        return;
                    }

                    var5 = var1.ㅤࣦࣨࣻ() ? 6 : 7;
                    var9 = "";
            }

            QuestLedger.Source var13 = var3.ㅤࣦࣵࣥ(var7);
            var4.ㅤࣦࣵࣥ((byte)var5, var0.ㅤࣦࣵࣥ(), var9, var6, var2, var13, QuestServer.ㅤ࣯ࣴ࣪());
            Quest var11;
            if (var5 == 0 && var7 instanceof Quest && (var11 = (Quest)var7).ㅤࣣࣸࣴ()) {
                QuestMilestones.ㅤࣦࣵࣥ(var0.ㅤࣦࣵࣥ(), QuestMilestones.ㅤࣦࣵࣥ(var11), var2, var13);
            }
        }
    }

    @Nullable
    static byte[] ㅤࣦࣵࣥ(byte[] var0) {
        QuestLedger var1;
        if ((var1 = ㅤࣹࣳࣷ()) == null) {
            return null;
        }

        Mac var2;
        (var2 = var1.ㅤࣩࣨࣴ).update("gto/playtime/1".getBytes(StandardCharsets.UTF_8));
        var2.update(var0);
        return Arrays.copyOf(var2.doFinal(), 16);
    }

    static boolean ㅤ࣯ࣴ࣪() {
        QuestLedger var0;
        if ((var0 = ㅤࣹࣳࣷ()) == null) {
            return false;
        }

        for (int var1 = 0; var1 < var0.ㅤࣶࣻࣧ.size(); var1++) {
            if (((QuestLedger.ㅤ࣯ࣩࣥ)var0.ㅤࣶࣻࣧ.get(var1)).kind == 16 && !var0.ㅤࣳࣥࣸ.get(var1)) {
                return true;
            }
        }

        return false;
    }

    static void ㅤࣦࣵࣥ(boolean var0, long var1) {
        QuestLedger var3;
        if ((var3 = ㅤࣹࣳࣷ()) != null) {
            var3.ㅤࣦࣵࣥ((byte)(var0 ? 17 : 16), Util.NIL_UUID, "playtime", Util.NIL_UUID, Util.NIL_UUID, QuestLedger.Source.VERIFY, var1);
        }
    }

    static boolean ㅤࣦࣵࣥ(UUID var0, String var1) {
        QuestLedger var2;
        OpenCacheHashSet var3;
        return (var2 = ㅤࣺ࣭ࣽ.ㅤࣦࣵࣥ(ㅤࣦࣵࣥ)) == null ? true : (var3 = (OpenCacheHashSet)var2.ㅤ࣯࣫ࣼ.get(var0)) != null && var3.contains(var1);
    }

    static void ㅤࣦࣵࣥ(UUID var0, String var1, String var2, @Nullable UUID var3, QuestLedger.Source var4, long var5, long var7, long var9) {
        QuestLedger var11;
        if ((var11 = ㅤࣹࣳࣷ()) != null) {
            OpenCacheHashSet var12;
            if ((var12 = (OpenCacheHashSet)var11.ㅤ࣯࣫ࣼ.get(var0)) == null || !var12.contains(var2)) {
                var11.ㅤࣦࣵࣥ((byte)15, var0, var1, var3 == null ? Util.NIL_UUID : var3, var3, var4, var9, var5, var7);
            }
        }
    }

    static ObjectArrayList<QuestLedger.ㅤ࣯ࣩࣥ> ㅤࣦࣵࣥ(UUID var0) {
        QuestLedger var1;
        if ((var1 = ㅤࣺ࣭ࣽ.ㅤࣦࣵࣥ(ㅤࣦࣵࣥ)) == null) {
            return ㅤ࣬ࣾࣨ;
        }

        ObjectArrayList var2;
        return (var2 = (ObjectArrayList)var1.ㅤࣶࣹࣳ.get(var0)) == null ? ㅤ࣬ࣾࣨ : var2;
    }

    @Nullable
    public static QuestLedger.ㅤࣩࣶࣤ ㅤࣺ࣬ࣾ(UUID var0, String var1) {
        QuestLedger var2;
        if ((var2 = ㅤࣺ࣭ࣽ.ㅤࣦࣵࣥ(ㅤࣦࣵࣥ)) == null) {
            return null;
        }

        O2OOpenCacheHashMap var3;
        return (var3 = (O2OOpenCacheHashMap)var2.ㅤࣺ࣪ࣼ.get(var0)) == null ? null : (QuestLedger.ㅤࣩࣶࣤ)var3.get(var1);
    }

    @Nullable
    public static O2OOpenCacheHashMap<String, QuestLedger.ㅤࣩࣶࣤ> ㅤࣺ࣬ࣾ(UUID var0) {
        QuestLedger var1;
        return (var1 = ㅤࣺ࣭ࣽ.ㅤࣦࣵࣥ(ㅤࣦࣵࣥ)) == null ? null : (O2OOpenCacheHashMap)var1.ㅤࣺ࣪ࣼ.get(var0);
    }

    public static ObjectArrayList<QuestLedger.ㅤ࣯ࣩࣥ> ㅤࣱࣳࣥ() {
        QuestLedger var0;
        return (var0 = ㅤࣺ࣭ࣽ.ㅤࣦࣵࣥ(ㅤࣦࣵࣥ)) == null ? ㅤ࣬ࣾࣨ : var0.ㅤࣶࣻࣧ;
    }

    @Nullable
    static QuestLedger.ㅤ࣮ࣤ࣪ ㅤࣥࣼࣷ() {
        QuestLedger var0 = ㅤࣹࣳࣷ();
        ㅤࣣࣾࣽ var1 = QuestServer.ㅤࣦࣨࣻ();
        if (var0 != null && var1 != null && var1.ㅤࣺ࣬ࣾ) {
            var0.ㅤࣦࣵࣥ(var1, QuestServer.ㅤ࣯ࣴ࣪());
            return var0.ㅤࣲ࣯ࣣ();
        } else {
            return null;
        }
    }

    private QuestLedger.ㅤ࣮ࣤ࣪ ㅤࣲ࣯ࣣ() {
        int var1 = 0;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        OpenCacheHashSet var10 = new OpenCacheHashSet();

        for (int var11 = 0; var11 < this.ㅤࣶࣻࣧ.size(); var11++) {
            QuestLedger.ㅤ࣯ࣩࣥ var12;
            switch ((var12 = (QuestLedger.ㅤ࣯ࣩࣥ)this.ㅤࣶࣻࣧ.get(var11)).kind) {
                case 8:
                case 9:
                    var8++;
                    break;
                case 10:
                case 11:
                    var3++;
                    break;
                case 12:
                    var1++;
                    break;
                case 13:
                    var2++;
                    break;
                case 14:
                    var4++;
                case 15:
                case 16:
                default:
                    break;
                case 17:
                    var9++;
            }

            if (var12.source == QuestLedger.Source.COMMAND && !this.ㅤࣳࣥࣸ.get(var11)) {
                switch (var12.kind) {
                    case 0:
                        var5++;
                        break;
                    case 1:
                        var6++;
                        break;
                    case 2:
                    case 3:
                    default:
                        continue;
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                        var7++;
                }

                var10.add(var12.actor);
            }
        }

        int var14 = 0;
        OpenCacheHashSet var15 = this.ㅤࣲࣦࣻ();

        for (int var13 = this.ㅤࣳࣥࣸ.nextSetBit(0); var13 >= 0; var13 = this.ㅤࣳࣥࣸ.nextSetBit(var13 + 1)) {
            if (!var15.contains(String.valueOf(var13))) {
                var14++;
            }
        }

        return new QuestLedger.ㅤ࣮ࣤ࣪(this.ㅤࣶࣻࣧ.size(), var14, var1, var2, var3, var4, var5, var6, var7, var10.size(), var8, var9);
    }

    private void ㅤࣦࣵࣥ(ㅤࣣࣾࣽ var1, long var2) {
        this.ㅤࣳࣥࣸ.clear();
        byte[] var4 = ㅤࣩ࣭ࣨ;

        for (int var5 = 0; var5 < this.ㅤࣶࣻࣧ.size(); var5++) {
            QuestLedger.ㅤ࣯ࣩࣥ var6 = (QuestLedger.ㅤ࣯ࣩࣥ)this.ㅤࣶࣻࣧ.get(var5);
            if (!Arrays.equals(this.ㅤࣦࣵࣥ(var4, var5, var6), var6.tag)) {
                this.ㅤࣳࣥࣸ.set(var5);
            }

            var4 = var6.tag;
        }

        OpenCacheHashSet var17 = this.ㅤࣲࣦࣻ();

        for (int var19 = this.ㅤࣳࣥࣸ.nextSetBit(0); var19 >= 0; var19 = this.ㅤࣳࣥࣸ.nextSetBit(var19 + 1)) {
            if (var17.add(String.valueOf(var19))) {
                this.ㅤࣦࣵࣥ((byte)12, Util.NIL_UUID, String.valueOf(var19), Util.NIL_UUID, Util.NIL_UUID, QuestLedger.Source.VERIFY, var2);
            }
        }

        QuestLedger.ㅤࣩࣸࣻ var20 = var1.ㅤ࣮࣭ࣺ;
        int var15 = this.ㅤࣶࣻࣧ.size();
        if (var20.count() > var15 || var20.count() > 0L && !Arrays.equals(((QuestLedger.ㅤ࣯ࣩࣥ)this.ㅤࣶࣻࣧ.get((int)var20.count() - 1)).tag, var20.tag())) {
            this.ㅤࣦࣵࣥ((byte)13, Util.NIL_UUID, var20.count() + "/" + var15, Util.NIL_UUID, Util.NIL_UUID, QuestLedger.Source.VERIFY, var2);
        }

        boolean var16 = var15 == 0 && var20.count() == 0L;
        O2OOpenCacheHashMap var18 = new O2OOpenCacheHashMap();
        O2OOpenCacheHashMap var21 = new O2OOpenCacheHashMap();
        this.ㅤࣦࣵࣥ(var18, var21);
        ObjectList var7 = QuestBook.ㅤࣲ࣯ࣣ();
        ObjectIterator var14 = var1.ㅤࣦࣨࣻ.object2ObjectEntrySet().fastIterator();

        while (var14.hasNext()) {
            ㅤࣱࣤࣸ var8;
            UUID var9 = (var8 = (ㅤࣱࣤࣸ)((Entry)var14.next()).getValue()).ㅤࣦࣵࣥ();
            OpenCacheHashSet var10 = (OpenCacheHashSet)var18.get(var9);
            int var11 = 0;

            for (int var12 = QuestBook.ㅤ࣭ࣤࣳ(); var11 < var12; var11++) {
                QuestObject var13;
                if (var8.ㅤ࣮࣭ࣺ(var11)
                    && ((var13 = QuestBook.ㅤࣦࣵࣥ(var11)) instanceof Task || var13 instanceof Quest)
                    && (var10 == null || !var10.contains(var13.key()))) {
                    this.ㅤࣦࣵࣥ(
                        (byte)(var16 ? 8 : 10),
                        var9,
                        var13.key(),
                        Util.NIL_UUID,
                        Util.NIL_UUID,
                        var16 ? QuestLedger.Source.LEGACY : QuestLedger.Source.VERIFY,
                        var2
                    );
                }
            }

            OpenCacheHashSet var24 = (OpenCacheHashSet)var21.get(var9);

            BitSet var25;
            for (int var27 = (var25 = var8.ㅤࣦࣨࣻ()).nextSetBit(0); var27 >= 0 && var27 < var7.size(); var27 = var25.nextSetBit(var27 + 1)) {
                this.ㅤࣦࣵࣥ(var24, var9, ((Reward)var7.get(var27)).ㅤࣱࣾࣧ(), Util.NIL_UUID, var16, var2);
            }

            ObjectIterator var28 = var8.ㅤ࣯ࣴ࣪().object2ObjectEntrySet().fastIterator();

            while (var28.hasNext()) {
                for (int var26 = (var23 = (BitSet)(var22 = (Entry)var28.next()).getValue()).nextSetBit(0);
                    var26 >= 0 && var26 < var7.size();
                    var26 = var23.nextSetBit(var26 + 1)
                ) {
                    this.ㅤࣦࣵࣥ(var24, var9, ((Reward)var7.get(var26)).ㅤࣱࣾࣧ(), (UUID)var22.getKey(), var16, var2);
                }
            }
        }

        this.ㅤ࣭ࣤࣳ();
    }

    private void ㅤࣦࣵࣥ(@Nullable OpenCacheHashSet<String> var1, UUID var2, String var3, UUID var4, boolean var5, long var6) {
        if (var1 == null || !var1.contains(ㅤࣦࣵࣥ(var3, var4))) {
            this.ㅤࣦࣵࣥ((byte)(var5 ? 9 : 11), var2, var3, var4, Util.NIL_UUID, var5 ? QuestLedger.Source.LEGACY : QuestLedger.Source.VERIFY, var6);
        }
    }

    private static String ㅤࣦࣵࣥ(String var0, UUID var1) {
        return var0 + "|" + var1;
    }

    private void ㅤࣦࣵࣥ(O2OOpenCacheHashMap<UUID, OpenCacheHashSet<String>> var1, O2OOpenCacheHashMap<UUID, OpenCacheHashSet<String>> var2) {
        for (int var3 = 0; var3 < this.ㅤࣶࣻࣧ.size(); var3++) {
            if (!this.ㅤࣳࣥࣸ.get(var3)) {
                QuestLedger.ㅤ࣯ࣩࣥ var4;
                switch ((var4 = (QuestLedger.ㅤ࣯ࣩࣥ)this.ㅤࣶࣻࣧ.get(var3)).kind) {
                    case 0:
                    case 8:
                    case 10:
                        ((OpenCacheHashSet)var1.computeIfAbsent(var4.team, var0 -> new OpenCacheHashSet())).add(var4.key);
                        break;
                    case 1:
                        OpenCacheHashSet var6;
                        if ((var6 = (OpenCacheHashSet)var1.get(var4.team)) != null) {
                            var6.remove(var4.key);
                        }
                        break;
                    case 2:
                    case 9:
                    case 11:
                        ((OpenCacheHashSet)var2.computeIfAbsent(var4.team, var0 -> new OpenCacheHashSet())).add(ㅤࣦࣵࣥ(var4.key, var4.subject));
                        break;
                    case 3:
                        OpenCacheHashSet var5;
                        if ((var5 = (OpenCacheHashSet)var2.get(var4.team)) != null) {
                            var5.remove(ㅤࣦࣵࣥ(var4.key, var4.subject));
                        }
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                }
            }
        }
    }

    private OpenCacheHashSet<String> ㅤࣲࣦࣻ() {
        OpenCacheHashSet var1 = new OpenCacheHashSet();

        for (int var2 = 0; var2 < this.ㅤࣶࣻࣧ.size(); var2++) {
            QuestLedger.ㅤ࣯ࣩࣥ var3;
            if ((var3 = (QuestLedger.ㅤ࣯ࣩࣥ)this.ㅤࣶࣻࣧ.get(var2)).kind == 12 && !this.ㅤࣳࣥࣸ.get(var2)) {
                var1.add(var3.key);
            }
        }

        return var1;
    }

    private void ㅤ࣭ࣤࣳ() {
        this.ㅤࣺ࣪ࣼ.clear();
        this.ㅤࣶࣹࣳ.clear();
        this.ㅤ࣯࣫ࣼ.clear();
        this.ㅤ࣮࣮ࣷ = 0L;

        for (int var1 = 0; var1 < this.ㅤࣶࣻࣧ.size(); var1++) {
            this.ㅤࣦࣵࣥ((QuestLedger.ㅤ࣯ࣩࣥ)this.ㅤࣶࣻࣧ.get(var1), !this.ㅤࣳࣥࣸ.get(var1));
        }
    }

    private void ㅤࣦࣵࣥ(QuestLedger.ㅤ࣯ࣩࣥ var1, boolean var2) {
        if (var1.source != QuestLedger.Source.VERIFY || var1.kind == 10 || var1.kind == 11) {
            this.ㅤ࣮࣮ࣷ = Math.max(this.ㅤ࣮࣮ࣷ, var1.gameTime);
        }

        if (var1.kind == 15) {
            if (var2) {
                OpenCacheHashSet var6;
                if ((var6 = (OpenCacheHashSet)this.ㅤ࣯࣫ࣼ.get(var1.team)) == null) {
                    var6 = new OpenCacheHashSet();
                    this.ㅤ࣯࣫ࣼ.put(var1.team, var6);
                    this.ㅤࣶࣹࣳ.put(var1.team, new ObjectArrayList());
                }

                if (var6.add(QuestMilestones.ㅤࣦࣵࣥ(var1.key))) {
                    ((ObjectArrayList)this.ㅤࣶࣹࣳ.get(var1.team)).add(var1);
                }
            }
        } else {
            String var10000 = switch (var1.kind) {
                case 0, 1, 8, 10 -> var1.key;
                case 2, 3, 9, 11 -> ㅤࣦࣵࣥ(var1.key, var1.subject);
                default -> null;
            };
            String var3 = var10000;
            if (var10000 != null) {
                O2OOpenCacheHashMap var4;
                if ((var4 = (O2OOpenCacheHashMap)this.ㅤࣺ࣪ࣼ.get(var1.team)) == null) {
                    var4 = new O2OOpenCacheHashMap();
                    this.ㅤࣺ࣪ࣼ.put(var1.team, var4);
                }

                if (var1.kind != 1 && var1.kind != 3) {
                    QuestLedger.ㅤࣩࣶࣤ var5 = (QuestLedger.ㅤࣩࣶࣤ)var4.get(var3);
                    var4.put(var3, new QuestLedger.ㅤࣩࣶࣤ(var1, var5 == null ? 1 : var5.count() + 1, var2 && (var5 == null || var5.signed())));
                } else {
                    var4.remove(var3);
                }
            }
        }
    }

    private void ㅤࣦࣵࣥ(byte var1, UUID var2, String var3, UUID var4, @Nullable UUID var5, QuestLedger.Source var6, long var7) {
        this.ㅤࣦࣵࣥ(var1, var2, var3, var4, var5, var6, var7, 0L, 0L);
    }

    private void ㅤࣦࣵࣥ(byte var1, UUID var2, String var3, UUID var4, @Nullable UUID var5, QuestLedger.Source var6, long var7, long var9, long var11) {
        int var13;
        if ((var13 = this.ㅤࣶࣻࣧ.size()) > 0 && !this.ㅤࣳࣥࣸ.get(var13 - 1)) {
            QuestLedger.ㅤ࣯ࣩࣥ var14 = (QuestLedger.ㅤ࣯ࣩࣥ)this.ㅤࣶࣻࣧ.get(var13 - 1);
            if (!Arrays.equals(this.ㅤࣦࣵࣥ(var13 == 1 ? ㅤࣩ࣭ࣨ : ((QuestLedger.ㅤ࣯ࣩࣥ)this.ㅤࣶࣻࣧ.get(var13 - 2)).tag, var13 - 1, var14), var14.tag)) {
                this.ㅤࣳࣥࣸ.set(var13 - 1);
                this.ㅤࣦࣵࣥ((byte)12, Util.NIL_UUID, String.valueOf(var13 - 1), Util.NIL_UUID, Util.NIL_UUID, QuestLedger.Source.VERIFY, var7);
            }
        }

        if (var6 != QuestLedger.Source.VERIFY && var7 < this.ㅤ࣮࣮ࣷ) {
            long var16 = this.ㅤ࣮࣮ࣷ;
            this.ㅤ࣮࣮ࣷ = var7;
            this.ㅤࣦࣵࣥ((byte)14, var2, String.valueOf(var16), Util.NIL_UUID, Util.NIL_UUID, QuestLedger.Source.VERIFY, var7);
        }

        QuestLedger.ㅤ࣯ࣩࣥ var17 = new QuestLedger.ㅤ࣯ࣩࣥ(
            var1, var2, var3, var4, var5 == null ? Util.NIL_UUID : var5, var6, var7, System.currentTimeMillis(), var9, var11, ㅤࣩ࣭ࣨ
        );
        int var15 = this.ㅤࣶࣻࣧ.size();
        var17 = new QuestLedger.ㅤ࣯ࣩࣥ(
            var17.kind,
            var17.team,
            var17.key,
            var17.subject,
            var17.actor,
            var17.source,
            var17.gameTime,
            var17.realTime,
            var9,
            var11,
            this.ㅤࣦࣵࣥ(var15 == 0 ? ㅤࣩ࣭ࣨ : ((QuestLedger.ㅤ࣯ࣩࣥ)this.ㅤࣶࣻࣧ.get(var15 - 1)).tag, var15, var17)
        );
        this.ㅤࣶࣻࣧ.add(var17);
        this.ㅤࣦࣵࣥ(var17, true);
        ㅤࣺ࣭ࣽ.ㅤࣺ࣬ࣾ();
        QuestServer.ㅤࣱࣳࣥ();
    }

    private byte[] ㅤࣦࣵࣥ(byte[] var1, int var2, QuestLedger.ㅤ࣯ࣩࣥ var3) {
        Mac var4 = this.ㅤࣩࣨࣴ;
        if (this.ㅤࣩࣨࣴ == null) {
            return ㅤࣩ࣭ࣨ;
        }

        FriendlyByteBuf var5 = this.ㅤࣣࣻ࣬;
        this.ㅤࣣࣻ࣬.clear();
        var5.writeVarInt(var2);
        var5.writeByte(var3.kind);
        var5.writeUUID(var3.team);
        var5.writeUtf(var3.key);
        var5.writeUUID(var3.subject);
        var5.writeUUID(var3.actor);
        var5.writeByte(var3.source.ordinal());
        var5.writeLong(var3.gameTime);
        var5.writeLong(var3.realTime);
        if (var3.kind == 15) {
            var5.writeVarLong(var3.day);
            var5.writeVarLong(var3.playtime);
        }

        var4.update(var1);
        var4.update(var5.array(), var5.arrayOffset(), var5.writerIndex());
        return Arrays.copyOf(var4.doFinal(), 16);
    }

    private static Mac ㅤࣦࣵࣥ(long var0, byte[] var2) {
        try {
            Mac var3;
            (var3 = Mac.getInstance("HmacSHA256")).init(new SecretKeySpec(ㅤࣰࣥࣳ(), "HmacSHA256"));
            var3.update("gto/quest-ledger/1".getBytes(StandardCharsets.UTF_8));

            for (byte var4 = 56; var4 >= 0; var4 -= 8) {
                var3.update((byte)(var0 >>> var4));
            }

            var3.update(var2);
            Mac var6;
            (var6 = Mac.getInstance("HmacSHA256")).init(new SecretKeySpec(var3.doFinal(), "HmacSHA256"));
            return var6;
        } catch (GeneralSecurityException var5) {
            throw new IllegalStateException(var5);
        }
    }

    private static byte[] ㅤࣰࣥࣳ() {
        long[] var0 = new long[]{4354685564936845355L, -6534734903238641935L, 5840696475078001361L, -7276294671716946913L};
        long[] var1 = new long[]{9159286865459489334L, 1048612196132911061L, -4419751183895394826L, 5094126241492764649L};
        byte[] var2 = new byte[32];

        for (int var3 = 0; var3 < 4; var3++) {
            long var4 = Long.rotateLeft(var0[var3] ^ var1[3 - var3], 13 + var3 * 7) * -7046029254386353131L;

            for (int var6 = 0; var6 < 8; var6++) {
                var2[(var3 << 3) + var6] = (byte)(var4 >>> (var6 << 3));
            }
        }

        return var2;
    }

    @Override
    public int ㅤࣦࣵࣥ() {
        return 2;
    }

    @Override
    public boolean ㅤࣺ࣬ࣾ() {
        return this.ㅤࣶࣻࣧ.isEmpty() && this.ㅤ࣬ࣻࣤ == null;
    }

    @Override
    public void ㅤࣦࣵࣥ(FriendlyByteBuf var1) {
        ObjectArrayList var2 = new ObjectArrayList();
        Object2IntOpenHashMap var3 = new Object2IntOpenHashMap();
        ObjectArrayList var4 = new ObjectArrayList();
        Object2IntOpenHashMap var5 = new Object2IntOpenHashMap();
        ObjectArrayList var6 = new ObjectArrayList(this.ㅤࣶࣻࣧ.size());
        ObjectListIterator var7 = this.ㅤࣶࣻࣧ.iterator();

        while (var7.hasNext()) {
            QuestLedger.ㅤ࣯ࣩࣥ var8 = (QuestLedger.ㅤ࣯ࣩࣥ)var7.next();
            var6.add(
                new QuestLedger.ㅤࣺࣾࣴ(
                    var8.kind,
                    ㅤࣦࣵࣥ(var4, var5, var8.team),
                    ㅤࣦࣵࣥ(var2, var3, var8.key),
                    ㅤࣦࣵࣥ(var4, var5, var8.subject),
                    ㅤࣦࣵࣥ(var4, var5, var8.actor),
                    (byte)var8.source.ordinal(),
                    var8.gameTime,
                    var8.realTime,
                    var8.day,
                    var8.playtime,
                    var8.tag
                )
            );
        }

        ㅤࣲࣦࣵ.encode(var1, new QuestLedger.ㅤࣩࣻࣤ(this.ㅤ࣬ࣻࣤ == null ? ㅤࣩ࣭ࣨ : this.ㅤ࣬ࣻࣤ, var2, var4, var6));
    }

    private static <T> int ㅤࣦࣵࣥ(ObjectArrayList<T> var0, Object2IntOpenHashMap<T> var1, T var2) {
        int var3;
        if ((var3 = var1.getOrDefault(var2, -1)) >= 0) {
            return var3;
        }

        var3 = var0.size();
        var0.add(var2);
        var1.put(var2, var3);
        return var3;
    }

    @Override
    public void ㅤࣦࣵࣥ(FriendlyByteBuf var1, int var2) {
        QuestLedger.ㅤࣩࣻࣤ var5 = var2 < 2 ? (QuestLedger.ㅤࣩࣻࣤ)ㅤࣶࣾࣷ.decode(var1) : (QuestLedger.ㅤࣩࣻࣤ)ㅤࣲࣦࣵ.decode(var1);
        this.ㅤ࣬ࣻࣤ = var5.salt();
        List var7 = var5.keys();
        List var3 = var5.ids();

        for (QuestLedger.ㅤࣺࣾࣴ var4 : var5.rows()) {
            this.ㅤࣶࣻࣧ
                .add(
                    new QuestLedger.ㅤ࣯ࣩࣥ(
                        var4.kind(),
                        ㅤࣦࣵࣥ(var3, var4.team(), Util.NIL_UUID),
                        ㅤࣦࣵࣥ(var7, var4.key(), ""),
                        ㅤࣦࣵࣥ(var3, var4.subject(), Util.NIL_UUID),
                        ㅤࣦࣵࣥ(var3, var4.actor(), Util.NIL_UUID),
                        QuestLedger.Source.byId(var4.source()),
                        var4.gameTime(),
                        var4.realTime(),
                        var4.day(),
                        var4.playtime(),
                        var4.tag()
                    )
                );
        }
    }

    private static <T> T ㅤࣦࣵࣥ(List<T> var0, int var1, T var2) {
        return (T)(var1 >= 0 && var1 < var0.size() ? var0.get(var1) : var2);
    }

    public enum Source {
        INVENTORY,
        AE_DETECTOR,
        PLAYER_ACTION,
        STATE,
        SUBMIT,
        COMMAND,
        TEAM_SYNC,
        UNLOCK,
        OTHER,
        LEGACY,
        VERIFY,
        DETECT;

        private static final QuestLedger.Source[] VALUES = values();

        public static QuestLedger.Source byId(int var0) {
            return var0 >= 0 && var0 < VALUES.length ? VALUES[var0] : OTHER;
        }

        QuestLedger.Source ㅤࣦࣵࣥ(@Nullable QuestObject var1) {
            if (this != DETECT) {
                return this;
            } else if (var1 instanceof ItemTask) {
                return INVENTORY;
            } else {
                return !(var1 instanceof ㅤ࣪ࣸࣤ) && !(var1 instanceof ㅤࣩࣸࣤ) && !(var1 instanceof ㅤࣦࣧࣷ) && !(var1 instanceof ㅤࣰࣣࣥ) ? PLAYER_ACTION : STATE;
            }
        }
    }

    public record ㅤ࣮ࣤ࣪(int entries, int unsigned, int broken, int truncated, int forged, int timeBack, int opComplete, int opReset, int opOther, int operators, int imported, int playtime) {
        public ㅤ࣮ࣤ࣪(int entries, int unsigned, int broken, int truncated, int forged, int timeBack, int opComplete, int opReset, int opOther, int operators, int imported, int playtime) {
            this.entries = entries;
            this.unsigned = unsigned;
            this.broken = broken;
            this.truncated = truncated;
            this.forged = forged;
            this.timeBack = timeBack;
            this.opComplete = opComplete;
            this.opReset = opReset;
            this.opOther = opOther;
            this.operators = operators;
            this.imported = imported;
            this.playtime = playtime;
        }

        public boolean ㅤࣦࣵࣥ() {
            return this.unsigned == 0 && this.broken == 0 && this.truncated == 0 && this.forged == 0 && this.playtime == 0;
        }

        public boolean ㅤࣺ࣬ࣾ() {
            return this.unsigned == 0 && this.broken == 0 && this.truncated == 0 && this.forged == 0;
        }
    }

    public record ㅤࣩࣶࣤ(QuestLedger.ㅤ࣯ࣩࣥ entry, int count, boolean signed) {
        public ㅤࣩࣶࣤ(QuestLedger.ㅤ࣯ࣩࣥ entry, int count, boolean signed) {
            this.entry = entry;
            this.count = count;
            this.signed = signed;
        }

        public boolean ㅤࣦࣵࣥ() {
            return this.entry.kind == 10 || this.entry.kind == 11;
        }

        public boolean ㅤࣺ࣬ࣾ() {
            return this.entry.kind == 8 || this.entry.kind == 9;
        }
    }

    record ㅤࣩࣻࣤ(byte[] salt, List<String> keys, List<UUID> ids, List<QuestLedger.ㅤࣺࣾࣴ> rows) {
        ㅤࣩࣻࣤ(byte[] salt, List<String> keys, List<UUID> ids, List<QuestLedger.ㅤࣺࣾࣴ> rows) {
            this.salt = salt;
            this.keys = keys;
            this.ids = ids;
            this.rows = rows;
        }
    }

    public record ㅤ࣯ࣩࣥ(byte kind, UUID team, String key, UUID subject, UUID actor, QuestLedger.Source source, long gameTime, long realTime, long day, long playtime, byte[] tag) {
        public ㅤ࣯ࣩࣥ(byte kind, UUID team, String key, UUID subject, UUID actor, QuestLedger.Source source, long gameTime, long realTime, long day, long playtime, byte[] tag) {
            this.kind = kind;
            this.team = team;
            this.key = key;
            this.subject = subject;
            this.actor = actor;
            this.source = source;
            this.gameTime = gameTime;
            this.realTime = realTime;
            this.day = day;
            this.playtime = playtime;
            this.tag = tag;
        }
    }

    public record ㅤࣩࣸࣻ(long count, byte[] tag) {
        public static final QuestLedger.ㅤࣩࣸࣻ ㅤࣦࣵࣥ = new QuestLedger.ㅤࣩࣸࣻ(0L, QuestLedger.ㅤࣩ࣭ࣨ);
        public static final StreamCodec<FriendlyByteBuf, QuestLedger.ㅤࣩࣸࣻ> ㅤࣺ࣬ࣾ = StreamCodec.composite(
            ByteBufCodecs.VAR_LONG, QuestLedger.ㅤࣩࣸࣻ::count, ByteBufCodecs.byteArray(16), QuestLedger.ㅤࣩࣸࣻ::tag, QuestLedger.ㅤࣩࣸࣻ::new
        );

        public ㅤࣩࣸࣻ(long count, byte[] tag) {
            this.count = count;
            this.tag = tag;
        }
    }

    record ㅤࣺࣾࣴ(byte kind, int team, int key, int subject, int actor, byte source, long gameTime, long realTime, long day, long playtime, byte[] tag) {
        ㅤࣺࣾࣴ(byte kind, int team, int key, int subject, int actor, byte source, long gameTime, long realTime, long day, long playtime, byte[] tag) {
            this.kind = kind;
            this.team = team;
            this.key = key;
            this.subject = subject;
            this.actor = actor;
            this.source = source;
            this.gameTime = gameTime;
            this.realTime = realTime;
            this.day = day;
            this.playtime = playtime;
            this.tag = tag;
        }
    }
}
