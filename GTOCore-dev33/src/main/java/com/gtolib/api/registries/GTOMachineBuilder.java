package com.gtolib.api.registries;

import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.block.MetaMachineBlock;
import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity;
import com.gregtechceu.gtceu.api.data.RotationState;
import com.gregtechceu.gtceu.api.gui.editor.EditableMachineUI;
import com.gregtechceu.gtceu.api.item.MetaMachineItem;
import com.gregtechceu.gtceu.api.machine.MachineDefinition;
import com.gregtechceu.gtceu.api.machine.MetaMachine;
import com.gregtechceu.gtceu.api.machine.multiblock.PartAbility;
import com.gregtechceu.gtceu.api.recipe.GTRecipeType;
import com.gregtechceu.gtceu.api.recipe.modifier.RecipeModifier;
import com.gregtechceu.gtceu.api.registry.registrate.MachineBuilder;
import com.gregtechceu.gtceu.api.tooltip.TipRole;
import com.gregtechceu.gtceu.api.tooltip.TipSlot;
import com.gregtechceu.gtceu.api.tooltip.TipSpec;
import com.gregtechceu.gtceu.api.tooltip.Tips;
import com.gregtechceu.gtceu.api.tooltip.TipSpec.Builder;
import com.gregtechceu.gtceu.api.tooltip.TipSpec.Lines;
import com.gregtechceu.gtceu.utils.FormattingUtil;
import com.gto.fastcollection.fastutil.O2OOpenCacheHashMap;
import com.gto.registrate.Registrate;
import com.gtocore.client.renderer.machine.WorkableManaTieredHullMachineRenderer;
import com.gtocore.data.lang.LangHandler;
import com.gtolib.ㅤࣲࣩࣹ;
import com.gtolib.ㅤࣣ࣫ࣳ;
import com.gtolib.ㅤࣲࣶ࣬;
import com.gtolib.api.lang.CNEN;
import com.gtolib.api.lang.GTOAttributes;
import com.gtolib.api.recipe.GTORecipeModifiers;
import com.gtolib.utils.register.BlockRegisterUtils;
import com.lowdragmc.lowdraglib.client.renderer.IRenderer;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.BooleanSupplier;
import java.util.function.Function;
import java.util.function.Supplier;
import javax.annotation.Nullable;
import javax.annotation.ParametersAreNonnullByDefault;
import net.minecraft.MethodsReturnNonnullByDefault;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import org.apache.commons.lang3.function.TriFunction;

@ParametersAreNonnullByDefault
@MethodsReturnNonnullByDefault
public final class GTOMachineBuilder extends MachineBuilder<MachineDefinition> {
    private BiConsumer<ItemStack, List<Component>> ㅤࣺ࣬ࣾ;
    private Lines ㅤ࣮࣭ࣺ;
    private boolean ㅤࣦࣨࣻ = false;
    public static final Map<String, CNEN> LANG = GTCEu.isDataGen() ? new O2OOpenCacheHashMap() : null;
    private int ㅤ࣯ࣴ࣪;
    private final Builder ㅤࣱࣳࣥ = TipSpec.builder();

    public GTOMachineBuilder(
        Registrate var1,
        String var2,
        Function<ResourceLocation, MachineDefinition> var3,
        Function<MetaMachineBlockEntity, MetaMachine> var4,
        BiFunction<Properties, MachineDefinition, MetaMachineBlock> var5,
        BiFunction<MetaMachineBlock, net.minecraft.world.item.Item.Properties, MetaMachineItem> var6,
        TriFunction<BlockEntityType<?>, BlockPos, BlockState, MetaMachineBlockEntity> var7
    ) {
        super(var1, var2, var3, var4, var5, var6, var7);
    }

    public MachineDefinition register() {
        super.tips(this.ㅤࣱࣳࣥ.build());
        super.tooltipBuilder(this.ㅤࣺ࣬ࣾ);
        MachineDefinition var1;
        if ((var1 = super.register()) instanceof ㅤࣲࣶ࣬) {
            ㅤࣲࣶ࣬ var2;
            (var2 = (ㅤࣲࣶ࣬)var1).ㅤࣦࣵࣥ(this.ㅤࣦࣨࣻ);
        }

        return var1;
    }

    public GTOMachineBuilder ㅤࣦࣵࣥ(RotationState var1) {
        return (GTOMachineBuilder)super.rotationState(var1);
    }

    public GTOMachineBuilder ㅤࣦࣵࣥ(@Nullable String var1) {
        return (GTOMachineBuilder)super.langValue(var1);
    }

    public GTOMachineBuilder tier(int var1) {
        return (GTOMachineBuilder)super.tier(var1);
    }

    public GTOMachineBuilder ㅤࣦࣵࣥ() {
        this.ㅤࣦࣨࣻ = true;
        return this.ㅤࣦࣵࣥ(0, GTOAttributes.ㅤࣹࣳࣷ());
    }

    public GTOMachineBuilder ㅤࣦࣵࣥ(@Nullable EditableMachineUI var1) {
        return (GTOMachineBuilder)super.editableUI(var1);
    }

    public GTOMachineBuilder ㅤࣺ࣬ࣾ() {
        return (GTOMachineBuilder)super.noRecipeModifier();
    }

    public GTOMachineBuilder ㅤࣦࣵࣥ(GTRecipeType var1) {
        return (GTOMachineBuilder)super.recipeType(var1);
    }

    public GTOMachineBuilder ㅤࣦࣵࣥ(PartAbility... var1) {
        return (GTOMachineBuilder)super.abilities(var1);
    }

    public GTOMachineBuilder tips(TipSpec var1) {
        return (GTOMachineBuilder)super.tips(var1);
    }

    public GTOMachineBuilder ㅤࣦࣵࣥ(@Nullable Component... var1) {
        return (GTOMachineBuilder)super.tips(var1);
    }

    public GTOMachineBuilder ㅤࣦࣵࣥ(Component var1, BooleanSupplier var2) {
        return (GTOMachineBuilder)super.conditionalTips(var1, var2);
    }

    public GTOMachineBuilder ㅤࣦࣵࣥ(Component var1, boolean var2) {
        return (GTOMachineBuilder)super.conditionalTips(var1, var2);
    }

    public GTOMachineBuilder ㅤࣦࣵࣥ(TipRole var1, String var2, String var3, Object... var4) {
        String var5 = "gtocore.machine." + this.name + ".tooltip." + this.ㅤ࣯ࣴ࣪;
        if (LANG != null) {
            LANG.put(var5, new CNEN(var2, var3));
        }

        this.ㅤ࣯ࣴ࣪++;
        return this.ㅤࣦࣵࣥ(new Component[]{Tips.line(var1, Component.translatable(var5, var4))});
    }

    public GTOMachineBuilder ㅤࣦࣵࣥ(int var1, Component... var2) {
        this.ㅤࣱࣳࣥ.open(TipSlot.ATTRIBUTES, var1, null, false).lines(Arrays.asList(var2));
        return this;
    }

    public GTOMachineBuilder ㅤࣦࣵࣥ(@Nullable Supplier<IRenderer> var1) {
        return (GTOMachineBuilder)super.renderer(var1);
    }

    public GTOMachineBuilder ㅤࣦࣵࣥ(ResourceLocation var1) {
        return (GTOMachineBuilder)super.tieredHullRenderer(var1);
    }

    public GTOMachineBuilder ㅤࣺ࣬ࣾ(String var1) {
        return (GTOMachineBuilder)super.overlayTieredHullRenderer(var1);
    }

    public GTOMachineBuilder ㅤࣺ࣬ࣾ(ResourceLocation var1) {
        return (GTOMachineBuilder)super.workableTieredHullRenderer(var1);
    }

    public GTOMachineBuilder ㅤࣦࣵࣥ(int var1, ResourceLocation var2) {
        return this.ㅤࣦࣵࣥ(() -> new WorkableManaTieredHullMachineRenderer(var1, var2));
    }

    public GTOMachineBuilder ㅤ࣮࣭ࣺ(String var1) {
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

    public GTOMachineBuilder ㅤࣦࣵࣥ(BiConsumer<ItemStack, List<Component>> var1) {
        if (this.ㅤࣺ࣬ࣾ == null) {
            this.ㅤࣺ࣬ࣾ = var1;
        } else {
            BiConsumer var2 = this.ㅤࣺ࣬ࣾ;
            this.ㅤࣺ࣬ࣾ = (var2x, var3) -> {
                var2.accept(var2x, var3);
                var1.accept(var2x, var3);
            };
        }

        return this;
    }

    public GTOMachineBuilder ㅤࣦࣵࣥ(RecipeModifier var1) {
        return (GTOMachineBuilder)super.recipeModifier(var1);
    }

    public GTOMachineBuilder ㅤࣦࣵࣥ(RecipeModifier... var1) {
        return (GTOMachineBuilder)super.recipeModifiers(var1);
    }

    public GTOMachineBuilder ㅤ࣮࣭ࣺ() {
        return this.ㅤࣦࣵࣥ(RotationState.NON_Y_AXIS);
    }

    public GTOMachineBuilder ㅤࣦࣨࣻ() {
        return this.ㅤࣦࣵࣥ(RotationState.ALL);
    }

    public GTOMachineBuilder ㅤࣦࣵࣥ(ㅤࣣ࣫ࣳ<?>... var1) {
        if (this.ㅤ࣮࣭ࣺ == null) {
            this.ㅤ࣮࣭ࣺ = this.ㅤࣱࣳࣥ.open(TipSlot.CONDITIONS, 0, GTOAttributes.ㅤ࣭ࣤࣳ(), false);
        }

        this.ㅤ࣮࣭ࣺ.lines(() -> ㅤࣲࣩࣹ.ㅤࣦࣵࣥ(var1));
        return this;
    }

    public GTOMachineBuilder ㅤ࣯ࣴ࣪() {
        return this.ㅤࣦࣵࣥ(RotationState.NONE);
    }

    public GTOMachineBuilder ㅤࣦࣵࣥ(boolean var1) {
        return (GTOMachineBuilder)super.hasTESR(var1);
    }

    public GTOMachineBuilder ㅤࣱࣳࣥ() {
        return this.ㅤࣦࣵࣥ(true);
    }

    public GTOMachineBuilder ㅤࣥࣼࣷ() {
        return this.ㅤࣦࣵࣥ(8, GTOAttributes.ㅤࣥࣼࣷ());
    }

    public GTOMachineBuilder ㅤࣹࣳࣷ() {
        return this.ㅤࣦࣵࣥ(GTORecipeModifiers.UPGRADE_OVERCLOCK);
    }

    public GTOMachineBuilder ㅤࣲ࣯ࣣ() {
        return this.ㅤࣦࣵࣥ(GTORecipeModifiers.ㅤࣲ࣯ࣣ);
    }
}
