package com.gtolib;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;
import net.minecraft.ChatFormatting;
import net.minecraft.Util;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.event.TickEvent.ClientTickEvent;
import net.minecraftforge.event.TickEvent.Phase;
import org.jetbrains.annotations.Nullable;

@OnlyIn(Dist.CLIENT)
public final class ㅤࣦࣸࣴ {
    private static final int ㅤࣦࣵࣥ = 2;
    @Nullable
    private static String ㅤࣺ࣬ࣾ;
    @Nullable
    private static byte[] ㅤ࣮࣭ࣺ;
    private static int ㅤࣦࣨࣻ;
    private static boolean ㅤ࣯ࣴ࣪;
    private static int ㅤࣱࣳࣥ;
    @Nullable
    private static Consumer<String> ㅤࣥࣼࣷ;
    private static Component ㅤࣹࣳࣷ = Component.empty();
    private static float ㅤࣲ࣯ࣣ = -1.0F;
    private static boolean ㅤࣲࣦࣻ;
    private static boolean ㅤ࣭ࣤࣳ;

    private ㅤࣦࣸࣴ() {
    }

    public static Component ㅤࣦࣵࣥ() {
        return ㅤࣹࣳࣷ;
    }

    public static float ㅤࣺ࣬ࣾ() {
        return ㅤࣲ࣯ࣣ;
    }

    public static boolean ㅤ࣮࣭ࣺ() {
        return ㅤࣲࣦࣻ;
    }

    public static void ㅤࣦࣵࣥ(Path var0, Consumer<String> var1) {
        if (!ㅤࣲࣦࣻ) {
            ㅤࣲࣦࣻ = true;
            ㅤࣲ࣯ࣣ = 0.0F;
            ㅤࣹࣳࣷ = Component.translatable("gtocore.monitor.image.preparing", new Object[]{var0.getFileName().toString()});
            CompletableFuture.<ㅤࣦࣸࣴ.ㅤࣩࣸࣻ>supplyAsync(() -> {
                try {
                    return Files.size(var0) > 16777216L ? new ㅤࣦࣸࣴ.ㅤࣩࣸࣻ(null, "too_large") : new ㅤࣦࣸࣴ.ㅤࣩࣸࣻ(ㅤࣶ࣬࣪.ㅤࣦࣵࣥ(Files.readAllBytes(var0)), null);
                } catch (ㅤࣶ࣬࣪.ㅤࣩࣸࣻ var1x) {
                    return new ㅤࣦࣸࣴ.ㅤࣩࣸࣻ(null, var1x.ㅤࣦࣵࣥ);
                } catch (IOException var2) {
                    return new ㅤࣦࣸࣴ.ㅤࣩࣸࣻ(null, "unreadable");
                }
            }, Util.backgroundExecutor()).thenAcceptAsync(var1x -> {
                if (var1x.png == null) {
                    ㅤࣦࣵࣥ(ㅤࣺ࣬ࣾ(var1x.reason));
                } else {
                    String var2;
                    byte[] var3;
                    ㅤࣦࣥࣼ.ㅤࣦࣵࣥ(var2 = ㅤࣲ࣮࣫.ㅤࣦࣵࣥ(var3 = var1x.png.data()), var3);
                    ㅤࣺ࣬ࣾ = var2;
                    ㅤ࣮࣭ࣺ = var3;
                    ㅤࣦࣨࣻ = 0;
                    ㅤ࣯ࣴ࣪ = false;
                    ㅤࣥࣼࣷ = var1;
                    ㅤࣹࣳࣷ = Component.translatable("gtocore.monitor.image.uploading", new Object[]{0});
                    ㅤࣻ࣪ࣽ.ㅤࣦࣵࣥ(var2, var3.length);
                }
            }, Minecraft.getInstance());
        }
    }

    public static void ㅤࣦࣵࣥ(ClientTickEvent var0) {
        if (var0.phase == Phase.END && ㅤ࣮࣭ࣺ != null && ㅤࣺ࣬ࣾ != null && ㅤ࣯ࣴ࣪) {
            if (--ㅤࣱࣳࣥ <= 0) {
                ㅤࣱࣳࣥ = 2;
                int var2;
                if ((var2 = Math.min(24576, ㅤ࣮࣭ࣺ.length - ㅤࣦࣨࣻ)) > 0) {
                    byte[] var1 = new byte[var2];
                    System.arraycopy(ㅤ࣮࣭ࣺ, ㅤࣦࣨࣻ, var1, 0, var2);
                    ㅤࣻ࣪ࣽ.ㅤࣦࣵࣥ(ㅤࣺ࣬ࣾ, ㅤࣦࣨࣻ, var1);
                    ㅤࣲ࣯ࣣ = (float)(ㅤࣦࣨࣻ += var2) / ㅤ࣮࣭ࣺ.length;
                    ㅤࣹࣳࣷ = Component.translatable("gtocore.monitor.image.uploading", new Object[]{Math.round(ㅤࣲ࣯ࣣ * 100.0F)});
                }
            }
        }
    }

    public static void ㅤࣦࣵࣥ(String var0, byte var1, int var2, String var3) {
        if ("fetch".equals(var0)) {
            switch (var1) {
                case 1:
                    ㅤࣲࣦࣻ = true;
                    ㅤ࣭ࣤࣳ = true;
                    ㅤࣲ࣯ࣣ = var2 / 100.0F;
                    ㅤࣹࣳࣷ = Component.translatable("gtocore.monitor.image.fetching", new Object[]{var2});
                    return;
                case 2:
                    ㅤ࣭ࣤࣳ = false;
                    ㅤࣦࣵࣥ(Component.translatable("gtocore.monitor.image.loaded").withStyle(ChatFormatting.GREEN));
                    return;
                case 3:
                    ㅤ࣭ࣤࣳ = false;
                    ㅤࣦࣵࣥ(ㅤࣺ࣬ࣾ(var3));
            }
        } else if (var0.equals(ㅤࣺ࣬ࣾ)) {
            switch (var1) {
                case 0:
                    ㅤ࣯ࣴ࣪ = true;
                    ㅤࣱࣳࣥ = 0;
                    return;
                case 2:
                    Consumer var4 = ㅤࣥࣼࣷ;
                    String var5 = ㅤࣺ࣬ࣾ;
                    ㅤ࣯ࣴ࣪();
                    ㅤࣦࣵࣥ(Component.translatable("gtocore.monitor.image.loaded").withStyle(ChatFormatting.GREEN));
                    if (var4 != null) {
                        var4.accept(var5);
                    }

                    return;
                case 3:
                    ㅤ࣯ࣴ࣪();
                    ㅤࣦࣵࣥ(ㅤࣺ࣬ࣾ(var3));
                case 1:
            }
        }
    }

    private static Component ㅤࣺ࣬ࣾ(@Nullable String var0) {
        return Component.translatable("gtocore.monitor.image.failed", new Object[]{ㅤࣦࣵࣥ(var0)}).withStyle(ChatFormatting.RED);
    }

    public static Component ㅤࣦࣵࣥ(@Nullable String var0) {
        switch (var0 == null ? "" : var0) {
            case "too_large":
                return Component.translatable("gtocore.monitor.image.reason.too_large");
            case "unsupported":
                return Component.translatable("gtocore.monitor.image.reason.unsupported");
            case "unreadable":
            case "empty":
            case "corrupt":
                return Component.translatable("gtocore.monitor.image.reason.unreadable");
            case "quota":
                return Component.translatable("gtocore.monitor.image.reason.quota");
            case "store_full":
                return Component.translatable("gtocore.monitor.image.reason.store_full");
            case "too_fast":
                return Component.translatable("gtocore.monitor.image.reason.too_fast");
            case "timeout":
                return Component.translatable("gtocore.monitor.image.reason.timeout");
            case "disabled":
                return Component.translatable("gtocore.monitor.image.reason.disabled");
            case "bad_url":
                return Component.translatable("gtocore.monitor.image.reason.bad_url");
            case "blocked_host":
                return Component.translatable("gtocore.monitor.image.reason.blocked_host");
            case "http_status":
            case "network":
                return Component.translatable("gtocore.monitor.image.reason.network");
            case "busy":
                return Component.translatable("gtocore.monitor.image.reason.busy");
            default:
                return Component.translatable("gtocore.monitor.image.reason.storage");
        }
    }

    private static void ㅤࣦࣵࣥ(Component var0) {
        ㅤࣲࣦࣻ = false;
        ㅤࣲ࣯ࣣ = -1.0F;
        ㅤࣹࣳࣷ = var0;
    }

    private static void ㅤ࣯ࣴ࣪() {
        ㅤࣺ࣬ࣾ = null;
        ㅤ࣮࣭ࣺ = null;
        ㅤࣦࣨࣻ = 0;
        ㅤ࣯ࣴ࣪ = false;
        ㅤࣥࣼࣷ = null;
    }

    public static void ㅤࣦࣨࣻ() {
        ㅤ࣯ࣴ࣪();
        ㅤࣲࣦࣻ = false;
        ㅤ࣭ࣤࣳ = false;
        ㅤࣲ࣯ࣣ = -1.0F;
        ㅤࣹࣳࣷ = Component.empty();
    }

    record ㅤࣩࣸࣻ(@Nullable ㅤࣶ࣬࣪.ㅤ࣯ࣩࣥ png, @Nullable String reason) {
        ㅤࣩࣸࣻ(ㅤࣶ࣬࣪.ㅤ࣯ࣩࣥ png, String reason) {
            this.png = png;
            this.reason = reason;
        }
    }
}
