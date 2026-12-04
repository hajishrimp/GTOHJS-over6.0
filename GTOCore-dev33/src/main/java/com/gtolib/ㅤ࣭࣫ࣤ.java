package com.gtolib;

import com.gtolib.api.beam.Beam;
import com.gtolib.api.beam.BeamNode;
import com.gtolib.api.beam.BeamProperties;
import com.gtolib.api.beam.BeamRay;
import com.gtolib.api.beam.BeamRoute;
import com.gtolib.api.beam.BeamSignal;
import com.gtolib.api.beam.IBeamOperator;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.core.BlockPos;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

public final class ㅤ࣭࣫ࣤ {
    public static final double ㅤࣦࣵࣥ = 256.0;
    public final BeamRay ㅤࣺ࣬ࣾ;
    public final BeamNode ㅤ࣮࣭ࣺ;
    public final Vec3 ㅤࣦࣨࣻ;
    public final LongOpenHashSet ㅤ࣯ࣴ࣪ = new LongOpenHashSet();
    public final BeamSignal ㅤࣱࣳࣥ = new BeamSignal();
    public final BeamSignal ㅤࣥࣼࣷ = new BeamSignal();
    public final ObjectArrayList<ㅤ࣭࣫ࣤ> ㅤࣹࣳࣷ = new ObjectArrayList(2);
    @Nullable
    public final IBeamOperator ㅤࣲ࣯ࣣ;
    @Nullable
    public final BlockPos ㅤࣲࣦࣻ;
    @Nullable
    final ㅤ࣭࣫ࣤ ㅤ࣭ࣤࣳ;
    @Nullable
    final BeamRoute ㅤࣰࣥࣳ;
    public final boolean ㅤ࣭ࣩࣶ;
    public final boolean ㅤࣹࣦ࣪;
    public boolean ㅤࣲࣶࣥ;
    public float ㅤࣩࣴࣻ;

    public ㅤ࣭࣫ࣤ(BeamRay var1, @Nullable ㅤ࣭࣫ࣤ var2, @Nullable BeamRoute var3, ㅤࣺࣽ࣪ var4, Beam.ㅤ࣯ࣩࣥ var5) {
        this.ㅤࣺ࣬ࣾ = var1;
        this.ㅤ࣭ࣤࣳ = var2;
        this.ㅤࣰࣥࣳ = var3;
        BeamProperties var20;
        (var20 = new BeamProperties()).ㅤࣦࣵࣥ = var1.direction().x;
        var20.ㅤࣺ࣬ࣾ = var1.direction().y;
        var20.ㅤ࣮࣭ࣺ = var1.direction().z;
        var20.ㅤ࣯ࣴ࣪ = var1.wavelength();
        this.ㅤ࣮࣭ࣺ = new BeamNode(var1.origin().x, var1.origin().y, var1.origin().z, var20);
        ㅤࣺࣥࣵ var21;
        (var21 = new ㅤࣺࣥࣵ()).ㅤࣦࣵࣥ(var1);
        MutableBlockPos var6 = new MutableBlockPos();
        BlockPos var19 = var2 == null ? BlockPos.containing(var1.origin().subtract(var1.direction().scale(1.0E-7))) : var2.ㅤࣲࣦࣻ;
        IBeamOperator var7 = null;
        BlockPos var8 = null;
        double var12 = 256.0;
        boolean var9 = false;
        boolean var10 = false;

        while (var21.ㅤࣦࣨࣻ < 256.0) {
            if (var5.ㅤࣦࣵࣥ == 0) {
                var10 = true;
                var12 = var21.ㅤࣦࣨࣻ;
                break;
            }

            var5.ㅤࣦࣵࣥ--;
            var6.set(var21.ㅤࣦࣵࣥ, var21.ㅤࣺ࣬ࣾ, var21.ㅤ࣮࣭ࣺ);
            if (var6.getY() < var4.ㅤࣦࣵࣥ() || var6.getY() >= var4.ㅤࣺ࣬ࣾ()) {
                var12 = var21.ㅤࣦࣨࣻ;
                break;
            }

            this.ㅤ࣯ࣴ࣪.add(var6.asLong());
            if (!var4.ㅤࣦࣵࣥ(var6)) {
                var9 = true;
                var12 = var21.ㅤࣦࣨࣻ;
                break;
            }

            double var15 = Math.min(var21.ㅤࣦࣵࣥ(), 256.0);
            IBeamOperator var11 = var4.ㅤࣺ࣬ࣾ(var6);
            boolean var14;
            if (!(var14 = var6.equals(var19)) && var11 != null) {
                double var17;
                if ((var17 = var11.ㅤࣦࣵࣥ(var1, var6, var21.ㅤࣦࣨࣻ, var15)) >= var21.ㅤࣦࣨࣻ && var17 <= var15) {
                    var7 = var11;
                    var8 = var6.immutable();
                    var12 = var17;
                    break;
                }
            } else if (!var14 && var11 == null && var4.ㅤ࣮࣭ࣺ(var6)) {
                var12 = var21.ㅤࣦࣨࣻ;
                break;
            }

            var21.ㅤࣺ࣬ࣾ();
        }

        this.ㅤࣲ࣯ࣣ = var7;
        this.ㅤࣲࣦࣻ = var8;
        this.ㅤ࣭ࣩࣶ = var9;
        this.ㅤࣹࣦ࣪ = var10;
        this.ㅤࣦࣨࣻ = var1.ㅤࣦࣵࣥ(var12);
    }

    public ㅤ࣭࣫ࣤ(BeamNode var1, Vec3 var2) {
        this.ㅤ࣮࣭ࣺ = var1;
        BeamProperties var3 = var1.ㅤࣦࣵࣥ();
        this.ㅤࣺ࣬ࣾ = new BeamRay(var1.ㅤࣺ࣬ࣾ(), var3.ㅤࣦࣵࣥ(), var3.ㅤ࣯ࣴ࣪, 1.0);
        this.ㅤࣦࣨࣻ = var2;
        this.ㅤࣲ࣯ࣣ = null;
        this.ㅤࣲࣦࣻ = null;
        this.ㅤ࣭ࣤࣳ = null;
        this.ㅤࣰࣥࣳ = null;
        this.ㅤ࣭ࣩࣶ = false;
        this.ㅤࣹࣦ࣪ = false;
    }

    public boolean ㅤࣦࣵࣥ() {
        BeamProperties var1 = this.ㅤ࣮࣭ࣺ.ㅤࣦࣵࣥ();
        long var2 = this.ㅤࣱࣳࣥ.ㅤࣦࣨࣻ();
        float var4 = (float)this.ㅤࣱࣳࣥ.ㅤࣺ࣬ࣾ();
        float var5 = (float)this.ㅤࣱࣳࣥ.ㅤࣦࣵࣥ;
        boolean var6 = var1.ㅤࣦࣨࣻ != var2 || var1.ㅤࣱࣳࣥ != var4 || this.ㅤࣩࣴࣻ != var5;
        var1.ㅤࣦࣨࣻ = var2;
        var1.ㅤࣱࣳࣥ = var4;
        this.ㅤࣩࣴࣻ = var5;
        return var6;
    }
}
