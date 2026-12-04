package com.gtolib;

import com.gregtechceu.gtceu.api.item.ItemDataComponentKey;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.Nullable;

public record ㅤࣻࣻࣻ(boolean tagMode, @Nullable ResourceLocation block, @Nullable ResourceLocation tag) {
    public static final ItemDataComponentKey<ㅤࣻࣻࣻ, CompoundTag> ㅤࣦࣵࣥ = ItemDataComponentKey.create("gtocore_drone_search", ㅤࣻࣻࣻ::ㅤࣺ࣬ࣾ, ㅤࣻࣻࣻ::ㅤࣦࣵࣥ);
    public static final ㅤࣻࣻࣻ ㅤࣺ࣬ࣾ = new ㅤࣻࣻࣻ(false, null, null);

    public ㅤࣻࣻࣻ(boolean tagMode, ResourceLocation block, ResourceLocation tag) {
        this.tagMode = tagMode;
        this.block = block;
        this.tag = tag;
    }

    public boolean ㅤࣦࣵࣥ() {
        return this.tagMode ? this.tag != null : this.block != null;
    }

    public CompoundTag ㅤࣺ࣬ࣾ() {
        CompoundTag var1 = new CompoundTag();
        if (this.tagMode) {
            var1.putBoolean("tagMode", true);
        }

        if (this.block != null) {
            var1.putString("block", this.block.toString());
        }

        if (this.tag != null) {
            var1.putString("tag", this.tag.toString());
        }

        return var1;
    }

    public static ㅤࣻࣻࣻ ㅤࣦࣵࣥ(CompoundTag var0) {
        return new ㅤࣻࣻࣻ(var0.getBoolean("tagMode"), ㅤࣦࣵࣥ(var0.getString("block")), ㅤࣦࣵࣥ(var0.getString("tag")));
    }

    @Nullable
    private static ResourceLocation ㅤࣦࣵࣥ(String var0) {
        return var0.isEmpty() ? null : ResourceLocation.tryParse(var0);
    }

    public void ㅤࣦࣵࣥ(FriendlyByteBuf var1) {
        var1.writeBoolean(this.tagMode);
        var1.writeUtf(this.block == null ? "" : this.block.toString());
        var1.writeUtf(this.tag == null ? "" : this.tag.toString());
    }

    public static ㅤࣻࣻࣻ ㅤࣺ࣬ࣾ(FriendlyByteBuf var0) {
        return new ㅤࣻࣻࣻ(var0.readBoolean(), ㅤࣦࣵࣥ(var0.readUtf()), ㅤࣦࣵࣥ(var0.readUtf()));
    }
}
