package com.gtolib.utils;

import com.gto.datasynclib.datastream.codec.StreamDecoder;
import com.gto.datasynclib.datastream.codec.StreamEncoder;
import com.gto.datasynclib.util.FileUtil;
import com.gto.datasynclib.util.VersionedFriendlyByteBuf;
import com.gtolib.GTOCore;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.buffer.Unpooled;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.HexFormat;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.Consumer;
import java.util.stream.Stream;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import net.minecraft.network.FriendlyByteBuf;
import org.jetbrains.annotations.ApiStatus.ScheduledForRemoval;

public final class FileUtils {
    @Deprecated(since = "0.6.0", forRemoval = true)
    @ScheduledForRemoval(inVersion = "0.7.0")
    private static final String ㅤࣦࣵࣥ = ".legacy";
    @Deprecated(since = "0.6.0", forRemoval = true)
    @ScheduledForRemoval(inVersion = "0.7.0")
    private static final String ㅤࣺ࣬ࣾ = ".unreadable";
    private static final Map<String, ReentrantLock> ㅤ࣮࣭ࣺ = new ConcurrentHashMap<>();

    private FileUtils() {
    }

    public static Stream<File> ㅤࣦࣵࣥ(File var0) {
        File[] var1;
        return (var1 = var0.listFiles((var0x, var1x) -> var1x.toLowerCase().endsWith(".ser"))) == null
            ? Stream.empty()
            : Arrays.stream(var1).filter(var0x -> !var0x.isDirectory());
    }

    public static void ㅤࣺ࣬ࣾ(File var0) {
        if (var0.exists() && var0.isDirectory()) {
            File[] var1;
            if ((var1 = var0.listFiles()) != null) {
                int var2 = var1.length;

                for (int var3 = 0; var3 < var2; var3++) {
                    File var4;
                    if ((var4 = var1[var3]).isDirectory()) {
                        ㅤࣺ࣬ࣾ(var4);
                    } else {
                        var4.delete();
                    }
                }
            }

            var0.delete();
        }
    }

    public static String ㅤࣦࣵࣥ(File var0, String var1) {
        try (FileInputStream var7 = new FileInputStream(var0)) {
            MessageDigest var8 = MessageDigest.getInstance(var1);
            byte[] var2 = new byte[8192];

            int var3;
            while ((var3 = var7.read(var2)) != -1) {
                var8.update(var2, 0, var3);
            }

            byte[] var9 = var8.digest();
            return HexFormat.of().formatHex(var9);
        } catch (NoSuchAlgorithmException | IOException var6) {
            throw new RuntimeException(var6);
        }
    }

    public static void ㅤࣦࣵࣥ(File var0, Consumer<FriendlyByteBuf> var1) {
        ByteBuf var2 = ByteBufAllocator.DEFAULT.buffer();

        try {
            var1.accept(new FriendlyByteBuf(var2));
            FileUtil.write(var0.toPath(), var2);
        } catch (Exception var7) {
            try {
                Files.deleteIfExists(var0.toPath());
            } catch (IOException var6) {
            }

            throw new RuntimeException(var7);
        } finally {
            var2.release();
        }
    }

    public static void ㅤࣺ࣬ࣾ(File var0, Consumer<FriendlyByteBuf> var1) {
        if (var0.exists()) {
            ByteBuf var2 = null;

            try {
                var2 = FileUtil.read(var0.toPath());
                var1.accept(new FriendlyByteBuf(var2));
            } catch (Exception var7) {
                try {
                    Files.deleteIfExists(var0.toPath());
                } catch (IOException var6) {
                }

                throw new RuntimeException(var7);
            } finally {
                if (var2 != null) {
                    var2.release();
                }
            }
        }
    }

    public static <T> void ㅤࣦࣵࣥ(T var0, OutputStream var1, StreamEncoder<? super FriendlyByteBuf, T> var2) {
        ByteBuf var3 = ByteBufAllocator.DEFAULT.buffer();

        try {
            var2.encode(new FriendlyByteBuf(var3), var0);
            var3.getBytes(var3.readerIndex(), var1, var3.readableBytes());
            var1.flush();
            var1.close();
        } catch (IOException var6) {
            throw new RuntimeException(var6);
        } finally {
            var3.release();
        }
    }

    public static <T> void ㅤࣦࣵࣥ(T var0, File var1, int var2, StreamEncoder<? super VersionedFriendlyByteBuf, T> var3) {
        try {
            Path var4;
            if (!Files.exists(var4 = Paths.get(var1.getParent()))) {
                Files.createDirectories(var4);
            }

            var4 = Files.createTempFile(var4, "temp", ".tmp");

            try {
                FileUtil.writeVersioned(var4, var2, var3, var0);
                Files.move(var4, var1.toPath(), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
            } catch (IOException var5) {
                Files.deleteIfExists(var4);
                throw var5;
            }
        } catch (IOException var6) {
            throw new RuntimeException(var6);
        }
    }

    public static <T> T ㅤࣦࣵࣥ(File var0, StreamDecoder<? super VersionedFriendlyByteBuf, T> var1, StreamDecoder<? super FriendlyByteBuf, T> var2) {
        ByteBuf var3 = null;

        try {
            var3 = FileUtil.read(var0.toPath());

            try {
                return (T)FileUtil.readVersioned(var3, var1);
            } catch (RuntimeException var9) {
                var3.readerIndex(0);

                try {
                    var12 = var2.decode(new FriendlyByteBuf(var3));
                } catch (RuntimeException var8) {
                    var8.addSuppressed(var9);
                    ㅤࣺ࣬ࣾ(var0, ".unreadable");
                    throw var8;
                }

                ㅤࣺ࣬ࣾ(var0, var12 == null ? ".unreadable" : ".legacy");
            }
        } catch (IOException var10) {
            throw new RuntimeException(var10);
        } finally {
            if (var3 != null) {
                var3.release();
            }
        }

        return (T)var12;
    }

    @Deprecated(since = "0.6.0", forRemoval = true)
    @ScheduledForRemoval(inVersion = "0.7.0")
    private static void ㅤࣺ࣬ࣾ(File var0, String var1) {
        Path var3;
        if (!Files.exists(var3 = var0.toPath().resolveSibling(var0.getName() + var1))) {
            try {
                Files.copy(var0.toPath(), var3);
                GTOCore.LOGGER.info("Backed up the pre-version file {} to {}", var0, var3.getFileName());
            } catch (IOException var2) {
                GTOCore.LOGGER.warn("Failed to back up the pre-version file {}", var0, var2);
            }
        }
    }

    public static <T> void saveToFile(T var0, File var1, StreamEncoder<? super FriendlyByteBuf, T> var2) {
        try {
            Path var3;
            if (!Files.exists(var3 = Paths.get(var1.getParent()))) {
                Files.createDirectories(var3);
            }

            var3 = Files.createTempFile(var3, "temp", ".tmp");

            try {
                FileUtil.write(var3, var2, var0);
                Files.move(var3, var1.toPath(), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
            } catch (IOException var4) {
                Files.deleteIfExists(var3);
                throw var4;
            }
        } catch (IOException var5) {
            throw new RuntimeException(var5);
        }
    }

    public static <T> T ㅤࣦࣵࣥ(InputStream var0, StreamDecoder<? super FriendlyByteBuf, ? extends T> var1) {
        ByteBuf var2 = null;

        try {
            var2 = Unpooled.wrappedBuffer(var0.readAllBytes());
            var0.close();
            return (T)var1.decode(new FriendlyByteBuf(var2));
        } catch (IOException var5) {
            throw new RuntimeException(var5);
        } finally {
            if (var2 != null) {
                var2.release();
            }
        }
    }

    public static <T> T loadFromFile(File var0, StreamDecoder<? super FriendlyByteBuf, ? extends T> var1) {
        ByteBuf var2 = null;

        try {
            var2 = FileUtil.read(var0.toPath());
            return (T)var1.decode(new FriendlyByteBuf(var2));
        } catch (IOException var5) {
            throw new RuntimeException(var5);
        } finally {
            if (var2 != null) {
                var2.release();
            }
        }
    }

    public static <T> void ㅤࣺ࣬ࣾ(T var0, File var1, StreamEncoder<? super FriendlyByteBuf, T> var2) {
        try {
            Path var3;
            if (!Files.exists(var3 = Paths.get(var1.getParent()))) {
                Files.createDirectories(var3);
            }

            var3 = Files.createTempFile(var3, "temp", ".tmp");

            try (GZIPOutputStream var4 = new GZIPOutputStream(new FileOutputStream(var3.toFile()))) {
                ㅤࣦࣵࣥ(var0, var4, var2);
                Files.move(var3, var1.toPath(), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
            } catch (IOException var7) {
                Files.deleteIfExists(var3);
                throw var7;
            }
        } catch (IOException var8) {
            throw new RuntimeException(var8);
        }
    }

    public static <T> T ㅤࣺ࣬ࣾ(File var0, StreamDecoder<? super FriendlyByteBuf, ? extends T> var1) {
        try (GZIPInputStream var5 = new GZIPInputStream(new FileInputStream(var0))) {
            return ㅤࣦࣵࣥ(var5, var1);
        } catch (IOException var4) {
            throw new RuntimeException(var4);
        }
    }

    public static ReentrantLock ㅤ࣮࣭ࣺ(File var0) {
        return ㅤ࣮࣭ࣺ.computeIfAbsent(var0.getAbsolutePath(), var0x -> new ReentrantLock());
    }
}
