package com.gtolib.api.data.chemical.material;

import com.gregtechceu.gtceu.api.data.chemical.material.Material;
import com.gregtechceu.gtceu.api.data.chemical.material.properties.IMaterialProperty;
import com.gregtechceu.gtceu.api.data.chemical.material.properties.MaterialProperties;
import com.gregtechceu.gtceu.api.data.chemical.material.properties.PropertyKey;
import java.util.Set;
import net.minecraft.world.item.Rarity;
import org.jetbrains.annotations.Nullable;

public final class GTOPropertyKeys {
    public static final PropertyKey<GTOPropertyKeys.ㅤ࣯ࣩࣥ> ㅤࣦࣵࣥ = new PropertyKey("gto_rarity", GTOPropertyKeys.ㅤ࣯ࣩࣥ.class);
    public static final PropertyKey<GTOPropertyKeys.ㅤࣩࣸࣻ> ㅤࣺ࣬ࣾ = new PropertyKey("gto_glow", GTOPropertyKeys.ㅤࣩࣸࣻ.class);
    public static final PropertyKey<GTOPropertyKeys.ㅤࣩࣶࣤ> ㅤ࣮࣭ࣺ = new PropertyKey("gto_temperature", GTOPropertyKeys.ㅤࣩࣶࣤ.class);
    public static final Set<PropertyKey<?>> ALL = Set.of(ㅤࣦࣵࣥ, ㅤࣺ࣬ࣾ, ㅤ࣮࣭ࣺ);

    private GTOPropertyKeys() {
    }

    @Nullable
    public static Rarity rarity(Material var0) {
        GTOPropertyKeys.ㅤ࣯ࣩࣥ var1;
        return (var1 = (GTOPropertyKeys.ㅤ࣯ࣩࣥ)var0.getProperty(ㅤࣦࣵࣥ)) == null ? null : var1.ㅤࣦࣵࣥ;
    }

    public static boolean glow(Material var0) {
        return var0.hasProperty(ㅤࣺ࣬ࣾ);
    }

    public static int temperature(Material var0) {
        GTOPropertyKeys.ㅤࣩࣶࣤ var1;
        return (var1 = (GTOPropertyKeys.ㅤࣩࣶࣤ)var0.getProperty(ㅤ࣮࣭ࣺ)) == null ? 0 : var1.ㅤࣦࣵࣥ;
    }

    public static final class ㅤࣩࣶࣤ implements IMaterialProperty {
        final int ㅤࣦࣵࣥ;

        public ㅤࣩࣶࣤ(int var1) {
            this.ㅤࣦࣵࣥ = var1;
        }

        public void verifyProperty(MaterialProperties var1) {
        }
    }

    public static final class ㅤ࣯ࣩࣥ implements IMaterialProperty {
        final Rarity ㅤࣦࣵࣥ;

        public ㅤ࣯ࣩࣥ(Rarity var1) {
            this.ㅤࣦࣵࣥ = var1;
        }

        public void verifyProperty(MaterialProperties var1) {
        }
    }

    public static final class ㅤࣩࣸࣻ implements IMaterialProperty {
        public void verifyProperty(MaterialProperties var1) {
        }
    }
}
