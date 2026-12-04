package com.gtolib.utils.register;

import appeng.items.materials.StorageComponentItem;
import com.google.common.collect.ImmutableTable.Builder;
import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.GTValues;
import com.gregtechceu.gtceu.api.data.chemical.material.Material;
import com.gregtechceu.gtceu.api.data.chemical.material.info.MaterialIconSet;
import com.gregtechceu.gtceu.api.data.tag.TagPrefix;
import com.gregtechceu.gtceu.api.data.tag.TagUtil;
import com.gregtechceu.gtceu.api.item.ComponentItem;
import com.gregtechceu.gtceu.api.item.ITagPrefixItem;
import com.gregtechceu.gtceu.api.item.component.ICustomRenderer;
import com.gregtechceu.gtceu.api.item.component.IItemComponent;
import com.gregtechceu.gtceu.api.registry.registrate.GTRegistrate;
import com.gregtechceu.gtceu.api.tooltip.TipRole;
import com.gregtechceu.gtceu.api.tooltip.TipSpec;
import com.gregtechceu.gtceu.common.data.GTItems;
import com.gregtechceu.gtceu.common.item.CoverPlaceBehavior;
import com.gregtechceu.gtceu.common.item.TooltipBehavior;
import com.gregtechceu.gtceu.data.recipe.CustomTags;
import com.gregtechceu.gtceu.utils.FormattingUtil;
import com.gto.fastcollection.fastutil.O2OOpenCacheHashMap;
import com.gto.registrate.Registrate;
import com.gto.registrate.providers.ProviderType;
import com.gto.registrate.util.entry.ItemEntry;
import com.gto.registrate.util.nullness.NonNullBiConsumer;
import com.gto.registrate.util.nullness.NonNullConsumer;
import com.gto.registrate.util.nullness.NonNullFunction;
import com.gtocore.api.data.Algae;
import com.gtocore.api.data.material.GTOMaterialIconSet;
import com.gtocore.common.data.GTOCovers;
import com.gtocore.common.item.KineticRotorItem;
import com.gtolib.GTOCore;
import com.gtolib.ㅤࣲ࣬ࣤ;
import com.gtolib.api.GTOValues;
import com.gtolib.api.data.chemical.material.GTOPropertyKeys;
import com.gtolib.api.registries.GTORegistration;
import com.gtolib.api.registries.ItemBuilder;
import java.util.Locale;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.ToIntFunction;
import net.minecraft.ChatFormatting;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item.Properties;
import org.jetbrains.annotations.NotNull;

public final class ItemRegisterUtils {
    public static final Map<String, String> LANG = GTCEu.isDataGen() ? new O2OOpenCacheHashMap() : null;

    private ItemRegisterUtils() {
    }

    @NotNull
    public static <T extends Item> ItemBuilder<T, Registrate> item(String var0, String var1, NonNullFunction<Properties, T> var2) {
        if (LANG != null) {
            if (LANG.containsKey(var0)) {
                GTOCore.LOGGER.error("Repetitive Key: {}", var0);
                throw new IllegalStateException();
            }

            if (LANG.containsValue(var1)) {
                GTOCore.LOGGER.error("Repetitive Value: {}", var1);
                throw new IllegalStateException();
            }

            LANG.put(var0, var1);
        }

        return GTORegistration.GTO.ㅤࣺ࣬ࣾ(var0, var2);
    }

    @NotNull
    public static ItemBuilder<Item, Registrate> ㅤࣦࣵࣥ(String var0, String var1) {
        return item(var0, var1, Item::new);
    }

    public static void generateMaterialItem(GTRegistrate var0, TagPrefix var1, Material var2, Builder<TagPrefix, Material, ItemEntry<Item>> var3) {
        MaterialIconSet var4;
        GTOMaterialIconSet var5;
        var3.put(
            var1,
            var2,
            ((com.gto.registrate.builders.ItemBuilder)((com.gto.registrate.builders.ItemBuilder)((com.gto.registrate.builders.ItemBuilder)var0.item(
                                var1.idPattern().formatted(var2.getName()), var2x -> var1.itemConstructor().create(var2x, var1, var2)
                            )
                            .setData(ProviderType.LANG, NonNullBiConsumer.noop()))
                        .transform(GTItems.unificationItem(var1, var2)))
                    .properties(var2x -> {
                        var2x.stacksTo(var1.maxStackSize() == 1 ? 1 : 64);
                        ToIntFunction var3x;
                        int var4x;
                        if ((var3x = var1.getMaxDamageProvider()) != null && (var4x = var3x.applyAsInt(var2)) > 0) {
                            var2x.durability(var4x);
                        }

                        Rarity var5x;
                        if ((var5x = GTOPropertyKeys.rarity(var2)) != null) {
                            var2x.rarity(var5x);
                        }

                        return var2x;
                    })
                    .model(
                        (var4 = var2.getMaterialIconSet()) instanceof GTOMaterialIconSet
                            ? (var5 = (GTOMaterialIconSet)var4).getModelProvider().create(var1, var2)
                            : NonNullBiConsumer.noop()
                    )
                    .color(() -> () -> ITagPrefixItem.tintColor(var2))
                    .onRegister(GTItems::cauldronInteraction))
                .register()
        );
    }

    public static ItemEntry<StorageComponentItem> ㅤࣦࣵࣥ(int var0) {
        return item("cell_component_" + var0 + "m", var0 + "M ME\u5b58\u50a8\u7ec4\u4ef6", var1 -> new StorageComponentItem(var1, var0 << 10)).register();
    }

    public static ItemEntry<ComponentItem> ㅤࣺ࣬ࣾ(int var0) {
        return ((com.gto.registrate.builders.ItemBuilder)item(
                    GTValues.VN[14].toLowerCase(Locale.ROOT) + "_" + (var0 == 1 ? "" : var0 + "a_") + "wireless_energy_receive_cover",
                    (var0 == 1 ? "" : var0 + "\u5b89") + GTValues.VN[14] + "\u65e0\u7ebf\u80fd\u6e90\u63a5\u6536\u5668",
                    ComponentItem::create
                )
                .lang(GTValues.VNF[14] + " " + (var0 == 1 ? "" : var0 + "A ") + "Wireless Energy Receive Cover")
                .onRegister(GTItems.attach(new IItemComponent[]{new TooltipBehavior(var1 -> {
                    var1.add(Component.translatable("item.gtmthings.wireless_energy_receive_cover.tooltip.1"));
                    var1.add(Component.translatable("item.gtmthings.wireless_energy_receive_cover.tooltip.2"));
                    var1.add(Component.translatable("item.gtmthings.wireless_energy_receive_cover.tooltip.3", new Object[]{GTValues.V[14] * var0}));
                }), new CoverPlaceBehavior(var0 == 1 ? GTOCovers.MAX_WIRELESS_ENERGY_RECEIVE : GTOCovers.MAX_WIRELESS_ENERGY_RECEIVE_4A)})))
            .register();
    }

    public static <T extends ComponentItem> NonNullConsumer<T> ㅤࣦࣵࣥ(ICustomRenderer var0) {
        return !GTCEu.isClientSide() ? NonNullConsumer.noop() : var1 -> var1.attachComponents(var0);
    }

    public static ItemEntry<KineticRotorItem> ㅤࣦࣵࣥ(String var0, String var1, int var2, int var3, int var4, int var5) {
        return item(var0, var1 + "\u52a8\u529b\u8f6c\u5b50", var4x -> new KineticRotorItem(var4x, var2, var3, var4, var5)).register();
    }

    public static ItemEntry<Item>[] ㅤࣦࣵࣥ(String var0, String var1, int[] var2, Function<Integer, Component> var3) {
        ItemEntry[] var4 = new ItemEntry[GTValues.TIER_COUNT];

        for (int var7 : var2) {
            ItemEntry var8 = item(var0 + "_" + GTValues.VN[var7].toLowerCase(), GTOValues.ㅤ࣯ࣸࣨ[var7] + var1, Item::new)
                .ㅤࣦࣵࣥ(
                    TipSpec.builder()
                        .lines(
                            var3x -> var3x.feature(Component.translatable("gtocore.tooltip.item." + var0).withStyle(ChatFormatting.GRAY))
                                .dynamic(TipRole.PLAIN, () -> (Component)var3.apply(var7))
                        )
                        .build()
                )
                .model(NonNullBiConsumer.noop())
                .lang(GTValues.VOLTAGE_NAMES[var7] + " " + FormattingUtil.toEnglishName(var0))
                .tag(new TagKey[]{CustomTags.CIRCUITS_ARRAY[var7]})
                .register();
            var4[var7] = var8;
        }

        return var4;
    }

    public static ItemEntry<Item> ㅤࣦࣵࣥ(String var0, String var1, TagKey<Item> var2, Supplier<String> var3) {
        return item(var0, var1, Item::new)
            .ㅤࣦࣵࣥ(ㅤࣦࣵࣥ(TipRole.PLAIN, () -> Component.literal((String)var3.get())))
            .model((var1x, var2x) -> var2x.generated(var1x, new ResourceLocation[]{GTOCore.id("item/circuit/" + var0)}))
            .tag(new TagKey[]{var2})
            .model(NonNullBiConsumer.noop())
            .register();
    }

    public static ItemEntry<Item> ㅤࣺ࣬ࣾ(String var0, String var1) {
        return item(var0 + "_essence", var1 + "\u7cbe\u534e", Item::new)
            .model((var1x, var2) -> var2.generated(var1x, new ResourceLocation[]{GTOCore.id("item/essence/" + var0)}))
            .tag(new TagKey[]{TagUtil.optionalTag(BuiltInRegistries.ITEM, GTOCore.id("vein_essence"))})
            .register();
    }

    public static ItemEntry<Item> ㅤࣦࣵࣥ(Algae var0) {
        String var1;
        ItemEntry var2 = item((var1 = var0.en.toLowerCase(Locale.ROOT)) + "_algae", var0.cnFull, Item::new)
            .model((var1x, var2x) -> var2x.generated(var1x, new ResourceLocation[]{GTOCore.id("item/algae/" + var1)}))
            .tag(new TagKey[]{TagUtil.optionalTag(BuiltInRegistries.ITEM, GTOCore.id("algae"))})
            .register();
        var0.itemSupplier = var2;
        return var2;
    }

    public static ItemEntry<Item> ㅤࣺ࣬ࣾ(Algae var0) {
        return item(var0.en.toLowerCase(Locale.ROOT) + "_algae_fiber", var0.cnFull + "\u7ea4\u7ef4", Item::new)
            .tag(new TagKey[]{TagUtil.optionalTag(BuiltInRegistries.ITEM, GTOCore.id("algae_fiber"))})
            .register();
    }

    public static ItemEntry<Item> ㅤ࣮࣭ࣺ(String var0, String var1) {
        return item(var0, var1, Item::new).model(NonNullBiConsumer.noop()).register();
    }

    public static ItemEntry<Item> ㅤࣦࣨࣻ(String var0, String var1) {
        return item(var0, var1, Item::new).register();
    }

    public static ItemEntry<Item> ㅤࣦࣵࣥ(String var0, String var1, String var2) {
        return item(var0, var1, Item::new).model((var1x, var2x) -> var2x.generated(var1x, new ResourceLocation[]{GTOCore.id("item/" + var2)})).register();
    }

    public static ItemEntry<Item> ㅤࣺ࣬ࣾ(String var0, String var1, String var2) {
        return item(var0, var2, Item::new).lang(var1).register();
    }

    public static ItemEntry<Item> ㅤࣦࣵࣥ(String var0, String var1, Supplier<Component> var2) {
        return item(var0, var1, Item::new).ㅤࣦࣵࣥ(ㅤࣦࣵࣥ(TipRole.PLAIN, var2)).register();
    }

    public static IItemComponent getRecipeEditor() {
        return ㅤࣲ࣬ࣤ.ㅤࣦࣵࣥ;
    }

    private static TipSpec ㅤࣦࣵࣥ(TipRole var0, Supplier<Component> var1) {
        return TipSpec.builder().lines(var2 -> var2.dynamic(var0, var1)).build();
    }
}
