package com.gtolib;

import com.gto.datasynclib.datastream.codec.ByteBufCodecs;
import com.gto.datasynclib.datastream.codec.StreamCodec;
import com.gto.datasynclib.util.ByteBufCodecExtends;
import com.gto.datasynclib.util.FileUtil;
import com.gto.datasynclib.util.VersionedFriendlyByteBuf;
import com.gto.fastcollection.fastutil.O2OOpenCacheHashMap;
import com.gto.fastcollection.fastutil.OpenCacheHashSet;
import com.gtolib.api.data.GTODimensions;
import com.gtolib.api.misc.FastSavedData;
import com.gtolib.utils.LegacyIO;
import com.gtolib.utils.RLUtils;
import com.mojang.logging.LogUtils;
import io.netty.buffer.ByteBuf;
import it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import lombok.Generated;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtIo;
import net.minecraft.nbt.Tag;
import net.minecraft.nbt.TagParser;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;

public final class ㅤࣦ࣭ࣻ extends FastSavedData {
    private static final Logger ㅤ࣮࣭ࣺ = LogUtils.getLogger();
    public static final int ㅤࣦࣵࣥ = 1;
    private static final StreamCodec<FriendlyByteBuf, CompoundTag> ㅤࣦࣨࣻ = ㅤ࣭࣪࣪.ㅤࣦࣵࣥ(ByteBufCodecExtends.COMPOUND_TAG_CODEC);
    private static final StreamCodec<FriendlyByteBuf, ResourceKey<Level>> ㅤ࣯ࣴ࣪ = RLUtils.ㅤࣦࣵࣥ
        .convert(ResourceKey::location, var0 -> ResourceKey.create(Registries.DIMENSION, var0));
    private static final StreamCodec<FriendlyByteBuf, Set<ResourceKey<Level>>> ㅤࣱࣳࣥ = ByteBufCodecs.collection(OpenCacheHashSet::new, ㅤ࣯ࣴ࣪);
    private static final StreamCodec<FriendlyByteBuf, UUID> ㅤࣥࣼࣷ = ByteBufCodecs.STRING_UTF8.convert(UUID::toString, UUID::fromString);
    private static final StreamCodec<FriendlyByteBuf, Map<UUID, Set<ResourceKey<Level>>>> ㅤࣹࣳࣷ = ByteBufCodecs.map(O2OOpenCacheHashMap::new, ㅤࣥࣼࣷ, ㅤࣱࣳࣥ);
    private static final StreamCodec<FriendlyByteBuf, String> ㅤࣲ࣯ࣣ = new StreamCodec<FriendlyByteBuf, String>() {
        public String ㅤࣦࣵࣥ(FriendlyByteBuf var1) {
            byte[] var2 = new byte[var1.readInt()];
            var1.readBytes(var2);
            return new String(ㅤࣦ࣭ࣻ.ㅤࣦࣵࣥ(var2), StandardCharsets.UTF_8);
        }

        public void ㅤࣦࣵࣥ(FriendlyByteBuf var1, String var2) {
            byte[] var3 = ㅤࣦ࣭ࣻ.ㅤࣦࣵࣥ(var2.getBytes(StandardCharsets.UTF_8));
            var1.writeInt(var3.length);
            var1.writeBytes(var3);
        }
    };
    public static ㅤࣦ࣭ࣻ ㅤࣺ࣬ࣾ = new ㅤࣦ࣭ࣻ();
    private final Map<UUID, Set<ResourceKey<Level>>> ㅤࣲࣦࣻ = new O2OOpenCacheHashMap();
    private CompoundTag ㅤ࣭ࣤࣳ = new CompoundTag();
    private boolean ㅤࣰࣥࣳ;

    public static void ㅤࣦࣵࣥ(CompoundTag var0) {
        ㅤࣺ࣬ࣾ.ㅤ࣭ࣤࣳ = var0 == null ? new CompoundTag() : var0;
        ㅤࣺ࣬ࣾ.setDirty(true);
    }

    public static CompoundTag ㅤࣦࣵࣥ() {
        if (ㅤࣺ࣬ࣾ.ㅤ࣭ࣤࣳ == null) {
            ㅤࣺ࣬ࣾ.ㅤ࣭ࣤࣳ = new CompoundTag();
            ㅤࣺ࣬ࣾ.setDirty(true);
        }

        return ㅤࣺ࣬ࣾ.ㅤ࣭ࣤࣳ;
    }

    @Nullable
    public static CompoundTag ㅤࣦࣵࣥ(File var0) throws IOException {
        ByteBuf var1 = FileUtil.read(var0.toPath());

        try {
            if (var1.readableBytes() >= 2 && var1.getUnsignedShort(var1.readerIndex()) == 8075) {
                return NbtIo.readCompressed(var0).getCompound("data").getCompound("data");
            }

            try {
                return ((ㅤࣦ࣭ࣻ)FileUtil.readVersioned(var1, ㅤࣦ࣭ࣻ::ㅤࣦࣵࣥ)).ㅤ࣭ࣤࣳ;
            } catch (RuntimeException var6) {
                var1.readerIndex(0);
                ㅤࣦ࣭ࣻ var3;
                if ((var3 = ㅤࣦࣵࣥ(new FriendlyByteBuf(var1))) != null) {
                    return var3.ㅤ࣭ࣤࣳ;
                } else {
                    throw new IOException("Unreadable persistent data in " + var0, var6);
                }
            }
        } finally {
            var1.release();
        }
    }

    public ㅤࣦ࣭ࣻ() {
    }

    public ㅤࣦ࣭ࣻ(CompoundTag var1) {
        this();
        this.ㅤ࣭ࣤࣳ = var1.getCompound("data");

        for (CompoundTag var2 : var1.getList("l", 10)) {
            ReferenceOpenHashSet var3 = new ReferenceOpenHashSet();

            for (Tag var5 : var2.getList("p", 10)) {
                var3.add(GTODimensions.getDimensionKey(RLUtils.parse(((CompoundTag)var5).getString("n"))));
            }

            this.ㅤࣲࣦࣻ.put(var2.getUUID("u"), var3);
        }

        this.setDirty(true);
    }

    static byte[] ㅤࣦࣵࣥ(byte[] var0) {
        int var1 = 0;

        for (int var2 = var0.length; var1 < var2; var1++) {
            var0[var1] = (byte)(var0[var1] ^ 67);
        }

        return var0;
    }

    public static ㅤࣦ࣭ࣻ ㅤࣦࣵࣥ(VersionedFriendlyByteBuf var0) {
        ㅤࣦ࣭ࣻ var1;
        (var1 = new ㅤࣦ࣭ࣻ()).ㅤࣲࣦࣻ.putAll((Map<? extends UUID, ? extends Set<ResourceKey<Level>>>)ㅤࣹࣳࣷ.decode(var0));
        var1.ㅤ࣭ࣤࣳ = (CompoundTag)ㅤࣦࣨࣻ.decode(var0);
        var1.ㅤࣰࣥࣳ = var0.readBoolean();
        return var1;
    }

    public static ㅤࣦ࣭ࣻ ㅤࣦࣵࣥ(FriendlyByteBuf var0) {
        ㅤࣦ࣭ࣻ var1 = new ㅤࣦ࣭ࣻ();

        try {
            Map var2 = LegacyIO.ㅤࣦࣵࣥ(
                var0,
                O2OOpenCacheHashMap::new,
                LegacyIO.ㅤ࣮࣭ࣺ,
                var0x -> LegacyIO.ㅤࣦࣵࣥ(var0x, OpenCacheHashSet::new, var0xx -> ResourceKey.create(Registries.DIMENSION, LegacyIO.ㅤࣺ࣬ࣾ(var0xx)))
            );
            var1.ㅤࣲࣦࣻ.putAll(var2);
            var1.ㅤ࣭ࣤࣳ = TagParser.parseTag((String)ㅤࣲ࣯ࣣ.decode(var0));

            try {
                var1.ㅤࣰࣥࣳ = var0.readBoolean();
            } catch (Throwable var3) {
            }

            return var1;
        } catch (Throwable var4) {
            ㅤ࣮࣭ࣺ.error("common_data is neither a versioned file nor the pre-version layout", var4);
            return null;
        }
    }

    @Override
    public int version() {
        return 1;
    }

    @Override
    public void save(@NotNull FriendlyByteBuf var1) {
        ㅤࣹࣳࣷ.encode(var1, this.ㅤࣲࣦࣻ);
        ㅤࣦࣨࣻ.encode(var1, this.ㅤ࣭ࣤࣳ);
        var1.writeBoolean(this.ㅤࣰࣥࣳ);
        var1.writeInt(1);
    }

    public void ㅤࣺ࣬ࣾ() {
        this.ㅤࣰࣥࣳ = true;
        this.setDirty(true);
    }

    @Generated
    public Map<UUID, Set<ResourceKey<Level>>> ㅤ࣮࣭ࣺ() {
        return this.ㅤࣲࣦࣻ;
    }

    @Generated
    public boolean ㅤࣦࣨࣻ() {
        return this.ㅤࣰࣥࣳ;
    }
}
