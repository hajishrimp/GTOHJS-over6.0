package com.gtolib.api.emi.stack;

import dev.emi.emi.api.stack.EmiStack;
import dev.emi.emi.api.stack.serializer.EmiStackSerializer;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;

public class EmiSearchTextStackSerializer implements EmiStackSerializer<EmiSearchTextStack> {
    public String getType() {
        return "search_text";
    }

    public EmiStack create(ResourceLocation var1, CompoundTag var2, long var3) {
        return new EmiSearchTextStack(var2.getString("text"));
    }
}
