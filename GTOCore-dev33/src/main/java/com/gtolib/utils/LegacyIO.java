package com.gtolib.utils;

import com.gregtechceu.gtceu.datasynclib.GTDataFixer;
import com.gto.datasynclib.datastream.codec.StreamDecoder;
import com.gto.datasynclib.datastream.codec.ValueOps;
import com.gto.datasynclib.util.NbtUtil;
import com.gto.datasynclib.util.ValueCodecs;
import io.netty.buffer.ByteBufInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.Collection;
import java.util.Map;
import java.util.UUID;
import java.util.function.IntFunction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.ApiStatus.ScheduledForRemoval;

@Deprecated(since = "0.6.0", forRemoval = true)
@ScheduledForRemoval(inVersion = "0.7.0")
public final class LegacyIO {
    public static final StreamDecoder<FriendlyByteBuf, String> ㅤࣦࣵࣥ = LegacyIO::ㅤࣦࣵࣥ;
    public static final StreamDecoder<FriendlyByteBuf, ResourceLocation> ㅤࣺ࣬ࣾ = LegacyIO::ㅤࣺ࣬ࣾ;
    public static final StreamDecoder<FriendlyByteBuf, UUID> ㅤ࣮࣭ࣺ = var0 -> UUID.fromString(ㅤࣦࣵࣥ(var0));

    private LegacyIO() {
    }

    public static String ㅤࣦࣵࣥ(FriendlyByteBuf var0) {
        try {
            return new DataInputStream(new ByteBufInputStream(var0)).readUTF();
        } catch (IOException var1) {
            throw new UncheckedIOException(var1);
        }
    }

    public static ResourceLocation ㅤࣺ࣬ࣾ(FriendlyByteBuf var0) {
        return RLUtils.fromNamespaceAndPath(ㅤࣦࣵࣥ(var0), ㅤࣦࣵࣥ(var0));
    }

    public static <T, C extends Collection<T>> C ㅤࣦࣵࣥ(FriendlyByteBuf var0, IntFunction<C> var1, StreamDecoder<? super FriendlyByteBuf, ? extends T> var2) {
        int var3 = ㅤ࣮࣭ࣺ(var0);
        Collection var5 = (Collection)var1.apply(var3);

        for (int var4 = 0; var4 < var3; var4++) {
            var5.add(var2.decode(var0));
        }

        return (C)var5;
    }

    public static <K, V, M extends Map<K, V>> M ㅤࣦࣵࣥ(
        FriendlyByteBuf var0,
        IntFunction<M> var1,
        StreamDecoder<? super FriendlyByteBuf, ? extends K> var2,
        StreamDecoder<? super FriendlyByteBuf, ? extends V> var3
    ) {
        int var4 = ㅤ࣮࣭ࣺ(var0);
        Map var7 = (Map)var1.apply(var4);

        for (int var5 = 0; var5 < var4; var5++) {
            Object var6 = var2.decode(var0);
            var7.put(var6, var3.decode(var0));
        }

        return (M)var7;
    }

    @Nullable
    public static CompoundTag legacyCompound(ValueOps var0, @Nullable Object var1) {
        if (var1 == null) {
            return null;
        } else if (var0.isStringMap(var1)) {
            return (CompoundTag)GTDataFixer.COMPOUND_TAG.decode(var0, var1);
        } else if (!var0.isCustom(var1)) {
            return null;
        } else {
            int var2;
            if ((var2 = var0.getCustomId(var1)) == NbtUtil.COMPOUND_TAG_TYPE.id()) {
                return (CompoundTag)ValueCodecs.COMPOUND_TAG.decode(var0, var1);
            } else if (var2 == NbtUtil.TAG_TYPE.id()) {
                Object var3;
                CompoundTag var4;
                return (var3 = ValueCodecs.TAG.decode(var0, var1)) instanceof CompoundTag ? (var4 = (CompoundTag)var3) : null;
            } else {
                return null;
            }
        }
    }

    private static int ㅤ࣮࣭ࣺ(FriendlyByteBuf var0) {
        int var1;
        if ((var1 = var0.readInt()) >= 0 && var1 <= var0.readableBytes()) {
            return var1;
        } else {
            throw new IllegalStateException("legacy container size " + var1 + " exceeds the " + var0.readableBytes() + " bytes left");
        }
    }
}
