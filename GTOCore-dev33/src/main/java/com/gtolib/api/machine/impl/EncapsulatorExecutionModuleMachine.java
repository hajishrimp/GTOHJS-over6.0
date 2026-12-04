package com.gtolib.api.machine.impl;

import appeng.api.crafting.PatternDetailsHelper;
import appeng.api.stacks.AEFluidKey;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.AEKeyLongMap;
import appeng.api.stacks.AEKeyTypes;
import appeng.api.stacks.GenericStack;
import appeng.core.definitions.AEItems;
import appeng.crafting.pattern.ProcessingPatternItem;
import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity;
import com.gregtechceu.gtceu.api.gui.fancy.ConfiguratorPanel;
import com.gregtechceu.gtceu.api.gui.fancy.IFancyConfigurator;
import com.gregtechceu.gtceu.api.item.MetaMachineItem;
import com.gregtechceu.gtceu.api.machine.MachineDefinition;
import com.gregtechceu.gtceu.api.recipe.GTRecipeDefinition;
import com.gregtechceu.gtceu.api.recipe.GTRecipeType;
import com.gregtechceu.gtceu.api.recipe.content.ChanceBoostFunction;
import com.gregtechceu.gtceu.api.recipe.content.ContentList;
import com.gregtechceu.gtceu.api.recipe.content.KeyIngredient;
import com.gregtechceu.gtceu.api.recipe.handler.ICustomRecipeLogicHolder;
import com.gregtechceu.gtceu.api.recipe.handler.RecipeHandlerUnit;
import com.gregtechceu.gtceu.api.tooltip.ElectricText;
import com.gregtechceu.gtceu.api.transfer.key.Keys;
import com.gregtechceu.gtceu.common.data.GTRecipeTypes;
import com.gregtechceu.gtceu.uiwidgets.multiblock.ControlPanel;
import com.gregtechceu.gtceu.uiwidgets.multiblock.MultiblockPage;
import com.gregtechceu.gtceu.utils.FormattingUtil;
import com.gregtechceu.gtceu.utils.GTUtil;
import com.gto.datasynclib.annotations.SaveToDisk;
import com.gtolib.ㅤࣱࣻࣾ;
import com.gtolib.api.annotation.DataGeneratorScanned;
import com.gtolib.api.annotation.language.RegisterLanguage;
import com.gtolib.api.gui.ParallelConfigurator;
import com.gtolib.api.machine.feature.multiblock.IParallelMachine;
import com.gtolib.api.machine.feature.multiblock.IStorageMultiblock;
import com.gtolib.api.machine.multiblock.StorageMultiblockMachine;
import com.gtolib.api.machine.trait.CustomParallelTrait;
import com.gtolib.api.recipe.RecipeBuilder;
import com.gtolib.utils.MachineUtils;
import com.gtolib.utils.MathUtil;
import com.gtolib.utils.RLUtils;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.Reference2LongOpenHashMap;
import it.unimi.dsi.fastutil.objects.Reference2LongMap.Entry;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

@DataGeneratorScanned
public final class EncapsulatorExecutionModuleMachine extends StorageMultiblockMachine implements ICustomRecipeLogicHolder, IParallelMachine {
    @RegisterLanguage(cn = "\u52a0\u5165\u914d\u65b9", en = "Add Recipe")
    private static final Component ㅤࣺ࣬ࣾ = Component.translatable("gtocore.machine.encapsulator_execution_module.search");
    @RegisterLanguage(cn = "\u751f\u6210\u5c01\u88c5\u914d\u65b9", en = "Build Packaged Recipe")
    private static final Component ㅤ࣮࣭ࣺ = Component.translatable("gtocore.machine.encapsulator_execution_module.build");
    @RegisterLanguage(cn = "\u7f16\u7801\u5904\u7406\u6837\u677f", en = "Encode Processing Pattern")
    private static final Component ㅤࣦࣨࣻ = Component.translatable("gtocore.machine.encapsulator_execution_module.encode");
    @RegisterLanguage(
        cn = "\u6d88\u8017\u8f93\u5165\u4e2d\u7684\u4e00\u4e2a\u7a7a\u767d\u6837\u677f\uff0c\u8f93\u51fa\u5c01\u88c5\u914d\u65b9\u7684\u5904\u7406\u6837\u677f",
        en = "Consumes one blank pattern from the inputs and outputs a processing pattern of the packaged recipe"
    )
    private static final Component ㅤࣱࣳࣥ = Component.translatable("gtocore.machine.encapsulator_execution_module.encode.tooltip");
    @RegisterLanguage(cn = "\u6e05\u7a7a\u5c01\u88c5\u5185\u5bb9", en = "Clear Package")
    private static final Component ㅤࣥࣼࣷ = Component.translatable("gtocore.machine.encapsulator_execution_module.clean");
    @RegisterLanguage(cn = "\u672a\u8fde\u63a5\u5230\u4ea7\u7ebf\u5c01\u88c5\u8005", en = "Not linked to a Processing Encapsulator")
    private static final Component ㅤࣹࣳࣷ = Component.translatable("gtocore.machine.encapsulator_execution_module.unlinked");
    @RegisterLanguage(
        cn = "\u9700\u8fde\u63a5\u4ea7\u7ebf\u5c01\u88c5\u8005\uff0c\u4e14\u5c1a\u672a\u751f\u6210\u5c01\u88c5\u914d\u65b9\u3001\u5408\u6210\u6b65\u9aa4\u672a\u8fbe\u4e0a\u9650",
        en = "Requires a linked Processing Encapsulator, no built recipe, and craft steps below the limit"
    )
    private static final Component ㅤࣲ࣯ࣣ = Component.translatable("gtocore.machine.encapsulator_execution_module.search_unavailable");
    @RegisterLanguage(
        cn = "\u9700\u8fde\u63a5\u4ea7\u7ebf\u5c01\u88c5\u8005\uff0c\u4e14\u5df2\u52a0\u5165\u914d\u65b9\u3001\u5c1a\u672a\u751f\u6210\u5c01\u88c5\u914d\u65b9",
        en = "Requires a linked Processing Encapsulator, added recipes, and no built recipe"
    )
    private static final Component ㅤࣲࣦࣻ = Component.translatable("gtocore.machine.encapsulator_execution_module.build_unavailable");
    @RegisterLanguage(
        cn = "\u9700\u8fde\u63a5\u4ea7\u7ebf\u5c01\u88c5\u8005\u5e76\u5df2\u751f\u6210\u5c01\u88c5\u914d\u65b9",
        en = "Requires a linked Processing Encapsulator and a built recipe"
    )
    private static final Component ㅤ࣭ࣤࣳ = Component.translatable("gtocore.machine.encapsulator_execution_module.encode_unavailable");
    private static final Component ㅤࣰࣥࣳ = Component.translatable("gui.jade.search");
    private static final Component ㅤ࣭ࣩࣶ = Component.translatable("gtocore.build");
    private static final Component ㅤࣹࣦ࣪ = Component.translatable("gui.ae2.Patterns");
    private static final Component ㅤࣲࣶࣥ = Component.translatable("gui.ae2.Clean");
    private GTRecipeType ㅤࣩࣴࣻ = GTRecipeTypes.DUMMY_RECIPES;
    ProcessingEncapsulatorMachine ㅤࣦࣵࣥ;
    @SaveToDisk
    private GTRecipeDefinition finalRecipe;
    @SaveToDisk
    private final Reference2LongOpenHashMap<GTRecipeDefinition> packageRecipe = new Reference2LongOpenHashMap();
    private final List<GTRecipeDefinition> ㅤ࣮ࣽࣨ = new ArrayList<>();
    @SaveToDisk
    private final AEKeyLongMap<AEItemKey> inputItemStackMap = new AEKeyLongMap();
    @SaveToDisk
    private final AEKeyLongMap<AEFluidKey> inputFluidStackMap = new AEKeyLongMap();
    @SaveToDisk
    private final AEKeyLongMap<AEItemKey> outputItemStackMap = new AEKeyLongMap();
    @SaveToDisk
    private final AEKeyLongMap<AEFluidKey> outputFluidStackMap = new AEKeyLongMap();
    @SaveToDisk
    private final CustomParallelTrait customParallelTrait = new CustomParallelTrait(
        this, var0 -> MachineUtils.getHatchParallel(((EncapsulatorExecutionModuleMachine)var0).ㅤࣦࣵࣥ)
    );

    public EncapsulatorExecutionModuleMachine(MetaMachineBlockEntity var1) {
        super(var1, 1, var0 -> true);
        this.customParallelTrait.ㅤࣦࣵࣥ(false);
    }

    private void ㅤࣦࣵࣥ() {
        this.ㅤࣩࣴࣻ = GTRecipeTypes.DUMMY_RECIPES;
        Item var1;
        if ((var1 = this.getStorageStack().getItem()) instanceof MetaMachineItem) {
            MetaMachineItem var6;
            MachineDefinition var7 = (var6 = (MetaMachineItem)var1).getDefinition();
            this.ㅤࣩࣴࣻ = var7.getRecipeTypes()[0];
        } else {
            CompoundTag var2;
            Object var3;
            GTRecipeDefinition var5;
            if (this.getStorageStack().getItem() instanceof ProcessingPatternItem
                && (var2 = this.getStorageStack().getTag()) != null
                && (var3 = (StringTag)var2.tags.get("recipe")) instanceof StringTag
                && (var5 = RecipeBuilder.get(RLUtils.parse((var3 = var3).getAsString()))) != null) {
                this.ㅤࣩࣴࣻ = var5.recipeType;
            }
        }
    }

    public boolean supportLockRecipe() {
        return false;
    }

    public boolean checkConditions(RecipeHandlerUnit var1, GTRecipeDefinition var2) {
        return this.ㅤࣦࣵࣥ == null ? false : super.checkConditions(var1, var2);
    }

    public void onUnload() {
        super.onUnload();
        this.ㅤࣦࣵࣥ = null;
    }

    @Override
    public void onStructureInvalid() {
        super.onStructureInvalid();
        this.ㅤࣦࣵࣥ = null;
    }

    @Override
    public void onMachineChanged() {
        if (this.isFormed) {
            if (this.getRecipeLogic().getLastRecipe() != null) {
                this.getRecipeLogic().markLastRecipeDirty();
            }

            this.getRecipeLogic().updateTickSubscription();
            this.ㅤࣦࣵࣥ();
        }
    }

    @Override
    public boolean storageFilter(ItemStack var1) {
        if (this.ㅤࣦࣵࣥ == null) {
            return false;
        }

        Item var2;
        if ((var2 = var1.getItem()) instanceof MetaMachineItem) {
            MetaMachineItem var3;
            MachineDefinition var8;
            if ((var8 = (var3 = (MetaMachineItem)var2).getDefinition()).getTier() > this.tier) {
                return false;
            }

            GTRecipeType[] var4;
            if ((var4 = var8.getRecipeTypes()) != null && var4.length > 0) {
                return this.ㅤࣦࣵࣥ.ㅤࣺ࣬ࣾ.containsKey(var4[0]);
            }
        } else {
            Object var5;
            CompoundTag var9;
            if (var1.getItem() instanceof ProcessingPatternItem
                && (var9 = var1.getTag()) != null
                && (var5 = (StringTag)var9.tags.get("recipe")) instanceof StringTag) {
                GTRecipeDefinition var7;
                if ((var7 = RecipeBuilder.get(RLUtils.parse((var5 = var5).getAsString()))) != null && this.ㅤࣦࣵࣥ.ㅤࣺ࣬ࣾ.containsKey(var7.recipeType)) {
                    return true;
                }

                return false;
            }
        }

        return false;
    }

    @Override
    public void onStructureFormed() {
        super.onStructureFormed();
        this.ㅤࣦࣵࣥ();
        ObjectIterator var1 = this.packageRecipe.reference2LongEntrySet().iterator();

        while (var1.hasNext()) {
            Entry var2 = (Entry)var1.next();
            boolean var3 = true;
            GTRecipeDefinition var4;
            if ((var4 = RecipeBuilder.get(((GTRecipeDefinition)var2.getKey()).id)) != null) {
                List var5 = ㅤࣱࣻࣾ.ㅤࣦࣵࣥ((GTRecipeDefinition)var2.getKey());
                List var6 = ㅤࣱࣻࣾ.ㅤࣦࣵࣥ(var4);
                if (var5.size() == var6.size()) {
                    boolean var7 = true;

                    for (int var8 = 0; var8 < var5.size(); var8++) {
                        if (!ㅤࣦࣵࣥ((KeyIngredient)var5.get(var8), (KeyIngredient)var6.get(var8))) {
                            var7 = false;
                            break;
                        }
                    }

                    if (var7) {
                        List var12 = ㅤࣱࣻࣾ.ㅤࣺ࣬ࣾ((GTRecipeDefinition)var2.getKey());
                        List var9 = ㅤࣱࣻࣾ.ㅤࣺ࣬ࣾ(var4);
                        if (var12.size() == var9.size()) {
                            boolean var10 = true;

                            for (int var11 = 0; var11 < var12.size(); var11++) {
                                if (!ㅤࣦࣵࣥ((KeyIngredient)var12.get(var11), (KeyIngredient)var9.get(var11))) {
                                    var10 = false;
                                    break;
                                }
                            }

                            if (var10) {
                                var3 = false;
                            }
                        }
                    }
                }
            }

            if (var3) {
                this.ㅤ࣮ࣽࣨ.add((GTRecipeDefinition)var2.getKey());
            }
        }

        if (!this.ㅤ࣮ࣽࣨ.isEmpty()) {
            this.ㅤࣺ࣬ࣾ();
        }
    }

    private static boolean ㅤࣦࣵࣥ(KeyIngredient var0, KeyIngredient var1) {
        if (var0 == var1) {
            return true;
        }

        AEKey var2;
        return var0.kind() != var1.kind() ? false : (var2 = var0.key()) != null && var2 == var1.key();
    }

    private void ㅤࣺ࣬ࣾ() {
        this.finalRecipe = null;
        this.packageRecipe.clear();
        this.inputItemStackMap.clear();
        this.inputFluidStackMap.clear();
        this.outputItemStackMap.clear();
        this.outputFluidStackMap.clear();
        this.getRecipeLogic().markLastRecipeDirty();
    }

    public void attachConfigurators(@NotNull ConfiguratorPanel var1) {
        super.attachConfigurators(var1);
        var1.attachConfigurators(new IFancyConfigurator[]{new ParallelConfigurator(this)});
    }

    @Override
    public void customText(@NotNull List<Component> var1) {
        super.customText(var1);
        if (this.ㅤࣦࣵࣥ != null && !MultiblockPage.isScreenText()) {
            var1.add(Component.translatable("gtocore.tooltip.item.craft_step", new Object[]{this.packageRecipe.size() + " / " + this.ㅤࣦࣵࣥ.ㅤࣦࣵࣥ}));
        }
    }

    @Override
    public void addDisplayText(@NotNull List<Component> var1) {
        super.addDisplayText(var1);
        if (!this.isRemote() && this.ㅤࣦࣵࣥ != null) {
            if (this.finalRecipe != null) {
                long var2 = this.finalRecipe.getInputEUt();
                var1.add(ElectricText.power(var2).append(" (").append(ElectricText.tier(GTUtil.getFloorTierByVoltage(var2))).append(")"));
                var1.add(Component.literal("Duration: ").append(String.valueOf(this.finalRecipe.duration)));
            } else if (!this.ㅤ࣮ࣽࣨ.isEmpty()) {
                var1.add(Component.translatable("attributeslib.value.boolean.invalid"));

                for (GTRecipeDefinition var3 : this.ㅤ࣮ࣽࣨ) {
                    var1.add(Component.literal("Recipe: ").append(Component.translatable(var3.id.toString())));
                }
            }

            if (!this.packageRecipe.isEmpty()) {
                var1.add(Component.translatable("gtceu.io.import"));
                ObjectIterator var5 = this.inputItemStackMap.reference2LongEntrySet().fastIterator();

                while (var5.hasNext()) {
                    Entry var9;
                    if ((var9 = (Entry)var5.next()).getLongValue() > 0L) {
                        var1.add(((AEItemKey)var9.getKey()).getDisplayName().copy().append(" x").append(String.valueOf(var9.getLongValue())));
                    }
                }

                var5 = this.inputFluidStackMap.reference2LongEntrySet().fastIterator();

                while (var5.hasNext()) {
                    Entry var10;
                    if ((var10 = (Entry)var5.next()).getLongValue() > 0L) {
                        var1.add(((AEFluidKey)var10.getKey()).getDisplayName().copy().append(" x").append(String.valueOf(var10.getLongValue())));
                    }
                }

                var1.add(Component.translatable("gtceu.io.export"));
                var5 = this.outputItemStackMap.reference2LongEntrySet().fastIterator();

                while (var5.hasNext()) {
                    Entry var11;
                    if ((var11 = (Entry)var5.next()).getLongValue() > 0L) {
                        var1.add(((AEItemKey)var11.getKey()).getDisplayName().copy().append(" x").append(String.valueOf(var11.getLongValue())));
                    }
                }

                var5 = this.outputFluidStackMap.reference2LongEntrySet().fastIterator();

                while (var5.hasNext()) {
                    Entry var12;
                    if ((var12 = (Entry)var5.next()).getLongValue() > 0L) {
                        var1.add(((AEFluidKey)var12.getKey()).getDisplayName().copy().append(" x").append(String.valueOf(var12.getLongValue())));
                    }
                }
            }
        }
    }

    @Override
    public void addScreenReadouts(MultiblockPage var1) {
        super.addScreenReadouts(var1);
        var1.addReading("gtocore.tooltip.item.craft_step", MultiblockPage.cached(this::ㅤ࣮࣭ࣺ, EncapsulatorExecutionModuleMachine::ㅤࣦࣵࣥ));
    }

    private long ㅤ࣮࣭ࣺ() {
        int var1 = this.ㅤࣦࣵࣥ == null ? -1 : this.ㅤࣦࣵࣥ.ㅤࣦࣵࣥ;
        return (long)this.packageRecipe.size() << 32 | var1 & 4294967295L;
    }

    private static Component ㅤࣦࣵࣥ(long var0) {
        int var2 = (int)var0;
        return Component.literal(FormattingUtil.formatNumbers(var0 >>> 32) + " / " + (var2 < 0 ? "-" : FormattingUtil.formatNumbers(var2)));
    }

    @Override
    public void addControls(ControlPanel var1) {
        super.addControls(var1);
        var1.addServerButton(ㅤࣺ࣬ࣾ, ㅤࣰࣥࣳ, this::ㅤࣹࣳࣷ, new Component[0])
            .disabled(() -> this.ㅤࣦࣵࣥ == null || this.finalRecipe != null || this.packageRecipe.size() >= this.ㅤࣦࣵࣥ.ㅤࣦࣵࣥ, ㅤࣲ࣯ࣣ);
        var1.addServerButton(ㅤ࣮࣭ࣺ, ㅤ࣭ࣩࣶ, this::ㅤࣥࣼࣷ, new Component[0])
            .disabled(() -> this.ㅤࣦࣵࣥ == null || this.finalRecipe != null || this.packageRecipe.isEmpty(), ㅤࣲࣦࣻ);
        var1.addServerButton(ㅤࣦࣨࣻ, ㅤࣹࣦ࣪, this::ㅤࣱࣳࣥ, new Component[]{ㅤࣱࣳࣥ}).disabled(() -> this.ㅤࣦࣵࣥ == null || this.finalRecipe == null, ㅤ࣭ࣤࣳ);
        var1.addServerButton(ㅤࣥࣼࣷ, ㅤࣲࣶࣥ, this::ㅤࣦࣨࣻ, new Component[0]).disabled(() -> this.ㅤࣦࣵࣥ == null, ㅤࣹࣳࣷ);
    }

    private void ㅤࣦࣨࣻ() {
        this.ㅤࣺ࣬ࣾ();
        this.ㅤ࣮ࣽࣨ.clear();
    }

    private void ㅤࣱࣳࣥ() {
        if (this.finalRecipe != null && this.inputItem(AEItems.BLANK_PATTERN, 1L)) {
            ArrayList var1 = new ArrayList();
            ArrayList var2 = new ArrayList();
            ObjectIterator var3 = this.inputItemStackMap.reference2LongEntrySet().fastIterator();

            while (var3.hasNext()) {
                Entry var4;
                if ((var4 = (Entry)var3.next()).getLongValue() > 0L) {
                    var1.add(new GenericStack((AEKey)var4.getKey(), var4.getLongValue()));
                }
            }

            var3 = this.inputFluidStackMap.reference2LongEntrySet().fastIterator();

            while (var3.hasNext()) {
                Entry var9;
                if ((var9 = (Entry)var3.next()).getLongValue() > 0L) {
                    var1.add(new GenericStack((AEKey)var9.getKey(), var9.getLongValue()));
                }
            }

            var3 = this.outputItemStackMap.reference2LongEntrySet().fastIterator();

            while (var3.hasNext()) {
                Entry var10;
                if ((var10 = (Entry)var3.next()).getLongValue() > 0L) {
                    var2.add(new GenericStack((AEKey)var10.getKey(), var10.getLongValue()));
                }
            }

            var3 = this.outputFluidStackMap.reference2LongEntrySet().fastIterator();

            while (var3.hasNext()) {
                Entry var11;
                if ((var11 = (Entry)var3.next()).getLongValue() > 0L) {
                    var2.add(new GenericStack((AEKey)var11.getKey(), var11.getLongValue()));
                }
            }

            AEItemKey var8;
            if ((var8 = AEItemKey.of(PatternDetailsHelper.encodeProcessingPattern(var1.toArray(new GenericStack[0]), var2.toArray(new GenericStack[0]))))
                != null) {
                this.output(var8, 1L);
            }
        }
    }

    private void ㅤࣥࣼࣷ() {
        if (this.finalRecipe == null && !this.packageRecipe.isEmpty()) {
            RecipeBuilder var1 = this.getRecipeBuilder();
            double var2 = 0.0;
            ObjectIterator var4 = this.packageRecipe.reference2LongEntrySet().fastIterator();

            while (var4.hasNext()) {
                Entry var5 = (Entry)var4.next();
                var2 += ((GTRecipeDefinition)var5.getKey()).getInputEUt() * ((GTRecipeDefinition)var5.getKey()).duration * var5.getLongValue();
            }

            long var24 = this.getOverclockVoltage();
            double var6 = var2 / var24;
            int var12 = this.getOverclockLimit();
            var1.EUt(var6 >= var12 ? var24 : Math.max(1L, (long)(var24 * var6 / var12))).ㅤࣹࣳࣷ((int)Math.max(Math.max(1.0, var6), var12));
            ObjectIterator var13 = this.outputItemStackMap.reference2LongEntrySet().fastIterator();

            while (var13.hasNext()) {
                Entry var3;
                AEItemKey var25 = (AEItemKey)(var3 = (Entry)var13.next()).getKey();
                long var8 = var3.getLongValue();
                if (this.inputItemStackMap.containsKey(var25)) {
                    long var10;
                    if ((var10 = this.inputItemStackMap.getLong(var25)) >= var8) {
                        if ((var10 = var10 - var8) > 0L) {
                            this.inputItemStackMap.put(var25, var10);
                        } else {
                            this.inputItemStackMap.removeLong(var25);
                        }

                        var13.remove();
                    } else {
                        var8 -= var10;
                        var3.setValue(var8);
                        this.inputItemStackMap.removeLong(var25);
                    }
                }
            }

            ObjectIterator var14 = this.outputFluidStackMap.reference2LongEntrySet().fastIterator();

            while (var14.hasNext()) {
                Entry var19;
                AEFluidKey var26 = (AEFluidKey)(var19 = (Entry)var14.next()).getKey();
                long var28 = var19.getLongValue();
                if (this.inputFluidStackMap.containsKey(var26)) {
                    long var31;
                    if ((var31 = this.inputFluidStackMap.getLong(var26)) >= var28) {
                        if ((var31 = var31 - var28) > 0L) {
                            this.inputFluidStackMap.put(var26, var31);
                        } else {
                            this.inputFluidStackMap.removeLong(var26);
                        }

                        var14.remove();
                    } else {
                        var28 -= var31;
                        var19.setValue(var28);
                        this.inputFluidStackMap.removeLong(var26);
                    }
                }
            }

            ObjectIterator var15 = this.inputItemStackMap.reference2LongEntrySet().fastIterator();

            while (var15.hasNext()) {
                Entry var20;
                if ((var20 = (Entry)var15.next()).getLongValue() > 0L) {
                    var1.inputItems(KeyIngredient.exact((AEKey)var20.getKey()), (long)var20.getLongValue());
                }
            }

            ObjectIterator var16 = this.inputFluidStackMap.reference2LongEntrySet().fastIterator();

            while (var16.hasNext()) {
                Entry var21;
                if ((var21 = (Entry)var16.next()).getLongValue() > 0L) {
                    var1.ㅤࣦࣨࣻ(KeyIngredient.exact((AEKey)var21.getKey()), var21.getLongValue());
                }
            }

            ObjectIterator var17 = this.outputItemStackMap.reference2LongEntrySet().fastIterator();

            while (var17.hasNext()) {
                Entry var22;
                if ((var22 = (Entry)var17.next()).getLongValue() > 0L) {
                    var1.outputItems(KeyIngredient.exact((AEKey)var22.getKey()), (long)var22.getLongValue());
                }
            }

            ObjectIterator var18 = this.outputFluidStackMap.reference2LongEntrySet().fastIterator();

            while (var18.hasNext()) {
                Entry var23;
                if ((var23 = (Entry)var18.next()).getLongValue() > 0L) {
                    var1.outputFluids(KeyIngredient.exact((AEKey)var23.getKey()), var23.getLongValue());
                }
            }

            this.finalRecipe = var1.build();
        }
    }

    private void ㅤࣹࣳࣷ() {
        if (this.ㅤࣦࣵࣥ != null && this.ㅤࣩࣴࣻ != GTRecipeTypes.DUMMY_RECIPES && this.finalRecipe == null && this.packageRecipe.size() < this.ㅤࣦࣵࣥ.ㅤࣦࣵࣥ) {
            this.findRecipe(
                this.ㅤࣩࣴࣻ,
                (var1, var2) -> this.ㅤࣦࣵࣥ != null
                    && this.ㅤࣦࣵࣥ.isFormed()
                    && this.ㅤࣦࣵࣥ.ㅤࣺ࣬ࣾ.getInt(var2.recipeType) >= var2.tier
                    && this.getOverclockTier() >= var2.tier
                    && this.ㅤࣦࣵࣥ(var1, var2),
                null
            );
        }
    }

    private boolean ㅤࣦࣵࣥ(RecipeHandlerUnit var1, GTRecipeDefinition var2) {
        if (this.checkConditions(var1, var2)) {
            long var3 = this.getParallel();
            this.packageRecipe.addTo(var2, var3);
            ContentList var5 = var2.itemInputs;

            for (int var6 = 0; var6 < var5.size(); var6++) {
                if (var5.isConsumable(var6)) {
                    KeyIngredient var7 = var5.ingredient(var6);
                    long var8 = Keys.multiply(var3, var5.amount(var6));
                    var1.forEachKey(AEKeyTypes.ITEMS, true, (var4, var5x) -> {
                        if (KeyIngredient.accepts(var7, var4.getUid(), var4)) {
                            this.inputItemStackMap.addTo((AEItemKey)var4, var8);
                            return true;
                        } else {
                            return false;
                        }
                    });
                }
            }

            ContentList var15 = var2.fluidInputs;

            for (int var16 = 0; var16 < var15.size(); var16++) {
                if (var15.isConsumable(var16)) {
                    KeyIngredient var18 = var15.ingredient(var16);
                    long var9 = Keys.multiply(var3, var15.amount(var16));
                    var1.forEachKey(AEKeyTypes.FLUIDS, true, (var4, var5x) -> {
                        if (KeyIngredient.accepts(var18, var4.getUid(), var4)) {
                            this.inputFluidStackMap.addTo((AEFluidKey)var4, var9);
                            return true;
                        } else {
                            return false;
                        }
                    });
                }
            }

            ContentList var17 = var2.itemOutputs;

            for (int var19 = 0; var19 < var17.size(); var19++) {
                AEKey var12;
                long var21;
                if ((var21 = this.ㅤࣦࣵࣥ(var17, var19, var3, var2.tier)) > 0L && (var12 = var17.ingredient(var19).displayKey()) instanceof AEItemKey) {
                    AEItemKey var11 = (AEItemKey)var12;
                    this.outputItemStackMap.addTo(var11, var21);
                }
            }

            ContentList var20 = var2.fluidOutputs;

            for (int var22 = 0; var22 < var20.size(); var22++) {
                long var10;
                AEKey var13;
                if ((var10 = this.ㅤࣦࣵࣥ(var20, var22, var3, var2.tier)) > 0L && (var13 = var20.ingredient(var22).displayKey()) instanceof AEFluidKey) {
                    AEFluidKey var14 = (AEFluidKey)var13;
                    this.outputFluidStackMap.addTo(var14, var10);
                }
            }

            return true;
        } else {
            return false;
        }
    }

    private long ㅤࣦࣵࣥ(ContentList var1, int var2, long var3, int var5) {
        var5 = ChanceBoostFunction.OVERCLOCK.getBoostedChance(var1.chance(var2), var1.boost(var2), var5, this.getOverclockTier());
        if (MathUtil.saturatedCast((double)var3 * var5) < 10000L) {
            return 0L;
        }

        long var6 = Keys.multiply(var3, var1.amount(var2));
        if (var5 < 10000) {
            var6 = (long)((double)var6 * var5 / 10000.0);
        }

        return var6;
    }

    @Override
    public long getMaxParallel() {
        return this.customParallelTrait.getMaxParallel();
    }

    @Override
    public long getMinParallel() {
        return this.customParallelTrait.getMinParallel();
    }

    @Override
    public long getParallel() {
        return this.customParallelTrait.getParallel();
    }

    @Override
    public void setParallel(long var1) {
        this.customParallelTrait.setParallel(var1);
    }

    public GTRecipeDefinition createCustomRecipe(RecipeHandlerUnit var1) {
        if (this.finalRecipe != null && this.ㅤࣦࣵࣥ != null && this.ㅤࣦࣵࣥ.isFormed() && this.ㅤࣦࣵࣥ.getRecipeLogic().isWorking()) {
            ObjectIterator var2 = this.packageRecipe.reference2LongEntrySet().fastIterator();

            while (var2.hasNext()) {
                if (!this.ㅤࣦࣵࣥ.ㅤࣺ࣬ࣾ.containsKey(((GTRecipeDefinition)((Entry)var2.next()).getKey()).recipeType)) {
                    return null;
                }
            }

            return this.finalRecipe;
        } else {
            return null;
        }
    }

    @Override
    public Component getStorageSlotLabel() {
        return IStorageMultiblock.SLOT_MACHINE;
    }
}
