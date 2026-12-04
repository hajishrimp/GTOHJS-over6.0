package com.gtolib.api.machine;

import appeng.api.stacks.AEFluidKey;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKeyTypes;
import appeng.api.storage.StorageAccess;
import com.google.common.collect.Table;
import com.google.common.collect.Tables;
import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity;
import com.gregtechceu.gtceu.api.gui.GuiTextures;
import com.gregtechceu.gtceu.api.gui.editor.EditableMachineUI;
import com.gregtechceu.gtceu.api.gui.fancy.ConfiguratorPanel;
import com.gregtechceu.gtceu.api.gui.fancy.IFancyConfigurator;
import com.gregtechceu.gtceu.api.gui.fancy.IFancyConfiguratorButton.Toggle;
import com.gregtechceu.gtceu.api.item.tool.GTToolType;
import com.gregtechceu.gtceu.api.machine.TieredMachine;
import com.gregtechceu.gtceu.api.machine.fancyconfigurator.CircuitFancyConfigurator;
import com.gregtechceu.gtceu.api.machine.feature.IAutoOutputBoth;
import com.gregtechceu.gtceu.api.machine.feature.ICleanroomProvider;
import com.gregtechceu.gtceu.api.machine.feature.IFancyUIMachine;
import com.gregtechceu.gtceu.api.machine.feature.IMachineLife;
import com.gregtechceu.gtceu.api.machine.feature.IMufflableMachine;
import com.gregtechceu.gtceu.api.machine.feature.IRecipeLogicMachine;
import com.gregtechceu.gtceu.api.machine.feature.IVoidable;
import com.gregtechceu.gtceu.api.machine.feature.IVoidable.VoidingMode;
import com.gregtechceu.gtceu.api.machine.feature.multiblock.IInputLimitableMachine;
import com.gregtechceu.gtceu.api.machine.trait.IRecipeHandlerTrait;
import com.gregtechceu.gtceu.api.machine.trait.NotifiableInventory;
import com.gregtechceu.gtceu.api.machine.trait.RecipeLogic;
import com.gregtechceu.gtceu.api.misc.TickTimeMonitor;
import com.gregtechceu.gtceu.api.recipe.GTRecipeType;
import com.gregtechceu.gtceu.api.recipe.handler.IO;
import com.gregtechceu.gtceu.api.recipe.handler.IRecipeHandler;
import com.gregtechceu.gtceu.api.recipe.handler.IRecipeHandlerHolder.RecipeHandlerCache;
import com.gregtechceu.gtceu.api.recipe.info.FluidRecipeInfo;
import com.gregtechceu.gtceu.api.recipe.info.ItemRecipeInfo;
import com.gregtechceu.gtceu.api.recipe.ui.GTRecipeTypeUI.RecipeHolder;
import com.gregtechceu.gtceu.api.transfer.key.KeyInventory;
import com.gregtechceu.gtceu.common.data.GTTickTimeMonitors;
import com.gregtechceu.gtceu.uiwidgets.icon.WidgetIcons;
import com.gregtechceu.gtceu.uiwidgets.recipe.RecipeMachinePage;
import com.gto.datasynclib.annotations.SaveToDisk;
import com.gto.datasynclib.annotations.SyncToClient;
import com.gto.datasynclib.datastream.DataComponentMap;
import com.gtocore.common.machine.multiblock.part.ProgrammableHatchPartMachine;
import com.gtocore.common.machine.multiblock.part.ProgrammableHatchPartMachine.ProgrammableCircuitHandler;
import com.gtolib.api.machine.feature.IEnhancedRecipeLogicMachine;
import com.hepdd.gtmthings.api.machine.IProgrammableMachine;
import com.lowdragmc.lowdraglib.gui.texture.ResourceTexture;
import com.lowdragmc.lowdraglib.gui.widget.Widget;
import com.lowdragmc.lowdraglib.syncdata.ISubscription;
import com.suried.gtoutils.schedule.Schedulers;
import com.suried.gtoutils.schedule.Task;
import it.unimi.dsi.fastutil.ints.Int2IntFunction;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.function.BiFunction;
import javax.annotation.ParametersAreNonnullByDefault;
import lombok.Generated;
import net.minecraft.MethodsReturnNonnullByDefault;
import net.minecraft.Util;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

@ParametersAreNonnullByDefault
@MethodsReturnNonnullByDefault
public class SimpleNoEnergyMachine
    extends TieredMachine
    implements IAutoOutputBoth,
    IFancyUIMachine,
    IMachineLife,
    IMufflableMachine,
    IInputLimitableMachine,
    IEnhancedRecipeLogicMachine,
    IProgrammableMachine {
    @SaveToDisk
    @SyncToClient(scheduleUpdate = true)
    protected Direction outputFacingItems;
    @SaveToDisk
    @SyncToClient(scheduleUpdate = true)
    protected Direction outputFacingFluids;
    @SaveToDisk(defaultValue = "false")
    @SyncToClient(scheduleUpdate = true)
    protected boolean autoOutputItems;
    @SaveToDisk(defaultValue = "false")
    @SyncToClient(scheduleUpdate = true)
    protected boolean autoOutputFluids;
    @SaveToDisk(defaultValue = "false")
    protected boolean allowInputFromOutputSideItems;
    @SaveToDisk(defaultValue = "false")
    protected boolean allowInputFromOutputSideFluids;
    @SaveToDisk
    protected final NotifiableInventory<AEItemKey> circuitInventory;
    @Nullable
    protected Task ㅤࣦࣵࣥ;
    @Nullable
    protected ISubscription ㅤࣺ࣬ࣾ;
    @Nullable
    protected ISubscription ㅤ࣮࣭ࣺ;
    @SaveToDisk
    @SyncToClient
    protected final RecipeLogic recipeLogic;
    protected GTRecipeType[] ㅤࣦࣨࣻ;
    @SaveToDisk(defaultValue = "0")
    protected int activeRecipeType;
    protected final Int2IntFunction ㅤ࣯ࣴ࣪;
    @Nullable
    protected ICleanroomProvider ㅤࣱࣳࣥ;
    @SaveToDisk
    protected final NotifiableInventory<AEItemKey> importItems;
    @SaveToDisk
    protected final NotifiableInventory<AEItemKey> exportItems;
    @SaveToDisk
    protected final NotifiableInventory<AEFluidKey> importFluids;
    @SaveToDisk
    protected final NotifiableInventory<AEFluidKey> exportFluids;
    protected final RecipeHandlerCache ㅤࣥࣼࣷ = new RecipeHandlerCache();
    @SaveToDisk(defaultValue = "false")
    @SyncToClient
    protected boolean isMuffled;
    @SaveToDisk(defaultValue = "VOID_NONE")
    @SyncToClient
    protected VoidingMode voidingMode = VoidingMode.VOID_NONE;
    protected boolean ㅤࣹࣳࣷ;
    private TickTimeMonitor ㅤࣲࣦࣻ;
    public static final BiFunction<ResourceLocation, GTRecipeType, EditableMachineUI> EDITABLE_UI_CREATOR = Util.memoize(
        (var0, var1) -> new EditableMachineUI(
            "simple",
            var0,
            () -> RecipeMachinePage.page(var1.getRecipeUI().createEditableUITemplate(false, false).createDefault(), new Widget[0]),
            (var0x, var1x) -> {
                if (var1x instanceof SimpleNoEnergyMachine var3) {
                    Table var2;
                    (var2 = Tables.newCustomTable(new EnumMap(IO.class), LinkedHashMap::new)).put(IO.IN, ItemRecipeInfo.INSTANCE, var3.importItems.storage);
                    var2.put(IO.OUT, ItemRecipeInfo.INSTANCE, var3.exportItems.storage);
                    var2.put(IO.IN, FluidRecipeInfo.INSTANCE, var3.importFluids.storage);
                    var2.put(IO.OUT, FluidRecipeInfo.INSTANCE, var3.exportFluids.storage);
                    var3.getRecipeType()
                        .getRecipeUI()
                        .createEditableUITemplate(false, false)
                        .setupUI(
                            var0x, new RecipeHolder(var3.recipeLogic::getProgressPercent, var2, new DataComponentMap(), Collections.emptyList(), false, false)
                        );
                }
            }
        )
    );

    public SimpleNoEnergyMachine(MetaMachineBlockEntity var1, int var2, Int2IntFunction var3, Object... var4) {
        super(var1, var2);
        this.ㅤ࣯ࣴ࣪ = var3;
        this.recipeLogic = this.createRecipeLogic();
        this.importItems = this.ㅤࣦࣨࣻ();
        this.exportItems = this.ㅤ࣯ࣴ࣪();
        this.importFluids = this.ㅤࣱࣳࣥ();
        this.exportFluids = this.ㅤࣥࣼࣷ();
        this.outputFacingItems = this.hasFrontFacing() ? this.getFrontFacing().getOpposite() : Direction.UP;
        this.outputFacingFluids = this.outputFacingItems;
        this.circuitInventory = this.ㅤ࣮࣭ࣺ();
    }

    private NotifiableInventory<AEItemKey> ㅤ࣮࣭ࣺ() {
        return new ProgrammableCircuitHandler(this);
    }

    private NotifiableInventory<AEItemKey> ㅤࣦࣨࣻ() {
        NotifiableInventory var1;
        if ((var1 = NotifiableInventory.items(this, this.getRecipeType().getMaxInputs(ItemRecipeInfo.INSTANCE), IO.IN).setFilter(var0 -> {
            AEItemKey var1x;
            return !(var0 instanceof AEItemKey) || !ProgrammableHatchPartMachine.isConfiguredVirtualProvider((var1x = (AEItemKey)var0).getReadOnlyStack());
        })).storage.size() == 0) {
            var1.setAvailable(false);
        }

        return var1;
    }

    private NotifiableInventory<AEItemKey> ㅤ࣯ࣴ࣪() {
        NotifiableInventory var1;
        if ((var1 = NotifiableInventory.items(this, this.getRecipeType().getMaxOutputs(ItemRecipeInfo.INSTANCE), IO.OUT)).storage.size() == 0) {
            var1.setAvailable(false);
        }

        return var1;
    }

    private NotifiableInventory<AEFluidKey> ㅤࣱࣳࣥ() {
        NotifiableInventory var1;
        if ((var1 = NotifiableInventory.fluids(
                    this, this.getRecipeType().getMaxInputs(FluidRecipeInfo.INSTANCE), ((Integer)this.ㅤ࣯ࣴ࣪.apply(this.getTier())).intValue(), IO.IN
                ))
                .storage
                .size()
            == 0) {
            var1.setAvailable(false);
        }

        return var1;
    }

    private NotifiableInventory<AEFluidKey> ㅤࣥࣼࣷ() {
        NotifiableInventory var1;
        if ((var1 = NotifiableInventory.fluids(
                    this, this.getRecipeType().getMaxOutputs(FluidRecipeInfo.INSTANCE), ((Integer)this.ㅤ࣯ࣴ࣪.apply(this.getTier())).intValue(), IO.OUT
                ))
                .storage
                .size()
            == 0) {
            var1.setAvailable(false);
        }

        return var1;
    }

    public void onLoad() {
        super.onLoad();
        this.setInputLimit(this.isInputLimit());
        EnumMap<IO, List<IRecipeHandler>> var1 = new EnumMap<>(IO.class);
        IRecipeHandlerTrait[] var2;
        int var3 = (var2 = (IRecipeHandlerTrait[])this.getTraits(IRecipeHandlerTrait.class)).length;

        for (int var4 = 0; var4 < var3; var4++) {
            IRecipeHandlerTrait var5;
            if ((var5 = var2[var4]).isAvailable() && var5.getHandlerIO() != IO.NONE) {
                var1.computeIfAbsent(var5.getHandlerIO(), var0 -> new ArrayList<>()).add(var5);
            }
        }

        this.ㅤࣥࣼࣷ.addHandlerLists(this, var1, this.recipeLogic::updateTickSubscription);
        if (!this.isRemote()) {
            Level var7;
            if ((var7 = this.getLevel()) instanceof ServerLevel) {
                ServerLevel var6;
                Schedulers.of(var6 = (ServerLevel)var7).schedule(this::ㅤࣹࣳࣷ);
            }

            this.ㅤࣺ࣬ࣾ = this.exportItems.addChangedListener(this::ㅤࣹࣳࣷ);
            this.ㅤ࣮࣭ࣺ = this.exportFluids.addChangedListener(this::ㅤࣹࣳࣷ);
        }
    }

    public void onUnload() {
        super.onUnload();
        this.ㅤࣥࣼࣷ.clear();
        if (this.ㅤࣺ࣬ࣾ != null) {
            this.ㅤࣺ࣬ࣾ.unsubscribe();
            this.ㅤࣺ࣬ࣾ = null;
        }

        if (this.ㅤ࣮࣭ࣺ != null) {
            this.ㅤ࣮࣭ࣺ.unsubscribe();
            this.ㅤ࣮࣭ࣺ = null;
        }
    }

    public void onMachineRemoved() {
        this.clearInventory(this.importItems.storage);
        this.clearInventory(this.exportItems.storage);
    }

    @Nullable
    public ICleanroomProvider getCleanroom() {
        return this.ㅤࣱࣳࣥ;
    }

    public void setCleanroom(@Nullable ICleanroomProvider var1) {
        this.ㅤࣱࣳࣥ = var1;
    }

    public boolean isMuffled() {
        return this.isMuffled;
    }

    public void setMuffled(boolean var1) {
        this.isMuffled = var1;
    }

    public boolean hasAutoOutputFluid() {
        return this.exportFluids.size() > 0;
    }

    public boolean hasAutoOutputItem() {
        return this.exportItems.size() > 0;
    }

    @Nullable
    public Direction getOutputFacingFluids() {
        return this.hasAutoOutputFluid() ? this.outputFacingFluids : null;
    }

    @Nullable
    public Direction getOutputFacingItems() {
        return this.hasAutoOutputItem() ? this.outputFacingItems : null;
    }

    public void setAutoOutputItems(boolean var1) {
        if (this.hasAutoOutputItem()) {
            this.autoOutputItems = var1;
            this.ㅤࣹࣳࣷ();
        }
    }

    public void setAutoOutputFluids(boolean var1) {
        if (this.hasAutoOutputFluid()) {
            this.autoOutputFluids = var1;
            this.ㅤࣹࣳࣷ();
        }
    }

    public void setOutputFacingFluids(@Nullable Direction var1) {
        if (this.hasAutoOutputFluid()) {
            this.clearDirectionCache();
            this.outputFacingFluids = var1;
            this.ㅤࣹࣳࣷ();
        }
    }

    public void setOutputFacingItems(@Nullable Direction var1) {
        if (this.hasAutoOutputItem()) {
            this.clearDirectionCache();
            this.outputFacingItems = var1;
            this.ㅤࣹࣳࣷ();
        }
    }

    public void onNeighborChanged(Block var1, BlockPos var2, boolean var3) {
        super.onNeighborChanged(var1, var2, var3);
        this.ㅤࣹࣳࣷ();
    }

    private void ㅤࣹࣳࣷ() {
        if (this.getLevel() != null) {
            Direction var1 = this.getOutputFacingItems();
            Direction var2 = this.getOutputFacingFluids();
            if ((
                    !this.autoOutputItems
                        || this.exportItems.isEmpty()
                        || var1 == null
                        || !this.holder
                            .blockEntityDirectionCache
                            .hasAdjacentTarget(this.getLevel(), this.getPos(), var1, AEKeyTypes.ITEMS, StorageAccess.INSERT)
                )
                && (
                    !this.autoOutputFluids
                        || this.exportFluids.isEmpty()
                        || var2 == null
                        || !this.holder
                            .blockEntityDirectionCache
                            .hasAdjacentTarget(this.getLevel(), this.getPos(), var2, AEKeyTypes.FLUIDS, StorageAccess.INSERT)
                )) {
                if (this.ㅤࣦࣵࣥ != null) {
                    this.ㅤࣦࣵࣥ.cancel();
                    this.ㅤࣦࣵࣥ = null;
                }
            } else {
                if (this.ㅤࣲࣦࣻ == null) {
                    this.ㅤࣲࣦࣻ = this.holder.monitorTick(GTTickTimeMonitors.AUTO_OUTPUT, this::ㅤࣲ࣯ࣣ);
                }

                this.ㅤࣦࣵࣥ = this.subscribeServerTick(this.ㅤࣦࣵࣥ, this.ㅤࣲࣦࣻ, 20);
            }
        }
    }

    private void ㅤࣲ࣯ࣣ() {
        if (this.autoOutputFluids && this.getOutputFacingFluids() != null) {
            this.exportFluids.exportToNearby(new Direction[]{this.getOutputFacingFluids()});
        }

        if (this.autoOutputItems && this.getOutputFacingItems() != null) {
            this.exportItems.exportToNearby(new Direction[]{this.getOutputFacingItems()});
        }

        this.ㅤࣹࣳࣷ();
    }

    public boolean isFacingValid(Direction var1) {
        return var1 != this.getOutputFacingItems() && var1 != this.getOutputFacingFluids() ? super.isFacingValid(var1) : false;
    }

    public void attachConfigurators(ConfiguratorPanel var1) {
        var1.attachConfigurators(
            new IFancyConfigurator[]{
                new Toggle(WidgetIcons.POWER_OFF, WidgetIcons.POWER_ON, this::isWorkingEnabled, (var1x, var2x) -> this.setWorkingEnabled(var2x))
                    .setTooltipsSupplier(var0 -> List.of(Component.translatable(var0 ? "behaviour.soft_hammer.enabled" : "behaviour.soft_hammer.disabled")))
            }
        );
        IVoidable.attachConfigurators(var1, this);
        IRecipeLogicMachine.attachRecipeLockConfigurator(var1, this);
        IInputLimitableMachine.super.attachConfigurators(var1);
        var1.attachConfigurators(new IFancyConfigurator[]{new CircuitFancyConfigurator(this.circuitInventory.storage)});
        Direction[] var2;
        int var3 = (var2 = Direction.values()).length;

        for (int var4 = 0; var4 < var3; var4++) {
            Direction var5 = var2[var4];
            IFancyConfigurator var6;
            if (this.self().getCoverContainer().hasCover(var5) && (var6 = this.self().getCoverContainer().getCoverAtSide(var5).getConfigurator()) != null) {
                var1.attachConfigurators(new IFancyConfigurator[]{var6});
            }
        }
    }

    public ResourceTexture sideTips(Player var1, BlockPos var2, BlockState var3, Set<GTToolType> var4, Direction var5) {
        if (!var4.contains(GTToolType.WRENCH) || var1.isShiftKeyDown() || this.hasFrontFacing() && var5 == this.getFrontFacing()) {
            return !var4.contains(GTToolType.SCREWDRIVER) || var5 != this.getOutputFacingItems() && var5 != this.getOutputFacingFluids()
                ? super.sideTips(var1, var2, var3, var4, var5)
                : GuiTextures.TOOL_ALLOW_INPUT;
        } else {
            return GuiTextures.TOOL_IO_FACING_ROTATION;
        }
    }

    public void setAllowInputFromOutputSideItems(boolean var1) {
        this.clearDirectionCache();
        this.allowInputFromOutputSideItems = var1;
    }

    public void setAllowInputFromOutputSideFluids(boolean var1) {
        this.clearDirectionCache();
        this.allowInputFromOutputSideFluids = var1;
    }

    public void setVoidingMode(VoidingMode var1) {
        this.voidingMode = var1;
    }

    public VoidingMode getVoidingMode() {
        return this.voidingMode;
    }

    public boolean isProgrammable() {
        return this.ㅤࣹࣳࣷ;
    }

    public void setProgrammable(boolean var1) {
        this.ㅤࣹࣳࣷ = var1;
    }

    public boolean hasInputLimitConfig() {
        return IInputLimitableMachine.configurable(new KeyInventory[]{this.importItems.storage, this.importFluids.storage});
    }

    public boolean isInputLimit() {
        return IInputLimitableMachine.limited(new KeyInventory[]{this.importItems.storage, this.importFluids.storage});
    }

    public void setInputLimit(boolean var1) {
        IInputLimitableMachine.limit(var1, new KeyInventory[]{this.importItems.storage, this.importFluids.storage});
    }

    @Generated
    public boolean isAutoOutputItems() {
        return this.autoOutputItems;
    }

    @Generated
    public boolean isAutoOutputFluids() {
        return this.autoOutputFluids;
    }

    @Generated
    public boolean isAllowInputFromOutputSideItems() {
        return this.allowInputFromOutputSideItems;
    }

    @Generated
    public boolean isAllowInputFromOutputSideFluids() {
        return this.allowInputFromOutputSideFluids;
    }

    @Generated
    public NotifiableInventory<AEItemKey> ㅤࣦࣵࣥ() {
        return this.circuitInventory;
    }

    @Generated
    public RecipeLogic getRecipeLogic() {
        return this.recipeLogic;
    }

    @Generated
    public void setAvailableRecipeTypesCache(GTRecipeType[] var1) {
        this.ㅤࣦࣨࣻ = var1;
    }

    @Generated
    public GTRecipeType[] getAvailableRecipeTypesCache() {
        return this.ㅤࣦࣨࣻ;
    }

    @Generated
    public void setActiveRecipeType(int var1) {
        this.activeRecipeType = var1;
    }

    @Generated
    public int getActiveRecipeType() {
        return this.activeRecipeType;
    }

    @Generated
    public Int2IntFunction ㅤࣺ࣬ࣾ() {
        return this.ㅤ࣯ࣴ࣪;
    }

    @Generated
    public RecipeHandlerCache getRecipeHandlerCache() {
        return this.ㅤࣥࣼࣷ;
    }
}
