package com.gtolib.api.emi.stack;

import com.gregtechceu.gtceu.api.data.tag.TagPrefix;
import com.gregtechceu.gtceu.api.fluids.store.FluidStorageKey;
import com.gto.fastcollection.fastutil.O2OOpenCacheHashMap;
import dev.emi.emi.api.stack.EmiStack;
import dev.emi.emi.api.stack.serializer.EmiStackSerializer;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class EmiTagprefixStackSerializer implements EmiStackSerializer<EmiTagprefixStack> {
    private static final O2OOpenCacheHashMap<String, TagPrefix> ㅤࣦࣵࣥ = ㅤࣦࣵࣥ();

    private static O2OOpenCacheHashMap<String, TagPrefix> ㅤࣦࣵࣥ() {
        O2OOpenCacheHashMap var0 = new O2OOpenCacheHashMap(TagPrefix.PREFIXES.size());
        TagPrefix.PREFIXES.forEach((var1, var2) -> var0.putIfAbsent(var2.getLowerCaseName(), var2));
        return var0;
    }

    public String getType() {
        return "tag_prefix";
    }

    @NotNull
    public EmiStack create(@NotNull ResourceLocation var1, @Nullable CompoundTag var2, long var3) {
        String var5;
        if ((var5 = var1.getPath()).startsWith("item/")) {
            String var6 = var5.substring(5);
            TagPrefix var7;
            if ((var7 = (TagPrefix)ㅤࣦࣵࣥ.get(var6)) != null) {
                return new EmiTagprefixStack(var7);
            }
        }

        FluidStorageKey var8;
        return (var8 = FluidStorageKey.getByName(var1)) != null ? new EmiTagprefixStack(var8) : EmiStack.EMPTY;
    }
}
