package com.gtolib;

import com.gtolib.api.beam.BeamSignal;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.ObjectListIterator;

public final class ㅤࣣࣶ࣮ {
    public static final int ㅤࣦࣵࣥ = 20;
    private final Int2ObjectOpenHashMap<ㅤࣣࣶ࣮.ㅤࣩࣸࣻ> ㅤࣺ࣬ࣾ = new Int2ObjectOpenHashMap();
    private final ObjectArrayList<ㅤࣣࣶ࣮.ㅤࣩࣸࣻ> ㅤ࣮࣭ࣺ = new ObjectArrayList(2);
    private long ㅤࣦࣨࣻ = -9223372036854775808L;

    public Int2ObjectOpenHashMap<ㅤࣣࣶ࣮.ㅤࣩࣸࣻ> ㅤࣦࣵࣥ() {
        return this.ㅤࣺ࣬ࣾ;
    }

    public void ㅤࣦࣵࣥ(long var1) {
        if (this.ㅤࣦࣨࣻ != var1) {
            for (long var5 = this.ㅤࣦࣨࣻ == -9223372036854775808L ? var1 : Math.max(this.ㅤࣦࣨࣻ + 1L, var1 - 20L + 1L); var5 <= var1; var5++) {
                int var3 = Math.floorMod(var5, 20);
                ObjectListIterator var4 = this.ㅤ࣮࣭ࣺ.iterator();

                while (var4.hasNext()) {
                    ((ㅤࣣࣶ࣮.ㅤࣩࣸࣻ)var4.next()).ㅤࣦࣵࣥ(var3);
                }
            }

            this.ㅤࣦࣨࣻ = var1;
        }
    }

    public void ㅤࣺ࣬ࣾ(long var1) {
        this.ㅤࣦࣵࣥ(var1);
        ObjectListIterator var3 = this.ㅤ࣮࣭ࣺ.iterator();

        while (var3.hasNext()) {
            ((ㅤࣣࣶ࣮.ㅤࣩࣸࣻ)var3.next()).ㅤࣦࣵࣥ.ㅤࣦࣵࣥ();
        }
    }

    public void ㅤࣦࣵࣥ(int var1, BeamSignal var2) {
        ㅤࣣࣶ࣮.ㅤࣩࣸࣻ var3;
        if ((var3 = (ㅤࣣࣶ࣮.ㅤࣩࣸࣻ)this.ㅤࣺ࣬ࣾ.get(var1)) == null) {
            var3 = new ㅤࣣࣶ࣮.ㅤࣩࣸࣻ();
            this.ㅤࣺ࣬ࣾ.put(var1, var3);
            this.ㅤ࣮࣭ࣺ.add(var3);
        }

        var3.ㅤࣦࣵࣥ.ㅤࣺ࣬ࣾ(var2);
    }

    public void ㅤࣺ࣬ࣾ() {
        int var1 = Math.floorMod(this.ㅤࣦࣨࣻ, 20);
        ObjectListIterator var2 = this.ㅤ࣮࣭ࣺ.iterator();

        while (var2.hasNext()) {
            ((ㅤࣣࣶ࣮.ㅤࣩࣸࣻ)var2.next()).ㅤࣦࣵࣥ(var1);
        }
    }

    public void ㅤ࣮࣭ࣺ(long var1) {
        this.ㅤࣺ࣬ࣾ(var1);
        this.ㅤࣺ࣬ࣾ();
    }

    public double ㅤࣦࣵࣥ(long var1, int var3, int var4, double var5) {
        this.ㅤࣦࣵࣥ(var1);
        double var7 = 0.0;
        double var9 = Double.isNaN(var5) ? 0.0 : Math.cos(var5 * 2.0);
        double var11 = Double.isNaN(var5) ? 0.0 : Math.sin(var5 * 2.0);
        ObjectIterator var13 = this.ㅤࣺ࣬ࣾ.int2ObjectEntrySet().fastIterator();

        while (var13.hasNext()) {
            Entry var2;
            if ((var2 = (Entry)var13.next()).getIntKey() >= var3 && var2.getIntKey() <= var4) {
                ㅤࣣࣶ࣮.ㅤࣩࣸࣻ var14 = (ㅤࣣࣶ࣮.ㅤࣩࣸࣻ)var2.getValue();
                var7 += Double.isNaN(var5) ? var14.ㅤ࣯ࣴ࣪ : Math.clamp((var14.ㅤ࣯ࣴ࣪ + var14.ㅤࣱࣳࣥ * var9 + var14.ㅤࣥࣼࣷ * var11) * 0.5, 0.0, var14.ㅤ࣯ࣴ࣪);
            }
        }

        return var7 / 20.0;
    }

    public boolean ㅤ࣮࣭ࣺ() {
        ObjectListIterator var1 = this.ㅤ࣮࣭ࣺ.iterator();

        while (var1.hasNext()) {
            ㅤࣣࣶ࣮.ㅤࣩࣸࣻ var2;
            if ((var2 = (ㅤࣣࣶ࣮.ㅤࣩࣸࣻ)var1.next()).ㅤ࣯ࣴ࣪ > 1.0E-9 || var2.ㅤࣦࣵࣥ.ㅤࣦࣵࣥ > 0.0) {
                return true;
            }
        }

        return false;
    }

    public static final class ㅤࣩࣸࣻ {
        public final BeamSignal ㅤࣦࣵࣥ = new BeamSignal();
        private final double[] ㅤࣺ࣬ࣾ = new double[20];
        private final double[] ㅤ࣮࣭ࣺ = new double[20];
        private final double[] ㅤࣦࣨࣻ = new double[20];
        double ㅤ࣯ࣴ࣪;
        double ㅤࣱࣳࣥ;
        double ㅤࣥࣼࣷ;

        void ㅤࣦࣵࣥ(int var1) {
            this.ㅤ࣯ࣴ࣪ = Math.max(0.0, this.ㅤ࣯ࣴ࣪ + this.ㅤࣦࣵࣥ.ㅤࣦࣵࣥ - this.ㅤࣺ࣬ࣾ[var1]);
            this.ㅤࣱࣳࣥ = this.ㅤࣱࣳࣥ + (this.ㅤࣦࣵࣥ.ㅤࣺ࣬ࣾ - this.ㅤ࣮࣭ࣺ[var1]);
            this.ㅤࣥࣼࣷ = this.ㅤࣥࣼࣷ + (this.ㅤࣦࣵࣥ.ㅤ࣮࣭ࣺ - this.ㅤࣦࣨࣻ[var1]);
            this.ㅤࣺ࣬ࣾ[var1] = this.ㅤࣦࣵࣥ.ㅤࣦࣵࣥ;
            this.ㅤ࣮࣭ࣺ[var1] = this.ㅤࣦࣵࣥ.ㅤࣺ࣬ࣾ;
            this.ㅤࣦࣨࣻ[var1] = this.ㅤࣦࣵࣥ.ㅤ࣮࣭ࣺ;
        }
    }
}
