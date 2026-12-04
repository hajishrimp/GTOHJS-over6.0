package com.gtolib.utils;

import appeng.api.stacks.AEFluidKey;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import com.gregtechceu.gtceu.api.data.chemical.ChemicalHelper;
import com.gregtechceu.gtceu.api.data.chemical.material.Material;
import com.gregtechceu.gtceu.api.data.chemical.material.properties.FluidProperty;
import com.gregtechceu.gtceu.api.data.chemical.material.properties.PropertyKey;
import com.gregtechceu.gtceu.api.data.tag.TagPrefix;
import com.gregtechceu.gtceu.api.fluids.store.FluidStorageKey;
import com.gtocore.integration.ae.hooks.IAEKeyExtension;
import com.gtolib.api.ae2.stacks.TagPrefixKey;
import com.gtolib.api.ae2.stacks.TagPrefixKeyType;
import java.util.Objects;
import net.minecraft.world.level.material.Fluid;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class AEChemicalHelper {
    @NotNull
    public static TagPrefix ㅤࣦࣵࣥ(AEKey var0) {
        AEItemKey var1;
        return var0 instanceof AEItemKey ? ChemicalHelper.getPrefix((var1 = (AEItemKey)var0).getItem()) : null;
    }

    @Nullable
    public static FluidStorageKey ㅤࣺ࣬ࣾ(AEKey var0) {
        if (var0 instanceof AEFluidKey) {
            Material var1;
            AEFluidKey var3;
            return (var1 = ChemicalHelper.getMaterial((var3 = (AEFluidKey)var0).getFluid())) == null
                ? null
                : FluidStorageKey.allKeys().stream().filter(var2 -> {
                    Fluid var3x;
                    return (var3x = ((FluidProperty)var1.getProperty(PropertyKey.FLUID)).getStorage().get(var2)) != null && var3x.isSame(var3.getFluid());
                }).findFirst().orElse(null);
        } else {
            return null;
        }
    }

    @NotNull
    private static AEItemKey ㅤࣦࣵࣥ(Material var0, @NotNull AEItemKey var1) {
        TagPrefix var2;
        return (var2 = ㅤࣦࣵࣥ(var1)) != null ? Objects.requireNonNullElse(AEItemKey.of(ChemicalHelper.get(var2, var0, 1)), var1) : var1;
    }

    @NotNull
    private static AEFluidKey ㅤࣦࣵࣥ(Material var0, @NotNull AEFluidKey var1) {
        FluidStorageKey var2;
        if ((var2 = ㅤࣺ࣬ࣾ(var1)) != null) {
            Fluid var3;
            return (var3 = ((FluidProperty)var0.getProperty(PropertyKey.FLUID)).getStorage().get(var2)) != null ? AEFluidKey.of(var3) : var1;
        } else {
            return var1;
        }
    }

    @Contract("_, !null -> !null; _, null -> null")
    public static AEKey ㅤࣦࣵࣥ(Material var0, AEKey var1) {
        Object var2 = var1;
        switch (var2) {
            case AEItemKey var6:
                return ㅤࣦࣵࣥ(var0, var6);
            case AEFluidKey var5:
                return ㅤࣦࣵࣥ(var0, var5);
            case TagPrefixKey var7:
                return (var1 = (TagPrefixKey)var2).getFromMaterial(var0);
            case null:
            default:
                return var1;
        }
    }

    @NotNull
    public static Material getMaterial(AEKey var0) {
        return ((IAEKeyExtension)var0).getGtocore$material();
    }

    public static TagPrefixKey getTagPrefixKey(AEKey var0) {
        Object var2 = var0;
        switch (var2) {
            case AEItemKey var8:
                AEItemKey var6;
                TagPrefix var7;
                if ((var7 = ㅤࣦࣵࣥ(var6 = (AEItemKey)var2)) == null) {
                    return null;
                }

                return (TagPrefixKey)TagPrefixKeyType.ㅤࣺ࣬ࣾ.ㅤࣦࣵࣥ(var7);
            case AEFluidKey var9:
                AEFluidKey var4;
                FluidStorageKey var5;
                if ((var5 = ㅤࣺ࣬ࣾ(var4 = (AEFluidKey)var2)) != null) {
                    return (TagPrefixKey)TagPrefixKeyType.ㅤ࣮࣭ࣺ.ㅤࣦࣵࣥ(var5);
                }

                return null;
            case TagPrefixKey var10:
                TagPrefixKey var3;
                return var3 = (TagPrefixKey)var2;
            default:
                return null;
        }
    }

    public static AEKey getKey(TagPrefix var0, Material var1) {
        return AEItemKey.of(ChemicalHelper.get(var0, var1));
    }
}
