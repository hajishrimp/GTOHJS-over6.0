package com.gtolib.monitor;

import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.gui.fancy.FancyMachineUIWidget;
import com.gregtechceu.gtceu.api.gui.fancy.IFancyUIProvider;
import com.gregtechceu.gtceu.uipro.window.MachineWindow;
import com.gtolib.GTOCore;
import com.gtolib.ㅤ࣭ࣦࣼ;
import com.gtolib.ㅤ࣯࣮ࣷ;
import com.lowdragmc.lowdraglib.gui.factory.UIFactory;
import com.lowdragmc.lowdraglib.gui.modular.IUIHolder;
import com.lowdragmc.lowdraglib.gui.modular.ModularUI;
import com.lowdragmc.lowdraglib.gui.texture.IGuiTexture;
import com.lowdragmc.lowdraglib.gui.texture.ItemStackTexture;
import com.lowdragmc.lowdraglib.gui.widget.Widget;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import org.jetbrains.annotations.Nullable;

public final class MonitorHudEditorFactory extends UIFactory<MonitorHudEditorFactory.ㅤ࣯ࣩࣥ> {
    public static final MonitorHudEditorFactory ㅤࣦࣵࣥ = new MonitorHudEditorFactory();

    private MonitorHudEditorFactory() {
        super(GTOCore.id("monitor_hud_editor"));
    }

    public static void init() {
        UIFactory.register(ㅤࣦࣵࣥ);
    }

    public static void ㅤࣦࣵࣥ(ServerPlayer var0) {
        ㅤࣦࣵࣥ.openUI(new MonitorHudEditorFactory.ㅤ࣯ࣩࣥ(var0), var0);
    }

    @Nullable
    protected ModularUI ㅤࣦࣵࣥ(@Nullable MonitorHudEditorFactory.ㅤ࣯ࣩࣥ var1, Player var2) {
        if (var1 == null) {
            return null;
        }

        var1.ㅤࣦࣵࣥ = var2;
        return var1.createUI(var2);
    }

    @Nullable
    protected MonitorHudEditorFactory.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ(FriendlyByteBuf var1) {
        return new MonitorHudEditorFactory.ㅤ࣯ࣩࣥ(null);
    }

    protected void ㅤࣦࣵࣥ(FriendlyByteBuf var1, MonitorHudEditorFactory.ㅤ࣯ࣩࣥ var2) {
    }

    public static final class ㅤ࣯ࣩࣥ implements IUIHolder {
        @Nullable
        Player ㅤࣦࣵࣥ;

        ㅤ࣯ࣩࣥ(@Nullable Player var1) {
            this.ㅤࣦࣵࣥ = var1;
        }

        public ModularUI createUI(Player var1) {
            return MachineWindow.createUI(new MonitorHudEditorFactory.ㅤࣩࣸࣻ(var1), this, var1);
        }

        public boolean isInvalid() {
            return this.ㅤࣦࣵࣥ == null || !this.ㅤࣦࣵࣥ.isAlive() || !ㅤ࣭ࣦࣼ.ㅤࣥࣼࣷ().ㅤࣦࣵࣥ(this.ㅤࣦࣵࣥ);
        }

        public boolean isRemote() {
            return GTCEu.isClientThread();
        }

        public void markAsDirty() {
        }
    }

    record ㅤࣩࣸࣻ(Player player) implements IFancyUIProvider {
        ㅤࣩࣸࣻ(Player player) {
            this.player = player;
        }

        public Widget createMainPage(FancyMachineUIWidget var1) {
            return new ㅤ࣯࣮ࣷ(this.player);
        }

        public IGuiTexture getTabIcon() {
            return new ItemStackTexture(new Item[]{ㅤ࣭ࣦࣼ.ㅤࣥࣼࣷ().ㅤ࣯ࣴ࣪()});
        }

        public Component getTitle() {
            return Component.translatable("gtocore.monitor.hud.editor.title");
        }

        public boolean hasPlayerInventory() {
            return false;
        }
    }
}
