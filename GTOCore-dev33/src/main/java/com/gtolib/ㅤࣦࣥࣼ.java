package com.gtolib;

import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.logging.LogUtils;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map.Entry;
import java.util.concurrent.CompletableFuture;
import net.minecraft.Util;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;

@OnlyIn(Dist.CLIENT)
public final class ㅤࣦࣥࣼ {
    private static final Logger ㅤࣦࣵࣥ = LogUtils.getLogger();
    private static final int ㅤࣺ࣬ࣾ = 48;
    private static final long ㅤ࣮࣭ࣺ = 30000L;
    static final ㅤࣦࣥࣼ.ㅤࣩࣶࣤ ㅤࣦࣨࣻ = new ㅤࣦࣥࣼ.ㅤࣩࣶࣤ(ㅤࣦࣥࣼ.ㅤ࣯ࣩࣥ.LOADING, 0.0F, null, 0, 0);
    private static final LinkedHashMap<String, ㅤࣦࣥࣼ.ㅤࣩࣸࣻ> ㅤ࣯ࣴ࣪ = new LinkedHashMap<>(16, 0.75F, true);
    static int ㅤࣱࣳࣥ;

    private ㅤࣦࣥࣼ() {
    }

    public static int ㅤࣦࣵࣥ() {
        return ㅤࣱࣳࣥ;
    }

    public static Path ㅤࣺ࣬ࣾ() {
        return Minecraft.getInstance().gameDirectory.toPath().resolve("gtocore").resolve("monitor_images");
    }

    public static ㅤࣦࣥࣼ.ㅤࣩࣶࣤ ㅤࣦࣵࣥ(String var0) {
        if (!ㅤࣲ࣮࣫.ㅤࣦࣵࣥ(var0)) {
            return new ㅤࣦࣥࣼ.ㅤࣩࣶࣤ(ㅤࣦࣥࣼ.ㅤ࣯ࣩࣥ.FAILED, 0.0F, null, 0, 0);
        }

        ㅤࣦࣥࣼ.ㅤࣩࣸࣻ var1;
        if ((var1 = ㅤ࣯ࣴ࣪.get(var0)) == null) {
            var1 = new ㅤࣦࣥࣼ.ㅤࣩࣸࣻ();
            ㅤ࣯ࣴ࣪.put(var0, var1);
            ㅤࣦࣵࣥ(var0, var1);
        } else if ((var1.ㅤࣦࣵࣥ == ㅤࣦࣥࣼ.ㅤ࣯ࣩࣥ.MISSING || var1.ㅤࣦࣵࣥ == ㅤࣦࣥࣼ.ㅤ࣯ࣩࣥ.FAILED) && Util.getMillis() >= var1.ㅤ࣭ࣤࣳ) {
            var1.ㅤࣦࣵࣥ = ㅤࣦࣥࣼ.ㅤ࣯ࣩࣥ.LOADING;
            var1.ㅤࣺ࣬ࣾ = false;
            var1.ㅤࣦࣵࣥ();
            ㅤࣦࣵࣥ(var0, var1);
        }

        return var1.ㅤࣰࣥࣳ;
    }

    public static void ㅤࣦࣵࣥ(String var0, byte[] var1) {
        ㅤࣺ࣬ࣾ(var0, var1);
        ㅤࣦࣥࣼ.ㅤࣩࣸࣻ var2;
        if ((var2 = ㅤ࣯ࣴ࣪.computeIfAbsent(var0, var0x -> new ㅤࣦࣥࣼ.ㅤࣩࣸࣻ())).ㅤࣦࣵࣥ != ㅤࣦࣥࣼ.ㅤ࣯ࣩࣥ.READY && !var2.ㅤ࣮࣭ࣺ) {
            ㅤࣦࣵࣥ(var0, var2, var1);
        }
    }

    private static void ㅤࣦࣵࣥ(String var0, ㅤࣦࣥࣼ.ㅤࣩࣸࣻ var1) {
        Path var2 = ㅤࣺ࣬ࣾ().resolve(var0 + ".png");
        var1.ㅤ࣮࣭ࣺ = true;
        CompletableFuture.<byte[]>supplyAsync(() -> {
            try {
                if (!Files.isRegularFile(var2)) {
                    return null;
                }

                byte[] var3 = Files.readAllBytes(var2);
                return ㅤࣲ࣮࣫.ㅤࣦࣵࣥ(var0, var3) && ㅤࣶ࣬࣪.ㅤ࣮࣭ࣺ(var3) ? var3 : null;
            } catch (IOException | RuntimeException var2x) {
                return null;
            }
        }, Util.ioPool()).thenAcceptAsync(var2x -> {
            var1.ㅤ࣮࣭ࣺ = false;
            if (ㅤ࣯ࣴ࣪.get(var0) == var1) {
                if (var2x != null) {
                    ㅤࣦࣵࣥ(var0, var1, var2x);
                } else {
                    ㅤࣺ࣬ࣾ(var0, var1);
                }
            }
        }, Minecraft.getInstance());
    }

    private static void ㅤࣺ࣬ࣾ(String var0, ㅤࣦࣥࣼ.ㅤࣩࣸࣻ var1) {
        if (!var1.ㅤࣺ࣬ࣾ) {
            var1.ㅤࣺ࣬ࣾ = true;
            var1.ㅤࣦࣨࣻ = 0;
            var1.ㅤ࣯ࣴ࣪ = 0;
            var1.ㅤࣥࣼࣷ = null;
            ㅤࣻ࣪ࣽ.ㅤࣺ࣬ࣾ(var0);
        }
    }

    public static void ㅤࣦࣵࣥ(String var0, int var1, int var2, byte[] var3) {
        ㅤࣦࣥࣼ.ㅤࣩࣸࣻ var4;
        if ((var4 = ㅤ࣯ࣴ࣪.get(var0)) != null && var4.ㅤࣦࣵࣥ == ㅤࣦࣥࣼ.ㅤ࣯ࣩࣥ.LOADING && var1 > 0 && var1 <= 1048576) {
            if (var2 == 0) {
                var4.ㅤࣥࣼࣷ = new byte[var1];
                var4.ㅤࣦࣨࣻ = var1;
                var4.ㅤ࣯ࣴ࣪ = 0;
            }

            byte[] var5 = var4.ㅤࣥࣼࣷ;
            if (var4.ㅤࣥࣼࣷ != null && var5.length == var1 && var2 == var4.ㅤ࣯ࣴ࣪ && var2 + var3.length <= var1) {
                System.arraycopy(var3, 0, var5, var2, var3.length);
                var4.ㅤ࣯ࣴ࣪ += var3.length;
                if ((var2 = var4.ㅤ࣯ࣴ࣪ * 10 / var1) != var4.ㅤࣱࣳࣥ) {
                    var4.ㅤࣱࣳࣥ = var2;
                    var4.ㅤࣦࣵࣥ();
                }

                if (var4.ㅤ࣯ࣴ࣪ >= var1) {
                    var4.ㅤࣥࣼࣷ = null;
                    var4.ㅤ࣮࣭ࣺ = true;
                    CompletableFuture.<Boolean>supplyAsync(() -> ㅤࣲ࣮࣫.ㅤࣦࣵࣥ(var0, var5) && ㅤࣶ࣬࣪.ㅤ࣮࣭ࣺ(var5), Util.backgroundExecutor())
                        .exceptionally(var0x -> Boolean.FALSE)
                        .thenAcceptAsync(var3x -> {
                            var4.ㅤ࣮࣭ࣺ = false;
                            if (ㅤ࣯ࣴ࣪.get(var0) == var4) {
                                if (!var3x) {
                                    ㅤࣦࣵࣥ(var4, ㅤࣦࣥࣼ.ㅤ࣯ࣩࣥ.FAILED);
                                } else {
                                    ㅤࣺ࣬ࣾ(var0, var5);
                                    ㅤࣦࣵࣥ(var0, var4, var5);
                                }
                            }
                        }, Minecraft.getInstance());
                }
            } else {
                ㅤࣦࣵࣥ(var4, ㅤࣦࣥࣼ.ㅤ࣯ࣩࣥ.FAILED);
            }
        }
    }

    public static void ㅤࣺ࣬ࣾ(String var0) {
        ㅤࣦࣥࣼ.ㅤࣩࣸࣻ var1;
        if ((var1 = ㅤ࣯ࣴ࣪.get(var0)) != null && var1.ㅤࣦࣵࣥ == ㅤࣦࣥࣼ.ㅤ࣯ࣩࣥ.LOADING) {
            ㅤࣦࣵࣥ(var1, ㅤࣦࣥࣼ.ㅤ࣯ࣩࣥ.MISSING);
        }
    }

    private static void ㅤࣦࣵࣥ(ㅤࣦࣥࣼ.ㅤࣩࣸࣻ var0, ㅤࣦࣥࣼ.ㅤ࣯ࣩࣥ var1) {
        var0.ㅤࣦࣵࣥ = var1;
        var0.ㅤࣥࣼࣷ = null;
        var0.ㅤࣺ࣬ࣾ = false;
        var0.ㅤ࣭ࣤࣳ = Util.getMillis() + 30000L;
        var0.ㅤࣦࣵࣥ();
    }

    private static void ㅤࣦࣵࣥ(String var0, ㅤࣦࣥࣼ.ㅤࣩࣸࣻ var1, byte[] var2) {
        var1.ㅤ࣮࣭ࣺ = true;
        CompletableFuture.<NativeImage>supplyAsync(() -> {
            try (ByteArrayInputStream var6 = new ByteArrayInputStream(var2)) {
                return NativeImage.read(var6);
            } catch (IOException | RuntimeException var5) {
                ㅤࣦࣵࣥ.warn("Failed to decode monitor image {}", var0, var5);
                return null;
            }
        }, Util.backgroundExecutor()).exceptionally(var1x -> {
            ㅤࣦࣵࣥ.warn("Failed to decode monitor image {}", var0, var1x);
            return null;
        }).thenAcceptAsync(var2x -> {
            var1.ㅤ࣮࣭ࣺ = false;
            if (var2x == null) {
                ㅤࣦࣵࣥ(var1, ㅤࣦࣥࣼ.ㅤ࣯ࣩࣥ.FAILED);
            } else if (ㅤ࣯ࣴ࣪.get(var0) != var1) {
                var2x.close();
            } else {
                if (var1.ㅤࣹࣳࣷ != null) {
                    Minecraft.getInstance().getTextureManager().release(var1.ㅤࣹࣳࣷ);
                }

                var1.ㅤࣲ࣯ࣣ = var2x.getWidth();
                var1.ㅤࣲࣦࣻ = var2x.getHeight();
                DynamicTexture var3;
                (var3 = new DynamicTexture(var2x)).setFilter(true, false);
                var1.ㅤࣹࣳࣷ = Minecraft.getInstance().getTextureManager().register("gtocore_monitor_image", var3);
                var1.ㅤࣦࣵࣥ = ㅤࣦࣥࣼ.ㅤ࣯ࣩࣥ.READY;
                var1.ㅤࣦࣨࣻ = var1.ㅤ࣯ࣴ࣪ = 1;
                var1.ㅤࣦࣵࣥ();
                ㅤࣦࣨࣻ();
            }
        }, Minecraft.getInstance());
    }

    private static void ㅤࣺ࣬ࣾ(String var0, byte[] var1) {
        Path var2 = ㅤࣺ࣬ࣾ().resolve(var0 + ".png");
        Util.ioPool().execute(() -> {
            try {
                if (!Files.isRegularFile(var2)) {
                    Files.createDirectories(var2.getParent());
                    Path var4;
                    Files.write(var4 = var2.resolveSibling(var0 + ".tmp"), var1);
                    Files.move(var4, var2, StandardCopyOption.REPLACE_EXISTING);
                }
            } catch (IOException var3) {
            }
        });
    }

    private static void ㅤࣦࣨࣻ() {
        int var0 = 0;
        Iterator var1 = ㅤ࣯ࣴ࣪.values().iterator();

        while (var1.hasNext()) {
            if (((ㅤࣦࣥࣼ.ㅤࣩࣸࣻ)var1.next()).ㅤࣦࣵࣥ == ㅤࣦࣥࣼ.ㅤ࣯ࣩࣥ.READY) {
                var0++;
            }
        }

        var1 = ㅤ࣯ࣴ࣪.entrySet().iterator();

        while (var0 > 48 && var1.hasNext()) {
            ㅤࣦࣥࣼ.ㅤࣩࣸࣻ var2;
            if ((var2 = (ㅤࣦࣥࣼ.ㅤࣩࣸࣻ)((Entry)var1.next()).getValue()).ㅤࣦࣵࣥ == ㅤࣦࣥࣼ.ㅤ࣯ࣩࣥ.READY) {
                if (var2.ㅤࣹࣳࣷ != null) {
                    Minecraft.getInstance().getTextureManager().release(var2.ㅤࣹࣳࣷ);
                }

                var1.remove();
                var0--;
            }
        }
    }

    public static void ㅤ࣮࣭ࣺ() {
        Iterator var0 = ㅤ࣯ࣴ࣪.values().iterator();

        while (var0.hasNext()) {
            ㅤࣦࣥࣼ.ㅤࣩࣸࣻ var1;
            if ((var1 = (ㅤࣦࣥࣼ.ㅤࣩࣸࣻ)var0.next()).ㅤࣹࣳࣷ != null) {
                Minecraft.getInstance().getTextureManager().release(var1.ㅤࣹࣳࣷ);
            }
        }

        ㅤ࣯ࣴ࣪.clear();
        ㅤࣱࣳࣥ++;
    }

    public record ㅤࣩࣶࣤ(ㅤࣦࣥࣼ.ㅤ࣯ࣩࣥ state, float progress, @Nullable ResourceLocation texture, int width, int height) {
        public ㅤࣩࣶࣤ(ㅤࣦࣥࣼ.ㅤ࣯ࣩࣥ state, float progress, ResourceLocation texture, int width, int height) {
            this.state = state;
            this.progress = progress;
            this.texture = texture;
            this.width = width;
            this.height = height;
        }
    }

    public enum ㅤ࣯ࣩࣥ {
        LOADING,
        READY,
        MISSING,
        FAILED;
    }

    static final class ㅤࣩࣸࣻ {
        ㅤࣦࣥࣼ.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ = ㅤࣦࣥࣼ.ㅤ࣯ࣩࣥ.LOADING;
        boolean ㅤࣺ࣬ࣾ;
        boolean ㅤ࣮࣭ࣺ;
        int ㅤࣦࣨࣻ;
        int ㅤ࣯ࣴ࣪;
        int ㅤࣱࣳࣥ = -1;
        @Nullable
        byte[] ㅤࣥࣼࣷ;
        @Nullable
        ResourceLocation ㅤࣹࣳࣷ;
        int ㅤࣲ࣯ࣣ;
        int ㅤࣲࣦࣻ;
        long ㅤ࣭ࣤࣳ;
        ㅤࣦࣥࣼ.ㅤࣩࣶࣤ ㅤࣰࣥࣳ = ㅤࣦࣥࣼ.ㅤࣦࣨࣻ;

        void ㅤࣦࣵࣥ() {
            float var1 = this.ㅤࣦࣨࣻ > 0 ? (float)this.ㅤ࣯ࣴ࣪ / this.ㅤࣦࣨࣻ : 0.0F;
            this.ㅤࣰࣥࣳ = new ㅤࣦࣥࣼ.ㅤࣩࣶࣤ(this.ㅤࣦࣵࣥ, var1, this.ㅤࣹࣳࣷ, this.ㅤࣲ࣯ࣣ, this.ㅤࣲࣦࣻ);
            ㅤࣦࣥࣼ.ㅤࣱࣳࣥ++;
        }
    }
}
