package com.gtolib.utils;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.gto.registrate.providers.DataGenContext;
import com.gto.registrate.providers.RegistrateItemModelProvider;
import net.minecraft.world.item.Item;
import net.minecraftforge.client.model.generators.ItemModelBuilder;
import net.minecraftforge.client.model.generators.ModelFile.UncheckedModelFile;

public final class TintableModelUtils {
    public static <T extends Item> void createTintableModel(DataGenContext<Item, T> var0, RegistrateItemModelProvider var1, String... var2) {
        ㅤࣦࣵࣥ(var0, "item/generated", var1, var2);
    }

    private static <T extends Item> void ㅤࣦࣵࣥ(DataGenContext<Item, T> var0, String var1, RegistrateItemModelProvider var2, String... var3) {
        ItemModelBuilder var6 = (ItemModelBuilder)((ItemModelBuilder)var2.getBuilder(var0.getName())).parent(new UncheckedModelFile(var1));
        JsonArray var7 = new JsonArray();
        JsonObject var4 = var6.toJson();

        for (int var5 = 0; var5 < var3.length; var5++) {
            var6.texture("layer" + var5, var2.modLoc(var3[var5]));
            var7.add(var5);
        }

        var4.add("tintindexes", var7);
    }
}
