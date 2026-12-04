package com.gtolib;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.InetAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.UnknownHostException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpClient.Redirect;
import java.net.http.HttpResponse.BodyHandlers;
import java.time.Duration;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

final class ㅤࣲ࣬࣬ {
    static final int ㅤࣦࣵࣥ = 512;
    private static final int ㅤࣺ࣬ࣾ = 3;
    private static final int ㅤ࣮࣭ࣺ = 8;
    private static final Duration ㅤࣦࣨࣻ = Duration.ofSeconds(5L);
    private static final Duration ㅤ࣯ࣴ࣪ = Duration.ofSeconds(15L);
    private static final AtomicInteger ㅤࣱࣳࣥ = new AtomicInteger();
    private static final ExecutorService ㅤࣥࣼࣷ = Executors.newFixedThreadPool(2, var0 -> {
        Thread var1;
        (var1 = new Thread(var0, "GTO Monitor Image Fetch")).setDaemon(true);
        return var1;
    });
    private static final HttpClient ㅤࣹࣳࣷ = HttpClient.newBuilder().followRedirects(Redirect.NEVER).connectTimeout(ㅤࣦࣨࣻ).build();

    private ㅤࣲ࣬࣬() {
    }

    static boolean ㅤࣦࣵࣥ(String var0, ㅤࣲ࣬࣬.ㅤࣩࣸࣻ var1) {
        if (ㅤࣱࣳࣥ.incrementAndGet() > 8) {
            ㅤࣱࣳࣥ.decrementAndGet();
            return false;
        } else {
            ㅤࣥࣼࣷ.execute(() -> {
                try {
                    var1.ㅤࣦࣵࣥ(ㅤࣶ࣬࣪.ㅤࣦࣵࣥ(ㅤࣺ࣬ࣾ(var0, var1)));
                    return;
                } catch (ㅤࣶ࣬࣪.ㅤࣩࣸࣻ var5) {
                    var1.ㅤࣦࣵࣥ(var5.ㅤࣦࣵࣥ);
                    return;
                } catch (RuntimeException var6) {
                    var1.ㅤࣦࣵࣥ("network");
                } finally {
                    ㅤࣱࣳࣥ.decrementAndGet();
                }
            });
            return true;
        }
    }

    static boolean ㅤࣦࣵࣥ(String var0) {
        if (!var0.isEmpty() && var0.length() <= 512) {
            try {
                String var1;
                URI var3;
                return (var1 = (var3 = new URI(var0)).getScheme()) != null
                    && (var1.equalsIgnoreCase("http") || var1.equalsIgnoreCase("https"))
                    && var3.getHost() != null;
            } catch (URISyntaxException var2) {
                return false;
            }
        } else {
            return false;
        }
    }

    private static byte[] ㅤࣺ࣬ࣾ(String var0, ㅤࣲ࣬࣬.ㅤࣩࣸࣻ var1) throws ㅤࣶ࣬࣪.ㅤࣩࣸࣻ {
        try {
            var13 = new URI(var0);
        } catch (URISyntaxException var12) {
            throw new ㅤࣶ࣬࣪.ㅤࣩࣸࣻ("bad_url");
        }

        long var3 = System.nanoTime() + ㅤ࣯ࣴ࣪.toNanos();

        for (int var2 = 0; var2 <= 3; var2++) {
            ㅤࣦࣵࣥ(var13);
            Duration var5 = Duration.ofNanos(Math.max(1L, var3 - System.nanoTime()));
            HttpRequest var14 = HttpRequest.newBuilder(var13)
                .timeout(var5)
                .header("User-Agent", "GTOCore-Monitor/1.0")
                .header("Accept", "image/*")
                .GET()
                .build();

            try {
                var15 = ㅤࣹࣳࣷ.send(var14, BodyHandlers.ofInputStream());
            } catch (IOException var10) {
                throw new ㅤࣶ࣬࣪.ㅤࣩࣸࣻ("network");
            } catch (InterruptedException var11) {
                Thread.currentThread().interrupt();
                throw new ㅤࣶ࣬࣪.ㅤࣩࣸࣻ("network");
            }

            int var6;
            if ((var6 = var15.statusCode()) < 300 || var6 >= 400) {
                if (var6 != 200) {
                    ㅤࣦࣵࣥ((InputStream)var15.body());
                    throw new ㅤࣶ࣬࣪.ㅤࣩࣸࣻ("http_status");
                }

                long var7;
                if ((var7 = var15.headers().firstValueAsLong("Content-Length").orElse(-1L)) > 16777216L) {
                    ㅤࣦࣵࣥ((InputStream)var15.body());
                    throw new ㅤࣶ࣬࣪.ㅤࣩࣸࣻ("too_large");
                }

                return ㅤࣦࣵࣥ((InputStream)var15.body(), var7, var3, var1);
            }

            ㅤࣦࣵࣥ((InputStream)var15.body());
            String var16;
            if ((var16 = var15.headers().firstValue("Location").orElse(null)) == null) {
                throw new ㅤࣶ࣬࣪.ㅤࣩࣸࣻ("http_status");
            }

            try {
                var13 = var13.resolve(new URI(var16));
            } catch (URISyntaxException var9) {
                throw new ㅤࣶ࣬࣪.ㅤࣩࣸࣻ("bad_url");
            }
        }

        throw new ㅤࣶ࣬࣪.ㅤࣩࣸࣻ("http_status");
    }

    private static byte[] ㅤࣦࣵࣥ(InputStream var0, long var1, long var3, ㅤࣲ࣬࣬.ㅤࣩࣸࣻ var5) throws ㅤࣶ࣬࣪.ㅤࣩࣸࣻ {
        try (var0) {
            ByteArrayOutputStream var7 = new ByteArrayOutputStream(var1 > 0L ? (int)var1 : 65536);
            byte[] var8 = new byte[16384];
            int var9 = -1;

            int var10;
            while ((var10 = var0.read(var8)) >= 0) {
                var7.write(var8, 0, var10);
                if (var7.size() > 16777216) {
                    throw new ㅤࣶ࣬࣪.ㅤࣩࣸࣻ("too_large");
                }

                if (System.nanoTime() > var3) {
                    throw new ㅤࣶ࣬࣪.ㅤࣩࣸࣻ("network");
                }

                if (var1 > 0L && (var10 = (int)(var7.size() * 100L / var1)) != var9) {
                    var9 = var10;
                    var5.ㅤࣦࣵࣥ(var10);
                }
            }

            return var7.toByteArray();
        } catch (IOException var13) {
            throw new ㅤࣶ࣬࣪.ㅤࣩࣸࣻ("network");
        }
    }

    private static void ㅤࣦࣵࣥ(InputStream var0) {
        try {
            var0.close();
        } catch (IOException var1) {
        }
    }

    private static void ㅤࣦࣵࣥ(URI var0) throws ㅤࣶ࣬࣪.ㅤࣩࣸࣻ {
        String var1;
        if (!(var1 = var0.getScheme() == null ? "" : var0.getScheme().toLowerCase(Locale.ROOT)).equals("http") && !var1.equals("https")) {
            throw new ㅤࣶ࣬࣪.ㅤࣩࣸࣻ("bad_url");
        }

        String var5;
        if ((var5 = var0.getHost()) != null && !var5.isEmpty()) {
            try {
                var6 = InetAddress.getAllByName(var5);
            } catch (UnknownHostException var4) {
                throw new ㅤࣶ࣬࣪.ㅤࣩࣸࣻ("network");
            }

            int var7 = var6.length;

            for (int var2 = 0; var2 < var7; var2++) {
                InetAddress var3;
                if (ㅤࣦࣵࣥ(var3 = var6[var2])) {
                    throw new ㅤࣶ࣬࣪.ㅤࣩࣸࣻ("blocked_host");
                }
            }
        } else {
            throw new ㅤࣶ࣬࣪.ㅤࣩࣸࣻ("bad_url");
        }
    }

    static boolean ㅤࣦࣵࣥ(InetAddress var0) {
        if (!var0.isAnyLocalAddress() && !var0.isLoopbackAddress() && !var0.isLinkLocalAddress() && !var0.isSiteLocalAddress() && !var0.isMulticastAddress()) {
            byte[] var3;
            if ((var3 = var0.getAddress()).length != 4) {
                return var3.length == 16 && (var3[0] & 254) == 252;
            }

            int var1 = var3[0] & 255;
            int var2 = var3[1] & 255;
            return var1 == 0 || var1 >= 224 || var1 == 100 && (var2 & 192) == 64 || var1 == 192 && var2 == 0 && (var3[2] & 255) == 0;
        } else {
            return true;
        }
    }

    interface ㅤࣩࣸࣻ {
        void ㅤࣦࣵࣥ(int var1);

        void ㅤࣦࣵࣥ(ㅤࣶ࣬࣪.ㅤ࣯ࣩࣥ var1);

        void ㅤࣦࣵࣥ(String var1);
    }
}
