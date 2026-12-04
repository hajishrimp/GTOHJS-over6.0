package com.gtolib.utils;

import appeng.api.stacks.AEFluidKey;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.data.chemical.ChemicalHelper;
import com.gregtechceu.gtceu.api.data.chemical.material.Material;
import com.gregtechceu.gtceu.api.data.chemical.material.stack.MaterialEntry;
import com.gregtechceu.gtceu.api.recipe.content.KeyIngredient;
import com.gregtechceu.gtceu.api.registry.GTRegistries;
import com.gregtechceu.gtceu.utils.FormattingUtil;
import com.gtocore.api.research.techtree.TechNode;
import com.gtocore.data.techtree.AENodes;
import com.gtocore.data.techtree.BaseNodes;
import com.gtocore.data.techtree.ComponentNodes;
import com.gtocore.data.techtree.EnergyNodes;
import com.gtocore.data.techtree.MachinesNode;
import com.gtocore.data.techtree.NanitesNodes;
import com.gtocore.data.techtree.SpaceNodes;
import it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.material.Fluid;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class StringConverter {
    private StringConverter() {
    }

    @Nullable
    public static String ㅤࣦࣵࣥ(TechNode var0) {
        return !GTCEu.isDev() ? null : (String)StringConverter.ㅤࣩࣸࣻ.ㅤࣦࣵࣥ.get(var0);
    }

    public static String fromItem(KeyIngredient var0, long var1, int var3) {
        if (!var0.isItem()) {
            return null;
        }

        byte var4;
        TagKey var5;
        if ((var4 = var0.kind()) == 2 && (var5 = var0.tagKey()) instanceof TagKey) {
            var5 = var5;
            return StringIndex.ㅤࣺ࣬ࣾ.containsKey(var5) ? StringIndex.ㅤࣺ࣬ࣾ.get(var5) + (var1 > 1L ? ", " + var1 : "") : "TagUtil.createTag(" + ㅤࣦࣵࣥ(var5) + ")";
        }

        AEKey var17;
        if ((var17 = var0.displayKey()) instanceof AEItemKey) {
            AEItemKey var6 = (AEItemKey)var17;
            ItemStack var18 = var6.getReadOnlyStack();
            MaterialEntry var7;
            if (var4 == 1 && (var7 = ChemicalHelper.getMaterialEntry(var18.getItem())) != null) {
                String var16;
                if (StringIndex.MATERIAL_MAP.containsKey(var7.material())) {
                    var16 = StringIndex.MATERIAL_MAP.get(var7.material());
                } else {
                    var16 = "GTOMaterials." + FormattingUtil.lowerUnderscoreToUpperCamel(var7.material().getName());
                }

                String var9;
                if (StringIndex.ㅤࣦࣨࣻ.containsKey(var7.tagPrefix())) {
                    var9 = StringIndex.ㅤࣦࣨࣻ.get(var7.tagPrefix());
                } else {
                    var9 = "GTOTagPrefix." + var7.tagPrefix().name().toUpperCase();
                }

                if (var3 == 2) {
                    return "new MaterialEntry(" + var9 + ", " + var16 + (var1 > 1L ? ", " + var1 : "") + ")";
                } else if (var3 == 1) {
                    return var9 + ", " + var16 + (var1 > 1L ? ", " + var1 : "");
                } else {
                    return var1 > 1L ? "ChemicalHelper.get(" + var9 + ", " + var16 + ", " + var1 + ")" : "ChemicalHelper.getItem(" + var9 + ", " + var16 + ")";
                }
            } else {
                BlockItem var8;
                Item var10;
                if ((var10 = var18.getItem()) instanceof BlockItem
                    && !RegistriesUtils.getIdLocation((var8 = (BlockItem)var10).getBlock()).getNamespace().equals("minecraft")) {
                    if (StringIndex.ㅤ࣯ࣴ࣪.containsKey(var8.getBlock())) {
                        String var15 = StringIndex.ㅤ࣯ࣴ࣪.get(var8.getBlock());
                        if (var3 == 1) {
                            return var15 + ".asItem()" + ㅤࣦࣵࣥ(var1);
                        }

                        return var15 + (var1 > 1L ? ".asStack(" + var1 + ")" : ".asItem()");
                    }

                    if (StringIndex.ㅤࣱࣳࣥ.containsKey(var8.getBlock())) {
                        String var14 = StringIndex.ㅤࣱࣳࣥ.get(var8.getBlock()) + ".asItem()";
                        if (var3 == 1) {
                            return var14 + ㅤࣦࣵࣥ(var1);
                        }

                        if (var1 > 1L) {
                            return "new ItemStack(" + var14 + ㅤࣦࣵࣥ(var1) + ")";
                        }

                        return var14;
                    }
                } else {
                    if (StringIndex.ㅤࣥࣼࣷ.containsKey(var18.getItem())) {
                        String var13 = StringIndex.ㅤࣥࣼࣷ.get(var18.getItem());
                        String var10000;
                        String var10001;
                        if (var3 == 1) {
                            var10000 = var13;
                            var10001 = ㅤࣦࣵࣥ(var1);
                        } else {
                            var10000 = var13;
                            var10001 = var1 > 1L ? ".asStack(" + var1 + ")" : ".asItem()";
                        }

                        return var10000 + var10001;
                    }

                    if (StringIndex.ㅤࣹࣳࣷ.containsKey(var18.getItem())) {
                        String var12 = StringIndex.ㅤࣹࣳࣷ.get(var18.getItem());
                        if (var3 == 1) {
                            return var12 + ㅤࣦࣵࣥ(var1);
                        }

                        if (var1 > 1L) {
                            return "new ItemStack(" + var12 + ㅤࣦࣵࣥ(var1) + ")";
                        }

                        return var12;
                    }

                    if (RegistriesUtils.getIdLocation(var18.getItem()).getNamespace().equals("minecraft")) {
                        String var11 = "Items." + RegistriesUtils.getIdLocation(var18.getItem()).getPath().toUpperCase();
                        if (var3 == 1) {
                            return var11 + ㅤࣦࣵࣥ(var1);
                        }

                        if (var1 > 1L) {
                            return "new ItemStack(" + var11 + ㅤࣦࣵࣥ(var1) + ")";
                        }

                        return var11;
                    }
                }

                if (var3 == 1) {
                    return "\"" + RegistriesUtils.getId(var18) + (var1 > 1L ? "\", " + var1 : "\"");
                } else {
                    return var1 > 1L
                        ? "RegistriesUtils.getItemStack(\"" + RegistriesUtils.getId(var18) + "\", " + var1 + ")"
                        : "RegistriesUtils.getItem(\"" + RegistriesUtils.getId(var18) + "\")";
                }
            }
        } else {
            return null;
        }
    }

    @NotNull
    private static String ㅤࣦࣵࣥ(TagKey<Item> var0) {
        ResourceLocation var3;

        return switch ((var3 = var0.location()).getNamespace()) {
            case "gtocore" -> "GTOCore.id(\"" + var3.getPath() + "\")";
            case "gtceu" -> "GTCEu.id(\"" + var3.getPath() + "\")";
            case "forge" -> "new ResourceLocation(\"forge\", \"" + var3.getPath() + "\")";
            case "minecraft" -> "new ResourceLocation(\"minecraft\", \"" + var3.getPath() + "\")";
            default -> "";
        };
    }

    public static String fromFluid(KeyIngredient var0, long var1, boolean var3) {
        AEKey var9;
        if (var0.isFluid() && (var9 = var0.displayKey()) instanceof AEFluidKey) {
            AEFluidKey var10 = (AEFluidKey)var9;
            Fluid var11;
            ResourceLocation var4 = RegistriesUtils.getIdLocation(var11 = var10.getFluid());
            boolean var5 = false;
            boolean var6 = false;
            boolean var7 = false;
            Material var8;
            if ((var8 = GTRegistries.MATERIALS.parse(var4.toString())) == null
                && var4.toString().contains("_plasma")
                && (var8 = GTRegistries.MATERIALS.parse(var4.toString().replace("_plasma", ""))) != null) {
                var5 = true;
            }

            if (var8 == null && var4.toString().contains("liquid_") && (var8 = GTRegistries.MATERIALS.parse(var4.toString().replace("liquid_", ""))) != null) {
                var6 = true;
            }

            if (var8 == null && var4.toString().contains("molten_") && (var8 = GTRegistries.MATERIALS.parse(var4.toString().replace("molten_", ""))) != null) {
                var7 = true;
            }

            String var13;
            if (var8 != null) {
                String var15 = "";
                if (var5) {
                    var15 = "FluidStorageKeys.PLASMA, ";
                }

                if (var6) {
                    var15 = "FluidStorageKeys.LIQUID, ";
                }

                if (var7) {
                    var15 = "FluidStorageKeys.MOLTEN, ";
                }

                String var12;
                if (StringIndex.MATERIAL_MAP.containsKey(var8)) {
                    var12 = StringIndex.MATERIAL_MAP.get(var8);
                } else {
                    var12 = "GTOMaterials." + FormattingUtil.lowerUnderscoreToUpperCamel(var8.getName());
                }

                var13 = var3 ? var12 + ", " + var15 + var1 : var12 + ".getFluid(" + var15 + var1 + ")";
            } else {
                String var14;
                if ((var14 = StringIndex.ㅤࣲ࣯ࣣ.get(var11)) != null) {
                    var13 = var3 ? var14 + ", " + var1 : "new FluidStack(" + var14 + ㅤࣦࣵࣥ(var1) + ")";
                } else {
                    var13 = "RegistriesUtils.getFluidStack(\"" + var4 + "\", " + var1 + ")";
                }
            }

            return var13;
        } else {
            return null;
        }
    }

    private static String ㅤࣦࣵࣥ(long var0) {
        return var0 > 1L ? ", " + var0 : "";
    }

    static final class ㅤࣩࣸࣻ {
        static final Reference2ObjectOpenHashMap<TechNode, String> ㅤࣦࣵࣥ = new Reference2ObjectOpenHashMap();

        private ㅤࣩࣸࣻ() {
        }

        static {
            Class[] var0;
            int var1 = (
                var0 = new Class[]{
                    BaseNodes.class, AENodes.class, ComponentNodes.class, EnergyNodes.class, MachinesNode.class, NanitesNodes.class, SpaceNodes.class
                }
            ).length;

            for (int var2 = 0; var2 < var1; var2++) {
                Class var3;
                Field[] var4;
                int var5 = (var4 = (var3 = var0[var2]).getFields()).length;

                for (int var6 = 0; var6 < var5; var6++) {
                    Field var7;
                    if (Modifier.isStatic((var7 = var4[var6]).getModifiers())) {
                        try {
                            TechNode var8;
                            if (var7.getType() == TechNode.class && (var8 = (TechNode)var7.get(null)) != null) {
                                ㅤࣦࣵࣥ.putIfAbsent(var8, var3.getSimpleName() + "." + var7.getName());
                            }
                        } catch (IllegalAccessException var9) {
                            throw new IllegalStateException(var9);
                        }
                    }
                }
            }

            Field[] var11;
            var1 = (var11 = ComponentNodes.class.getFields()).length;

            for (int var13 = 0; var13 < var1; var13++) {
                Field var14;
                if (Modifier.isStatic((var14 = var11[var13]).getModifiers()) && var14.getType() == TechNode[].class) {
                    try {
                        TechNode[] var15 = (TechNode[])var14.get(null);

                        for (int var16 = 0; var16 < var15.length; var16++) {
                            if (var15[var16] != null) {
                                ㅤࣦࣵࣥ.putIfAbsent(var15[var16], "ComponentNodes." + var14.getName() + "[" + var16 + "]");
                            }
                        }
                    } catch (IllegalAccessException var10) {
                        throw new IllegalStateException(var10);
                    }
                }
            }
        }
    }
}
