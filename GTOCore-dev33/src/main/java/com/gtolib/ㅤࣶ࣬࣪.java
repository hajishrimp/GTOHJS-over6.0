package com.gtolib;

import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Iterator;
import javax.imageio.ImageIO;
import javax.imageio.ImageReadParam;
import javax.imageio.ImageReader;
import javax.imageio.stream.ImageInputStream;

public final class ㅤࣶ࣬࣪ {
    public static final int ㅤࣦࣵࣥ = 512;
    public static final int ㅤࣺ࣬ࣾ = 1048576;
    public static final int ㅤ࣮࣭ࣺ = 16777216;
    private static final long ㅤࣦࣨࣻ = 67108864L;
    private static final int ㅤ࣯ࣴ࣪ = 2048;
    private static final byte[] ㅤࣱࣳࣥ = new byte[]{-119, 80, 78, 71, 13, 10, 26, 10};

    private ㅤࣶ࣬࣪() {
    }

    public static ㅤࣶ࣬࣪.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ(byte[] var0) throws ㅤࣶ࣬࣪.ㅤࣩࣸࣻ {
        if (var0.length == 0) {
            throw new ㅤࣶ࣬࣪.ㅤࣩࣸࣻ("empty");
        }

        if (var0.length > 16777216) {
            throw new ㅤࣶ࣬࣪.ㅤࣩࣸࣻ("too_large");
        }

        try (ImageInputStream var1 = ImageIO.createImageInputStream(new ByteArrayInputStream(var0))) {
            label142: {
                Iterator var2;
                if ((var2 = var1 == null ? null : ImageIO.getImageReaders(var1)) != null && var2.hasNext()) {
                    ImageReader var3 = (ImageReader)var2.next();

                    try {
                        var3.setInput(var1, true, true);
                        int var4 = var3.getWidth(0);
                        int var13 = var3.getHeight(0);
                        if (var4 > 0 && var13 > 0 && (long)var4 * var13 <= 67108864L) {
                            ImageReadParam var17 = var3.getDefaultReadParam();
                            int var14;
                            if ((var14 = Math.max(1, (Math.max(var4, var13) + 2048 - 1) / 2048)) > 1) {
                                var17.setSourceSubsampling(var14, var14, 0, 0);
                            }

                            var15 = var3.read(0, var17);
                            break label142;
                        }

                        throw new ㅤࣶ࣬࣪.ㅤࣩࣸࣻ("too_large");
                    } finally {
                        var3.dispose();
                    }
                }

                throw new ㅤࣶ࣬࣪.ㅤࣩࣸࣻ("unsupported");
            }
        } catch (IOException | RuntimeException var12) {
            throw new ㅤࣶ࣬࣪.ㅤࣩࣸࣻ("unreadable");
        }

        if (var15 == null) {
            throw new ㅤࣶ࣬࣪.ㅤࣩࣸࣻ("unreadable");
        }

        int var16 = 512;

        for (int var18 = 0; var18 < 4; var18++) {
            BufferedImage var19;
            byte[] var20;
            if ((var20 = ㅤࣺ࣬ࣾ(var19 = ㅤࣦࣵࣥ(var15, var16))).length <= 1048576) {
                return new ㅤࣶ࣬࣪.ㅤ࣯ࣩࣥ(var20, var19.getWidth(), var19.getHeight());
            }

            var16 = var16 * 3 / 4;
        }

        throw new ㅤࣶ࣬࣪.ㅤࣩࣸࣻ("too_large");
    }

    public static ㅤࣶ࣬࣪.ㅤ࣯ࣩࣥ ㅤࣺ࣬ࣾ(byte[] var0) throws ㅤࣶ࣬࣪.ㅤࣩࣸࣻ {
        if (var0.length <= 1048576 && var0.length >= 33) {
            for (int var1 = 0; var1 < ㅤࣱࣳࣥ.length; var1++) {
                if (var0[var1] != ㅤࣱࣳࣥ[var1]) {
                    throw new ㅤࣶ࣬࣪.ㅤࣩࣸࣻ("unsupported");
                }
            }

            int var5 = ㅤࣦࣵࣥ(var0, 16);
            int var2 = ㅤࣦࣵࣥ(var0, 20);
            if (var5 > 0 && var2 > 0 && var5 <= 512 && var2 <= 512) {
                try {
                    BufferedImage var3;
                    if ((var3 = ImageIO.read(new ByteArrayInputStream(var0))) == null || var3.getWidth() != var5 || var3.getHeight() != var2) {
                        throw new ㅤࣶ࣬࣪.ㅤࣩࣸࣻ("unreadable");
                    }
                } catch (IOException | RuntimeException var4) {
                    throw new ㅤࣶ࣬࣪.ㅤࣩࣸࣻ("unreadable");
                }

                return new ㅤࣶ࣬࣪.ㅤ࣯ࣩࣥ(var0, var5, var2);
            } else {
                throw new ㅤࣶ࣬࣪.ㅤࣩࣸࣻ("too_large");
            }
        } else {
            throw new ㅤࣶ࣬࣪.ㅤࣩࣸࣻ("too_large");
        }
    }

    public static boolean ㅤ࣮࣭ࣺ(byte[] var0) {
        if (var0.length <= 1048576 && var0.length >= 33) {
            for (int var1 = 0; var1 < ㅤࣱࣳࣥ.length; var1++) {
                if (var0[var1] != ㅤࣱࣳࣥ[var1]) {
                    return false;
                }
            }

            int var3 = ㅤࣦࣵࣥ(var0, 16);
            int var2 = ㅤࣦࣵࣥ(var0, 20);
            return var3 > 0 && var2 > 0 && var3 <= 512 && var2 <= 512;
        } else {
            return false;
        }
    }

    private static int ㅤࣦࣵࣥ(byte[] var0, int var1) {
        return (var0[var1] & 0xFF) << 24 | (var0[var1 + 1] & 0xFF) << 16 | (var0[var1 + 2] & 0xFF) << 8 | var0[var1 + 3] & 0xFF;
    }

    private static BufferedImage ㅤࣦࣵࣥ(BufferedImage var0, int var1) {
        int var2 = var0.getWidth();
        int var3 = var0.getHeight();
        double var4 = Math.min(1.0, (double)var1 / Math.max(var2, var3));
        var1 = Math.max(1, (int)Math.round(var2 * var4));
        var2 = Math.max(1, (int)Math.round(var3 * var4));
        var0 = ㅤࣦࣵࣥ(var0);

        while (var0.getWidth() / 2 >= var1 && var0.getHeight() / 2 >= var2) {
            var0 = ㅤࣦࣵࣥ(var0, var0.getWidth() / 2, var0.getHeight() / 2);
        }

        return var0.getWidth() == var1 && var0.getHeight() == var2 ? var0 : ㅤࣦࣵࣥ(var0, var1, var2);
    }

    private static BufferedImage ㅤࣦࣵࣥ(BufferedImage var0) {
        return var0.getType() == 2 ? var0 : ㅤࣦࣵࣥ(var0, var0.getWidth(), var0.getHeight());
    }

    private static BufferedImage ㅤࣦࣵࣥ(BufferedImage var0, int var1, int var2) {
        BufferedImage var3;
        Graphics2D var4 = (var3 = new BufferedImage(var1, var2, 2)).createGraphics();

        try {
            var4.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
            var4.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
            var4.drawImage(var0, 0, 0, var1, var2, null);
        } finally {
            var4.dispose();
        }

        return var3;
    }

    private static byte[] ㅤࣺ࣬ࣾ(BufferedImage var0) throws ㅤࣶ࣬࣪.ㅤࣩࣸࣻ {
        ByteArrayOutputStream var1 = new ByteArrayOutputStream(65536);

        try {
            if (!ImageIO.write(var0, "png", var1)) {
                throw new ㅤࣶ࣬࣪.ㅤࣩࣸࣻ("unreadable");
            }
        } catch (IOException var2) {
            throw new ㅤࣶ࣬࣪.ㅤࣩࣸࣻ("unreadable");
        }

        return var1.toByteArray();
    }

    public record ㅤ࣯ࣩࣥ(byte[] data, int width, int height) {
        public ㅤ࣯ࣩࣥ(byte[] data, int width, int height) {
            this.data = data;
            this.width = width;
            this.height = height;
        }
    }

    public static final class ㅤࣩࣸࣻ extends Exception {
        public final String ㅤࣦࣵࣥ;

        public ㅤࣩࣸࣻ(String var1) {
            super(var1, null, false, false);
            this.ㅤࣦࣵࣥ = var1;
        }
    }
}
