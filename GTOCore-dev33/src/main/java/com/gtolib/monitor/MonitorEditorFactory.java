package com.gtolib.monitor;

import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.gui.fancy.FancyMachineUIWidget;
import com.gregtechceu.gtceu.api.gui.fancy.IFancyUIProvider;
import com.gregtechceu.gtceu.uipro.window.MachineWindow;
import com.gtolib.GTOCore;
import com.gtolib.ㅤ࣭ࣧ࣫;
import com.gtolib.ㅤ࣭ࣦࣼ;
import com.gtolib.ㅤ࣯࣮ࣽ;
import com.gtolib.ㅤࣺࣣࣻ;
import com.gtolib.ㅤࣾࣨࣸ;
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

public final class MonitorEditorFactory extends UIFactory<MonitorEditorFactory.ㅤ࣯ࣩࣥ> {
    public static final MonitorEditorFactory ㅤࣦࣵࣥ = new MonitorEditorFactory();

    private MonitorEditorFactory() {
        super(GTOCore.id("monitor_editor"));
    }

    public static void init() {
        UIFactory.register(ㅤࣦࣵࣥ);
    }

    public static void ㅤࣦࣵࣥ(ServerPlayer var0, BlockPos var1, Direction var2) {
        BlockEntity var3;
        if ((var3 = var0.level().getBlockEntity(var1)) instanceof ㅤ࣭ࣧ࣫) {
            var3 = var3;
            ㅤ࣯࣮ࣽ var5;
            if ((var5 = var3.ㅤࣦࣵࣥ(var2)) != null && var5.ㅤࣲ࣯ࣣ()) {
                ㅤࣦࣵࣥ.openUI(new MonitorEditorFactory.ㅤ࣯ࣩࣥ(var1, var2, var5.ㅤࣲࣶࣥ, var0.level()), var0);
            }
        }
    }

    @Nullable
    protected ModularUI ㅤࣦࣵࣥ(@Nullable MonitorEditorFactory.ㅤ࣯ࣩࣥ var1, Player var2) {
        if (var1 == null) {
            return null;
        }

        var1.ㅤࣦࣨࣻ = var2.level();
        return var1.createUI(var2);
    }

    @Nullable
    protected MonitorEditorFactory.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ(FriendlyByteBuf var1) {
        return new MonitorEditorFactory.ㅤ࣯ࣩࣥ(var1.readBlockPos(), Direction.from3DDataValue(var1.readByte()), var1.readVarInt(), null);
    }

    protected void ㅤࣦࣵࣥ(FriendlyByteBuf var1, MonitorEditorFactory.ㅤ࣯ࣩࣥ var2) {
        var1.writeBlockPos(var2.ㅤࣦࣵࣥ);
        var1.writeByte(var2.ㅤࣺ࣬ࣾ.get3DDataValue());
        var1.writeVarInt(var2.ㅤ࣮࣭ࣺ);
    }

    public static final class ㅤ࣯ࣩࣥ implements IUIHolder {
        public final BlockPos ㅤࣦࣵࣥ;
        public final Direction ㅤࣺ࣬ࣾ;
        final int ㅤ࣮࣭ࣺ;
        @Nullable
        Level ㅤࣦࣨࣻ;

        ㅤ࣯ࣩࣥ(BlockPos var1, Direction var2, int var3, @Nullable Level var4) {
            this.ㅤࣦࣵࣥ = var1;
            this.ㅤࣺ࣬ࣾ = var2;
            this.ㅤ࣮࣭ࣺ = var3;
            this.ㅤࣦࣨࣻ = var4;
        }

        @Nullable
        public ㅤ࣭ࣧ࣫ ㅤࣦࣵࣥ() {
            if (this.ㅤࣦࣨࣻ != null && this.ㅤࣦࣨࣻ.isLoaded(this.ㅤࣦࣵࣥ)) {
                BlockEntity var1;
                ㅤ࣭ࣧ࣫ var2;
                return (var1 = this.ㅤࣦࣨࣻ.getBlockEntity(this.ㅤࣦࣵࣥ)) instanceof ㅤ࣭ࣧ࣫ ? (var2 = (ㅤ࣭ࣧ࣫)var1) : null;
            } else {
                return null;
            }
        }

        @Nullable
        public ㅤ࣯࣮ࣽ ㅤࣺ࣬ࣾ() {
            ㅤ࣭ࣧ࣫ var1;
            return (var1 = this.ㅤࣦࣵࣥ()) == null ? null : var1.ㅤࣦࣵࣥ(this.ㅤࣺ࣬ࣾ);
        }

        @Nullable
        public ㅤࣺࣣࣻ ㅤ࣮࣭ࣺ() {
            ㅤ࣯࣮ࣽ var1;
            return (var1 = this.ㅤࣺ࣬ࣾ()) == null ? null : var1.ㅤ࣮ࣽࣨ;
        }

        public ModularUI createUI(Player var1) {
            return MachineWindow.createUI(new MonitorEditorFactory.ㅤࣩࣸࣻ(this, var1), this, var1);
        }

        public boolean isInvalid() {
            ㅤ࣯࣮ࣽ var1;
            return (var1 = this.ㅤࣺ࣬ࣾ()) == null || !var1.ㅤࣲ࣯ࣣ() || var1.ㅤࣲࣶࣥ != this.ㅤ࣮࣭ࣺ || var1.ㅤ࣮ࣽࣨ == null;
        }

        public boolean isRemote() {
            return GTCEu.isClientThread();
        }

        public void markAsDirty() {
        }
    }

    record ㅤࣩࣸࣻ(MonitorEditorFactory.ㅤ࣯ࣩࣥ target, Player player) implements IFancyUIProvider {
        ㅤࣩࣸࣻ(MonitorEditorFactory.ㅤ࣯ࣩࣥ target, Player player) {
            this.target = target;
            this.player = player;
        }

        public Widget createMainPage(FancyMachineUIWidget var1) {
            return new ㅤࣾࣨࣸ(this.target, this.player);
        }

        public IGuiTexture getTabIcon() {
            return new ItemStackTexture(new Item[]{ㅤ࣭ࣦࣼ.ㅤࣥࣼࣷ().ㅤ࣮࣭ࣺ()});
        }

        public Component getTitle() {
            ㅤ࣯࣮ࣽ var1;
            return (var1 = this.target.ㅤࣺ࣬ࣾ()) == null
                ? Component.translatable("gtocore.monitor.editor.title.empty")
                : Component.translatable("gtocore.monitor.editor.title", new Object[]{var1.ㅤ࣭ࣩࣶ, var1.ㅤࣹࣦ࣪});
        }

        public boolean hasPlayerInventory() {
            return false;
        }
    }
}
