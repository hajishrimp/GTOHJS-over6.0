package com.gtolib.api.machine.impl;

import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import com.gregtechceu.gtceu.api.GTValues;
import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity;
import com.gregtechceu.gtceu.api.gui.fancy.ConfiguratorPanel;
import com.gregtechceu.gtceu.api.item.MetaMachineItem;
import com.gregtechceu.gtceu.api.machine.MachineDefinition;
import com.gregtechceu.gtceu.api.machine.MetaMachine;
import com.gregtechceu.gtceu.api.machine.feature.IDataStickInteractable;
import com.gregtechceu.gtceu.api.machine.feature.multiblock.IMultiPart;
import com.gregtechceu.gtceu.api.recipe.GTRecipeDefinition;
import com.gregtechceu.gtceu.api.recipe.GTRecipeType;
import com.gregtechceu.gtceu.api.recipe.handler.ICustomRecipeLogicHolder;
import com.gregtechceu.gtceu.api.recipe.handler.RecipeHandlerUnit;
import com.gregtechceu.gtceu.api.transfer.key.KeyInventory;
import com.gregtechceu.gtceu.uiwidgets.multiblock.MultiblockPage;
import com.gto.datasynclib.annotations.SyncToClient;
import com.gtocore.common.data.GTORecipeDataKeys;
import com.gtocore.common.data.GTORecipeTypes;
import com.gtolib.ㅤࣸࣼࣴ;
import com.gtolib.api.annotation.DataGeneratorScanned;
import com.gtolib.api.annotation.language.RegisterLanguage;
import com.gtolib.api.machine.feature.multiblock.IHighlightMachine;
import com.gtolib.api.machine.multiblock.TierCasingMultiblockMachine;
import com.gtolib.utils.MachineUtils;
import it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap;
import it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

@DataGeneratorScanned
public final class ProcessingEncapsulatorMachine
    extends TierCasingMultiblockMachine
    implements IDataStickInteractable,
    ICustomRecipeLogicHolder,
    IHighlightMachine {
    @RegisterLanguage(cn = "\u6700\u5927\u5408\u6210\u6b65\u9aa4", en = "Max Craft Steps")
    private static final Component ㅤࣦࣨࣻ = Component.translatable("gtocore.machine.processing_encapsulator.max_craft_steps");
    @SyncToClient
    private final List<BlockPos> highlightPos = new ArrayList<>();
    private int ㅤࣱࣳࣥ;
    int ㅤࣦࣵࣥ;
    private final List<ㅤࣸࣼࣴ> ㅤࣥࣼࣷ = new ArrayList<>(4);
    final Reference2IntOpenHashMap<GTRecipeType> ㅤࣺ࣬ࣾ = new Reference2IntOpenHashMap();
    public final ReferenceOpenHashSet<GTRecipeType> ㅤ࣮࣭ࣺ = new ReferenceOpenHashSet();

    public ProcessingEncapsulatorMachine(MetaMachineBlockEntity var1) {
        super(var1, GTORecipeDataKeys.INTEGRAL_FRAMEWORK_TIER, GTORecipeDataKeys.GLASS_TIER);
    }

    public boolean supportLockRecipe() {
        return false;
    }

    public boolean hasOverclockConfig() {
        return false;
    }

    public boolean hasBatchConfig() {
        return false;
    }

    public void attachConfigurators(ConfiguratorPanel var1) {
        super.attachConfigurators(var1);
        this.attachHighlightConfigurators(var1);
    }

    @Override
    public void onPartScan(@NotNull IMultiPart var1) {
        super.onPartScan(var1);
        if (var1 instanceof ㅤࣸࣼࣴ var2) {
            this.ㅤࣥࣼࣷ.add(var2);
            this.addSubscription(var2.ㅤࣦࣵࣥ().addChangedListener(this::ㅤࣦࣵࣥ));
        }
    }

    protected void onStructureFormedAfter() {
        super.onStructureFormedAfter();
        this.ㅤࣦࣵࣥ(true);
    }

    @Override
    public void onStructureFormed() {
        this.ㅤࣥࣼࣷ.clear();
        super.onStructureFormed();
        this.highlightPos.clear();
        BlockPos var1 = MachineUtils.getOffsetPos(26, 0, this.getFrontFacing(), this.getPos());

        for (byte var2 = 3; var2 < 34; var2 += 6) {
            for (byte var3 = -1; var3 < 2; var3 += 2) {
                int var4 = var2 * var3;
                this.highlightPos.add(var1.offset(22, var4, 0));
                this.highlightPos.add(var1.offset(-22, var4, 0));
                this.highlightPos.add(var1.offset(0, var4, 22));
                this.highlightPos.add(var1.offset(0, var4, -22));
            }
        }

        for (byte var5 = -1; var5 < 2; var5 += 2) {
            int var6 = var5 * 40;
            this.highlightPos.add(var1.offset(34, var6, 5));
            this.highlightPos.add(var1.offset(34, var6, -5));
            this.highlightPos.add(var1.offset(-34, var6, 5));
            this.highlightPos.add(var1.offset(-34, var6, -5));
        }

        if (this.getCasingTier(GTORecipeDataKeys.GLASS_TIER) < 11) {
            this.ㅤࣦࣵࣥ = 0;
        } else {
            this.ㅤࣦࣵࣥ = 32 * (1 << this.getCasingTier(GTORecipeDataKeys.GLASS_TIER) - 11);
        }

        this.ㅤࣦࣵࣥ();
    }

    @Override
    public void onStructureInvalid() {
        super.onStructureInvalid();
        this.ㅤࣦࣵࣥ = 0;
        this.highlightPos.clear();
        this.ㅤࣥࣼࣷ.clear();
    }

    public void onWorking() {
        super.onWorking();
        this.ㅤࣦࣵࣥ(false);
    }

    public void ㅤࣦࣵࣥ() {
        this.ㅤࣺ࣬ࣾ.clear();
        int var1 = this.getCasingTier(GTORecipeDataKeys.INTEGRAL_FRAMEWORK_TIER);
        Iterator var2 = this.ㅤࣥࣼࣷ.iterator();

        while (var2.hasNext()) {
            KeyInventory var3 = ((ㅤࣸࣼࣴ)var2.next()).ㅤࣦࣵࣥ().storage;
            int var4 = 0;

            for (int var5 = var3.size(); var4 < var5; var4++) {
                AEKey var6;
                AEItemKey var11;
                Item var12;
                MetaMachineItem var13;
                MachineDefinition var14;
                if ((var6 = var3.keyAt(var4)) instanceof AEItemKey
                    && (var12 = (var11 = (AEItemKey)var6).getItem()) instanceof MetaMachineItem
                    && (var14 = (var13 = (MetaMachineItem)var12).getDefinition()).getTier() <= var1
                    && var14.getRecipeTypes().length > 0
                    && var14.getRecipeTypes()[0] != GTORecipeTypes.DUMMY_RECIPES) {
                    GTRecipeType[] var7;
                    int var8 = (var7 = var14.getRecipeTypes()).length;

                    for (int var9 = 0; var9 < var8; var9++) {
                        GTRecipeType var10 = var7[var9];
                        this.ㅤࣺ࣬ࣾ.put(var10, var14.getTier());
                    }
                }
            }
        }

        this.ㅤ࣮࣭ࣺ.forEach(var1x -> this.ㅤࣺ࣬ࣾ.put(var1x, 14));
    }

    private void ㅤࣦࣵࣥ(boolean var1) {
        if (var1 || this.getOffsetTimer() % 40 == 0) {
            this.ㅤࣱࣳࣥ = 0;
            Level var4;
            if ((var4 = this.getLevel()) == null) {
                return;
            }

            for (BlockPos var3 : this.highlightPos) {
                MetaMachine var5;
                EncapsulatorExecutionModuleMachine var6;
                if ((var5 = getMachine(var4, var3)) instanceof EncapsulatorExecutionModuleMachine
                    && (var6 = (EncapsulatorExecutionModuleMachine)var5).isFormed()) {
                    if (var6.ㅤࣦࣵࣥ != this) {
                        var6.getRecipeLogic().updateTickSubscription();
                    }

                    var6.ㅤࣦࣵࣥ = this;
                    this.ㅤࣱࣳࣥ++;
                }
            }
        }
    }

    @Override
    public void customText(@NotNull List<Component> var1) {
        super.customText(var1);
        this.ㅤࣦࣵࣥ(false);
        if (!MultiblockPage.isScreenText()) {
            var1.add(
                Component.translatable("cover.advanced_energy_detector.max")
                    .append(Component.translatable("gtocore.tooltip.item.craft_step", new Object[]{this.ㅤࣦࣵࣥ}))
            );
            var1.add(Component.translatable("gtocore.machine.module", new Object[]{this.ㅤࣱࣳࣥ}));
        }
    }

    @Override
    public void addScreenReadouts(MultiblockPage var1) {
        super.addScreenReadouts(var1);
        var1.addLine(ㅤࣦࣨࣻ, MultiblockPage.numberText(() -> this.ㅤࣦࣵࣥ, ""));
        var1.addReading("gtocore.machine.module", MultiblockPage.numberText(() -> this.ㅤࣱࣳࣥ, ""));
    }

    @Override
    public void addDisplayText(@NotNull List<Component> var1) {
        super.addDisplayText(var1);
        var1.add(Component.translatable("gtceu.machine.available_recipe_map_1.tooltip", new Object[]{""}));
        this.ㅤࣺ࣬ࣾ.keySet().forEach(var1x -> var1.add(Component.translatable(var1x.registryName.toLanguageKey())));
    }

    @Override
    public List<BlockPos> getHighlightPos() {
        return this.highlightPos;
    }

    public InteractionResult onDataStickUse(Player var1, ItemStack var2) {
        if (this.isRemote()) {
            return InteractionResult.sidedSuccess(true);
        }

        var2.getOrCreateTag().putLong("pos", this.getPos().asLong());
        var2.setHoverName(
            Component.translatable(
                "gtceu.machine.me.import_part.data_stick.name", new Object[]{Component.translatable(this.getDefinition().getDescriptionId())}
            )
        );
        return InteractionResult.SUCCESS;
    }

    public GTRecipeDefinition createCustomRecipe(RecipeHandlerUnit var1) {
        return this.getTier() > 11 ? this.getRecipeBuilder().ㅤࣹࣳࣷ(400).EUt(GTValues.VA[this.getTier()]).build() : null;
    }
}
