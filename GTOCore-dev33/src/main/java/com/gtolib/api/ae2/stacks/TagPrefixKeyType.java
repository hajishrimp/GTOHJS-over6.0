package com.gtolib.api.ae2.stacks;

import appeng.api.stacks.AEKey;
import appeng.api.stacks.AEKeyType;
import com.gregtechceu.gtceu.api.data.tag.TagPrefix;
import com.gregtechceu.gtceu.api.fluids.store.FluidStorageKey;
import com.gto.datasynclib.util.ByteBufCodecExtends;
import com.gtolib.GTOCore;
import com.gtolib.ㅤࣲ࣯ࣨ;
import corgitaco.corgilib.shadow.blue.endless.jankson.annotation.Nullable;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

public class TagPrefixKeyType extends AEKeyType {
    public static final AEKeyType TYPE = new TagPrefixKeyType();
    public static final ㅤࣲ࣯ࣨ<TagPrefix, AEKey> ㅤࣺ࣬ࣾ = new ㅤࣲ࣯ࣨ<>(TagPrefixKey::new);
    public static final ㅤࣲ࣯ࣨ<FluidStorageKey, AEKey> ㅤ࣮࣭ࣺ = new ㅤࣲ࣯ࣨ<>(TagPrefixKey::new);

    private TagPrefixKeyType() {
        super(GTOCore.id("key_type"), TagPrefixKey.class, Component.translatable("gtocore.aekey.tag_prefix"));
    }

    @Nullable
    public AEKey readFromPacket(FriendlyByteBuf var1) {
        return var1.readBoolean()
            ? ㅤ࣮࣭ࣺ.ㅤࣦࣵࣥ(FluidStorageKey.getByName((ResourceLocation)ByteBufCodecExtends.RESOURCE_LOCATION_CODEC.decode(var1)))
            : ㅤࣺ࣬ࣾ.ㅤࣦࣵࣥ(TagPrefix.getPrefix(var1.readUtf()));
    }

    @Nullable
    public AEKey loadKeyFromTag(CompoundTag var1) {
        return var1.getBoolean("isFluid")
            ? ㅤ࣮࣭ࣺ.ㅤࣦࣵࣥ(FluidStorageKey.getByName(ResourceLocation.parse(var1.getString("storageKey"))))
            : ㅤࣺ࣬ࣾ.ㅤࣦࣵࣥ(TagPrefix.getPrefix(var1.getString("prefix")));
    }

    @Nullable
    public String getUnitSymbol() {
        return Component.translatable("gtocore.aekey.tag_prefix.unit").getString();
    }
}
