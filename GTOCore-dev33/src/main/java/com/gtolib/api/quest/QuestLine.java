package com.gtolib.api.quest;

import com.gto.fastcollection.fastutil.O2OOpenCacheHashMap;
import com.gtolib.ㅤࣱࣺࣹ;
import it.unimi.dsi.fastutil.bytes.ByteArrayList;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectList;
import it.unimi.dsi.fastutil.objects.ObjectLists;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.zip.CRC32;
import net.minecraft.locale.Language;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.ApiStatus.Internal;

public final class QuestLine {
    private static final O2OOpenCacheHashMap<String, QuestLine> ㅤࣦࣵࣥ = new O2OOpenCacheHashMap();
    private static final byte ㅤࣺ࣬ࣾ = -1;
    private final String ㅤ࣮࣭ࣺ;
    private final ㅤࣱࣺࣹ[] ㅤࣦࣨࣻ;
    private String ㅤ࣯ࣴ࣪ = "";
    private byte @Nullable [] ㅤࣱࣳࣥ;
    @Nullable
    private Language ㅤࣥࣼࣷ;
    private Component ㅤࣹࣳࣷ = Component.empty();

    private QuestLine(String var1, ㅤࣱࣺࣹ[] var2) {
        this.ㅤ࣮࣭ࣺ = var1;
        this.ㅤࣦࣨࣻ = var2;
    }

    public static QuestLine ㅤࣦࣵࣥ(String var0, ㅤࣱࣺࣹ... var1) {
        return new QuestLine(var0, Arrays.copyOf(var1, var1.length, ㅤࣱࣺࣹ[].class));
    }

    @Internal
    public void ㅤࣦࣵࣥ(String var1, String var2, ObjectList<String> var3) {
        if (this.ㅤ࣮࣭ࣺ == null) {
            var3.add(var2 + "\uff1a\u6587\u672c\u4e3a\u7a7a");
        } else {
            if (ㅤ࣮࣭ࣺ(this.ㅤ࣮࣭ࣺ)) {
                var3.add(var2 + "\uff1a\u6587\u672c\u4e0d\u80fd\u5e26\u989c\u8272\u7b26\u53f7\uff0c\u8bf7\u7528 {} \u52a0 QuestStyle\uff1a" + this.ㅤ࣮࣭ࣺ);
            }

            this.ㅤࣱࣳࣥ = ㅤࣺ࣬ࣾ(this.ㅤ࣮࣭ࣺ);
            if (this.ㅤࣱࣳࣥ == null) {
                var3.add(var2 + "\uff1a{} \u4e0d\u6210\u5bf9\u6216\u5d4c\u5957\uff1a" + this.ㅤ࣮࣭ࣺ);
            } else if (this.ㅤࣱࣳࣥ.length != this.ㅤࣦࣨࣻ.length) {
                var3.add(
                    var2
                        + "\uff1a\u6587\u672c\u6709 "
                        + this.ㅤࣱࣳࣥ.length
                        + " \u4e2a\u5360\u4f4d\uff08{} \u7247\u6bb5\u6216 [item] \u7b49\uff09\uff0c\u4f46\u7ed9\u4e86 "
                        + this.ㅤࣦࣨࣻ.length
                        + " \u4e2a\u53c2\u6570\uff1a"
                        + this.ㅤ࣮࣭ࣺ
                );
            } else {
                for (int var4 = 0; var4 < this.ㅤࣦࣨࣻ.length; var4++) {
                    ㅤࣱࣺࣹ var5;
                    if ((var5 = this.ㅤࣦࣨࣻ[var4]) != null) {
                        if (this.ㅤࣱࣳࣥ[var4] == -1) {
                            if (!(var5 instanceof QuestStyle)) {
                                var3.add(
                                    var2
                                        + "\uff1a\u7b2c "
                                        + (var4 + 1)
                                        + " \u4e2a\u5360\u4f4d\u662f {} \u7247\u6bb5\uff0c\u9700\u8981\u6837\u5f0f\uff0c\u5b9e\u9645\u7ed9\u4e86 "
                                        + ㅤࣦࣵࣥ(var5)
                                        + "\uff1a"
                                        + this.ㅤ࣮࣭ࣺ
                                );
                            }
                        } else {
                            QuestRef.ㅤࣩࣸࣻ var6 = QuestRef.ㅤࣩࣸࣻ.VALUES[this.ㅤࣱࣳࣥ[var4]];
                            QuestRef var7;
                            if (!(var5 instanceof QuestRef) || (var7 = (QuestRef)var5).kind() != var6) {
                                var3.add(
                                    var2
                                        + "\uff1a\u7b2c "
                                        + (var4 + 1)
                                        + " \u4e2a\u5360\u4f4d\u662f "
                                        + var6.marker
                                        + "\uff0c\u9700\u8981 "
                                        + var6.factory
                                        + "\uff0c\u5b9e\u9645\u7ed9\u4e86 "
                                        + ㅤࣦࣵࣥ(var5)
                                        + "\uff1a"
                                        + this.ㅤ࣮࣭ࣺ
                                );
                            }
                        }
                    }
                }
            }

            ㅤࣱࣺࣹ[] var8 = this.ㅤࣦࣨࣻ;
            int var10 = this.ㅤࣦࣨࣻ.length;

            for (int var11 = 0; var11 < var10; var11++) {
                ㅤࣱࣺࣹ var12;
                if ((var12 = var8[var11]) == null) {
                    var3.add(var2 + "\uff1a\u53c2\u6570\u4e0d\u80fd\u4e3a\u7a7a");
                } else if (var12 instanceof QuestStyle) {
                    QuestStyle var13;
                    if ((var13 = (QuestStyle)var12).ㅤࣹࣳࣷ() != null && !var13.ㅤࣹࣳࣷ().startsWith("https://") && !var13.ㅤࣹࣳࣷ().startsWith("http://")) {
                        var3.add(var2 + "\uff1a\u7f51\u5740\u53ea\u5141\u8bb8 http/https\uff1a" + var13.ㅤࣹࣳࣷ());
                    }
                } else if (var12 instanceof QuestRef) {
                    QuestRef var14;
                    (var14 = (QuestRef)var12).ㅤࣦࣵࣥ(var2, var3);
                }
            }

            this.ㅤ࣯ࣴ࣪ = ㅤࣦࣵࣥ(var1, this.ㅤ࣮࣭ࣺ);
            QuestLine var9;
            if ((var9 = (QuestLine)ㅤࣦࣵࣥ.putIfAbsent(this.ㅤ࣯ࣴ࣪, this)) != null && !var9.ㅤ࣮࣭ࣺ.equals(this.ㅤ࣮࣭ࣺ)) {
                var3.add(var2 + "\uff1a\u8bed\u8a00\u952e\u54c8\u5e0c\u51b2\u7a81 " + this.ㅤ࣯ࣴ࣪ + "\uff1a\"" + var9.ㅤ࣮࣭ࣺ + "\" \u4e0e \"" + this.ㅤ࣮࣭ࣺ + "\"");
            }
        }
    }

    public static String ㅤࣦࣵࣥ(String var0, String var1) {
        return var0 + "." + ㅤࣦࣨࣻ(var1);
    }

    @Internal
    @Nullable
    public static QuestLine bound(String var0) {
        return (QuestLine)ㅤࣦࣵࣥ.get(var0);
    }

    static void ㅤࣦࣵࣥ() {
        ㅤࣦࣵࣥ.clear();
    }

    static O2OOpenCacheHashMap<String, QuestLine> ㅤࣺ࣬ࣾ() {
        return new O2OOpenCacheHashMap(ㅤࣦࣵࣥ);
    }

    static void ㅤࣦࣵࣥ(O2OOpenCacheHashMap<String, QuestLine> var0) {
        ㅤࣦࣵࣥ.clear();
        ㅤࣦࣵࣥ.putAll(var0);
    }

    @Internal
    public ㅤࣱࣺࣹ[] ㅤ࣮࣭ࣺ() {
        return (ㅤࣱࣺࣹ[])this.ㅤࣦࣨࣻ.clone();
    }

    @Internal
    public void ㅤࣦࣵࣥ(String var1, ObjectList<String> var2) {
        ㅤࣱࣺࣹ[] var3 = this.ㅤࣦࣨࣻ;
        int var4 = this.ㅤࣦࣨࣻ.length;

        for (int var5 = 0; var5 < var4; var5++) {
            ㅤࣱࣺࣹ var6;
            if ((var6 = var3[var5]) instanceof QuestStyle && (var6 = var6).ㅤࣥࣼࣷ() != null && var6.ㅤࣥࣼࣷ().ㅤࣲࣵࣴ() < 0) {
                var2.add(var1 + "\uff1a\u94fe\u63a5\u6307\u5411\u672a\u767b\u8bb0\u7684\u4efb\u52a1");
            }
        }
    }

    public void ㅤࣦࣵࣥ(Consumer<QuestRef> var1) {
        ㅤࣱࣺࣹ[] var2 = this.ㅤࣦࣨࣻ;
        int var3 = this.ㅤࣦࣨࣻ.length;

        for (int var4 = 0; var4 < var3; var4++) {
            ㅤࣱࣺࣹ var5;
            if ((var5 = var2[var4]) instanceof QuestRef) {
                QuestRef var6 = (QuestRef)var5;
                var1.accept(var6);
            }
        }
    }

    @Internal
    public void ㅤࣦࣵࣥ(BiConsumer<String, String> var1) {
        var1.accept(this.ㅤ࣯ࣴ࣪, this.ㅤ࣮࣭ࣺ);
    }

    public String ㅤࣦࣨࣻ() {
        return this.ㅤ࣯ࣴ࣪;
    }

    public String ㅤ࣯ࣴ࣪() {
        return this.ㅤ࣮࣭ࣺ;
    }

    public static ObjectList<Component> ㅤࣦࣵࣥ(ObjectList<QuestLine> var0) {
        if (var0.isEmpty()) {
            return ObjectLists.emptyList();
        }

        ObjectArrayList var1 = new ObjectArrayList(var0.size());

        for (int var2 = 0; var2 < var0.size(); var2++) {
            var1.add(((QuestLine)var0.get(var2)).ㅤࣱࣳࣥ());
        }

        return var1;
    }

    public Component ㅤࣱࣳࣥ() {
        Language var1;
        if ((var1 = Language.getInstance()) != this.ㅤࣥࣼࣷ) {
            this.ㅤࣹࣳࣷ = this.ㅤࣦࣵࣥ(ㅤࣱࣺࣹ::ㅤࣦࣵࣥ);
            this.ㅤࣥࣼࣷ = var1;
        }

        return this.ㅤࣹࣳࣷ;
    }

    public MutableComponent ㅤࣦࣵࣥ(Function<ㅤࣱࣺࣹ, Style> var1) {
        String var2;
        if (!(var2 = Language.getInstance().getOrDefault(this.ㅤ࣯ࣴ࣪, this.ㅤ࣮࣭ࣺ)).equals(this.ㅤ࣮࣭ࣺ)
            && !Arrays.equals(ㅤࣺ࣬ࣾ(var2), this.ㅤࣱࣳࣥ != null ? this.ㅤࣱࣳࣥ : ㅤࣺ࣬ࣾ(this.ㅤ࣮࣭ࣺ))) {
            var2 = this.ㅤ࣮࣭ࣺ;
        }

        MutableComponent var3 = Component.empty();
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;

        while (var6 < var2.length()) {
            char var7;
            if ((var7 = var2.charAt(var6)) == 123) {
                var7 = var2.indexOf(125, var6 + 1);
                if (var6 > var5) {
                    var3.append(Component.literal(var2.substring(var5, var6)));
                }

                var3.append(Component.literal(var2.substring(var6 + 1, var7)).setStyle((Style)var1.apply(this.ㅤࣦࣨࣻ[var4++])));
                var6 = var5 = var7 + 1;
            } else {
                QuestRef.ㅤࣩࣸࣻ var10;
                if ((var10 = var7 == 91 ? QuestRef.ㅤࣩࣸࣻ.ㅤࣦࣵࣥ(var2, var6) : null) != null) {
                    if (var6 > var5) {
                        var3.append(Component.literal(var2.substring(var5, var6)));
                    }

                    QuestRef var8 = (QuestRef)this.ㅤࣦࣨࣻ[var4++];
                    var3.append(var8.ㅤࣲ࣯ࣣ().setStyle((Style)var1.apply(var8)));
                    var6 = var5 = var6 + var10.marker.length();
                } else {
                    var6++;
                }
            }
        }

        if (var5 < var2.length()) {
            var3.append(Component.literal(var2.substring(var5)));
        }

        return var3;
    }

    private static byte @Nullable [] ㅤࣺ࣬ࣾ(String var0) {
        ByteArrayList var1 = new ByteArrayList();
        int var2 = 0;

        while (var2 < var0.length()) {
            char var3;
            if ((var3 = var0.charAt(var2)) == 123) {
                if ((var3 = var0.indexOf(125, var2 + 1)) < 0) {
                    return null;
                }

                if ((var2 = var0.indexOf(123, var2 + 1)) >= 0 && var2 < var3) {
                    return null;
                }

                var1.add((byte)-1);
                var2 = var3 + 1;
            } else {
                if (var3 == 125) {
                    return null;
                }

                QuestRef.ㅤࣩࣸࣻ var6;
                if ((var6 = var3 == 91 ? QuestRef.ㅤࣩࣸࣻ.ㅤࣦࣵࣥ(var0, var2) : null) != null) {
                    var1.add((byte)var6.ordinal());
                    var2 += var6.marker.length();
                } else {
                    var2++;
                }
            }
        }

        return var1.toByteArray();
    }

    private static String ㅤࣦࣵࣥ(ㅤࣱࣺࣹ var0) {
        QuestRef var1;
        return var0 instanceof QuestRef ? (var1 = (QuestRef)var0).ㅤ࣭ࣤࣳ() : "\u6837\u5f0f";
    }

    private static boolean ㅤ࣮࣭ࣺ(String var0) {
        for (int var1 = 0; var1 < var0.length() - 1; var1++) {
            char var2;
            if (((var2 = var0.charAt(var1)) == '&' || var2 == 167) && "0123456789abcdefklmnorABCDEFKLMNOR#".indexOf(var0.charAt(var1 + 1)) >= 0) {
                return true;
            }
        }

        return false;
    }

    private static String ㅤࣦࣨࣻ(String var0) {
        CRC32 var1;
        (var1 = new CRC32()).update(var0.getBytes(StandardCharsets.UTF_8));
        return String.format("%08x", var1.getValue());
    }
}
