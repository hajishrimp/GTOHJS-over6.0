package com.gtolib;

import java.awt.image.BufferedImage;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.DataOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.zip.CRC32;
import javax.imageio.IIOImage;
import javax.imageio.ImageIO;
import javax.imageio.ImageTypeSpecifier;
import javax.imageio.ImageWriteParam;
import javax.imageio.ImageWriter;
import javax.imageio.metadata.IIOMetadata;
import javax.imageio.metadata.IIOMetadataNode;
import javax.imageio.stream.FileImageOutputStream;
import javax.imageio.stream.MemoryCacheImageOutputStream;

public abstract class ㅤࣣࣤࣾ implements Closeable {
    public static ㅤࣣࣤࣾ ㅤࣦࣵࣥ(Path var0, ㅤࣣࣤࣾ.ㅤ࣯ࣩࣥ var1, int var2) throws IOException {
        switch (var1) {
            case APNG:
                return new ㅤࣣࣤࣾ.ㅤࣩࣸࣻ(var0, var2);
            case GIF:
                return new ㅤࣣࣤࣾ.ㅤࣩࣶࣤ(var0);
            case PNG:
                return new ㅤࣣࣤࣾ.ㅤ࣮ࣤ࣪(var0);
            default:
                throw new MatchException(null, null);
        }
    }

    public abstract void ㅤࣦࣵࣥ(BufferedImage var1, int var2) throws IOException;

    public abstract void ㅤࣦࣵࣥ() throws IOException;

    static final class ㅤ࣮ࣤ࣪ extends ㅤࣣࣤࣾ {
        private final Path ㅤࣦࣵࣥ;

        ㅤ࣮ࣤ࣪(Path var1) {
            this.ㅤࣦࣵࣥ = var1;
        }

        @Override
        public void ㅤࣦࣵࣥ(BufferedImage var1, int var2) throws IOException {
            ImageIO.write(var1, "png", this.ㅤࣦࣵࣥ.toFile());
        }

        @Override
        public void ㅤࣦࣵࣥ() {
        }

        @Override
        public void close() {
        }
    }

    static final class ㅤࣩࣶࣤ extends ㅤࣣࣤࣾ {
        private static final String ㅤࣦࣵࣥ = "javax_imageio_gif_image_1.0";
        private final FileImageOutputStream ㅤࣺ࣬ࣾ;
        private final ImageWriter ㅤ࣮࣭ࣺ = ImageIO.getImageWritersByFormatName("gif").next();
        private boolean ㅤࣦࣨࣻ = true;

        ㅤࣩࣶࣤ(Path var1) throws IOException {
            Files.createFile(var1);
            this.ㅤࣺ࣬ࣾ = new FileImageOutputStream(var1.toFile());
            this.ㅤ࣮࣭ࣺ.setOutput(this.ㅤࣺ࣬ࣾ);

            try {
                this.ㅤ࣮࣭ࣺ.prepareWriteSequence(null);
            } catch (IOException | RuntimeException var2) {
                this.close();
                throw var2;
            }
        }

        @Override
        public void ㅤࣦࣵࣥ(BufferedImage var1, int var2) throws IOException {
            ImageWriteParam var3 = this.ㅤ࣮࣭ࣺ.getDefaultWriteParam();
            IIOMetadata var4;
            IIOMetadataNode var5;
            IIOMetadataNode var6;
            (var6 = (IIOMetadataNode)(var5 = (IIOMetadataNode)(var4 = this.ㅤ࣮࣭ࣺ.getDefaultImageMetadata(ImageTypeSpecifier.createFromRenderedImage(var1), var3))
                        .getAsTree("javax_imageio_gif_image_1.0"))
                    .getElementsByTagName("GraphicControlExtension")
                    .item(0))
                .setAttribute("disposalMethod", "restoreToBackgroundColor");
            var6.setAttribute("userInputFlag", "FALSE");
            var6.setAttribute("delayTime", Integer.toString(Math.max(1, Math.round(var2 / 10.0F))));
            if (this.ㅤࣦࣨࣻ) {
                IIOMetadataNode var7 = new IIOMetadataNode("ApplicationExtensions");
                (var6 = new IIOMetadataNode("ApplicationExtension")).setAttribute("applicationID", "NETSCAPE");
                var6.setAttribute("authenticationCode", "2.0");
                var6.setUserObject(new byte[]{1, 0, 0});
                var7.appendChild(var6);
                var5.appendChild(var7);
            }

            var4.setFromTree("javax_imageio_gif_image_1.0", var5);
            this.ㅤ࣮࣭ࣺ.writeToSequence(new IIOImage(var1, null, var4), var3);
            this.ㅤࣺ࣬ࣾ.flushBefore(this.ㅤࣺ࣬ࣾ.getStreamPosition());
            this.ㅤࣦࣨࣻ = false;
        }

        @Override
        public void ㅤࣦࣵࣥ() throws IOException {
            this.ㅤ࣮࣭ࣺ.endWriteSequence();
        }

        @Override
        public void close() throws IOException {
            this.ㅤ࣮࣭ࣺ.dispose();
            this.ㅤࣺ࣬ࣾ.close();
        }
    }

    public enum ㅤ࣯ࣩࣥ {
        APNG("apng"),
        GIF("gif"),
        PNG("png");

        public final String extension;

        ㅤ࣯ࣩࣥ(String var3) {
            this.extension = var3;
        }
    }

    static final class ㅤࣩࣸࣻ extends ㅤࣣࣤࣾ {
        private static final int ㅤࣦࣵࣥ = 1229472850;
        private static final int ㅤࣺ࣬ࣾ = 1229209940;
        private static final int ㅤ࣮࣭ࣺ = 1229278788;
        private static final int ㅤࣦࣨࣻ = 1633899596;
        private static final int ㅤ࣯ࣴ࣪ = 1717785676;
        private static final int ㅤࣱࣳࣥ = 1717846356;
        private final DataOutputStream ㅤࣥࣼࣷ;
        private final CRC32 ㅤࣹࣳࣷ = new CRC32();
        private final int ㅤࣲ࣯ࣣ;
        private final ImageWriter ㅤࣲࣦࣻ = ImageIO.getImageWritersByFormatName("png").next();
        private int ㅤ࣭ࣤࣳ;
        private int ㅤࣰࣥࣳ;

        ㅤࣩࣸࣻ(Path var1, int var2) throws IOException {
            this.ㅤࣥࣼࣷ = new DataOutputStream(new BufferedOutputStream(Files.newOutputStream(var1, StandardOpenOption.CREATE_NEW)));
            this.ㅤࣲ࣯ࣣ = var2;
        }

        @Override
        public void ㅤࣦࣵࣥ(BufferedImage var1, int var2) throws IOException {
            ByteArrayOutputStream var3 = new ByteArrayOutputStream();
            MemoryCacheImageOutputStream var4 = new MemoryCacheImageOutputStream(var3);

            try {
                this.ㅤࣲࣦࣻ.setOutput(var4);
                ImageWriteParam var5;
                (var5 = this.ㅤࣲࣦࣻ.getDefaultWriteParam()).setCompressionMode(2);
                var5.setCompressionQuality(0.0F);
                this.ㅤࣲࣦࣻ.write(null, new IIOImage(var1, null, null), var5);
            } catch (Throwable var9) {
                try {
                    var4.close();
                } catch (Throwable var8) {
                    var9.addSuppressed(var8);
                }

                throw var9;
            }

            var4.close();
            byte[] var14;
            ByteBuffer var15;
            long var6 = (var15 = ByteBuffer.wrap(var14 = var3.toByteArray())).getLong();
            if (this.ㅤ࣭ࣤࣳ == 0) {
                this.ㅤࣥࣼࣷ.writeLong(var6);
            }

            while (var15.hasRemaining()) {
                int var10 = var15.getInt();
                int var11 = var15.getInt();
                int var16 = var15.position();
                if (var11 == 1229472850) {
                    int var12 = var15.getInt(var16);
                    int var7 = var15.getInt(var16 + 4);
                    if (this.ㅤ࣭ࣤࣳ == 0) {
                        this.ㅤࣦࣵࣥ(1229472850, var14, var16, var10);
                        this.ㅤࣦࣵࣥ(1633899596, ByteBuffer.allocate(8).putInt(this.ㅤࣲ࣯ࣣ).putInt(0).array(), 0, 8);
                    }

                    ByteBuffer var13 = ByteBuffer.allocate(26)
                        .putInt(this.ㅤࣰࣥࣳ++)
                        .putInt(var12)
                        .putInt(var7)
                        .putInt(0)
                        .putInt(0)
                        .putShort((short)var2)
                        .putShort((short)1000)
                        .put((byte)0)
                        .put((byte)0);
                    this.ㅤࣦࣵࣥ(1717785676, var13.array(), 0, 26);
                } else if (var11 == 1229209940) {
                    if (this.ㅤ࣭ࣤࣳ == 0) {
                        this.ㅤࣦࣵࣥ(1229209940, var14, var16, var10);
                    } else {
                        this.ㅤࣦࣵࣥ(1717846356, var10 + 4);
                        this.ㅤࣦࣵࣥ(this.ㅤࣰࣥࣳ++);
                        this.ㅤࣥࣼࣷ.write(var14, var16, var10);
                        this.ㅤࣹࣳࣷ.update(var14, var16, var10);
                        this.ㅤࣥࣼࣷ.writeInt((int)this.ㅤࣹࣳࣷ.getValue());
                    }
                }

                var15.position(var16 + var10 + 4);
            }

            this.ㅤ࣭ࣤࣳ++;
        }

        private void ㅤࣦࣵࣥ(int var1) throws IOException {
            this.ㅤࣥࣼࣷ.writeInt(var1);
            this.ㅤࣹࣳࣷ.update(var1 >>> 24);
            this.ㅤࣹࣳࣷ.update(var1 >>> 16);
            this.ㅤࣹࣳࣷ.update(var1 >>> 8);
            this.ㅤࣹࣳࣷ.update(var1);
        }

        private void ㅤࣦࣵࣥ(int var1, int var2) throws IOException {
            this.ㅤࣥࣼࣷ.writeInt(var2);
            this.ㅤࣹࣳࣷ.reset();
            this.ㅤࣦࣵࣥ(var1);
        }

        private void ㅤࣦࣵࣥ(int var1, byte[] var2, int var3, int var4) throws IOException {
            this.ㅤࣦࣵࣥ(var1, var4);
            this.ㅤࣥࣼࣷ.write(var2, var3, var4);
            this.ㅤࣹࣳࣷ.update(var2, var3, var4);
            this.ㅤࣥࣼࣷ.writeInt((int)this.ㅤࣹࣳࣷ.getValue());
        }

        @Override
        public void ㅤࣦࣵࣥ() throws IOException {
            if (this.ㅤ࣭ࣤࣳ != this.ㅤࣲ࣯ࣣ) {
                throw new IOException("Incomplete drone animation");
            }

            this.ㅤࣦࣵࣥ(1229278788, 0);
            this.ㅤࣥࣼࣷ.writeInt((int)this.ㅤࣹࣳࣷ.getValue());
        }

        @Override
        public void close() throws IOException {
            this.ㅤࣲࣦࣻ.dispose();
            this.ㅤࣥࣼࣷ.close();
        }
    }
}
