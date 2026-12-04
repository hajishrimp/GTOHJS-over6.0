package com.gtolib;

import com.gtolib.api.beam.Beam;
import com.gtolib.api.beam.BeamBatch;
import com.gtolib.api.beam.IBeamOperator;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap;
import org.jetbrains.annotations.Nullable;

public final class ㅤࣲࣣࣼ {
    private final ObjectArrayList<ㅤࣲࣣࣼ.ㅤࣩࣸࣻ> ㅤࣦࣵࣥ = new ObjectArrayList();
    private final Reference2ObjectOpenHashMap<Beam, ㅤࣲࣣࣼ.ㅤࣩࣸࣻ> ㅤࣺ࣬ࣾ = new Reference2ObjectOpenHashMap();
    private final ObjectArrayList<Beam> ㅤ࣮࣭ࣺ = new ObjectArrayList();

    public ㅤࣲࣣࣼ(ObjectArrayList<Beam> var1) {
        ObjectArrayList var2 = new ObjectArrayList();
        Reference2ObjectOpenHashMap var3 = new Reference2ObjectOpenHashMap();
        Reference2ObjectOpenHashMap var4 = new Reference2ObjectOpenHashMap();

        for (int var5 = 0; var5 < var1.size(); var5++) {
            Beam var6;
            (var6 = (Beam)var1.get(var5)).ㅤࣹࣳࣷ();
            ㅤࣲࣣࣼ.ㅤ࣯ࣩࣥ var7 = new ㅤࣲࣣࣼ.ㅤ࣯ࣩࣥ(var2.size(), var6, null);
            var2.add(var7);
            if (var6.ㅤࣦࣨࣻ()) {
                for (int var8 = 0; var8 < var6.ㅤࣺ࣬ࣾ().size(); var8++) {
                    ㅤ࣭࣫ࣤ var9;
                    if ((var9 = (ㅤ࣭࣫ࣤ)var6.ㅤࣺ࣬ࣾ().get(var8)).ㅤࣲ࣯ࣣ != null && !var9.ㅤࣲࣶࣥ) {
                        ㅤࣲࣣࣼ.ㅤ࣯ࣩࣥ var10;
                        if ((var10 = var9.ㅤࣲ࣯ࣣ.ㅤࣦࣵࣥ() ? (ㅤࣲࣣࣼ.ㅤ࣯ࣩࣥ)var3.get(var9.ㅤࣲ࣯ࣣ) : null) == null) {
                            var10 = new ㅤࣲࣣࣼ.ㅤ࣯ࣩࣥ(var2.size(), null, var9.ㅤࣲ࣯ࣣ);
                            var2.add(var10);
                            if (var9.ㅤࣲ࣯ࣣ.ㅤࣦࣵࣥ()) {
                                var3.put(var9.ㅤࣲ࣯ࣣ, var10);
                            }
                        }

                        var10.ㅤࣦࣨࣻ.ㅤࣦࣵࣥ.add(new ㅤࣰࣹࣤ(var9));
                        var4.put(var9, var10);
                    }
                }

                for (int var20 = 0; var20 < var6.ㅤࣺ࣬ࣾ().size(); var20++) {
                    ㅤ࣭࣫ࣤ var24;
                    ㅤࣲࣣࣼ.ㅤ࣯ࣩࣥ var29 = (var24 = (ㅤ࣭࣫ࣤ)var6.ㅤࣺ࣬ࣾ().get(var20)).ㅤ࣭ࣤࣳ == null ? var7 : (ㅤࣲࣣࣼ.ㅤ࣯ࣩࣥ)var4.get(var24.ㅤ࣭ࣤࣳ);
                    ㅤࣲࣣࣼ.ㅤ࣯ࣩࣥ var11;
                    if ((var11 = (ㅤࣲࣣࣼ.ㅤ࣯ࣩࣥ)var4.get(var24)) != null) {
                        var29.ㅤ࣯ࣴ࣪.add(var11);
                        var11.ㅤࣱࣳࣥ++;
                    }
                }
            }
        }

        int[] var13 = new int[var2.size()];
        int var14 = 0;

        while (var14 < var13.length) {
            var13[var14] = var14++;
        }

        for (int var15 = 0; var15 < var2.size(); var15++) {
            ㅤࣲࣣࣼ.ㅤ࣯ࣩࣥ var17 = (ㅤࣲࣣࣼ.ㅤ࣯ࣩࣥ)var2.get(var15);

            for (int var21 = 0; var21 < var17.ㅤ࣯ࣴ࣪.size(); var21++) {
                var13[ㅤࣦࣵࣥ(var13, ((ㅤࣲࣣࣼ.ㅤ࣯ࣩࣥ)var17.ㅤ࣯ࣴ࣪.get(var21)).ㅤࣦࣵࣥ)] = ㅤࣦࣵࣥ(var13, var15);
            }
        }

        Int2ObjectOpenHashMap var16 = new Int2ObjectOpenHashMap();

        for (int var18 = 0; var18 < var2.size(); var18++) {
            ㅤࣲࣣࣼ.ㅤ࣯ࣩࣥ var22 = (ㅤࣲࣣࣼ.ㅤ࣯ࣩࣥ)var2.get(var18);
            ㅤࣲࣣࣼ.ㅤࣩࣸࣻ var25;
            (var25 = (ㅤࣲࣣࣼ.ㅤࣩࣸࣻ)var16.computeIfAbsent(ㅤࣦࣵࣥ(var13, var18), var0 -> new ㅤࣲࣣࣼ.ㅤࣩࣸࣻ())).ㅤࣦࣵࣥ.add(var22);
            if (var22.ㅤࣺ࣬ࣾ != null) {
                var25.ㅤ࣮࣭ࣺ.add(var22.ㅤࣺ࣬ࣾ);
                this.ㅤࣺ࣬ࣾ.put(var22.ㅤࣺ࣬ࣾ, var25);
            }

            if (var22.ㅤ࣮࣭ࣺ != null) {
                var25.ㅤ࣯ࣴ࣪ = var25.ㅤ࣯ࣴ࣪ | var22.ㅤ࣮࣭ࣺ.ㅤࣺ࣬ࣾ();
            }
        }

        for (int var19 = 0; var19 < var1.size(); var19++) {
            ㅤࣲࣣࣼ.ㅤࣩࣸࣻ var23;
            if (!(var23 = (ㅤࣲࣣࣼ.ㅤࣩࣸࣻ)this.ㅤࣺ࣬ࣾ.get(var1.get(var19))).ㅤࣥࣼࣷ) {
                var23.ㅤࣥࣼࣷ = true;
                this.ㅤࣦࣵࣥ.add(var23);

                for (int var26 = 0; var26 < var23.ㅤࣦࣵࣥ.size(); var26++) {
                    ㅤࣲࣣࣼ.ㅤ࣯ࣩࣥ var30;
                    if ((var30 = (ㅤࣲࣣࣼ.ㅤ࣯ࣩࣥ)var23.ㅤࣦࣵࣥ.get(var26)).ㅤࣱࣳࣥ == 0) {
                        var23.ㅤࣺ࣬ࣾ.add(var30);
                    }
                }

                for (int var27 = 0; var27 < var23.ㅤࣺ࣬ࣾ.size(); var27++) {
                    ㅤࣲࣣࣼ.ㅤ࣯ࣩࣥ var31 = (ㅤࣲࣣࣼ.ㅤ࣯ࣩࣥ)var23.ㅤࣺ࣬ࣾ.get(var27);

                    for (int var32 = 0; var32 < var31.ㅤ࣯ࣴ࣪.size(); var32++) {
                        ㅤࣲࣣࣼ.ㅤ࣯ࣩࣥ var12;
                        if (--(var12 = (ㅤࣲࣣࣼ.ㅤ࣯ࣩࣥ)var31.ㅤ࣯ࣴ࣪.get(var32)).ㅤࣱࣳࣥ == 0) {
                            var23.ㅤࣺ࣬ࣾ.add(var12);
                        }
                    }
                }

                var23.ㅤࣱࣳࣥ = var23.ㅤࣺ࣬ࣾ.size() != var23.ㅤࣦࣵࣥ.size();
                if (var23.ㅤࣱࣳࣥ) {
                    for (int var28 = 0; var28 < var23.ㅤ࣮࣭ࣺ.size(); var28++) {
                        ((Beam)var23.ㅤ࣮࣭ࣺ.get(var28)).ㅤࣥࣼࣷ();
                    }
                }
            }
        }
    }

    private static int ㅤࣦࣵࣥ(int[] var0, int var1) {
        while (var0[var1] != var1) {
            var0[var1] = var0[var0[var1]];
            var1 = var0[var1];
        }

        return var1;
    }

    public void ㅤࣦࣵࣥ(Beam var1) {
        ㅤࣲࣣࣼ.ㅤࣩࣸࣻ var2;
        if ((var2 = (ㅤࣲࣣࣼ.ㅤࣩࣸࣻ)this.ㅤࣺ࣬ࣾ.get(var1)) != null) {
            var2.ㅤࣦࣨࣻ = true;
        }
    }

    public ObjectArrayList<Beam> ㅤࣺ࣬ࣾ(Beam var1) {
        this.ㅤ࣮࣭ࣺ.clear();
        ㅤࣲࣣࣼ.ㅤࣩࣸࣻ var4;
        if ((var4 = (ㅤࣲࣣࣼ.ㅤࣩࣸࣻ)this.ㅤࣺ࣬ࣾ.get(var1)) == null) {
            return this.ㅤ࣮࣭ࣺ;
        }

        var4.ㅤࣦࣨࣻ = true;

        for (int var2 = 0; var2 < var4.ㅤࣦࣵࣥ.size(); var2++) {
            IBeamOperator var3;
            if ((var3 = ((ㅤࣲࣣࣼ.ㅤ࣯ࣩࣥ)var4.ㅤࣦࣵࣥ.get(var2)).ㅤ࣮࣭ࣺ) != null) {
                var3.ㅤ࣮࣭ࣺ();
            }
        }

        for (int var5 = 0; var5 < var4.ㅤ࣮࣭ࣺ.size(); var5++) {
            Beam var6;
            (var6 = (Beam)var4.ㅤ࣮࣭ࣺ.get(var5)).ㅤࣲ࣯ࣣ();
            if (var6.ㅤ࣭ࣤࣳ()) {
                this.ㅤ࣮࣭ࣺ.add(var6);
            }
        }

        return this.ㅤ࣮࣭ࣺ;
    }

    public void ㅤࣦࣵࣥ(ㅤࣻࣳࣵ var1) {
        this.ㅤ࣮࣭ࣺ.clear();

        for (int var2 = 0; var2 < this.ㅤࣦࣵࣥ.size(); var2++) {
            ㅤࣲࣣࣼ.ㅤࣩࣸࣻ var3;
            ㅤࣲࣣࣼ.ㅤࣩࣸࣻ var10000 = var3 = (ㅤࣲࣣࣼ.ㅤࣩࣸࣻ)this.ㅤࣦࣵࣥ.get(var2);
            var10000.ㅤࣹࣳࣷ = var10000.ㅤࣦࣨࣻ || var3.ㅤ࣯ࣴ࣪;
            if (var3.ㅤࣹࣳࣷ) {
                var3.ㅤࣦࣨࣻ = false;
                if (var3.ㅤࣱࣳࣥ) {
                    for (int var4 = 0; var4 < var3.ㅤ࣮࣭ࣺ.size(); var4++) {
                        ((Beam)var3.ㅤ࣮࣭ࣺ.get(var4)).ㅤࣲ࣯ࣣ();
                    }
                } else {
                    for (int var6 = 0; var6 < var3.ㅤࣺ࣬ࣾ.size(); var6++) {
                        ㅤࣲࣣࣼ.ㅤ࣯ࣩࣥ var5;
                        if ((var5 = (ㅤࣲࣣࣼ.ㅤ࣯ࣩࣥ)var3.ㅤࣺ࣬ࣾ.get(var6)).ㅤࣺ࣬ࣾ != null) {
                            if (var5.ㅤࣺ࣬ࣾ.ㅤࣦࣨࣻ()) {
                                var5.ㅤࣺ࣬ࣾ.ㅤࣲࣦࣻ();
                            } else {
                                var5.ㅤࣺ࣬ࣾ.ㅤࣲ࣯ࣣ();
                            }
                        } else {
                            var5.ㅤࣦࣨࣻ.ㅤࣦࣵࣥ(var1);
                            var5.ㅤ࣮࣭ࣺ.ㅤࣦࣵࣥ(var5.ㅤࣦࣨࣻ);
                        }
                    }
                }

                for (int var7 = 0; var7 < var3.ㅤ࣮࣭ࣺ.size(); var7++) {
                    Beam var8;
                    if ((var8 = (Beam)var3.ㅤ࣮࣭ࣺ.get(var7)).ㅤ࣭ࣤࣳ()) {
                        this.ㅤ࣮࣭ࣺ.add(var8);
                    }
                }
            }
        }
    }

    public void ㅤࣦࣵࣥ() {
        for (int var1 = 0; var1 < this.ㅤࣦࣵࣥ.size(); var1++) {
            ㅤࣲࣣࣼ.ㅤࣩࣸࣻ var2;
            if ((var2 = (ㅤࣲࣣࣼ.ㅤࣩࣸࣻ)this.ㅤࣦࣵࣥ.get(var1)).ㅤࣹࣳࣷ && !var2.ㅤࣱࣳࣥ) {
                for (int var3 = 0; var3 < var2.ㅤࣺ࣬ࣾ.size(); var3++) {
                    ㅤࣲࣣࣼ.ㅤ࣯ࣩࣥ var4;
                    if ((var4 = (ㅤࣲࣣࣼ.ㅤ࣯ࣩࣥ)var2.ㅤࣺ࣬ࣾ.get(var3)).ㅤ࣮࣭ࣺ != null) {
                        var4.ㅤ࣮࣭ࣺ.ㅤࣺ࣬ࣾ(var4.ㅤࣦࣨࣻ);
                    }
                }
            }
        }
    }

    public ObjectArrayList<Beam> ㅤࣺ࣬ࣾ() {
        return this.ㅤ࣮࣭ࣺ;
    }

    static final class ㅤ࣯ࣩࣥ {
        final int ㅤࣦࣵࣥ;
        @Nullable
        final Beam ㅤࣺ࣬ࣾ;
        @Nullable
        final IBeamOperator ㅤ࣮࣭ࣺ;
        final BeamBatch ㅤࣦࣨࣻ = new BeamBatch();
        final ObjectArrayList<ㅤࣲࣣࣼ.ㅤ࣯ࣩࣥ> ㅤ࣯ࣴ࣪ = new ObjectArrayList(2);
        int ㅤࣱࣳࣥ;

        ㅤ࣯ࣩࣥ(int var1, @Nullable Beam var2, @Nullable IBeamOperator var3) {
            this.ㅤࣦࣵࣥ = var1;
            this.ㅤࣺ࣬ࣾ = var2;
            this.ㅤ࣮࣭ࣺ = var3;
        }
    }

    static final class ㅤࣩࣸࣻ {
        final ObjectArrayList<ㅤࣲࣣࣼ.ㅤ࣯ࣩࣥ> ㅤࣦࣵࣥ = new ObjectArrayList();
        final ObjectArrayList<ㅤࣲࣣࣼ.ㅤ࣯ࣩࣥ> ㅤࣺ࣬ࣾ = new ObjectArrayList();
        final ObjectArrayList<Beam> ㅤ࣮࣭ࣺ = new ObjectArrayList(2);
        boolean ㅤࣦࣨࣻ = true;
        boolean ㅤ࣯ࣴ࣪;
        boolean ㅤࣱࣳࣥ;
        boolean ㅤࣥࣼࣷ;
        boolean ㅤࣹࣳࣷ;
    }
}
