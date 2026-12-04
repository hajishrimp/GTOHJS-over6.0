package com.gtolib.api.player;

import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectList;
import it.unimi.dsi.fastutil.objects.ObjectLists;
import java.util.Objects;
import lombok.Generated;
import org.jetbrains.annotations.Nullable;

public final class OrganTier {
    static final ObjectArrayList<OrganTier> ㅤࣱࣳࣥ;
    private static final ObjectList<OrganTier> ㅤࣥࣼࣷ = ObjectLists.unmodifiable(ㅤࣱࣳࣥ = new ObjectArrayList());
    public static final OrganTier SPROUT = ㅤࣦࣵࣥ(0).ㅤࣦࣵࣥ("\u840c\u82bd\u7ea7", "Sprout").ㅤࣦࣵࣥ("gtocore.organ.tier.0").ㅤࣺ࣬ࣾ("tier_0", "tier0").ㅤࣦࣵࣥ();
    public static final OrganTier STANDARD = ㅤࣦࣵࣥ(1)
        .ㅤࣦࣵࣥ("\u6807\u51c6\u7ea7 (I)", "Standard (I)")
        .ㅤࣦࣵࣥ("gtocore.organ.tier.1")
        .ㅤࣺ࣬ࣾ("tier_1", "tier1")
        .ㅤࣦࣵࣥ(2)
        .ㅤࣦࣵࣥ();
    public static final OrganTier REINFORCED = ㅤࣦࣵࣥ(2)
        .ㅤࣦࣵࣥ("\u5f3a\u5316\u7ea7 (II)", "Reinforced (II)")
        .ㅤࣦࣵࣥ("gtocore.organ.tier.2")
        .ㅤࣺ࣬ࣾ("tier_2", "tier2")
        .ㅤࣦࣵࣥ(4)
        .ㅤࣦࣵࣥ();
    public static final OrganTier TACTICAL = ㅤࣦࣵࣥ(3)
        .ㅤࣦࣵࣥ("\u6218\u672f\u7ea7 (III)", "Tactical (III)")
        .ㅤࣦࣵࣥ("gtocore.organ.tier.3")
        .ㅤࣺ࣬ࣾ("tier_3", "tier3")
        .ㅤࣦࣵࣥ(6)
        .ㅤࣦࣵࣥ();
    public static final OrganTier PROTOTYPE = ㅤࣦࣵࣥ(4)
        .ㅤࣦࣵࣥ("\u539f\u578b\u7ea7 (IV)", "Prototype (IV)")
        .ㅤࣦࣵࣥ("gtocore.organ.tier.4")
        .ㅤࣺ࣬ࣾ("tier_4", "tier4")
        .ㅤࣦࣵࣥ(8)
        .ㅤࣦࣵࣥ();
    private final int ㅤࣹࣳࣷ;
    private final String ㅤࣲ࣯ࣣ;
    private final String ㅤࣲࣦࣻ;
    private final String ㅤ࣭ࣤࣳ;
    private final String ㅤࣰࣥࣳ;
    private final String ㅤ࣭ࣩࣶ;
    private final int ㅤࣹࣦ࣪;

    OrganTier(OrganTier.ㅤࣩࣸࣻ var1) {
        this.ㅤࣹࣳࣷ = var1.ㅤࣦࣵࣥ;
        this.ㅤࣲ࣯ࣣ = Objects.requireNonNull(var1.ㅤࣺ࣬ࣾ, "cn");
        this.ㅤࣲࣦࣻ = Objects.requireNonNull(var1.ㅤ࣮࣭ࣺ, "en");
        this.ㅤ࣭ࣤࣳ = Objects.requireNonNull(var1.ㅤࣦࣨࣻ, "translationKey");
        this.ㅤࣰࣥࣳ = Objects.requireNonNull(var1.ㅤ࣯ࣴ࣪, "itemPrefix");
        this.ㅤ࣭ࣩࣶ = Objects.requireNonNull(var1.ㅤࣱࣳࣥ, "texture");
        this.ㅤࣹࣦ࣪ = var1.ㅤࣥࣼࣷ;
    }

    public static OrganTier.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(int var0) {
        return new OrganTier.ㅤࣩࣸࣻ(var0);
    }

    public static ObjectList<OrganTier> all() {
        return ㅤࣥࣼࣷ;
    }

    public boolean atLeast(OrganTier var1) {
        return this.ㅤࣹࣳࣷ >= var1.ㅤࣹࣳࣷ;
    }

    public static boolean ㅤࣦࣵࣥ(@Nullable OrganTier var0, OrganTier var1) {
        return var0 != null && var0.ㅤࣹࣳࣷ >= var1.ㅤࣹࣳࣷ;
    }

    @Nullable
    public static OrganTier ㅤࣺ࣬ࣾ(@Nullable OrganTier var0, @Nullable OrganTier var1) {
        if (var0 == null) {
            return var1;
        } else if (var1 == null) {
            return var0;
        } else {
            return var0.ㅤࣹࣳࣷ >= var1.ㅤࣹࣳࣷ ? var0 : var1;
        }
    }

    public boolean ㅤࣺ࣬ࣾ() {
        return this.ㅤࣹࣦ࣪ >= 0;
    }

    public int ㅤ࣮࣭ࣺ() {
        if (this.ㅤࣹࣦ࣪ < 0) {
            throw new IllegalStateException(this.ㅤࣲࣦࣻ + " organs are not craftable");
        } else {
            return this.ㅤࣹࣦ࣪;
        }
    }

    @Override
    public String toString() {
        return this.ㅤࣲࣦࣻ;
    }

    @Generated
    public int ㅤࣦࣨࣻ() {
        return this.ㅤࣹࣳࣷ;
    }

    @Generated
    public String ㅤ࣯ࣴ࣪() {
        return this.ㅤࣲ࣯ࣣ;
    }

    @Generated
    public String ㅤࣱࣳࣥ() {
        return this.ㅤࣲࣦࣻ;
    }

    @Generated
    public String getTranslationKey() {
        return this.ㅤ࣭ࣤࣳ;
    }

    @Generated
    public String ㅤࣹࣳࣷ() {
        return this.ㅤࣰࣥࣳ;
    }

    @Generated
    public String ㅤࣲ࣯ࣣ() {
        return this.ㅤ࣭ࣩࣶ;
    }

    public static final class ㅤࣩࣸࣻ {
        final int ㅤࣦࣵࣥ;
        String ㅤࣺ࣬ࣾ;
        String ㅤ࣮࣭ࣺ;
        String ㅤࣦࣨࣻ;
        String ㅤ࣯ࣴ࣪;
        String ㅤࣱࣳࣥ;
        int ㅤࣥࣼࣷ = -1;

        ㅤࣩࣸࣻ(int var1) {
            this.ㅤࣦࣵࣥ = var1;
        }

        public OrganTier.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(String var1, String var2) {
            this.ㅤࣺ࣬ࣾ = var1;
            this.ㅤ࣮࣭ࣺ = var2;
            return this;
        }

        public OrganTier.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(String var1) {
            this.ㅤࣦࣨࣻ = var1;
            return this;
        }

        public OrganTier.ㅤࣩࣸࣻ ㅤࣺ࣬ࣾ(String var1, String var2) {
            this.ㅤ࣯ࣴ࣪ = var1;
            this.ㅤࣱࣳࣥ = var2;
            return this;
        }

        public OrganTier.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(int var1) {
            this.ㅤࣥࣼࣷ = var1;
            return this;
        }

        public OrganTier ㅤࣦࣵࣥ() {
            if (this.ㅤࣦࣵࣥ != OrganTier.ㅤࣱࣳࣥ.size()) {
                throw new IllegalStateException("Organ tier " + this.ㅤࣦࣵࣥ + " must be registered as tier " + OrganTier.ㅤࣱࣳࣥ.size());
            }

            OrganTier var1 = new OrganTier(this);
            OrganTier.ㅤࣱࣳࣥ.add(var1);
            return var1;
        }
    }
}
