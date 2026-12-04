package com.gtolib.mixin.mc;

import it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet;
import java.util.Collection;
import java.util.Set;
import net.minecraft.core.Holder.Reference;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(value = Reference.class, priority = 2000)
public class ReferenceMixin {
    @Shadow
    public Set f_205749_;

    @Overwrite
    public void m_205769_(Collection var1) {
        this.f_205749_ = new ReferenceOpenHashSet(var1);
    }
}
