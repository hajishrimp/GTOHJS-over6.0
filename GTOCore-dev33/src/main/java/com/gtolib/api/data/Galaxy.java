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

public final class Galaxy {
    static final ObjectArrayList<Galaxy> ㅤ࣯ࣴ࣪;
    private static final ObjectList<Galaxy> ㅤࣱࣳࣥ = ObjectLists.unmodifiable(ㅤ࣯ࣴ࣪ = new ObjectArrayList());
    public static final Galaxy NONE = ㅤࣦࣵࣥ("NONE").ㅤࣦࣵࣥ("\u65e0", "None").ㅤࣦࣵࣥ(RLUtils.ad("solar_system")).ㅤࣦࣵࣥ();
    public static final Galaxy SOLAR = ㅤࣦࣵࣥ("SOLAR")
        .ㅤࣦࣵࣥ("\u592a\u9633\u7cfb", "Solar System")
        .ㅤࣦࣵࣥ(RLUtils.ad("solar_system"))
        .ㅤࣺ࣬ࣾ(RLUtils.ad("textures/environment/sun.png"))
        .ㅤࣦࣵࣥ(-11654)
        .ㅤࣺ࣬ࣾ(695700.0)
        .ㅤࣦࣵࣥ();
    public static final Galaxy ㅤ࣮࣭ࣺ = ㅤࣦࣵࣥ("PROXIMA_CENTAURI")
        .ㅤࣦࣵࣥ("\u6bd4\u90bb\u661f\u7cfb", "Proxima Centauri")
        .ㅤࣦࣵࣥ(RLUtils.ad("proxima_centauri"))
        .ㅤࣺ࣬ࣾ(RLUtils.ad("textures/environment/blue_sun.png"))
        .ㅤࣦࣵࣥ(-7350017)
        .ㅤࣦࣵࣥ(0.00155)
        .ㅤࣺ࣬ࣾ(107280.0)
        .ㅤࣦࣵࣥ();
    public static final Galaxy ㅤࣦࣨࣻ = ㅤࣦࣵࣥ("BARNARDA")
        .ㅤࣦࣵࣥ("\u5df4\u7eb3\u5fb7\u661f\u7cfb", "Barnard's Star")
        .ㅤࣦࣵࣥ(RLUtils.ad("barnarda"))
        .ㅤࣺ࣬ࣾ(GTOCore.id("textures/environment/barnard_star.png"))
        .ㅤࣦࣵࣥ(-33958)
        .ㅤࣦࣵࣥ(0.0035)
        .ㅤࣺ࣬ࣾ(130100.0)
        .ㅤࣦࣵࣥ();
    private final String ㅤࣥࣼࣷ;
    private final String ㅤࣹࣳࣷ;
    private final String ㅤࣲ࣯ࣣ;
    private final String ㅤࣲࣦࣻ;
    private final ResourceLocation ㅤ࣭ࣤࣳ;
    private final ResourceLocation ㅤࣰࣥࣳ;
    private final int ㅤ࣭ࣩࣶ;
    private final double ㅤࣹࣦ࣪;
    private final double ㅤࣲࣶࣥ;

    Galaxy(Galaxy.ㅤࣩࣸࣻ var1) {
        this.ㅤࣥࣼࣷ = var1.ㅤࣦࣵࣥ;
        this.ㅤࣹࣳࣷ = Objects.requireNonNull(var1.ㅤࣺ࣬ࣾ, var1.ㅤࣦࣵࣥ);
        this.ㅤࣲ࣯ࣣ = Objects.requireNonNull(var1.ㅤ࣮࣭ࣺ, var1.ㅤࣦࣵࣥ);
        this.ㅤ࣭ࣤࣳ = Objects.requireNonNull(var1.ㅤࣦࣨࣻ, var1.ㅤࣦࣵࣥ);
        this.ㅤࣲࣦࣻ = "gtolib.galaxy.name." + var1.ㅤࣦࣵࣥ;
        this.ㅤࣰࣥࣳ = var1.ㅤ࣯ࣴ࣪ != null ? var1.ㅤ࣯ࣴ࣪ : RLUtils.ad("textures/environment/sun.png");
        this.ㅤ࣭ࣩࣶ = var1.ㅤࣱࣳࣥ;
        this.ㅤࣹࣦ࣪ = var1.ㅤࣥࣼࣷ;
        this.ㅤࣲࣶࣥ = var1.ㅤࣹࣳࣷ;
    }

    public static Galaxy.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(String var0) {
        return new Galaxy.ㅤࣩࣸࣻ(var0);
    }

    public static ObjectList<Galaxy> all() {
        return ㅤࣱࣳࣥ;
    }

    @Nullable
    public static Galaxy get(String var0) {
        ObjectListIterator var1 = ㅤ࣯ࣴ࣪.iterator();

        while (var1.hasNext()) {
            Galaxy var2;
            if ((var2 = (Galaxy)var1.next()).ㅤࣥࣼࣷ.equals(var0)) {
                return var2;
            }
        }

        return null;
    }

    @Override
    public String toString() {
        return this.ㅤࣥࣼࣷ;
    }

    @Generated
    public String ㅤࣺ࣬ࣾ() {
        return this.ㅤࣥࣼࣷ;
    }

    @Generated
    public String ㅤ࣮࣭ࣺ() {
        return this.ㅤࣹࣳࣷ;
    }

    @Generated
    public String ㅤࣦࣨࣻ() {
        return this.ㅤࣲ࣯ࣣ;
    }

    @Generated
    public String getTranslationKey() {
        return this.ㅤࣲࣦࣻ;
    }

    @Generated
    public ResourceLocation ㅤࣱࣳࣥ() {
        return this.ㅤ࣭ࣤࣳ;
    }

    @Generated
    public ResourceLocation getStar() {
        return this.ㅤࣰࣥࣳ;
    }

    @Generated
    public int getColor() {
        return this.ㅤ࣭ࣩࣶ;
    }

    @Generated
    public double ㅤࣲ࣯ࣣ() {
        return this.ㅤࣹࣦ࣪;
    }

    @Generated
    public double ㅤࣲࣦࣻ() {
        return this.ㅤࣲࣶࣥ;
    }

    public static final class ㅤࣩࣸࣻ {
        final String ㅤࣦࣵࣥ;
        String ㅤࣺ࣬ࣾ;
        String ㅤ࣮࣭ࣺ;
        ResourceLocation ㅤࣦࣨࣻ;
        ResourceLocation ㅤ࣯ࣴ࣪;
        int ㅤࣱࣳࣥ = -11654;
        double ㅤࣥࣼࣷ = 1.0;
        double ㅤࣹࣳࣷ;

        ㅤࣩࣸࣻ(String var1) {
            this.ㅤࣦࣵࣥ = var1;
        }

        public Galaxy.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(String var1, String var2) {
            this.ㅤࣺ࣬ࣾ = var1;
            this.ㅤ࣮࣭ࣺ = var2;
            return this;
        }

        public Galaxy.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(ResourceLocation var1) {
            this.ㅤࣦࣨࣻ = var1;
            return this;
        }

        public Galaxy.ㅤࣩࣸࣻ ㅤࣺ࣬ࣾ(ResourceLocation var1) {
            this.ㅤ࣯ࣴ࣪ = var1;
            return this;
        }

        public Galaxy.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(int var1) {
            this.ㅤࣱࣳࣥ = var1;
            return this;
        }

        public Galaxy.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(double var1) {
            this.ㅤࣥࣼࣷ = var1;
            return this;
        }

        public Galaxy.ㅤࣩࣸࣻ ㅤࣺ࣬ࣾ(double var1) {
            this.ㅤࣹࣳࣷ = var1;
            return this;
        }

        public Galaxy ㅤࣦࣵࣥ() {
            if (Galaxy.get(this.ㅤࣦࣵࣥ) != null) {
                throw new IllegalStateException("Duplicate galaxy " + this.ㅤࣦࣵࣥ);
            }

            Galaxy var1 = new Galaxy(this);
            Galaxy.ㅤ࣯ࣴ࣪.add(var1);
            return var1;
        }
    }
}
