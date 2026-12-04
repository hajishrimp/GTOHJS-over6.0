package com.gtolib;

import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKeyType;
import appeng.api.stacks.AEKeyTypes;
import com.gregtechceu.gtceu.api.block.MetaMachineBlock;
import com.gregtechceu.gtceu.api.item.SuperStorageItem;
import com.gregtechceu.gtceu.api.machine.trait.StorageCapacity;
import com.gregtechceu.gtceu.api.transfer.key.IKeyHandler;
import com.gregtechceu.gtceu.api.transfer.key.KeyInventory;
import com.gtolib.api.machine.storage.CompartmentStorageMachine;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item.Properties;

public final class ㅤ࣮ࣨࣽ extends SuperStorageItem {
    private final long ㅤࣦࣵࣥ;
    private final int ㅤࣺ࣬ࣾ;

    public ㅤ࣮ࣨࣽ(MetaMachineBlock var1, Properties var2, long var3, int var5) {
        super(var1, var2, var3);
        this.ㅤࣦࣵࣥ = var3;
        this.ㅤࣺ࣬ࣾ = var5;
    }

    protected IKeyHandler<AEItemKey> getItemStorage(ItemStack var1) {
        return new ㅤ࣮ࣨࣽ.ㅤࣩࣸࣻ(var1, this.ㅤࣦࣵࣥ, this.ㅤࣺ࣬ࣾ);
    }

    static final class ㅤࣩࣸࣻ implements IKeyHandler<AEItemKey> {
        private final ItemStack ㅤࣦࣵࣥ;
        private final long ㅤࣺ࣬ࣾ;
        private final KeyInventory<AEItemKey> ㅤ࣮࣭ࣺ;
        private final KeyInventory<AEItemKey> ㅤࣦࣨࣻ;

        ㅤࣩࣸࣻ(ItemStack var1, long var2, int var4) {
            this.ㅤࣦࣵࣥ = var1;
            this.ㅤ࣮࣭ࣺ = KeyInventory.items(var4, 9223372036854775807L, false);
            this.ㅤࣦࣨࣻ = KeyInventory.items(var4, 1L, false);
            CompoundTag var5 = var1.getTag();
            this.ㅤࣺ࣬ࣾ = StorageCapacity.limit(var5, var2);
            if (var5.contains("compartments")) {
                this.ㅤ࣮࣭ࣺ.deserializeNBT(var5.get("compartments"));
            }

            if (var5.contains("compartmentLocks")) {
                this.ㅤࣦࣨࣻ.deserializeNBT(var5.get("compartmentLocks"));
            }
        }

        public AEKeyType keyType() {
            return AEKeyTypes.ITEMS;
        }

        public int size() {
            return this.ㅤ࣮࣭ࣺ.size();
        }

        public AEItemKey ㅤࣦࣵࣥ(int var1) {
            return (AEItemKey)this.ㅤ࣮࣭ࣺ.keyAt(var1);
        }

        public long amountAt(int var1) {
            return this.ㅤ࣮࣭ࣺ.amountAt(var1);
        }

        public long slotLimit(int var1) {
            return this.ㅤࣺ࣬ࣾ / this.size() + (var1 < this.ㅤࣺ࣬ࣾ % this.size() ? 1 : 0);
        }

        public long ㅤࣦࣵࣥ(int var1, AEItemKey var2, long var3, boolean var5) {
            if (this.ㅤࣦࣨࣻ.keyAt(var1) != null && this.ㅤࣦࣨࣻ.keyAt(var1) != var2) {
                return 0L;
            }

            long var6;
            long var8;
            if ((var8 = (var6 = this.slotLimit(var1) - this.ㅤ࣮࣭ࣺ.amountAt(var1)) > 0L ? this.ㅤ࣮࣭ࣺ.insert(var1, var2, Math.min(var6, var3), var5) : 0L) > 0L
                && !var5) {
                CompoundTag var10;
                if ((CompartmentStorageMachine.ㅤࣦࣵࣥ(var10 = this.ㅤࣦࣵࣥ.getOrCreateTag(), "compartmentLocked", this.size()) & 1 << var1) != 0
                    && this.ㅤࣦࣨࣻ.keyAt(var1) == null) {
                    this.ㅤࣦࣨࣻ.set(var1, var2, 1L);
                }

                var10.put("compartments", this.ㅤ࣮࣭ࣺ.serializeNBT());
                if (!this.ㅤࣦࣨࣻ.isEmpty()) {
                    var10.put("compartmentLocks", this.ㅤࣦࣨࣻ.serializeNBT());
                }
            }

            return var8;
        }

        public long ㅤࣺ࣬ࣾ(int var1, AEItemKey var2, long var3, boolean var5) {
            return 0L;
        }

        public boolean isDirectKey() {
            return true;
        }
    }
}
