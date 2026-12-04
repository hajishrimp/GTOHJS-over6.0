package com.gtolib.monitor.client;

import com.gtolib.ㅤࣹࣦࣥ;
import com.gtolib.ㅤࣦࣥࣼ;
import com.gtolib.ㅤ࣭ࣧ࣫;
import com.gtolib.ㅤࣰࣩࣧ;
import com.gtolib.ㅤ࣭࣪ࣸ;
import com.gtolib.ㅤ࣬ࣷࣾ;
import com.gtolib.ㅤ࣯࣮ࣽ;
import com.gtolib.ㅤࣦࣸࣴ;
import com.gtolib.ㅤࣱࣶࣽ;
import com.gtolib.implant.client.ImplantClient;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.util.Arrays;
import net.minecraft.Util;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.GlobalPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.client.model.data.ModelData;
import net.minecraftforge.client.model.data.ModelProperty;
import org.jetbrains.annotations.Nullable;

@OnlyIn(Dist.CLIENT)
public final class MonitorClient implements ㅤࣱࣶࣽ.ㅤࣩࣸࣻ {
    public static final ModelProperty<MonitorClient.ㅤࣩࣸࣻ> ㅤࣦࣵࣥ = new ModelProperty();
    public static final MonitorClient ㅤࣺ࣬ࣾ = new MonitorClient();
    private static final long ㅤ࣮࣭ࣺ = 500L;
    @Nullable
    private GlobalPos ㅤࣦࣨࣻ;
    private long ㅤ࣯ࣴ࣪;
    private final Long2ObjectOpenHashMap<MonitorClient.ㅤ࣯ࣩࣥ> ㅤࣱࣳࣥ = new Long2ObjectOpenHashMap();
    private final LongOpenHashSet ㅤࣥࣼࣷ = new LongOpenHashSet();

    private MonitorClient() {
    }

    public static void install() {
        ㅤࣱࣶࣽ.ㅤࣦࣵࣥ(ㅤࣺ࣬ࣾ);
        ㅤ࣭࣪ࣸ.ㅤࣦࣵࣥ();
    }

    public static long ㅤࣦࣵࣥ(BlockPos var0, Direction var1) {
        return var0.asLong() * 6L + var1.get3DDataValue();
    }

    public static BlockPos ㅤࣦࣵࣥ(long var0) {
        return BlockPos.of(Math.floorDiv(var0, 6));
    }

    public static Direction ㅤࣺ࣬ࣾ(long var0) {
        return Direction.from3DDataValue(Math.floorMod(var0, 6));
    }

    LongOpenHashSet ㅤࣺ࣬ࣾ() {
        return this.ㅤࣥࣼࣷ;
    }

    public MonitorClient.ㅤ࣯ࣩࣥ ㅤࣺ࣬ࣾ(BlockPos var1, Direction var2) {
        return (MonitorClient.ㅤ࣯ࣩࣥ)this.ㅤࣱࣳࣥ.computeIfAbsent(ㅤࣦࣵࣥ(var1, var2), var0 -> new MonitorClient.ㅤ࣯ࣩࣥ());
    }

    public Int2ObjectOpenHashMap<ㅤ࣬ࣷࣾ> ㅤ࣮࣭ࣺ(BlockPos var1, Direction var2) {
        return this.ㅤࣺ࣬ࣾ(var1, var2).ㅤࣦࣵࣥ;
    }

    @Override
    public void ㅤࣦࣵࣥ(ㅤ࣭ࣧ࣫ var1) {
        Direction[] var2;
        int var3 = (var2 = Direction.values()).length;

        for (int var4 = 0; var4 < var3; var4++) {
            Direction var5 = var2[var4];
            ㅤ࣯࣮ࣽ var6 = var1.ㅤࣦࣵࣥ(var5);
            long var7 = ㅤࣦࣵࣥ(var1.getBlockPos(), var5);
            if (var6 != null && var6.ㅤࣲࣦࣻ()) {
                this.ㅤࣥࣼࣷ.add(var7);
                this.ㅤࣺ࣬ࣾ(var1.getBlockPos(), var5).ㅤࣺ࣬ࣾ++;
            } else {
                this.ㅤࣥࣼࣷ.remove(var7);
            }
        }
    }

    @Override
    public void ㅤࣺ࣬ࣾ(ㅤ࣭ࣧ࣫ var1) {
        Direction[] var2;
        int var3 = (var2 = Direction.values()).length;

        for (int var4 = 0; var4 < var3; var4++) {
            Direction var5 = var2[var4];
            long var6 = ㅤࣦࣵࣥ(var1.getBlockPos(), var5);
            this.ㅤࣥࣼࣷ.remove(var6);
            this.ㅤࣱࣳࣥ.remove(var6);
            ㅤࣹࣦࣥ.ㅤࣦࣵࣥ(var6);
        }
    }

    @Override
    public ModelData ㅤ࣮࣭ࣺ(ㅤ࣭ࣧ࣫ var1) {
        byte[] var2 = new byte[6];
        byte[] var3 = new byte[6];
        byte[] var4 = new byte[6];
        byte[] var5 = new byte[6];
        byte[] var6 = new byte[6];

        for (int var7 = 0; var7 < 6; var7++) {
            ㅤ࣯࣮ࣽ var8;
            if ((var8 = var1.ㅤࣦࣵࣥ()[var7]) != null) {
                var2[var7] = var8.ㅤ࣯ࣴ࣪;
                var3[var7] = var8.ㅤ࣮࣭ࣺ() ? var8.ㅤࣱࣳࣥ : 0;
                var4[var7] = var8.ㅤࣥࣼࣷ;
                var5[var7] = var8.ㅤࣹࣳࣷ;
                var6[var7] = ㅤࣦࣵࣥ(var8);
            }
        }

        return ModelData.builder().with(ㅤࣦࣵࣥ, new MonitorClient.ㅤࣩࣸࣻ(var2, var3, var4, var5, var6)).build();
    }

    private static byte ㅤࣦࣵࣥ(ㅤ࣯࣮ࣽ var0) {
        if (var0.ㅤࣺ࣬ࣾ() && var0.ㅤࣹࣳࣷ()) {
            byte var1 = 0;
            if (var0.ㅤ࣭ࣤࣳ == 0) {
                var1 |= 1;
            }

            if (var0.ㅤ࣭ࣤࣳ == var0.ㅤ࣭ࣩࣶ - 1) {
                var1 |= 2;
            }

            if (var0.ㅤࣰࣥࣳ == 0) {
                var1 |= 4;
            }

            if (var0.ㅤࣰࣥࣳ == var0.ㅤࣹࣦ࣪ - 1) {
                var1 |= 8;
            }

            return (byte)var1;
        } else {
            return 15;
        }
    }

    @Override
    public void ㅤࣦࣵࣥ(FriendlyByteBuf var1) {
        BlockPos var2 = var1.readBlockPos();
        Direction var3 = Direction.from3DDataValue(var1.readByte());
        int var4 = Math.min(var1.readVarInt(), 256);
        Int2ObjectOpenHashMap var5 = new Int2ObjectOpenHashMap(var4);

        for (int var6 = 0; var6 < var4; var6++) {
            var5.put(var1.readVarInt(), ㅤ࣬ࣷࣾ.ㅤࣺ࣬ࣾ(var1));
        }

        Minecraft.getInstance().execute(() -> {
            MonitorClient.ㅤ࣯ࣩࣥ var4x;
            (var4x = this.ㅤࣺ࣬ࣾ(var2, var3)).ㅤࣦࣵࣥ.putAll(var5);
            var4x.ㅤࣺ࣬ࣾ++;
        });
    }

    @Override
    public ㅤ࣬ࣷࣾ ㅤࣦࣵࣥ(BlockPos var1, Direction var2, int var3) {
        return (ㅤ࣬ࣷࣾ)this.ㅤ࣮࣭ࣺ(var1, var2).get(var3);
    }

    @Override
    public void ㅤࣦࣵࣥ(@Nullable ㅤ࣬ࣷࣾ var1, int var2, boolean var3) {
        if (var1 instanceof ㅤ࣬ࣷࣾ.ㅤ࣯࣬ࣾ var8 && var2 >= 0 && var2 < var8.rows().size()) {
            GlobalPos var4;
            if ((var4 = var8.rows().get(var2).target()) != null) {
                long var6 = Util.getMillis();
                boolean var5 = !var3 && var4.equals(this.ㅤࣦࣨࣻ) && var6 - this.ㅤ࣯ࣴ࣪ < 500L;
                this.ㅤࣦࣨࣻ = var4;
                this.ㅤ࣯ࣴ࣪ = var6;
                if (!var5) {
                    ImplantClient.ㅤࣦࣵࣥ(var4, var8.rows().get(var2).label().getString(), var3);
                }
            }
        }
    }

    @Override
    public void ㅤࣺ࣬ࣾ(FriendlyByteBuf var1) {
        MonitorHudClient.ㅤࣦࣵࣥ(var1);
    }

    @Override
    public void ㅤ࣮࣭ࣺ(FriendlyByteBuf var1) {
        MonitorHudClient.ㅤࣺ࣬ࣾ(var1);
    }

    @Override
    public void ㅤࣦࣨࣻ(FriendlyByteBuf var1) {
        String var2 = var1.readUtf(64);
        byte var3 = var1.readByte();
        int var4 = var1.readVarInt();
        String var5 = var1.readUtf(32);
        Minecraft.getInstance().execute(() -> {
            if (var3 == 4) {
                ㅤࣦࣥࣼ.ㅤࣺ࣬ࣾ(var2);
            }

            ㅤࣦࣸࣴ.ㅤࣦࣵࣥ(var2, var3, var4, var5);
        });
    }

    @Override
    public void ㅤ࣯ࣴ࣪(FriendlyByteBuf var1) {
        String var2 = var1.readUtf(64);
        int var3 = var1.readVarInt();
        int var4 = var1.readVarInt();
        byte[] var5 = var1.readByteArray(16384);
        Minecraft.getInstance().execute(() -> ㅤࣦࣥࣼ.ㅤࣦࣵࣥ(var2, var3, var4, var5));
    }

    public static ㅤࣰࣩࣧ ㅤࣦࣵࣥ(Direction var0, ㅤ࣯࣮ࣽ var1) {
        return ㅤࣰࣩࣧ.ㅤࣦࣵࣥ(var0, var1.ㅤࣹࣳࣷ);
    }

    public void ㅤ࣮࣭ࣺ() {
        this.ㅤࣱࣳࣥ.clear();
        this.ㅤࣥࣼࣷ.clear();
        ㅤࣹࣦࣥ.ㅤࣺ࣬ࣾ();
    }

    static final class ㅤ࣯ࣩࣥ {
        final Int2ObjectOpenHashMap<ㅤ࣬ࣷࣾ> ㅤࣦࣵࣥ = new Int2ObjectOpenHashMap();
        int ㅤࣺ࣬ࣾ;
    }

    public record ㅤࣩࣸࣻ(byte[] kinds, byte[] types, byte[] colors, byte[] spins, byte[] borders) {
        public static final MonitorClient.ㅤࣩࣸࣻ ㅤࣦࣵࣥ = new MonitorClient.ㅤࣩࣸࣻ(new byte[6], new byte[6], new byte[6], new byte[6], new byte[6]);

        public ㅤࣩࣸࣻ(byte[] kinds, byte[] types, byte[] colors, byte[] spins, byte[] borders) {
            this.kinds = kinds;
            this.types = types;
            this.colors = colors;
            this.spins = spins;
            this.borders = borders;
        }

        @Override
        public boolean equals(Object var1) {
            return var1 instanceof MonitorClient.ㅤࣩࣸࣻ var2
                && Arrays.equals(this.kinds, var2.kinds)
                && Arrays.equals(this.types, var2.types)
                && Arrays.equals(this.colors, var2.colors)
                && Arrays.equals(this.spins, var2.spins)
                && Arrays.equals(this.borders, var2.borders);
        }

        @Override
        public int hashCode() {
            return (((Arrays.hashCode(this.kinds) * 31 + Arrays.hashCode(this.types)) * 31 + Arrays.hashCode(this.colors)) * 31 + Arrays.hashCode(this.spins))
                    * 31
                + Arrays.hashCode(this.borders);
        }
    }
}
