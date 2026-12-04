package com.gtolib.api.ae2.storage;

import appeng.api.stacks.AEKey;
import appeng.api.stacks.AEKeyBigMap;
import appeng.api.stacks.AEKeyLongMap;
import appeng.api.stacks.U126;
import appeng.api.storage.MEStorage.AvailableStacksCache;
import com.gto.datasynclib.datastream.codec.StreamCodec;
import com.gto.datasynclib.util.VarInts;
import com.gtolib.ㅤࣶ࣮ࣴ;
import com.gtolib.api.annotation.KeepName;
import com.gtolib.utils.FileUtils;
import it.unimi.dsi.fastutil.objects.Reference2ObjectMap.Entry;
import java.io.File;
import java.util.UUID;
import lombok.Generated;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.network.FriendlyByteBuf;
import org.jetbrains.annotations.NotNull;

@KeepName
public class BigCellDataStorage {
    public static final BigCellDataStorage EMPTY = new BigCellDataStorage() {
        @Override
        public double getBytes() {
            return 0.0;
        }

        @Override
        public AEKeyBigMap<AEKey> getStoredMap() {
            return AEKeyBigMap.EMPTY;
        }
    };
    private boolean ㅤࣱࣳࣥ;
    private double ㅤࣥࣼࣷ;
    private AEKeyBigMap<AEKey> ㅤࣹࣳࣷ;
    public final AvailableStacksCache ㅤࣺ࣬ࣾ = new AvailableStacksCache(var1 -> {
        AEKeyBigMap var2 = this.ㅤࣹࣳࣷ;
        if (this.ㅤࣹࣳࣷ != null) {
            var1.addAll(var2);
        }
    });
    public static final int ㅤ࣮࣭ࣺ = 1;
    public static final StreamCodec<FriendlyByteBuf, BigCellDataStorage> ㅤࣦࣨࣻ = new StreamCodec<FriendlyByteBuf, BigCellDataStorage>() {
        public void ㅤࣦࣵࣥ(FriendlyByteBuf var1, BigCellDataStorage var2) {
            BigCellDataStorage.ㅤࣦࣵࣥ(var1, var2);
        }

        public BigCellDataStorage ㅤࣦࣵࣥ(FriendlyByteBuf var1) {
            return BigCellDataStorage.ㅤࣦࣵࣥ(var1, true);
        }
    };
    public static final StreamCodec<FriendlyByteBuf, BigCellDataStorage> ㅤ࣯ࣴ࣪ = new StreamCodec<FriendlyByteBuf, BigCellDataStorage>() {
        public void ㅤࣦࣵࣥ(FriendlyByteBuf var1, BigCellDataStorage var2) {
            BigCellDataStorage.ㅤࣦࣵࣥ(var1, var2);
        }

        public BigCellDataStorage ㅤࣦࣵࣥ(FriendlyByteBuf var1) {
            return BigCellDataStorage.ㅤࣦࣵࣥ(var1, false);
        }
    };

    public static BigCellDataStorage get(@NotNull UUID var0) {
        return ㅤࣶ࣮ࣴ.ㅤ࣮࣭ࣺ.ㅤࣺ࣬ࣾ(var0);
    }

    public BigCellDataStorage() {
        this.ㅤࣺ࣬ࣾ.setTickUpdate(false);
    }

    public void ㅤࣦࣵࣥ(CellDataStorage var1) {
        if (var1.getStoredMap() != null && !var1.getStoredMap().isEmpty()) {
            if (this.ㅤࣹࣳࣷ == null) {
                this.ㅤࣹࣳࣷ = new AEKeyBigMap(var1.getStoredMap().size());
            }

            var1.getStoredMap().fastForEach((var1x, var2) -> this.ㅤࣹࣳࣷ.addTo(var1x, var2));
            var1.ㅤࣦࣵࣥ((AEKeyLongMap<AEKey>)null);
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
        AEKeyBigMap var1 = this.ㅤࣹࣳࣷ;
        double var2 = 0.0;
        if (var1 != null) {
            for (Entry var4 : var1) {
                var2 += ((U126)var4.getValue()).doubleValue() / ((AEKey)var4.getKey()).getAmountPerByte();
            }
        }

        this.ㅤࣥࣼࣷ = var2;
    }

    public static BigCellDataStorage ㅤࣦࣵࣥ(File var0) {
        return var0.exists() ? FileUtils.ㅤࣦࣵࣥ(var0, ㅤࣦࣨࣻ, ㅤ࣯ࣴ࣪) : new BigCellDataStorage();
    }

    public static BigCellDataStorage ㅤࣦࣵࣥ(CompoundTag var0) {
        ListTag var1 = var0.getList("k", 10);
        ListTag var6 = var0.getList("a", 8);
        BigCellDataStorage var2;
        (var2 = new BigCellDataStorage()).ㅤࣹࣳࣷ = new AEKeyBigMap();

        for (int var3 = 0; var3 < var6.size(); var3++) {
            AEKey var4;
            if ((var4 = AEKey.fromTagGeneric((CompoundTag)var1.get(var3))) != null) {
                U126 var5;
                (var5 = new U126()).parseDecimal(var6.get(var3).getAsString());
                var2.ㅤࣹࣳࣷ.set(var4, var5);
            }
        }

        var2.ㅤࣦࣵࣥ();
        var2.ㅤࣱࣳࣥ = true;
        return var2;
    }

    public void ㅤࣺ࣬ࣾ() {
        ㅤࣶ࣮ࣴ.ㅤ࣮࣭ࣺ.setDirty(true);
        this.ㅤࣱࣳࣥ = true;
        this.ㅤࣺ࣬ࣾ.markAsDirty();
    }

    public void ㅤࣦࣵࣥ(AEKey var1) {
        ㅤࣶ࣮ࣴ.ㅤ࣮࣭ࣺ.setDirty(true);
        this.ㅤࣱࣳࣥ = true;
        this.ㅤࣺ࣬ࣾ.markAsDirty(var1);
    }

    public void ㅤࣺ࣬ࣾ(AEKey var1) {
        this.ㅤࣺ࣬ࣾ.markAsDirty(var1);
    }

    public void ㅤ࣮࣭ࣺ() {
        ㅤࣶ࣮ࣴ.ㅤ࣮࣭ࣺ.setDirty(true);
        this.ㅤࣱࣳࣥ = true;
    }

    static void ㅤࣦࣵࣥ(FriendlyByteBuf var0, BigCellDataStorage var1) {
        if (var1 != EMPTY && var1.ㅤࣹࣳࣷ != null && !var1.ㅤࣹࣳࣷ.isEmpty()) {
            var0.writeInt(var1.ㅤࣹࣳࣷ.size());
            var1.ㅤࣹࣳࣷ.forEach((var1x, var2) -> {
                var0.writeNbt(var1x.toTagGeneric());
                ㅤࣦࣵࣥ(var0, var2);
            });
        } else {
            var0.writeInt(0);
        }
    }

    private static void ㅤࣦࣵࣥ(FriendlyByteBuf var0, U126 var1) {
        var0.writeByteArray(var1.toByteArray());
    }

    private static U126 ㅤࣦࣵࣥ(FriendlyByteBuf var0) {
        return ㅤࣦࣵࣥ(var0.readByteArray());
    }

    private static U126 ㅤࣦࣵࣥ(byte[] var0) {
        U126 var1;
        (var1 = new U126()).fromByteArray(var0);
        return var1;
    }

    static BigCellDataStorage ㅤࣦࣵࣥ(FriendlyByteBuf var0, boolean var1) {
        BigCellDataStorage var2 = new BigCellDataStorage();
        int var3;
        if ((var3 = var0.readInt()) > 0) {
            var2.ㅤࣹࣳࣷ = new AEKeyBigMap(var3);

            for (int var4 = 0; var4 < var3; var4++) {
                AEKey var5 = AEKey.fromTagGeneric(var0.readNbt());
                U126 var6 = var1 ? ㅤࣦࣵࣥ(var0) : ㅤࣺ࣬ࣾ(var0);
                if (var5 != null) {
                    var2.ㅤࣹࣳࣷ.set(var5, var6);
                }
            }

            var2.ㅤࣦࣵࣥ();
        }

        return var2;
    }

    private static U126 ㅤࣺ࣬ࣾ(FriendlyByteBuf var0) {
        int var1 = var0.readerIndex();
        int var2;
        if ((var2 = VarInts.read(var0)) <= 0 || var2 > var0.readableBytes()) {
            var0.readerIndex(var1);
            var2 = var0.readInt();
        }

        byte[] var3 = new byte[var2];
        var0.readBytes(var3);
        return ㅤࣦࣵࣥ(var3);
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
    public void ㅤࣦࣵࣥ(AEKeyBigMap<AEKey> var1) {
        this.ㅤࣹࣳࣷ = var1;
    }

    @Generated
    public AEKeyBigMap<AEKey> getStoredMap() {
        return this.ㅤࣹࣳࣷ;
    }
}
