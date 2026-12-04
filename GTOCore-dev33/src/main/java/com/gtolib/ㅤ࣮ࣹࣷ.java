package com.gtolib;

import com.mojang.logging.LogUtils;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Consumer;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.level.storage.LevelResource;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;

final class ㅤ࣮ࣹࣷ {
    static final int ㅤࣦࣵࣥ = 64;
    static final long ㅤࣺ࣬ࣾ = 50331648L;
    static final int ㅤ࣮࣭ࣺ = 4096;
    private static final long ㅤ࣯ࣴ࣪ = 50331648L;
    private static final Logger ㅤࣱࣳࣥ = LogUtils.getLogger();
    static final ExecutorService ㅤࣦࣨࣻ = Executors.newSingleThreadExecutor(var0 -> {
        Thread var1;
        (var1 = new Thread(var0, "GTO Monitor Images")).setDaemon(true);
        return var1;
    });
    private final MinecraftServer ㅤࣥࣼࣷ;
    private final Path ㅤࣹࣳࣷ;
    @Nullable
    private ㅤ࣮ࣹࣷ.ㅤ࣯ࣩࣥ ㅤࣲ࣯ࣣ;
    private final LinkedHashMap<String, byte[]> ㅤࣲࣦࣻ = new LinkedHashMap<>(16, 0.75F, true);
    private long ㅤ࣭ࣤࣳ;

    ㅤ࣮ࣹࣷ(MinecraftServer var1) {
        this.ㅤࣥࣼࣷ = var1;
        this.ㅤࣹࣳࣷ = var1.getWorldPath(LevelResource.ROOT).resolve("data").resolve("gtocore_monitor_images");
    }

    private ㅤ࣮ࣹࣷ.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ() {
        if (this.ㅤࣲ࣯ࣣ == null) {
            this.ㅤࣲ࣯ࣣ = (ㅤ࣮ࣹࣷ.ㅤ࣯ࣩࣥ)this.ㅤࣥࣼࣷ.overworld().getDataStorage().computeIfAbsent(ㅤ࣮ࣹࣷ.ㅤ࣯ࣩࣥ::ㅤࣦࣵࣥ, ㅤ࣮ࣹࣷ.ㅤ࣯ࣩࣥ::new, "gtocore_monitor_images");
        }

        return this.ㅤࣲ࣯ࣣ;
    }

    boolean ㅤࣦࣵࣥ(String var1) {
        return this.ㅤࣦࣵࣥ().ㅤࣦࣵࣥ.containsKey(var1);
    }

    @Nullable
    ㅤ࣮ࣹࣷ.ㅤࣩࣸࣻ ㅤࣺ࣬ࣾ(String var1) {
        return this.ㅤࣦࣵࣥ().ㅤࣦࣵࣥ.get(var1);
    }

    @Nullable
    String ㅤࣦࣵࣥ(UUID var1, int var2) {
        LinkedHashMap var3;
        if ((var3 = this.ㅤࣦࣵࣥ().ㅤࣦࣵࣥ).size() >= 4096) {
            return "store_full";
        }

        int var4 = 0;
        long var5 = var2;
        Iterator var7 = var3.values().iterator();

        while (var7.hasNext()) {
            ㅤ࣮ࣹࣷ.ㅤࣩࣸࣻ var8;
            if ((var8 = (ㅤ࣮ࣹࣷ.ㅤࣩࣸࣻ)var7.next()).owner().equals(var1)) {
                var4++;
                var5 += var8.bytes();
            }
        }

        return var4 < 64 && var5 <= 50331648L ? null : "quota";
    }

    void ㅤࣦࣵࣥ(String var1, ㅤࣶ࣬࣪.ㅤ࣯ࣩࣥ var2, UUID var3, Consumer<Boolean> var4) {
        if (this.ㅤࣦࣵࣥ(var1)) {
            var4.accept(Boolean.TRUE);
        } else {
            ㅤࣦࣨࣻ.execute(() -> {
                boolean var5;
                try {
                    Files.createDirectories(this.ㅤࣹࣳࣷ);
                    Path var7;
                    Files.write(var7 = this.ㅤࣹࣳࣷ.resolve(var1 + ".tmp"), var2.data());
                    Files.move(var7, this.ㅤ࣮࣭ࣺ(var1), StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
                    var5 = true;
                } catch (IOException var6) {
                    ㅤࣱࣳࣥ.warn("Failed to store monitor image {}", var1, var6);
                    var5 = false;
                }

                this.ㅤࣥࣼࣷ.execute(() -> {
                    if (var5) {
                        this.ㅤࣦࣵࣥ().ㅤࣦࣵࣥ.put(var1, new ㅤ࣮ࣹࣷ.ㅤࣩࣸࣻ(var3, var2.data().length, var2.width(), var2.height()));
                        this.ㅤࣦࣵࣥ().setDirty();
                        this.ㅤࣦࣵࣥ(var1, var2.data());
                    }

                    var4.accept(var5);
                });
            });
        }
    }

    void ㅤࣦࣵࣥ(String var1, Consumer<byte[]> var2) {
        byte[] var3;
        if ((var3 = this.ㅤࣲࣦࣻ.get(var1)) != null) {
            var2.accept(var3);
        } else if (!this.ㅤࣦࣵࣥ(var1)) {
            var2.accept(null);
        } else {
            ㅤࣦࣨࣻ.execute(() -> {
                byte[] var3x;
                try {
                    var3x = Files.readAllBytes(this.ㅤ࣮࣭ࣺ(var1));
                    if (!ㅤࣲ࣮࣫.ㅤࣦࣵࣥ(var1, var3x) || !ㅤࣶ࣬࣪.ㅤ࣮࣭ࣺ(var3x)) {
                        var3x = null;
                    }
                } catch (IOException var4) {
                    var3x = null;
                }

                this.ㅤࣥࣼࣷ.execute(() -> {
                    if (var3x != null) {
                        this.ㅤࣦࣵࣥ(var1, var3x);
                    }

                    var2.accept(var3x);
                });
            });
        }
    }

    private Path ㅤ࣮࣭ࣺ(String var1) {
        return this.ㅤࣹࣳࣷ.resolve(var1 + ".png");
    }

    private void ㅤࣦࣵࣥ(String var1, byte[] var2) {
        if (this.ㅤࣲࣦࣻ.put(var1, var2) == null) {
            this.ㅤ࣭ࣤࣳ += var2.length;
        }

        Iterator var4 = this.ㅤࣲࣦࣻ.entrySet().iterator();

        while (this.ㅤ࣭ࣤࣳ > 50331648L && var4.hasNext()) {
            Entry var3;
            if (!((String)(var3 = (Entry)var4.next()).getKey()).equals(var1)) {
                this.ㅤ࣭ࣤࣳ = this.ㅤ࣭ࣤࣳ - ((byte[])var3.getValue()).length;
                var4.remove();
            }
        }
    }

    static final class ㅤ࣯ࣩࣥ extends SavedData {
        final LinkedHashMap<String, ㅤ࣮ࣹࣷ.ㅤࣩࣸࣻ> ㅤࣦࣵࣥ = new LinkedHashMap<>();

        static ㅤ࣮ࣹࣷ.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ(CompoundTag var0) {
            ㅤ࣮ࣹࣷ.ㅤ࣯ࣩࣥ var1 = new ㅤ࣮ࣹࣷ.ㅤ࣯ࣩࣥ();
            CompoundTag var5;
            Iterator var2 = (var5 = var0.getCompound("images")).getAllKeys().iterator();

            while (var2.hasNext()) {
                String var3;
                CompoundTag var4;
                if (ㅤࣲ࣮࣫.ㅤࣦࣵࣥ(var3 = (String)var2.next()) && (var4 = var5.getCompound(var3)).hasUUID("owner")) {
                    var1.ㅤࣦࣵࣥ.put(var3, new ㅤ࣮ࣹࣷ.ㅤࣩࣸࣻ(var4.getUUID("owner"), var4.getInt("bytes"), var4.getInt("w"), var4.getInt("h")));
                }
            }

            return var1;
        }

        public CompoundTag save(CompoundTag var1) {
            CompoundTag var2 = new CompoundTag();

            for (Entry var4 : this.ㅤࣦࣵࣥ.entrySet()) {
                CompoundTag var5;
                (var5 = new CompoundTag()).putUUID("owner", ((ㅤ࣮ࣹࣷ.ㅤࣩࣸࣻ)var4.getValue()).owner());
                var5.putInt("bytes", ((ㅤ࣮ࣹࣷ.ㅤࣩࣸࣻ)var4.getValue()).bytes());
                var5.putInt("w", ((ㅤ࣮ࣹࣷ.ㅤࣩࣸࣻ)var4.getValue()).width());
                var5.putInt("h", ((ㅤ࣮ࣹࣷ.ㅤࣩࣸࣻ)var4.getValue()).height());
                var2.put((String)var4.getKey(), var5);
            }

            var1.put("images", var2);
            return var1;
        }
    }

    record ㅤࣩࣸࣻ(UUID owner, int bytes, int width, int height) {
        ㅤࣩࣸࣻ(UUID owner, int bytes, int width, int height) {
            this.owner = owner;
            this.bytes = bytes;
            this.width = width;
            this.height = height;
        }
    }
}
