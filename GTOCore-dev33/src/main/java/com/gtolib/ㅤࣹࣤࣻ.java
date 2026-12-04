package com.gtolib;

import com.gto.datasynclib.datastream.codec.StreamCodec;
import com.gto.datasynclib.util.DiskByteBufCodecs;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public final class ㅤࣹࣤࣻ {
    public static final StreamCodec<FriendlyByteBuf, Item> ㅤࣦࣵࣥ = DiskByteBufCodecs.ITEM;
    public static final StreamCodec<FriendlyByteBuf, ItemStack> ㅤࣺ࣬ࣾ = DiskByteBufCodecs.ITEM_STACK;

    private ㅤࣹࣤࣻ() {
    }
}
