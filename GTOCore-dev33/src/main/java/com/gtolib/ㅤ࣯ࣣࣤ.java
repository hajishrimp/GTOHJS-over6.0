package com.gtolib;

import appeng.api.stacks.AEFluidKey;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import com.gregtechceu.gtceu.api.data.chemical.ChemicalHelper;
import com.gregtechceu.gtceu.api.data.chemical.material.Material;
import com.gregtechceu.gtceu.api.recipe.content.FluidTagNbtIngredient;
import com.gregtechceu.gtceu.api.recipe.content.KeyIngredient;
import com.gregtechceu.gtceu.utils.FormattingUtil;
import com.gtolib.api.recipe.extension.CatalystRecipeExtension;
import com.gtolib.utils.StringConverter;
import com.gtolib.utils.StringIndex;
import net.minecraft.nbt.CompoundTag;

final class ㅤ࣯ࣣࣤ {
    private ㅤ࣯ࣣࣤ() {
    }

    static void ㅤࣦࣵࣥ(StringBuilder var0, KeyIngredient var1, long var2, boolean var4, int var5, int var6) {
        var1 = ㅤࣦࣵࣥ(var1);
        if (!var4 && CatalystRecipeExtension.ㅤࣦࣵࣥ(var1)) {
            if (var5 != 10000 || var6 != 0) {
                var0.append(".chance(").append(var5).append(").chancePerOverclock(").append(var6).append(")\n");
            }

            if (ㅤࣺ࣬ࣾ(var1) && var2 <= 2147483647L) {
                Material var12 = ChemicalHelper.getMaterialEntry(((AEItemKey)var1.key()).getItem()).material();
                String var13;
                if ((var13 = StringIndex.MATERIAL_MAP.get(var12)) == null) {
                    var13 = "GTOMaterials." + FormattingUtil.lowerUnderscoreToUpperCamel(var12.getName());
                }

                var0.append(".catalyst(").append(var13).append(", ").append(var2).append(")\n");
            } else {
                var0.append(".catalyst(").append(ㅤ࣮࣭ࣺ(var1)).append(", ").append(var2).append("L)\n");
            }

            if (var5 != 10000 || var6 != 0) {
                var0.append(".chance(10000).chancePerOverclock(0)\n");
            }
        } else {
            boolean var7 = var1.isFluid();
            boolean var8 = ㅤࣺ࣬ࣾ(var1) && var2 <= 2147483647L;
            String var9 = (var4 ? ".output" : ".input") + (var7 ? "Fluids(" : "Items(");
            if (var5 == 10000 && var6 == 0) {
                String var11;
                if (var8) {
                    var11 = var7 ? StringConverter.fromFluid(var1, var2, true) : StringConverter.fromItem(var1, var2, 1);
                } else if (!var4 && var1.isItem() && var1.kind() == 2 && StringIndex.ㅤࣺ࣬ࣾ.containsKey(var1.tagKey()) && var2 <= 2147483647L) {
                    var11 = StringConverter.fromItem(var1, var2, 1);
                } else {
                    var11 = ㅤ࣮࣭ࣺ(var1) + ", " + var2 + "L";
                }

                var0.append(var9).append(var11).append(")\n");
            } else if (!var4 && var5 == 0 && var6 == 0) {
                var0.append(var8 && var7 ? ".notConsumableFluid(" : ".notConsumable(")
                    .append(var8 ? ㅤࣦࣵࣥ(var1, var2) : ㅤ࣮࣭ࣺ(var1) + ", " + var2 + "L")
                    .append(")\n");
            } else if (var8 && var5 > 0) {
                var0.append(var4 ? ".chancedOutput(" : ".chancedInput(").append(ㅤࣦࣵࣥ(var1, var2)).append(", ").append(ㅤࣦࣵࣥ(var5, var6)).append(")\n");
            } else {
                var0.append(".chance(")
                    .append(var5)
                    .append(").chancePerOverclock(")
                    .append(var6)
                    .append(")\n")
                    .append(var9)
                    .append(ㅤ࣮࣭ࣺ(var1))
                    .append(", ")
                    .append(var2)
                    .append("L)\n.chance(10000).chancePerOverclock(0)\n");
            }
        }
    }

    private static String ㅤࣦࣵࣥ(int var0, int var1) {
        String var2 = "Chance.of(" + var0 + ")";
        if (var1 > 0) {
            return var2 + ".risePerOverclock(" + var1 + ")";
        } else {
            return var1 < 0 ? var2 + ".dropPerOverclock(" + -var1 + ")" : var2;
        }
    }

    private static boolean ㅤࣺ࣬ࣾ(KeyIngredient var0) {
        if ((var0.kind() == 1 || var0.kind() == 0) && var0.source() == null) {
            Object var2 = var0.key();
            switch (var2) {
                case AEItemKey var5:
                    AEItemKey var4;
                    if (!(var4 = (AEItemKey)var2).hasTag()) {
                        return true;
                    }

                    return false;
                case AEFluidKey var6:
                    AEFluidKey var3;
                    return !(var3 = (AEFluidKey)var2).hasTag();
                case null:
                default:
                    return false;
            }
        } else {
            return false;
        }
    }

    static KeyIngredient ㅤࣦࣵࣥ(KeyIngredient var0) {
        AEItemKey var1;
        AEKey var2;
        if ((var0.kind() == 1 || var0.kind() == 0)
            && var0.source() == null
            && (var2 = var0.key()) instanceof AEItemKey
            && (var1 = (AEItemKey)var2).hasTag()
            && var1.getTag().contains("Damage")) {
            CompoundTag var3;
            return (var3 = ㅤࣦࣵࣥ(var1.getTag())).isEmpty() ? KeyIngredient.item(var1.getItem()) : KeyIngredient.exact(AEItemKey.of(var1.getItem(), var3));
        } else {
            return var0;
        }
    }

    static CompoundTag ㅤࣦࣵࣥ(CompoundTag var0) {
        CompoundTag var1;
        (var1 = var0.copy()).remove("Damage");
        return var1;
    }

    private static String ㅤࣦࣵࣥ(KeyIngredient var0, long var1) {
        if (var0.isItem()) {
            return StringConverter.fromItem(var0, var1, 0);
        }

        String var3 = StringConverter.fromFluid(var0, var1, false);
        return var1 == 1L && var3.startsWith("new FluidStack(") ? var3.substring(0, var3.length() - 1) + ", 1)" : var3;
    }

    private static String ㅤ࣮࣭ࣺ(KeyIngredient var0) {
        if (var0.kind() == 3) {
            return "KeyIngredient.circuit(" + var0.circuitConfiguration() + ")";
        } else if (var0 instanceof FluidTagNbtIngredient var5) {
            return "KeyIngredient.fluidTag(" + ㅤࣦࣨࣻ(var0) + ", RecipeEditorBehavior.parseTemplateTag(" + ㅤࣱࣲ࣮.ㅤࣺ࣬ࣾ(var5.nbt.toString()) + "))";
        } else {
            if (var0.kind() == 2 && var0.tagKey() != null) {
                String var4 = var0.isItem() && StringIndex.ㅤࣺ࣬ࣾ.containsKey(var0.tagKey()) ? StringConverter.fromItem(var0, 1L, 1) : ㅤࣦࣨࣻ(var0);
                return "KeyIngredient." + (var0.isItem() ? "itemTag(" : "fluidTag(") + var4 + ")";
            }

            if (var0.source() != null) {
                return "KeyIngredient.of(Ingredient.fromJson(JsonParser.parseString(" + ㅤࣱࣲ࣮.ㅤࣺ࣬ࣾ(var0.source().toJson().toString()) + ")))";
            }

            if (ㅤࣺ࣬ࣾ(var0)) {
                return var0.isItem() ? "KeyIngredient.item(" + ㅤࣦࣵࣥ(var0, 1L) + ")" : "KeyIngredient.of(" + ㅤࣦࣵࣥ(var0, 1L) + ")";
            }

            AEKey var1;
            AEItemKey var2;
            AEFluidKey var3;
            return (var1 = var0.key()) instanceof AEItemKey
                ? "KeyIngredient.exact(AEItemKey.of(RegistriesUtils.getItemStack("
                    + ㅤࣱࣲ࣮.ㅤࣺ࣬ࣾ((var2 = (AEItemKey)var1).getId().toString())
                    + ", 1, "
                    + ㅤࣱࣲ࣮.ㅤࣺ࣬ࣾ(var2.getTag().toString())
                    + ")))"
                : "KeyIngredient.of(RegistriesUtils.getFluid("
                    + ㅤࣱࣲ࣮.ㅤࣺ࣬ࣾ((var3 = (AEFluidKey)var0.key()).getId().toString())
                    + "), RecipeEditorBehavior.parseTemplateTag("
                    + ㅤࣱࣲ࣮.ㅤࣺ࣬ࣾ(var3.getTag().toString())
                    + "))";
        }
    }

    private static String ㅤࣦࣨࣻ(KeyIngredient var0) {
        return "TagKey.create(Registries."
            + (var0.isItem() ? "ITEM" : "FLUID")
            + ", new ResourceLocation("
            + ㅤࣱࣲ࣮.ㅤࣺ࣬ࣾ(var0.tagKey().location().toString())
            + "))";
    }
}
