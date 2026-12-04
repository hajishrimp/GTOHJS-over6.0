package com.gtolib;

import java.awt.AlphaComposite;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.awt.image.DataBufferInt;
import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.function.BooleanSupplier;
import javax.imageio.ImageIO;

public final class ㅤࣰࣷࣾ implements Closeable {
    public static final int ㅤࣦࣵࣥ = 8192;
    private final Path ㅤࣺ࣬ࣾ;
    private final int[] ㅤ࣮࣭ࣺ;
    private int ㅤࣦࣨࣻ;
    private int ㅤ࣯ࣴ࣪ = 2147483647;
    private int ㅤࣱࣳࣥ = 2147483647;
    private int ㅤࣥࣼࣷ;
    private int ㅤࣹࣳࣷ;

    public ㅤࣰࣷࣾ(Path var1, int var2) throws IOException {
        this.ㅤࣺ࣬ࣾ = Files.createTempDirectory(var1, ".drone-orbit-");
        this.ㅤ࣮࣭ࣺ = new int[var2];
    }

    public void ㅤࣦࣵࣥ(byte[] var1, int var2) throws IOException {
        BufferedImage var3;
        int var4 = (var3 = ImageIO.read(new ByteArrayInputStream(var1))).getWidth();
        int var5 = var3.getHeight();
        int[] var6 = new int[var4];

        for (int var7 = 0; var7 < var5; var7++) {
            var3.getRGB(0, var7, var4, 1, var6, 0, var4);

            for (int var8 = 0; var8 < var4; var8++) {
                if (var6[var8] >>> 24 != 0) {
                    this.ㅤ࣯ࣴ࣪ = Math.min(this.ㅤ࣯ࣴ࣪, var8);
                    this.ㅤࣱࣳࣥ = Math.min(this.ㅤࣱࣳࣥ, var7);
                    this.ㅤࣥࣼࣷ = Math.max(this.ㅤࣥࣼࣷ, var8 + 1);
                    this.ㅤࣹࣳࣷ = Math.max(this.ㅤࣹࣳࣷ, var7 + 1);
                }
            }
        }

        int var9 = this.ㅤࣦࣨࣻ++;
        this.ㅤ࣮࣭ࣺ[var9] = var2;
        Files.write(this.ㅤࣦࣵࣥ(var9), var1);
    }

    public boolean ㅤࣦࣵࣥ(Path var1, ㅤࣣࣤࣾ.ㅤ࣯ࣩࣥ var2, int var3, int var4, int var5, BooleanSupplier var6) throws IOException {
        if (var6.getAsBoolean()) {
            return false;
        }

        if (this.ㅤࣥࣼࣷ == 0) {
            this.ㅤ࣯ࣴ࣪ = this.ㅤࣱࣳࣥ = 0;
            this.ㅤࣥࣼࣷ = this.ㅤࣹࣳࣷ = 1;
        }

        int var7 = this.ㅤࣥࣼࣷ - this.ㅤ࣯ࣴ࣪;
        int var8 = this.ㅤࣹࣳࣷ - this.ㅤࣱࣳࣥ;
        if (var4 == 0 && var5 == 0) {
            var4 = var7;
            var5 = var8;
        } else if (var4 == 0) {
            var4 = Math.max(1, (int)Math.round((double)var5 * var7 / var8));
        } else if (var5 == 0) {
            var5 = Math.max(1, (int)Math.round((double)var4 * var8 / var7));
        }

        if (var4 <= 8192 && var5 <= 8192) {
            BufferedImage var18;
            Graphics2D var19;
            (var19 = (var18 = new BufferedImage(var4, var5, 2)).createGraphics()).setComposite(AlphaComposite.Src);
            var19.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);

            try (ㅤࣣࣤࣾ var16 = ㅤࣣࣤࣾ.ㅤࣦࣵࣥ(var1, var2, this.ㅤࣦࣨࣻ)) {
                for (int var17 = 0; var17 < this.ㅤࣦࣨࣻ; var17++) {
                    if (var6.getAsBoolean()) {
                        return false;
                    }

                    BufferedImage var9 = ImageIO.read(this.ㅤࣦࣵࣥ(var17).toFile());
                    var19.drawImage(var9, 0, 0, var4, var5, this.ㅤ࣯ࣴ࣪, this.ㅤࣱࣳࣥ, this.ㅤࣥࣼࣷ, this.ㅤࣹࣳࣷ, null);
                    ㅤࣦࣵࣥ(var18, var3);
                    var16.ㅤࣦࣵࣥ(var18, this.ㅤ࣮࣭ࣺ[var17]);
                }

                var16.ㅤࣦࣵࣥ();
            } finally {
                var19.dispose();
            }

            return !var6.getAsBoolean();
        } else {
            throw new IOException("Drone animation dimensions exceed 8192");
        }
    }

    private static void ㅤࣦࣵࣥ(BufferedImage var0, int var1) {
        if (var1 != 100) {
            var1 = 1 + (100 - var1) * 63 / 99;
            int[] var7 = ((DataBufferInt)var0.getRaster().getDataBuffer()).getData();

            for (int var2 = 0; var2 < var7.length; var2++) {
                int var3;
                if ((var3 = var7[var2]) >>> 24 == 0) {
                    var7[var2] = 0;
                } else {
                    int var4 = Math.min(255, ((var3 >>> 16 & 0xFF) + var1 / 2) / var1 * var1);
                    int var5 = Math.min(255, ((var3 >>> 8 & 0xFF) + var1 / 2) / var1 * var1);
                    int var6 = Math.min(255, ((var3 & 0xFF) + var1 / 2) / var1 * var1);
                    var7[var2] = var3 & 0xFF000000 | var4 << 16 | var5 << 8 | var6;
                }
            }
        }
    }

    private Path ㅤࣦࣵࣥ(int var1) {
        return this.ㅤࣺ࣬ࣾ.resolve(Integer.toString(var1) + ".png");
    }

    @Override
    public void close() throws IOException {
        for (int var1 = 0; var1 < this.ㅤࣦࣨࣻ; var1++) {
            Files.deleteIfExists(this.ㅤࣦࣵࣥ(var1));
        }

        Files.deleteIfExists(this.ㅤࣺ࣬ࣾ);
    }
}
