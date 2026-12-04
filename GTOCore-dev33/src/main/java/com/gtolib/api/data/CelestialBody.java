package com.gtolib.api.data;

import com.gtolib.GTOCore;
import com.gtolib.utils.RLUtils;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectList;
import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import it.unimi.dsi.fastutil.objects.ObjectLists;
import java.util.Objects;
import lombok.Generated;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.Nullable;

public final class CelestialBody {
    public static final long ㅤࣦࣵࣥ = 25101648L;
    public static final double ㅤࣺ࣬ࣾ = 6371.0;
    public static final double ㅤ࣮࣭ࣺ = 1969.9927797833934;
    public static final double ㅤࣦࣨࣻ = 1.495978707E8;
    public static final int ㅤ࣯ࣴ࣪ = 24000;
    static final ObjectArrayList<CelestialBody> ㅤࣩ࣭ࣨ;
    private static final ObjectList<CelestialBody> ㅤ࣬ࣾࣨ = ObjectLists.unmodifiable(ㅤࣩ࣭ࣨ = new ObjectArrayList());
    public static final CelestialBody ㅤࣱࣳࣥ = ㅤࣦࣵࣥ("earth")
        .ㅤࣦࣵࣥ(Galaxy.SOLAR)
        .ㅤࣦࣵࣥ(RLUtils.ad("textures/environment/earth.png"))
        .ㅤࣦࣵࣥ(1.0)
        .ㅤࣺ࣬ࣾ(1.0)
        .ㅤ࣮࣭ࣺ(365.256)
        .ㅤࣦࣨࣻ(6371.0)
        .ㅤࣥࣼࣷ(23.9345)
        .ㅤࣱࣳࣥ(23.44)
        .ㅤࣺ࣬ࣾ();
    public static final CelestialBody ㅤࣥࣼࣷ = ㅤࣦࣵࣥ("moon")
        .ㅤࣦࣵࣥ(ㅤࣱࣳࣥ, 384400.0, 27.3217)
        .ㅤࣦࣵࣥ(RLUtils.ad("textures/environment/moon.png"))
        .ㅤࣦࣨࣻ(1737.4)
        .ㅤࣦࣵࣥ()
        .ㅤ࣯ࣴ࣪(5.145)
        .ㅤࣱࣳࣥ(1.54)
        .ㅤࣺ࣬ࣾ();
    public static final CelestialBody ㅤࣹࣳࣷ = ㅤࣦࣵࣥ("mars")
        .ㅤࣦࣵࣥ(Galaxy.SOLAR)
        .ㅤࣦࣵࣥ(RLUtils.ad("textures/environment/mars.png"))
        .ㅤࣦࣵࣥ(1.523679)
        .ㅤࣺ࣬ࣾ(1.523679)
        .ㅤ࣮࣭ࣺ(686.98)
        .ㅤࣦࣨࣻ(3389.5)
        .ㅤࣥࣼࣷ(24.6229)
        .ㅤ࣯ࣴ࣪(1.85)
        .ㅤࣱࣳࣥ(25.19)
        .ㅤࣺ࣬ࣾ();
    public static final CelestialBody ㅤࣲ࣯ࣣ = ㅤࣦࣵࣥ("venus")
        .ㅤࣦࣵࣥ(Galaxy.SOLAR)
        .ㅤࣦࣵࣥ(RLUtils.ad("textures/environment/venus.png"))
        .ㅤࣦࣵࣥ(0.723332)
        .ㅤࣺ࣬ࣾ(0.723332)
        .ㅤ࣮࣭ࣺ(224.701)
        .ㅤࣦࣨࣻ(6051.8)
        .ㅤࣹࣳࣷ(5832.6)
        .ㅤ࣯ࣴ࣪(3.395)
        .ㅤࣱࣳࣥ(2.64)
        .ㅤࣺ࣬ࣾ();
    public static final CelestialBody ㅤࣲࣦࣻ = ㅤࣦࣵࣥ("mercury")
        .ㅤࣦࣵࣥ(Galaxy.SOLAR)
        .ㅤࣦࣵࣥ(RLUtils.ad("textures/environment/mercury.png"))
        .ㅤࣦࣵࣥ(0.387098)
        .ㅤࣺ࣬ࣾ(0.387098)
        .ㅤ࣮࣭ࣺ(87.969)
        .ㅤࣦࣨࣻ(2439.7)
        .ㅤࣥࣼࣷ(1407.6)
        .ㅤ࣯ࣴ࣪(7.005)
        .ㅤࣱࣳࣥ(0.03)
        .ㅤࣺ࣬ࣾ();
    public static final CelestialBody ㅤ࣭ࣤࣳ = ㅤࣦࣵࣥ("ceres")
        .ㅤࣦࣵࣥ(Galaxy.SOLAR)
        .ㅤࣦࣵࣥ(GTOCore.id("textures/environment/ceres.png"))
        .ㅤࣦࣵࣥ(2.7675)
        .ㅤࣺ࣬ࣾ(2.7675)
        .ㅤ࣮࣭ࣺ(1680.5)
        .ㅤࣦࣨࣻ(469.7)
        .ㅤࣥࣼࣷ(9.074)
        .ㅤ࣯ࣴ࣪(10.59)
        .ㅤࣱࣳࣥ(4.0)
        .ㅤࣺ࣬ࣾ();
    public static final CelestialBody ㅤࣰࣥࣳ = ㅤࣦࣵࣥ("jupiter")
        .ㅤࣦࣵࣥ("gtocore.celestial_body.jupiter", "\u6728\u661f", "Jupiter")
        .ㅤࣦࣵࣥ(Galaxy.SOLAR)
        .ㅤࣦࣵࣥ(GTOCore.id("textures/environment/jupiter.png"))
        .ㅤࣦࣵࣥ(5.2038)
        .ㅤࣺ࣬ࣾ(5.2038)
        .ㅤ࣮࣭ࣺ(4332.59)
        .ㅤࣦࣨࣻ(69911.0)
        .ㅤࣥࣼࣷ(9.925)
        .ㅤ࣯ࣴ࣪(1.303)
        .ㅤࣱࣳࣥ(3.13)
        .ㅤࣺ࣬ࣾ();
    public static final CelestialBody ㅤ࣭ࣩࣶ = ㅤࣦࣵࣥ("io")
        .ㅤࣦࣵࣥ(ㅤࣰࣥࣳ, 421700.0, 1.769138)
        .ㅤࣦࣵࣥ(GTOCore.id("textures/environment/io.png"))
        .ㅤࣦࣨࣻ(1821.6)
        .ㅤࣦࣵࣥ()
        .ㅤ࣯ࣴ࣪(2.2)
        .ㅤࣱࣳࣥ(3.13)
        .ㅤࣺ࣬ࣾ();
    public static final CelestialBody ㅤࣹࣦ࣪ = ㅤࣦࣵࣥ("ganymede")
        .ㅤࣦࣵࣥ(ㅤࣰࣥࣳ, 1070400.0, 7.154553)
        .ㅤࣦࣵࣥ(GTOCore.id("textures/environment/ganymede.png"))
        .ㅤࣦࣨࣻ(2634.1)
        .ㅤࣦࣵࣥ()
        .ㅤ࣯ࣴ࣪(2.2)
        .ㅤࣱࣳࣥ(3.13)
        .ㅤࣺ࣬ࣾ();
    public static final CelestialBody ㅤࣲࣶࣥ = ㅤࣦࣵࣥ("saturn")
        .ㅤࣦࣵࣥ(Galaxy.SOLAR)
        .ㅤࣦࣵࣥ(GTOCore.id("textures/environment/saturn.png"))
        .ㅤࣦࣵࣥ(9.5826)
        .ㅤࣺ࣬ࣾ(7.5)
        .ㅤ࣮࣭ࣺ(10759.22)
        .ㅤࣦࣨࣻ(58232.0)
        .ㅤࣥࣼࣷ(10.56)
        .ㅤ࣯ࣴ࣪(2.485)
        .ㅤࣱࣳࣥ(26.73)
        .ㅤࣺ࣬ࣾ();
    public static final CelestialBody ㅤࣩࣴࣻ = ㅤࣦࣵࣥ("enceladus")
        .ㅤࣦࣵࣥ(ㅤࣲࣶࣥ, 237948.0, 1.370218)
        .ㅤࣦࣵࣥ(GTOCore.id("textures/environment/enceladus.png"))
        .ㅤࣦࣨࣻ(252.1)
        .ㅤࣦࣵࣥ()
        .ㅤ࣯ࣴ࣪(28.0)
        .ㅤࣱࣳࣥ(26.73)
        .ㅤࣺ࣬ࣾ();
    public static final CelestialBody ㅤ࣮ࣽࣨ = ㅤࣦࣵࣥ("titan")
        .ㅤࣦࣵࣥ(ㅤࣲࣶࣥ, 1221870.0, 15.945)
        .ㅤࣦࣵࣥ(GTOCore.id("textures/environment/titan.png"))
        .ㅤࣦࣨࣻ(2574.7)
        .ㅤࣦࣵࣥ()
        .ㅤ࣯ࣴ࣪(27.6)
        .ㅤࣱࣳࣥ(26.73)
        .ㅤࣺ࣬ࣾ();
    public static final CelestialBody ㅤࣹ࣪ࣵ = ㅤࣦࣵࣥ("pluto")
        .ㅤࣦࣵࣥ(Galaxy.SOLAR)
        .ㅤࣦࣵࣥ(GTOCore.id("textures/environment/pluto.png"))
        .ㅤࣦࣵࣥ(39.482)
        .ㅤࣺ࣬ࣾ(10.5)
        .ㅤ࣮࣭ࣺ(90560.0)
        .ㅤࣦࣨࣻ(1188.3)
        .ㅤࣹࣳࣷ(153.2928)
        .ㅤ࣯ࣴ࣪(17.16)
        .ㅤࣱࣳࣥ(57.47)
        .ㅤࣺ࣬ࣾ();
    public static final CelestialBody ㅤ࣫ࣼࣴ = ㅤࣦࣵࣥ("proxima_b")
        .ㅤࣦࣵࣥ(Galaxy.ㅤ࣮࣭ࣺ)
        .ㅤࣦࣵࣥ(RLUtils.ad("textures/environment/glacio.png"))
        .ㅤࣦࣵࣥ(0.0485)
        .ㅤࣺ࣬ࣾ(0.4)
        .ㅤ࣮࣭ࣺ(11.186)
        .ㅤࣦࣨࣻ(6492.0)
        .ㅤࣦࣵࣥ()
        .ㅤࣺ࣬ࣾ();
    public static final CelestialBody ㅤࣱࣾࣧ = ㅤࣦࣵࣥ("barnard_c")
        .ㅤࣦࣵࣥ(Galaxy.ㅤࣦࣨࣻ)
        .ㅤࣦࣵࣥ(GTOCore.id("textures/environment/barnarda_c.png"))
        .ㅤࣦࣵࣥ(0.0274)
        .ㅤࣺ࣬ࣾ(0.7)
        .ㅤ࣮࣭ࣺ(4.1244)
        .ㅤࣦࣨࣻ(4695.0)
        .ㅤࣦࣵࣥ()
        .ㅤࣺ࣬ࣾ();
    public static final CelestialBody ㅤࣰࣶࣷ = ㅤࣦࣵࣥ("sun").ㅤࣺ࣬ࣾ(Galaxy.SOLAR).ㅤࣥࣼࣷ(609.12).ㅤࣱࣳࣥ(7.25).ㅤࣺ࣬ࣾ();
    private final int ㅤࣲ࣮ࣤ;
    final String ㅤࣶࣵࣤ;
    @Nullable
    private final String ㅤࣲࣦࣵ;
    @Nullable
    private final String ㅤࣶࣾࣷ;
    @Nullable
    private final String ㅤ࣬ࣻࣤ;
    private final Galaxy ㅤࣶࣻࣧ;
    private final ResourceLocation ㅤࣳࣥࣸ;
    @Nullable
    private final CelestialBody ㅤࣺ࣪ࣼ;
    private final double ㅤࣶࣹࣳ;
    private final double ㅤ࣯࣫ࣼ;
    private final double ㅤࣣࣻ࣬;
    private final double ㅤࣩࣨࣴ;
    private final double ㅤ࣮࣮ࣷ;
    private final double ㅤࣲࣹ࣬;
    private final double ㅤࣾࣼࣼ;
    private final double ㅤ࣮ࣩࣳ;
    private final long ㅤࣥࣨࣻ;
    private final double ㅤ࣯ࣸࣨ;
    private final long ㅤࣼࣨࣽ;
    private final long ㅤࣣࣸࣴ;
    private final boolean ㅤࣦࣻࣧ;
    private final boolean ㅤࣲ࣮࣭;
    private final boolean ㅤࣧࣼࣤ;
    private final long ㅤࣰࣹࣳ;
    private final long ㅤࣲࣺ࣬;

    CelestialBody(CelestialBody.ㅤࣩࣸࣻ var1) {
        this.ㅤࣲ࣮ࣤ = ㅤࣩ࣭ࣨ.size();
        this.ㅤࣶࣵࣤ = var1.ㅤࣦࣵࣥ;
        this.ㅤࣲࣦࣵ = var1.ㅤࣺ࣬ࣾ;
        this.ㅤࣶࣾࣷ = var1.ㅤ࣮࣭ࣺ;
        this.ㅤ࣬ࣻࣤ = var1.ㅤࣦࣨࣻ;
        this.ㅤࣺ࣪ࣼ = var1.ㅤࣥࣼࣷ;
        this.ㅤࣶࣻࣧ = this.ㅤࣺ࣪ࣼ != null ? this.ㅤࣺ࣪ࣼ.ㅤࣶࣻࣧ : Objects.requireNonNull(var1.ㅤ࣯ࣴ࣪, this.ㅤࣶࣵࣤ);
        this.ㅤࣳࣥࣸ = Objects.requireNonNull(var1.ㅤࣱࣳࣥ, this.ㅤࣶࣵࣤ);
        this.ㅤࣶࣹࣳ = this.ㅤࣺ࣪ࣼ != null ? this.ㅤࣺ࣪ࣼ.ㅤࣶࣹࣳ : var1.ㅤࣲࣦࣻ;
        this.ㅤ࣯࣫ࣼ = this.ㅤࣺ࣪ࣼ != null ? this.ㅤࣺ࣪ࣼ.ㅤ࣯࣫ࣼ : var1.ㅤ࣭ࣤࣳ;
        this.ㅤࣣࣻ࣬ = this.ㅤࣺ࣪ࣼ != null ? this.ㅤࣺ࣪ࣼ.ㅤࣣࣻ࣬ : var1.ㅤࣰࣥࣳ;
        this.ㅤࣩࣨࣴ = this.ㅤࣺ࣪ࣼ != null ? var1.ㅤࣲ࣯ࣣ : var1.ㅤࣰࣥࣳ;
        this.ㅤ࣮࣮ࣷ = var1.ㅤࣹࣳࣷ;
        this.ㅤࣲࣹ࣬ = var1.ㅤ࣭ࣩࣶ;
        this.ㅤࣾࣼࣼ = Math.toRadians(var1.ㅤࣹࣦ࣪);
        this.ㅤ࣮ࣩࣳ = Math.toRadians(var1.ㅤࣲࣶࣥ);
        this.ㅤࣥࣨࣻ = Math.round(this.ㅤࣶࣹࣳ * 1.495978707E8 * 1969.9927797833934);
        this.ㅤ࣯ࣸࣨ = this.ㅤࣶࣹࣳ > 0.0 ? this.ㅤࣶࣻࣧ.ㅤࣲ࣯ࣣ() / (this.ㅤࣶࣹࣳ * this.ㅤࣶࣹࣳ) : 0.0;
        this.ㅤࣼࣨࣽ = Math.round(this.ㅤࣲࣹ࣬ * 1969.9927797833934);
        double var2 = var1.ㅤ࣮ࣽࣨ ? this.ㅤࣩࣨࣴ : Math.abs(var1.ㅤࣩࣴࣻ) / 24.0;
        this.ㅤࣦࣻࣧ = var1.ㅤࣩࣴࣻ < 0.0;
        this.ㅤࣲ࣮࣭ = var1.ㅤ࣮ࣽࣨ;
        this.ㅤࣧࣼࣤ = var1.ㅤࣹ࣪ࣵ;
        this.ㅤࣣࣸࣴ = Math.round(var2 * 24000.0);
        this.ㅤࣰࣹࣳ = Math.round(this.ㅤࣩࣨࣴ * 24000.0);
        double var4 = var2 > 0.0 ? (this.ㅤࣦࣻࣧ ? -1 : 1) / var2 - (this.ㅤࣣࣻ࣬ > 0.0 ? 1.0 / this.ㅤࣣࣻ࣬ : 0.0) : 0.0;
        this.ㅤࣲࣺ࣬ = var4 == 0.0 ? 0L : Math.round(24000.0 / Math.abs(var4));
    }

    public static CelestialBody.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(String var0) {
        return new CelestialBody.ㅤࣩࣸࣻ(var0);
    }

    public static ObjectList<CelestialBody> all() {
        return ㅤ࣬ࣾࣨ;
    }

    @Override
    public String toString() {
        return this.ㅤࣶࣵࣤ;
    }

    @Generated
    public int ㅤࣺ࣬ࣾ() {
        return this.ㅤࣲ࣮ࣤ;
    }

    @Generated
    public String ㅤ࣮࣭ࣺ() {
        return this.ㅤࣶࣵࣤ;
    }

    @Nullable
    @Generated
    public String ㅤࣦࣨࣻ() {
        return this.ㅤࣲࣦࣵ;
    }

    @Nullable
    @Generated
    public String ㅤ࣯ࣴ࣪() {
        return this.ㅤࣶࣾࣷ;
    }

    @Nullable
    @Generated
    public String ㅤࣱࣳࣥ() {
        return this.ㅤ࣬ࣻࣤ;
    }

    @Generated
    public Galaxy ㅤࣥࣼࣷ() {
        return this.ㅤࣶࣻࣧ;
    }

    @Generated
    public ResourceLocation ㅤࣹࣳࣷ() {
        return this.ㅤࣳࣥࣸ;
    }

    @Nullable
    @Generated
    public CelestialBody ㅤࣲ࣯ࣣ() {
        return this.ㅤࣺ࣪ࣼ;
    }

    @Generated
    public double ㅤࣲࣦࣻ() {
        return this.ㅤࣶࣹࣳ;
    }

    @Generated
    public double ㅤ࣭ࣤࣳ() {
        return this.ㅤ࣯࣫ࣼ;
    }

    @Generated
    public double ㅤࣰࣥࣳ() {
        return this.ㅤࣣࣻ࣬;
    }

    @Generated
    public double ㅤ࣭ࣩࣶ() {
        return this.ㅤࣩࣨࣴ;
    }

    @Generated
    public double ㅤࣹࣦ࣪() {
        return this.ㅤ࣮࣮ࣷ;
    }

    @Generated
    public double ㅤࣲࣶࣥ() {
        return this.ㅤࣲࣹ࣬;
    }

    @Generated
    public double ㅤࣩࣴࣻ() {
        return this.ㅤࣾࣼࣼ;
    }

    @Generated
    public double ㅤ࣮ࣽࣨ() {
        return this.ㅤ࣮ࣩࣳ;
    }

    @Generated
    public long ㅤࣹ࣪ࣵ() {
        return this.ㅤࣥࣨࣻ;
    }

    @Generated
    public double ㅤ࣫ࣼࣴ() {
        return this.ㅤ࣯ࣸࣨ;
    }

    @Generated
    public long ㅤࣱࣾࣧ() {
        return this.ㅤࣼࣨࣽ;
    }

    @Generated
    public long ㅤࣰࣶࣷ() {
        return this.ㅤࣣࣸࣴ;
    }

    @Generated
    public boolean ㅤࣩ࣭ࣨ() {
        return this.ㅤࣦࣻࣧ;
    }

    @Generated
    public boolean ㅤ࣬ࣾࣨ() {
        return this.ㅤࣲ࣮࣭;
    }

    @Generated
    public boolean ㅤࣲ࣮ࣤ() {
        return this.ㅤࣧࣼࣤ;
    }

    @Generated
    public long ㅤࣶࣵࣤ() {
        return this.ㅤࣰࣹࣳ;
    }

    @Generated
    public long ㅤࣲࣦࣵ() {
        return this.ㅤࣲࣺ࣬;
    }

    public static final class ㅤࣩࣸࣻ {
        final String ㅤࣦࣵࣥ;
        String ㅤࣺ࣬ࣾ;
        String ㅤ࣮࣭ࣺ;
        String ㅤࣦࣨࣻ;
        Galaxy ㅤ࣯ࣴ࣪;
        ResourceLocation ㅤࣱࣳࣥ;
        CelestialBody ㅤࣥࣼࣷ;
        double ㅤࣹࣳࣷ;
        double ㅤࣲ࣯ࣣ;
        double ㅤࣲࣦࣻ;
        double ㅤ࣭ࣤࣳ;
        double ㅤࣰࣥࣳ;
        double ㅤ࣭ࣩࣶ;
        double ㅤࣹࣦ࣪;
        double ㅤࣲࣶࣥ;
        double ㅤࣩࣴࣻ;
        boolean ㅤ࣮ࣽࣨ;
        boolean ㅤࣹ࣪ࣵ;

        ㅤࣩࣸࣻ(String var1) {
            this.ㅤࣦࣵࣥ = var1;
        }

        public CelestialBody.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(String var1, String var2, String var3) {
            this.ㅤࣺ࣬ࣾ = var1;
            this.ㅤ࣮࣭ࣺ = var2;
            this.ㅤࣦࣨࣻ = var3;
            return this;
        }

        public CelestialBody.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(Galaxy var1) {
            this.ㅤ࣯ࣴ࣪ = var1;
            return this;
        }

        public CelestialBody.ㅤࣩࣸࣻ ㅤࣺ࣬ࣾ(Galaxy var1) {
            this.ㅤ࣯ࣴ࣪ = var1;
            this.ㅤࣱࣳࣥ = var1.getStar();
            this.ㅤ࣭ࣩࣶ = var1.ㅤࣲࣦࣻ();
            this.ㅤࣹ࣪ࣵ = true;
            return this;
        }

        public CelestialBody.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(ResourceLocation var1) {
            this.ㅤࣱࣳࣥ = var1;
            return this;
        }

        public CelestialBody.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(CelestialBody var1, double var2, double var4) {
            this.ㅤࣥࣼࣷ = var1;
            this.ㅤࣹࣳࣷ = var2;
            this.ㅤࣲ࣯ࣣ = var4;
            return this;
        }

        public CelestialBody.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(double var1) {
            this.ㅤࣲࣦࣻ = var1;
            return this;
        }

        public CelestialBody.ㅤࣩࣸࣻ ㅤࣺ࣬ࣾ(double var1) {
            this.ㅤ࣭ࣤࣳ = var1;
            return this;
        }

        public CelestialBody.ㅤࣩࣸࣻ ㅤ࣮࣭ࣺ(double var1) {
            this.ㅤࣰࣥࣳ = var1;
            return this;
        }

        public CelestialBody.ㅤࣩࣸࣻ ㅤࣦࣨࣻ(double var1) {
            this.ㅤ࣭ࣩࣶ = var1;
            return this;
        }

        public CelestialBody.ㅤࣩࣸࣻ ㅤ࣯ࣴ࣪(double var1) {
            this.ㅤࣹࣦ࣪ = var1;
            return this;
        }

        public CelestialBody.ㅤࣩࣸࣻ ㅤࣱࣳࣥ(double var1) {
            this.ㅤࣲࣶࣥ = var1;
            return this;
        }

        public CelestialBody.ㅤࣩࣸࣻ ㅤࣥࣼࣷ(double var1) {
            this.ㅤࣩࣴࣻ = var1;
            return this;
        }

        public CelestialBody.ㅤࣩࣸࣻ ㅤࣹࣳࣷ(double var1) {
            this.ㅤࣩࣴࣻ = -var1;
            return this;
        }

        public CelestialBody.ㅤࣩࣸࣻ ㅤࣦࣵࣥ() {
            this.ㅤ࣮ࣽࣨ = true;
            return this;
        }

        public CelestialBody ㅤࣺ࣬ࣾ() {
            ObjectListIterator var1 = CelestialBody.ㅤࣩ࣭ࣨ.iterator();

            while (var1.hasNext()) {
                if (((CelestialBody)var1.next()).ㅤࣶࣵࣤ.equals(this.ㅤࣦࣵࣥ)) {
                    throw new IllegalStateException("Duplicate celestial body " + this.ㅤࣦࣵࣥ);
                }
            }

            CelestialBody var3 = new CelestialBody(this);
            CelestialBody.ㅤࣩ࣭ࣨ.add(var3);
            return var3;
        }
    }
}
