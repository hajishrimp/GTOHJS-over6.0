package com.gtolib;

import appeng.api.stacks.AEFluidKey;
import appeng.api.stacks.AEItemKey;
import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity;
import com.gregtechceu.gtceu.api.gui.factory.MachineUIFactory;
import com.gregtechceu.gtceu.api.machine.MachineDefinition;
import com.gregtechceu.gtceu.api.machine.MetaMachine;
import com.gregtechceu.gtceu.api.machine.feature.IDataStickInteractable;
import com.gregtechceu.gtceu.api.machine.feature.IMachineLife;
import com.gregtechceu.gtceu.api.machine.feature.multiblock.IMultiController;
import com.gregtechceu.gtceu.api.machine.feature.multiblock.IMultiPart;
import com.gregtechceu.gtceu.api.machine.feature.multiblock.IWorkableMultiPart;
import com.gregtechceu.gtceu.api.machine.multiblock.part.MultiblockPartMachine;
import com.gregtechceu.gtceu.api.pattern.MultiblockState;
import com.gregtechceu.gtceu.api.transfer.key.IKeyHandler;
import com.gregtechceu.gtceu.api.transfer.key.RemoteKeyTarget;
import com.gregtechceu.gtceu.common.data.GTMachines;
import com.gregtechceu.gtceu.core.Iblock;
import com.gregtechceu.gtceu.uipro.elements.Button;
import com.gregtechceu.gtceu.uipro.elements.Form;
import com.gregtechceu.gtceu.uipro.elements.Label;
import com.gregtechceu.gtceu.uiwidgets.icon.WidgetIcons;
import com.gto.datasynclib.annotations.SaveToDisk;
import com.gtocore.common.data.machines.GTAEMachines;
import com.gtolib.api.annotation.DataGeneratorScanned;
import com.gtolib.api.annotation.language.RegisterLanguage;
import com.gtolib.api.item.MirrorHatchDataStick;
import com.gtolib.api.scope.MachineScopeTrait;
import com.gtolib.api.wireless.PartProxyConnections;
import com.hepdd.gtmthings.data.CreativeMachines;
import com.lowdragmc.lowdraglib.gui.widget.Widget;
import com.suried.gtoutils.schedule.CoalescedTask;
import com.suried.gtoutils.schedule.Schedulers;
import it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet;
import it.unimi.dsi.fastutil.objects.ReferenceSet;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.GlobalPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.jetbrains.annotations.Nullable;

@DataGeneratorScanned
public final class ㅤࣸࣳࣵ extends MultiblockPartMachine implements IDataStickInteractable, IMachineLife {
    @RegisterLanguage(cn = "\u5931\u6548\u7684\u76ee\u6807", en = "Invalid target")
    public static final String ㅤࣦࣵࣥ = "gtocore.mirror_hatch.invalid_target";
    @RegisterLanguage(cn = "\u5df2\u7ed1\u5b9a\u955c\u50cf\u4ed3", en = "Mirror hatch bound")
    public static final String ㅤࣺ࣬ࣾ = "gtocore.mirror_hatch.bound";
    @RegisterLanguage(cn = "\u5df2\u8bb0\u5f55\u955c\u50cf\u4ed3\u76ee\u6807", en = "Mirror hatch target recorded")
    public static final String ㅤ࣮࣭ࣺ = "gtocore.mirror_hatch.recorded";
    @RegisterLanguage(cn = "\u955c\u50cf\u76ee\u6807\uff1a%s, %s, %s", en = "Mirror target: %s, %s, %s")
    public static final String ㅤࣦࣨࣻ = "gtocore.mirror_hatch.target";
    @RegisterLanguage(cn = "\u672a\u7ed1\u5b9a\u76ee\u6807", en = "No target bound")
    public static final String ㅤ࣯ࣴ࣪ = "gtocore.mirror_hatch.unbound";
    @RegisterLanguage(cn = "\u6253\u5f00\u76ee\u6807\u754c\u9762", en = "Open target UI")
    public static final Component ㅤࣱࣳࣥ = Component.translatable("gtocore.mirror_hatch.open_target_ui");
    @SaveToDisk
    @Nullable
    private BlockPos targetPos;
    private final RemoteKeyTarget ㅤࣥࣼࣷ = new RemoteKeyTarget();
    private final CoalescedTask ㅤࣹࣳࣷ = new CoalescedTask(this::ㅤ࣮࣭ࣺ);
    @Nullable
    private IWorkableMultiPart ㅤࣲ࣯ࣣ;
    private boolean ㅤࣲࣦࣻ;

    public ㅤࣸࣳࣵ(MetaMachineBlockEntity var1) {
        super(var1);
        new MachineScopeTrait(this, (var1x, var2) -> var1x.select(() -> var2.get(var0x -> var0x.targetPos), (var1xx, var2x) -> {
            this.ㅤࣥࣼࣷ.bind(this.getLevel(), var2x);
            this.ㅤࣥࣼࣷ.mount(var1xx, () -> {
                if (!this.isRemoved()) {
                    Schedulers.of(this.getLevel()).submit(this.ㅤࣹࣳࣷ);
                }
            });
            this.ㅤ࣮࣭ࣺ();
        }));
    }

    public void onLoad() {
        super.onLoad();
        this.ㅤࣲࣦࣻ = false;
        this.ㅤࣥࣼࣷ.bind(this.getLevel(), this.targetPos);
        this.ㅤࣦࣨࣻ();
    }

    public void onUnload() {
        PartProxyConnections.MIRROR_HATCHES.ㅤࣺ࣬ࣾ(this.getLevel(), this.getPos());
        this.ㅤࣲࣦࣻ = true;
        IMultiController[] var1;
        int var2 = (var1 = this.getControllers().toArray(IMultiController[]::new)).length;

        for (int var3 = 0; var3 < var2; var3++) {
            IMultiController var4 = var1[var3];
            this.removedFromController(var4);
            var4.requestCheck();
        }

        this.ㅤࣥࣼࣷ.bind(null, null);
        super.onUnload();
    }

    public void onMachineRemoved() {
        PartProxyConnections.MIRROR_HATCHES.ㅤࣺ࣬ࣾ(this.getLevel(), this.getPos());
    }

    private void ㅤࣺ࣬ࣾ() {
        if (!this.isRemoved()) {
            this.ㅤࣲࣦࣻ = true;
            IMultiController[] var1;
            int var2 = (var1 = this.getControllers().toArray(IMultiController[]::new)).length;

            for (int var3 = 0; var3 < var2; var3++) {
                IMultiController var4;
                (var4 = var1[var3]).requestCheck();
            }

            this.ㅤࣥࣼࣷ.bind(this.getLevel(), this.targetPos);
            this.ㅤࣲࣦࣻ = false;
            this.ㅤࣦࣨࣻ();
            this.notifyExposureChanged();
        }
    }

    private void ㅤ࣮࣭ࣺ() {
        if (!this.isRemoved()) {
            if (this.ㅤࣲ࣯ࣣ != null && this.ㅤࣦࣵࣥ() != this.ㅤࣲ࣯ࣣ) {
                this.ㅤࣺ࣬ࣾ();
            } else {
                this.notifyExposureChanged();
            }

            this.ㅤࣦࣨࣻ();
        }
    }

    private void ㅤࣦࣨࣻ() {
        if (!this.isRemote()) {
            IWorkableMultiPart var1;
            if ((var1 = this.ㅤࣦࣵࣥ()) == null) {
                PartProxyConnections.MIRROR_HATCHES.ㅤࣺ࣬ࣾ(this.getLevel(), this.getPos());
            } else {
                PartProxyConnections.MIRROR_HATCHES.ㅤࣦࣵࣥ(this.getLevel(), var1.self().getPos(), this.getPos());
            }
        }
    }

    @Nullable
    public IWorkableMultiPart ㅤࣦࣵࣥ() {
        if (this.ㅤࣲࣦࣻ) {
            return null;
        }

        BlockEntity var1;
        MetaMachineBlockEntity var2;
        return (var1 = this.ㅤࣥࣼࣷ.blockEntity()) instanceof MetaMachineBlockEntity && ㅤࣦࣵࣥ((var2 = (MetaMachineBlockEntity)var1).getMetaMachine())
            ? (IWorkableMultiPart)var2.getMetaMachine()
            : null;
    }

    public static boolean ㅤࣦࣵࣥ(MetaMachine var0) {
        return var0 instanceof IWorkableMultiPart && ㅤࣸࣳࣵ.ㅤࣩࣸࣻ.ㅤࣦࣵࣥ.contains(var0.getBlockState().getBlock());
    }

    private boolean ㅤࣦࣵࣥ(IWorkableMultiPart var1, @Nullable IMultiController var2) {
        return var1.canShared() && ((Iblock)var1.self().getBlockState().getBlock()).gtceu$canMultiShared()
            || !var1.isFormed()
            || var2 != null && var1.hasController(var2.self().getPos());
    }

    @Nullable
    public Block getPatternBlock(MultiblockState var1) {
        IWorkableMultiPart var2;
        return (var2 = this.ㅤࣦࣵࣥ()) != null && this.ㅤࣦࣵࣥ(var2, var1.controller) ? var2.self().getBlockState().getBlock() : null;
    }

    public void addToAssembly(ReferenceSet<IMultiPart> var1) {
        var1.add(this);
        IWorkableMultiPart var2;
        if ((var2 = this.ㅤࣦࣵࣥ()) != null) {
            var1.add(var2);
        }
    }

    public void addedToController(IMultiController var1) {
        super.addedToController(var1);
        this.ㅤࣲ࣯ࣣ = this.ㅤࣦࣵࣥ();
    }

    public void removedFromController(IMultiController var1) {
        super.removedFromController(var1);
        if (!this.isFormed()) {
            this.ㅤࣲ࣯ࣣ = null;
        }
    }

    @Nullable
    public IKeyHandler<AEItemKey> getItemHandlerCap(@Nullable Direction var1, boolean var2) {
        IWorkableMultiPart var3;
        return (var3 = this.ㅤࣦࣵࣥ()) == null ? null : var3.self().getItemHandlerCap(var1, var2);
    }

    @Nullable
    public IKeyHandler<AEFluidKey> getFluidHandlerCap(@Nullable Direction var1, boolean var2) {
        IWorkableMultiPart var3;
        return (var3 = this.ㅤࣦࣵࣥ()) == null ? null : var3.self().getFluidHandlerCap(var1, var2);
    }

    public Widget createUIWidget() {
        Button var1;
        (var1 = Button.icon(WidgetIcons.HIGHLIGHT)).tooltips(new Component[]{ㅤࣱࣳࣥ});
        var1.disabled(() -> this.ㅤࣦࣵࣥ() == null, Component.translatable("gtocore.mirror_hatch.invalid_target"));
        var1.setOnServerClick(() -> {
            IWorkableMultiPart var2;
            Player var3;
            if ((var2 = this.ㅤࣦࣵࣥ()) != null && (var3 = var1.getGui().entityPlayer) instanceof ServerPlayer) {
                ServerPlayer var4 = (ServerPlayer)var3;
                MachineUIFactory.INSTANCE.openUI(var2.self(), var4);
            }
        });
        return Form.page()
            .addChild(
                Label.of(
                    162,
                    () -> {
                        BlockPos var1x = this.targetPos;
                        return this.targetPos == null
                            ? Component.translatable("gtocore.mirror_hatch.unbound")
                            : Component.translatable("gtocore.mirror_hatch.target", new Object[]{var1x.getX(), var1x.getY(), var1x.getZ()});
                    }
                )
            )
            .addChild(var1);
    }

    public InteractionResult onDataStickUse(Player var1, ItemStack var2) {
        if (this.isRemote()) {
            return InteractionResult.SUCCESS;
        }

        BlockEntity var3;
        GlobalPos var4;
        MetaMachineBlockEntity var5;
        if ((var4 = MirrorHatchDataStick.ㅤࣦࣵࣥ(var2)) != null
            && var4.dimension() == this.getLevel().dimension()
            && !var4.pos().equals(this.getPos())
            && (var3 = new RemoteKeyTarget(this.getLevel(), var4.pos()).blockEntity()) instanceof MetaMachineBlockEntity
            && ㅤࣦࣵࣥ((var5 = (MetaMachineBlockEntity)var3).getMetaMachine())) {
            if (!var4.pos().equals(this.targetPos)) {
                this.targetPos = var4.pos();
                this.onChanged();
                this.ㅤࣺ࣬ࣾ();
                MachineScopeTrait.changed(this);
            }

            var1.displayClientMessage(Component.translatable("gtocore.mirror_hatch.bound"), true);
            return InteractionResult.SUCCESS;
        } else {
            var1.displayClientMessage(Component.translatable("gtocore.mirror_hatch.invalid_target"), true);
            return InteractionResult.FAIL;
        }
    }

    static final class ㅤࣩࣸࣻ {
        static final ReferenceOpenHashSet<Block> ㅤࣦࣵࣥ = ㅤࣦࣵࣥ();

        private ㅤࣩࣸࣻ() {
        }

        private static ReferenceOpenHashSet<Block> ㅤࣦࣵࣥ() {
            MachineDefinition[][] var0 = new MachineDefinition[][]{
                GTMachines.ITEM_IMPORT_BUS,
                GTMachines.ITEM_EXPORT_BUS,
                GTMachines.FLUID_IMPORT_HATCH,
                GTMachines.FLUID_IMPORT_HATCH_4X,
                GTMachines.FLUID_IMPORT_HATCH_9X,
                GTMachines.FLUID_EXPORT_HATCH,
                GTMachines.FLUID_EXPORT_HATCH_4X,
                GTMachines.FLUID_EXPORT_HATCH_9X,
                GTMachines.DUAL_IMPORT_HATCH,
                GTMachines.DUAL_EXPORT_HATCH,
                {
                        CreativeMachines.CREATIVE_ITEM_INPUT_BUS,
                        CreativeMachines.CREATIVE_FLUID_INPUT_HATCH,
                        CreativeMachines.CREATIVE_DUAL_INPUT_HATCH,
                        GTAEMachines.ME_TAG_FILTER_STOCK_BUS,
                        GTAEMachines.ME_TAG_FILTER_STOCK_HATCH,
                        GTAEMachines.ME_TAG_FILTER_INPUT_BUS,
                        GTAEMachines.ME_TAG_FILTER_INPUT_HATCH,
                        GTAEMachines.ME_REQUESTABLE_INPUT_BUS_MACHINE,
                        GTAEMachines.ME_REQUESTABLE_INPUT_HATCH_MACHINE,
                        GTAEMachines.ME_INPUT_BUFFER_PART_MACHINE,
                        GTAEMachines.ITEM_IMPORT_BUS_ME,
                        GTAEMachines.STOCKING_IMPORT_BUS_ME,
                        GTAEMachines.FLUID_IMPORT_HATCH_ME,
                        GTAEMachines.ITEM_EXPORT_BUS_ME,
                        GTAEMachines.STOCKING_IMPORT_HATCH_ME,
                        GTAEMachines.FLUID_EXPORT_HATCH_ME
                }
            };
            ReferenceOpenHashSet var1 = new ReferenceOpenHashSet(200);
            int var2 = var0.length;

            for (int var3 = 0; var3 < var2; var3++) {
                MachineDefinition[] var4;
                MachineDefinition[] var8;
                int var5 = (var8 = var4 = var0[var3]).length;

                for (int var6 = 0; var6 < var5; var6++) {
                    MachineDefinition var7;
                    if ((var7 = var8[var6]) != null) {
                        var1.add(var7.get());
                    }
                }
            }

            return var1;
        }
    }
}
