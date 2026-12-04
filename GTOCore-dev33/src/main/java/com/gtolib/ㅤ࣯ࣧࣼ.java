package com.gtolib;

import com.gregtechceu.gtceu.api.recipe.GTRecipeDefinition;
import com.gregtechceu.gtceu.api.recipe.GTRecipeType;
import com.gregtechceu.gtceu.api.recipe.RecipeCondition;
import com.gregtechceu.gtceu.api.recipe.content.ChanceBoostFunction;
import com.gregtechceu.gtceu.api.recipe.content.ContentList;
import com.gregtechceu.gtceu.api.recipe.extension.RecipeExtension;
import com.gregtechceu.gtceu.api.registry.GTRegistries;
import com.gregtechceu.gtceu.common.data.GTRecipeDataKeys;
import com.gregtechceu.gtceu.datasynclib.GTDataFixer;
import com.gto.datasynclib.datastream.DataComponentKey;
import com.gto.datasynclib.datastream.DataComponentMap;
import com.gto.datasynclib.datastream.codec.JavaValueOps;
import com.gto.datasynclib.datastream.codec.StreamCodec;
import com.gto.datasynclib.util.ByteBufCodecExtends;
import com.gtocore.api.research.recipe.CatalysisResearchRecipeExtension;
import com.gtocore.api.research.recipe.EnergyResearchRecipeExtension;
import io.netty.handler.codec.DecoderException;
import io.netty.handler.codec.EncoderException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;

final class ㅤ࣯ࣧࣼ {
    private static final int ㅤࣺ࣬ࣾ = 1;
    static final StreamCodec<FriendlyByteBuf, List<GTRecipeDefinition>> ㅤࣦࣵࣥ = StreamCodec.of((var0, var1) -> {
        var0.writeVarInt(1);
        var0.writeVarInt(GTDataFixer.VERSION);
        var0.writeVarInt(var1.size());
        JavaValueOps var2 = JavaValueOps.create(GTDataFixer.VERSION);

        for (GTRecipeDefinition var3 : var1) {
            ㅤࣦࣵࣥ(var0, var3, var2);
        }
    }, var0 -> {
        int var1;
        if ((var1 = var0.readVarInt()) != 1) {
            throw new DecoderException("Unsupported binary recipe version: " + var1);
        }

        if ((var1 = var0.readVarInt()) >= 0 && var1 <= GTDataFixer.VERSION) {
            JavaValueOps var6 = JavaValueOps.create(var1);
            int var2;
            List var3;
            if ((var2 = ㅤࣦࣵࣥ(var0)) == 0) {
                var3 = Collections.emptyList();
            } else if (var2 == 1) {
                var3 = Collections.singletonList(ㅤࣦࣵࣥ(var0, var6));
            } else {
                var3 = new ArrayList(var2);

                for (int var4 = 0; var4 < var2; var4++) {
                    var3.add(ㅤࣦࣵࣥ(var0, var6));
                }
            }

            if (var0.isReadable()) {
                throw new DecoderException("Trailing data in binary recipe file");
            } else {
                return var3;
            }
        } else {
            throw new DecoderException("Unsupported recipe data version: " + var1);
        }
    });

    private ㅤ࣯ࣧࣼ() {
    }

    private static void ㅤࣦࣵࣥ(FriendlyByteBuf var0, GTRecipeDefinition var1, JavaValueOps var2) {
        if (var1.recipeModifiers.length != 0) {
            throw new EncoderException("Recipe modifiers cannot be exported: " + var1.id);
        }

        if (var1.chanceFunction != ChanceBoostFunction.OVERCLOCK && var1.chanceFunction != ChanceBoostFunction.NONE) {
            throw new EncoderException("Custom chance function cannot be exported: " + var1.id);
        }

        ByteBufCodecExtends.RESOURCE_LOCATION_CODEC.encode(var0, var1.recipeType.registryName);
        ByteBufCodecExtends.RESOURCE_LOCATION_CODEC.encode(var0, var1.id);
        var2.writeValue(var1.itemInputs.toData(var2), var0);
        var2.writeValue(var1.itemOutputs.toData(var2), var0);
        var2.writeValue(var1.fluidInputs.toData(var2), var0);
        var2.writeValue(var1.fluidOutputs.toData(var2), var0);
        var1.data.fastForEach((var0x, var1x) -> {
            if (var0x.codec == null || GTRecipeDataKeys.REGISTRY.get(var0x.name) != var0x) {
                throw new EncoderException("Unregistered recipe data: " + var0x.name);
            }
        });
        var2.writeValue(GTRecipeDataKeys.REGISTRY.encode(var2, var1.data), var0);
        ㅤࣦࣵࣥ(var0, var1.recipeExtensions);
        ㅤࣦࣵࣥ(var0, var1.tickRecipeExtensions);
        var0.writeVarInt(var1.conditions.length);
        RecipeCondition[] var6 = var1.conditions;
        int var3 = var1.conditions.length;

        for (int var4 = 0; var4 < var3; var4++) {
            RecipeCondition var5 = var6[var4];
            ㅤࣣࣴࣳ.ㅤࣦࣵࣥ(var0, var5);
        }

        var0.writeBoolean(var1.chanceFunction == ChanceBoostFunction.OVERCLOCK);
        var0.writeLong(var1.eut);
        var0.writeVarInt(var1.tier);
        var0.writeVarInt(var1.duration);
        var0.writeVarInt(var1.priority);
    }

    private static GTRecipeDefinition ㅤࣦࣵࣥ(FriendlyByteBuf var0, JavaValueOps var1) {
        ResourceLocation var2 = (ResourceLocation)ByteBufCodecExtends.RESOURCE_LOCATION_CODEC.decode(var0);
        GTRecipeType var3;
        if ((var3 = (GTRecipeType)GTRegistries.RECIPE_TYPES.get(var2)) == null) {
            throw new DecoderException("Unknown recipe type: " + var2);
        }

        var2 = (ResourceLocation)ByteBufCodecExtends.RESOURCE_LOCATION_CODEC.decode(var0);
        ContentList var4 = ㅤࣺ࣬ࣾ(var0, var1);
        ContentList var5 = ㅤࣺ࣬ࣾ(var0, var1);
        ContentList var6 = ㅤࣺ࣬ࣾ(var0, var1);
        ContentList var7 = ㅤࣺ࣬ࣾ(var0, var1);
        List var8 = (List)var1.readValue(var0);
        var1.getStringMap(var8).forEach((var0x, var1x) -> {
            if ((var1x = (DataComponentKey)GTRecipeDataKeys.REGISTRY.get(var0x)) == null || var1x.codec == null) {
                throw new DecoderException("Unknown recipe data: " + var0x);
            }
        });
        DataComponentMap var17 = GTRecipeDataKeys.REGISTRY.decode(var1, var8);
        var8 = ㅤࣦࣵࣥ(var0, false);
        List var9 = ㅤࣦࣵࣥ(var0, true);
        int var10;
        List var11 = (var10 = ㅤࣦࣵࣥ(var0)) == 0 ? Collections.emptyList() : new ArrayList(var10);

        for (int var12 = 0; var12 < var10; var12++) {
            var11.add(ㅤࣣࣴࣳ.ㅤࣦࣵࣥ(var0, var2, var3));
        }

        ChanceBoostFunction var21 = var0.readBoolean() ? ChanceBoostFunction.OVERCLOCK : ChanceBoostFunction.NONE;
        long var14 = var0.readLong();
        var10 = var0.readVarInt();
        int var13 = var0.readVarInt();
        int var16 = var0.readVarInt();
        if (var13 <= 0) {
            throw new DecoderException("Invalid recipe duration: " + var2);
        } else {
            return new GTRecipeDefinition(
                true,
                var3,
                var3.getCategory(),
                var2,
                var4,
                var5,
                var6,
                var7,
                Collections.emptyList(),
                var11,
                var8,
                var9,
                var17,
                var21,
                var14,
                var10,
                var13,
                var16
            );
        }
    }

    private static ContentList ㅤࣺ࣬ࣾ(FriendlyByteBuf var0, JavaValueOps var1) {
        ContentList var2;
        Object var3;
        if ((var2 = ContentList.fromData(var3 = var1.readValue(var0), var1)).size() * 5 != var1.getList(var3).size()) {
            throw new DecoderException("Unknown ingredient in binary recipe");
        } else {
            return var2;
        }
    }

    private static void ㅤࣦࣵࣥ(FriendlyByteBuf var0, RecipeExtension[] var1) {
        var0.writeVarInt(var1.length);
        int var2 = var1.length;

        for (int var3 = 0; var3 < var2; var3++) {
            RecipeExtension var4;
            if (ㅤࣦࣵࣥ((var4 = var1[var3]).name) != var4) {
                throw new EncoderException("Unregistered recipe extension: " + var4.name);
            }

            var0.writeUtf(var4.name);
        }
    }

    private static List<RecipeExtension> ㅤࣦࣵࣥ(FriendlyByteBuf var0, boolean var1) {
        int var2;
        if ((var2 = ㅤࣦࣵࣥ(var0)) == 0) {
            return Collections.emptyList();
        }

        ArrayList var3 = new ArrayList(var2);

        for (int var4 = 0; var4 < var2; var4++) {
            String var5;
            RecipeExtension var6;
            if ((var6 = ㅤࣦࣵࣥ(var5 = var0.readUtf())) == null || var6.isTick != var1) {
                throw new DecoderException("Unknown recipe extension: " + var5);
            }

            var3.add(var6);
        }

        return var3;
    }

    private static RecipeExtension ㅤࣦࣵࣥ(String var0) {
        Object var10000 = switch (var0) {
            case "energy_research" -> EnergyResearchRecipeExtension.INSTANCE;
            case "catalysis_research" -> CatalysisResearchRecipeExtension.INSTANCE;
            default -> (DataComponentKey)GTRecipeDataKeys.REGISTRY.get(var0);
        };
        Object var3 = var10000;
        RecipeExtension var4;
        return var10000 instanceof RecipeExtension ? (var4 = (RecipeExtension)var3) : null;
    }

    private static int ㅤࣦࣵࣥ(FriendlyByteBuf var0) {
        int var1;
        if ((var1 = var0.readVarInt()) >= 0 && var1 <= var0.readableBytes()) {
            return var1;
        } else {
            throw new DecoderException("Invalid binary recipe collection size: " + var1);
        }
    }
}
