package com.gtolib.api.ae2;

import appeng.api.crafting.IPatternDetails;
import appeng.api.crafting.PatternDetailsHelper;
import appeng.api.networking.IGrid;
import appeng.api.stacks.AEFluidKey;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.GenericStack;
import appeng.crafting.pattern.AEPatternDecoder;
import appeng.crafting.pattern.AEProcessingPattern;
import appeng.crafting.pattern.ProcessingPatternItem;
import com.gregtechceu.gtceu.api.recipe.GTRecipeDefinition;
import com.gregtechceu.gtceu.api.recipe.content.ContentList;
import com.gregtechceu.gtceu.api.transfer.key.Keys;
import com.gto.fastcollection.cache.WeakValueIdentityHashCache;
import com.gtolib.ㅤࣣࣶࣥ;
import com.gtolib.api.recipe.extension.CatalystRecipeExtension;
import com.hepdd.gtmthings.common.item.VirtualFluidProviderBehavior;
import com.hepdd.gtmthings.common.item.VirtualItemProviderBehavior;
import com.hepdd.gtmthings.common.item.VirtualProviderData;
import com.hepdd.gtmthings.data.CustomItems;
import java.util.ArrayList;
import java.util.function.Function;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.Nullable;

public final class MyPatternDetailsHelper {
    private static final Function<AEItemKey, AEProcessingPattern> ㅤࣦࣵࣥ = AEProcessingPattern::new;
    private static final WeakValueIdentityHashCache<AEItemKey, AEProcessingPattern> ㅤࣺ࣬ࣾ = new WeakValueIdentityHashCache();

    public static AEProcessingPattern decode(AEItemKey var0) {
        return (AEProcessingPattern)ㅤࣺ࣬ࣾ.getCache(var0, ㅤࣦࣵࣥ);
    }

    @Nullable
    public static IPatternDetails decodePattern(ItemStack var0, BlockEntity var1, IGrid var2) {
        if (var0 == null || var0.isEmpty()) {
            return null;
        } else {
            return (IPatternDetails)(var0.getItem() instanceof ProcessingPatternItem
                ? ㅤࣦࣵࣥ(var0.getTag(), var2)
                : AEPatternDecoder.INSTANCE.decodePattern(var0, var1.getLevel(), false));
        }
    }

    public static AEProcessingPattern ㅤࣦࣵࣥ(AEItemKey var0, IGrid var1) {
        return var0 == null ? null : ㅤࣦࣵࣥ(var0.getTag(), var1);
    }

    private static AEProcessingPattern ㅤࣦࣵࣥ(CompoundTag var0, IGrid var1) {
        try {
            if (var0 != null && !var0.isEmpty()) {
                GenericStack[] var7 = ㅤࣣࣶࣥ.ㅤࣦࣵࣥ(var0, var1);
                GenericStack[] var2 = ㅤࣣࣶࣥ.ㅤࣦࣵࣥ(var0);
                ItemStack var8 = PatternDetailsHelper.encodeProcessingPattern(var7, var2);
                Object var4;
                if ((var4 = var0.tags.get("recipe")) instanceof StringTag) {
                    StringTag var5 = (StringTag)var4;
                    var8.getOrCreateTag().put("recipe", var5);
                }

                AEItemKey var6 = AEItemKey.of(var8);
                return (AEProcessingPattern)ㅤࣺ࣬ࣾ.getCache(var6, ㅤࣦࣵࣥ);
            } else {
                return null;
            }
        } catch (Exception var3) {
            return null;
        }
    }

    @Contract("null, _, _ -> null")
    public static AEProcessingPattern convertFromGTRecipe(GTRecipeDefinition var0, int var1, int var2) {
        if (var0 != null && var2 + var1 != 0) {
            ContentList var3 = CatalystRecipeExtension.ㅤࣺ࣬ࣾ(var0);
            ContentList var4 = var0.fluidInputs;
            ContentList var11 = var0.itemOutputs.trimFirst(var1);
            ContentList var10 = var0.fluidOutputs.trimFirst(var2);
            ArrayList var12 = new ArrayList(var3.size() + var4.size());
            ArrayList var5 = new ArrayList();

            for (int var6 = 0; var6 < var3.size(); var6++) {
                int var7;
                AEKey var9;
                if (((var7 = var3.chance(var6)) == 10000 || var7 == 0) && (var9 = var3.ingredient(var6).displayKey()) instanceof AEItemKey) {
                    AEItemKey var8 = (AEItemKey)var9;
                    if (var7 == 10000) {
                        var12.add(new GenericStack(var8, var3.amount(var6)));
                    } else {
                        ItemStack var24;
                        VirtualProviderData.setLocked(
                            var24 = VirtualItemProviderBehavior.setVirtualItem(CustomItems.VIRTUAL_ITEM_PROVIDER.asStack(), var8.toStack()), true
                        );
                        var5.add(new GenericStack(AEItemKey.of(var24), var3.amount(var6)));
                    }
                }
            }

            for (int var15 = 0; var15 < var4.size(); var15++) {
                AEKey var25;
                if (var4.chance(var15) == 10000 && (var25 = var4.ingredient(var15).displayKey()) instanceof AEFluidKey) {
                    AEFluidKey var19 = (AEFluidKey)var25;
                    var12.add(new GenericStack(var19, var4.amount(var15)));
                }
            }

            ArrayList var16 = new ArrayList();

            for (int var17 = 0; var17 < var4.size(); var17++) {
                AEKey var26;
                if (var4.chance(var17) == 0 && (var26 = var4.ingredient(var17).displayKey()) instanceof AEFluidKey) {
                    AEFluidKey var20 = (AEFluidKey)var26;
                    ItemStack var27;
                    VirtualProviderData.setLocked(
                        var27 = VirtualFluidProviderBehavior.setVirtualFluid(
                            CustomItems.VIRTUAL_FLUID_PROVIDER.asStack(), Keys.toFluidStack(var20, var4.amount(var17))
                        ),
                        true
                    );
                    var16.add(new GenericStack(AEItemKey.of(var27), var4.amount(var17)));
                }
            }

            var12.addAll(var5);
            var12.addAll(var16);
            ArrayList var18 = new ArrayList(var11.size() + var10.size());

            for (int var21 = 0; var21 < var11.size(); var21++) {
                AEKey var13;
                if ((var13 = var11.ingredient(var21).displayKey()) instanceof AEItemKey) {
                    AEItemKey var28 = (AEItemKey)var13;
                    var18.add(new GenericStack(var28, var11.amount(var21)));
                }
            }

            for (int var22 = 0; var22 < var10.size(); var22++) {
                AEKey var14;
                if ((var14 = var10.ingredient(var22).displayKey()) instanceof AEFluidKey) {
                    AEFluidKey var29 = (AEFluidKey)var14;
                    var18.add(new GenericStack(var29, var10.amount(var22)));
                }
            }

            if (var18.isEmpty()) {
                return null;
            }

            ItemStack var23 = PatternDetailsHelper.encodeProcessingPattern(var12.toArray(new GenericStack[0]), var18.toArray(new GenericStack[0]));
            return (AEProcessingPattern)ㅤࣺ࣬ࣾ.getCache(AEItemKey.of(var23), ㅤࣦࣵࣥ);
        } else {
            return null;
        }
    }
}
