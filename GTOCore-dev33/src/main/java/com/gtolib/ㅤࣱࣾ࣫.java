package com.gtolib;

import com.gto.datasynclib.datastream.codec.StreamCodec;
import com.gtolib.api.rule.RulePreset;
import com.gtolib.api.rule.RuleRegistry;
import com.gtolib.utils.LegacyIO;
import com.mojang.logging.LogUtils;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.buffer.Unpooled;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import org.jetbrains.annotations.ApiStatus.ScheduledForRemoval;
import org.slf4j.Logger;

public final class ㅤࣱࣾ࣫ {
    private static final Logger ㅤ࣮࣭ࣺ = LogUtils.getLogger();
    public static final int ㅤࣦࣵࣥ = 3;
    @Deprecated(since = "0.6.0", forRemoval = true)
    @ScheduledForRemoval(inVersion = "0.7.0")
    private static final int ㅤࣦࣨࣻ = 2;
    public static final StreamCodec<FriendlyByteBuf, ㅤࣱࣾ࣫> ㅤࣺ࣬ࣾ = new StreamCodec<FriendlyByteBuf, ㅤࣱࣾ࣫>() {
        public void ㅤࣦࣵࣥ(FriendlyByteBuf var1, ㅤࣱࣾ࣫ var2) {
            var1.writeVarInt(3);
            RulePreset.CODEC.encode(var1, var2.ㅤ࣯ࣴ࣪);
            List var3 = var2.ㅤࣺ࣬ࣾ();
            var1.writeVarInt(var3.size());

            for (ㅤࣣ࣫ࣳ var4 : var3) {
                var1.writeUtf(var4.ㅤ࣮࣭ࣺ);
                var4.ㅤࣺ࣬ࣾ().ㅤࣦࣵࣥ(var1, var2.ㅤࣱࣳࣥ[var4.ㅤࣲ࣯ࣣ]);
            }
        }

        public ㅤࣱࣾ࣫ ㅤࣦࣵࣥ(FriendlyByteBuf var1) {
            return ㅤࣱࣾ࣫.ㅤࣦࣵࣥ(var1, false);
        }
    };
    final RulePreset ㅤ࣯ࣴ࣪;
    final Object[] ㅤࣱࣳࣥ;
    private volatile long ㅤࣥࣼࣷ;
    private volatile boolean ㅤࣹࣳࣷ;

    static ㅤࣱࣾ࣫ ㅤࣦࣵࣥ(FriendlyByteBuf var0, boolean var1) {
        int var2;
        if ((var2 = var0.readVarInt()) > 0 && var2 <= 3) {
            if (var1 && var2 > 2) {
                throw new IllegalArgumentException("Rule snapshot version " + var2 + " has no legacy layout");
            }

            RulePreset var10;
            Object[] var3 = ㅤ࣮࣭ࣺ(var10 = (RulePreset)RulePreset.CODEC.decode(var0));
            int var4;
            if ((var4 = var0.readVarInt()) < 0) {
                throw new IllegalArgumentException("Negative rule count " + var4);
            }

            for (int var5 = 0; var5 < var4; var5++) {
                String var6 = var1 ? LegacyIO.ㅤࣦࣵࣥ(var0) : var0.readUtf();
                Object var7 = ㅤࣩ࣮ࣼ.ㅤࣦࣵࣥ(var0);
                ㅤࣣ࣫ࣳ var8;
                if ((var8 = RuleRegistry.ㅤࣦࣵࣥ(var6)) != null && var8.ㅤ࣮࣭ࣺ(var10)) {
                    Object var9;
                    if ((var9 = var8.ㅤ࣮࣭ࣺ(var7)) == null) {
                        ㅤ࣮࣭ࣺ.warn("Ignoring invalid value {} of rule {} in rule snapshot, using preset value", var7, var6);
                    } else {
                        var3[var8.ㅤࣲ࣯ࣣ] = var9;
                    }
                }
            }

            return new ㅤࣱࣾ࣫(var10, var3);
        } else {
            throw new IllegalArgumentException("Unsupported rule snapshot version " + var2);
        }
    }

    private ㅤࣱࣾ࣫(RulePreset var1, Object[] var2) {
        this.ㅤ࣯ࣴ࣪ = var1;
        this.ㅤࣱࣳࣥ = var2;
    }

    private static Object[] ㅤ࣮࣭ࣺ(RulePreset var0) {
        List var1;
        Object[] var2 = new Object[(var1 = RuleRegistry.ㅤ࣮࣭ࣺ()).size()];

        for (ㅤࣣ࣫ࣳ var3 : var1) {
            var2[var3.ㅤࣲ࣯ࣣ] = var3.ㅤࣺ࣬ࣾ(var0);
        }

        return var2;
    }

    public static ㅤࣱࣾ࣫ ㅤࣦࣵࣥ(RulePreset var0) {
        return new ㅤࣱࣾ࣫(var0, ㅤ࣮࣭ࣺ(var0));
    }

    static ㅤࣱࣾ࣫ ㅤࣺ࣬ࣾ(RulePreset var0) {
        List var1;
        Object[] var2 = new Object[(var1 = RuleRegistry.ㅤ࣮࣭ࣺ()).size()];

        for (ㅤࣣ࣫ࣳ var3 : var1) {
            var2[var3.ㅤࣲ࣯ࣣ] = var3.ㅤࣦࣨࣻ();
        }

        return new ㅤࣱࣾ࣫(var0, var2);
    }

    public RulePreset ㅤࣦࣵࣥ() {
        return this.ㅤ࣯ࣴ࣪;
    }

    public <T> T ㅤࣦࣵࣥ(ㅤࣣ࣫ࣳ<T> var1) {
        return (T)this.ㅤࣱࣳࣥ[var1.ㅤࣲ࣯ࣣ];
    }

    public Object ㅤࣺ࣬ࣾ(ㅤࣣ࣫ࣳ<?> var1) {
        return this.ㅤࣱࣳࣥ[var1.ㅤࣲ࣯ࣣ];
    }

    public <T> ㅤࣱࣾ࣫ ㅤࣦࣵࣥ(ㅤࣣ࣫ࣳ<T> var1, T var2) {
        Object[] var3;
        (var3 = (Object[])this.ㅤࣱࣳࣥ.clone())[var1.ㅤࣲ࣯ࣣ] = Objects.requireNonNull(var2);
        return new ㅤࣱࣾ࣫(this.ㅤ࣯ࣴ࣪, var3);
    }

    public boolean ㅤ࣮࣭ࣺ(ㅤࣣ࣫ࣳ<?> var1) {
        return var1.ㅤ࣮࣭ࣺ(this.ㅤ࣯ࣴ࣪) && !Objects.equals(this.ㅤࣱࣳࣥ[var1.ㅤࣲ࣯ࣣ], var1.ㅤࣺ࣬ࣾ(this.ㅤ࣯ࣴ࣪));
    }

    public List<ㅤࣣ࣫ࣳ<?>> ㅤࣺ࣬ࣾ() {
        ArrayList var1 = new ArrayList();

        for (ㅤࣣ࣫ࣳ var3 : RuleRegistry.ㅤ࣮࣭ࣺ()) {
            if (this.ㅤ࣮࣭ࣺ(var3)) {
                var1.add(var3);
            }
        }

        return var1;
    }

    public int ㅤ࣮࣭ࣺ() {
        int var1 = 0;

        for (ㅤࣣ࣫ࣳ var3 : RuleRegistry.ㅤ࣮࣭ࣺ()) {
            if (this.ㅤ࣮࣭ࣺ(var3)) {
                var1++;
            }
        }

        return var1;
    }

    public List<ㅤࣣ࣫ࣳ<?>> ㅤࣦࣵࣥ(ㅤࣱࣾ࣫ var1) {
        ArrayList var2 = new ArrayList();

        for (ㅤࣣ࣫ࣳ var4 : RuleRegistry.ㅤ࣮࣭ࣺ()) {
            if (!Objects.equals(this.ㅤࣱࣳࣥ[var4.ㅤࣲ࣯ࣣ], var1.ㅤࣱࣳࣥ[var4.ㅤࣲ࣯ࣣ])) {
                var2.add(var4);
            }
        }

        return var2;
    }

    public boolean ㅤࣺ࣬ࣾ(ㅤࣱࣾ࣫ var1) {
        return Arrays.equals(this.ㅤࣱࣳࣥ, var1.ㅤࣱࣳࣥ);
    }

    public long ㅤࣦࣨࣻ() {
        if (!this.ㅤࣹࣳࣷ) {
            ArrayList var1;
            (var1 = new ArrayList<>(RuleRegistry.ㅤ࣮࣭ࣺ())).sort(Comparator.comparing(var0 -> var0.ㅤ࣮࣭ࣺ));

            try {
                MessageDigest var2 = MessageDigest.getInstance("SHA-256");

                for (ㅤࣣ࣫ࣳ var3 : var1) {
                    var2.update((var3.ㅤ࣮࣭ࣺ + "\u0000" + var3.ㅤࣺ࣬ࣾ() + "\u0000" + var3.ㅤࣥࣼࣷ(this.ㅤࣱࣳࣥ[var3.ㅤࣲ࣯ࣣ]) + "\n").getBytes(StandardCharsets.UTF_8));
                }

                byte[] var7 = var2.digest();
                long var9 = 0L;

                for (int var8 = 0; var8 < 8; var8++) {
                    var9 = var9 << 8 | var7[var8] & 0xFF;
                }

                this.ㅤࣥࣼࣷ = var9;
            } catch (NoSuchAlgorithmException var5) {
                throw new IllegalStateException(var5);
            }

            this.ㅤࣹࣳࣷ = true;
        }

        return this.ㅤࣥࣼࣷ;
    }

    public MutableComponent ㅤ࣯ࣴ࣪() {
        int var1;
        return (var1 = this.ㅤ࣮࣭ࣺ()) == 0
            ? this.ㅤ࣯ࣴ࣪.ㅤ࣯ࣴ࣪().withStyle(this.ㅤ࣯ࣴ࣪.color)
            : Component.translatable("gtocore.rule.customized", new Object[]{this.ㅤ࣯ࣴ࣪.ㅤ࣯ࣴ࣪(), var1}).withStyle(this.ㅤ࣯ࣴ࣪.color);
    }

    public MutableComponent ㅤࣱࣳࣥ() {
        int var1;
        return (var1 = this.ㅤ࣮࣭ࣺ()) == 0
            ? this.ㅤ࣯ࣴ࣪.ㅤࣱࣳࣥ()
            : Component.translatable("gtocore.rule.tag", new Object[]{Component.translatable("gtocore.rule.customized", new Object[]{this.ㅤ࣯ࣴ࣪.ㅤ࣯ࣴ࣪(), var1})})
                .withStyle(this.ㅤ࣯ࣴ࣪.color);
    }

    public byte[] ㅤࣥࣼࣷ() {
        ByteBuf var1 = ByteBufAllocator.DEFAULT.buffer();

        byte[] var2;
        try {
            ㅤࣺ࣬ࣾ.encode(new FriendlyByteBuf(var1), this);
            var2 = new byte[var1.readableBytes()];
            var1.readBytes(var2);
        } finally {
            var1.release();
        }

        return var2;
    }

    public static ㅤࣱࣾ࣫ ㅤࣦࣵࣥ(byte[] var0) throws IOException {
        ByteBuf var10 = Unpooled.wrappedBuffer(var0);

        try {
            FriendlyByteBuf var1 = new FriendlyByteBuf(var10);

            RuntimeException var2;
            try {
                ㅤࣱࣾ࣫ var3 = ㅤࣦࣵࣥ(var1, false);
                if (!var10.isReadable()) {
                    return var3;
                }

                var2 = new IllegalArgumentException("Rule snapshot has " + var10.readableBytes() + " trailing bytes");
            } catch (RuntimeException var8) {
                var2 = var8;
            }

            var10.readerIndex(0);

            try {
                ㅤࣱࣾ࣫ var11 = ㅤࣦࣵࣥ(var1, true);
                if (!var10.isReadable()) {
                    return var11;
                }
            } catch (RuntimeException var7) {
                var2.addSuppressed(var7);
            }

            throw new IOException("Unreadable rule snapshot", var2);
        } finally {
            var10.release();
        }
    }

    @Override
    public boolean equals(Object var1) {
        if (this == var1) {
            return true;
        } else {
            return var1 instanceof ㅤࣱࣾ࣫ var2 ? this.ㅤ࣯ࣴ࣪ == var2.ㅤ࣯ࣴ࣪ && Arrays.equals(this.ㅤࣱࣳࣥ, var2.ㅤࣱࣳࣥ) : false;
        }
    }

    @Override
    public int hashCode() {
        return 31 * this.ㅤ࣯ࣴ࣪.hashCode() + Arrays.hashCode(this.ㅤࣱࣳࣥ);
    }
}
