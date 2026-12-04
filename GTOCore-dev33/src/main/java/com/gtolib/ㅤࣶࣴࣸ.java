package com.gtolib;

import com.gregtechceu.gtceu.uipro.view.scene.SceneView.Camera;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.platform.NativeImage;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import net.minecraft.Util;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;

final class ㅤࣶࣴࣸ {
    private static final DateTimeFormatter ㅤࣦࣵࣥ = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH.mm.ss.SSS");
    private final ㅤࣰ࣮ࣸ ㅤࣺ࣬ࣾ;
    private final Camera ㅤ࣮࣭ࣺ;
    private final ㅤ࣬ࣧ࣪ ㅤࣦࣨࣻ;
    private final int ㅤ࣯ࣴ࣪;
    private final int ㅤࣱࣳࣥ;
    private final int ㅤࣥࣼࣷ;
    private final int ㅤࣹࣳࣷ;
    private final int ㅤࣲ࣯ࣣ;
    private final ㅤࣣࣤࣾ.ㅤ࣯ࣩࣥ ㅤࣲࣦࣻ;
    private final int ㅤ࣭ࣤࣳ;
    private final int ㅤࣰࣥࣳ;
    private final int ㅤ࣭ࣩࣶ;
    private final Path ㅤࣹࣦ࣪;
    private final Path ㅤࣲࣶࣥ;
    private CompletableFuture<Void> ㅤࣩࣴࣻ = CompletableFuture.completedFuture(null);
    private TextureTarget ㅤ࣮ࣽࣨ;
    private ㅤࣰࣷࣾ ㅤࣹ࣪ࣵ;
    private volatile boolean ㅤ࣫ࣼࣴ;
    private boolean ㅤࣱࣾࣧ;
    private int ㅤࣰࣶࣷ;
    private volatile Component ㅤࣩ࣭ࣨ;

    ㅤࣶࣴࣸ(ㅤࣰ࣮ࣸ var1, int var2, int var3, int var4, int var5, ㅤࣣࣤࣾ.ㅤ࣯ࣩࣥ var6, int var7, int var8, int var9, double var10) {
        this.ㅤࣺ࣬ࣾ = var1;
        this.ㅤࣹࣳࣷ = var2;
        this.ㅤࣲ࣯ࣣ = var3;
        this.ㅤ࣯ࣴ࣪ = var4;
        this.ㅤࣱࣳࣥ = var5;
        this.ㅤࣲࣦࣻ = var6;
        this.ㅤ࣭ࣤࣳ = var7;
        this.ㅤࣰࣥࣳ = var8;
        this.ㅤ࣭ࣩࣶ = var9;
        this.ㅤࣥࣼࣷ = var6 == ㅤࣣࣤࣾ.ㅤ࣯ࣩࣥ.PNG ? 1 : (var4 + var5 - 1) / var5;
        this.ㅤ࣮࣭ࣺ = var1.ㅤࣦࣨࣻ();
        this.ㅤࣦࣨࣻ = var6 == ㅤࣣࣤࣾ.ㅤ࣯ࣩࣥ.PNG ? null : new ㅤ࣬ࣧ࣪(var1.ㅤࣱࣳࣥ(), var1.ㅤ࣯ࣴ࣪(), var10);
        String var12 = (this.ㅤࣦࣨࣻ == null ? "drone-" : "drone-orbit-") + ㅤࣦࣵࣥ.format(LocalDateTime.now()) + '.' + var6.extension;
        this.ㅤࣹࣦ࣪ = Minecraft.getInstance().gameDirectory.toPath().resolve("screenshots").resolve(var12);
        this.ㅤࣲࣶࣥ = this.ㅤࣹࣦ࣪.resolveSibling(var12 + ".part");
        this.ㅤࣩ࣭ࣨ = Component.translatable(this.ㅤࣦࣨࣻ == null ? "gtocore.drone.capture_progress" : "gtocore.drone.orbit_progress", new Object[]{0, this.ㅤࣥࣼࣷ});
    }

    boolean ㅤࣦࣵࣥ() {
        return this.ㅤࣱࣾࣧ;
    }

    Component ㅤࣺ࣬ࣾ() {
        return this.ㅤࣩ࣭ࣨ;
    }

    void ㅤࣦࣵࣥ(GuiGraphics var1, float var2) {
        if (!this.ㅤࣱࣾࣧ && this.ㅤࣩࣴࣻ.isDone()) {
            if (this.ㅤࣩࣴࣻ.isCompletedExceptionally()) {
                try {
                    this.ㅤࣩࣴࣻ.join();
                } catch (CompletionException var4) {
                    this.ㅤࣦࣵࣥ(var4.getCause());
                }
            } else if (this.ㅤࣰࣶࣷ == this.ㅤࣥࣼࣷ) {
                this.ㅤࣱࣾࣧ = true;
                this.ㅤࣦࣨࣻ();
                this.ㅤࣩ࣭ࣨ = Component.translatable(
                    this.ㅤࣦࣨࣻ == null ? "gtocore.drone.saved" : "gtocore.drone.orbit_saved", new Object[]{this.ㅤࣹࣦ࣪.toAbsolutePath().toString()}
                );
                Minecraft.getInstance().gui.getChat().addMessage(this.ㅤࣩ࣭ࣨ);
            } else {
                if (this.ㅤࣦࣨࣻ != null) {
                    this.ㅤࣺ࣬ࣾ.ㅤࣦࣵࣥ(this.ㅤࣦࣨࣻ.ㅤࣦࣵࣥ((double)this.ㅤࣰࣶࣷ * this.ㅤࣱࣳࣥ / this.ㅤ࣯ࣴ࣪));
                }

                try {
                    if (this.ㅤ࣮ࣽࣨ == null) {
                        this.ㅤ࣮ࣽࣨ = new TextureTarget(this.ㅤࣹࣳࣷ, this.ㅤࣲ࣯ࣣ, true, Minecraft.ON_OSX);
                    }

                    var1.flush();
                    NativeImage var6 = this.ㅤࣺ࣬ࣾ.ㅤࣦࣵࣥ(var1, var2, this.ㅤ࣮ࣽࣨ);
                    int var7 = Math.min(this.ㅤࣱࣳࣥ, this.ㅤ࣯ࣴ࣪ - this.ㅤࣰࣶࣷ * this.ㅤࣱࣳࣥ);
                    boolean var3 = ++this.ㅤࣰࣶࣷ == this.ㅤࣥࣼࣷ;
                    this.ㅤࣩ࣭ࣨ = Component.translatable(
                        this.ㅤࣦࣨࣻ == null ? "gtocore.drone.capture_progress" : "gtocore.drone.orbit_progress", new Object[]{this.ㅤࣰࣶࣷ, this.ㅤࣥࣼࣷ}
                    );
                    this.ㅤࣩࣴࣻ = CompletableFuture.runAsync(
                        () -> {
                            try {
                                NativeImage var4x = var6;

                                label63: {
                                    try {
                                        if (this.ㅤ࣫ࣼࣴ) {
                                            break label63;
                                        }

                                        if (this.ㅤࣹ࣪ࣵ == null) {
                                            Files.createDirectories(this.ㅤࣹࣦ࣪.getParent());
                                            this.ㅤࣹ࣪ࣵ = new ㅤࣰࣷࣾ(this.ㅤࣹࣦ࣪.getParent(), this.ㅤࣥࣼࣷ);
                                        }

                                        this.ㅤࣹ࣪ࣵ.ㅤࣦࣵࣥ(var6.asByteArray(), var7);
                                    } catch (Throwable var6x) {
                                        if (var4x != null) {
                                            try {
                                                var4x.close();
                                            } catch (Throwable var5x) {
                                                var6x.addSuppressed(var5x);
                                            }
                                        }

                                        throw var6x;
                                    }

                                    if (var4x != null) {
                                        var4x.close();
                                    }

                                    if (var3) {
                                        this.ㅤࣩ࣭ࣨ = Component.translatable(
                                            this.ㅤࣦࣨࣻ == null ? "gtocore.drone.capture_progress" : "gtocore.drone.orbit_compressing"
                                        );
                                        boolean var8 = this.ㅤࣹ࣪ࣵ.ㅤࣦࣵࣥ(this.ㅤࣲࣶࣥ, this.ㅤࣲࣦࣻ, this.ㅤ࣭ࣤࣳ, this.ㅤࣰࣥࣳ, this.ㅤ࣭ࣩࣶ, () -> this.ㅤ࣫ࣼࣴ);
                                        this.ㅤࣹ࣪ࣵ.close();
                                        this.ㅤࣹ࣪ࣵ = null;
                                        if (var8 && !this.ㅤ࣫ࣼࣴ) {
                                            Files.move(this.ㅤࣲࣶࣥ, this.ㅤࣹࣦ࣪);
                                        }
                                    }

                                    return;
                                }

                                if (var4x != null) {
                                    var4x.close();
                                }
                            } catch (IOException var7x) {
                                throw new CompletionException(var7x);
                            }
                        },
                        Util.ioPool()
                    );
                } catch (RuntimeException var5) {
                    this.ㅤࣦࣵࣥ(var5);
                }
            }
        }
    }

    void ㅤ࣮࣭ࣺ() {
        if (!this.ㅤࣱࣾࣧ) {
            this.ㅤ࣫ࣼࣴ = true;
            this.ㅤࣱࣾࣧ = true;
            this.ㅤࣦࣨࣻ();
            this.ㅤ࣯ࣴ࣪();
            this.ㅤࣩ࣭ࣨ = Component.translatable(this.ㅤࣦࣨࣻ == null ? "gtocore.drone.capture_cancelled" : "gtocore.drone.orbit_cancelled");
        }
    }

    private void ㅤࣦࣵࣥ(Throwable var1) {
        GTOCore.LOGGER.error("Could not export drone capture", var1);
        this.ㅤ࣮࣭ࣺ();
        this.ㅤࣩ࣭ࣨ = Component.translatable("gtocore.drone.save_failed");
        Minecraft.getInstance().gui.getChat().addMessage(this.ㅤࣩ࣭ࣨ);
    }

    private void ㅤࣦࣨࣻ() {
        this.ㅤࣺ࣬ࣾ.ㅤࣦࣵࣥ(this.ㅤ࣮࣭ࣺ);
        if (this.ㅤ࣮ࣽࣨ != null) {
            this.ㅤ࣮ࣽࣨ.destroyBuffers();
            this.ㅤ࣮ࣽࣨ = null;
        }

        Minecraft.getInstance().getMainRenderTarget().bindWrite(true);
    }

    private void ㅤ࣯ࣴ࣪() {
        this.ㅤࣩࣴࣻ.handleAsync((var1, var2) -> {
            try {
                if (this.ㅤࣹ࣪ࣵ != null) {
                    this.ㅤࣹ࣪ࣵ.close();
                    this.ㅤࣹ࣪ࣵ = null;
                }
            } catch (IOException var4) {
                GTOCore.LOGGER.error("Could not close drone animation", var4);
            }

            try {
                Files.deleteIfExists(this.ㅤࣲࣶࣥ);
            } catch (IOException var3) {
                GTOCore.LOGGER.error("Could not remove incomplete drone animation", var3);
            }

            return null;
        }, Util.ioPool());
    }
}
