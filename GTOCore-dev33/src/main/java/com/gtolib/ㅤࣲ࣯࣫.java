package com.gtolib;

import appeng.api.stacks.AEFluidKey;
import appeng.api.stacks.AEKeyType;
import appeng.api.stacks.AEKeyTypes;
import com.gregtechceu.gtceu.api.block.MetaMachineBlock;
import com.gregtechceu.gtceu.api.item.SuperStorageItem;
import com.gregtechceu.gtceu.api.machine.trait.StorageCapacity;
import com.gregtechceu.gtceu.api.transfer.forge.ForgeFluidAdapter;
import com.gregtechceu.gtceu.api.transfer.key.IKeyHandler;
import com.gregtechceu.gtceu.api.transfer.key.KeyInventory;
import com.gregtechceu.gtceu.api.transfer.key.Keys;
import com.gtolib.api.machine.storage.CompartmentStorageMachine;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item.Properties;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.IFluidHandlerItem;
import net.minecraftforge.fluids.capability.IFluidHandler.FluidAction;
import org.jetbrains.annotations.Nullable;

public final class ㅤࣲ࣯࣫ extends SuperStorageItem {
    private final long ㅤࣦࣵࣥ;
    private final int ㅤࣺ࣬ࣾ;

    public ㅤࣲ࣯࣫(MetaMachineBlock var1, Properties var2, long var3, int var5) {
        super(var1, var2, var3, true);
        this.ㅤࣦࣵࣥ = var3;
        this.ㅤࣺ࣬ࣾ = var5;
    }

    @Nullable
    public ICapabilityProvider initCapabilities(ItemStack var1, @Nullable CompoundTag var2) {
        return new ㅤࣲ࣯࣫.ㅤࣩࣸࣻ(var1, this.ㅤࣦࣵࣥ, this.ㅤࣺ࣬ࣾ);
    }

    static final class ㅤࣩࣸࣻ implements IKeyHandler<AEFluidKey>, ICapabilityProvider, IFluidHandlerItem {
        private final ItemStack ㅤࣦࣵࣥ;
        private final long ㅤࣺ࣬ࣾ;
        private final KeyInventory<AEFluidKey> ㅤ࣮࣭ࣺ;
        private final KeyInventory<AEFluidKey> ㅤࣦࣨࣻ;
        private final ForgeFluidAdapter ㅤ࣯ࣴ࣪ = new ForgeFluidAdapter(this);
        private final LazyOptional<IFluidHandlerItem> ㅤࣱࣳࣥ = LazyOptional.of(() -> this);
        private Tag ㅤࣥࣼࣷ;
        private Tag ㅤࣹࣳࣷ;

        ㅤࣩࣸࣻ(ItemStack var1, long var2, int var4) {
            this.ㅤࣦࣵࣥ = var1;
            this.ㅤࣺ࣬ࣾ = var2;
            this.ㅤ࣮࣭ࣺ = KeyInventory.fluids(var4, 9223372036854775807L);
            this.ㅤࣦࣨࣻ = KeyInventory.fluids(var4, 1L);
        }

        private void ㅤࣦࣵࣥ() {
            CompoundTag var1;
            Tag var2;
            if ((var2 = (var1 = this.ㅤࣦࣵࣥ.getTag()) == null ? null : var1.get("compartments")) != this.ㅤࣥࣼࣷ) {
                if (var2 == null) {
                    this.ㅤ࣮࣭ࣺ.clear();
                } else {
                    this.ㅤ࣮࣭ࣺ.deserializeNBT(var2);
                }

                this.ㅤࣥࣼࣷ = var2;
            }

            Tag var3;
            if ((var3 = var1 == null ? null : var1.get("compartmentLocks")) != this.ㅤࣹࣳࣷ) {
                if (var3 == null) {
                    this.ㅤࣦࣨࣻ.clear();
                } else {
                    this.ㅤࣦࣨࣻ.deserializeNBT(var3);
                }

                this.ㅤࣹࣳࣷ = var3;
            }
        }

        private void ㅤࣺ࣬ࣾ() {
            CompoundTag var1 = this.ㅤࣦࣵࣥ.getOrCreateTag();
            if (this.ㅤ࣮࣭ࣺ.isEmpty()) {
                var1.remove("compartments");
            } else {
                var1.put("compartments", this.ㅤ࣮࣭ࣺ.serializeNBT());
            }

            if (this.ㅤࣦࣨࣻ.isEmpty()) {
                var1.remove("compartmentLocks");
            } else {
                var1.put("compartmentLocks", this.ㅤࣦࣨࣻ.serializeNBT());
            }

            this.ㅤࣥࣼࣷ = var1.get("compartments");
            this.ㅤࣹࣳࣷ = var1.get("compartmentLocks");
        }

        public AEKeyType keyType() {
            return AEKeyTypes.FLUIDS;
        }

        public int size() {
            return this.ㅤ࣮࣭ࣺ.size();
        }

        public AEFluidKey ㅤࣦࣵࣥ(int var1) {
            return (AEFluidKey)this.ㅤ࣮࣭ࣺ.keyAt(var1);
        }

        public long amountAt(int var1) {
            return this.ㅤ࣮࣭ࣺ.amountAt(var1);
        }

        public long slotLimit(int var1) {
            long var3;
            return (var3 = StorageCapacity.limit(this.ㅤࣦࣵࣥ.getTag(), this.ㅤࣺ࣬ࣾ)) / this.size() + (var1 < var3 % this.size() ? 1 : 0);
        }

        public long ㅤࣦࣵࣥ(int var1, AEFluidKey var2, long var3, boolean var5) {
            if (this.ㅤࣦࣨࣻ.keyAt(var1) != null && this.ㅤࣦࣨࣻ.keyAt(var1) != var2) {
                return 0L;
            }

            long var6;
            long var8 = (var6 = this.slotLimit(var1) - this.ㅤ࣮࣭ࣺ.amountAt(var1)) > 0L ? this.ㅤ࣮࣭ࣺ.insert(var1, var2, Math.min(var6, var3), var5) : 0L;
            if (!var5 && var8 > 0L) {
                CompoundTag var10;
                if ((var10 = this.ㅤࣦࣵࣥ.getTag()) != null
                    && (CompartmentStorageMachine.ㅤࣦࣵࣥ(var10, "compartmentLocked", this.size()) & 1 << var1) != 0
                    && this.ㅤࣦࣨࣻ.keyAt(var1) == null) {
                    this.ㅤࣦࣨࣻ.set(var1, var2, 1L);
                }

                this.ㅤࣺ࣬ࣾ();
            }

            return var8;
        }

        public long ㅤࣺ࣬ࣾ(int var1, AEFluidKey var2, long var3, boolean var5) {
            long var6 = this.ㅤ࣮࣭ࣺ.extract(var1, var2, var3, var5);
            if (!var5 && var6 > 0L) {
                this.ㅤࣺ࣬ࣾ();
            }

            return var6;
        }

        public ItemStack getContainer() {
            return this.ㅤࣦࣵࣥ;
        }

        public int getTanks() {
            return this.size();
        }

        public FluidStack getFluidInTank(int var1) {
            this.ㅤࣦࣵࣥ();
            return this.ㅤ࣯ࣴ࣪.getFluidInTank(var1);
        }

        public int getTankCapacity(int var1) {
            return Keys.saturatedInt(this.slotLimit(var1));
        }

        public boolean isFluidValid(int var1, FluidStack var2) {
            this.ㅤࣦࣵࣥ();
            return this.ㅤ࣯ࣴ࣪.isFluidValid(var1, var2);
        }

        public int fill(FluidStack var1, FluidAction var2) {
            this.ㅤࣦࣵࣥ();
            return this.ㅤࣦࣵࣥ.getCount() == 1 ? this.ㅤ࣯ࣴ࣪.fill(var1, var2) : 0;
        }

        public FluidStack drain(FluidStack var1, FluidAction var2) {
            this.ㅤࣦࣵࣥ();
            return this.ㅤࣦࣵࣥ.getCount() == 1 ? this.ㅤ࣯ࣴ࣪.drain(var1, var2) : FluidStack.EMPTY;
        }

        public FluidStack drain(int var1, FluidAction var2) {
            this.ㅤࣦࣵࣥ();
            return this.ㅤࣦࣵࣥ.getCount() == 1 ? this.ㅤ࣯ࣴ࣪.drain(var1, var2) : FluidStack.EMPTY;
        }

        public <T> LazyOptional<T> getCapability(Capability<T> var1, @Nullable Direction var2) {
            return ForgeCapabilities.FLUID_HANDLER_ITEM.orEmpty(var1, this.ㅤࣱࣳࣥ);
        }

        public boolean isDirectKey() {
            return true;
        }
    }
}
