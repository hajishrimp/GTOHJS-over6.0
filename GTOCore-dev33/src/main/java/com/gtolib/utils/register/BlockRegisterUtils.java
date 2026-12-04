package com.gtolib.utils.register;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableTable.Builder;
import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.GTCEuAPI;
import com.gregtechceu.gtceu.api.GTValues;
import com.gregtechceu.gtceu.api.block.ActiveBlock;
import com.gregtechceu.gtceu.api.block.IFusionCasingType;
import com.gregtechceu.gtceu.api.block.MaterialBlock;
import com.gregtechceu.gtceu.api.data.chemical.material.Material;
import com.gregtechceu.gtceu.api.data.tag.TagPrefix;
import com.gregtechceu.gtceu.api.data.tag.TagPrefix.OreType;
import com.gregtechceu.gtceu.api.item.MaterialBlockItem;
import com.gregtechceu.gtceu.api.item.tool.GTToolType;
import com.gregtechceu.gtceu.api.registry.registrate.GTRegistrate;
import com.gregtechceu.gtceu.api.tooltip.StatKind;
import com.gregtechceu.gtceu.api.tooltip.Tips;
import com.gregtechceu.gtceu.common.block.CoilBlock;
import com.gregtechceu.gtceu.common.block.FusionCasingBlock;
import com.gregtechceu.gtceu.common.data.GTBlocks;
import com.gregtechceu.gtceu.common.data.GTModels;
import com.gregtechceu.gtceu.core.mixins.BlockPropertiesAccessor;
import com.gregtechceu.gtceu.data.recipe.CustomTags;
import com.gregtechceu.gtceu.utils.FormattingUtil;
import com.gto.fastcollection.fastutil.O2OOpenCacheHashMap;
import com.gto.registrate.Registrate;
import com.gto.registrate.builders.BlockBuilder;
import com.gto.registrate.providers.DataGenContext;
import com.gto.registrate.providers.ProviderType;
import com.gto.registrate.providers.RegistrateBlockstateProvider;
import com.gto.registrate.util.entry.BlockEntry;
import com.gto.registrate.util.entry.RegistryEntry;
import com.gto.registrate.util.nullness.NonNullBiConsumer;
import com.gto.registrate.util.nullness.NonNullFunction;
import com.gto.registrate.util.nullness.NonNullSupplier;
import com.gtocore.api.data.tag.GTOTagPrefix;
import com.gtocore.common.block.BlockMap;
import com.gtocore.common.block.CleanroomFilterType;
import com.gtocore.common.block.CoilType;
import com.gtocore.common.block.FusionCasings;
import com.gtocore.common.block.MEStorageCoreBlock;
import com.gtocore.common.block.WirelessEnergyTransferUnitBlock;
import com.gtocore.common.block.WirelessEnergyUnitBlock;
import com.gtocore.common.item.WirelessEnergyUnitBlockItem;
import com.gtolib.GTOCore;
import com.gtolib.api.GTOValues;
import com.gtolib.api.lang.GTOAttributes;
import com.gtolib.api.registries.GTORegistration;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet;
import it.unimi.dsi.fastutil.objects.ReferenceSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.GlassBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraftforge.client.model.generators.BlockModelBuilder;
import net.minecraftforge.client.model.generators.ModelBuilder;
import net.minecraftforge.client.model.generators.VariantBlockStateBuilder;
import net.minecraftforge.client.model.generators.ModelFile.ExistingModelFile;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class BlockRegisterUtils {
    public static BlockEntry<Block> REACTOR_CORE;
    public static final Map<String, String> LANG = GTCEu.isDataGen() ? new O2OOpenCacheHashMap() : null;
    private static ReferenceSet<BlockEntry<? extends Block>> ㅤࣦࣨࣻ = new ReferenceOpenHashSet();
    public static Set<Block> ㅤ࣮࣭ࣺ;

    private BlockRegisterUtils() {
    }

    public static void ㅤࣦࣵࣥ(String var0, String var1) {
        if (LANG != null) {
            if (LANG.containsKey(var0)) {
                GTOCore.LOGGER.error("Repetitive Key: {}", var0);
                throw new IllegalStateException();
            }

            LANG.put(var0, var1);
        }
    }

    public static void ㅤࣦࣵࣥ() {
        ㅤ࣮࣭ࣺ = ㅤࣦࣨࣻ.stream().<Block>map(RegistryEntry::get).collect(Collectors.toSet());
        ㅤࣦࣨࣻ = null;
    }

    public static <T extends Block> BlockBuilder<T, Registrate> block(String var0, String var1, NonNullFunction<Properties, T> var2) {
        ㅤࣦࣵࣥ(var0, var1);
        return GTORegistration.GTO.ㅤࣦࣵࣥ(var0, var2);
    }

    public static void registerOreBlock(
        Material var0,
        GTRegistrate var1,
        ImmutableMap<Material, Set<TagPrefix>> var2,
        Set<TagPrefix> var3,
        Builder<TagPrefix, Material, BlockEntry<? extends Block>> var4
    ) {
        float var5 = (float)var0.getMass() / 50.0F;
        float var6 = var0.getBlastTemperature() / 500.0F;
        Iterator var7 = TagPrefix.ORES.entrySet().iterator();

        while (var7.hasNext()) {
            Entry var8;
            TagPrefix var9;
            Set var10;
            if (!((TagPrefix)(var8 = (Entry)var7.next()).getKey()).isIgnored(var0)
                && (
                    (var9 = (TagPrefix)var8.getKey()) == TagPrefix.ore
                        || (var10 = (Set)var2.get(var0)) != null && (var3.contains(var9) || var10.contains(var9))
                )) {
                OreType var12 = (OreType)var8.getValue();
                if (var8.getKey() instanceof GTOTagPrefix) {
                    var1 = GTORegistration.GTO;
                }

                BlockEntry var11 = ((BlockBuilder)((BlockBuilder)((BlockBuilder)((BlockBuilder)var1.block(
                                        "%s%s_ore"
                                            .formatted(var9 != TagPrefix.ore ? FormattingUtil.toLowerCaseUnderscore(var9.name()) + "_" : "", var0.getName()),
                                        var2x -> var9.blockConstructor().create(var2x, var9, var0)
                                    )
                                    .initialProperties(
                                        () -> ((BlockState)var12.stoneType().get()).isAir()
                                            ? Blocks.IRON_ORE
                                            : ((BlockState)var12.stoneType().get()).getBlock()
                                    )
                                    .properties(var3x -> {
                                        Properties var4x;
                                        Properties var10000 = var4x = GTBlocks.copy((Properties)var12.template().get(), var3x).noLootTable();
                                        var10000.destroyTime(((BlockPropertiesAccessor)var10000).getDestroyTime() + var5);
                                        var4x.explosionResistance(((BlockPropertiesAccessor)var4x).getExplosionResistance() + var6);
                                        return var4x;
                                    })
                                    .blockstate(NonNullBiConsumer.noop())
                                    .setData(ProviderType.LANG, NonNullBiConsumer.noop()))
                                .setData(ProviderType.LOOT, NonNullBiConsumer.noop()))
                            .transform(GTBlocks.unificationBlock(var9, var0)))
                        .color(() -> MaterialBlock::tintedColor)
                        .item((var2x, var3x) -> var9.blockItemConstructor().create(var2x, var3x, var9, var0))
                        .model(NonNullBiConsumer.noop())
                        .color(() -> () -> MaterialBlockItem.tintColor(var0))
                        .build())
                    .register();
                var4.put(var9, var0, var11);
            }
        }
    }

    public static BlockEntry<Block> ㅤࣦࣵࣥ(String var0, String var1, ResourceLocation var2, Int2ObjectMap<Supplier<?>> var3, int var4) {
        return ㅤࣦࣵࣥ(var0, null, var1, var2, var3, var4);
    }

    public static BlockEntry<Block> ㅤࣺ࣬ࣾ(String var0, String var1, ResourceLocation var2, Int2ObjectMap<Supplier<?>> var3, int var4) {
        return ㅤࣦࣵࣥ(var0, null, var1, var2, () -> Blocks.IRON_BLOCK, var1x -> new Block(var1x) {
            public void appendHoverText(@NotNull ItemStack var1, @Nullable BlockGetter var2x, @NotNull List<Component> var3x, @NotNull TooltipFlag var4x) {
                BlockRegisterUtils.ㅤࣦࣵࣥ(var3x, var4);
            }
        }, () -> RenderType::cutoutMipped, var3, var4);
    }

    public static void ㅤࣦࣵࣥ(List<Component> var0, int var1) {
        var0.add(Tips.stat(StatKind.TIER, new Object[]{var1}));
        var0.add(Tips.stat(GTOAttributes.ㅤࣹ࣪ࣵ, new Object[]{GTValues.VNF[var1]}));
    }

    public static BlockEntry<Block> ㅤࣦࣵࣥ(String var0, String var1, String var2, ResourceLocation var3, Int2ObjectMap<Supplier<?>> var4, int var5) {
        return ㅤࣦࣵࣥ(var0, var1, var2, var3, () -> Blocks.IRON_BLOCK, var1x -> new Block(var1x) {
            public void appendHoverText(@NotNull ItemStack var1, @Nullable BlockGetter var2x, @NotNull List<Component> var3x, @NotNull TooltipFlag var4x) {
                var3x.add(Tips.stat(StatKind.TIER, new Object[]{var5}));
            }
        }, () -> RenderType::cutoutMipped, var4, var5);
    }

    public static BlockEntry<Block> ㅤࣦࣵࣥ(String var0, String var1, ResourceLocation var2, int var3) {
        return ㅤࣦࣵࣥ(var0, null, var1, var2, var3);
    }

    public static BlockEntry<Block> ㅤࣦࣵࣥ(String var0, String var1, String var2, ResourceLocation var3, int var4) {
        return ㅤࣦࣵࣥ(var0, var1, var2, var3, () -> Blocks.GLASS, var1x -> new GlassBlock(var1x) {
            public void appendHoverText(@NotNull ItemStack var1, @Nullable BlockGetter var2x, @NotNull List<Component> var3x, @NotNull TooltipFlag var4x) {
                super.appendHoverText(var1, var2x, var3x, var4x);
                BlockRegisterUtils.ㅤࣦࣵࣥ(var3x, var4);
            }
        }, () -> RenderType::translucent, BlockMap.GLASSMAP, var4);
    }

    public static BlockEntry<Block> ㅤࣦࣵࣥ(
        String var0,
        String var1,
        String var2,
        ResourceLocation var3,
        NonNullSupplier<? extends Block> var4,
        NonNullFunction<Properties, Block> var5,
        Supplier<Supplier<RenderType>> var6,
        Int2ObjectMap<Supplier<?>> var7,
        int var8
    ) {
        BlockBuilder var9 = (BlockBuilder)block(var0, var2, var5)
            .initialProperties(var4)
            .properties(var0x -> var0x.isValidSpawn((var0xx, var1x, var2x, var3x) -> false))
            .addLayer(var6)
            .blockstate(GTModels.cubeAllModel(var0, var3))
            .tag(new TagKey[]{(TagKey)GTToolType.WRENCH.harvestTags.getFirst(), BlockTags.MINEABLE_WITH_PICKAXE})
            .item(BlockItem::new)
            .build();
        if (var1 != null) {
            var9.lang(var1);
        }

        BlockEntry var10 = var9.register();
        var7.put(var8, var10);
        return var10;
    }

    public static BlockEntry<ActiveBlock> ㅤࣦࣵࣥ(String var0, String var1, String var2) {
        return ㅤࣦࣵࣥ(var0, null, var1, var2);
    }

    public static BlockEntry<ActiveBlock> ㅤࣦࣵࣥ(String var0, String var1, String var2, String var3) {
        BlockBuilder var4 = (BlockBuilder)block(var0, var2, ActiveBlock::new)
            .initialProperties(() -> Blocks.IRON_BLOCK)
            .addLayer(() -> RenderType::cutoutMipped)
            .blockstate(GTModels.createActiveModel(GTOCore.id(var3)))
            .tag(new TagKey[]{(TagKey)GTToolType.WRENCH.harvestTags.getFirst(), BlockTags.MINEABLE_WITH_PICKAXE})
            .item(BlockItem::new)
            .model((var1x, var2x) -> var2x.withExistingParent(var2x.name(var1x), GTOCore.id(var3)))
            .build();
        if (var1 != null) {
            var4.lang(var1);
        }

        return var4.register();
    }

    public static BlockEntry<ActiveBlock> ㅤࣦࣵࣥ(String var0, String var1, String var2, Int2ObjectMap<Supplier<?>> var3, int var4) {
        return ㅤࣦࣵࣥ(var0, null, var1, var2, var3, var4);
    }

    public static BlockEntry<ActiveBlock> ㅤࣦࣵࣥ(String var0, String var1, String var2, String var3, Int2ObjectMap<Supplier<?>> var4, int var5) {
        BlockBuilder var6 = (BlockBuilder)block(var0, var2, var1x -> new ActiveBlock(var1x) {
                public void appendHoverText(@NotNull ItemStack var1, @Nullable BlockGetter var2x, @NotNull List<Component> var3x, @NotNull TooltipFlag var4x) {
                    super.appendHoverText(var1, var2x, var3x, var4x);
                    var3x.add(Tips.stat(StatKind.TIER, new Object[]{var5}));
                }
            })
            .initialProperties(() -> Blocks.IRON_BLOCK)
            .addLayer(() -> RenderType::cutoutMipped)
            .blockstate(GTModels.createActiveModel(GTOCore.id(var3)))
            .tag(new TagKey[]{(TagKey)GTToolType.WRENCH.harvestTags.getFirst(), BlockTags.MINEABLE_WITH_PICKAXE})
            .item(BlockItem::new)
            .model((var1x, var2x) -> var2x.withExistingParent(var2x.name(var1x), GTOCore.id(var3)))
            .build();
        if (var1 != null) {
            var6.lang(var1);
        }

        BlockEntry var7 = var6.register();
        var4.put(var5, var7);
        return var7;
    }

    public static BlockEntry<Block> ㅤࣺ࣬ࣾ() {
        BlockEntry var0 = ((BlockBuilder)block(
                    CleanroomFilterType.FILTER_CASING_LAW.getSerializedName(), "\u7edd\u5bf9\u6d01\u51c0\u8fc7\u6ee4\u5668\u673a\u68b0\u65b9\u5757", Block::new
                )
                .initialProperties(() -> Blocks.IRON_BLOCK)
                .properties(var0x -> var0x.strength(2.0F, 8.0F).sound(SoundType.METAL).isValidSpawn((var0xx, var1, var2, var3) -> false))
                .addLayer(() -> RenderType::solid)
                .blockstate(NonNullBiConsumer.noop())
                .tag(new TagKey[]{(TagKey)GTToolType.WRENCH.harvestTags.getFirst(), CustomTags.TOOL_TIERS[1]})
                .item(BlockItem::new)
                .build())
            .register();
        GTCEuAPI.CLEANROOM_FILTERS.put(CleanroomFilterType.FILTER_CASING_LAW.getCleanroomTier(), var0);
        return var0;
    }

    public static BlockEntry<Block> ㅤࣦࣵࣥ(String var0, String var1, ResourceLocation var2) {
        return ㅤࣦࣵࣥ(var0, null, var1, var2);
    }

    public static BlockEntry<Block> ㅤࣦࣵࣥ(String var0, String var1, String var2, ResourceLocation var3) {
        return ㅤࣦࣵࣥ(var0, var1, var2, GTModels.cubeAllModel(var0, var3), GlassBlock::new, () -> Blocks.GLASS, () -> RenderType::translucent);
    }

    public static BlockEntry<Block> ㅤࣺ࣬ࣾ(String var0, String var1, ResourceLocation var2) {
        return ㅤࣺ࣬ࣾ(var0, null, var1, var2);
    }

    public static BlockEntry<Block> ㅤࣺ࣬ࣾ(String var0, String var1, String var2, ResourceLocation var3) {
        return ㅤࣦࣵࣥ(var0, var1, var2, GTModels.cubeAllModel(var0, var3), Block::new, () -> Blocks.IRON_BLOCK, () -> RenderType::solid);
    }

    public static BlockEntry<Block> ㅤࣺ࣬ࣾ(String var0, String var1) {
        return ㅤࣺ࣬ࣾ(var0, null, var1);
    }

    public static BlockEntry<Block> ㅤࣺ࣬ࣾ(String var0, String var1, String var2) {
        return ㅤࣦࣵࣥ(var0, var1, var2, NonNullBiConsumer.noop(), Block::new, () -> Blocks.IRON_BLOCK, () -> RenderType::solid);
    }

    public static BlockEntry<Block> ㅤࣦࣵࣥ(
        String var0,
        String var1,
        String var2,
        NonNullBiConsumer<DataGenContext<Block, Block>, RegistrateBlockstateProvider> var3,
        Supplier<Supplier<RenderType>> var4
    ) {
        BlockEntry var5 = ㅤࣦࣵࣥ(var0, var1, var2, var3, Block::new, () -> Blocks.IRON_BLOCK, var4);
        ㅤࣦࣨࣻ.add(var5);
        return var5;
    }

    public static BlockEntry<Block> ㅤࣦࣵࣥ(
        String var0,
        String var1,
        NonNullBiConsumer<DataGenContext<Block, Block>, RegistrateBlockstateProvider> var2,
        NonNullFunction<Properties, Block> var3,
        NonNullSupplier<? extends Block> var4,
        Supplier<Supplier<RenderType>> var5
    ) {
        return ㅤࣦࣵࣥ(var0, null, var1, var2, var3, var4, var5);
    }

    public static BlockEntry<Block> ㅤࣦࣵࣥ(
        String var0,
        String var1,
        String var2,
        NonNullBiConsumer<DataGenContext<Block, Block>, RegistrateBlockstateProvider> var3,
        NonNullFunction<Properties, Block> var4,
        NonNullSupplier<? extends Block> var5,
        Supplier<Supplier<RenderType>> var6
    ) {
        BlockBuilder var7 = (BlockBuilder)block(var0, var2, var4)
            .initialProperties(var5)
            .properties(var0x -> var0x.isValidSpawn((var0xx, var1x, var2x, var3x) -> false))
            .addLayer(var6)
            .blockstate(var3)
            .tag(new TagKey[]{(TagKey)GTToolType.WRENCH.harvestTags.getFirst(), BlockTags.MINEABLE_WITH_PICKAXE})
            .item(BlockItem::new)
            .build();
        if (var1 != null) {
            var7.lang(var1);
        }

        return var7.register();
    }

    public static BlockEntry<Block> ㅤ࣮࣭ࣺ(String var0, String var1, ResourceLocation var2) {
        return ㅤ࣮࣭ࣺ(var0, null, var1, var2);
    }

    public static BlockEntry<Block> ㅤ࣮࣭ࣺ(String var0, String var1, String var2, ResourceLocation var3) {
        BlockBuilder var4 = (BlockBuilder)block(var0, var2, Block::new)
            .initialProperties(() -> Blocks.IRON_BLOCK)
            .properties(var0x -> var0x.isValidSpawn((var0xx, var1x, var2x, var3x) -> false))
            .addLayer(() -> RenderType::solid)
            .blockstate(
                (var2x, var3x) -> var3x.simpleBlock(
                    (Block)var2x.getEntry(), var3x.models().cubeBottomTop(var0, var3.withSuffix("/side"), var3.withSuffix("/top"), var3.withSuffix("/top"))
                )
            )
            .tag(new TagKey[]{(TagKey)GTToolType.WRENCH.harvestTags.getFirst(), BlockTags.MINEABLE_WITH_PICKAXE})
            .item(BlockItem::new)
            .build();
        if (var1 != null) {
            var4.lang(var1);
        }

        return var4.register();
    }

    public static BlockEntry<Block> ㅤࣦࣨࣻ(String var0, String var1, ResourceLocation var2) {
        return ((BlockBuilder)block(var0, var1, Block::new)
                .initialProperties(() -> Blocks.STONE)
                .addLayer(() -> RenderType::solid)
                .blockstate(GTModels.cubeAllModel(var0, var2))
                .tag(new TagKey[]{BlockTags.MINEABLE_WITH_PICKAXE})
                .item(BlockItem::new)
                .build())
            .register();
    }

    public static BlockEntry<Block> ㅤ࣯ࣴ࣪(String var0, String var1, ResourceLocation var2) {
        return ((BlockBuilder)block(var0, var1, Block::new)
                .initialProperties(() -> Blocks.SAND)
                .addLayer(() -> RenderType::solid)
                .blockstate(GTModels.cubeAllModel(var0, var2))
                .tag(new TagKey[]{BlockTags.MINEABLE_WITH_SHOVEL})
                .item(BlockItem::new)
                .build())
            .register();
    }

    public static BlockEntry<FusionCasingBlock> ㅤࣦࣵࣥ(IFusionCasingType var0, String var1) {
        return ((BlockBuilder)block(var0.getSerializedName(), var1, var1x -> new FusionCasings(var1x, var0))
                .initialProperties(() -> Blocks.IRON_BLOCK)
                .properties(var0x -> var0x.strength(5.0F, 10.0F).sound(SoundType.METAL))
                .addLayer(() -> RenderType::solid)
                .blockstate(
                    (var1x, var2) -> {
                        ActiveBlock var5 = (ActiveBlock)var1x.getEntry();
                        ExistingModelFile var3 = var2.models().getExistingFile(GTOCore.id(var0.getSerializedName()));
                        ExistingModelFile var4 = var2.models().getExistingFile(GTOCore.id(var0.getSerializedName()).withSuffix("_active"));
                        ((VariantBlockStateBuilder)var2.getVariantBuilder(var5)
                                .partialState()
                                .with(ActiveBlock.ACTIVE, Boolean.FALSE)
                                .modelForState()
                                .modelFile(var3)
                                .addModel())
                            .partialState()
                            .with(ActiveBlock.ACTIVE, Boolean.TRUE)
                            .modelForState()
                            .modelFile(var4)
                            .addModel();
                    }
                )
                .tag(new TagKey[]{(TagKey)GTToolType.WRENCH.harvestTags.getFirst(), CustomTags.TOOL_TIERS[var0.getHarvestLevel()]})
                .item(BlockItem::new)
                .build())
            .register();
    }

    public static BlockEntry<Block> ㅤࣦࣵࣥ(int var0) {
        String var1 = GTValues.VN[var0].toLowerCase(Locale.ROOT);
        String var2 = var0 == 0 ? "0" : GTValues.LVT[var0];
        return ((BlockBuilder)block("%s_hermetic_casing".formatted(var1), "\u5bc6\u5c01\u673a\u68b0\u65b9\u5757 %s".formatted(var2), Block::new)
                .lang("Hermetic Casing %s".formatted(var2))
                .initialProperties(() -> Blocks.IRON_BLOCK)
                .properties(var0x -> var0x.isValidSpawn((var0xx, var1x, var2x, var3) -> false))
                .addLayer(() -> RenderType::cutoutMipped)
                .blockstate(NonNullBiConsumer.noop())
                .tag(new TagKey[]{(TagKey)GTToolType.WRENCH.harvestTags.getFirst(), BlockTags.MINEABLE_WITH_PICKAXE})
                .item(BlockItem::new)
                .build())
            .register();
    }

    public static BlockEntry<CoilBlock> ㅤࣦࣵࣥ(CoilType var0) {
        BlockEntry var1 = ((BlockBuilder)block(
                    "%s_coil_block".formatted(var0.getName()), var0.getCnLang() + "\u7ebf\u5708\u65b9\u5757", var1x -> new CoilBlock(var1x, var0)
                )
                .initialProperties(() -> Blocks.IRON_BLOCK)
                .properties(var0x -> var0x.isValidSpawn((var0xx, var1x, var2, var3) -> false))
                .addLayer(() -> RenderType::cutoutMipped)
                .blockstate(
                    (var1x, var2) -> {
                        ActiveBlock var5 = (ActiveBlock)var1x.getEntry();
                        ExistingModelFile var3 = var2.models().getExistingFile(var0.getTexture());
                        ExistingModelFile var4 = var2.models().getExistingFile(var0.getTexture().withSuffix("_bloom"));
                        ((VariantBlockStateBuilder)var2.getVariantBuilder(var5)
                                .partialState()
                                .with(ActiveBlock.ACTIVE, Boolean.FALSE)
                                .modelForState()
                                .modelFile(var3)
                                .addModel())
                            .partialState()
                            .with(ActiveBlock.ACTIVE, Boolean.TRUE)
                            .modelForState()
                            .modelFile(var4)
                            .addModel();
                    }
                )
                .tag(new TagKey[]{(TagKey)GTToolType.WRENCH.harvestTags.getFirst(), BlockTags.MINEABLE_WITH_PICKAXE})
                .item(BlockItem::new)
                .model((var1x, var2) -> var2.withExistingParent(var2.name(var1x), var0.getTexture()))
                .build())
            .register();
        GTCEuAPI.HEATING_COILS.put(var0, var1);
        if (var0 == CoilType.INFINITY) {
            ㅤࣦࣨࣻ.add(var1);
        }

        return var1;
    }

    public static BlockEntry<WirelessEnergyUnitBlock> ㅤࣺ࣬ࣾ(int var0) {
        String var1;
        String var2;
        return ((BlockBuilder)block(
                    var2 = (var1 = GTValues.VN[var0].toLowerCase(Locale.ROOT)) + "_wireless_energy_unit",
                    GTOValues.VNFR[var0] + "\u65e0\u7ebf\u80fd\u6e90\u5854\u5b58\u50a8\u5355\u5143",
                    var1x -> new WirelessEnergyUnitBlock(var1x, var0)
                )
                .initialProperties(() -> Blocks.IRON_BLOCK)
                .addLayer(() -> RenderType::cutoutMipped)
                .blockstate(
                    (var2x, var3) -> var3.simpleBlock(
                        (Block)var2x.getEntry(), var3.models().cubeAll(var2, GTOCore.id("block/casings/wireless_energy_unit/" + var1))
                    )
                )
                .tag(new TagKey[]{(TagKey)GTToolType.WRENCH.harvestTags.getFirst()})
                .item(WirelessEnergyUnitBlockItem::new)
                .build())
            .lang(GTValues.VN[var0] + " Wireless Energy Tower Storage Unit")
            .register();
    }

    public static BlockEntry<WirelessEnergyTransferUnitBlock> ㅤ࣮࣭ࣺ(int var0) {
        String var1;
        String var2;
        return ((BlockBuilder)block(
                    var2 = (var1 = GTValues.VN[var0].toLowerCase(Locale.ROOT)) + "_wireless_energy_transfer_unit",
                    GTOValues.VNFR[var0] + "\u65e0\u7ebf\u80fd\u6e90\u5854\u4f20\u8f93\u5355\u5143",
                    var1x -> new WirelessEnergyTransferUnitBlock(var1x, var0)
                )
                .initialProperties(() -> Blocks.IRON_BLOCK)
                .addLayer(() -> RenderType::cutoutMipped)
                .blockstate(
                    (var2x, var3) -> var3.simpleBlock(
                        (Block)var2x.getEntry(), var3.models().cubeAll(var2, GTOCore.id("block/casings/wireless_energy_transfer_unit/" + var1))
                    )
                )
                .tag(new TagKey[]{(TagKey)GTToolType.WRENCH.harvestTags.getFirst()})
                .item(WirelessEnergyUnitBlockItem::new)
                .build())
            .lang(GTValues.VN[var0] + " Wireless Energy Tower Transfer Unit")
            .register();
    }

    public static BlockEntry<MEStorageCoreBlock> ㅤࣦࣨࣻ(int var0) {
        String var1;
        String var2;
        return ((BlockBuilder)block(
                    var2 = (var1 = "t" + var0) + "_me_storage_core", "T" + var0 + " ME\u5b58\u50a8\u6838\u5fc3", var1x -> new MEStorageCoreBlock(var1x, var0)
                )
                .lang("T" + var0 + " ME Storage Core")
                .initialProperties(() -> Blocks.IRON_BLOCK)
                .addLayer(() -> RenderType::cutoutMipped)
                .blockstate(
                    (var2x, var3) -> var3.simpleBlock((Block)var2x.getEntry(), var3.models().cubeAll(var2, GTOCore.id("block/casings/me_storage_core/" + var1)))
                )
                .tag(new TagKey[]{(TagKey)GTToolType.WRENCH.harvestTags.getFirst()})
                .item(BlockItem::new)
                .build())
            .register();
    }

    public static BlockEntry<MEStorageCoreBlock> ㅤ࣯ࣴ࣪(int var0) {
        String var1;
        String var2;
        return ((BlockBuilder)block(
                    var2 = (var1 = "t" + var0) + "_crafting_storage_core",
                    "T" + var0 + " \u5408\u6210\u5b58\u50a8\u6838\u5fc3",
                    var1x -> new MEStorageCoreBlock(var1x, var0)
                )
                .lang("T" + var0 + " Crafting Storage Core")
                .initialProperties(() -> Blocks.IRON_BLOCK)
                .addLayer(() -> RenderType::cutoutMipped)
                .blockstate(
                    (var2x, var3) -> var3.simpleBlock(
                        (Block)var2x.getEntry(), var3.models().cubeAll(var2, GTOCore.id("block/casings/crafting_storage_core/" + var1))
                    )
                )
                .tag(new TagKey[]{(TagKey)GTToolType.WRENCH.harvestTags.getFirst()})
                .item(BlockItem::new)
                .build())
            .register();
    }

    public static BlockEntry<Block> ㅤࣦࣵࣥ(String var0, String var1, ResourceLocation var2, ResourceLocation var3) {
        return ㅤࣦࣵࣥ(var0, null, var1, var2, var3);
    }

    public static BlockEntry<Block> ㅤࣦࣵࣥ(String var0, String var1, String var2, ResourceLocation var3, ResourceLocation var4) {
        return ㅤࣦࣵࣥ(
            var0,
            var1,
            var2,
            (var3x, var4x) -> var4x.simpleBlock(
                (Block)var3x.getEntry(),
                ((BlockModelBuilder)((BlockModelBuilder)var4x.models().withExistingParent(var0, GTCEu.id("block/cube_2_layer/all"))).texture("bot_all", var3))
                    .texture("top_all", var4)
            ),
            Block::new,
            () -> Blocks.IRON_BLOCK,
            () -> RenderType::cutoutMipped
        );
    }

    public static BlockEntry<ActiveBlock> ㅤࣱࣳࣥ(String var0, String var1, ResourceLocation var2) {
        return ((BlockBuilder)block(var0, var1, ActiveBlock::new)
                .initialProperties(() -> Blocks.IRON_BLOCK)
                .properties(var0x -> var0x.isValidSpawn((var0xx, var1x, var2x, var3) -> false))
                .addLayer(() -> RenderType::cutoutMipped)
                .blockstate(
                    (var1x, var2x) -> {
                        ActiveBlock var3 = (ActiveBlock)var1x.getEntry();
                        ModelBuilder var4 = var2x.models().cubeAll(var1x.getName(), var2);
                        ModelBuilder var5 = ((BlockModelBuilder)((BlockModelBuilder)var2x.models()
                                    .withExistingParent(var1x.getName() + "_active", GTCEu.id("block/cube_2_layer/all")))
                                .texture("bot_all", var2))
                            .texture("top_all", var2.withSuffix("_bloom"));
                        ((VariantBlockStateBuilder)var2x.getVariantBuilder(var3)
                                .partialState()
                                .with(ActiveBlock.ACTIVE, Boolean.FALSE)
                                .modelForState()
                                .modelFile(var4)
                                .addModel())
                            .partialState()
                            .with(ActiveBlock.ACTIVE, Boolean.TRUE)
                            .modelForState()
                            .modelFile(var5)
                            .addModel();
                    }
                )
                .tag(new TagKey[]{(TagKey)GTToolType.WRENCH.harvestTags.getFirst(), BlockTags.MINEABLE_WITH_PICKAXE})
                .item(BlockItem::new)
                .model((var1x, var2x) -> var2x.cubeAll(var2x.name(var1x), var2))
                .build())
            .register();
    }
}
