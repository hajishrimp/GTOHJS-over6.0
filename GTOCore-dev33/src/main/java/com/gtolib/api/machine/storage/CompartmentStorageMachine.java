package com.gtolib.api.machine.storage;

import appeng.api.stacks.AEFluidKey;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.AEKeyType;
import appeng.api.storage.AEKeyFilter;
import appeng.api.storage.StorageAccess;
import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity;
import com.gregtechceu.gtceu.api.capability.IControllable;
import com.gregtechceu.gtceu.api.gui.GuiTextures;
import com.gregtechceu.gtceu.api.item.tool.GTToolType;
import com.gregtechceu.gtceu.api.machine.TieredMachine;
import com.gregtechceu.gtceu.api.machine.feature.IAutoOutputFluid;
import com.gregtechceu.gtceu.api.machine.feature.IAutoOutputItem;
import com.gregtechceu.gtceu.api.machine.feature.IDropSaveMachine;
import com.gregtechceu.gtceu.api.machine.feature.IInteractedMachine;
import com.gregtechceu.gtceu.api.machine.feature.IStorageAppearance;
import com.gregtechceu.gtceu.api.machine.trait.ICapabilityTrait;
import com.gregtechceu.gtceu.api.machine.trait.MachineTrait;
import com.gregtechceu.gtceu.api.machine.trait.StorageAppearance;
import com.gregtechceu.gtceu.api.misc.TickTimeMonitor;
import com.gregtechceu.gtceu.api.recipe.handler.IO;
import com.gregtechceu.gtceu.api.transfer.forge.ForgeFluidAdapter;
import com.gregtechceu.gtceu.api.transfer.key.IKeyHandler;
import com.gregtechceu.gtceu.api.transfer.key.KeyInventory;
import com.gregtechceu.gtceu.api.transfer.key.KeyTransfer;
import com.gregtechceu.gtceu.api.transfer.key.Keys;
import com.gregtechceu.gtceu.api.transfer.key.MEStorageProvider;
import com.gregtechceu.gtceu.api.transfer.key.MEStorageProviderIndex;
import com.gregtechceu.gtceu.common.data.GTTickTimeMonitors;
import com.gregtechceu.gtceu.uipro.UIElement;
import com.gregtechceu.gtceu.uipro.data.RPC;
import com.gregtechceu.gtceu.uipro.elements.Button;
import com.gregtechceu.gtceu.uipro.elements.FluidSlot;
import com.gregtechceu.gtceu.uipro.elements.Form;
import com.gregtechceu.gtceu.uipro.elements.IconToggle;
import com.gregtechceu.gtceu.uipro.elements.ItemSlot;
import com.gregtechceu.gtceu.uipro.elements.NumberField;
import com.gregtechceu.gtceu.uipro.elements.PhantomFluidSlot;
import com.gregtechceu.gtceu.uipro.elements.PhantomItemSlot;
import com.gregtechceu.gtceu.uipro.elements.StatusPanel;
import com.gregtechceu.gtceu.uipro.styletemplate.UITheme;
import com.gregtechceu.gtceu.uiwidgets.icon.WidgetIcons;
import com.gregtechceu.gtceu.uiwidgets.inventory.HatchViews;
import com.gto.datasynclib.annotations.AdditionalHolder;
import com.gto.datasynclib.annotations.SaveToDisk;
import com.gto.datasynclib.annotations.SyncToClient;
import com.gtolib.ㅤࣣࣣࣨ;
import com.gtolib.ㅤࣴࣨ࣪;
import com.gtolib.ㅤࣹࣩࣶ;
import com.gtolib.api.annotation.KeepName;
import com.gtolib.api.capability.ISuperStorage;
import com.lowdragmc.lowdraglib.gui.texture.GuiTextureGroup;
import com.lowdragmc.lowdraglib.gui.texture.IGuiTexture;
import com.lowdragmc.lowdraglib.gui.widget.Widget;
import com.suried.gtoutils.schedule.Schedulers;
import com.suried.gtoutils.schedule.Task;
import java.util.Iterator;
import java.util.UUID;
import lombok.Generated;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.TagKey;
import net.minecraft.util.Unit;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.HitResult.Type;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.fluids.FluidActionResult;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.IItemHandlerModifiable;
import net.minecraftforge.items.ItemHandlerHelper;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3f;

public final class CompartmentStorageMachine
    extends TieredMachine
    implements IControllable,
    IAutoOutputFluid,
    IAutoOutputItem,
    IDropSaveMachine,
    IInteractedMachine,
    IStorageAppearance,
    MEStorageProvider,
    ISuperStorage {
    @AdditionalHolder
    @KeepName
    private final StorageAppearance storageAppearance = new StorageAppearance(this);
    private final boolean ㅤࣦࣵࣥ;
    private final long ㅤࣺ࣬ࣾ;
    @SaveToDisk(defaultValue = "-1")
    @SyncToClient
    private long maxAmount = -1L;
    @SyncToClient
    private int lockedCompartments;
    @SyncToClient
    private int voidingCompartments;
    @SaveToDisk(defaultValue = "false", listener = "loadLegacyLocked")
    private boolean locked;
    private static final Component ㅤ࣮࣭ࣺ = Component.translatable("gtceu.gui.fluid_lock.tooltip.enabled");
    private static final Component ㅤࣦࣨࣻ = Component.translatable("gtceu.gui.fluid_lock.tooltip.disabled");
    private static final Component ㅤ࣯ࣴ࣪ = Component.translatable("gtceu.gui.item_lock.tooltip.enabled");
    private static final Component ㅤࣱࣳࣥ = Component.translatable("gtceu.gui.item_lock.tooltip.disabled");
    private static final Component ㅤࣥࣼࣷ = Component.translatable("gtceu.gui.fluid_auto_output.tooltip.enabled");
    private static final Component ㅤࣹࣳࣷ = Component.translatable("gtceu.gui.fluid_auto_output.tooltip.disabled");
    private static final Component ㅤࣲ࣯ࣣ = Component.translatable("gtceu.gui.item_auto_output.tooltip.enabled");
    private static final Component ㅤࣲࣦࣻ = Component.translatable("gtceu.gui.item_auto_output.tooltip.disabled");
    private static final Component ㅤ࣭ࣤࣳ = Component.translatable("gtceu.gui.fluid_voiding_partial.tooltip.enabled");
    private static final Component ㅤࣰࣥࣳ = Component.translatable("gtceu.gui.fluid_voiding_partial.tooltip.disabled");
    private static final Component ㅤ࣭ࣩࣶ = Component.translatable("gtceu.gui.item_voiding_partial.tooltip.enabled");
    private static final Component ㅤࣹࣦ࣪ = Component.translatable("gtceu.gui.item_voiding_partial.tooltip.disabled");
    @SaveToDisk(defaultValue = "false", listener = "loadLegacyVoiding")
    private boolean voiding;
    @SaveToDisk(defaultValue = "false")
    @SyncToClient(scheduleUpdate = true)
    private boolean autoOutput;
    @SaveToDisk
    @SyncToClient(scheduleUpdate = true)
    private Direction outputFacing;
    @SaveToDisk(defaultValue = "false")
    private boolean allowInput;
    @SyncToClient
    final KeyInventory<AEKey> contents;
    @SyncToClient
    final KeyInventory<AEKey> locks;
    final CompartmentStorageMachine.ㅤࣩࣶࣤ ㅤࣲࣶࣥ;
    private final ㅤࣴࣨ࣪ ㅤࣩࣴࣻ = new ㅤࣴࣨ࣪(this);
    private final IKeyHandler<AEKey>[] ㅤ࣮ࣽࣨ;
    private final ForgeFluidAdapter[] ㅤࣹ࣪ࣵ;
    private Task ㅤ࣫ࣼࣴ;
    private final TickTimeMonitor ㅤࣱࣾࣧ = this.holder.monitorTick(GTTickTimeMonitors.AUTO_OUTPUT, this::ㅤࣹࣳࣷ);
    private UUID ㅤࣰࣶࣷ;
    private InteractionHand ㅤࣩ࣭ࣨ;
    private int ㅤ࣬ࣾࣨ = -1;
    private long ㅤࣲ࣮ࣤ;
    private long ㅤࣶࣵࣤ = -3L;

    public CompartmentStorageMachine(MetaMachineBlockEntity var1, int var2, long var3, int var5, boolean var6) {
        super(var1, var2);
        this.ㅤࣦࣵࣥ = var6;
        this.ㅤࣺ࣬ࣾ = var3;
        this.outputFacing = this.getFrontFacing().getOpposite();
        this.contents = var6 ? KeyInventory.fluids(var5, 9223372036854775807L) : KeyInventory.items(var5, 9223372036854775807L, false);
        this.locks = var6 ? KeyInventory.fluids(var5, 1L) : KeyInventory.items(var5, 1L, false);
        this.ㅤࣲࣶࣥ = new CompartmentStorageMachine.ㅤࣩࣶࣤ();
        this.contents.setOnChanged(this::ㅤ࣯ࣴ࣪);
        this.locks.setOnChanged(this::ㅤࣱࣳࣥ);
        this.ㅤ࣮ࣽࣨ = new IKeyHandler[var5];
        this.ㅤࣹ࣪ࣵ = var6 ? new ForgeFluidAdapter[var5] : null;

        for (int var7 = 0; var7 < var5; var7++) {
            this.ㅤ࣮ࣽࣨ[var7] = new CompartmentStorageMachine.ㅤࣩࣸࣻ(var7);
            if (var6) {
                this.ㅤࣹ࣪ࣵ[var7] = new ForgeFluidAdapter(this.ㅤ࣮ࣽࣨ[var7]);
            }
        }
    }

    @KeepName
    public long getMax() {
        return this.ㅤࣺ࣬ࣾ;
    }

    public IKeyHandler<AEKey> ㅤࣦࣵࣥ() {
        return this.ㅤࣲࣶࣥ;
    }

    public AEKey ㅤࣦࣵࣥ(int var1) {
        return this.locks.keyAt(var1);
    }

    public int ㅤࣺ࣬ࣾ() {
        return this.contents.size();
    }

    public long ㅤࣦࣵࣥ(int var1, AEKey var2, long var3, boolean var5) {
        return this.ㅤࣲࣶࣥ.ㅤࣦࣵࣥ(var1, var2, var3, var5);
    }

    public long ㅤ࣮࣭ࣺ() {
        return this.maxAmount < 0L ? this.getMax() : Math.min(this.maxAmount, this.getMax());
    }

    public void ㅤࣦࣵࣥ(long var1) {
        long var3 = this.getMax();
        this.maxAmount = var1 >= var3 ? -1L : Math.clamp(var1, Math.min(var3, this.ㅤࣺ࣬ࣾ()), var3);
        this.ㅤࣱࣳࣥ();
    }

    public void ㅤࣦࣵࣥ(boolean var1) {
        this.voidingCompartments = var1 ? (1 << this.ㅤࣺ࣬ࣾ()) - 1 : 0;
        this.ㅤࣱࣳࣥ();
    }

    public boolean ㅤࣺ࣬ࣾ(int var1) {
        return (this.voidingCompartments & 1 << var1) != 0;
    }

    public void ㅤࣦࣵࣥ(int var1, boolean var2) {
        if (var2) {
            this.voidingCompartments |= 1 << var1;
        } else {
            this.voidingCompartments &= ~(1 << var1);
        }

        this.ㅤࣱࣳࣥ();
    }

    public boolean ㅤ࣮࣭ࣺ(int var1) {
        return (this.lockedCompartments & 1 << var1) != 0;
    }

    public void ㅤࣺ࣬ࣾ(int var1, boolean var2) {
        if (var2) {
            this.lockedCompartments |= 1 << var1;
        } else {
            this.lockedCompartments &= ~(1 << var1);
        }

        AEKey var3;
        if ((var3 = this.contents.keyAt(var1)) == null) {
            var3 = this.locks.keyAt(var1);
        }

        this.locks.set(var1, var2 ? var3 : null, var2 && var3 != null ? 1L : 0L);
        this.ㅤࣱࣳࣥ();
    }

    @KeepName
    private void loadLegacyLocked(boolean var1) {
        if (var1) {
            this.lockedCompartments = (1 << this.ㅤࣺ࣬ࣾ()) - 1;
        }

        this.locked = false;
    }

    @KeepName
    private void loadLegacyVoiding(boolean var1) {
        if (var1) {
            this.voidingCompartments = (1 << this.ㅤࣺ࣬ࣾ()) - 1;
        }

        this.voiding = false;
    }

    public static int ㅤࣦࣵࣥ(CompoundTag var0, String var1, int var2) {
        if (var0.contains(var1, 1)) {
            return var0.getBoolean(var1) ? (1 << var2) - 1 : 0;
        } else {
            return var0.getInt(var1);
        }
    }

    @Override
    public ㅤࣴࣨ࣪ gtolib$getStorageLink() {
        return this.ㅤࣩࣴࣻ;
    }

    @Override
    public void gtolib$setStorageLocked(boolean var1) {
        for (int var2 = 0; var2 < this.ㅤࣺ࣬ࣾ(); var2++) {
            this.ㅤࣺ࣬ࣾ(var2, var1);
        }
    }

    public void ㅤࣦࣵࣥ(int var1, @Nullable AEKey var2) {
        AEKey var3 = this.contents.keyAt(var1);
        if (var2 == null || var3 == null || var3 == var2) {
            if (var2 != null) {
                this.lockedCompartments |= 1 << var1;
            }

            this.locks.set(var1, var2, var2 == null ? 0L : 1L);
            this.ㅤࣱࣳࣥ();
        }
    }

    private void ㅤ࣯ࣴ࣪() {
        if (!this.isRemote()) {
            this.ㅤࣥࣼࣷ();
            this.ㅤࣱࣳࣥ();
        }
    }

    private void ㅤࣱࣳࣥ() {
        if (!this.isRemote()) {
            this.onChanged();
            this.requestSync();
            if (this.getLevel() != null) {
                this.ㅤࣩࣴࣻ.ㅤࣺ࣬ࣾ();
            }
        }
    }

    public void onLoad() {
        super.onLoad();
        MEStorageProviderIndex.add(this.getLevel(), this);
        ㅤࣹࣩࣶ.ㅤࣦࣵࣥ(this);
        Level var1;
        if ((var1 = this.getLevel()) instanceof ServerLevel) {
            ServerLevel var2;
            Schedulers.of(var2 = (ServerLevel)var1).schedule(this::ㅤࣥࣼࣷ);
        }
    }

    public void onUnload() {
        this.ㅤࣩࣴࣻ.ㅤ࣮࣭ࣺ();
        MEStorageProviderIndex.remove(this.getLevel(), this);
        super.onUnload();
    }

    public boolean savePickClone() {
        return false;
    }

    public boolean saveBreak() {
        return true;
    }

    public void saveToItem(CompoundTag var1) {
        this.saveCustomPersistedData(var1, true);
    }

    public void loadFromItem(CompoundTag var1) {
        this.loadCustomPersistedData(var1);
    }

    public void saveCustomPersistedData(@NotNull CompoundTag var1, boolean var2) {
        super.saveCustomPersistedData(var1, var2);
        if (!this.contents.isEmpty()) {
            var1.put("compartments", this.contents.serializeNBT());
        }

        if (!this.locks.isEmpty()) {
            var1.put("compartmentLocks", this.locks.serializeNBT());
        }

        if (this.lockedCompartments != 0) {
            var1.putInt("compartmentLocked", this.lockedCompartments);
        }

        if (this.voidingCompartments != 0) {
            var1.putInt("compartmentVoiding", this.voidingCompartments);
        }

        if (var2) {
            if (this.maxAmount >= 0L) {
                var1.putLong("storageCapacityLimit", this.maxAmount);
            }

            if (this.autoOutput) {
                var1.putBoolean("compartmentAutoOutput", true);
            }

            var1.putInt("compartmentOutput", this.outputFacing == null ? -1 : this.outputFacing.get3DDataValue());
            if (this.allowInput) {
                var1.putBoolean("compartmentAllowInput", true);
            }
        }

        this.ㅤࣩࣴࣻ.ㅤࣦࣵࣥ(var1, var2);
    }

    public void loadCustomPersistedData(@NotNull CompoundTag var1) {
        super.loadCustomPersistedData(var1);
        this.lockedCompartments = ㅤࣦࣵࣥ(var1, "compartmentLocked", this.ㅤࣺ࣬ࣾ());
        this.voidingCompartments = ㅤࣦࣵࣥ(var1, "compartmentVoiding", this.ㅤࣺ࣬ࣾ());
        if (var1.contains("compartments")) {
            this.contents.deserializeNBT(var1.get("compartments"));
            this.contents.markAsChanged();
        }

        if (var1.contains("compartmentLocks")) {
            this.locks.deserializeNBT(var1.get("compartmentLocks"));
            this.locks.markAsChanged();
        }

        if (var1.contains("compartmentOutput")) {
            this.maxAmount = var1.contains("storageCapacityLimit")
                ? var1.getLong("storageCapacityLimit")
                : (var1.contains("compartmentLimit") ? var1.getLong("compartmentLimit") : -1L);
            this.autoOutput = var1.getBoolean("compartmentAutoOutput");
            int var2 = var1.getInt("compartmentOutput");
            this.outputFacing = var2 < 0 ? null : Direction.from3DDataValue(var2);
            this.allowInput = var1.getBoolean("compartmentAllowInput");
        }

        this.ㅤࣩࣴࣻ.ㅤࣦࣵࣥ(var1);
    }

    @Nullable
    public IKeyHandler<AEItemKey> getItemHandlerCap(@Nullable Direction var1, boolean var2) {
        return !this.ㅤࣦࣵࣥ && var1 != this.getFrontFacing() ? super.getItemHandlerCap(var1, var2) : null;
    }

    @Nullable
    public IKeyHandler<AEFluidKey> getFluidHandlerCap(@Nullable Direction var1, boolean var2) {
        return this.ㅤࣦࣵࣥ && var1 != this.getFrontFacing() ? super.getFluidHandlerCap(var1, var2) : null;
    }

    public boolean hasAutoOutputItem() {
        return !this.ㅤࣦࣵࣥ;
    }

    public boolean hasAutoOutputFluid() {
        return this.ㅤࣦࣵࣥ;
    }

    public boolean isAutoOutputItems() {
        return !this.ㅤࣦࣵࣥ && this.autoOutput;
    }

    public boolean isAutoOutputFluids() {
        return this.ㅤࣦࣵࣥ && this.autoOutput;
    }

    public boolean isWorkingEnabled() {
        return this.autoOutput;
    }

    public void setWorkingEnabled(boolean var1) {
        this.setAutoOutputItems(var1);
    }

    public void setAutoOutputItems(boolean var1) {
        this.autoOutput = var1;
        this.ㅤࣥࣼࣷ();
        this.ㅤࣱࣳࣥ();
    }

    public void setAutoOutputFluids(boolean var1) {
        this.setAutoOutputItems(var1);
    }

    @Nullable
    public Direction getOutputFacingItems() {
        return this.ㅤࣦࣵࣥ ? null : this.outputFacing;
    }

    @Nullable
    public Direction getOutputFacingFluids() {
        return this.ㅤࣦࣵࣥ ? this.outputFacing : null;
    }

    public void setOutputFacingItems(@Nullable Direction var1) {
        this.outputFacing = var1;
        this.clearDirectionCache();
        this.ㅤࣥࣼࣷ();
        this.ㅤࣱࣳࣥ();
    }

    public void setOutputFacingFluids(@Nullable Direction var1) {
        this.setOutputFacingItems(var1);
    }

    public boolean isAllowInputFromOutputSideItems() {
        return this.allowInput;
    }

    public boolean isAllowInputFromOutputSideFluids() {
        return this.allowInput;
    }

    public void setAllowInputFromOutputSideItems(boolean var1) {
        this.allowInput = var1;
        this.clearDirectionCache();
        this.ㅤࣱࣳࣥ();
    }

    public void setAllowInputFromOutputSideFluids(boolean var1) {
        this.setAllowInputFromOutputSideItems(var1);
    }

    public boolean isFacingValid(@NotNull Direction var1) {
        return var1 != this.outputFacing && super.isFacingValid(var1);
    }

    public void onNeighborChanged(@NotNull Block var1, @NotNull BlockPos var2, boolean var3) {
        super.onNeighborChanged(var1, var2, var3);
        this.ㅤࣥࣼࣷ();
    }

    private void ㅤࣥࣼࣷ() {
        if (!this.isRemote() && this.getLevel() != null) {
            if (this.autoOutput
                && this.outputFacing != null
                && !this.contents.isEmpty()
                && this.holder
                    .blockEntityDirectionCache
                    .hasAdjacentTarget(this.getLevel(), this.getPos(), this.outputFacing, this.ㅤࣲࣶࣥ.keyType(), StorageAccess.INSERT)) {
                this.ㅤ࣫ࣼࣴ = this.subscribeServerTick(this.ㅤ࣫ࣼࣴ, this.ㅤࣱࣾࣧ, 20);
            } else {
                if (this.ㅤ࣫ࣼࣴ != null) {
                    this.ㅤ࣫ࣼࣴ.cancel();
                    this.ㅤ࣫ࣼࣴ = null;
                }
            }
        }
    }

    private void ㅤࣹࣳࣷ() {
        IKeyHandler var2;
        if (this.autoOutput
            && this.outputFacing != null
            && (
                var2 = this.holder
                    .blockEntityDirectionCache
                    .getAdjacentKeyHandler(this.getLevel(), this.getPos(), this.outputFacing, this.ㅤࣲࣶࣥ.keyType(), StorageAccess.INSERT)
            ) instanceof IKeyHandler) {
            IKeyHandler var1 = var2;
            AEKeyFilter var5 = this.getKeyCapFilter(this.outputFacing, IO.OUT, this.ㅤࣲࣶࣥ.keyType());

            for (int var3 = 0; var3 < this.ㅤࣺ࣬ࣾ(); var3++) {
                AEKey var4;
                if ((var4 = this.contents.keyAt(var3)) != null && (var5 == null || var5.matches(var4))) {
                    KeyTransfer.transferKey(this.ㅤ࣮ࣽࣨ[var3], var1, var4, 9223372036854775807L);
                }
            }
        }

        this.ㅤࣥࣼࣷ();
    }

    public int ㅤࣦࣵࣥ(BlockHitResult var1) {
        if (var1.getType() == Type.BLOCK && var1.getDirection() == this.getFrontFacing() && var1.getBlockPos().equals(this.getPos())) {
            Vector3f var3 = new Vector3f(
                (float)(var1.getLocation().x - this.getPos().getX() - 0.5),
                (float)(var1.getLocation().y - this.getPos().getY() - 0.5),
                (float)(var1.getLocation().z - this.getPos().getZ() - 0.5)
            );
            ㅤࣣࣣࣨ.ㅤࣺ࣬ࣾ(this.getFrontFacing(), this.getUpwardsFacing()).transformPosition(var3);
            float var2 = 0.5F - var3.x;
            float var4 = 0.5F - var3.y;
            if (!(var2 < 0.0625F) && !(var2 > 0.9375F) && !(var4 < 0.0625F) && !(var4 > 0.9375F) && (!(var4 > 0.4375F) || !(var4 < 0.5625F))) {
                return this.ㅤࣺ࣬ࣾ() == 4 && var2 > 0.4375F && var2 < 0.5625F
                    ? -1
                    : (var4 < 0.5F ? 0 : this.ㅤࣺ࣬ࣾ() / 2) + (this.ㅤࣺ࣬ࣾ() == 4 && var2 >= 0.5F ? 1 : 0);
            } else {
                return -1;
            }
        } else {
            return -1;
        }
    }

    public InteractionResult onUse(BlockState var1, Level var2, BlockPos var3, Player var4, InteractionHand var5, BlockHitResult var6) {
        int var9;
        if ((var9 = this.ㅤࣦࣵࣥ(var6)) < 0) {
            return InteractionResult.PASS;
        }

        if (!var2.isClientSide) {
            long var7 = var2.getGameTime();
            boolean var10 = var9 == this.ㅤ࣬ࣾࣨ && var5 == this.ㅤࣩ࣭ࣨ && var4.getUUID().equals(this.ㅤࣰࣶࣷ) && var7 > this.ㅤࣲ࣮ࣤ && var7 - this.ㅤࣲ࣮ࣤ <= 6L;
            this.ㅤ࣬ࣾࣨ = var9;
            this.ㅤࣩ࣭ࣨ = var5;
            this.ㅤࣰࣶࣷ = var4.getUUID();
            this.ㅤࣲ࣮ࣤ = var7;
            if (this.ㅤࣦࣵࣥ) {
                this.ㅤࣦࣵࣥ(var4, var5, var9, var10, false);
            } else {
                ItemStack var12;
                AEItemKey var14;
                if ((var14 = AEItemKey.of(var12 = var4.getItemInHand(var5))) != null) {
                    var12.shrink((int)this.ㅤࣲࣶࣥ.insert(var9, var14, var12.getCount(), false));
                }

                if (var10 && this.contents.keyAt(var9) != null) {
                    AEKey var11 = this.contents.keyAt(var9);
                    Iterator var13 = var4.getInventory().items.iterator();

                    while (var13.hasNext()) {
                        ItemStack var15;
                        if (AEItemKey.of(var15 = (ItemStack)var13.next()) == var11) {
                            var15.shrink((int)this.ㅤࣲࣶࣥ.insert(var9, var11, var15.getCount(), false));
                        }
                    }
                }
            }

            var4.getInventory().setChanged();
        }

        return InteractionResult.sidedSuccess(var2.isClientSide);
    }

    public boolean onLeftClick(Player var1, Level var2, InteractionHand var3, BlockPos var4, Direction var5) {
        ItemStack var9;
        HitResult var10;
        if (!(var9 = var1.getItemInHand(var3)).is((TagKey)GTToolType.WRENCH.itemTags.getFirst())
            && (!this.ㅤࣦࣵࣥ || var9.getCapability(ForgeCapabilities.FLUID_HANDLER_ITEM).isPresent())
            && (var10 = var1.pick(var1.getBlockReach(), 1.0F, false)) instanceof BlockHitResult) {
            BlockHitResult var11 = (BlockHitResult)var10;
            int var12;
            if ((var12 = this.ㅤࣦࣵࣥ(var11)) < 0) {
                return false;
            }

            if (!var2.isClientSide && var2.getGameTime() - this.ㅤࣶࣵࣤ >= 3L) {
                this.ㅤࣶࣵࣤ = var2.getGameTime();
                if (this.ㅤࣦࣵࣥ) {
                    this.ㅤࣦࣵࣥ(var1, var3, var12, var1.isShiftKeyDown(), true);
                } else {
                    AEKey var6;
                    if ((var6 = this.contents.keyAt(var12)) instanceof AEItemKey) {
                        AEItemKey var8 = (AEItemKey)var6;
                        long var13;
                        if ((var13 = this.ㅤࣲࣶࣥ.extract(var12, var8, var1.isShiftKeyDown() ? var8.getMaxStackSize() : 1L, false)) > 0L) {
                            ItemHandlerHelper.giveItemToPlayer(var1, var8.toStack((int)var13));
                        }
                    }
                }
            }

            return true;
        } else {
            return false;
        }
    }

    private void ㅤࣦࣵࣥ(Player var1, InteractionHand var2, int var3, boolean var4, boolean var5) {
        IItemHandler var6;
        if ((var6 = (IItemHandler)var1.getCapability(ForgeCapabilities.ITEM_HANDLER).orElse(null)) != null) {
            ItemStack var7 = var1.getItemInHand(var2);
            var1.setItemInHand(var2, this.ㅤࣦࣵࣥ(var7, var3, var1, var6, var4 ? var7.getCount() : 1, var5));
            if (var4 && !var5 && this.contents.keyAt(var3) != null) {
                NonNullList var8 = var1.getInventory().items;

                for (int var9 = 0; var9 < var8.size(); var9++) {
                    ItemStack var10;
                    if (!(var10 = (ItemStack)var8.get(var9)).isEmpty()) {
                        var8.set(var9, this.ㅤࣦࣵࣥ(var10, var3, var1, var6, var10.getCount(), false));
                    }
                }
            }

            var1.getInventory().setChanged();
        }
    }

    private ItemStack ㅤࣦࣵࣥ(ItemStack var1, int var2, Player var3, IItemHandler var4, int var5, boolean var6) {
        if (var3.isCreative()) {
            var5 = Math.min(var5, 1);
        }

        FluidActionResult var8;
        for (int var7 = 0;
            var7 < var5
                && !var1.isEmpty()
                && (var8 = var6
                        ? FluidUtil.tryFillContainerAndStow(var1, this.ㅤࣹ࣪ࣵ[var2], var4, 2147483647, var3, true)
                        : FluidUtil.tryEmptyContainerAndStow(var1, this.ㅤࣹ࣪ࣵ[var2], var4, 2147483647, var3, true))
                    .isSuccess();
            var7++
        ) {
            var1 = var8.getResult();
        }

        return var1;
    }

    @NotNull
    protected InteractionResult onWrenchClick(Player var1, @NotNull InteractionHand var2, @NotNull Direction var3, @NotNull BlockHitResult var4) {
        if (!var1.isShiftKeyDown() && var3 != this.getFrontFacing()) {
            if (!this.isRemote()) {
                this.setOutputFacingItems(var3 == this.outputFacing ? null : var3);
            }

            return InteractionResult.sidedSuccess(this.isRemote());
        } else {
            return super.onWrenchClick(var1, var2, var3, var4);
        }
    }

    @NotNull
    protected InteractionResult onScrewdriverClick(@NotNull Player var1, @NotNull InteractionHand var2, @NotNull Direction var3, @NotNull BlockHitResult var4) {
        if (var3 != this.outputFacing) {
            return InteractionResult.PASS;
        }

        if (!this.isRemote()) {
            this.setAllowInputFromOutputSideItems(!this.allowInput);
            var1.sendSystemMessage(
                Component.translatable(
                    this.allowInput ? "gtceu.machine.basic.input_from_output_side.allow" : "gtceu.machine.basic.input_from_output_side.disallow"
                )
            );
        }

        return InteractionResult.sidedSuccess(this.isRemote());
    }

    public Widget createUIWidget() {
        UIElement var1 = Form.page();
        StatusPanel var2 = new StatusPanel();
        int[] var3 = new int[]{0};

        for (int var4 = 0; var4 < this.ㅤࣺ࣬ࣾ(); var4++) {
            final int var5 = var4;
            Object var6;
            Widget var7;
            Object var8;
            if (this.ㅤࣦࣵࣥ) {
                var6 = FluidSlot.of(this.ㅤࣹ࣪ࣵ[var4], 0, true, true);
                var7 = (Widget)FluidSlot.of(this.ㅤࣹ࣪ࣵ[var4], 0, false, false).setSelected(() -> var3[0] == var5);
                var8 = PhantomFluidSlot.of(
                        null, 0, () -> Keys.displayFluid((AEFluidKey)this.locks.keyAt(var5)), var2x -> this.ㅤࣦࣵࣥ(var5, Keys.fluidType(var2x))
                    )
                    .xeiPhantom();
            } else {
                KeyInventory var9;
                ItemSlot var10 = ItemSlot.of(var9 = KeyInventory.items(1), 0, false, true);
                var9.setFilter(var2x -> this.ㅤࣲࣶࣥ.insert(var5, var2x, 1L, true) > 0L);
                var9.setOnChanged(() -> {
                    AEItemKey var4x = (AEItemKey)var9.keyAt(0);
                    if (!this.isRemote() && var4x != null) {
                        long var5x = var9.amountAt(0);
                        var9.set(0, null, 0L);
                        long var7x;
                        if ((var7x = var5x - this.ㅤࣲࣶࣥ.insert(var5, var4x, var5x, false)) > 0L && var10.getGui() != null) {
                            ItemHandlerHelper.giveItemToPlayer(var10.getGui().entityPlayer, var4x.toStack((int)var7x));
                        }
                    }
                });
                var10.setBackgroundTexture(new GuiTextureGroup(new IGuiTexture[]{UITheme.ITEM_SLOT, GuiTextures.IN_SLOT_OVERLAY}));
                var6 = var10;
                var7 = (Widget)ItemSlot.of(
                        new IItemHandlerModifiable() {
                            private AEItemKey ㅤ࣮࣭ࣺ;
                            private ItemStack ㅤࣦࣨࣻ = ItemStack.EMPTY;

                            public int getSlots() {
                                return 1;
                            }

                            @NotNull
                            public ItemStack getStackInSlot(int var1) {
                                AEItemKey var3x;
                                int var2x = (var3x = (AEItemKey)CompartmentStorageMachine.this.contents.keyAt(var5)) == null
                                    ? 0
                                    : (int)Math.min(CompartmentStorageMachine.this.contents.amountAt(var5), var3x.getMaxStackSize());
                                if (var3x != this.ㅤ࣮࣭ࣺ || var2x != this.ㅤࣦࣨࣻ.getCount()) {
                                    this.ㅤ࣮࣭ࣺ = var3x;
                                    this.ㅤࣦࣨࣻ = var3x == null ? ItemStack.EMPTY : var3x.toStack(var2x);
                                }

                                return this.ㅤࣦࣨࣻ;
                            }

                            public void setStackInSlot(int var1, @NotNull ItemStack var2x) {
                            }

                            @NotNull
                            public ItemStack insertItem(int var1, @NotNull ItemStack var2x, boolean var3x) {
                                return var2x;
                            }

                            @NotNull
                            public ItemStack extractItem(int var1, int var2x, boolean var3x) {
                                return ItemStack.EMPTY;
                            }

                            public int getSlotLimit(int var1) {
                                return 64;
                            }

                            public boolean isItemValid(int var1, @NotNull ItemStack var2x) {
                                return false;
                            }
                        },
                        0,
                        false,
                        false
                    )
                    .setSelected(() -> var3[0] == var5);
                var8 = PhantomItemSlot.of(
                        () -> Keys.displayStack((AEItemKey)this.locks.keyAt(var5)),
                        var2x -> this.ㅤࣦࣵࣥ(var5, AEItemKey.of(var2x)),
                        var2x -> this.contents.keyAt(var5) == null || var2x.isEmpty() || this.contents.keyAt(var5) == AEItemKey.of(var2x)
                    )
                    .xeiPhantom();
            }

            Button var13;
            (var13 = (Button)Button.icon(18, UITheme.ARROW_DOWN).tooltips(new Component[]{HatchViews.EXTRACT_STACK})).setOnServerClick(() -> {
                AEKey var4x;
                if (!this.ㅤࣦࣵࣥ && (var4x = this.contents.keyAt(var5)) instanceof AEItemKey) {
                    AEItemKey var3x = (AEItemKey)var4x;
                    long var6x;
                    if (var13.getGui() != null && (var6x = this.ㅤࣲࣶࣥ.extract(var5, var3x, var3x.getMaxStackSize(), false)) > 0L) {
                        ItemHandlerHelper.giveItemToPlayer(var13.getGui().entityPlayer, var3x.toStack((int)var6x));
                    }
                }
            });
            if (this.ㅤࣦࣵࣥ) {
                var13.setOnServerClick(() -> var3[0] = var5);
            }

            IconToggle var14 = IconToggle.of(WidgetIcons.ACCESS_PRIVATE, () -> this.ㅤ࣮࣭ࣺ(var5), var2x -> this.ㅤࣺ࣬ࣾ(var5, var2x))
                .onOffTooltips(this.ㅤࣦࣵࣥ ? ㅤ࣮࣭ࣺ : ㅤ࣯ࣴ࣪, this.ㅤࣦࣵࣥ ? ㅤࣦࣨࣻ : ㅤࣱࣳࣥ);
            IconToggle var11 = IconToggle.of(WidgetIcons.EXPORT, this::isWorkingEnabled, this::setWorkingEnabled)
                .onOffTooltips(this.ㅤࣦࣵࣥ ? ㅤࣥࣼࣷ : ㅤࣲ࣯ࣣ, this.ㅤࣦࣵࣥ ? ㅤࣹࣳࣷ : ㅤࣲࣦࣻ);
            IconToggle var12 = IconToggle.of(WidgetIcons.VOID_OVERFLOW, () -> this.ㅤࣺ࣬ࣾ(var5), var2x -> this.ㅤࣦࣵࣥ(var5, var2x))
                .onOffTooltips(this.ㅤࣦࣵࣥ ? ㅤ࣭ࣤࣳ : ㅤ࣭ࣩࣶ, this.ㅤࣦࣵࣥ ? ㅤࣰࣥࣳ : ㅤࣹࣦ࣪);
            var1.addChild(
                UIElement.centeredRow(18)
                    .addChild(
                        HatchViews.operations(
                            new Widget[]{
                                (Widget)var6,
                                HatchViews.group(new Widget[]{new CompartmentStorageMachine.ㅤ࣯ࣩࣥ(var7, var3, var5), var13}),
                                HatchViews.group(new Widget[]{var14, (Widget)var8}),
                                HatchViews.group(new Widget[]{var11, var12})
                            }
                        )
                    )
            );
        }

        var2.addLine(
            HatchViews.STORED, HatchViews.amountText(() -> this.contents.amountAt(var3[0]), () -> this.ㅤࣲࣶࣥ.slotLimit(var3[0]), this.ㅤࣦࣵࣥ ? "mB" : null)
        );
        var1.addChild(
            Form.numberRow(
                HatchViews.CAPACITY_LIMIT,
                NumberField.ofLong(162, this::ㅤ࣮࣭ࣺ, this::ㅤࣦࣵࣥ, () -> Math.min(this.getMax(), this.ㅤࣺ࣬ࣾ()), this::getMax),
                new Component[]{HatchViews.CAPACITY_LIMIT_TIP}
            )
        );
        var1.addChild(var2);
        return var1;
    }

    @Generated
    public StorageAppearance getStorageAppearance() {
        return this.storageAppearance;
    }

    @Generated
    public boolean ㅤࣦࣨࣻ() {
        return this.ㅤࣦࣵࣥ;
    }

    final class ㅤࣩࣶࣤ extends MachineTrait implements ICapabilityTrait, IKeyHandler<AEKey> {
        ㅤࣩࣶࣤ() {
            super(CompartmentStorageMachine.this);
        }

        public AEKeyType keyType() {
            return CompartmentStorageMachine.this.contents.keyType();
        }

        public int size() {
            return CompartmentStorageMachine.this.ㅤࣺ࣬ࣾ();
        }

        public AEKey keyAt(int var1) {
            return CompartmentStorageMachine.this.contents.keyAt(var1);
        }

        public long amountAt(int var1) {
            return CompartmentStorageMachine.this.contents.amountAt(var1);
        }

        public long slotLimit(int var1) {
            long var2;
            return (var2 = CompartmentStorageMachine.this.ㅤ࣮࣭ࣺ()) / this.size() + (var1 < var2 % this.size() ? 1 : 0);
        }

        public long insert(int var1, AEKey var2, long var3, boolean var5) {
            long var6 = this.ㅤࣦࣵࣥ(var1, var2, var3, var5);
            return CompartmentStorageMachine.this.ㅤࣺ࣬ࣾ(var1) && this.ㅤࣦࣵࣥ(var1, var2) ? var3 : var6;
        }

        private boolean ㅤࣦࣵࣥ(int var1, AEKey var2) {
            return (CompartmentStorageMachine.this.locks.keyAt(var1) == null || CompartmentStorageMachine.this.locks.keyAt(var1) == var2)
                && (CompartmentStorageMachine.this.contents.keyAt(var1) == null || CompartmentStorageMachine.this.contents.keyAt(var1) == var2);
        }

        long ㅤࣦࣵࣥ(int var1, AEKey var2, long var3, boolean var5) {
            if (var1 >= 0 && var1 < this.size() && var3 > 0L) {
                AEKey var6;
                if (((var6 = CompartmentStorageMachine.this.locks.keyAt(var1)) == null || var6 == var2)
                    && (CompartmentStorageMachine.this.contents.keyAt(var1) == null || CompartmentStorageMachine.this.contents.keyAt(var1) == var2)) {
                    long var7;
                    long var9 = (var7 = this.slotLimit(var1) - CompartmentStorageMachine.this.contents.amountAt(var1)) > 0L
                        ? CompartmentStorageMachine.this.contents.insert(var1, var2, Math.min(var3, var7), var5)
                        : 0L;
                    if (!var5 && var9 > 0L && CompartmentStorageMachine.this.ㅤ࣮࣭ࣺ(var1) && var6 == null) {
                        CompartmentStorageMachine.this.locks.set(var1, var2, 1L);
                    }

                    return var9;
                } else {
                    return 0L;
                }
            } else {
                return 0L;
            }
        }

        public long insert(AEKey var1, long var2, boolean var4) {
            long var5 = var2;
            boolean var7 = false;

            for (int var8 = 0; var8 < 2; var8++) {
                for (int var9 = 0; var9 < this.size() && var5 > 0L; var9++) {
                    if (CompartmentStorageMachine.this.contents.amountAt(var9) > 0L == (var8 == 0) && this.ㅤࣦࣵࣥ(var9, var1)) {
                        var7 |= CompartmentStorageMachine.this.ㅤࣺ࣬ࣾ(var9);
                        var5 -= this.ㅤࣦࣵࣥ(var9, var1, var5, var4);
                    }
                }
            }

            return var7 ? var2 : var2 - var5;
        }

        public long extract(int var1, AEKey var2, long var3, boolean var5) {
            return CompartmentStorageMachine.this.contents.extract(var1, var2, var3, var5);
        }

        public boolean isDirectKey() {
            return true;
        }
    }

    static final class ㅤ࣯ࣩࣥ extends UIElement {
        private final int[] ㅤࣦࣵࣥ;
        private final int ㅤࣺ࣬ࣾ;
        private final RPC<Unit> ㅤ࣮࣭ࣺ;

        ㅤ࣯ࣩࣥ(Widget var1, int[] var2, int var3) {
            this.ㅤࣦࣵࣥ = var2;
            this.ㅤࣺ࣬ࣾ = var3;
            this.layout(var0 -> var0.size(18.0F, 18.0F));
            this.addChild(var1);
            this.ㅤ࣮࣭ࣺ = this.addRPC(var2x -> var2[0] = var3);
        }

        @OnlyIn(Dist.CLIENT)
        public boolean mouseClicked(double var1, double var3, int var5) {
            if (var5 == 0 && this.isMouseOverElement(var1, var3)) {
                this.ㅤࣦࣵࣥ[0] = this.ㅤࣺ࣬ࣾ;
                this.ㅤ࣮࣭ࣺ.send(Unit.INSTANCE);
                return true;
            } else {
                return super.mouseClicked(var1, var3, var5);
            }
        }
    }

    final class ㅤࣩࣸࣻ implements IKeyHandler<AEKey> {
        private final int ㅤࣺ࣬ࣾ;

        ㅤࣩࣸࣻ(int var2) {
            this.ㅤࣺ࣬ࣾ = var2;
        }

        public AEKeyType keyType() {
            return CompartmentStorageMachine.this.ㅤࣲࣶࣥ.keyType();
        }

        public int size() {
            return 1;
        }

        public AEKey keyAt(int var1) {
            return CompartmentStorageMachine.this.ㅤࣲࣶࣥ.keyAt(this.ㅤࣺ࣬ࣾ);
        }

        public long amountAt(int var1) {
            return CompartmentStorageMachine.this.ㅤࣲࣶࣥ.amountAt(this.ㅤࣺ࣬ࣾ);
        }

        public long slotLimit(int var1) {
            return CompartmentStorageMachine.this.ㅤࣲࣶࣥ.slotLimit(this.ㅤࣺ࣬ࣾ);
        }

        public long insert(int var1, AEKey var2, long var3, boolean var5) {
            return CompartmentStorageMachine.this.ㅤࣲࣶࣥ.insert(this.ㅤࣺ࣬ࣾ, var2, var3, var5);
        }

        public long extract(int var1, AEKey var2, long var3, boolean var5) {
            return CompartmentStorageMachine.this.ㅤࣲࣶࣥ.extract(this.ㅤࣺ࣬ࣾ, var2, var3, var5);
        }

        public boolean isDirectKey() {
            return true;
        }
    }
}
