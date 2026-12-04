package com.gtolib;

import com.gto.datasynclib.util.VersionedFriendlyByteBuf;
import com.gto.datasynclib.util.holder.BooleanHolder;
import com.gto.fastcollection.fastutil.O2OOpenCacheHashMap;
import com.gtolib.api.ae2.storage.BigCellDataStorage;
import com.gtolib.api.ae2.storage.CellDataStorage;
import com.gtolib.api.misc.FastSavedData;
import com.gtolib.utils.FileUtils;
import com.gtolib.utils.ServerUtils;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.Object2ObjectMap.Entry;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.UUID;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.TickTask;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ㅤࣶ࣮ࣴ extends FastSavedData {
    public static final String ㅤࣦࣵࣥ = "storage_cell_data";
    public static final int ㅤࣺ࣬ࣾ = 1;
    public static ㅤࣶ࣮ࣴ ㅤ࣮࣭ࣺ = new ㅤࣶ࣮ࣴ();
    private final Object2ObjectOpenHashMap<UUID, CellDataStorage> ㅤࣦࣨࣻ = new O2OOpenCacheHashMap();
    private final Object2ObjectOpenHashMap<UUID, BigCellDataStorage> ㅤ࣯ࣴ࣪ = new O2OOpenCacheHashMap();
    private File ㅤࣱࣳࣥ;
    private File ㅤࣥࣼࣷ;
    @Nullable
    private File ㅤࣹࣳࣷ;

    public ㅤࣶ࣮ࣴ() {
        this.ㅤࣦࣵࣥ(GTOCore.ㅤࣺ࣬ࣾ("cell_data"), null);
    }

    public ㅤࣶ࣮ࣴ(CompoundTag var1) {
        ListTag var2;
        int var3 = (var2 = var1.getList("l", 10)).size();

        for (int var4 = 0; var4 < var3; var4++) {
            CompoundTag var5 = var2.getCompound(var4);
            this.ㅤࣦࣨࣻ.put(var5.getUUID("u"), CellDataStorage.ㅤࣦࣵࣥ(var5.getCompound("d")));
        }

        ListTag var8;
        var3 = (var8 = var1.getList("b", 10)).size();

        for (int var9 = 0; var9 < var3; var9++) {
            var1 = var8.getCompound(var9);
            this.ㅤ࣯ࣴ࣪.put(var1.getUUID("u"), BigCellDataStorage.ㅤࣦࣵࣥ(var1.getCompound("d")));
        }

        this.setDirty(true);
    }

    public void ㅤࣦࣵࣥ(File var1, File var2) {
        this.ㅤࣱࣳࣥ = new File(var1, "a");
        this.ㅤࣥࣼࣷ = new File(var1, "b");
        this.ㅤࣹࣳࣷ = var2;
    }

    public static ㅤࣶ࣮ࣴ ㅤࣦࣵࣥ(VersionedFriendlyByteBuf var0) {
        return ㅤࣺ࣬ࣾ(var0);
    }

    public static ㅤࣶ࣮ࣴ ㅤࣦࣵࣥ(FriendlyByteBuf var0) {
        try {
            return ㅤࣺ࣬ࣾ(var0);
        } catch (Throwable var1) {
            return null;
        }
    }

    private static ㅤࣶ࣮ࣴ ㅤࣺ࣬ࣾ(FriendlyByteBuf var0) {
        return var0.readByte() == 1 ? new ㅤࣶ࣮ࣴ() : null;
    }

    @Override
    public int version() {
        return 1;
    }

    @Override
    public void save(FriendlyByteBuf var1) {
        var1.writeByte(1);
    }

    @Override
    public void save(@NotNull File var1) {
        if (this.isDirty()) {
            ObjectIterator var7 = this.ㅤࣦࣨࣻ.object2ObjectEntrySet().fastIterator();

            while (var7.hasNext()) {
                Entry var2;
                CellDataStorage var3;
                if ((var3 = (CellDataStorage)(var2 = (Entry)var7.next()).getValue()).getStoredMap() == null || var3.getStoredMap().isEmpty()) {
                    try {
                        Files.deleteIfExists(new File(this.ㅤࣱࣳࣥ, ((UUID)var2.getKey()).toString()).toPath());
                    } catch (IOException var6) {
                    }
                } else if (var3.ㅤࣦࣨࣻ()) {
                    FileUtils.ㅤࣦࣵࣥ(var3, new File(this.ㅤࣱࣳࣥ, ((UUID)var2.getKey()).toString()), 1, CellDataStorage.ㅤࣦࣨࣻ);
                    var3.ㅤࣦࣵࣥ(false);
                }
            }

            ObjectIterator var8 = this.ㅤ࣯ࣴ࣪.object2ObjectEntrySet().fastIterator();

            while (var8.hasNext()) {
                BigCellDataStorage var4;
                Entry var9;
                if ((var4 = (BigCellDataStorage)(var9 = (Entry)var8.next()).getValue()).getStoredMap() == null || var4.getStoredMap().isEmpty()) {
                    try {
                        Files.deleteIfExists(new File(this.ㅤࣥࣼࣷ, ((UUID)var9.getKey()).toString()).toPath());
                    } catch (IOException var5) {
                    }
                } else if (var4.ㅤࣦࣨࣻ()) {
                    FileUtils.ㅤࣦࣵࣥ(var4, new File(this.ㅤࣥࣼࣷ, ((UUID)var9.getKey()).toString()), 1, BigCellDataStorage.ㅤࣦࣨࣻ);
                    var4.ㅤࣦࣵࣥ(false);
                }
            }

            this.setDirty(false);
        }
    }

    public CellDataStorage ㅤࣦࣵࣥ(@NotNull UUID var1) {
        BooleanHolder var2 = new BooleanHolder();
        CellDataStorage var3 = (CellDataStorage)this.ㅤࣦࣨࣻ.computeIfAbsent(var1, var3x -> {
            var2.value = true;
            File var5 = new File(this.ㅤࣱࣳࣥ, var1.toString());
            var3x = new File(this.ㅤࣥࣼࣷ, var1.toString());
            CellDataStorage var6 = CellDataStorage.ㅤࣦࣵࣥ(var5);
            BigCellDataStorage var4;
            if ((var4 = (BigCellDataStorage)this.ㅤ࣯ࣴ࣪.get(var1)) != null) {
                var6.ㅤࣦࣵࣥ(var4);
            } else if (var3x.exists()) {
                var4 = BigCellDataStorage.ㅤࣦࣵࣥ(var3x);
                this.ㅤ࣯ࣴ࣪.put(var1, var4);
                var6.ㅤࣦࣵࣥ(var4);
            }

            return var6;
        });
        if (var2.value) {
            ServerUtils.getServer().tell(new TickTask(0, this::ㅤࣦࣵࣥ));
        }

        return var3;
    }

    public BigCellDataStorage ㅤࣺ࣬ࣾ(@NotNull UUID var1) {
        BooleanHolder var2 = new BooleanHolder(false);
        BigCellDataStorage var3 = (BigCellDataStorage)this.ㅤ࣯ࣴ࣪.computeIfAbsent(var1, var3x -> {
            var2.value = false;
            File var5 = new File(this.ㅤࣱࣳࣥ, var1.toString());
            var3x = BigCellDataStorage.ㅤࣦࣵࣥ(new File(this.ㅤࣥࣼࣷ, var1.toString()));
            CellDataStorage var4;
            if ((var4 = (CellDataStorage)this.ㅤࣦࣨࣻ.get(var1)) != null) {
                var3x.ㅤࣦࣵࣥ(var4);
            } else if (var5.exists()) {
                var4 = CellDataStorage.ㅤࣦࣵࣥ(var5);
                this.ㅤࣦࣨࣻ.put(var1, var4);
                var3x.ㅤࣦࣵࣥ(var4);
            }

            return var3x;
        });
        if (var2.value) {
            ServerUtils.getServer().tell(new TickTask(0, this::ㅤࣦࣵࣥ));
        }

        return var3;
    }

    public void ㅤࣦࣵࣥ() {
        if (this.ㅤࣹࣳࣷ != null) {
            this.save(this.ㅤࣹࣳࣷ);
        }
    }
}
