package com.gtolib;

import com.gregtechceu.gtceu.GTCEu.Mods;
import com.gregtechceu.gtceu.uipro.Level;
import com.gregtechceu.gtceu.uipro.UIElement;
import com.gregtechceu.gtceu.uipro.canvas.CanvasGrid;
import com.gregtechceu.gtceu.uipro.canvas.CanvasView;
import com.gregtechceu.gtceu.uipro.data.RPC;
import com.gregtechceu.gtceu.uipro.data.SyncValue;
import com.gregtechceu.gtceu.uipro.elements.Button;
import com.gregtechceu.gtceu.uipro.elements.Dock;
import com.gregtechceu.gtceu.uipro.elements.Form;
import com.gregtechceu.gtceu.uipro.elements.InfoIcon;
import com.gregtechceu.gtceu.uipro.elements.ScrollerView;
import com.gregtechceu.gtceu.uipro.styletemplate.UITheme;
import com.gregtechceu.gtceu.uipro.styletemplate.UITheme.ButtonVariant;
import com.gregtechceu.gtceu.uipro.view.ZoomBar;
import com.gregtechceu.gtceu.uipro.window.CardHost;
import com.gregtechceu.gtceu.uipro.window.Popup;
import com.gto.datasynclib.datastream.codec.StreamCodec;
import com.gtolib.monitor.HudBoard;
import com.gtolib.monitor.HudPanels;
import com.gtolib.monitor.MonitorHud;
import com.gtolib.monitor.client.MonitorHudClient;
import com.gtolib.monitor.client.MonitorHudEditorClient;
import com.lowdragmc.lowdraglib.gui.texture.ResourceTexture;
import dev.vfyjxf.taffy.style.TaffyPosition;
import java.util.Iterator;
import java.util.List;
import java.util.function.UnaryOperator;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Unit;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.Nullable;

public final class ㅤ࣯࣮ࣷ extends UIElement implements ㅤࣲࣳࣾ {
    private static final int ㅤࣹࣦ࣪ = 252;
    private static final int ㅤࣲࣶࣥ = 180;
    private static final int ㅤࣩࣴࣻ = 720;
    private static final int ㅤ࣮ࣽࣨ = 432;
    private static final int ㅤࣹ࣪ࣵ = 162;
    private static final int ㅤ࣫ࣼࣴ = 6;
    private static final int ㅤࣱࣾࣧ = 180 + (Mods.isEMILoaded() ? 216 : 0);
    private static final int ㅤࣰࣶࣷ = 54;
    private static final StreamCodec<FriendlyByteBuf, MonitorHud.ㅤࣩࣸࣻ> ㅤࣩ࣭ࣨ = StreamCodec.of(
        (var0, var1) -> {
            var0.writeVarInt(var1.revision());
            var0.writeVarInt(var1.anchor());
            var0.writeVarInt(var1.x());
            var0.writeVarInt(var1.y());
            var0.writeVarInt(var1.w());
            var0.writeVarInt(var1.h());
            ㅤࣩࣤ࣪.ㅤࣦࣵࣥ(var0, var1.source());
            var0.writeUtf(var1.channel(), 64);
            var0.writeResourceLocation(var1.kind());
        },
        var0 -> new MonitorHud.ㅤࣩࣸࣻ(
            var0.readVarInt(),
            var0.readVarInt(),
            var0.readVarInt(),
            var0.readVarInt(),
            var0.readVarInt(),
            var0.readVarInt(),
            ㅤࣩࣤ࣪.ㅤࣦࣵࣥ(var0),
            var0.readUtf(64),
            var0.readResourceLocation()
        )
    );
    private static final StreamCodec<FriendlyByteBuf, MonitorHud.ㅤ࣮ࣤ࣪> ㅤ࣬ࣾࣨ = StreamCodec.of(
        (var0, var1) -> {
            var0.writeVarInt(var1.revision());
            var0.writeVarInt(var1.id());
            var0.writeVarInt(var1.anchor());
            var0.writeVarInt(var1.x());
            var0.writeVarInt(var1.y());
            var0.writeVarInt(var1.w());
            var0.writeVarInt(var1.h());
        },
        var0 -> new MonitorHud.ㅤ࣮ࣤ࣪(
            var0.readVarInt(), var0.readVarInt(), var0.readVarInt(), var0.readVarInt(), var0.readVarInt(), var0.readVarInt(), var0.readVarInt()
        )
    );
    private static final StreamCodec<FriendlyByteBuf, MonitorHud.ㅤࣺࣾࣴ> ㅤࣲ࣮ࣤ = StreamCodec.of((var0, var1) -> {
        var0.writeVarInt(var1.revision());
        var0.writeVarInt(var1.id());
    }, var0 -> new MonitorHud.ㅤࣺࣾࣴ(var0.readVarInt(), var0.readVarInt()));
    private static final int ㅤࣶࣵࣤ = 1073741824;
    private static final Component[] ㅤࣲࣦࣵ = new Component[]{
        Component.translatable("gtocore.monitor.hud.visibility.always"),
        Component.translatable("gtocore.monitor.hud.visibility.interacting", new Object[]{Component.keybind("key.gtocore.hud_interact")})
    };
    final Player ㅤࣦࣵࣥ;
    final SyncValue<ㅤࣩࣤ࣪> ㅤࣺ࣬ࣾ;
    final SyncValue<Boolean> ㅤ࣮࣭ࣺ;
    final RPC<MonitorHud.ㅤࣩࣸࣻ> ㅤࣦࣨࣻ;
    final RPC<MonitorHud.ㅤ࣮ࣤ࣪> ㅤ࣯ࣴ࣪;
    final RPC<MonitorHud.ㅤࣺࣾࣴ> ㅤࣱࣳࣥ;
    final RPC<Unit> ㅤࣥࣼࣷ;
    final RPC<Unit> ㅤࣹࣳࣷ;
    private final RPC<Unit> ㅤࣶࣾࣷ;
    final ㅤࣺࣹࣼ ㅤࣲ࣯ࣣ;
    final ㅤࣹࣷࣤ ㅤࣲࣦࣻ;
    final ScrollerView ㅤ࣭ࣤࣳ;
    final CardHost ㅤࣰࣥࣳ;
    final CardHost ㅤ࣭ࣩࣶ;
    private final ㅤࣰࣧࣳ ㅤ࣬ࣻࣤ;

    public ㅤ࣯࣮ࣷ(Player var1) {
        this.ㅤࣦࣵࣥ = var1;
        this.layout(var0 -> var0.row().gapAll(4.0F));
        this.ㅤࣺ࣬ࣾ = this.addSyncValue(SyncValue.of(this::ㅤࣲ࣯ࣣ, ㅤࣩࣤ࣪.ㅤ࣮࣭ࣺ, ㅤࣩࣤ࣪.ㅤࣦࣵࣥ));
        this.ㅤ࣮࣭ࣺ = this.addSyncValue(SyncValue.ofBool(() -> {
            ServerPlayer var1x;
            return var1 instanceof ServerPlayer && MonitorHud.ㅤࣺ࣬ࣾ(var1x = (ServerPlayer)var1);
        }, false));
        this.ㅤࣦࣨࣻ = this.addRPC(ㅤࣩ࣭ࣨ, (var0, var1x) -> {
            if (var0 instanceof ServerPlayer) {
                ServerPlayer var2x;
                MonitorHud.ㅤࣦࣵࣥ(var2x = (ServerPlayer)var0, var1x);
            }
        }).limit(4);
        this.ㅤ࣯ࣴ࣪ = this.addRPC(ㅤ࣬ࣾࣨ, (var0, var1x) -> {
            if (var0 instanceof ServerPlayer) {
                ServerPlayer var2x;
                MonitorHud.ㅤࣦࣵࣥ(var2x = (ServerPlayer)var0, var1x);
            }
        }).limit(8);
        this.ㅤࣱࣳࣥ = this.addRPC(ㅤࣲ࣮ࣤ, (var0, var1x) -> {
            if (var0 instanceof ServerPlayer) {
                ServerPlayer var2x;
                MonitorHud.ㅤࣦࣵࣥ(var2x = (ServerPlayer)var0, var1x);
            }
        }).limit(4);
        this.ㅤࣥࣼࣷ = this.addRPC(var0 -> {
            if (var0 instanceof ServerPlayer) {
                ServerPlayer var1x;
                MonitorHud.ㅤࣥࣼࣷ(var1x = (ServerPlayer)var0);
            }
        }).limit(4);
        this.ㅤࣹࣳࣷ = this.addRPC(var0 -> {
            if (var0 instanceof ServerPlayer) {
                ServerPlayer var1x;
                MonitorHud.ㅤࣹࣳࣷ(var1x = (ServerPlayer)var0);
            }
        }).limit(4);
        this.ㅤࣶࣾࣷ = this.addRPC(var0 -> {
            if (var0 instanceof ServerPlayer) {
                ServerPlayer var1x;
                MonitorHud.ㅤࣲ࣯ࣣ(var1x = (ServerPlayer)var0);
            }
        }).limit(2);
        this.ㅤࣰࣥࣳ = new CardHost("monitor.hud.card", this::ㅤ࣮࣭ࣺ);
        this.ㅤ࣭ࣩࣶ = new CardHost("monitor.hud.browser", this::ㅤࣺ࣬ࣾ);
        this.ㅤ࣭ࣩࣶ.layout(var0 -> var0.positionType(TaffyPosition.ABSOLUTE).top(4.0F).left(4.0F));
        this.ㅤࣲ࣯ࣣ = new ㅤࣺࣹࣼ(this, 252, 180);
        this.ㅤࣲ࣯ࣣ.setRememberView(false);
        this.ㅤࣲ࣯ࣣ.setGrid(new CanvasGrid(10.0F, 12.0F, 2, UITheme.CANVAS_GRID_LINE, UITheme.CANVAS_GRID_ACCENT));
        this.ㅤࣲ࣯ࣣ.fillScreen(ㅤࣱࣾࣧ, 54, 720, 432);
        this.ㅤࣲ࣯ࣣ.addFloatingCard(this.ㅤࣰࣥࣳ);
        Button var2 = ZoomBar.dockButton(ㅤࣱࣸࣷ.ㅤࣺ࣬ࣾ, Component.translatable("gtocore.monitor.editor.undo"), () -> this.ㅤࣥࣼࣷ.send(Unit.INSTANCE))
            .disabled(() -> {
                ServerPlayer var1x;
                return !(var1 instanceof ServerPlayer) || !MonitorHud.ㅤ࣯ࣴ࣪(var1x = (ServerPlayer)var1);
            }, Component.translatable("gtocore.monitor.editor.nothing_to_undo"));
        Button var6 = ZoomBar.dockButton(ㅤࣱࣸࣷ.ㅤ࣮࣭ࣺ, Component.translatable("gtocore.monitor.editor.redo"), () -> this.ㅤࣹࣳࣷ.send(Unit.INSTANCE))
            .disabled(() -> {
                ServerPlayer var1x;
                return !(var1 instanceof ServerPlayer) || !MonitorHud.ㅤࣱࣳࣥ(var1x = (ServerPlayer)var1);
            }, Component.translatable("gtocore.monitor.editor.nothing_to_redo"));
        InfoIcon var3 = InfoIcon.of(
            Level.NORMAL,
            new Component[]{
                Component.translatable("gtocore.monitor.editor.hint.cell"),
                Component.translatable("gtocore.monitor.editor.hint.area"),
                Component.translatable("gtocore.monitor.editor.hint.card"),
                Component.translatable("gtocore.monitor.hud.hint.move"),
                Component.translatable("gtocore.monitor.editor.hint.delete"),
                Component.translatable("gtocore.monitor.editor.hint.resize"),
                Component.translatable("gtocore.monitor.editor.hint.pan"),
                Component.translatable("gtocore.monitor.hud.hint.anchor"),
                CanvasView.HELP_ZOOM
            }
        );
        Button var4;
        (var4 = ZoomBar.dockButton(ㅤࣱࣸࣷ.ㅤࣦࣨࣻ, ㅤࣾࣨࣸ.ㅤࣦࣵࣥ, () -> this.ㅤࣶࣾࣷ.send(Unit.INSTANCE))).tooltips(new Component[]{ㅤࣾࣨࣸ.ㅤࣦࣵࣥ, ㅤࣾࣨࣸ.ㅤࣺ࣬ࣾ});
        Button var5;
        (var5 = ZoomBar.dockButton(
                    new ResourceTexture(GTOCore.id("textures/gui/monitor/in_game.png")),
                    Component.translatable("gtocore.monitor.hud.background"),
                    () -> MonitorHudEditorClient.ㅤࣦࣵࣥ(this.ㅤࣲ࣯ࣣ)
                )
                .bindClientVariant(() -> this.ㅤࣲ࣯ࣣ.ㅤ࣮࣭ࣺ() ? ButtonVariant.CONFIRM : ButtonVariant.DEFAULT))
            .tooltips(new Component[]{Component.translatable("gtocore.monitor.hud.background"), Component.translatable("gtocore.monitor.hud.background.desc")});
        this.ㅤࣲ࣯ࣣ
            .addOverlay(
                new Dock()
                    .addGroup(ZoomBar.dock(this.ㅤࣲ࣯ࣣ))
                    .addGroup(ZoomBar.dockRow().addChild(var2).addChild(var6).addChild(var4).addChild(var5))
                    .addGroup(var3)
            );
        this.ㅤࣲࣦࣻ = new ㅤࣹࣷࣤ(this, -1);
        this.ㅤ࣭ࣤࣳ = new ScrollerView("monitor.hud.palette", 162, 18);
        this.ㅤ࣭ࣤࣳ.setBackground(UITheme.TRAY);
        this.ㅤ࣭ࣤࣳ.setViewportInset(1);
        this.ㅤ࣭ࣤࣳ.setAdaptiveHeight(178);
        this.ㅤ࣭ࣤࣳ.addScrollViewChild(UIElement.column(-1).layout(var0 -> var0.paddingAll(2.0F)).addChild(this.ㅤࣲࣦࣻ));
        this.addChild(this.ㅤࣲ࣯ࣣ);
        this.addChild(this.ㅤ࣭ࣤࣳ);
        this.addChild(this.ㅤ࣭ࣩࣶ);
        this.ㅤ࣬ࣻࣤ = new ㅤࣰࣧࣳ(this.ㅤࣲ࣯ࣣ, this.ㅤ࣭ࣤࣳ, 252, 180);
    }

    private ㅤࣩࣤ࣪ ㅤࣲ࣯ࣣ() {
        Player var1 = this.ㅤࣦࣵࣥ;
        ServerPlayer var2;
        return this.ㅤࣦࣵࣥ instanceof ServerPlayer ? MonitorHud.ㅤࣦࣨࣻ(var2 = (ServerPlayer)var1) : ㅤࣩࣤ࣪.ㅤࣦࣵࣥ;
    }

    @Nullable
    public HudBoard ㅤࣦࣵࣥ() {
        Player var1 = this.ㅤࣦࣵࣥ;
        if (this.ㅤࣦࣵࣥ instanceof ServerPlayer) {
            ServerPlayer var2;
            return MonitorHud.ㅤࣦࣵࣥ(var2 = (ServerPlayer)var1).ㅤࣦࣵࣥ;
        } else {
            return this.ㅤࣦࣵࣥ.level().isClientSide ? this.ㅤࣲࣦࣻ() : null;
        }
    }

    @OnlyIn(Dist.CLIENT)
    private HudBoard ㅤࣲࣦࣻ() {
        return MonitorHudClient.board();
    }

    public ㅤࣺࣹࣼ ㅤࣺ࣬ࣾ() {
        return this.ㅤࣲ࣯ࣣ;
    }

    @Override
    public ㅤࣩࣤ࣪ ㅤࣰࣥࣳ() {
        return (ㅤࣩࣤ࣪)this.ㅤࣺ࣬ࣾ.getValue();
    }

    @Override
    public boolean ㅤࣱࣳࣥ() {
        return Boolean.TRUE.equals(this.ㅤ࣮࣭ࣺ.getValue());
    }

    @OnlyIn(Dist.CLIENT)
    @Nullable
    @Override
    public ㅤ࣬ࣷࣾ ㅤࣦࣵࣥ(ㅤࣩࣤ࣪.ㅤ࣯ࣩࣥ var1) {
        if (HudPanels.ㅤࣦࣵࣥ.equals(var1.source().builtin())) {
            ㅤ࣬ࣷࣾ var4;
            return (var4 = MonitorHudClient.ㅤࣦࣵࣥ(var1.channel())) != null
                ? var4
                : new ㅤ࣬ࣷࣾ.ㅤ࣮ࣤ࣪(Component.translatable("gtocore.monitor.hud.panel.placeholder"), null);
        }

        Iterator var2 = this.ㅤࣲࣦࣻ().ㅤࣲࣦࣻ.iterator();

        while (var2.hasNext()) {
            ㅤࣺࣣࣻ.ㅤࣩࣸࣻ var3;
            ㅤ࣬ࣷࣾ var5;
            if ((var3 = ((HudBoard.Entry)var2.next()).card()).kind().equals(var1.kind())
                && var3.channel().equals(var1.channel())
                && var3.source().equals(var1.source())
                && (var5 = MonitorHudClient.ㅤࣦࣵࣥ(var3.id())) != null) {
                return var5;
            }
        }

        return null;
    }

    @OnlyIn(Dist.CLIENT)
    private void ㅤࣦࣵࣥ(ㅤࣩࣤ࣪.ㅤ࣯ࣩࣥ var1, ㅤࣰࣻ࣪ var2) {
        MonitorHudEditorClient.ㅤࣦࣵࣥ(this, var1, var2);
        this.ㅤ࣭ࣩࣶ.close();
    }

    @OnlyIn(Dist.CLIENT)
    @Override
    public void ㅤࣦࣵࣥ(ㅤࣩࣤ࣪.ㅤ࣯ࣩࣥ var1, double var2, double var4) {
        MonitorHudEditorClient.ㅤࣦࣵࣥ(this, var1, var2, var4);
    }

    @OnlyIn(Dist.CLIENT)
    @Nullable
    @Override
    public ㅤࣩࣤ࣪.ㅤ࣯ࣩࣥ ㅤ࣭ࣩࣶ() {
        return MonitorHudEditorClient.ㅤࣦࣨࣻ();
    }

    public void ㅤࣦࣵࣥ(int var1) {
        this.ㅤ࣭ࣩࣶ.close();
        this.ㅤࣰࣥࣳ.open(var1);
    }

    public void ㅤ࣮࣭ࣺ() {
        this.ㅤࣰࣥࣳ.close();
        this.ㅤ࣭ࣩࣶ.open(1073741824);
    }

    public void ㅤࣦࣨࣻ() {
        this.ㅤࣥࣼࣷ.send(Unit.INSTANCE);
    }

    public void ㅤ࣯ࣴ࣪() {
        this.ㅤࣹࣳࣷ.send(Unit.INSTANCE);
    }

    public void ㅤࣥࣼࣷ() {
        this.ㅤࣰࣥࣳ.close();
        this.ㅤ࣭ࣩࣶ.close();
    }

    public boolean ㅤࣹࣳࣷ() {
        return this.ㅤࣰࣥࣳ.isOpenOrRequested() || this.ㅤ࣭ࣩࣶ.isOpenOrRequested();
    }

    public void ㅤࣦࣵࣥ(MonitorHud.ㅤࣩࣸࣻ var1) {
        this.ㅤࣦࣨࣻ.send(var1);
    }

    public void ㅤࣦࣵࣥ(MonitorHud.ㅤ࣮ࣤ࣪ var1) {
        this.ㅤ࣯ࣴ࣪.send(var1);
    }

    public void ㅤࣦࣵࣥ(MonitorHud.ㅤࣺࣾࣴ var1) {
        this.ㅤࣱࣳࣥ.send(var1);
    }

    @Nullable
    private Popup ㅤࣺ࣬ࣾ(int var1) {
        return var1 != 1073741824
            ? null
            : ㅤࣻࣴࣷ.ㅤࣦࣵࣥ(this, ㅤࣻࣴࣷ.ㅤࣦࣵࣥ(this), Component.translatable("gtocore.monitor.hud.no_shares"), var0 -> true, (var1x, var2) -> this.ㅤࣦࣵࣥ(var1x, var2));
    }

    @Nullable
    private Popup ㅤ࣮࣭ࣺ(int var1) {
        HudBoard var2;
        HudBoard.Entry var4;
        ㅤࣺࣣࣻ.ㅤࣩࣸࣻ var5;
        return (var4 = (var2 = this.ㅤࣦࣵࣥ()) == null ? null : var2.ㅤࣦࣵࣥ(var1)) == null
            ? null
            : Popup.of(() -> (Component)(var0 == null ? Component.empty() : var0.ㅤࣦࣨࣻ()), var3 -> {
                var3.addChild(Form.choiceRow(Component.translatable("gtocore.monitor.hud.visibility"), ㅤࣲࣦࣵ.length, var0 -> ㅤࣲࣦࣵ[var0], () -> {
                    HudBoard var2xx;
                    HudBoard.Entry var3x;
                    return (var3x = (var2xx = this.ㅤࣦࣵࣥ()) == null ? null : var2xx.ㅤࣦࣵࣥ(var1)) != null && var3x.interactionOnly() ? 1 : 0;
                }, var2xx -> {
                    Player var3x = this.ㅤࣦࣵࣥ;
                    if (this.ㅤࣦࣵࣥ instanceof ServerPlayer) {
                        ServerPlayer var4x;
                        MonitorHud.ㅤࣦࣵࣥ(var4x = (ServerPlayer)var3x, var1, var2xx == 1);
                    }
                }, new Component[0]));
                ㅤࣦࣦ࣪.ㅤࣦࣵࣥ(var3, var5, new ㅤ࣯࣮ࣷ.ㅤࣩࣸࣻ(var1));
            });
    }

    @OnlyIn(Dist.CLIENT)
    public void updateScreen() {
        super.updateScreen();
        this.ㅤ࣬ࣻࣤ.ㅤࣺ࣬ࣾ();
        this.ㅤ࣭ࣩࣶ.setMaxHeight(this.getSizeHeight() - 8);
    }

    @OnlyIn(Dist.CLIENT)
    public boolean mouseClicked(double var1, double var3, int var5) {
        return this.ㅤ࣬ࣻࣤ.ㅤࣦࣵࣥ(var1, var3, var5) || super.mouseClicked(var1, var3, var5);
    }

    @OnlyIn(Dist.CLIENT)
    public boolean mouseDragged(double var1, double var3, int var5, double var6, double var8) {
        return this.ㅤ࣬ࣻࣤ.ㅤࣦࣵࣥ(var1, var3) || super.mouseDragged(var1, var3, var5, var6, var8);
    }

    @OnlyIn(Dist.CLIENT)
    public boolean mouseReleased(double var1, double var3, int var5) {
        return this.ㅤ࣬ࣻࣤ.ㅤࣦࣵࣥ() || super.mouseReleased(var1, var3, var5);
    }

    @OnlyIn(Dist.CLIENT)
    public void drawInForeground(GuiGraphics var1, int var2, int var3, float var4) {
        super.drawInForeground(var1, var2, var3, var4);
        this.ㅤ࣬ࣻࣤ.ㅤࣦࣵࣥ(var1, var2, var3);
        List var5;
        if (!(var5 = this.ㅤ࣬ࣻࣤ.ㅤࣦࣵࣥ(var2, var3)).isEmpty() && this.gui != null && this.gui.getModularUIGui() != null) {
            this.gui.getModularUIGui().setHoverTooltip(var5, ItemStack.EMPTY, null, null);
        }
    }

    @OnlyIn(Dist.CLIENT)
    public boolean keyPressed(int var1, int var2, int var3) {
        return MonitorHudEditorClient.ㅤࣦࣵࣥ(this, var1, var3) ? true : super.keyPressed(var1, var2, var3);
    }

    final class ㅤࣩࣸࣻ implements ㅤࣦࣦ࣪.ㅤࣩࣶࣤ {
        private final int ㅤࣺ࣬ࣾ;

        ㅤࣩࣸࣻ(int var2) {
            this.ㅤࣺ࣬ࣾ = var2;
        }

        @Override
        public ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ() {
            HudBoard var1;
            HudBoard.Entry var2;
            return (var2 = (var1 = ㅤ࣯࣮ࣷ.this.ㅤࣦࣵࣥ()) == null ? null : var1.ㅤࣦࣵࣥ(this.ㅤࣺ࣬ࣾ)) == null ? ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ.ㅤࣦࣵࣥ : var2.card().params();
        }

        @Override
        public void ㅤࣦࣵࣥ(UnaryOperator<ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ> var1) {
            Player var2 = ㅤ࣯࣮ࣷ.this.ㅤࣦࣵࣥ;
            if (ㅤ࣯࣮ࣷ.this.ㅤࣦࣵࣥ instanceof ServerPlayer) {
                ServerPlayer var3;
                MonitorHud.ㅤࣦࣵࣥ(var3 = (ServerPlayer)var2, this.ㅤࣺ࣬ࣾ, var1.apply(this.ㅤࣦࣵࣥ()));
            }
        }

        @Override
        public Component ㅤ࣮࣭ࣺ() {
            HudBoard var1;
            HudBoard.Entry var3;
            if ((var3 = (var1 = ㅤ࣯࣮ࣷ.this.ㅤࣦࣵࣥ()) == null ? null : var1.ㅤࣦࣵࣥ(this.ㅤࣺ࣬ࣾ)) != null) {
                Player var2 = ㅤ࣯࣮ࣷ.this.ㅤࣦࣵࣥ;
                if (ㅤ࣯࣮ࣷ.this.ㅤࣦࣵࣥ instanceof ServerPlayer) {
                    ServerPlayer var4 = (ServerPlayer)var2;
                    return MonitorHud.ㅤࣦࣵࣥ(var4, var3.card());
                }
            }

            return Component.empty();
        }

        @Override
        public boolean ㅤ࣯ࣴ࣪() {
            return true;
        }

        @Override
        public Player ㅤࣦࣨࣻ() {
            return ㅤ࣯࣮ࣷ.this.ㅤࣦࣵࣥ;
        }

        @Override
        public void ㅤࣺ࣬ࣾ() {
            HudBoard var1;
            if ((var1 = ㅤ࣯࣮ࣷ.this.ㅤࣦࣵࣥ()) != null) {
                ㅤ࣯࣮ࣷ.this.ㅤࣱࣳࣥ.send(new MonitorHud.ㅤࣺࣾࣴ(var1.ㅤࣹࣳࣷ, this.ㅤࣺ࣬ࣾ));
                ㅤ࣯࣮ࣷ.this.ㅤࣰࣥࣳ.close();
                ㅤ࣯࣮ࣷ.this.ㅤࣲ࣯ࣣ.ㅤ࣯ࣴ࣪ = -1;
            }
        }
    }
}
