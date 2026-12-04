package com.gtolib.api.machine.storage;

import appeng.api.stacks.AEFluidKey;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.AEKeyType;
import appeng.api.stacks.AEKeyTypes;
import appeng.api.stacks.KeyCounter;
import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity;
import com.gregtechceu.gtceu.api.machine.MetaMachine;
import com.gregtechceu.gtceu.api.machine.feature.IDropSaveMachine;
import com.gregtechceu.gtceu.api.machine.feature.IInteractedMachine;
import com.gregtechceu.gtceu.api.machine.feature.IStorageAppearance;
import com.gregtechceu.gtceu.api.machine.trait.ICapabilityTrait;
import com.gregtechceu.gtceu.api.machine.trait.MachineTrait;
import com.gregtechceu.gtceu.api.machine.trait.StorageAppearance;
import com.gregtechceu.gtceu.api.transfer.forge.ForgeFluidAdapter;
import com.gregtechceu.gtceu.api.transfer.key.IKeyHandler;
import com.gregtechceu.gtceu.api.transfer.key.MEStorageProvider;
import com.gregtechceu.gtceu.api.transfer.key.MEStorageProviderIndex;
import com.gregtechceu.gtceu.uipro.elements.Form;
import com.gregtechceu.gtceu.uipro.elements.Label;
import com.gto.datasynclib.annotations.AdditionalHolder;
import com.gtolib.ㅤࣹࣥࣥ;
import com.gtolib.ㅤࣹࣺࣼ;
import com.gtolib.ㅤࣹࣼࣾ;
import com.gtolib.api.annotation.KeepName;
import com.lowdragmc.lowdraglib.gui.widget.Widget;
import lombok.Generated;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Direction.Axis;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.fluids.FluidActionResult;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraftforge.items.IItemHandler;

public abstract class SuperStorageAccessMachine extends MetaMachine implements IDropSaveMachine, IInteractedMachine, IStorageAppearance, MEStorageProvider {
    private static final Component ㅤࣦࣵࣥ = Component.translatable("gtceu.gui.storage_appearance.help");
    @AdditionalHolder
    @KeepName
    private final StorageAppearance storageAppearance = new StorageAppearance(this);
    private final SuperStorageAccessMachine.ㅤࣩࣸࣻ<AEItemKey> ㅤࣺ࣬ࣾ = new SuperStorageAccessMachine.ㅤࣩࣸࣻ(AEKeyTypes.ITEMS);
    private final SuperStorageAccessMachine.ㅤࣩࣸࣻ<AEFluidKey> ㅤ࣮࣭ࣺ = new SuperStorageAccessMachine.ㅤࣩࣸࣻ(AEKeyTypes.FLUIDS);
    private final ForgeFluidAdapter ㅤࣦࣨࣻ = new ForgeFluidAdapter(this.ㅤ࣮࣭ࣺ);
    boolean ㅤ࣯ࣴ࣪;

    public SuperStorageAccessMachine(MetaMachineBlockEntity var1) {
        super(var1);
    }

    protected abstract ㅤࣹࣥࣥ ㅤࣦࣵࣥ();

    public Widget createUIWidget() {
        return Form.page().addChild(Label.constant(162, ㅤࣦࣵࣥ));
    }

    public boolean savePickClone() {
        return false;
    }

    public boolean saveBreak() {
        return this.storageAppearance.getBlock() != Blocks.AIR;
    }

    public void saveToItem(CompoundTag var1) {
        this.saveCustomPersistedData(var1, true);
    }

    public void loadFromItem(CompoundTag var1) {
        this.loadCustomPersistedData(var1);
    }

    public void onLoad() {
        super.onLoad();
        this.ㅤ࣯ࣴ࣪ = true;
        MEStorageProviderIndex.add(this.getLevel(), this);
    }

    public void onUnload() {
        this.ㅤ࣯ࣴ࣪ = false;
        MEStorageProviderIndex.remove(this.getLevel(), this);
        super.onUnload();
    }

    public InteractionResult onUse(BlockState var1, Level var2, BlockPos var3, Player var4, InteractionHand var5, BlockHitResult var6) {
        if (ㅤࣦࣵࣥ(this.getFrontFacing(), var3, var6) && !ㅤࣹࣼࣾ.ㅤࣦࣵࣥ(var4.getItemInHand(var5))) {
            if (!var2.isClientSide) {
                IItemHandler var7 = (IItemHandler)var4.getCapability(ForgeCapabilities.ITEM_HANDLER).orElse(null);
                if (var4.isShiftKeyDown()) {
                    var4.getInventory().items.replaceAll(var3x -> this.ㅤࣦࣵࣥ(var3x, var7, var4));
                    if (var5 == InteractionHand.OFF_HAND) {
                        var4.setItemInHand(var5, this.ㅤࣦࣵࣥ(var4.getItemInHand(var5), var7, var4));
                    }
                } else {
                    var4.setItemInHand(var5, this.ㅤࣦࣵࣥ(var4.getItemInHand(var5), var7, var4));
                }

                var4.getInventory().setChanged();
            }

            return InteractionResult.sidedSuccess(var2.isClientSide);
        } else {
            return InteractionResult.PASS;
        }
    }

    private ItemStack ㅤࣦࣵࣥ(ItemStack var1, IItemHandler var2, Player var3) {
        if (!var1.isEmpty() && !ㅤࣹࣼࣾ.ㅤࣦࣵࣥ(var1)) {
            if (var2 != null && var1.getCapability(ForgeCapabilities.FLUID_HANDLER_ITEM).isPresent()) {
                int var4 = var3.isCreative() ? 1 : var1.getCount();
                boolean var5 = false;

                FluidActionResult var7;
                for (int var6 = 0;
                    var6 < var4 && (var7 = FluidUtil.tryEmptyContainerAndStow(var1, this.ㅤࣦࣨࣻ, var2, 2147483647, var3, true)).isSuccess();
                    var6++
                ) {
                    var5 = true;
                    var1 = var7.getResult();
                }

                if (var5) {
                    return var1;
                }
            }

            AEItemKey var8;
            if ((var8 = AEItemKey.of(var1)) != null) {
                var1.shrink((int)this.ㅤࣺ࣬ࣾ.insert(var8, var1.getCount(), false));
            }

            return var1;
        } else {
            return var1;
        }
    }

    static boolean ㅤࣦࣵࣥ(Direction var0, BlockPos var1, BlockHitResult var2) {
        if (var2.getDirection() == var0 && var1.equals(var2.getBlockPos())) {
            Vec3 var7 = var2.getLocation();
            double var3 = var0.getAxis() == Axis.X ? var7.z - var1.getZ() : var7.x - var1.getX();
            double var5 = var0.getAxis() == Axis.Y ? var7.z - var1.getZ() : var7.y - var1.getY();
            return var3 >= 0.125 && var3 <= 0.875 && var5 >= 0.125 && var5 <= 0.875;
        } else {
            return false;
        }
    }

    @Generated
    public StorageAppearance getStorageAppearance() {
        return this.storageAppearance;
    }

    final class ㅤࣩࣸࣻ<K extends AEKey> extends MachineTrait implements ICapabilityTrait, IKeyHandler<K> {
        private final AEKeyType<K> ㅤࣺ࣬ࣾ;

        ㅤࣩࣸࣻ(AEKeyType<K> var2) {
            super(SuperStorageAccessMachine.this);
            this.ㅤࣺ࣬ࣾ = var2;
        }

        private ㅤࣹࣺࣼ<K> ㅤࣦࣵࣥ() {
            if (SuperStorageAccessMachine.this.ㅤ࣯ࣴ࣪ && !this.isRemoved()) {
                ㅤࣹࣥࣥ var1;
                return (var1 = SuperStorageAccessMachine.this.ㅤࣦࣵࣥ()) == null ? null : var1.ㅤࣦࣵࣥ(this.ㅤࣺ࣬ࣾ);
            } else {
                return null;
            }
        }

        public AEKeyType<K> keyType() {
            return this.ㅤࣺ࣬ࣾ;
        }

        public int size() {
            ㅤࣹࣺࣼ var1;
            return (var1 = this.ㅤࣦࣵࣥ()) == null ? 0 : var1.size();
        }

        public K keyAt(int var1) {
            ㅤࣹࣺࣼ var2;
            return (K)((var2 = this.ㅤࣦࣵࣥ()) == null ? null : var2.keyAt(var1));
        }

        public long amountAt(int var1) {
            ㅤࣹࣺࣼ var2;
            return (var2 = this.ㅤࣦࣵࣥ()) == null ? 0L : var2.amountAt(var1);
        }

        public long slotLimit(int var1) {
            ㅤࣹࣺࣼ var2;
            return (var2 = this.ㅤࣦࣵࣥ()) == null ? 0L : var2.slotLimit(var1);
        }

        public long insert(int var1, K var2, long var3, boolean var5) {
            ㅤࣹࣺࣼ var6;
            return (var6 = this.ㅤࣦࣵࣥ()) == null ? 0L : var6.insert(var1, var2, var3, var5);
        }

        public long extract(int var1, K var2, long var3, boolean var5) {
            ㅤࣹࣺࣼ var6;
            return (var6 = this.ㅤࣦࣵࣥ()) == null ? 0L : var6.extract(var1, var2, var3, var5);
        }

        public long insert(K var1, long var2, boolean var4) {
            ㅤࣹࣺࣼ var5;
            return (var5 = this.ㅤࣦࣵࣥ()) == null ? 0L : var5.insert(var1, var2, var4);
        }

        public long extract(K var1, long var2, boolean var4) {
            ㅤࣹࣺࣼ var5;
            return (var5 = this.ㅤࣦࣵࣥ()) == null ? 0L : var5.extract(var1, var2, var4);
        }

        public long count(K var1) {
            ㅤࣹࣺࣼ var2;
            return (var2 = this.ㅤࣦࣵࣥ()) == null ? 0L : var2.count(var1);
        }

        public void getAvailableStacks(KeyCounter var1) {
            ㅤࣹࣺࣼ var2;
            if ((var2 = this.ㅤࣦࣵࣥ()) != null) {
                var2.getAvailableStacks(var1);
            }
        }

        public boolean isDirectKey() {
            return true;
        }
    }
}
