package com.gtolib.utils;

import com.gto.datasynclib.datastream.codec.StreamCodec;
import io.github.nutant.leanobject.TagKeys;
import it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet;
import java.util.Set;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagEntry;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.TagLoader.EntryWithSource;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.Fluid;

public final class TagUtils {
    public static final StreamCodec<FriendlyByteBuf, EntryWithSource> ㅤࣦࣵࣥ = new StreamCodec<FriendlyByteBuf, EntryWithSource>() {
        public void ㅤࣦࣵࣥ(FriendlyByteBuf var1, EntryWithSource var2) {
            RLUtils.ㅤࣦࣵࣥ.encode(var1, var2.entry().getId());
            var1.writeBoolean(var2.entry().isTag());
            var1.writeBoolean(var2.entry().isRequired());
            var1.writeBoolean(var2.remove());
        }

        public EntryWithSource ㅤࣦࣵࣥ(FriendlyByteBuf var1) {
            return new EntryWithSource(
                new TagEntry((ResourceLocation)RLUtils.ㅤࣦࣵࣥ.decode(var1), var1.readBoolean(), var1.readBoolean()), "", var1.readBoolean()
            );
        }
    };
    public static boolean ㅤࣺ࣬ࣾ = true;
    public static Set<Runnable> ㅤ࣮࣭ࣺ = new ReferenceOpenHashSet();

    private TagUtils() {
    }

    public static TagKey<Block> createBlockTag(ResourceLocation var0) {
        return (TagKey<Block>)TagKeys.BLOCK.getCache(var0);
    }

    public static TagKey<Fluid> createFluidTag(ResourceLocation var0) {
        return (TagKey<Fluid>)TagKeys.FLUID.getCache(var0);
    }

    public static TagKey<Item> createItemTag(ResourceLocation var0) {
        return (TagKey<Item>)TagKeys.ITEM.getCache(var0);
    }

    public static TagKey<Item> createItemTag(String var0) {
        return createItemTag(RLUtils.parse(var0));
    }

    public static TagKey<Item> createForgeItemTag(String var0) {
        return createItemTag(RLUtils.fromNamespaceAndPath("forge", var0));
    }

    public static TagKey<Item> createTGItemTag(String var0) {
        return createItemTag(RLUtils.fromNamespaceAndPath("c", var0));
    }
}
