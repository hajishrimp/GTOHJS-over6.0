package com.gtolib.api.registries;

import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.GTValues;
import com.gregtechceu.gtceu.api.block.MetaMachineBlock;
import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity;
import com.gregtechceu.gtceu.api.data.RotationState;
import com.gregtechceu.gtceu.api.item.MetaMachineItem;
import com.gregtechceu.gtceu.api.machine.MultiblockMachineDefinition;
import com.gregtechceu.gtceu.api.machine.multiblock.MultiblockControllerMachine;
import com.gregtechceu.gtceu.api.machine.multiblock.PartAbility;
import com.gregtechceu.gtceu.api.machine.multiblockpro.MachineProtocol;
import com.gregtechceu.gtceu.api.machine.multiblockpro.Structure;
import com.gregtechceu.gtceu.api.recipe.GTRecipeType;
import com.gregtechceu.gtceu.api.recipe.modifier.RecipeModifier;
import com.gregtechceu.gtceu.api.registry.registrate.MultiblockMachineBuilder;
import com.gregtechceu.gtceu.api.tooltip.StatKind;
import com.gregtechceu.gtceu.api.tooltip.TipRole;
import com.gregtechceu.gtceu.api.tooltip.TipSlot;
import com.gregtechceu.gtceu.api.tooltip.TipSpec;
import com.gregtechceu.gtceu.api.tooltip.Tips;
import com.gregtechceu.gtceu.api.tooltip.TipSpec.Builder;
import com.gregtechceu.gtceu.api.tooltip.TipSpec.Lines;
import com.gregtechceu.gtceu.utils.FormattingUtil;
import com.gto.fastcollection.fastutil.O2OOpenCacheHashMap;
import com.gto.registrate.Registrate;
import com.gtocore.config.GTORules;
import com.gtocore.data.lang.LangHandler;
import com.gtolib.ㅤࣲࣩࣹ;
import com.gtolib.ㅤࣣ࣫ࣳ;
import com.gtolib.ㅤࣲࣶ࣬;
import com.gtolib.api.lang.CNEN;
import com.gtolib.api.lang.GTOAttributes;
import com.gtolib.api.machine.MultiblockDefinition;
import com.gtolib.api.recipe.GTORecipeModifiers;
import com.gtolib.api.recipe.RecipeType;
import com.gtolib.utils.register.BlockRegisterUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.BooleanSupplier;
import java.util.function.Function;
import java.util.function.Supplier;
import javax.annotation.Nullable;
import javax.annotation.ParametersAreNonnullByDefault;
import net.minecraft.ChatFormatting;
import net.minecraft.MethodsReturnNonnullByDefault;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import org.apache.commons.lang3.function.TriFunction;

@ParametersAreNonnullByDefault
@MethodsReturnNonnullByDefault
public final class MultiblockBuilder extends MultiblockMachineBuilder {
    public static final Map<String, CNEN> LANG = GTCEu.isDataGen() ? new O2OOpenCacheHashMap() : null;
    private int ㅤࣺ࣬ࣾ = -1;
    private boolean ㅤ࣮࣭ࣺ;
    private boolean ㅤࣦࣨࣻ = false;
    private boolean ㅤ࣯ࣴ࣪;
    private int ㅤࣱࣳࣥ;
    private final List<GTRecipeType> ㅤࣥࣼࣷ = new ArrayList<>();
    private final Builder ㅤࣹࣳࣷ = TipSpec.builder();
    private Lines ㅤࣲ࣯ࣣ;
    private BiConsumer<ItemStack, List<Component>> ㅤࣲࣦࣻ;

    MultiblockBuilder(
        Registrate var1,
        String var2,
        Function<MetaMachineBlockEntity, ? extends MultiblockControllerMachine> var3,
        BiFunction<Properties, MultiblockMachineDefinition, MetaMachineBlock> var4,
        BiFunction<MetaMachineBlock, net.minecraft.world.item.Item.Properties, MetaMachineItem> var5,
        TriFunction<BlockEntityType<?>, BlockPos, BlockState, MetaMachineBlockEntity> var6
    ) {
        super(var1, var2, var3, var4, var5, var6);
    }

    public MultiblockBuilder langValue(@Nullable String var1) {
        return (MultiblockBuilder)super.langValue(var1);
    }

    public MultiblockBuilder ㅤࣦࣵࣥ(int var1) {
        return (MultiblockBuilder)super.tier(var1);
    }

    public MultiblockBuilder ㅤࣦࣵࣥ() {
        return (MultiblockBuilder)super.noRecipeModifier();
    }

    public MultiblockBuilder recipeTypes(GTRecipeType... var1) {
        GTRecipeType[] var2 = var1;
        int var3 = var1.length;

        for (int var4 = 0; var4 < var3; var4++) {
            GTRecipeType var5 = var2[var4];
            this.ㅤࣺ࣬ࣾ(var5);
        }

        return (MultiblockBuilder)super.recipeTypes(var1);
    }

    public MultiblockBuilder ㅤࣦࣵࣥ(GTRecipeType var1) {
        this.ㅤࣺ࣬ࣾ(var1);
        return (MultiblockBuilder)super.recipeType(var1);
    }

    private void ㅤࣺ࣬ࣾ(GTRecipeType var1) {
        if (!Objects.equals(var1.group, "dummy")) {
            this.ㅤࣥࣼࣷ.add(var1);
        }

        var1.getProxyRecipes().forEach(var1x -> {
            if (var1x instanceof GTRecipeType var2) {
                this.ㅤࣥࣼࣷ.add(var2);
            }
        });
    }

    public MultiblockBuilder recipeModifier(RecipeModifier var1) {
        return (MultiblockBuilder)super.recipeModifier(var1);
    }

    public MultiblockBuilder recipeModifiers(RecipeModifier... var1) {
        return var1.length == 1 ? this.recipeModifier(var1[0]) : (MultiblockBuilder)super.recipeModifiers(var1);
    }

    public MultiblockBuilder generator() {
        return (MultiblockBuilder)this.generator(true);
    }

    public MultiblockBuilder ㅤ࣮࣭ࣺ() {
        this.ㅤࣦࣨࣻ = true;
        return this.attribute(0, GTOAttributes.ㅤࣹࣳࣷ());
    }

    public MultiblockBuilder tips(TipSpec var1) {
        return (MultiblockBuilder)super.tips(var1);
    }

    public MultiblockBuilder tips(Component... var1) {
        return (MultiblockBuilder)super.tips(var1);
    }

    public MultiblockBuilder ㅤࣦࣵࣥ(Component var1, BooleanSupplier var2) {
        return (MultiblockBuilder)super.conditionalTips(var1, var2);
    }

    public MultiblockBuilder ㅤࣦࣵࣥ(Component var1, boolean var2) {
        return (MultiblockBuilder)super.conditionalTips(var1, var2);
    }

    public MultiblockBuilder tip(TipRole var1, String var2, String var3, Object... var4) {
        String var5 = "gtocore.machine." + this.name + ".tooltip." + this.ㅤࣱࣳࣥ;
        if (LANG != null) {
            LANG.put(var5, new CNEN(var2, var3));
        }

        this.ㅤࣱࣳࣥ++;
        return this.tips(Tips.line(var1, Component.translatable(var5, var4)));
    }

    public MultiblockBuilder attribute(int var1, Component... var2) {
        this.ㅤࣹࣳࣷ.open(TipSlot.ATTRIBUTES, var1, null, false).lines(Arrays.asList(var2));
        return this;
    }

    public MultiblockBuilder ruleTooltips(ㅤࣣ࣫ࣳ<?>... var1) {
        if (this.ㅤࣲ࣯ࣣ == null) {
            this.ㅤࣲ࣯ࣣ = this.ㅤࣹࣳࣷ.open(TipSlot.CONDITIONS, 0, GTOAttributes.ㅤ࣭ࣤࣳ(), false);
        }

        this.ㅤࣲ࣯ࣣ.lines(() -> ㅤࣲࣩࣹ.ㅤࣦࣵࣥ(var1));
        return this;
    }

    public MultiblockBuilder ㅤࣦࣨࣻ() {
        return this.ruleTooltips(GTORules.STEAM_DURATION, GTORules.STEAM_PARALLELS);
    }

    public MultiblockBuilder ㅤ࣯ࣴ࣪() {
        this.ㅤ࣯ࣴ࣪ = true;
        return this.ruleTooltips(GTORules.LARGE_STEAM_DURATION, GTORules.LARGE_STEAM_PARALLELS);
    }

    public MultiblockBuilder genLang(String var1) {
        if (BlockRegisterUtils.LANG == null) {
            return this;
        }

        if (!((GTORegistration)this.registrate).gtm) {
            throw new RuntimeException();
        }

        LangHandler.addCNEN(
            "block.gtceu." + this.name,
            var1,
            this.langValue() == null ? FormattingUtil.toEnglishName(GTORegistration.ㅤࣦࣨࣻ.matcher(this.name).replaceAll("_")) : this.langValue()
        );
        return this;
    }

    public MultiblockMachineDefinition register() {
        super.tips(this.ㅤࣹࣳࣷ.build());
        super.tooltipBuilder(this.ㅤࣲࣦࣻ);
        MultiblockMachineDefinition var1;
        if ((var1 = super.register()) instanceof MultiblockDefinition) {
            MultiblockDefinition var2;
            (var2 = (MultiblockDefinition)var1).ㅤࣺ࣬ࣾ = this.ㅤ࣮࣭ࣺ;
            var2.ㅤࣦࣵࣥ = this.ㅤࣺ࣬ࣾ;
        }

        if (var1 instanceof ㅤࣲࣶ࣬) {
            ㅤࣲࣶ࣬ var3;
            (var3 = (ㅤࣲࣶ࣬)var1).ㅤࣦࣵࣥ(this.ㅤࣦࣨࣻ);
        }

        return var1;
    }

    public MultiblockBuilder ㅤࣦࣵࣥ(BiConsumer<ItemStack, List<Component>> var1) {
        if (this.ㅤࣲࣦࣻ == null) {
            this.ㅤࣲࣦࣻ = var1;
        } else {
            BiConsumer var2 = this.ㅤࣲࣦࣻ;
            this.ㅤࣲࣦࣻ = (var2x, var3) -> {
                var2.accept(var2x, var3);
                var1.accept(var2x, var3);
            };
        }

        return this;
    }

    public MultiblockBuilder ㅤࣦࣵࣥ(ResourceLocation var1) {
        return (MultiblockBuilder)super.workableTieredHullRenderer(var1);
    }

    public MultiblockBuilder structure(Function<MultiblockMachineDefinition, Structure> var1) {
        return (MultiblockBuilder)super.structure(var1);
    }

    public MultiblockBuilder ㅤࣦࣵࣥ(MachineProtocol var1) {
        return (MultiblockBuilder)super.mountedOn(var1);
    }

    public MultiblockBuilder workableCasingRenderer(ResourceLocation var1, ResourceLocation var2) {
        return (MultiblockBuilder)super.workableCasingRenderer(var1, var2);
    }

    public MultiblockBuilder ㅤࣦࣵࣥ(ResourceLocation var1, ResourceLocation var2, boolean var3) {
        return (MultiblockBuilder)super.workableCasingRenderer(var1, var2, var3);
    }

    public MultiblockBuilder ㅤࣦࣵࣥ(boolean var1) {
        return (MultiblockBuilder)super.hasTESR(var1);
    }

    public MultiblockBuilder ㅤࣱࣳࣥ() {
        return this.ㅤࣦࣵࣥ(true);
    }

    public MultiblockBuilder block(Supplier<? extends Block> var1) {
        this.ㅤࣥࣼࣷ();
        return (MultiblockBuilder)this.appearanceBlock(var1);
    }

    public MultiblockBuilder ㅤࣥࣼࣷ() {
        if (!this.ㅤࣥࣼࣷ.isEmpty()) {
            MutableComponent var1 = null;
            Iterator var2 = this.ㅤࣥࣼࣷ.iterator();

            while (var2.hasNext()) {
                GTRecipeType var3;
                MutableComponent var4 = Component.translatable(
                    (var3 = (GTRecipeType)var2.next()).registryName.getNamespace() + "." + var3.registryName.getPath()
                );
                if (var1 == null) {
                    var1 = var4;
                } else {
                    var1.append(", ").append(var4);
                }
            }

            var1.withStyle(ChatFormatting.WHITE);
            this.attribute(9, Tips.stat(StatKind.RECIPE_TYPE.line(var1)));
        }

        return this;
    }

    public MultiblockBuilder nonYAxisRotation() {
        return (MultiblockBuilder)this.rotationState(RotationState.NON_Y_AXIS).allowExtendedFacing(false);
    }

    public MultiblockBuilder allRotation() {
        return (MultiblockBuilder)this.rotationState(RotationState.ALL);
    }

    public MultiblockBuilder ㅤࣲࣦࣻ() {
        return (MultiblockBuilder)this.rotationState(RotationState.NONE).allowExtendedFacing(false).allowFlip(false);
    }

    public MultiblockBuilder fromSourceTooltips(String var1) {
        return this.tips(Tips.feature(Component.translatable("gtocore.source", new Object[]{var1})));
    }

    public MultiblockBuilder ㅤࣦࣵࣥ(PartAbility[] var1, RecipeType[] var2) {
        return this.attribute(0, GTOAttributes.ㅤࣦࣵࣥ(var1, var2));
    }

    public MultiblockBuilder ㅤ࣭ࣤࣳ() {
        return this.ㅤࣦࣵࣥ(new PartAbility[0], new RecipeType[0]);
    }

    public MultiblockBuilder moduleTooltips(PartAbility... var1) {
        return this.ㅤࣦࣵࣥ(var1, new RecipeType[0]);
    }

    public MultiblockBuilder ㅤࣦࣵࣥ(RecipeType... var1) {
        return this.ㅤࣦࣵࣥ(new PartAbility[0], var1);
    }

    public MultiblockBuilder perfectOCTooltips() {
        return this.attribute(6, GTOAttributes.perfectOverclock());
    }

    public MultiblockBuilder lossyOCTooltips() {
        return this.attribute(4, GTOAttributes.ㅤ࣯ࣴ࣪());
    }

    public MultiblockBuilder laserTooltips() {
        return this.attribute(4, GTOAttributes.ㅤࣱࣳࣥ());
    }

    public MultiblockBuilder multipleRecipesTooltips() {
        return this.attribute(7, GTOAttributes.ㅤ࣮࣭ࣺ());
    }

    public MultiblockBuilder eutMultiplierTooltips(double var1) {
        return this.attribute(0, Tips.stat(GTOAttributes.ㅤࣹࣦ࣪, new Object[]{var1}));
    }

    public MultiblockBuilder durationMultiplierTooltips(double var1) {
        return this.attribute(0, Tips.stat(GTOAttributes.ㅤ࣭ࣩࣶ, new Object[]{var1}));
    }

    public MultiblockBuilder coilParallelTooltips() {
        this.specialParallelizableTooltips();
        return this.attribute(3, GTOAttributes.ㅤࣲ࣯ࣣ());
    }

    public MultiblockBuilder ㅤ࣮ࣽࣨ() {
        this.specialParallelizableTooltips();
        return this.attribute(3, GTOAttributes.ㅤࣲࣦࣻ());
    }

    public MultiblockBuilder parallelizableTooltips() {
        return this.attribute(2, GTOAttributes.ㅤࣦࣵࣥ());
    }

    public MultiblockBuilder specialParallelizableTooltips() {
        return this.attribute(1, GTOAttributes.ㅤࣺ࣬ࣾ());
    }

    public MultiblockBuilder ㅤࣱࣾࣧ() {
        return this.recipeModifier(GTORecipeModifiers.UPGRADE_OVERCLOCK);
    }

    public MultiblockBuilder ㅤࣰࣶࣷ() {
        return this.recipeModifier(GTORecipeModifiers.ㅤࣲ࣯ࣣ);
    }

    public MultiblockBuilder parallelizableOverclock() {
        return this.recipeModifier(GTORecipeModifiers.UPGRADE_PARALLELIZABLE_OVERCLOCK);
    }

    public MultiblockBuilder ㅤ࣬ࣾࣨ() {
        return this.recipeModifier(GTORecipeModifiers.ㅤࣲࣶࣥ);
    }

    public MultiblockBuilder ㅤࣲ࣮ࣤ() {
        return this.recipeModifier(GTORecipeModifiers.ㅤ࣯ࣴ࣪);
    }

    public MultiblockBuilder ㅤࣶࣵࣤ() {
        return this.ㅤࣺ࣬ࣾ(1);
    }

    public MultiblockBuilder ㅤࣺ࣬ࣾ(int var1) {
        this.ㅤ࣮࣭ࣺ(var1);
        this.tips(Tips.feature(Component.translatable("gtocore.machine.steam.tooltip.1", new Object[]{GTValues.VNF[var1]})));
        if (this.ㅤ࣯ࣴ࣪) {
            this.tips(Tips.bonus(Component.translatable("gtocore.machine.steam.tooltip.2")));
        }

        this.specialParallelizableTooltips();
        return this;
    }

    public MultiblockBuilder upgradable() {
        this.ㅤ࣮࣭ࣺ = true;
        return this;
    }

    public MultiblockBuilder ㅤ࣮࣭ࣺ(int var1) {
        this.ㅤࣺ࣬ࣾ = var1;
        return this;
    }
}
