package com.gtolib.monitor;

import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.gui.fancy.FancyMachineUIWidget;
import com.gregtechceu.gtceu.api.gui.fancy.IFancyUIProvider;
import com.gregtechceu.gtceu.uipro.window.MachineWindow;
import com.gtolib.GTOCore;
import com.gtolib.ㅤ࣭ࣧ࣫;
import com.gtolib.ㅤ࣬ࣸࣥ;
import com.gtolib.ㅤ࣯࣮ࣽ;
import com.gtolib.ㅤࣱࣷࣵ;
import com.gtolib.ㅤࣺ࣭ࣤ;
import com.lowdragmc.lowdraglib.gui.factory.UIFactory;
import com.lowdragmc.lowdraglib.gui.modular.IUIHolder;
import com.lowdragmc.lowdraglib.gui.modular.ModularUI;
import com.lowdragmc.lowdraglib.gui.texture.IGuiTexture;
import com.lowdragmc.lowdraglib.gui.texture.ItemStackTexture;
import com.lowdragmc.lowdraglib.gui.widget.Widget;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.jetbrains.annotations.Nullable;

public final class MonitorControlFactory extends UIFactory<MonitorControlFactory.ㅤ࣯ࣩࣥ> {
    public static final MonitorControlFactory ㅤࣦࣵࣥ = new MonitorControlFactory();

    private MonitorControlFactory() {
        super(GTOCore.id("monitor_control"));
    }

    public static void init() {
        UIFactory.register(ㅤࣦࣵࣥ);
    }

    public static void ㅤࣦࣵࣥ(ServerPlayer var0, BlockPos var1, Direction var2) {
        BlockEntity var3;
        if (var0.level().mayInteract(var0, var1) && (var3 = var0.level().getBlockEntity(var1)) instanceof ㅤ࣭ࣧ࣫) {
            var3 = var3;
            ㅤ࣯࣮ࣽ var5;
            if ((var5 = var3.ㅤࣦࣵࣥ(var2)) != null && var5.ㅤ࣮࣭ࣺ()) {
                ㅤࣦࣵࣥ.openUI(new MonitorControlFactory.ㅤ࣯ࣩࣥ(var1.immutable(), var2, var5.ㅤࣦࣵࣥ(), var0.level()), var0);
            }
        }
    }

    @Nullable
    protected ModularUI ㅤࣦࣵࣥ(@Nullable MonitorControlFactory.ㅤ࣯ࣩࣥ var1, Player var2) {
        if (var1 == null) {
            return null;
        }

        var1.ㅤࣦࣨࣻ = var2.level();
        return var1.createUI(var2);
    }

    @Nullable
    protected MonitorControlFactory.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ(FriendlyByteBuf var1) {
        return new MonitorControlFactory.ㅤ࣯ࣩࣥ(var1.readBlockPos(), Direction.from3DDataValue(var1.readByte()), MonitorPanelTypes.ㅤࣦࣵࣥ(var1.readByte()), null);
    }

    protected void ㅤࣦࣵࣥ(FriendlyByteBuf var1, MonitorControlFactory.ㅤ࣯ࣩࣥ var2) {
        var1.writeBlockPos(var2.ㅤࣦࣵࣥ);
        var1.writeByte(var2.ㅤࣺ࣬ࣾ.get3DDataValue());
        var1.writeByte(var2.ㅤ࣮࣭ࣺ.index());
    }

    public static final class ㅤ࣯ࣩࣥ implements IUIHolder {
        public final BlockPos ㅤࣦࣵࣥ;
        public final Direction ㅤࣺ࣬ࣾ;
        public final MonitorPanelType ㅤ࣮࣭ࣺ;
        @Nullable
        public Level ㅤࣦࣨࣻ;

        ㅤ࣯ࣩࣥ(BlockPos var1, Direction var2, MonitorPanelType var3, @Nullable Level var4) {
            this.ㅤࣦࣵࣥ = var1;
            this.ㅤࣺ࣬ࣾ = var2;
            this.ㅤ࣮࣭ࣺ = var3;
            this.ㅤࣦࣨࣻ = var4;
        }

        @Nullable
        public ㅤ࣯࣮ࣽ ㅤࣦࣵࣥ() {
            BlockEntity var1;
            if (this.ㅤࣦࣨࣻ != null && this.ㅤࣦࣨࣻ.isLoaded(this.ㅤࣦࣵࣥ) && (var1 = this.ㅤࣦࣨࣻ.getBlockEntity(this.ㅤࣦࣵࣥ)) instanceof ㅤ࣭ࣧ࣫) {
                var1 = var1;
                return var1.ㅤࣦࣵࣥ(this.ㅤࣺ࣬ࣾ);
            } else {
                return null;
            }
        }

        public ModularUI createUI(Player var1) {
            return MachineWindow.createUI(new MonitorControlFactory.ㅤࣩࣸࣻ(this), this, var1);
        }

        public boolean isInvalid() {
            ㅤ࣯࣮ࣽ var1;
            return (var1 = this.ㅤࣦࣵࣥ()) == null || !var1.ㅤ࣮࣭ࣺ() || var1.ㅤࣦࣵࣥ() != this.ㅤ࣮࣭ࣺ;
        }

        public boolean isRemote() {
            return GTCEu.isClientThread();
        }

        public void markAsDirty() {
        }
    }

    record ㅤࣩࣸࣻ(MonitorControlFactory.ㅤ࣯ࣩࣥ target) implements IFancyUIProvider {
        ㅤࣩࣸࣻ(MonitorControlFactory.ㅤ࣯ࣩࣥ target) {
            this.target = target;
        }

        public Widget createMainPage(FancyMachineUIWidget var1) {
            if (this.target.ㅤ࣮࣭ࣺ.ㅤࣦࣵࣥ()) {
                return new ㅤࣺ࣭ࣤ(this.target);
            } else {
                return (Widget)(this.target.ㅤ࣮࣭ࣺ.ㅤࣺ࣬ࣾ() ? new ㅤࣱࣷࣵ(this.target) : new ㅤ࣬ࣸࣥ(this.target));
            }
        }

        public IGuiTexture getTabIcon() {
            return new ItemStackTexture(new Item[]{this.target.ㅤ࣮࣭ࣺ.item().get()});
        }

        public Component getTitle() {
            return this.target.ㅤ࣮࣭ࣺ.item().get().getDescription();
        }

        public boolean hasPlayerInventory() {
            return false;
        }
    }
}
