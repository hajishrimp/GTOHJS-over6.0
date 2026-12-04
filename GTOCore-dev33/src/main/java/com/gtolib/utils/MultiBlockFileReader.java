package com.gtolib.utils;

import com.gregtechceu.gtceu.api.machine.multiblockpro.Piece;
import com.gregtechceu.gtceu.api.machine.multiblockpro.Piece.Builder;
import com.gregtechceu.gtceu.api.pattern.util.RelativeDirection;
import com.gto.datasynclib.datastream.codec.StreamCodec;
import com.gtocore.Core;
import io.netty.buffer.ByteBufUtil;
import io.netty.handler.codec.DecoderException;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.function.UnaryOperator;
import java.util.zip.GZIPInputStream;
import net.minecraft.network.FriendlyByteBuf;

public final class MultiBlockFileReader {
    public static final int ㅤࣦࣵࣥ = 1;
    public static final char ㅤࣺ࣬ࣾ = '!';
    private static final int ㅤ࣮࣭ࣺ = 57344;
    private static final int ㅤࣦࣨࣻ = -1;
    private static final RelativeDirection ㅤ࣯ࣴ࣪ = RelativeDirection.LEFT;
    private static final RelativeDirection ㅤࣱࣳࣥ = RelativeDirection.UP;
    private static final RelativeDirection ㅤࣥࣼࣷ = RelativeDirection.FRONT;

    private MultiBlockFileReader() {
    }

    public static Builder piece(String var0) {
        return ㅤࣦࣵࣥ(var0, UnaryOperator.identity());
    }

    public static Builder ㅤࣦࣵࣥ(String var0, UnaryOperator<String[][]> var1) {
        try (InputStream var2 = Core.class.getClassLoader().getResourceAsStream("pattern/" + var0 + ".mbs")) {
            if (var2 == null) {
                throw new RuntimeException("pattern not found: " + var0);
            }

            MultiBlockFileReader.ㅤࣩࣸࣻ var9;
            ㅤࣦࣵࣥ((var9 = load(var2)).charDir(), var9.stringDir(), var9.aisleDir());
            Builder var3 = Piece.start(var9.charDir(), var9.stringDir(), var9.aisleDir());
            String[][] var4 = new String[var9.pattern().length][];

            for (int var5 = 0; var5 < var4.length; var5++) {
                var4[var5] = (String[])var9.pattern()[var5].clone();
            }

            String[][] var13;
            int var10 = (var13 = var1.apply(var4)).length;

            for (int var11 = 0; var11 < var10; var11++) {
                String[] var12 = var13[var11];
                var3.aisle(var12);
            }

            return var3;
        } catch (IOException var8) {
            throw new RuntimeException(var8);
        }
    }

    public static UnaryOperator<String[][]> ㅤࣦࣵࣥ(String var0, String var1) {
        if (var0.length() != var1.length()) {
            throw new IllegalArgumentException("replace needs strings of equal length");
        } else {
            return var2 -> {
                String[][] var3 = var2;
                int var4 = var2.length;

                for (int var5 = 0; var5 < var4; var5++) {
                    String[] var6 = var3[var5];

                    for (int var7 = 0; var7 < var6.length; var7++) {
                        char[] var8 = var6[var7].toCharArray();

                        for (int var9 = 0; var9 < var8.length; var9++) {
                            int var10;
                            if ((var10 = var0.indexOf(var8[var9])) >= 0) {
                                var8[var9] = var1.charAt(var10);
                            }
                        }

                        var6[var7] = new String(var8);
                    }
                }

                return var2;
            };
        }
    }

    public static UnaryOperator<String[][]> portBehind(char var0) {
        return ㅤࣦࣵࣥ(var0, 0, 0, -1, '@');
    }

    public static char ㅤࣦࣵࣥ(int var0, char var1) {
        return (char)(57344 + (var0 << 8) + var1);
    }

    public static UnaryOperator<String[][]> ㅤࣦࣵࣥ(int var0, char var1, int[]... var2) {
        return var3 -> {
            for (int[] var6 : var2) {
                char[] var7;
                (var7 = var3[var6[0]][var6[1]].toCharArray())[var6[2]] = ' ';
                var3[var6[0]][var6[1]] = new String(var7);
            }

            String[][] var10 = var3;
            int var11 = var3.length;

            for (int var12 = 0; var12 < var11; var12++) {
                String[] var13 = var10[var12];

                for (int var14 = 0; var14 < var13.length; var14++) {
                    char[] var8 = var13[var14].toCharArray();

                    for (int var9 = 0; var9 < var8.length; var9++) {
                        if (var8[var9] == var1) {
                            var8[var9] = '!';
                        } else if (var8[var9] != ' ') {
                            var8[var9] = ㅤࣦࣵࣥ(var0, var8[var9]);
                        }
                    }

                    var13[var14] = new String(var8);
                }
            }

            return portBehind('!').apply(var3);
        };
    }

    private static UnaryOperator<String[][]> ㅤࣦࣵࣥ(char var0, int var1, int var2, int var3, char var4) {
        return var5 -> {
            for (int var6 = 0; var6 < var5.length; var6++) {
                for (int var7 = 0; var7 < var5[var6].length; var7++) {
                    int var8;
                    if ((var8 = var5[var6][var7].indexOf(var0)) >= 0) {
                        var3 = var6 + var3;
                        var2 = var7 + var2;
                        var1 = var8 + var1;
                        char[] var12;
                        if ((var12 = var5[var3][var2].toCharArray())[var1] != ' ') {
                            throw new IllegalStateException("cell next to '" + var0 + "' is not empty: '" + var12[var1] + "'");
                        }

                        var12[var1] = var4;
                        var5[var3][var2] = new String(var12);
                        return var5;
                    }
                }
            }

            throw new IllegalStateException("anchor '" + var0 + "' not found");
        };
    }

    public static MultiBlockFileReader.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(File var0) {
        return FileUtils.ㅤࣺ࣬ࣾ(var0, MultiBlockFileReader.ㅤࣩࣸࣻ.ㅤࣦࣵࣥ);
    }

    public static MultiBlockFileReader.ㅤࣩࣸࣻ load(InputStream var0) throws IOException {
        return FileUtils.ㅤࣦࣵࣥ(new GZIPInputStream(var0), MultiBlockFileReader.ㅤࣩࣸࣻ.ㅤࣦࣵࣥ);
    }

    public static void save(File var0, String[][] var1) {
        ㅤࣦࣵࣥ(var0, var1, ㅤ࣯ࣴ࣪, ㅤࣱࣳࣥ, ㅤࣥࣼࣷ);
    }

    public static void ㅤࣦࣵࣥ(File var0, String[][] var1, RelativeDirection var2, RelativeDirection var3, RelativeDirection var4) {
        ㅤࣦࣵࣥ(var2, var3, var4);
        FileUtils.ㅤࣺ࣬ࣾ(new MultiBlockFileReader.ㅤࣩࣸࣻ(1, var2, var3, var4, var1), var0, MultiBlockFileReader.ㅤࣩࣸࣻ.ㅤࣦࣵࣥ);
    }

    public static void ㅤࣦࣵࣥ(RelativeDirection var0, RelativeDirection var1, RelativeDirection var2) {
        if (var0.isSameAxis(var1) || var1.isSameAxis(var2) || var2.isSameAxis(var0)) {
            throw new IllegalArgumentException("charDir, stringDir and aisleDir must use different axes");
        }
    }

    public record ㅤࣩࣸࣻ(int version, RelativeDirection charDir, RelativeDirection stringDir, RelativeDirection aisleDir, String[][] pattern) {
        public static final StreamCodec<FriendlyByteBuf, MultiBlockFileReader.ㅤࣩࣸࣻ> ㅤࣦࣵࣥ = new StreamCodec<FriendlyByteBuf, MultiBlockFileReader.ㅤࣩࣸࣻ>() {
            private static final StreamCodec<FriendlyByteBuf, String> ㅤࣦࣵࣥ = new StreamCodec<FriendlyByteBuf, String>() {
                public void ㅤࣦࣵࣥ(FriendlyByteBuf var1, String var2) {
                    int var3 = var1.writerIndex();
                    var1.writeShort(0);
                    int var4;
                    if ((var4 = ByteBufUtil.writeUtf8(var1, var2)) > 65535) {
                        throw new IllegalArgumentException("a .mbs row needs more than 65535 UTF-8 bytes: " + var4);
                    }

                    var1.setShort(var3, var4);
                }

                public String ㅤࣦࣵࣥ(FriendlyByteBuf var1) {
                    int var2;
                    if ((var2 = var1.readUnsignedShort()) > var1.readableBytes()) {
                        throw new DecoderException("truncated .mbs row: " + var2 + " bytes claimed, " + var1.readableBytes() + " left");
                    }

                    String var3 = var1.toString(var1.readerIndex(), var2, StandardCharsets.UTF_8);
                    var1.skipBytes(var2);
                    return var3;
                }
            };

            public void ㅤࣦࣵࣥ(FriendlyByteBuf var1, MultiBlockFileReader.ㅤࣩࣸࣻ var2) {
                MultiBlockFileReader.ㅤࣦࣵࣥ(var2.charDir(), var2.stringDir(), var2.aisleDir());
                var1.writeVarInt(-1);
                var1.writeVarInt(1);
                var1.writeEnum(var2.charDir());
                var1.writeEnum(var2.stringDir());
                var1.writeEnum(var2.aisleDir());
                ㅤࣦࣵࣥ(var1, var2.pattern());
            }

            public MultiBlockFileReader.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(FriendlyByteBuf var1) {
                if (var1.readVarInt() != -1) {
                    throw new DecoderException("unsupported .mbs payload without version marker");
                }

                int var2;
                if ((var2 = var1.readVarInt()) != 1) {
                    throw new DecoderException("unsupported .mbs version: " + var2);
                }

                RelativeDirection var3 = ㅤࣦࣵࣥ(var1, "charDir");
                RelativeDirection var4 = ㅤࣦࣵࣥ(var1, "stringDir");
                RelativeDirection var5 = ㅤࣦࣵࣥ(var1, "aisleDir");
                MultiBlockFileReader.ㅤࣦࣵࣥ(var3, var4, var5);
                return new MultiBlockFileReader.ㅤࣩࣸࣻ(var2, var3, var4, var5, ㅤࣦࣵࣥ(var1, var1.readVarInt()));
            }

            private static String[][] ㅤࣦࣵࣥ(FriendlyByteBuf var0, int var1) {
                if (var1 < 0) {
                    throw new DecoderException("negative aisle count: " + var1);
                }

                String[][] var2 = new String[var1][];

                for (int var3 = 0; var3 < var1; var3++) {
                    int var4;
                    if ((var4 = var0.readVarInt()) < 0) {
                        throw new DecoderException("negative row count in aisle " + var3 + ": " + var4);
                    }

                    var2[var3] = new String[var4];

                    for (int var5 = 0; var5 < var4; var5++) {
                        var2[var3][var5] = (String)ㅤࣦࣵࣥ.decode(var0);
                    }
                }

                return var2;
            }

            private static void ㅤࣦࣵࣥ(FriendlyByteBuf var0, String[][] var1) {
                var0.writeVarInt(var1.length);

                for (String[] var4 : var1) {
                    var0.writeVarInt(var4.length);

                    for (String var7 : var4) {
                        ㅤࣦࣵࣥ.encode(var0, var7);
                    }
                }
            }

            private static RelativeDirection ㅤࣦࣵࣥ(FriendlyByteBuf var0, String var1) {
                int var3 = var0.readVarInt();
                RelativeDirection[] var2 = RelativeDirection.values();
                if (var3 >= 0 && var3 < var2.length) {
                    return var2[var3];
                } else {
                    throw new DecoderException("unknown .mbs " + var1 + " ordinal: " + var3);
                }
            }
        };

        public ㅤࣩࣸࣻ(int version, RelativeDirection charDir, RelativeDirection stringDir, RelativeDirection aisleDir, String[][] pattern) {
            this.version = version;
            this.charDir = charDir;
            this.stringDir = stringDir;
            this.aisleDir = aisleDir;
            this.pattern = pattern;
        }
    }
}
