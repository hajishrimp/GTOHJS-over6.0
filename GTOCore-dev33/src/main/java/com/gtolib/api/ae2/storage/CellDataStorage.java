package com.gtolib.api.ae2.storage;

import appeng.api.stacks.AEKey;
import appeng.api.stacks.AEKeyBigMap;
import appeng.api.stacks.AEKeyLongMap;
import appeng.api.storage.MEStorage.AvailableStacksCache;
import com.gto.datasynclib.datastream.codec.StreamCodec;
import com.gtolib.ㅤࣶ࣮ࣴ;
import com.gtolib.api.annotation.KeepName;
import com.gtolib.utils.FileUtils;
import it.unimi.dsi.fastutil.objects.Reference2LongMap.Entry;
import java.io.File;
import java.util.UUID;
import lombok.Generated;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.network.FriendlyByteBuf;
import org.jetbrains.annotations.NotNull;

@KeepName
public class CellDataStorage {
    public static final int ㅤࣦࣵࣥ = 1;
    public static final CellDataStorage EMPTY = new CellDataStorage() {
        @Override
        public double getBytes() {
            return 0.0;
        }

        @Override
        public AEKeyLongMap getStoredMap() {
            return AEKeyLongMap.EMPTY;
        }
    };
    private boolean ㅤࣱࣳࣥ;
    private double ㅤࣥࣼࣷ;
    AEKeyLongMap<AEKey> ㅤࣹࣳࣷ;
    public final AvailableStacksCache ㅤ࣮࣭ࣺ = new AvailableStacksCache(var1 -> {
        AEKeyLongMap var2 = this.ㅤࣹࣳࣷ;
        if (this.ㅤࣹࣳࣷ != null) {
            var1.addAll(var2);
        }
    });
    public static final StreamCodec<FriendlyByteBuf, CellDataStorage> ㅤࣦࣨࣻ;
    public static final StreamCodec<FriendlyByteBuf, CellDataStorage> ㅤ࣯ࣴ࣪ = ㅤࣦࣨࣻ = new StreamCodec<FriendlyByteBuf, CellDataStorage>() {
        public void ㅤࣦࣵࣥ(FriendlyByteBuf var1, CellDataStorage var2) {
            if (var2 != CellDataStorage.EMPTY && var2.ㅤࣹࣳࣷ != null && !var2.ㅤࣹࣳࣷ.isEmpty()) {
                var1.writeInt(var2.ㅤࣹࣳࣷ.size());
                var2.ㅤࣹࣳࣷ.fastForEach((var1x, var2x) -> {
                    var1.writeNbt(var1x.toTagGeneric());
                    var1.writeLong(var2x);
                });
            } else {
                var1.writeInt(0);
            }
        }

        public CellDataStorage ㅤࣦࣵࣥ(FriendlyByteBuf var1) {
            CellDataStorage var2 = new CellDataStorage();
            int var3;
            if ((var3 = var1.readInt()) > 0) {
                var2.ㅤࣹࣳࣷ = new AEKeyLongMap(var3);

                for (int var4 = 0; var4 < var3; var4++) {
                    var2.ㅤࣹࣳࣷ.set(AEKey.fromTagGeneric(var1.readNbt()), var1.readLong());
                }

                var2.ㅤࣦࣵࣥ();
            }

            return var2;
        }
    };

    public CellDataStorage() {
        this.ㅤ࣮࣭ࣺ.setTickUpdate(false);
    }

    public static CellDataStorage get(@NotNull UUID var0) {
        return ㅤࣶ࣮ࣴ.ㅤ࣮࣭ࣺ.ㅤࣦࣵࣥ(var0);
    }

    public void ㅤࣦࣵࣥ(BigCellDataStorage var1) {
        if (var1.getStoredMap() != null && !var1.getStoredMap().isEmpty()) {
            if (this.ㅤࣹࣳࣷ == null) {
                this.ㅤࣹࣳࣷ = new AEKeyLongMap(var1.getStoredMap().size());
            }

            var1.getStoredMap().fastForEachLong((var1x, var2) -> this.ㅤࣹࣳࣷ.insert(var1x, var2));
            var1.ㅤࣦࣵࣥ((AEKeyBigMap<AEKey>)null);
            this.ㅤࣦࣵࣥ();
            this.ㅤࣺ࣬ࣾ();
        }
    }

    public void ㅤࣦࣵࣥ(AEKey var1, long var2) {
        if (var2 != 0L) {
            this.ㅤࣥࣼࣷ = this.ㅤࣥࣼࣷ + (double)var2 / var1.getAmountPerByte();
        }
    }

    public void ㅤࣦࣵࣥ() {
        AEKeyLongMap var1 = this.ㅤࣹࣳࣷ;
        double var2 = 0.0;
        if (var1 != null) {
            for (Entry var4 : var1) {
                var2 += (double)var4.getLongValue() / ((AEKey)var4.getKey()).getAmountPerByte();
            }
        }

        this.ㅤࣥࣼࣷ = var2;
    }

    public static CellDataStorage ㅤࣦࣵࣥ(File var0) {
        return var0.exists() ? FileUtils.ㅤࣦࣵࣥ(var0, ㅤࣦࣨࣻ, ㅤ࣯ࣴ࣪) : new CellDataStorage();
    }

    public static CellDataStorage ㅤࣦࣵࣥ(CompoundTag var0) {
        ListTag var1 = var0.getList("k", 10);
        long[] var4 = var0.getLongArray("a");
        CellDataStorage var2;
        (var2 = new CellDataStorage()).ㅤࣹࣳࣷ = new AEKeyLongMap(var4.length);

        for (int var3 = 0; var3 < var4.length; var3++) {
            var2.ㅤࣹࣳࣷ.set(AEKey.fromTagGeneric((CompoundTag)var1.get(var3)), var4[var3]);
        }

        var2.ㅤࣦࣵࣥ();
        var2.ㅤࣱࣳࣥ = true;
        return var2;
    }

    public void ㅤࣺ࣬ࣾ() {
        ㅤࣶ࣮ࣴ.ㅤ࣮࣭ࣺ.setDirty(true);
        this.ㅤࣱࣳࣥ = true;
        this.ㅤ࣮࣭ࣺ.markAsDirty();
    }

    public void ㅤࣦࣵࣥ(AEKey var1) {
        ㅤࣶ࣮ࣴ.ㅤ࣮࣭ࣺ.setDirty(true);
        this.ㅤࣱࣳࣥ = true;
        this.ㅤ࣮࣭ࣺ.markAsDirty(var1);
    }

    public void ㅤࣺ࣬ࣾ(AEKey var1) {
        this.ㅤ࣮࣭ࣺ.markAsDirty(var1);
    }

    public void ㅤ࣮࣭ࣺ() {
        ㅤࣶ࣮ࣴ.ㅤ࣮࣭ࣺ.setDirty(true);
        this.ㅤࣱࣳࣥ = true;
    }

    @Generated
    public void ㅤࣦࣵࣥ(boolean var1) {
        this.ㅤࣱࣳࣥ = var1;
    }

    @Generated
    public boolean ㅤࣦࣨࣻ() {
        return this.ㅤࣱࣳࣥ;
    }

    @Generated
    public void ㅤࣦࣵࣥ(double var1) {
        this.ㅤࣥࣼࣷ = var1;
    }

    @Generated
    public double getBytes() {
        return this.ㅤࣥࣼࣷ;
    }

    @Generated
    public void ㅤࣦࣵࣥ(AEKeyLongMap<AEKey> var1) {
        this.ㅤࣹࣳࣷ = var1;
    }

    @Generated
    public AEKeyLongMap<AEKey> getStoredMap() {
        return this.ㅤࣹࣳࣷ;
    }
}
