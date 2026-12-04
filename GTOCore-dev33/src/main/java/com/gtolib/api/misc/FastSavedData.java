package com.gtolib.api.misc;

import com.gto.datasynclib.datastream.codec.StreamDecoder;
import com.gto.datasynclib.util.VersionedFriendlyByteBuf;
import com.gtolib.GTOCore;
import com.gtolib.utils.FileUtils;
import java.io.File;
import java.util.function.Supplier;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.level.storage.DimensionDataStorage;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class FastSavedData extends SavedData {
    public static <T extends FastSavedData> T get(
        String var0,
        DimensionDataStorage var1,
        StreamDecoder<? super VersionedFriendlyByteBuf, T> var2,
        StreamDecoder<? super FriendlyByteBuf, T> var3,
        Supplier<T> var4
    ) {
        FastSavedData var5;
        if ((var5 = getFromFile(var0, var1, var2, var3)) != null) {
            return (T)var5;
        }

        FastSavedData var6 = (FastSavedData)var4.get();
        var1.cache.put(var0, var6);
        return (T)var6;
    }

    @Nullable
    public static <T extends FastSavedData> T getFromFile(
        String var0, DimensionDataStorage var1, StreamDecoder<? super VersionedFriendlyByteBuf, T> var2, StreamDecoder<? super FriendlyByteBuf, T> var3
    ) {
        SavedData var4;
        if ((var4 = (SavedData)var1.cache.get(var0)) != null) {
            return (T)var4;
        }

        File var6;
        if ((var6 = var1.getDataFile(var0)).exists()) {
            try {
                var4 = FileUtils.ㅤࣦࣵࣥ(var6, var2, var3);
            } catch (RuntimeException var5) {
                GTOCore.LOGGER.error("Saved data {} is unreadable; starting it empty, the original is kept beside it", var0, var5);
                var4 = null;
            }

            if (var4 != null) {
                var1.cache.put(var0, var4);
                return (T)var4;
            }
        }

        return null;
    }

    public abstract int version();

    public abstract void save(FriendlyByteBuf var1);

    @NotNull
    public final CompoundTag save(CompoundTag var1) {
        return var1;
    }

    public void save(@NotNull File var1) {
        if (this.isDirty()) {
            FileUtils.ㅤࣦࣵࣥ(this, var1, this.version(), (var0, var1x) -> var1x.save(var0));
            this.setDirty(false);
        }
    }
}
