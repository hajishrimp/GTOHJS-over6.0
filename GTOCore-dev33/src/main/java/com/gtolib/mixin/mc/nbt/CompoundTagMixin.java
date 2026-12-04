package com.gtolib.mixin.mc.nbt;

import com.gto.datasynclib.util.holder.IntHolder;
import com.gtolib.ㅤࣲ࣯ࣸ;
import com.llamalad7.mixinextras.sugar.Local;
import java.io.DataInput;
import java.io.IOException;
import java.util.Map;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.NbtAccounter;
import net.minecraft.nbt.Tag;
import net.minecraft.nbt.TagType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(value = CompoundTag.class, priority = 2000)
public abstract class CompoundTagMixin {
    @Shadow
    public Map<String, Tag> f_128329_;

    @Overwrite
    public int m_263179_() {
        IntHolder var1 = new IntHolder(48);
        this.f_128329_.forEach((var1x, var2) -> {
            var1.value = var1.value + 28 + 2 * var1x.length();
            var1.value += 36;
            var1.value = var1.value + var2.sizeInBytes();
        });
        return var1.value;
    }

    @Redirect(
        method = "readNamedTagData",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/nbt/TagType;load(Ljava/io/DataInput;ILnet/minecraft/nbt/NbtAccounter;)Lnet/minecraft/nbt/Tag;")
    )
    private static Tag gtolib$loadNamedTag(TagType<?> var0, DataInput var1, int var2, NbtAccounter var3, @Local(argsOnly = true) String var4) throws IOException {
        return var0 == ListTag.TYPE ? ㅤࣲ࣯ࣸ.ㅤࣦࣵࣥ(var4, var1, var2, var3) : var0.load(var1, var2, var3);
    }
}
