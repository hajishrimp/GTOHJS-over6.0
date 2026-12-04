package com.gtolib.mixin.mc;

import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

@Mixin(value = ResourceLocation.class, priority = 2000)
public class ResourceLocationMixn {
    @Shadow
    @Final
    private String f_135804_;
    @Shadow
    @Final
    private String f_135805_;
    @Unique
    private boolean gtolib$h;
    @Unique
    private int gtolib$hashCode;
    @Unique
    private String gtolib$string;

    @Overwrite
    @Override
    public String toString() {
        if (this.gtolib$string == null) {
            this.gtolib$string = this.f_135804_ + ":" + this.f_135805_;
        }

        return this.gtolib$string;
    }

    @Overwrite(remap = false)
    @Override
    public int hashCode() {
        if (this.gtolib$h) {
            return this.gtolib$hashCode;
        }

        this.gtolib$h = true;
        return this.gtolib$hashCode = 31 * this.f_135804_.hashCode() + this.f_135805_.hashCode();
    }

    @Overwrite(remap = false)
    @Override
    public boolean equals(Object var1) {
        if (this == var1) {
            return true;
        }

        if (!(var1 instanceof ResourceLocation)) {
            return false;
        }

        var1 = var1;
        return this.gtolib$h && var1.gtolib$h && this.gtolib$hashCode != var1.gtolib$hashCode
            ? false
            : this.f_135804_.equals(var1.f_135804_) && this.f_135805_.equals(var1.f_135805_);
    }

    @Overwrite
    private static String m_245413_(String var0, String var1) {
        return var0;
    }

    @Overwrite
    private static String m_245185_(String var0, String var1) {
        return var1;
    }
}
