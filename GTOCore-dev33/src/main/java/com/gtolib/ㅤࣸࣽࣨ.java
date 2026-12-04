package com.gtolib;

import it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import java.util.Collections;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.network.chat.Component;

public final class ㅤࣸࣽࣨ {
    private static boolean ㅤࣦࣵࣥ = true;
    private final ObjectArrayList<ㅤࣸࣽࣨ.ㅤࣩࣸࣻ> ㅤࣺ࣬ࣾ = new ObjectArrayList();
    private final ObjectArrayList<ㅤࣸࣽࣨ.ㅤࣩࣸࣻ> ㅤ࣮࣭ࣺ = new ObjectArrayList();

    public static boolean ㅤࣦࣵࣥ() {
        return ㅤࣦࣵࣥ;
    }

    public static void ㅤࣦࣵࣥ(boolean var0) {
        ㅤࣦࣵࣥ = var0;
    }

    public void ㅤࣦࣵࣥ(Component var1) {
        this.ㅤࣦࣵࣥ(var1, ㅤࣽࣼࣧ.MAIN, Collections.emptyMap());
    }

    public void ㅤࣦࣵࣥ(Component var1, ㅤࣽࣼࣧ var2) {
        this.ㅤࣦࣵࣥ(var1, var2, Collections.emptyMap());
    }

    public synchronized void ㅤࣦࣵࣥ(Component var1, ㅤࣽࣼࣧ var2, Map<String, ?> var3) {
        ㅤࣸࣽࣨ.ㅤࣩࣸࣻ var4 = new ㅤࣸࣽࣨ.ㅤࣩࣸࣻ(var1, System.nanoTime(), this.ㅤ࣮࣭ࣺ.size(), var2, var3);
        if (this.ㅤ࣮࣭ࣺ.isEmpty()) {
            this.ㅤࣺ࣬ࣾ.add(var4);
        } else {
            ((ㅤࣸࣽࣨ.ㅤࣩࣸࣻ)this.ㅤ࣮࣭ࣺ.get(this.ㅤ࣮࣭ࣺ.size() - 1)).ㅤࣱࣳࣥ.add(var4);
        }

        this.ㅤ࣮࣭ࣺ.add(var4);
    }

    public synchronized void ㅤࣺ࣬ࣾ() {
        if (!this.ㅤ࣮࣭ࣺ.isEmpty()) {
            ((ㅤࣸࣽࣨ.ㅤࣩࣸࣻ)this.ㅤ࣮࣭ࣺ.remove(this.ㅤ࣮࣭ࣺ.size() - 1)).ㅤࣥࣼࣷ = System.nanoTime();
        }
    }

    public void ㅤࣺ࣬ࣾ(Component var1) {
        this.ㅤࣺ࣬ࣾ(var1, ㅤࣽࣼࣧ.MAIN, Collections.emptyMap());
    }

    public synchronized void ㅤࣺ࣬ࣾ(Component var1, ㅤࣽࣼࣧ var2, Map<String, ?> var3) {
        this.ㅤࣦࣵࣥ(var1, var2, var3);
        this.ㅤࣺ࣬ࣾ();
    }

    public synchronized void ㅤ࣮࣭ࣺ() {
        this.ㅤࣺ࣬ࣾ.clear();
        this.ㅤ࣮࣭ࣺ.clear();
    }

    public String ㅤࣦࣨࣻ() {
        return this.ㅤࣦࣵࣥ(ㅤࣽࣼࣧ.MAIN);
    }

    public synchronized String ㅤࣦࣵࣥ(ㅤࣽࣼࣧ var1) {
        if (var1 == ㅤࣽࣼࣧ.NONE) {
            return "";
        }

        long var2 = System.nanoTime();
        Int2IntOpenHashMap var4 = new Int2IntOpenHashMap();
        long var5 = 0L;
        ObjectListIterator var7 = this.ㅤࣺ࣬ࣾ.iterator();

        while (var7.hasNext()) {
            ㅤࣸࣽࣨ.ㅤࣩࣸࣻ var8 = (ㅤࣸࣽࣨ.ㅤࣩࣸࣻ)var7.next();
            var5 += ㅤࣦࣵࣥ(var8, var2, var1, var4);
        }

        StringBuilder var10 = new StringBuilder();
        ObjectListIterator var11 = this.ㅤࣺ࣬ࣾ.iterator();

        while (var11.hasNext()) {
            ㅤࣸࣽࣨ.ㅤࣩࣸࣻ var9 = (ㅤࣸࣽࣨ.ㅤࣩࣸࣻ)var11.next();
            ㅤࣦࣵࣥ(var10, var9, var9.ㅤࣦࣵࣥ(var2) - var9.ㅤࣺ࣬ࣾ, var5, var1, var4);
        }

        return var10.toString();
    }

    private static long ㅤࣦࣵࣥ(ㅤࣸࣽࣨ.ㅤࣩࣸࣻ var0, long var1, ㅤࣽࣼࣧ var3, Int2IntOpenHashMap var4) {
        long var5 = var0.ㅤࣦࣵࣥ(var1) - var0.ㅤࣺ࣬ࣾ;
        int var7;
        if (var0.ㅤࣦࣨࣻ.ordinal() <= var3.ordinal() && (var7 = String.format("%.3f", var5 / 1000.0).length()) > var4.get(var0.ㅤ࣮࣭ࣺ)) {
            var4.put(var0.ㅤ࣮࣭ࣺ, var7);
        }

        ObjectListIterator var9 = var0.ㅤࣱࣳࣥ.iterator();

        while (var9.hasNext()) {
            ㅤࣦࣵࣥ((ㅤࣸࣽࣨ.ㅤࣩࣸࣻ)var9.next(), var1, var3, var4);
        }

        return var0.ㅤ࣮࣭ࣺ == 0 ? var5 : 0L;
    }

    private static void ㅤࣦࣵࣥ(StringBuilder var0, ㅤࣸࣽࣨ.ㅤࣩࣸࣻ var1, long var2, long var4, ㅤࣽࣼࣧ var6, Int2IntOpenHashMap var7) {
        long var8 = var1.ㅤࣦࣵࣥ(System.nanoTime()) - var1.ㅤࣺ࣬ࣾ;
        if (var1.ㅤࣦࣨࣻ.ordinal() <= var6.ordinal()) {
            double var10 = var1.ㅤ࣮࣭ࣺ != 0 && var2 > 0L ? (double)var8 / var2 * 100.0 : 100.0;
            double var12 = var4 > 0L ? (double)var8 / var4 * 100.0 : 100.0;
            String var14 = String.format("%.3f", var8 / 1000.0);
            int var3 = var7.containsKey(var1.ㅤ࣮࣭ࣺ) ? var7.get(var1.ㅤ࣮࣭ࣺ) : var14.length();
            var0.append("  ".repeat(var1.ㅤ࣮࣭ࣺ))
                .append("- ")
                .append(ㅤࣦࣵࣥ(String.format("%.2f%%", var10), 6))
                .append(' ')
                .append(ㅤࣦࣵࣥ(String.format("%.2f%%", var12), 6))
                .append(' ')
                .append(var1.ㅤࣦࣵࣥ.getString().replace("\n", "\\n"))
                .append(" (")
                .append(var1.ㅤࣦࣨࣻ.ㅤࣦࣵࣥ().getString())
                .append(')');
            ㅤࣦࣵࣥ(var0, var1.ㅤ࣯ࣴ࣪);
            var0.append(" \u2014 ").append(ㅤࣦࣵࣥ(var14, var3)).append(" \u00b5s\n");
        }

        ObjectListIterator var15 = var1.ㅤࣱࣳࣥ.iterator();

        while (var15.hasNext()) {
            ㅤࣸࣽࣨ.ㅤࣩࣸࣻ var11 = (ㅤࣸࣽࣨ.ㅤࣩࣸࣻ)var15.next();
            ㅤࣦࣵࣥ(var0, var11, var8, var4, var6, var7);
        }
    }

    private static void ㅤࣦࣵࣥ(StringBuilder var0, Map<String, ?> var1) {
        if (!var1.isEmpty()) {
            var0.append(" {");
            boolean var2 = true;

            for (Entry var3 : var1.entrySet()) {
                if (!var2) {
                    var0.append(", ");
                }

                var2 = false;
                var0.append((String)var3.getKey()).append('=').append(String.valueOf(var3.getValue()).replace("\n", "\\n"));
            }

            var0.append('}');
        }
    }

    private static String ㅤࣦࣵࣥ(String var0, int var1) {
        return var0.length() >= var1 ? var0 : " ".repeat(var1 - var0.length()) + var0;
    }

    static final class ㅤࣩࣸࣻ {
        final Component ㅤࣦࣵࣥ;
        final long ㅤࣺ࣬ࣾ;
        final int ㅤ࣮࣭ࣺ;
        final ㅤࣽࣼࣧ ㅤࣦࣨࣻ;
        final Map<String, ?> ㅤ࣯ࣴ࣪;
        final ObjectArrayList<ㅤࣸࣽࣨ.ㅤࣩࣸࣻ> ㅤࣱࣳࣥ = new ObjectArrayList();
        long ㅤࣥࣼࣷ = -1L;

        ㅤࣩࣸࣻ(Component var1, long var2, int var4, ㅤࣽࣼࣧ var5, Map<String, ?> var6) {
            this.ㅤࣦࣵࣥ = var1;
            this.ㅤࣺ࣬ࣾ = var2;
            this.ㅤ࣮࣭ࣺ = var4;
            this.ㅤࣦࣨࣻ = var5;
            this.ㅤ࣯ࣴ࣪ = var6;
        }

        long ㅤࣦࣵࣥ(long var1) {
            return this.ㅤࣥࣼࣷ < 0L ? var1 : this.ㅤࣥࣼࣷ;
        }
    }
}
