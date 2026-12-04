package com.gtolib;

import appeng.api.stacks.AEFluidKey;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.AEKeyType;
import appeng.api.stacks.AEKeyTypes;
import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity;
import com.gregtechceu.gtceu.api.machine.MetaMachine;
import com.gtolib.api.capability.IIWirelessInteractor;
import com.gtolib.api.machine.storage.SuperStorageAccessMachine;
import com.gtolib.api.scope.MachineScopeTrait;
import com.suried.gtoutils.schedule.Schedulers;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;

public final class ㅤࣹࣥࣥ extends SuperStorageAccessMachine {
    private final LongOpenHashSet ㅤࣦࣵࣥ = new LongOpenHashSet();
    private final Long2ObjectOpenHashMap<ㅤࣴࣨ࣪> ㅤࣺ࣬ࣾ = new Long2ObjectOpenHashMap();
    private final ㅤࣹࣺࣼ<AEItemKey> ㅤ࣮࣭ࣺ = new ㅤࣹࣺࣼ(AEKeyTypes.ITEMS);
    private final ㅤࣹࣺࣼ<AEFluidKey> ㅤࣦࣨࣻ = new ㅤࣹࣺࣼ(AEKeyTypes.FLUIDS);
    private long[] ㅤ࣯ࣴ࣪ = new long[0];
    private boolean ㅤࣱࣳࣥ;
    private boolean ㅤࣥࣼࣷ;
    private final MachineScopeTrait<ㅤࣹࣥࣥ> ㅤࣹࣳࣷ = new MachineScopeTrait<>(
        this, (var1x, var2) -> var1x.effect(() -> IIWirelessInteractor.addToNet(this, ㅤࣹࣥࣥ.class), () -> IIWirelessInteractor.removeFromNet(this, ㅤࣹࣥࣥ.class))
    );

    public ㅤࣹࣥࣥ(MetaMachineBlockEntity var1) {
        super(var1);
    }

    @Override
    public ㅤࣹࣥࣥ ㅤࣦࣵࣥ() {
        return this.ㅤࣥࣼࣷ && !this.isRemoved() ? this : null;
    }

    boolean ㅤࣺ࣬ࣾ() {
        return this.ㅤࣥࣼࣷ;
    }

    public <K extends AEKey> ㅤࣹࣺࣼ<K> ㅤࣦࣵࣥ(AEKeyType<K> var1) {
        return (ㅤࣹࣺࣼ<K>)(var1 == AEKeyTypes.ITEMS ? this.ㅤ࣮࣭ࣺ : this.ㅤࣦࣨࣻ);
    }

    @Override
    public void onLoad() {
        super.onLoad();
        this.ㅤࣥࣼࣷ = !this.isRemote();
        Level var1;
        if ((var1 = this.getLevel()) instanceof ServerLevel) {
            ServerLevel var2;
            Schedulers.of(var2 = (ServerLevel)var1).schedule(this::ㅤࣦࣨࣻ);
        }
    }

    private void ㅤࣦࣨࣻ() {
        if (this.ㅤࣥࣼࣷ && !this.isRemoved()) {
            boolean var1 = false;
            LongIterator var2 = this.ㅤࣦࣵࣥ.iterator();

            while (var2.hasNext()) {
                BlockPos var3 = BlockPos.of(var2.nextLong());
                if (this.getLevel().hasChunkAt(var3)) {
                    ㅤࣴࣨ࣪ var4;
                    if ((var4 = ㅤࣴࣨ࣪.ㅤࣦࣵࣥ(MetaMachine.getMachine(this.getLevel(), var3))) != null && var4.ㅤࣦࣵࣥ(this)) {
                        this.ㅤࣺ࣬ࣾ(var4);
                    } else {
                        var2.remove();
                        var1 = true;
                    }
                }
            }

            if (var1) {
                this.ㅤࣱࣳࣥ = true;
                this.onChanged();
            }
        }
    }

    @Override
    public void onUnload() {
        this.ㅤࣥࣼࣷ = false;
        this.ㅤࣺ࣬ࣾ.clear();
        this.ㅤ࣮࣭ࣺ.ㅤࣦࣵࣥ();
        this.ㅤࣦࣨࣻ.ㅤࣦࣵࣥ();
        super.onUnload();
    }

    public boolean ㅤࣦࣵࣥ(BlockPos var1) {
        return this.ㅤࣦࣵࣥ.contains(var1.asLong());
    }

    void ㅤࣦࣵࣥ(ㅤࣴࣨ࣪ var1) {
        if (this.ㅤࣦࣵࣥ.add(var1.ㅤࣦࣵࣥ().asLong())) {
            this.ㅤࣱࣳࣥ = true;
            this.onChanged();
        }

        this.ㅤࣺ࣬ࣾ(var1);
    }

    void ㅤࣺ࣬ࣾ(BlockPos var1) {
        if (this.ㅤࣦࣵࣥ.remove(var1.asLong())) {
            this.ㅤࣱࣳࣥ = true;
            this.onChanged();
        }

        ㅤࣴࣨ࣪ var2;
        if ((var2 = (ㅤࣴࣨ࣪)this.ㅤࣺ࣬ࣾ.get(var1.asLong())) != null) {
            this.ㅤ࣮࣭ࣺ(var2);
        }
    }

    void ㅤࣺ࣬ࣾ(ㅤࣴࣨ࣪ var1) {
        if (var1.ㅤࣦࣵࣥ(this) && this.ㅤࣦࣵࣥ(var1.ㅤࣦࣵࣥ())) {
            var1.getNetCache().ㅤࣦࣵࣥ(this);
            ㅤࣴࣨ࣪ var2;
            if ((var2 = (ㅤࣴࣨ࣪)this.ㅤࣺ࣬ࣾ.put(var1.ㅤࣦࣵࣥ().asLong(), var1)) != var1) {
                if (var2 != null) {
                    this.ㅤ࣯ࣴ࣪(var2);
                }

                ㅤࣴࣨ࣪.ㅤࣩࣸࣻ[] var6;
                int var3 = (var6 = var1.ㅤ࣯ࣴ࣪()).length;

                for (int var4 = 0; var4 < var3; var4++) {
                    ㅤࣴࣨ࣪.ㅤࣩࣸࣻ var5;
                    (var5 = var6[var4]).ㅤ࣮࣭ࣺ = var1.ㅤࣦࣵࣥ(var5.ㅤࣺ࣬ࣾ);
                    this.ㅤࣦࣵࣥ(var1.ㅤࣱࣳࣥ().keyType()).ㅤࣦࣵࣥ(var5);
                }
            }
        }
    }

    void ㅤ࣮࣭ࣺ(ㅤࣴࣨ࣪ var1) {
        if (this.ㅤࣺ࣬ࣾ.remove(var1.ㅤࣦࣵࣥ().asLong(), var1)) {
            this.ㅤ࣯ࣴ࣪(var1);
        }
    }

    private void ㅤ࣯ࣴ࣪(ㅤࣴࣨ࣪ var1) {
        ㅤࣴࣨ࣪.ㅤࣩࣸࣻ[] var2;
        int var3 = (var2 = var1.ㅤ࣯ࣴ࣪()).length;

        for (int var4 = 0; var4 < var3; var4++) {
            ㅤࣴࣨ࣪.ㅤࣩࣸࣻ var5 = var2[var4];
            this.ㅤࣦࣵࣥ(var1.ㅤࣱࣳࣥ().keyType()).ㅤࣺ࣬ࣾ(var5);
        }
    }

    void ㅤࣦࣨࣻ(ㅤࣴࣨ࣪ var1) {
        this.ㅤࣺ࣬ࣾ(var1);
        ㅤࣴࣨ࣪.ㅤࣩࣸࣻ[] var2;
        int var3 = (var2 = var1.ㅤ࣯ࣴ࣪()).length;

        for (int var4 = 0; var4 < var3; var4++) {
            ㅤࣴࣨ࣪.ㅤࣩࣸࣻ var5 = var2[var4];
            AEKey var6;
            if ((var6 = var1.ㅤࣦࣵࣥ(var5.ㅤࣺ࣬ࣾ)) != var5.ㅤ࣮࣭ࣺ) {
                this.ㅤࣦࣵࣥ(var1.ㅤࣱࣳࣥ().keyType()).ㅤࣦࣵࣥ(var5, var6);
            }
        }
    }

    public long[] ㅤ࣮࣭ࣺ() {
        if (this.ㅤࣱࣳࣥ) {
            this.ㅤ࣯ࣴ࣪ = this.ㅤࣦࣵࣥ.toLongArray();
            this.ㅤࣱࣳࣥ = false;
        }

        return this.ㅤ࣯ࣴ࣪;
    }

    public void saveCustomPersistedData(CompoundTag var1, boolean var2) {
        super.saveCustomPersistedData(var1, var2);
        if (!var2 && !this.ㅤࣦࣵࣥ.isEmpty()) {
            var1.putLongArray("superStorageMembers", this.ㅤ࣮࣭ࣺ());
        }
    }

    public void loadCustomPersistedData(CompoundTag var1) {
        super.loadCustomPersistedData(var1);
        this.ㅤࣦࣵࣥ.clear();
        this.ㅤ࣯ࣴ࣪ = var1.getLongArray("superStorageMembers");
        long[] var6 = this.ㅤ࣯ࣴ࣪;
        int var2 = this.ㅤ࣯ࣴ࣪.length;

        for (int var3 = 0; var3 < var2; var3++) {
            long var4 = var6[var3];
            this.ㅤࣦࣵࣥ.add(var4);
        }

        this.ㅤࣱࣳࣥ = false;
    }
}
