package com.gtolib.api.ae2.stacks;

import appeng.api.stacks.AEFluidKey;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.AEKeyType;
import com.gregtechceu.gtceu.api.data.chemical.ChemicalHelper;
import com.gregtechceu.gtceu.api.data.chemical.material.Material;
import com.gregtechceu.gtceu.api.data.chemical.material.properties.FluidProperty;
import com.gregtechceu.gtceu.api.data.chemical.material.properties.PropertyKey;
import com.gregtechceu.gtceu.api.data.tag.TagPrefix;
import com.gregtechceu.gtceu.api.fluids.store.FluidStorageKey;
import com.gto.datasynclib.util.ByteBufCodecExtends;
import com.gtolib.GTOCore;
import com.gtolib.ㅤࣦ࣫ࣼ;
import com.gtolib.api.annotation.DataGeneratorScanned;
import com.gtolib.api.annotation.language.RegisterLanguage;
import java.util.List;
import lombok.Generated;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.material.Fluid;
import org.jetbrains.annotations.Nullable;

@DataGeneratorScanned
public class TagPrefixKey extends AEKey {
    @RegisterLanguage(cn = "\u5355\u4f4d", en = "Unit")
    static final String ㅤࣦࣵࣥ = "gtocore.aekey.tag_prefix.unit";
    private static final ResourceLocation ㅤࣺ࣬ࣾ = GTOCore.id("tag_prefix");
    private final TagPrefix ㅤ࣮࣭ࣺ;
    private final FluidStorageKey ㅤࣦࣨࣻ;
    private final boolean ㅤ࣯ࣴ࣪;

    TagPrefixKey(TagPrefix var1) {
        this.ㅤ࣮࣭ࣺ = var1;
        this.ㅤࣦࣨࣻ = null;
        this.ㅤ࣯ࣴ࣪ = false;
    }

    TagPrefixKey(FluidStorageKey var1) {
        this.ㅤ࣮࣭ࣺ = null;
        this.ㅤࣦࣨࣻ = var1;
        this.ㅤ࣯ࣴ࣪ = true;
    }

    public static TagPrefixKey ㅤࣦࣵࣥ(TagPrefix var0) {
        return (TagPrefixKey)TagPrefixKeyType.ㅤࣺ࣬ࣾ.ㅤࣦࣵࣥ(var0);
    }

    public AEKeyType getType() {
        return TagPrefixKeyType.TYPE;
    }

    public AEKey dropSecondary() {
        return this;
    }

    public CompoundTag toTag() {
        CompoundTag var1;
        (var1 = new CompoundTag()).putBoolean("isFluid", this.ㅤ࣯ࣴ࣪);
        if (this.ㅤ࣯ࣴ࣪) {
            var1.putString("storageKey", this.ㅤࣦࣨࣻ.getResourceLocation().toString());
        } else {
            var1.putString("prefix", this.ㅤ࣮࣭ࣺ.name);
        }

        return var1;
    }

    public Object getPrimaryKey() {
        return this;
    }

    public ResourceLocation getId() {
        return ㅤࣺ࣬ࣾ;
    }

    public void writeToPacket(FriendlyByteBuf var1) {
        var1.writeBoolean(this.ㅤ࣯ࣴ࣪);
        if (this.ㅤ࣯ࣴ࣪) {
            ByteBufCodecExtends.RESOURCE_LOCATION_CODEC.encode(var1, this.ㅤࣦࣨࣻ.getResourceLocation());
        } else {
            var1.writeUtf(this.ㅤ࣮࣭ࣺ.name);
        }
    }

    protected Component computeDisplayName() {
        return ㅤࣦ࣫ࣼ.ㅤࣦࣵࣥ(this.ㅤ࣯ࣴ࣪, this.ㅤ࣮࣭ࣺ, this.ㅤࣦࣨࣻ);
    }

    public void addDrops(long var1, List<ItemStack> var3, Level var4, BlockPos var5) {
    }

    @Nullable
    public AEKey getFromMaterial(Material var1) {
        if (this.ㅤ࣯ࣴ࣪) {
            FluidProperty var2;
            if ((var2 = (FluidProperty)var1.getProperty(PropertyKey.FLUID)) == null) {
                return null;
            }

            Fluid var3;
            return (var3 = var2.getStorage().get(this.ㅤࣦࣨࣻ)) != null ? AEFluidKey.of(var3) : null;
        } else {
            return AEItemKey.of(ChemicalHelper.get(this.ㅤ࣮࣭ࣺ, var1, 1));
        }
    }

    @Generated
    public TagPrefix ㅤࣦࣵࣥ() {
        return this.ㅤ࣮࣭ࣺ;
    }

    @Generated
    public FluidStorageKey ㅤࣺ࣬ࣾ() {
        return this.ㅤࣦࣨࣻ;
    }

    @Generated
    public boolean ㅤ࣮࣭ࣺ() {
        return this.ㅤ࣯ࣴ࣪;
    }
}
