package com.gtolib;

import com.gto.datasynclib.datastream.codec.StreamCodec;
import com.gtolib.api.quest.QuestBook;
import io.netty.handler.codec.DecoderException;
import it.unimi.dsi.fastutil.ints.IntIterator;
import it.unimi.dsi.fastutil.ints.Int2IntMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.ObjectList;
import java.util.BitSet;
import java.util.UUID;
import net.minecraft.Util;
import net.minecraft.network.FriendlyByteBuf;

public final class ㅤࣲࣷࣨ {
    public static final int ㅤࣦࣵࣥ = 65536;
    public static final int ㅤࣺ࣬ࣾ = 4096;
    public static final StreamCodec<FriendlyByteBuf, ㅤ࣮ࣣ࣪> ㅤ࣮࣭ࣺ = new StreamCodec<FriendlyByteBuf, ㅤ࣮ࣣ࣪>() {
        public void ㅤࣦࣵࣥ(FriendlyByteBuf var1, ㅤ࣮ࣣ࣪ var2) {
            ㅤࣲࣷࣨ.ㅤࣦࣵࣥ(var1, var2, System.currentTimeMillis());
        }

        public ㅤ࣮ࣣ࣪ ㅤࣦࣵࣥ(FriendlyByteBuf var1) {
            return ㅤࣲࣷࣨ.ㅤࣦࣵࣥ(var1, System.currentTimeMillis());
        }
    };
    public static final StreamCodec<FriendlyByteBuf, ObjectList<ㅤ࣮ࣣ࣪>> ㅤࣦࣨࣻ = new StreamCodec<FriendlyByteBuf, ObjectList<ㅤ࣮ࣣ࣪>>() {
        public void ㅤࣦࣵࣥ(FriendlyByteBuf var1, ObjectList<ㅤ࣮ࣣ࣪> var2) {
            if (var2.size() > 65536) {
                throw new IllegalArgumentException("Too many quest ops: " + var2.size());
            }

            long var3 = System.currentTimeMillis();
            var1.writeVarInt(var2.size());

            for (int var5 = 0; var5 < var2.size(); var5++) {
                ㅤࣲࣷࣨ.ㅤࣦࣵࣥ(var1, (ㅤ࣮ࣣ࣪)var2.get(var5), var3);
            }
        }

        public ObjectList<ㅤ࣮ࣣ࣪> ㅤࣦࣵࣥ(FriendlyByteBuf var1) {
            int var2 = ㅤࣲࣷࣨ.ㅤࣦࣵࣥ(var1, 65536);
            long var3 = System.currentTimeMillis();
            ObjectArrayList var5 = new ObjectArrayList(Math.min(var2, 1024));

            for (int var6 = 0; var6 < var2; var6++) {
                var5.add(ㅤࣲࣷࣨ.ㅤࣦࣵࣥ(var1, var3));
            }

            return var5;
        }
    };
    public static final StreamCodec<FriendlyByteBuf, ㅤࣱࣤࣸ> ㅤ࣯ࣴ࣪ = new StreamCodec<FriendlyByteBuf, ㅤࣱࣤࣸ>() {
        public void ㅤࣦࣵࣥ(FriendlyByteBuf var1, ㅤࣱࣤࣸ var2) {
            long var3 = System.currentTimeMillis();
            var1.writeUUID(var2.ㅤࣦࣵࣥ());
            var1.writeByte((var2.ㅤࣦࣵࣥ ? 1 : 0) | (var2.ㅤࣺ࣬ࣾ ? 2 : 0));
            var1.writeVarInt(var2.ㅤࣦࣨࣻ.length);
            var1.writeVarInt(var2.ㅤ࣮࣭ࣺ.length);
            var1.writeVarInt(QuestBook.ㅤࣲ࣯ࣣ().size());
            ㅤࣲࣷࣨ.ㅤࣦࣵࣥ(var1, var2.ㅤ࣮࣭ࣺ, 0L);
            ㅤࣲࣷࣨ.ㅤࣦࣵࣥ(var1, var2.ㅤࣦࣨࣻ, var3);
            ㅤࣲࣷࣨ.ㅤࣦࣵࣥ(var1, var2.ㅤ࣯ࣴ࣪, var3);
            var1.writeVarInt(var2.ㅤࣱࣳࣥ.size());
            ObjectIterator var5 = var2.ㅤࣱࣳࣥ.int2IntEntrySet().fastIterator();

            while (var5.hasNext()) {
                Entry var6 = (Entry)var5.next();
                var1.writeVarInt(var6.getIntKey());
                var1.writeVarInt(var6.getIntValue());
            }

            var1.writeVarInt(var2.ㅤࣥࣼࣷ.size());
            var5 = var2.ㅤࣥࣼࣷ.int2LongEntrySet().fastIterator();

            while (var5.hasNext()) {
                it.unimi.dsi.fastutil.ints.Int2LongMap.Entry var13 = (it.unimi.dsi.fastutil.ints.Int2LongMap.Entry)var5.next();
                var1.writeVarInt(var13.getIntKey());
                var1.writeVarLong(ㅤࣲࣷࣨ.ㅤࣦࣵࣥ(var13.getLongValue() - var3));
            }

            ㅤࣲࣷࣨ.ㅤࣦࣵࣥ(var1, var2.ㅤࣹࣳࣷ);
            int var12 = Math.min(var2.ㅤࣲ࣯ࣣ.size(), 4096);
            var1.writeVarInt(var12);
            ObjectIterator var14 = var2.ㅤࣲ࣯ࣣ.object2ObjectEntrySet().fastIterator();

            while (var12-- > 0) {
                it.unimi.dsi.fastutil.objects.Object2ObjectMap.Entry var9 = (it.unimi.dsi.fastutil.objects.Object2ObjectMap.Entry)var14.next();
                var1.writeUUID((UUID)var9.getKey());
                ㅤࣲࣷࣨ.ㅤࣦࣵࣥ(var1, (BitSet)var9.getValue());
            }

            int var15 = Math.min(var2.ㅤࣲࣦࣻ.size(), 4096);
            var1.writeVarInt(var15);
            ObjectIterator var10 = var2.ㅤࣲࣦࣻ.object2ObjectEntrySet().fastIterator();

            while (var15-- > 0) {
                ㅤࣲ࣭ࣵ var7 = (ㅤࣲ࣭ࣵ)((it.unimi.dsi.fastutil.objects.Object2ObjectMap.Entry)var10.next()).getValue();
                var1.writeUUID(var7.ㅤࣦࣵࣥ());
                var1.writeBoolean(var7.ㅤࣺ࣬ࣾ);
                var1.writeVarInt(var7.ㅤ࣮࣭ࣺ.size());
                IntIterator var8 = var7.ㅤ࣮࣭ࣺ.iterator();

                while (var8.hasNext()) {
                    var1.writeVarInt(var8.nextInt());
                }
            }
        }

        public ㅤࣱࣤࣸ ㅤࣦࣵࣥ(FriendlyByteBuf var1) {
            long var2 = System.currentTimeMillis();
            ㅤࣱࣤࣸ var4 = new ㅤࣱࣤࣸ(var1.readUUID());
            int var5 = var1.readByte();
            var4.ㅤࣦࣵࣥ = (var5 & 1) != 0;
            var4.ㅤࣺ࣬ࣾ = (var5 & 2) != 0;
            var5 = var1.readVarInt();
            int var6 = var1.readVarInt();
            int var7 = var1.readVarInt();
            if (var5 == var4.ㅤࣦࣨࣻ.length && var6 == var4.ㅤ࣮࣭ࣺ.length && var7 == QuestBook.ㅤࣲ࣯ࣣ().size()) {
                ㅤࣲࣷࣨ.ㅤࣺ࣬ࣾ(var1, var4.ㅤ࣮࣭ࣺ, 0L);
                ㅤࣲࣷࣨ.ㅤࣺ࣬ࣾ(var1, var4.ㅤࣦࣨࣻ, var2);
                ㅤࣲࣷࣨ.ㅤࣺ࣬ࣾ(var1, var4.ㅤ࣯ࣴ࣪, var2);
                var5 = QuestBook.ㅤࣥࣼࣷ().size();
                var6 = ㅤࣲࣷࣨ.ㅤࣦࣵࣥ(var1, var5);

                for (int var8 = 0; var8 < var6; var8++) {
                    int var9 = ㅤࣲࣷࣨ.ㅤࣺ࣬ࣾ(var1, var5);
                    int var10;
                    if ((var10 = var1.readVarInt()) > 0) {
                        var4.ㅤࣱࣳࣥ.put(var9, var10);
                    }
                }

                int var19 = ㅤࣲࣷࣨ.ㅤࣦࣵࣥ(var1, var5);

                for (int var20 = 0; var20 < var19; var20++) {
                    int var22 = ㅤࣲࣷࣨ.ㅤࣺ࣬ࣾ(var1, var5);
                    var4.ㅤࣥࣼࣷ.put(var22, var2 + ㅤࣲࣷࣨ.ㅤࣺ࣬ࣾ(var1.readVarLong()));
                }

                ㅤࣲࣷࣨ.ㅤࣦࣵࣥ(var1, var4.ㅤࣹࣳࣷ, var7);
                int var21 = ㅤࣲࣷࣨ.ㅤࣦࣵࣥ(var1, 4096);

                for (int var23 = 0; var23 < var21; var23++) {
                    UUID var11 = var1.readUUID();
                    BitSet var3 = new BitSet(var7);
                    ㅤࣲࣷࣨ.ㅤࣦࣵࣥ(var1, var3, var7);
                    if (!var3.isEmpty()) {
                        var4.ㅤࣲ࣯ࣣ.put(var11, var3);
                    }
                }

                int var24 = ㅤࣲࣷࣨ.ㅤࣦࣵࣥ(var1, 4096);

                for (int var12 = 0; var12 < var24; var12++) {
                    ㅤࣲ࣭ࣵ var13;
                    (var13 = new ㅤࣲ࣭ࣵ(var1.readUUID())).ㅤࣺ࣬ࣾ = var1.readBoolean();
                    var6 = ㅤࣲࣷࣨ.ㅤࣦࣵࣥ(var1, var5);

                    for (int var18 = 0; var18 < var6; var18++) {
                        var13.ㅤ࣮࣭ࣺ.add(ㅤࣲࣷࣨ.ㅤࣺ࣬ࣾ(var1, var5));
                    }

                    if (!var13.ㅤࣦࣨࣻ()) {
                        var4.ㅤࣲࣦࣻ.put(var13.ㅤࣦࣵࣥ(), var13);
                    }
                }

                var4.ㅤ࣭ࣤࣳ++;
                return var4;
            } else {
                throw new DecoderException(
                    "Quest book mismatch: server "
                        + var5
                        + "/"
                        + var6
                        + "/"
                        + var7
                        + ", client "
                        + var4.ㅤࣦࣨࣻ.length
                        + "/"
                        + var4.ㅤ࣮࣭ࣺ.length
                        + "/"
                        + QuestBook.ㅤࣲ࣯ࣣ().size()
                );
            }
        }
    };

    private ㅤࣲࣷࣨ() {
    }

    static void ㅤࣦࣵࣥ(FriendlyByteBuf var0, ㅤ࣮ࣣ࣪ var1, long var2) {
        byte var4 = var1.ㅤࣦࣵࣥ();
        var0.writeByte(var4);
        switch (var4) {
            case 0:
                var0.writeVarInt(var1.ㅤࣺ࣬ࣾ());
                var0.writeVarLong(var1.ㅤ࣮࣭ࣺ());
                return;
            case 1:
            case 2:
                var0.writeVarInt(var1.ㅤࣺ࣬ࣾ());
                var0.writeVarLong(Math.max(0L, var2 - var1.ㅤ࣮࣭ࣺ()));
                return;
            case 3:
            case 4:
                var0.writeVarInt(var1.ㅤࣺ࣬ࣾ());
                return;
            case 5:
            case 6:
                var0.writeVarInt(var1.ㅤࣺ࣬ࣾ());
                UUID var5;
                boolean var6 = (var5 = var1.ㅤ࣯ࣴ࣪()) != null && !Util.NIL_UUID.equals(var5);
                var0.writeBoolean(var6);
                if (var6) {
                    var0.writeUUID(var5);
                }

                return;
            case 7:
                var0.writeVarInt(var1.ㅤࣺ࣬ࣾ());
                var0.writeVarInt((int)Math.max(0L, var1.ㅤ࣮࣭ࣺ()));
                return;
            case 8:
                var0.writeVarInt(var1.ㅤࣺ࣬ࣾ());
                var0.writeBoolean(var1.ㅤ࣮࣭ࣺ() != 0L);
                if (var1.ㅤ࣮࣭ࣺ() != 0L) {
                    var0.writeVarLong(ㅤࣦࣵࣥ(var1.ㅤ࣮࣭ࣺ() - var2));
                    return;
                }

                return;
            case 9:
            case 10:
                var0.writeBoolean(var1.ㅤࣦࣨࣻ());
                return;
            case 11:
                var0.writeUUID(var1.ㅤ࣯ࣴ࣪());
                var0.writeVarInt(var1.ㅤࣺ࣬ࣾ());
                var0.writeBoolean(var1.ㅤࣦࣨࣻ());
                return;
            case 12:
                var0.writeUUID(var1.ㅤ࣯ࣴ࣪());
                var0.writeBoolean(var1.ㅤࣦࣨࣻ());
                return;
            default:
                throw new IllegalArgumentException("Unknown quest op type " + var4);
        }
    }

    static ㅤ࣮ࣣ࣪ ㅤࣦࣵࣥ(FriendlyByteBuf var0, long var1) {
        byte var3;
        switch (var3 = var0.readByte()) {
            case 0:
                int var12 = ㅤࣺ࣬ࣾ(var0, QuestBook.ㅤࣹࣳࣷ().size());
                long var16;
                if ((var16 = var0.readVarLong()) < 0L) {
                    throw new DecoderException("Negative quest task progress");
                }

                return new ㅤ࣮ࣣ࣪(var3, var12, var16, null);
            case 1:
            case 2:
                int var11 = ㅤࣺ࣬ࣾ(var0, QuestBook.ㅤ࣭ࣤࣳ());
                long var15 = Math.max(0L, var0.readVarLong());
                return new ㅤ࣮ࣣ࣪(var3, var11, Math.max(1L, var1 - var15), null);
            case 3:
            case 4:
                return new ㅤ࣮ࣣ࣪(var3, ㅤࣺ࣬ࣾ(var0, QuestBook.ㅤ࣭ࣤࣳ()), 0L, null);
            case 5:
            case 6:
                int var10 = ㅤࣺ࣬ࣾ(var0, QuestBook.ㅤࣲ࣯ࣣ().size());
                UUID var14 = var0.readBoolean() ? var0.readUUID() : Util.NIL_UUID;
                return new ㅤ࣮ࣣ࣪(var3, var10, 0L, var14);
            case 7:
                int var9 = ㅤࣺ࣬ࣾ(var0, QuestBook.ㅤࣥࣼࣷ().size());
                return new ㅤ࣮ࣣ࣪(var3, var9, Math.max(0, var0.readVarInt()), null);
            case 8:
                int var8 = ㅤࣺ࣬ࣾ(var0, QuestBook.ㅤࣥࣼࣷ().size());
                long var13 = var0.readBoolean() ? var1 + ㅤࣺ࣬ࣾ(var0.readVarLong()) : 0L;
                return new ㅤ࣮ࣣ࣪(var3, var8, var13, null);
            case 9:
            case 10:
                return new ㅤ࣮ࣣ࣪(var3, 0, var0.readBoolean() ? 1L : 0L, null);
            case 11:
                UUID var7 = var0.readUUID();
                int var5 = ㅤࣺ࣬ࣾ(var0, QuestBook.ㅤࣥࣼࣷ().size());
                return new ㅤ࣮ࣣ࣪(var3, var5, var0.readBoolean() ? 1L : 0L, var7);
            case 12:
                UUID var4 = var0.readUUID();
                return new ㅤ࣮ࣣ࣪(var3, 0, var0.readBoolean() ? 1L : 0L, var4);
            default:
                throw new DecoderException("Unknown quest op type " + var3);
        }
    }

    static void ㅤࣦࣵࣥ(FriendlyByteBuf var0, long[] var1, long var2) {
        int var4 = 0;
        long[] var5 = var1;
        int var6 = var1.length;

        for (int var7 = 0; var7 < var6; var7++) {
            long var8;
            if ((var8 = var5[var7]) != 0L) {
                var4++;
            }
        }

        var0.writeVarInt(var4);
        int var10 = -1;

        for (int var11 = 0; var11 < var1.length; var11++) {
            long var12;
            if ((var12 = var1[var11]) != 0L) {
                var0.writeVarInt(var11 - var10 - 1);
                var0.writeVarLong(var2 == 0L ? var12 : Math.max(0L, var2 - var12));
                var10 = var11;
            }
        }
    }

    static void ㅤࣺ࣬ࣾ(FriendlyByteBuf var0, long[] var1, long var2) {
        int var4 = ㅤࣦࣵࣥ(var0, var1.length);
        int var5 = -1;

        for (int var6 = 0; var6 < var4; var6++) {
            long var7 = var0.readVarInt();
            long var9 = var5 + 1 + var7;
            if (var7 < 0L || var9 >= var1.length) {
                throw new DecoderException("Quest snapshot index out of range: " + var9);
            }

            long var11;
            if ((var11 = var0.readVarLong()) < 0L) {
                throw new DecoderException("Negative quest snapshot value");
            }

            var1[(int)var9] = var2 == 0L ? var11 : Math.max(1L, var2 - var11);
            var5 = (int)var9;
        }
    }

    static void ㅤࣦࣵࣥ(FriendlyByteBuf var0, BitSet var1) {
        long[] var6 = var1.toLongArray();
        var0.writeVarInt(var6.length);

        for (long var4 : var6) {
            var0.writeLong(var4);
        }
    }

    static void ㅤࣦࣵࣥ(FriendlyByteBuf var0, BitSet var1, int var2) {
        int var3 = ㅤࣦࣵࣥ(var0, var2 + 63 >>> 6);

        for (int var4 = 0; var4 < var3; var4++) {
            for (long var5 = var0.readLong(); var5 != 0L; var5 &= var5 - 1L) {
                int var7 = Long.numberOfTrailingZeros(var5);
                if ((var7 = (var4 << 6) + var7) >= var2) {
                    throw new DecoderException("Quest reward index out of range: " + var7);
                }

                var1.set(var7);
            }
        }
    }

    static int ㅤࣦࣵࣥ(FriendlyByteBuf var0, int var1) {
        int var2;
        if ((var2 = var0.readVarInt()) >= 0 && var2 <= var1) {
            return var2;
        } else {
            throw new DecoderException("Quest data count out of range: " + var2 + " > " + var1);
        }
    }

    static int ㅤࣺ࣬ࣾ(FriendlyByteBuf var0, int var1) {
        int var2;
        if ((var2 = var0.readVarInt()) >= 0 && var2 < var1) {
            return var2;
        } else {
            throw new DecoderException("Quest data index out of range: " + var2 + " >= " + var1);
        }
    }

    static long ㅤࣦࣵࣥ(long var0) {
        return var0 << 1 ^ var0 >> 63;
    }

    static long ㅤࣺ࣬ࣾ(long var0) {
        return var0 >>> 1 ^ -(var0 & 1L);
    }
}
