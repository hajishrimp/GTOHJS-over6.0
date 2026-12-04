package com.gtolib;

import com.gto.fastcollection.fastutil.O2OOpenCacheHashMap;
import java.util.Collection;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock.ReadLock;
import java.util.concurrent.locks.ReentrantReadWriteLock.WriteLock;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.saveddata.SavedData;
import org.jetbrains.annotations.NotNull;

public class ㅤࣾࣴ࣪ extends SavedData {
    private static final String ㅤࣦࣵࣥ = "all_wallets";
    private final O2OOpenCacheHashMap<UUID, ㅤࣹࣾࣤ> ㅤࣺ࣬ࣾ;
    private final ReentrantReadWriteLock ㅤ࣮࣭ࣺ = new ReentrantReadWriteLock();
    private final ReadLock ㅤࣦࣨࣻ = this.ㅤ࣮࣭ࣺ.readLock();
    private final WriteLock ㅤ࣯ࣴ࣪ = this.ㅤ࣮࣭ࣺ.writeLock();
    private final ㅤࣹࣾࣤ.ㅤ࣯ࣩࣥ ㅤࣱࣳࣥ = var1 -> {
        this.ㅤ࣯ࣴ࣪.lock();

        try {
            this.setDirty();
        } finally {
            this.ㅤ࣯ࣴ࣪.unlock();
        }
    };

    private ㅤࣾࣴ࣪() {
        this.ㅤࣺ࣬ࣾ = new O2OOpenCacheHashMap();
    }

    public static ㅤࣾࣴ࣪ ㅤࣦࣵࣥ(CompoundTag var0) {
        if (var0 == null) {
            throw new IllegalArgumentException("NBT tags cannot be empty.");
        }

        ㅤࣾࣴ࣪ var1 = new ㅤࣾࣴ࣪();
        ListTag var4 = var0.getList("all_wallets", 10);

        for (int var2 = 0; var2 < var4.size(); var2++) {
            CompoundTag var3 = var4.getCompound(var2);
            ㅤࣹࣾࣤ var5 = new ㅤࣹࣾࣤ(var3, var1.ㅤࣱࣳࣥ);
            var1.ㅤࣺ࣬ࣾ.put(var5.ㅤ࣯ࣴ࣪(), var5);
        }

        return var1;
    }

    @NotNull
    public CompoundTag save(@NotNull CompoundTag var1) {
        ListTag var2 = new ListTag();
        this.ㅤࣦࣨࣻ.lock();

        try {
            this.ㅤࣺ࣬ࣾ.values().forEach(var1x -> var2.add(var1x.ㅤࣦࣵࣥ()));
        } finally {
            this.ㅤࣦࣨࣻ.unlock();
        }

        var1.put("all_wallets", var2);
        return var1;
    }

    public ㅤࣹࣾࣤ ㅤࣦࣵࣥ(UUID var1, String var2) {
        if (var1 == null) {
            throw new IllegalArgumentException("Player UUID cannot be empty.");
        }

        if (var2 != null && !var2.isEmpty()) {
            this.ㅤ࣯ࣴ࣪.lock();

            try {
                ㅤࣹࣾࣤ var3;
                if ((var3 = (ㅤࣹࣾࣤ)this.ㅤࣺ࣬ࣾ.get(var1)) == null) {
                    var3 = new ㅤࣹࣾࣤ(var1, var2, this.ㅤࣱࣳࣥ);
                    this.ㅤࣺ࣬ࣾ.put(var1, var3);
                    this.setDirty();
                } else if (!var3.ㅤࣱࣳࣥ().equals(var2)) {
                    var3.ㅤ࣮࣭ࣺ(var2);
                }

                return var3;
            } finally {
                this.ㅤ࣯ࣴ࣪.unlock();
            }
        } else {
            throw new IllegalArgumentException("Player names cannot be empty.");
        }
    }

    public ㅤࣹࣾࣤ ㅤࣦࣵࣥ(UUID var1) {
        if (var1 == null) {
            throw new IllegalArgumentException("Player UUID cannot be empty.");
        }

        this.ㅤࣦࣨࣻ.lock();

        try {
            return (ㅤࣹࣾࣤ)this.ㅤࣺ࣬ࣾ.get(var1);
        } finally {
            this.ㅤࣦࣨࣻ.unlock();
        }
    }

    public Collection<ㅤࣹࣾࣤ> ㅤࣦࣵࣥ() {
        this.ㅤࣦࣨࣻ.lock();

        try {
            return List.copyOf(this.ㅤࣺ࣬ࣾ.values());
        } finally {
            this.ㅤࣦࣨࣻ.unlock();
        }
    }

    public static ㅤࣾࣴ࣪ ㅤࣦࣵࣥ(ServerLevel var0) {
        if (var0 == null) {
            throw new IllegalArgumentException("The server world cannot be empty.");
        } else if ((var0 = var0.getServer().getLevel(Level.OVERWORLD)) == null) {
            throw new IllegalStateException("Unable to access the Overworld.");
        } else {
            return (ㅤࣾࣴ࣪)var0.getDataStorage().computeIfAbsent(ㅤࣾࣴ࣪::ㅤࣦࣵࣥ, ㅤࣾࣴ࣪::new, "gto_player_wallets");
        }
    }
}
