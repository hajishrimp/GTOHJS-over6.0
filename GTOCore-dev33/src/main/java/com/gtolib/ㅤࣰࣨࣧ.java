package com.gtolib;

import com.gtocore.common.quest.hot.QuestHot;
import com.gtocore.common.quest.hot.QuestEdits.TextEntry;
import com.gtolib.api.quest.Quest;
import com.gtolib.api.quest.QuestLine;
import com.gtolib.api.quest.QuestLive;
import com.gtolib.api.quest.QuestRef;
import com.gtolib.api.quest.QuestStyle;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.function.UnaryOperator;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.Nullable;

@OnlyIn(Dist.CLIENT)
final class ㅤࣰࣨࣧ {
    static final byte ㅤࣦࣵࣥ = 0;
    static final byte ㅤࣺ࣬ࣾ = 1;
    static final byte ㅤ࣮࣭ࣺ = 2;
    static final int ㅤࣦࣨࣻ = 1;
    static final int ㅤ࣯ࣴ࣪ = 2;
    static final int ㅤࣱࣳࣥ = 4;
    static final int ㅤࣥࣼࣷ = 8;
    static final String[] ㅤࣰࣥࣳ = new String[]{"bold", "italic", "underline", "strike"};
    static final String[] ㅤ࣭ࣩࣶ = new String[]{"BOLD", "ITALIC", "UNDERLINE", "STRIKE"};
    static final ㅤࣰࣨࣧ.ㅤ࣮ࣤ࣪ ㅤࣹࣳࣷ = new ㅤࣰࣨࣧ.ㅤ࣮ࣤ࣪(null, null, 0, null, null);
    final ObjectArrayList<ㅤࣰࣨࣧ.ㅤ࣯ࣩࣥ> ㅤࣲ࣯ࣣ = new ObjectArrayList();
    final LinkedHashSet<String> ㅤࣲࣦࣻ = new LinkedHashSet<>();
    boolean ㅤ࣭ࣤࣳ = true;

    ㅤࣰࣨࣧ ㅤࣦࣵࣥ() {
        ㅤࣰࣨࣧ var1 = new ㅤࣰࣨࣧ();
        ObjectListIterator var2 = this.ㅤࣲ࣯ࣣ.iterator();

        while (var2.hasNext()) {
            ㅤࣰࣨࣧ.ㅤ࣯ࣩࣥ var3 = (ㅤࣰࣨࣧ.ㅤ࣯ࣩࣥ)var2.next();
            var1.ㅤࣲ࣯ࣣ.add(var3.ㅤࣺ࣬ࣾ());
        }

        var1.ㅤࣲࣦࣻ.addAll(this.ㅤࣲࣦࣻ);
        var1.ㅤ࣭ࣤࣳ = this.ㅤ࣭ࣤࣳ;
        return var1;
    }

    static ㅤࣰࣨࣧ ㅤࣦࣵࣥ(Quest var0, String var1) {
        ㅤࣰࣨࣧ var2 = new ㅤࣰࣨࣧ();
        List var3 = QuestHot.text(var0, var1);
        List var9;
        boolean var10 = (var9 = QuestHot.liveText(var0, var1)).size() == var3.size();

        for (int var4 = 0; var4 < var3.size(); var4++) {
            TextEntry var5 = (TextEntry)var3.get(var4);
            Object var6 = var10 ? var9.get(var4) : null;
            switch (var5.kind()) {
                case "line":
                    QuestLine var15;
                    QuestLine var12 = var6 instanceof QuestLine ? (var15 = (QuestLine)var6) : null;
                    List var16 = var5.args() == null ? List.of() : var5.args();
                    ㅤࣱࣺࣹ[] var10000 = var12 != null && Objects.equals(var12.ㅤ࣯ࣴ࣪(), var5.text()) ? var12.ㅤ࣮࣭ࣺ() : null;
                    ㅤࣱࣺࣹ[] var13 = var10000;
                    if (var10000 != null && var13.length != var16.size()) {
                        var13 = null;
                    }

                    var2.ㅤࣲ࣯ࣣ.add(var2.ㅤࣦࣵࣥ(var5.text() == null ? "" : var5.text(), var16, var13));
                    break;
                case "blank":
                    var2.ㅤࣲ࣯ࣣ.add(ㅤࣰࣨࣧ.ㅤ࣯ࣩࣥ.ㅤࣦࣵࣥ());
                    break;
                case "page":
                    var2.ㅤࣲ࣯ࣣ.add(new ㅤࣰࣨࣧ.ㅤ࣯ࣩࣥ((byte)1, new ObjectArrayList(), null, null));
                    break;
                default:
                    ㅤࣹࣽࣾ.ㅤࣩࣶࣤ var11;
                    ㅤࣹࣽࣾ.ㅤࣩࣶࣤ var14;
                    if ((var11 = var6 instanceof ㅤࣹࣽࣾ.ㅤࣩࣶࣤ ? (var14 = (ㅤࣹࣽࣾ.ㅤࣩࣶࣤ)var6) : null) == null) {
                        var2.ㅤ࣭ࣤࣳ = false;
                    }

                    var2.ㅤࣲ࣯ࣣ.add(new ㅤࣰࣨࣧ.ㅤ࣯ࣩࣥ((byte)2, new ObjectArrayList(), var5.raw(), var11));
            }
        }

        if (var2.ㅤࣲ࣯ࣣ.isEmpty()) {
            var2.ㅤࣲ࣯ࣣ.add(ㅤࣰࣨࣧ.ㅤ࣯ࣩࣥ.ㅤࣦࣵࣥ());
        }

        return var2;
    }

    private ㅤࣰࣨࣧ.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ(String var1, List<String> var2, ㅤࣱࣺࣹ @Nullable [] var3) {
        ㅤࣰࣨࣧ.ㅤ࣯ࣩࣥ var4 = ㅤࣰࣨࣧ.ㅤ࣯ࣩࣥ.ㅤࣦࣵࣥ();
        StringBuilder var5 = new StringBuilder();
        int var6 = 0;
        int var7 = 0;

        while (var7 < var1.length()) {
            char var8;
            if ((var8 = var1.charAt(var7)) == '{') {
                int var13;
                if ((var13 = var1.indexOf(125, var7 + 1)) < 0) {
                    break;
                }

                ㅤࣦࣵࣥ(var4, var5);
                String var12 = var6 < var2.size() ? (String)var2.get(var6) : "";
                ㅤࣱࣺࣹ var16;
                QuestStyle var17;
                var16 = var3 != null && (var16 = var3[var6]) instanceof QuestStyle ? (var17 = var16) : null;
                var4.ㅤࣺ࣬ࣾ.add(ㅤࣰࣨࣧ.ㅤࣩࣶࣤ.ㅤࣦࣵࣥ(var1.substring(var7 + 1, var13), this.ㅤࣦࣵࣥ(var12, var16)));
                var6++;
                var7 = var13 + 1;
            } else {
                String var9;
                if ((var9 = var8 == '[' ? ㅤࣦࣵࣥ(var1, var7) : null) != null) {
                    ㅤࣦࣵࣥ(var4, var5);
                    String var11 = var6 < var2.size() ? (String)var2.get(var6) : "";
                    ㅤࣱࣺࣹ var10;
                    QuestRef var14;
                    QuestRef var10000 = var3 != null && (var10 = var3[var6]) instanceof QuestRef ? (var14 = var10) : null;
                    var10 = var10000;
                    if (var10000 == null) {
                        this.ㅤ࣭ࣤࣳ = false;
                    }

                    var4.ㅤࣺ࣬ࣾ.add(new ㅤࣰࣨࣧ.ㅤࣩࣶࣤ("", null, var10, var11));
                    var6++;
                    var7 += var9.length() + 2;
                } else {
                    var5.append(var8);
                    var7++;
                }
            }
        }

        ㅤࣦࣵࣥ(var4, var5);
        var4.ㅤ࣯ࣴ࣪();
        return var4;
    }

    private static void ㅤࣦࣵࣥ(ㅤࣰࣨࣧ.ㅤ࣯ࣩࣥ var0, StringBuilder var1) {
        if (!var1.isEmpty()) {
            var0.ㅤࣺ࣬ࣾ.add(ㅤࣰࣨࣧ.ㅤࣩࣶࣤ.ㅤࣦࣵࣥ(var1.toString(), null));
            var1.setLength(0);
        }
    }

    @Nullable
    private static String ㅤࣦࣵࣥ(String var0, int var1) {
        for (String var3 : QuestHot.MARKERS) {
            if (var0.startsWith("[" + var3 + "]", var1)) {
                return var3;
            }
        }

        return null;
    }

    private ㅤࣰࣨࣧ.ㅤ࣮ࣤ࣪ ㅤࣦࣵࣥ(String var1, @Nullable QuestStyle var2) {
        String var3 = var1.strip();
        int var4 = 0;
        int var5 = 1;

        while (var5) {
            var5 = 0;

            for (int var6 = 0; var6 < ㅤࣰࣥࣳ.length; var6++) {
                String var7 = "." + ㅤࣰࣥࣳ[var6] + "()";
                if (var3.endsWith(var7)) {
                    var3 = var3.substring(0, var3.length() - var7.length()).strip();
                    var4 |= 1 << var6;
                    var5 = 1;
                }
            }
        }

        String var10 = var3.startsWith("QuestStyle.") ? var3.substring(11) : var3;

        for (int var11 = 0; var11 < ㅤ࣭ࣩࣶ.length; var11++) {
            if (var10.equals(ㅤ࣭ࣩࣶ[var11])) {
                return new ㅤࣰࣨࣧ.ㅤ࣮ࣤ࣪(null, null, var4 | 1 << var11, null, null);
            }
        }

        QuestStyle var12;
        if (var10.matches("[A-Z_][A-Z0-9_]*") && (var12 = ㅤࣦࣵࣥ(var10)) != null) {
            return new ㅤࣰࣨࣧ.ㅤ࣮ࣤ࣪(var3, var12, var4, null, null);
        }

        if (var10.startsWith("link(") && var2 != null && var2.ㅤࣥࣼࣷ() != null) {
            return new ㅤࣰࣨࣧ.ㅤ࣮ࣤ࣪(var3, QuestStyle.ㅤࣦࣵࣥ(var2.ㅤࣥࣼࣷ()), var4, null, null);
        }

        if (var10.startsWith("url(\"") && var10.endsWith("\")")) {
            String var14 = var10.substring(5, var10.length() - 2).replace("\\\"", "\"").replace("\\\\", "\\");
            return new ㅤࣰࣨࣧ.ㅤ࣮ࣤ࣪(var3, QuestStyle.ㅤࣦࣵࣥ(var14), var4, null, null);
        }

        if (var10.startsWith("rgb(") && var10.endsWith(")")) {
            try {
                String var13;
                var5 = !(var13 = var10.substring(4, var10.length() - 1).strip().replace("_", "")).startsWith("0x") && !var13.startsWith("0X")
                    ? Integer.parseInt(var13)
                    : Integer.parseUnsignedInt(var13.substring(2), 16);
                return new ㅤࣰࣨࣧ.ㅤ࣮ࣤ࣪(var3, QuestStyle.ㅤࣺ࣬ࣾ(var5), var4, null, null);
            } catch (NumberFormatException var8) {
            }
        }

        if (var2 == null) {
            this.ㅤ࣭ࣤࣳ = false;
        }

        return new ㅤࣰࣨࣧ.ㅤ࣮ࣤ࣪(null, null, 0, var1.strip(), var2);
    }

    @Nullable
    static QuestStyle ㅤࣦࣵࣥ(String var0) {
        try {
            Field var2;
            Object var3;
            if (Modifier.isStatic((var2 = QuestStyle.class.getField(var0)).getModifiers()) && (var3 = var2.get(null)) instanceof QuestStyle) {
                QuestStyle var4;
                return var4 = (QuestStyle)var3;
            }
        } catch (ReflectiveOperationException var1) {
        }

        return null;
    }

    ㅤࣰࣨࣧ.ㅤࣩࣸࣻ ㅤࣺ࣬ࣾ(Quest var1, String var2) {
        ObjectArrayList var15 = new ObjectArrayList();
        ObjectArrayList var3 = new ObjectArrayList();
        LinkedHashSet var4 = new LinkedHashSet<>(this.ㅤࣲࣦࣻ);
        boolean var5 = this.ㅤ࣭ࣤࣳ;
        int var6 = this.ㅤࣲ࣯ࣣ.size();
        if (var2.equals("desc")) {
            while (var6 > 0 && ((ㅤࣰࣨࣧ.ㅤ࣯ࣩࣥ)this.ㅤࣲ࣯ࣣ.get(var6 - 1)).ㅤࣦࣨࣻ() && ((ㅤࣰࣨࣧ.ㅤ࣯ࣩࣥ)this.ㅤࣲ࣯ࣣ.get(var6 - 1)).ㅤ࣮࣭ࣺ() == 0) {
                var6--;
            }
        }

        for (int var7 = 0; var7 < var6; var7++) {
            ㅤࣰࣨࣧ.ㅤ࣯ࣩࣥ var8;
            StringBuilder var9;
            ObjectArrayList var10;
            ObjectArrayList var11;
            ObjectListIterator var16;
            switch ((var8 = (ㅤࣰࣨࣧ.ㅤ࣯ࣩࣥ)this.ㅤࣲ࣯ࣣ.get(var7)).ㅤࣦࣵࣥ) {
                case 1:
                    var15.add(TextEntry.page());
                    var3.add(QuestLive.ㅤࣦࣵࣥ);
                    continue;
                case 2:
                    var15.add(TextEntry.raw(var8.ㅤ࣮࣭ࣺ));
                    if (var8.ㅤࣦࣨࣻ == null) {
                        var5 = false;
                    }

                    var3.add(var8.ㅤࣦࣨࣻ);
                    continue;
                default:
                    if (var8.ㅤ࣮࣭ࣺ() == 0) {
                        if (var2.equals("desc")) {
                            var15.add(TextEntry.blank());
                            var3.add(ㅤࣹࣽࣾ.ㅤࣩࣸࣻ.ㅤࣦࣵࣥ);
                        }
                        continue;
                    }

                    var9 = new StringBuilder();
                    var10 = new ObjectArrayList();
                    var11 = new ObjectArrayList();
                    var16 = var8.ㅤࣺ࣬ࣾ.iterator();
            }

            while (var16.hasNext()) {
                ㅤࣰࣨࣧ.ㅤࣩࣶࣤ var12;
                if ((var12 = (ㅤࣰࣨࣧ.ㅤࣩࣶࣤ)var16.next()).ㅤࣺ࣬ࣾ()) {
                    var9.append('[').append(ㅤ࣮࣭ࣺ(var12.refExpr)).append(']');
                    var10.add(var12.refExpr);
                    if (var12.ref == null) {
                        var5 = false;
                    }

                    var11.add(var12.ref);
                } else if (var12.style == null) {
                    var9.append(ㅤࣺ࣬ࣾ(var12.text));
                } else {
                    String var13 = var12.style.ㅤࣦࣵࣥ();
                    QuestStyle var14;
                    if ((var14 = var12.style.ㅤࣺ࣬ࣾ()) == null) {
                        var5 = false;
                    }

                    var9.append('{').append(ㅤࣺ࣬ࣾ(var12.text)).append('}');
                    var10.add(var13);
                    var11.add(var14);
                }
            }

            var15.add(TextEntry.line(var9.toString(), var10));
            var3.add(var5 ? QuestLine.ㅤࣦࣵࣥ(var9.toString(), (ㅤࣱࣺࣹ[])var11.toArray(new ㅤࣱࣺࣹ[0])) : null);
        }

        return new ㅤࣰࣨࣧ.ㅤࣩࣸࣻ(var15, var5 ? var3 : null, List.copyOf(var4));
    }

    private static String ㅤ࣮࣭ࣺ(@Nullable String var0) {
        if (var0 == null) {
            return "item";
        }

        int var1;
        if ((var0 = (var1 = (var0 = var0.strip()).indexOf(40)) < 0 ? var0 : var0.substring(0, var1)).startsWith("QuestStyle.")) {
            var0 = var0.substring(11);
        }

        return QuestHot.MARKERS.contains(var0) ? var0 : "item";
    }

    static String ㅤࣺ࣬ࣾ(String var0) {
        var0 = var0.replace('{', '\uff5b').replace('}', '\uff5d');

        for (String var2 : QuestHot.MARKERS) {
            var0 = var0.replace("[" + var2 + "]", "\uff3b" + var2 + "]");
        }

        return var0;
    }

    record ㅤ࣮ࣤ࣪(@Nullable String base, @Nullable QuestStyle baseLive, int mods, @Nullable String opaque, @Nullable QuestStyle opaqueLive) {
        ㅤ࣮ࣤ࣪(String base, QuestStyle baseLive, int mods, String opaque, QuestStyle opaqueLive) {
            this.base = base;
            this.baseLive = baseLive;
            this.mods = mods;
            this.opaque = opaque;
            this.opaqueLive = opaqueLive;
        }

        static ㅤࣰࣨࣧ.ㅤ࣮ࣤ࣪ ㅤࣦࣵࣥ(String var0, QuestStyle var1) {
            return new ㅤࣰࣨࣧ.ㅤ࣮ࣤ࣪(var0, var1, 0, null, null);
        }

        @Nullable
        String ㅤࣦࣵࣥ() {
            StringBuilder var1 = new StringBuilder();
            int var2 = this.mods;
            if (this.opaque != null) {
                var1.append(this.opaque);
            } else if (this.base != null) {
                var1.append(this.base);
            } else {
                for (int var3 = 0; var3 < ㅤࣰࣨࣧ.ㅤ࣭ࣩࣶ.length; var3++) {
                    if ((var2 & 1 << var3) != 0) {
                        var1.append(ㅤࣰࣨࣧ.ㅤ࣭ࣩࣶ[var3]);
                        var2 &= ~(1 << var3);
                        break;
                    }
                }

                if (var1.isEmpty()) {
                    return null;
                }
            }

            for (int var4 = 0; var4 < ㅤࣰࣨࣧ.ㅤࣰࣥࣳ.length; var4++) {
                if ((var2 & 1 << var4) != 0) {
                    var1.append('.').append(ㅤࣰࣨࣧ.ㅤࣰࣥࣳ[var4]).append("()");
                }
            }

            return var1.toString();
        }

        @Nullable
        QuestStyle ㅤࣺ࣬ࣾ() {
            int var2 = this.mods;
            QuestStyle var1;
            if (this.opaque != null) {
                var1 = this.opaqueLive;
            } else if (this.base != null) {
                var1 = this.baseLive;
            } else {
                var1 = null;

                for (int var3 = 0; var3 < ㅤࣰࣨࣧ.ㅤ࣭ࣩࣶ.length; var3++) {
                    if ((var2 & 1 << var3) != 0) {
                        var1 = ㅤࣰࣨࣧ.ㅤࣦࣵࣥ(ㅤࣰࣨࣧ.ㅤ࣭ࣩࣶ[var3]);
                        var2 &= ~(1 << var3);
                        break;
                    }
                }
            }

            if (var1 == null) {
                return null;
            }

            if ((var2 & 1) != 0) {
                var1 = var1.ㅤࣺ࣬ࣾ();
            }

            if ((var2 & 2) != 0) {
                var1 = var1.ㅤ࣮࣭ࣺ();
            }

            if ((var2 & 4) != 0) {
                var1 = var1.ㅤࣦࣨࣻ();
            }

            if ((var2 & 8) != 0) {
                var1 = var1.ㅤ࣯ࣴ࣪();
            }

            return var1;
        }

        boolean ㅤ࣮࣭ࣺ() {
            return this.opaque == null && this.base == null && this.mods == 0;
        }

        ㅤࣰࣨࣧ.ㅤ࣮ࣤ࣪ ㅤࣺ࣬ࣾ(@Nullable String var1, @Nullable QuestStyle var2) {
            return new ㅤࣰࣨࣧ.ㅤ࣮ࣤ࣪(var1, var2, this.mods, null, null);
        }

        ㅤࣰࣨࣧ.ㅤ࣮ࣤ࣪ ㅤࣦࣵࣥ(int var1) {
            return new ㅤࣰࣨࣧ.ㅤ࣮ࣤ࣪(this.base, this.baseLive, var1, this.opaque, this.opaqueLive);
        }

        boolean ㅤࣦࣨࣻ() {
            QuestStyle var1;
            return (var1 = this.ㅤࣺ࣬ࣾ()) != null && var1.ㅤࣲ࣯ࣣ();
        }

        @Override
        public boolean equals(Object var1) {
            return var1 instanceof ㅤࣰࣨࣧ.ㅤ࣮ࣤ࣪ var2 && Objects.equals(this.ㅤࣦࣵࣥ(), var2.ㅤࣦࣵࣥ());
        }

        @Override
        public int hashCode() {
            return Objects.hashCode(this.ㅤࣦࣵࣥ());
        }
    }

    record ㅤࣩࣶࣤ(String text, @Nullable ㅤࣰࣨࣧ.ㅤ࣮ࣤ࣪ style, @Nullable QuestRef ref, @Nullable String refExpr) {
        ㅤࣩࣶࣤ(String text, ㅤࣰࣨࣧ.ㅤ࣮ࣤ࣪ style, QuestRef ref, String refExpr) {
            this.text = text;
            this.style = style;
            this.ref = ref;
            this.refExpr = refExpr;
        }

        static ㅤࣰࣨࣧ.ㅤࣩࣶࣤ ㅤࣦࣵࣥ(String var0, @Nullable ㅤࣰࣨࣧ.ㅤ࣮ࣤ࣪ var1) {
            return new ㅤࣰࣨࣧ.ㅤࣩࣶࣤ(var0, var1 != null && !var1.ㅤ࣮࣭ࣺ() ? var1 : null, null, null);
        }

        int ㅤࣦࣵࣥ() {
            return this.ref == null && this.refExpr == null ? this.text.length() : 1;
        }

        boolean ㅤࣺ࣬ࣾ() {
            return this.ref != null || this.refExpr != null;
        }
    }

    static final class ㅤ࣯ࣩࣥ {
        final byte ㅤࣦࣵࣥ;
        final ObjectArrayList<ㅤࣰࣨࣧ.ㅤࣩࣶࣤ> ㅤࣺ࣬ࣾ;
        @Nullable
        final String ㅤ࣮࣭ࣺ;
        @Nullable
        final Object ㅤࣦࣨࣻ;

        ㅤ࣯ࣩࣥ(byte var1, ObjectArrayList<ㅤࣰࣨࣧ.ㅤࣩࣶࣤ> var2, @Nullable String var3, @Nullable Object var4) {
            this.ㅤࣦࣵࣥ = var1;
            this.ㅤࣺ࣬ࣾ = var2;
            this.ㅤ࣮࣭ࣺ = var3;
            this.ㅤࣦࣨࣻ = var4;
        }

        static ㅤࣰࣨࣧ.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ() {
            return new ㅤࣰࣨࣧ.ㅤ࣯ࣩࣥ((byte)0, new ObjectArrayList(), null, null);
        }

        ㅤࣰࣨࣧ.ㅤ࣯ࣩࣥ ㅤࣺ࣬ࣾ() {
            return new ㅤࣰࣨࣧ.ㅤ࣯ࣩࣥ(this.ㅤࣦࣵࣥ, new ObjectArrayList(this.ㅤࣺ࣬ࣾ), this.ㅤ࣮࣭ࣺ, this.ㅤࣦࣨࣻ);
        }

        int ㅤ࣮࣭ࣺ() {
            if (this.ㅤࣦࣵࣥ != 0) {
                return 0;
            }

            int var1 = 0;
            ObjectListIterator var2 = this.ㅤࣺ࣬ࣾ.iterator();

            while (var2.hasNext()) {
                ㅤࣰࣨࣧ.ㅤࣩࣶࣤ var3 = (ㅤࣰࣨࣧ.ㅤࣩࣶࣤ)var2.next();
                var1 += var3.ㅤࣦࣵࣥ();
            }

            return var1;
        }

        boolean ㅤࣦࣨࣻ() {
            return this.ㅤࣦࣵࣥ == 0;
        }

        void ㅤࣦࣵࣥ(int var1, ㅤࣰࣨࣧ.ㅤࣩࣶࣤ var2) {
            var1 = this.ㅤ࣮࣭ࣺ(var1);
            this.ㅤࣺ࣬ࣾ.add(var1, var2);
            this.ㅤ࣯ࣴ࣪();
        }

        void ㅤࣦࣵࣥ(int var1, int var2) {
            if (var1 < var2) {
                var1 = this.ㅤ࣮࣭ࣺ(var1);
                var2 = this.ㅤ࣮࣭ࣺ(var2);
                this.ㅤࣺ࣬ࣾ.removeElements(var1, var2);
                this.ㅤ࣯ࣴ࣪();
            }
        }

        ㅤࣰࣨࣧ.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ(int var1) {
            var1 = this.ㅤ࣮࣭ࣺ(var1);
            ObjectArrayList var2 = new ObjectArrayList(this.ㅤࣺ࣬ࣾ.subList(var1, this.ㅤࣺ࣬ࣾ.size()));
            this.ㅤࣺ࣬ࣾ.removeElements(var1, this.ㅤࣺ࣬ࣾ.size());
            this.ㅤ࣯ࣴ࣪();
            ㅤࣰࣨࣧ.ㅤ࣯ࣩࣥ var4;
            (var4 = new ㅤࣰࣨࣧ.ㅤ࣯ࣩࣥ((byte)0, var2, null, null)).ㅤ࣯ࣴ࣪();
            return var4;
        }

        void ㅤࣦࣵࣥ(ㅤࣰࣨࣧ.ㅤ࣯ࣩࣥ var1) {
            this.ㅤࣺ࣬ࣾ.addAll(var1.ㅤࣺ࣬ࣾ);
            this.ㅤ࣯ࣴ࣪();
        }

        void ㅤࣦࣵࣥ(int var1, int var2, UnaryOperator<ㅤࣰࣨࣧ.ㅤ࣮ࣤ࣪> var3) {
            if (var1 < var2) {
                var1 = this.ㅤ࣮࣭ࣺ(var1);

                for (int var7 = this.ㅤ࣮࣭ࣺ(var2); var1 < var7; var1++) {
                    ㅤࣰࣨࣧ.ㅤࣩࣶࣤ var4;
                    if (!(var4 = (ㅤࣰࣨࣧ.ㅤࣩࣶࣤ)this.ㅤࣺ࣬ࣾ.get(var1)).ㅤࣺ࣬ࣾ()) {
                        ㅤࣰࣨࣧ.ㅤ࣮ࣤ࣪ var5 = var3.apply(var4.style == null ? ㅤࣰࣨࣧ.ㅤࣹࣳࣷ : var4.style);
                        this.ㅤࣺ࣬ࣾ.set(var1, ㅤࣰࣨࣧ.ㅤࣩࣶࣤ.ㅤࣦࣵࣥ(var4.text, var5));
                    }
                }

                this.ㅤ࣯ࣴ࣪();
            }
        }

        @Nullable
        ㅤࣰࣨࣧ.ㅤ࣮ࣤ࣪ ㅤࣺ࣬ࣾ(int var1) {
            int var2 = 0;
            ㅤࣰࣨࣧ.ㅤ࣮ࣤ࣪ var3 = null;
            ObjectListIterator var4 = this.ㅤࣺ࣬ࣾ.iterator();

            while (var4.hasNext()) {
                ㅤࣰࣨࣧ.ㅤࣩࣶࣤ var5;
                int var6 = (var5 = (ㅤࣰࣨࣧ.ㅤࣩࣶࣤ)var4.next()).ㅤࣦࣵࣥ();
                if (!var5.ㅤࣺ࣬ࣾ() && var2 < var1) {
                    var3 = var5.style;
                }

                if (var2 + var6 >= var1 && var2 < var1) {
                    if (var5.ㅤࣺ࣬ࣾ()) {
                        return var3;
                    }

                    return var5.style;
                }

                var2 += var6;
            }

            return var1 == 0 && !this.ㅤࣺ࣬ࣾ.isEmpty() && !((ㅤࣰࣨࣧ.ㅤࣩࣶࣤ)this.ㅤࣺ࣬ࣾ.get(0)).ㅤࣺ࣬ࣾ() ? ((ㅤࣰࣨࣧ.ㅤࣩࣶࣤ)this.ㅤࣺ࣬ࣾ.get(0)).style : var3;
        }

        List<ㅤࣰࣨࣧ.ㅤ࣮ࣤ࣪> ㅤࣺ࣬ࣾ(int var1, int var2) {
            ObjectArrayList var3 = new ObjectArrayList();
            int var4 = 0;
            ObjectListIterator var5 = this.ㅤࣺ࣬ࣾ.iterator();

            while (var5.hasNext()) {
                ㅤࣰࣨࣧ.ㅤࣩࣶࣤ var6;
                int var7 = (var6 = (ㅤࣰࣨࣧ.ㅤࣩࣶࣤ)var5.next()).ㅤࣦࣵࣥ();
                if (!var6.ㅤࣺ࣬ࣾ() && var4 < var2 && var4 + var7 > var1) {
                    var3.add(var6.style == null ? ㅤࣰࣨࣧ.ㅤࣹࣳࣷ : var6.style);
                }

                var4 += var7;
            }

            return var3;
        }

        String ㅤ࣮࣭ࣺ(int var1, int var2) {
            StringBuilder var3 = new StringBuilder();
            int var4 = 0;
            ObjectListIterator var5 = this.ㅤࣺ࣬ࣾ.iterator();

            while (var5.hasNext()) {
                ㅤࣰࣨࣧ.ㅤࣩࣶࣤ var6;
                int var7 = (var6 = (ㅤࣰࣨࣧ.ㅤࣩࣶࣤ)var5.next()).ㅤࣦࣵࣥ();
                int var8 = Math.max(var1, var4);
                int var9 = Math.min(var2, var4 + var7);
                if (var8 < var9) {
                    if (var6.ㅤࣺ࣬ࣾ()) {
                        var3.append(var6.ref != null ? var6.ref.ㅤࣲ࣯ࣣ().getString() : "[\u7269\u54c1]");
                    } else {
                        var3.append(var6.text, var8 - var4, var9 - var4);
                    }
                }

                var4 += var7;
            }

            return var3.toString();
        }

        private int ㅤ࣮࣭ࣺ(int var1) {
            int var2 = 0;

            for (int var3 = 0; var3 < this.ㅤࣺ࣬ࣾ.size(); var3++) {
                ㅤࣰࣨࣧ.ㅤࣩࣶࣤ var4;
                int var5 = (var4 = (ㅤࣰࣨࣧ.ㅤࣩࣶࣤ)this.ㅤࣺ࣬ࣾ.get(var3)).ㅤࣦࣵࣥ();
                if (var1 <= var2) {
                    return var3;
                }

                if (var1 < var2 + var5) {
                    if (var4.ㅤࣺ࣬ࣾ()) {
                        return var3 + 1;
                    }

                    var1 -= var2;
                    this.ㅤࣺ࣬ࣾ.set(var3, new ㅤࣰࣨࣧ.ㅤࣩࣶࣤ(var4.text.substring(0, var1), var4.style, null, null));
                    this.ㅤࣺ࣬ࣾ.add(var3 + 1, new ㅤࣰࣨࣧ.ㅤࣩࣶࣤ(var4.text.substring(var1), var4.style, null, null));
                    return var3 + 1;
                }

                var2 += var5;
            }

            return this.ㅤࣺ࣬ࣾ.size();
        }

        void ㅤ࣯ࣴ࣪() {
            for (int var1 = 0; var1 < this.ㅤࣺ࣬ࣾ.size(); var1++) {
                ㅤࣰࣨࣧ.ㅤࣩࣶࣤ var2;
                if (!(var2 = (ㅤࣰࣨࣧ.ㅤࣩࣶࣤ)this.ㅤࣺ࣬ࣾ.get(var1)).ㅤࣺ࣬ࣾ() && var2.text.isEmpty()) {
                    this.ㅤࣺ࣬ࣾ.remove(var1--);
                } else {
                    ㅤࣰࣨࣧ.ㅤࣩࣶࣤ var3;
                    if (var1 > 0 && !(var3 = (ㅤࣰࣨࣧ.ㅤࣩࣶࣤ)this.ㅤࣺ࣬ࣾ.get(var1 - 1)).ㅤࣺ࣬ࣾ() && !var2.ㅤࣺ࣬ࣾ() && Objects.equals(var3.style, var2.style)) {
                        this.ㅤࣺ࣬ࣾ.set(var1 - 1, new ㅤࣰࣨࣧ.ㅤࣩࣶࣤ(var3.text + var2.text, var3.style, null, null));
                        this.ㅤࣺ࣬ࣾ.remove(var1--);
                    }
                }
            }
        }
    }

    record ㅤࣩࣸࣻ(List<TextEntry> entries, @Nullable List<Object> live, List<String> imports) {
        ㅤࣩࣸࣻ(List<TextEntry> entries, List<Object> live, List<String> imports) {
            this.entries = entries;
            this.live = live;
            this.imports = imports;
        }
    }
}
