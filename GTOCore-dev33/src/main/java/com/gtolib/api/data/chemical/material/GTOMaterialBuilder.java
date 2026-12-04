package com.gtolib.api.data.chemical.material;

import com.gregtechceu.gtceu.api.data.chemical.Element;
import com.gregtechceu.gtceu.api.data.chemical.material.Material;
import com.gregtechceu.gtceu.api.data.chemical.material.Material.Builder;
import com.gregtechceu.gtceu.api.data.chemical.material.info.MaterialFlag;
import com.gregtechceu.gtceu.api.data.chemical.material.info.MaterialIconSet;
import com.gregtechceu.gtceu.api.data.chemical.material.properties.IMaterialProperty;
import com.gregtechceu.gtceu.api.data.chemical.material.properties.PropertyKey;
import com.gregtechceu.gtceu.api.data.chemical.material.properties.BlastProperty.GasTier;
import com.gtolib.GTOCore;
import net.minecraft.world.item.Rarity;

public class GTOMaterialBuilder extends Builder {
    public GTOMaterialBuilder(String var1) {
        super(GTOCore.id(var1));
    }

    public GTOMaterialBuilder ㅤࣦࣵࣥ() {
        return (GTOMaterialBuilder)super.wood();
    }

    public GTOMaterialBuilder ㅤࣺ࣬ࣾ() {
        return (GTOMaterialBuilder)super.fluid();
    }

    public GTOMaterialBuilder ㅤ࣮࣭ࣺ() {
        return (GTOMaterialBuilder)super.liquid();
    }

    public GTOMaterialBuilder ㅤࣦࣨࣻ() {
        return (GTOMaterialBuilder)super.plasma();
    }

    public GTOMaterialBuilder ㅤ࣯ࣴ࣪() {
        return (GTOMaterialBuilder)super.gas();
    }

    public GTOMaterialBuilder ㅤࣱࣳࣥ() {
        return (GTOMaterialBuilder)super.dust();
    }

    public GTOMaterialBuilder ㅤࣥࣼࣷ() {
        return (GTOMaterialBuilder)super.gem();
    }

    public GTOMaterialBuilder ㅤࣹࣳࣷ() {
        return (GTOMaterialBuilder)super.ingot();
    }

    public GTOMaterialBuilder ㅤࣲ࣯ࣣ() {
        return (GTOMaterialBuilder)super.polymer();
    }

    public GTOMaterialBuilder ㅤࣲࣦࣻ() {
        return (GTOMaterialBuilder)super.ore();
    }

    public GTOMaterialBuilder ㅤࣦࣵࣥ(Material... var1) {
        return (GTOMaterialBuilder)super.addOreByproducts(var1);
    }

    public GTOMaterialBuilder ㅤࣦࣵࣥ(int var1) {
        return (GTOMaterialBuilder)super.color(var1);
    }

    public GTOMaterialBuilder ㅤࣦࣵࣥ(int var1, int var2, int var3) {
        var1 = var1 << 16 | var2 << 8 | var3;
        return (GTOMaterialBuilder)super.color(var1);
    }

    public GTOMaterialBuilder ㅤࣺ࣬ࣾ(int var1) {
        return (GTOMaterialBuilder)super.secondaryColor(var1);
    }

    public GTOMaterialBuilder ㅤࣦࣵࣥ(MaterialIconSet var1) {
        return (GTOMaterialBuilder)super.iconSet(var1);
    }

    public GTOMaterialBuilder ㅤࣦࣵࣥ(Object... var1) {
        return (GTOMaterialBuilder)super.components(var1);
    }

    public GTOMaterialBuilder ㅤࣦࣵࣥ(MaterialFlag... var1) {
        return (GTOMaterialBuilder)super.flags(var1);
    }

    public GTOMaterialBuilder ㅤࣦࣵࣥ(Element var1) {
        return (GTOMaterialBuilder)super.element(var1);
    }

    public GTOMaterialBuilder ㅤࣦࣵࣥ(int var1, GasTier var2) {
        return (GTOMaterialBuilder)super.blastTemp(var1, var2);
    }

    public GTOMaterialBuilder ㅤࣦࣵࣥ(int var1, GasTier var2, int var3) {
        return (GTOMaterialBuilder)super.blastTemp(var1, var2, var3);
    }

    public GTOMaterialBuilder ㅤࣦࣵࣥ(int var1, GasTier var2, int var3, int var4) {
        return (GTOMaterialBuilder)super.blastTemp(var1, var2, var3, var4);
    }

    public GTOMaterialBuilder ㅤ࣮࣭ࣺ(int var1) {
        return (GTOMaterialBuilder)super.blast(var1);
    }

    public GTOMaterialBuilder ㅤࣦࣵࣥ(long var1, int var3, int var4, boolean var5) {
        return (GTOMaterialBuilder)super.cableProperties(var1, var3, var4, var5);
    }

    public GTOMaterialBuilder ㅤࣦࣵࣥ(String var1) {
        return (GTOMaterialBuilder)super.lang(var1);
    }

    public GTOMaterialBuilder ㅤࣦࣵࣥ(String var1, String var2) {
        return (GTOMaterialBuilder)super.lang(var1, var2);
    }

    public <T extends IMaterialProperty> GTOMaterialBuilder ㅤࣦࣵࣥ(PropertyKey<T> var1, T var2) {
        return (GTOMaterialBuilder)super.property(var1, var2);
    }

    public GTOMaterialBuilder ㅤࣦࣵࣥ(Rarity var1) {
        if (var1 != null) {
            this.ㅤࣦࣵࣥ(GTOPropertyKeys.ㅤࣦࣵࣥ, new GTOPropertyKeys.ㅤ࣯ࣩࣥ(var1));
        }

        return this;
    }

    public GTOMaterialBuilder ㅤࣦࣵࣥ(boolean var1) {
        if (var1) {
            this.ㅤࣦࣵࣥ(GTOPropertyKeys.ㅤࣺ࣬ࣾ, new GTOPropertyKeys.ㅤࣩࣸࣻ());
        }

        return this;
    }

    public GTOMaterialBuilder ㅤࣦࣨࣻ(int var1) {
        if (var1 > 0) {
            this.ㅤࣦࣵࣥ(GTOPropertyKeys.ㅤ࣮࣭ࣺ, new GTOPropertyKeys.ㅤࣩࣶࣤ(var1));
        }

        return this;
    }
}
