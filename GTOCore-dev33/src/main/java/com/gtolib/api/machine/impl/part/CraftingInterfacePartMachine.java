package com.gtolib.api.machine.impl.part;

import appeng.api.networking.GridHelper;
import appeng.api.networking.IGrid;
import appeng.api.networking.IManagedGridNode;
import appeng.api.networking.IGridNodeListener.State;
import appeng.api.networking.crafting.ICraftingPlan;
import appeng.api.networking.events.GridCraftingCpuChange;
import appeng.api.networking.security.IActionHost;
import appeng.me.cluster.implementations.CraftingCPUCluster;
import appeng.me.helpers.MachineSource;
import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity;
import com.gregtechceu.gtceu.api.machine.ConditionalSubscriptionHandler;
import com.gregtechceu.gtceu.api.machine.feature.IMachineLife;
import com.gregtechceu.gtceu.api.machine.feature.multiblock.IMultiController;
import com.gregtechceu.gtceu.api.machine.multiblock.part.MultiblockPartMachine;
import com.gregtechceu.gtceu.api.misc.TickTimeMonitor;
import com.gregtechceu.gtceu.api.pattern.Predicates.DataKey;
import com.gregtechceu.gtceu.common.network.GTNetwork;
import com.gregtechceu.gtceu.common.network.packets.SCPacketUpdateActiveBlock;
import com.gregtechceu.gtceu.integration.ae2.machine.feature.IGridConnectedMachine;
import com.gregtechceu.gtceu.integration.ae2.machine.trait.GridNodeHolder;
import com.gto.datasynclib.annotations.SaveToDisk;
import com.gtocore.common.data.GTOTickTimeMonitors;
import com.gtolib.api.ae2.crafting.ICraftingCPUCluster;
import it.unimi.dsi.fastutil.longs.LongSet;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class CraftingInterfacePartMachine extends MultiblockPartMachine implements IActionHost, IMachineLife, IGridConnectedMachine {
    private TickTimeMonitor ㅤࣦࣵࣥ = this.holder.monitorTick(GTOTickTimeMonitors.CRAFTING_INTERFACE, this::ㅤ࣮࣭ࣺ);
    @SaveToDisk
    private final GridNodeHolder nodeHolder;
    @SaveToDisk(defaultValue = "0")
    public long storage;
    @SaveToDisk(defaultValue = "0")
    public int thread;
    @SaveToDisk(defaultValue = "0")
    public int accelerator;
    private boolean ㅤࣺ࣬ࣾ;
    private boolean ㅤ࣮࣭ࣺ;
    private CompoundTag ㅤࣦࣨࣻ;
    private final MachineSource ㅤ࣯ࣴ࣪;
    private final ObjectArrayList<CraftingCPUCluster> ㅤࣱࣳࣥ = new ObjectArrayList();
    private final List<CraftingCPUCluster> ㅤࣥࣼࣷ = new ArrayList<>();
    private final ConditionalSubscriptionHandler ㅤࣹࣳࣷ;

    public CraftingInterfacePartMachine(MetaMachineBlockEntity var1) {
        super(var1);
        this.nodeHolder = new GridNodeHolder(this);
        this.ㅤ࣯ࣴ࣪ = new MachineSource(this);
        this.ㅤࣹࣳࣷ = new ConditionalSubscriptionHandler(this, this.ㅤࣦࣵࣥ, 10, () -> true);
    }

    public void saveCustomPersistedData(@NotNull CompoundTag var1, boolean var2) {
        super.saveCustomPersistedData(var1, var2);
        ListTag var6 = new ListTag();
        ObjectListIterator var3 = this.ㅤࣱࣳࣥ.iterator();

        while (var3.hasNext()) {
            CraftingCPUCluster var4 = (CraftingCPUCluster)var3.next();
            CompoundTag var5 = new CompoundTag();
            var4.writeToNBT(var5);
            var6.add(var5);
        }

        var1.put("clusters", var6);
    }

    public void loadCustomPersistedData(@NotNull CompoundTag var1) {
        super.loadCustomPersistedData(var1);
        this.ㅤࣦࣨࣻ = var1;
    }

    public void onLoad() {
        super.onLoad();
        if (this.getLevel() instanceof ServerLevel) {
            this.ㅤࣹࣳࣷ.initialize(this.getLevel());
            GridHelper.onFirstTick(this.holder, var1 -> this.ㅤࣦࣨࣻ());
        }
    }

    public void onUnload() {
        super.onUnload();
        this.ㅤࣹࣳࣷ.unsubscribe();
    }

    public void onMachineRemoved() {
        if (this.getLevel() instanceof ServerLevel) {
            ObjectListIterator var1 = this.ㅤࣱࣳࣥ.iterator();

            while (var1.hasNext()) {
                ((CraftingCPUCluster)var1.next()).setDestroyed(true);
            }

            this.ㅤࣱࣳࣥ.clear();
            this.ㅤࣦࣨࣻ();
        }
    }

    public void onMainNodeStateChanged(State var1) {
        super.onMainNodeStateChanged(var1);
        this.ㅤࣦࣨࣻ();
    }

    private void ㅤ࣮࣭ࣺ() {
        this.ㅤࣦࣨࣻ();
        if (this.ㅤࣥࣼࣷ.size() > 1) {
            if (!this.ㅤࣺ࣬ࣾ) {
                this.ㅤࣺ࣬ࣾ = true;
                IMultiController var2;
                if ((var2 = this.getController()) != null) {
                    GTNetwork.NETWORK
                        .sendToAll(new SCPacketUpdateActiveBlock((LongSet)var2.getMultiblockState().matchContext.get(DataKey.ACTIVE_BLOCKS), true));
                }
            }
        } else {
            if (this.ㅤࣺ࣬ࣾ) {
                this.ㅤࣺ࣬ࣾ = false;
                IMultiController var1;
                if ((var1 = this.getController()) != null) {
                    GTNetwork.NETWORK
                        .sendToAll(new SCPacketUpdateActiveBlock((LongSet)var1.getMultiblockState().matchContext.get(DataKey.ACTIVE_BLOCKS), false));
                }
            }
        }
    }

    private void ㅤࣦࣨࣻ() {
        IGrid var1;
        if ((var1 = this.nodeHolder.getMainNode().getGrid()) != null) {
            this.onChanged();
            if (this.ㅤࣦࣨࣻ != null) {
                ListTag var2 = this.ㅤࣦࣨࣻ.getList("clusters", 10);
                this.ㅤࣱࣳࣥ.clear();

                for (int var3 = 0; var3 < var2.size(); var3++) {
                    CraftingCPUCluster var4;
                    (var4 = ICraftingCPUCluster.ㅤࣦࣵࣥ(this, this.ㅤ࣯ࣴ࣪, this.storage, this.accelerator)).readFromNBT(var2.getCompound(var3));
                    this.ㅤࣱࣳࣥ.add(var4);
                }

                this.ㅤࣦࣨࣻ = null;
            }

            int var6 = 0;
            int var8;
            if ((var8 = this.ㅤࣥࣼࣷ.size()) == 0) {
                if (this.ㅤࣱࣳࣥ.isEmpty()) {
                    return;
                }
            } else {
                Iterator var9 = this.ㅤࣥࣼࣷ.iterator();

                while (var9.hasNext()) {
                    CraftingCPUCluster var5;
                    if (!(var5 = (CraftingCPUCluster)var9.next()).isDestroyed() && !var5.isBusy()) {
                        var6++;
                    }
                }
            }

            if (var6 != 1) {
                this.ㅤࣥࣼࣷ.clear();
                CraftingCPUCluster var10 = null;
                ObjectListIterator var11 = this.ㅤࣱࣳࣥ.iterator();

                while (var11.hasNext()) {
                    CraftingCPUCluster var7;
                    if ((var7 = (CraftingCPUCluster)var11.next()).isBusy()) {
                        this.ㅤࣥࣼࣷ.add(var7);
                    } else if (var10 == null) {
                        var10 = var7;
                    }
                }

                if (var10 != null) {
                    this.ㅤࣥࣼࣷ.add(var10);
                }

                var1.postEvent(new GridCraftingCpuChange(this.nodeHolder.getMainNode().getNode()));
            }

            if (var8 < this.ㅤࣥࣼࣷ.size()) {
                this.ㅤࣹࣳࣷ.setCycle(0);
            } else {
                if (this.ㅤࣹࣳࣷ.getCycle() < 20) {
                    this.ㅤࣹࣳࣷ.setCycle(this.ㅤࣹࣳࣷ.getCycle() + 1);
                }
            }
        }
    }

    public void ㅤࣦࣵࣥ(long var1) {
        this.storage = var1;
        ObjectListIterator var3 = this.ㅤࣱࣳࣥ.iterator();

        while (var3.hasNext()) {
            ((CraftingCPUCluster)var3.next()).setStorage(var1);
        }
    }

    public void ㅤࣦࣵࣥ(int var1) {
        this.accelerator = var1;
        ObjectListIterator var2 = this.ㅤࣱࣳࣥ.iterator();

        while (var2.hasNext()) {
            ((CraftingCPUCluster)var2.next()).setAccelerator(var1);
        }
    }

    public void ㅤࣺ࣬ࣾ(int var1) {
        this.thread = var1;
        int var2;
        if ((var2 = this.ㅤࣱࣳࣥ.size()) != var1) {
            if ((var2 = Math.max(var2, var1)) != 0) {
                this.ㅤࣱࣳࣥ.size(var2);

                for (int var3 = 0; var3 < var2; var3++) {
                    CraftingCPUCluster var4;
                    if ((var4 = (CraftingCPUCluster)this.ㅤࣱࣳࣥ.get(var3)) == null) {
                        var4 = ICraftingCPUCluster.ㅤࣦࣵࣥ(this, this.ㅤ࣯ࣴ࣪, this.storage, this.accelerator);
                        this.ㅤࣱࣳࣥ.set(var3, var4);
                    } else if (var3 >= var1) {
                        var4.setDestroyed(true);
                        this.ㅤࣱࣳࣥ.set(var3, null);
                    }
                }

                this.ㅤࣱࣳࣥ.removeIf(Objects::isNull);
            }
        }
    }

    @Nullable
    public CraftingCPUCluster ㅤࣦࣵࣥ(ICraftingPlan var1) {
        IGrid var2;
        if ((var2 = this.nodeHolder.getMainNode().getGrid()) == null) {
            return null;
        }

        if (var1.bytes() >= this.storage) {
            return null;
        }

        ObjectListIterator var4 = this.ㅤࣱࣳࣥ.iterator();

        while (var4.hasNext()) {
            CraftingCPUCluster var3;
            if (!(var3 = (CraftingCPUCluster)var4.next()).isDestroyed() && !var3.isBusy()) {
                this.ㅤࣥࣼࣷ.add(var3);
                var2.postEvent(new GridCraftingCpuChange(this.nodeHolder.getMainNode().getNode()));
                return var3;
            }
        }

        return null;
    }

    public List<CraftingCPUCluster> ㅤࣦࣵࣥ() {
        return this.ㅤࣥࣼࣷ;
    }

    public ObjectArrayList<CraftingCPUCluster> ㅤࣺ࣬ࣾ() {
        return this.ㅤࣱࣳࣥ;
    }

    public boolean shouldOpenUI(Player var1, InteractionHand var2, BlockHitResult var3) {
        return false;
    }

    public IManagedGridNode getMainNode() {
        return this.nodeHolder.getMainNode();
    }

    public boolean isOnline() {
        return this.ㅤ࣮࣭ࣺ;
    }

    public void setOnline(boolean var1) {
        this.ㅤ࣮࣭ࣺ = var1;
    }
}
