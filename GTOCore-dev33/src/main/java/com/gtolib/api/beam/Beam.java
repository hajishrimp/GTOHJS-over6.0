package com.gtolib.api.beam;

import com.gto.fastcollection.fastutil.OpenCacheHashSet;
import com.gtolib.ㅤ࣮ࣤࣵ;
import com.gtolib.ㅤ࣭࣫ࣤ;
import com.gtolib.ㅤࣺࣽ࣪;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.phys.Vec3;

public final class Beam {
    public static final int ㅤࣦࣵࣥ = 512;
    public static final int ㅤࣺ࣬ࣾ = 16384;
    private BeamNode ㅤ࣮࣭ࣺ;
    private final ObjectArrayList<ㅤ࣭࣫ࣤ> ㅤࣦࣨࣻ = new ObjectArrayList(16);
    private ㅤ࣮ࣤࣵ ㅤ࣯ࣴ࣪ = ㅤ࣮ࣤࣵ.READY;
    private boolean ㅤࣱࣳࣥ;
    private boolean ㅤࣥࣼࣷ = true;
    private int ㅤࣹࣳࣷ;
    private transient Object ㅤࣲ࣯ࣣ;

    public Beam(BeamNode var1) {
        this.ㅤ࣮࣭ࣺ = var1;
    }

    public BeamNode ㅤࣦࣵࣥ() {
        return this.ㅤ࣮࣭ࣺ;
    }

    public ObjectArrayList<ㅤ࣭࣫ࣤ> ㅤࣺ࣬ࣾ() {
        return this.ㅤࣦࣨࣻ;
    }

    public ㅤ࣮ࣤࣵ ㅤ࣮࣭ࣺ() {
        if (this.ㅤࣥࣼࣷ) {
            return ㅤ࣮ࣤࣵ.PENDING;
        } else {
            return this.ㅤࣱࣳࣥ ? ㅤ࣮ࣤࣵ.LOOP : this.ㅤ࣯ࣴ࣪;
        }
    }

    void ㅤࣦࣵࣥ(Beam var1) {
        this.ㅤ࣮࣭ࣺ = var1.ㅤ࣮࣭ࣺ;
    }

    boolean ㅤࣺ࣬ࣾ(Beam var1) {
        BeamProperties var2 = this.ㅤ࣮࣭ࣺ.ㅤࣦࣵࣥ();
        BeamProperties var3 = var1.ㅤ࣮࣭ࣺ.ㅤࣦࣵࣥ();
        return this.ㅤ࣮࣭ࣺ.ㅤࣦࣵࣥ == var1.ㅤ࣮࣭ࣺ.ㅤࣦࣵࣥ
            && this.ㅤ࣮࣭ࣺ.ㅤࣺ࣬ࣾ == var1.ㅤ࣮࣭ࣺ.ㅤࣺ࣬ࣾ
            && this.ㅤ࣮࣭ࣺ.ㅤ࣮࣭ࣺ == var1.ㅤ࣮࣭ࣺ.ㅤ࣮࣭ࣺ
            && var2.ㅤࣦࣵࣥ == var3.ㅤࣦࣵࣥ
            && var2.ㅤࣺ࣬ࣾ == var3.ㅤࣺ࣬ࣾ
            && var2.ㅤ࣮࣭ࣺ == var3.ㅤ࣮࣭ࣺ
            && var2.ㅤ࣯ࣴ࣪ == var3.ㅤ࣯ࣴ࣪;
    }

    public void ㅤࣦࣵࣥ(ㅤࣺࣽ࣪ var1) {
        this.ㅤࣥࣼࣷ = false;
        this.ㅤࣦࣨࣻ.clear();
        this.ㅤࣲ࣯ࣣ = null;
        this.ㅤ࣯ࣴ࣪ = ㅤ࣮ࣤࣵ.READY;
        BeamProperties var2 = this.ㅤ࣮࣭ࣺ.ㅤࣦࣵࣥ();
        BeamRay var13 = new BeamRay(this.ㅤ࣮࣭ࣺ.ㅤࣺ࣬ࣾ(), var2.ㅤࣦࣵࣥ(), var2.ㅤ࣯ࣴ࣪, 1.0);
        Beam.ㅤ࣯ࣩࣥ var3 = new Beam.ㅤ࣯ࣩࣥ();
        this.ㅤࣦࣨࣻ.add(new ㅤ࣭࣫ࣤ(var13, null, null, var1, var3));
        BeamRoutes var14 = new BeamRoutes();
        ObjectArrayList var4 = new ObjectArrayList(16);
        OpenCacheHashSet var5 = new OpenCacheHashSet();
        boolean var6 = false;
        boolean var7 = false;
        boolean var8 = false;
        var4.add(new Beam.ㅤࣩࣶࣤ((ㅤ࣭࣫ࣤ)this.ㅤࣦࣨࣻ.getFirst()));

        while (!var4.isEmpty()) {
            Beam.ㅤࣩࣶࣤ var9;
            ㅤ࣭࣫ࣤ var10 = (var9 = (Beam.ㅤࣩࣶࣤ)var4.getLast()).ㅤࣦࣵࣥ;
            this.ㅤࣹࣳࣷ = 16384 - var3.ㅤࣦࣵࣥ;
            var7 |= var10.ㅤࣹࣦ࣪;
            var8 |= var10.ㅤ࣭ࣩࣶ;
            if (var10.ㅤࣲ࣯ࣣ == null) {
                var4.removeLast();
            } else {
                if (var9.ㅤࣺ࣬ࣾ == null) {
                    var9.ㅤࣺ࣬ࣾ = new Beam.ㅤࣩࣸࣻ(var10);
                    if (!var5.add(var9.ㅤࣺ࣬ࣾ)) {
                        var10.ㅤࣲࣶࣥ = true;
                        var6 = true;
                        var4.removeLast();
                        continue;
                    }

                    var14.ㅤࣦࣵࣥ.clear();
                    var10.ㅤࣲ࣯ࣣ.ㅤࣦࣵࣥ(var10.ㅤࣺ࣬ࣾ, var10.ㅤࣦࣨࣻ, var14);
                    if (this.ㅤࣦࣨࣻ.size() + var14.ㅤࣦࣵࣥ.size() > 512 || var3.ㅤࣦࣵࣥ == 0 && !var14.ㅤࣦࣵࣥ.isEmpty()) {
                        var10.ㅤࣲࣶࣥ = true;
                        var7 = true;
                        var5.remove(var9.ㅤࣺ࣬ࣾ);
                        var4.removeLast();
                        continue;
                    }

                    for (int var11 = 0; var11 < var14.ㅤࣦࣵࣥ.size(); var11++) {
                        BeamRoute var12 = (BeamRoute)var14.ㅤࣦࣵࣥ.get(var11);
                        ㅤ࣭࣫ࣤ var15 = new ㅤ࣭࣫ࣤ(var12.ㅤࣦࣵࣥ, var10, var12, var1, var3);
                        var10.ㅤࣹࣳࣷ.add(var15);
                        this.ㅤࣦࣨࣻ.add(var15);
                    }
                }

                if (var9.ㅤ࣮࣭ࣺ < var10.ㅤࣹࣳࣷ.size()) {
                    var4.add(new Beam.ㅤࣩࣶࣤ((ㅤ࣭࣫ࣤ)var10.ㅤࣹࣳࣷ.get(var9.ㅤ࣮࣭ࣺ++)));
                } else {
                    var5.remove(var9.ㅤࣺ࣬ࣾ);
                    var4.removeLast();
                }
            }
        }

        this.ㅤ࣯ࣴ࣪ = var7 ? ㅤ࣮ࣤࣵ.LIMIT : (var6 ? ㅤ࣮ࣤࣵ.BRANCH_LOOP : (var8 ? ㅤ࣮ࣤࣵ.UNLOADED : ㅤ࣮ࣤࣵ.READY));
    }

    public boolean ㅤࣦࣨࣻ() {
        return !this.ㅤࣥࣼࣷ && (this.ㅤ࣯ࣴ࣪ == ㅤ࣮ࣤࣵ.READY || this.ㅤ࣯ࣴ࣪ == ㅤ࣮ࣤࣵ.UNLOADED || this.ㅤ࣯ࣴ࣪ == ㅤ࣮ࣤࣵ.BRANCH_LOOP || this.ㅤ࣯ࣴ࣪ == ㅤ࣮ࣤࣵ.LIMIT);
    }

    void ㅤ࣯ࣴ࣪() {
        this.ㅤࣥࣼࣷ = true;
    }

    int ㅤࣱࣳࣥ() {
        return this.ㅤࣹࣳࣷ;
    }

    public void ㅤࣥࣼࣷ() {
        this.ㅤࣱࣳࣥ = true;
    }

    public void ㅤࣹࣳࣷ() {
        this.ㅤࣱࣳࣥ = false;
    }

    public void ㅤࣲ࣯ࣣ() {
        for (int var1 = 0; var1 < this.ㅤࣦࣨࣻ.size(); var1++) {
            ((ㅤ࣭࣫ࣤ)this.ㅤࣦࣨࣻ.get(var1)).ㅤࣱࣳࣥ.ㅤࣦࣵࣥ();
            ((ㅤ࣭࣫ࣤ)this.ㅤࣦࣨࣻ.get(var1)).ㅤࣥࣼࣷ.ㅤࣦࣵࣥ();
        }
    }

    public void ㅤࣲࣦࣻ() {
        BeamProperties var1 = this.ㅤ࣮࣭ࣺ.ㅤࣦࣵࣥ();
        double var10001 = var1.ㅤࣦࣨࣻ;
        ((ㅤ࣭࣫ࣤ)this.ㅤࣦࣨࣻ.getFirst()).ㅤࣱࣳࣥ.ㅤࣦࣵࣥ(var10001, var1.ㅤࣱࣳࣥ);
    }

    public boolean ㅤ࣭ࣤࣳ() {
        boolean var1 = false;

        for (int var2 = 0; var2 < this.ㅤࣦࣨࣻ.size(); var2++) {
            var1 |= ((ㅤ࣭࣫ࣤ)this.ㅤࣦࣨࣻ.get(var2)).ㅤࣦࣵࣥ();
        }

        if (var1) {
            this.ㅤࣲ࣯ࣣ = null;
        }

        return var1;
    }

    public Object ㅤࣰࣥࣳ() {
        return this.ㅤࣲ࣯ࣣ;
    }

    public void ㅤࣦࣵࣥ(Object var1) {
        this.ㅤࣲ࣯ࣣ = var1;
    }

    void ㅤࣦࣵࣥ(FriendlyByteBuf var1) {
        var1.writeEnum(this.ㅤ࣮࣭ࣺ());
        ㅤࣦࣵࣥ(var1, this.ㅤ࣮࣭ࣺ);
        var1.writeVarInt(this.ㅤࣦࣨࣻ.size());

        for (int var2 = 0; var2 < this.ㅤࣦࣨࣻ.size(); var2++) {
            ㅤ࣭࣫ࣤ var3 = (ㅤ࣭࣫ࣤ)this.ㅤࣦࣨࣻ.get(var2);
            ㅤࣦࣵࣥ(var1, var3.ㅤ࣮࣭ࣺ);
            var1.writeDouble(var3.ㅤࣦࣨࣻ.x);
            var1.writeDouble(var3.ㅤࣦࣨࣻ.y);
            var1.writeDouble(var3.ㅤࣦࣨࣻ.z);
            var1.writeFloat(var3.ㅤࣩࣴࣻ);
        }
    }

    static Beam ㅤࣺ࣬ࣾ(FriendlyByteBuf var0) {
        ㅤ࣮ࣤࣵ var1 = (ㅤ࣮ࣤࣵ)var0.readEnum(ㅤ࣮ࣤࣵ.class);
        Beam var2;
        (var2 = new Beam(ㅤ࣮࣭ࣺ(var0))).ㅤࣥࣼࣷ = false;
        var2.ㅤ࣯ࣴ࣪ = var1;
        int var6;
        if ((var6 = var0.readVarInt()) >= 0 && var6 <= 512) {
            for (int var3 = 0; var3 < var6; var3++) {
                BeamNode var4 = ㅤ࣮࣭ࣺ(var0);
                Vec3 var5 = new Vec3(var0.readDouble(), var0.readDouble(), var0.readDouble());
                ㅤ࣭࣫ࣤ var7;
                (var7 = new ㅤ࣭࣫ࣤ(var4, var5)).ㅤࣩࣴࣻ = var0.readFloat();
                var2.ㅤࣦࣨࣻ.add(var7);
            }

            return var2;
        } else {
            throw new IllegalArgumentException("Invalid optical segment count");
        }
    }

    private static void ㅤࣦࣵࣥ(FriendlyByteBuf var0, BeamNode var1) {
        var0.writeDouble(var1.ㅤࣦࣵࣥ);
        var0.writeDouble(var1.ㅤࣺ࣬ࣾ);
        var0.writeDouble(var1.ㅤ࣮࣭ࣺ);
        BeamProperties var2 = var1.ㅤࣦࣵࣥ();
        var0.writeFloat((float)var2.ㅤࣦࣵࣥ);
        var0.writeFloat((float)var2.ㅤࣺ࣬ࣾ);
        var0.writeFloat((float)var2.ㅤ࣮࣭ࣺ);
        var0.writeVarLong(var2.ㅤࣦࣨࣻ);
        var0.writeVarInt(var2.ㅤ࣯ࣴ࣪);
        var0.writeFloat(var2.ㅤࣱࣳࣥ);
    }

    private static BeamNode ㅤ࣮࣭ࣺ(FriendlyByteBuf var0) {
        double var1 = var0.readDouble();
        double var3 = var0.readDouble();
        double var5 = var0.readDouble();
        BeamProperties var7;
        (var7 = new BeamProperties()).ㅤࣦࣵࣥ = var0.readFloat();
        var7.ㅤࣺ࣬ࣾ = var0.readFloat();
        var7.ㅤ࣮࣭ࣺ = var0.readFloat();
        var7.ㅤࣦࣨࣻ = var0.readVarLong();
        var7.ㅤ࣯ࣴ࣪ = var0.readVarInt();
        var7.ㅤࣱࣳࣥ = var0.readFloat();
        return new BeamNode(var1, var3, var5, var7);
    }

    static final class ㅤࣩࣶࣤ {
        final ㅤ࣭࣫ࣤ ㅤࣦࣵࣥ;
        Beam.ㅤࣩࣸࣻ ㅤࣺ࣬ࣾ;
        int ㅤ࣮࣭ࣺ;

        ㅤࣩࣶࣤ(ㅤ࣭࣫ࣤ var1) {
            this.ㅤࣦࣵࣥ = var1;
        }
    }

    static final class ㅤ࣯ࣩࣥ {
        public int ㅤࣦࣵࣥ = 16384;
    }

    record ㅤࣩࣸࣻ(long position, long x, long y, long z, long dx, long dy, long dz, int wavelength, double index) {
        ㅤࣩࣸࣻ(ㅤ࣭࣫ࣤ var1) {
            this(
                var1.ㅤࣲࣦࣻ.asLong(),
                Math.round(var1.ㅤࣦࣨࣻ.x * 1000000.0),
                Math.round(var1.ㅤࣦࣨࣻ.y * 1000000.0),
                Math.round(var1.ㅤࣦࣨࣻ.z * 1000000.0),
                Math.round(var1.ㅤࣺ࣬ࣾ.direction().x * 1.0E9),
                Math.round(var1.ㅤࣺ࣬ࣾ.direction().y * 1.0E9),
                Math.round(var1.ㅤࣺ࣬ࣾ.direction().z * 1.0E9),
                var1.ㅤࣺ࣬ࣾ.wavelength(),
                var1.ㅤࣺ࣬ࣾ.refractiveIndex()
            );
        }

        private ㅤࣩࣸࣻ(long position, long x, long y, long z, long dx, long dy, long dz, int wavelength, double index) {
            this.position = position;
            this.x = x;
            this.y = y;
            this.z = z;
            this.dx = dx;
            this.dy = dy;
            this.dz = dz;
            this.wavelength = wavelength;
            this.index = index;
        }
    }
}
