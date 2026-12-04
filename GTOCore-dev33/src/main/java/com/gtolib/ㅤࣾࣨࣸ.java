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
import com.gregtechceu.gtceu.uipro.elements.InfoIcon;
import com.gregtechceu.gtceu.uipro.elements.ScrollerView;
import com.gregtechceu.gtceu.uipro.styletemplate.UITheme;
import com.gregtechceu.gtceu.uipro.view.ZoomBar;
import com.gregtechceu.gtceu.uipro.window.CardHost;
import com.gregtechceu.gtceu.uipro.window.Popup;
import com.gto.datasynclib.datastream.codec.StreamCodec;
import com.gtolib.monitor.MonitorEditorFactory;
import dev.vfyjxf.taffy.style.TaffyPosition;
import java.util.Iterator;
import java.util.List;
import java.util.function.UnaryOperator;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Unit;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.Nullable;

public final class ㅤࣾࣨࣸ extends UIElement implements ㅤࣲࣳࣾ {
    static final Component ㅤࣦࣵࣥ = Component.translatable("gtocore.monitor.editor.clear_lost");
    static final Component ㅤࣺ࣬ࣾ = Component.translatable("gtocore.monitor.editor.clear_lost.desc");
    private static final int ㅤ࣫ࣼࣴ = 216;
    private static final int ㅤࣱࣾࣧ = 180;
    private static final int ㅤࣰࣶࣷ = 720;
    private static final int ㅤࣩ࣭ࣨ = 432;
    private static final int ㅤ࣬ࣾࣨ = 162;
    private static final int ㅤࣲ࣮ࣤ = 6;
    private static final int ㅤࣶࣵࣤ = 180 + (Mods.isEMILoaded() ? 216 : 0);
    private static final int ㅤࣲࣦࣵ = 54;
    private static final int ㅤࣶࣾࣷ = 7;
    private static final int ㅤ࣬ࣻࣤ = 127;
    static final int ㅤ࣮࣭ࣺ = 1073741824;
    private static final StreamCodec<FriendlyByteBuf, ㅤࣲࣦࣣ.ㅤࣩࣸࣻ.ㅤࣩࣸࣻ> ㅤࣶࣻࣧ = StreamCodec.of(
        (var0, var1) -> {
            var0.writeVarInt(var1.revision());
            var0.writeVarInt(var1.x());
            var0.writeVarInt(var1.y());
            var0.writeVarInt(var1.w());
            var0.writeVarInt(var1.h());
            ㅤࣩࣤ࣪.ㅤࣦࣵࣥ(var0, var1.source());
            var0.writeUtf(var1.channel(), 64);
            var0.writeResourceLocation(var1.kind());
        },
        var0 -> new ㅤࣲࣦࣣ.ㅤࣩࣸࣻ.ㅤࣩࣸࣻ(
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
    private static final StreamCodec<FriendlyByteBuf, ㅤࣲࣦࣣ.ㅤࣩࣸࣻ.ㅤ࣯ࣩࣥ> ㅤࣳࣥࣸ = StreamCodec.of((var0, var1) -> {
        var0.writeVarInt(var1.revision());
        var0.writeVarInt(var1.id());
        var0.writeVarInt(var1.x());
        var0.writeVarInt(var1.y());
        var0.writeVarInt(var1.w());
        var0.writeVarInt(var1.h());
    }, var0 -> new ㅤࣲࣦࣣ.ㅤࣩࣸࣻ.ㅤ࣯ࣩࣥ(var0.readVarInt(), var0.readVarInt(), var0.readVarInt(), var0.readVarInt(), var0.readVarInt(), var0.readVarInt()));
    private static final StreamCodec<FriendlyByteBuf, ㅤࣲࣦࣣ.ㅤࣩࣸࣻ.ㅤࣩࣶࣤ> ㅤࣺ࣪ࣼ = StreamCodec.of((var0, var1) -> {
        var0.writeVarInt(var1.revision());
        var0.writeVarInt(var1.id());
    }, var0 -> new ㅤࣲࣦࣣ.ㅤࣩࣸࣻ.ㅤࣩࣶࣤ(var0.readVarInt(), var0.readVarInt()));
    final MonitorEditorFactory.ㅤ࣯ࣩࣥ ㅤࣦࣨࣻ;
    final Player ㅤ࣯ࣴ࣪;
    final ㅤࣲࣦࣣ ㅤࣱࣳࣥ;
    final SyncValue<ㅤࣩࣤ࣪> ㅤࣥࣼࣷ;
    final SyncValue<Boolean> ㅤࣹࣳࣷ;
    final RPC<ㅤࣲࣦࣣ.ㅤࣩࣸࣻ.ㅤࣩࣸࣻ> ㅤࣲ࣯ࣣ;
    final RPC<ㅤࣲࣦࣣ.ㅤࣩࣸࣻ.ㅤ࣯ࣩࣥ> ㅤࣲࣦࣻ;
    final RPC<ㅤࣲࣦࣣ.ㅤࣩࣸࣻ.ㅤࣩࣶࣤ> ㅤ࣭ࣤࣳ;
    private final RPC<Unit> ㅤࣶࣹࣳ;
    final RPC<Unit> ㅤࣰࣥࣳ;
    final RPC<Unit> ㅤ࣭ࣩࣶ;
    final ㅤࣰࣽࣧ ㅤࣹࣦ࣪;
    final ㅤࣹࣷࣤ ㅤࣲࣶࣥ;
    final ScrollerView ㅤࣩࣴࣻ;
    private final ㅤࣰࣧࣳ ㅤ࣯࣫ࣼ;
    final CardHost ㅤ࣮ࣽࣨ;
    final CardHost ㅤࣹ࣪ࣵ;

    public ㅤࣾࣨࣸ(MonitorEditorFactory.ㅤ࣯ࣩࣥ var1, Player var2) {
        this.ㅤࣦࣨࣻ = var1;
        this.ㅤ࣯ࣴ࣪ = var2;
        this.ㅤࣱࣳࣥ = new ㅤࣲࣦࣣ(var1);
        this.layout(var0 -> var0.row().gapAll(4.0F));
        this.ㅤࣥࣼࣷ = this.addSyncValue(SyncValue.of(this::ㅤࣲࣶࣥ, ㅤࣩࣤ࣪.ㅤ࣮࣭ࣺ, ㅤࣩࣤ࣪.ㅤࣦࣵࣥ));
        this.ㅤࣹࣳࣷ = this.addSyncValue(SyncValue.ofBool(() -> this.ㅤࣱࣳࣥ.ㅤࣦࣵࣥ(var2), false));
        this.ㅤࣲ࣯ࣣ = this.addRPC(ㅤࣶࣻࣧ, this.ㅤࣱࣳࣥ::ㅤࣦࣵࣥ).limit(4);
        this.ㅤࣲࣦࣻ = this.addRPC(ㅤࣳࣥࣸ, this.ㅤࣱࣳࣥ::ㅤࣦࣵࣥ).limit(8);
        this.ㅤ࣭ࣤࣳ = this.addRPC(ㅤࣺ࣪ࣼ, this.ㅤࣱࣳࣥ::ㅤࣦࣵࣥ).limit(4);
        this.ㅤࣰࣥࣳ = this.addRPC(this.ㅤࣱࣳࣥ::ㅤ࣮࣭ࣺ).limit(4);
        this.ㅤࣶࣹࣳ = this.addRPC(this.ㅤࣱࣳࣥ::ㅤࣺ࣬ࣾ).limit(2);
        this.ㅤ࣭ࣩࣶ = this.addRPC(this.ㅤࣱࣳࣥ::ㅤࣦࣨࣻ).limit(4);
        this.ㅤ࣮ࣽࣨ = new CardHost("monitor.card", this::ㅤࣺ࣬ࣾ);
        this.ㅤࣹ࣪ࣵ = new CardHost("monitor.browser", this::ㅤ࣮࣭ࣺ);
        this.ㅤࣹ࣪ࣵ.layout(var0 -> var0.positionType(TaffyPosition.ABSOLUTE).top(4.0F).left(4.0F));
        this.ㅤࣹࣦ࣪ = new ㅤࣰࣽࣧ(this, 216, 180);
        this.ㅤࣹࣦ࣪.setRememberView(false);
        this.ㅤࣹࣦ࣪.setGrid(new CanvasGrid(40.0F, 12.0F, 4, UITheme.CANVAS_GRID_LINE, UITheme.CANVAS_GRID_ACCENT));
        this.ㅤࣹࣦ࣪.fillScreen(ㅤࣶࣵࣤ, 54, 720, 432);
        this.ㅤࣹࣦ࣪.addFloatingCard(this.ㅤ࣮ࣽࣨ);
        Button var5 = ZoomBar.dockButton(ㅤࣱࣸࣷ.ㅤࣺ࣬ࣾ, Component.translatable("gtocore.monitor.editor.undo"), () -> this.ㅤࣰࣥࣳ.send(Unit.INSTANCE))
            .disabled(() -> !this.ㅤࣱࣳࣥ.ㅤࣦࣵࣥ(), Component.translatable("gtocore.monitor.editor.nothing_to_undo"));
        Button var3 = ZoomBar.dockButton(ㅤࣱࣸࣷ.ㅤ࣮࣭ࣺ, Component.translatable("gtocore.monitor.editor.redo"), () -> this.ㅤ࣭ࣩࣶ.send(Unit.INSTANCE))
            .disabled(() -> !this.ㅤࣱࣳࣥ.ㅤࣺ࣬ࣾ(), Component.translatable("gtocore.monitor.editor.nothing_to_redo"));
        Button var4;
        (var4 = ZoomBar.dockButton(ㅤࣱࣸࣷ.ㅤࣦࣨࣻ, ㅤࣦࣵࣥ, () -> this.ㅤࣶࣹࣳ.send(Unit.INSTANCE))
                .disabled(() -> !this.ㅤࣱࣳࣥ.ㅤࣦࣵࣥ(var2), Component.translatable("gtocore.monitor.editor.read_only")))
            .tooltips(new Component[]{ㅤࣦࣵࣥ, ㅤࣺ࣬ࣾ});
        UIElement var6 = ZoomBar.dockRow()
            .addChild(var5)
            .addChild(var3)
            .addChild(var4)
            .disabled(() -> !this.ㅤࣱࣳࣥ.ㅤࣦࣵࣥ(var2), Component.translatable("gtocore.monitor.editor.read_only"));
        InfoIcon var8 = InfoIcon.of(
            Level.NORMAL,
            new Component[]{
                Component.translatable("gtocore.monitor.editor.hint.cell"),
                Component.translatable("gtocore.monitor.editor.hint.area"),
                Component.translatable("gtocore.monitor.editor.hint.card"),
                Component.translatable("gtocore.monitor.editor.hint.move"),
                Component.translatable("gtocore.monitor.editor.hint.delete"),
                Component.translatable("gtocore.monitor.editor.hint.resize"),
                Component.translatable("gtocore.monitor.editor.hint.pan"),
                CanvasView.HELP_ZOOM
            }
        );
        this.ㅤࣹࣦ࣪.addOverlay(new Dock().addGroup(ZoomBar.dock(this.ㅤࣹࣦ࣪)).addGroup(var6).addGroup(var8));
        this.ㅤࣲࣶࣥ = new ㅤࣹࣷࣤ(this, -1);
        ScrollerView var7;
        (var7 = new ScrollerView("monitor.palette", 162, 18)).setBackground(UITheme.TRAY);
        var7.setViewportInset(1);
        var7.setAdaptiveHeight(178);
        this.ㅤࣩࣴࣻ = var7;
        UIElement var9;
        (var9 = UIElement.column(-1).layout(var0 -> var0.paddingAll(2.0F))).addChild(this.ㅤࣲࣶࣥ);
        var7.addScrollViewChild(var9);
        this.addChild(this.ㅤࣹࣦ࣪);
        this.addChild(var7);
        this.addChild(this.ㅤࣹ࣪ࣵ);
        this.ㅤ࣯࣫ࣼ = new ㅤࣰࣧࣳ(this.ㅤࣹࣦ࣪, var7, 216, 180);
    }

    private ㅤࣩࣤ࣪ ㅤࣲࣶࣥ() {
        net.minecraft.world.level.Level var2;
        if ((var2 = this.ㅤ࣯ࣴ࣪.level()) instanceof ServerLevel) {
            ServerLevel var1 = (ServerLevel)var2;
            ㅤ࣯࣮ࣽ var4 = this.ㅤࣦࣨࣻ.ㅤࣺ࣬ࣾ();
            ㅤࣺࣣࣻ var3 = this.ㅤࣦࣨࣻ.ㅤ࣮࣭ࣺ();
            return var4 != null && var3 != null ? ㅤࣩࣵࣸ.ㅤࣦࣵࣥ(var1).ㅤࣦࣵࣥ(this.ㅤࣦࣨࣻ.ㅤࣦࣵࣥ, this.ㅤࣦࣨࣻ.ㅤࣺ࣬ࣾ, var4, var3.ㅤࣱࣳࣥ) : ㅤࣩࣤ࣪.ㅤࣦࣵࣥ;
        } else {
            return ㅤࣩࣤ࣪.ㅤࣦࣵࣥ;
        }
    }

    @Nullable
    public ㅤࣺࣣࣻ ㅤࣦࣵࣥ() {
        return this.ㅤࣦࣨࣻ.ㅤ࣮࣭ࣺ();
    }

    public int ㅤࣺ࣬ࣾ() {
        ㅤ࣯࣮ࣽ var1;
        return (var1 = this.ㅤࣦࣨࣻ.ㅤࣺ࣬ࣾ()) == null ? 0 : var1.ㅤ࣭ࣩࣶ << 2;
    }

    public int ㅤ࣮࣭ࣺ() {
        ㅤ࣯࣮ࣽ var1;
        return (var1 = this.ㅤࣦࣨࣻ.ㅤࣺ࣬ࣾ()) == null ? 0 : var1.ㅤࣹࣦ࣪ << 2;
    }

    public BlockPos ㅤࣦࣨࣻ() {
        return this.ㅤࣦࣨࣻ.ㅤࣦࣵࣥ;
    }

    public Direction ㅤ࣯ࣴ࣪() {
        return this.ㅤࣦࣨࣻ.ㅤࣺ࣬ࣾ;
    }

    @Override
    public boolean ㅤࣱࣳࣥ() {
        return Boolean.TRUE.equals(this.ㅤࣹࣳࣷ.getValue());
    }

    public ㅤࣰࣽࣧ ㅤࣥࣼࣷ() {
        return this.ㅤࣹࣦ࣪;
    }

    public void ㅤࣦࣵࣥ(int var1, int var2, int var3, int var4, boolean var5) {
        this.ㅤ࣮ࣽࣨ.close();
        this.ㅤࣹ࣪ࣵ.open(1073741824 | var1 | var2 << 7 | var3 << 14 | var4 << 21 | (var5 ? 268435456 : 0));
    }

    public void ㅤࣦࣵࣥ(int var1) {
        this.ㅤࣹ࣪ࣵ.close();
        this.ㅤ࣮ࣽࣨ.open(var1);
    }

    public void ㅤࣹࣳࣷ() {
        this.ㅤ࣮ࣽࣨ.close();
        this.ㅤࣹ࣪ࣵ.close();
    }

    public boolean ㅤࣲ࣯ࣣ() {
        return this.ㅤ࣮ࣽࣨ.isOpenOrRequested() || this.ㅤࣹ࣪ࣵ.isOpenOrRequested();
    }

    public void ㅤࣦࣵࣥ(ㅤࣲࣦࣣ.ㅤࣩࣸࣻ.ㅤ࣯ࣩࣥ var1) {
        this.ㅤࣲࣦࣻ.send(var1);
    }

    public void ㅤࣦࣵࣥ(ㅤࣲࣦࣣ.ㅤࣩࣸࣻ.ㅤࣩࣶࣤ var1) {
        this.ㅤ࣭ࣤࣳ.send(var1);
    }

    public void ㅤࣲࣦࣻ() {
        this.ㅤࣰࣥࣳ.send(Unit.INSTANCE);
    }

    public void ㅤ࣭ࣤࣳ() {
        this.ㅤ࣭ࣩࣶ.send(Unit.INSTANCE);
    }

    @Nullable
    public static int[] ㅤࣦࣵࣥ(ㅤࣺࣣࣻ var0, ㅤࣰࣻ࣪ var1, int var2, int var3, int var4, int var5, boolean var6, int var7, int var8) {
        if (var6) {
            var4 = Math.max(var4, var1.minWidth());
            var5 = Math.max(var5, var1.minHeight());
            return var0.ㅤࣦࣵࣥ(var2, var3, var4, var5, -1, var7, var8, var1 == ㅤࣰࣻ࣪.ㅤ࣭ࣤࣳ) ? new int[]{var4, var5} : null;
        }

        int[] var10 = null;
        var5 = 0;

        for (int var14 = var1.defaultWidth(); var14 >= var1.minWidth(); var14--) {
            for (int var9 = var1.defaultHeight(); var9 >= var1.minHeight(); var9--) {
                if (var14 * var9 > var5 && var0.ㅤࣦࣵࣥ(var2, var3, var14, var9, -1, var7, var8, var1 == ㅤࣰࣻ࣪.ㅤ࣭ࣤࣳ)) {
                    var5 = var14 * var9;
                    var10 = new int[]{var14, var9};
                }
            }
        }

        return var10;
    }

    @Nullable
    private Popup ㅤࣺ࣬ࣾ(int var1) {
        ㅤࣺࣣࣻ var2;
        return (var2 = this.ㅤࣦࣨࣻ.ㅤ࣮࣭ࣺ()) != null && var2.ㅤࣦࣵࣥ(var1) != null ? this.ㅤࣦࣨࣻ(var1) : null;
    }

    @Nullable
    private Popup ㅤ࣮࣭ࣺ(int var1) {
        if (this.ㅤࣦࣨࣻ.ㅤ࣮࣭ࣺ() != null && (var1 & 1073741824) != 0) {
            int var6;
            int var2 = (var6 = var1 & -1073741825) & 127;
            int var3 = var6 >> 7 & 127;
            int var4 = var6 >> 14 & 127;
            int var5 = var6 >> 21 & 127;
            boolean var7 = (var6 >> 28 & 1) != 0;
            return var4 > 0 && var5 > 0 && var2 + var4 <= this.ㅤࣺ࣬ࣾ() && var3 + var5 <= this.ㅤ࣮࣭ࣺ() ? this.ㅤࣺ࣬ࣾ(var2, var3, var4, var5, var7) : null;
        } else {
            return null;
        }
    }

    private Popup ㅤࣺ࣬ࣾ(int var1, int var2, int var3, int var4, boolean var5) {
        return ㅤࣻࣴࣷ.ㅤࣦࣵࣥ(
            this,
            ㅤࣻࣴࣷ.ㅤࣦࣵࣥ(this),
            Component.translatable("gtocore.monitor.editor.no_panels"),
            var6 -> this.ㅤࣦࣵࣥ(var6, var1, var2, var3, var4, var5),
            (var6, var7) -> this.ㅤࣦࣵࣥ(var6, var7, var1, var2, var3, var4, var5)
        );
    }

    private boolean ㅤࣦࣵࣥ(ㅤࣰࣻ࣪ var1, int var2, int var3, int var4, int var5, boolean var6) {
        ㅤࣺࣣࣻ var7;
        return (var7 = this.ㅤࣦࣨࣻ.ㅤ࣮࣭ࣺ()) != null && ㅤࣦࣵࣥ(var7, var1, var2, var3, var4, var5, var6, this.ㅤࣺ࣬ࣾ(), this.ㅤ࣮࣭ࣺ()) != null;
    }

    @OnlyIn(Dist.CLIENT)
    private void ㅤࣦࣵࣥ(ㅤࣩࣤ࣪.ㅤ࣯ࣩࣥ var1, ㅤࣰࣻ࣪ var2, int var3, int var4, int var5, int var6, boolean var7) {
        ㅤࣺࣣࣻ var8;
        if ((var8 = this.ㅤࣦࣨࣻ.ㅤ࣮࣭ࣺ()) != null) {
            int[] var9;
            if ((var9 = ㅤࣦࣵࣥ(var8, var2, var3, var4, var5, var6, var7, this.ㅤࣺ࣬ࣾ(), this.ㅤ࣮࣭ࣺ())) != null) {
                this.ㅤࣦࣵࣥ(var1, var3, var4, var9[0], var9[1]);
                this.ㅤࣹ࣪ࣵ.close();
            }
        }
    }

    @OnlyIn(Dist.CLIENT)
    public void ㅤࣦࣵࣥ(ㅤࣩࣤ࣪.ㅤ࣯ࣩࣥ var1, int var2, int var3, int var4, int var5) {
        ㅤࣺࣣࣻ var6;
        if ((var6 = this.ㅤࣦࣨࣻ.ㅤ࣮࣭ࣺ()) != null) {
            this.ㅤࣲ࣯ࣣ.send(new ㅤࣲࣦࣣ.ㅤࣩࣸࣻ.ㅤࣩࣸࣻ(var6.ㅤࣥࣼࣷ, var2, var3, var4, var5, var1.source(), var1.channel(), var1.kind()));
        }
    }

    @Override
    public ㅤࣩࣤ࣪ ㅤࣰࣥࣳ() {
        return (ㅤࣩࣤ࣪)this.ㅤࣥࣼࣷ.getValue();
    }

    @OnlyIn(Dist.CLIENT)
    @Nullable
    @Override
    public ㅤ࣬ࣷࣾ ㅤࣦࣵࣥ(ㅤࣩࣤ࣪.ㅤ࣯ࣩࣥ var1) {
        ㅤࣺࣣࣻ var2;
        if ((var2 = this.ㅤࣦࣵࣥ()) == null) {
            return null;
        }

        Iterator var4 = var2.ㅤ࣭ࣤࣳ.iterator();

        while (var4.hasNext()) {
            ㅤࣺࣣࣻ.ㅤࣩࣸࣻ var3;
            ㅤ࣬ࣷࣾ var5;
            if ((var3 = (ㅤࣺࣣࣻ.ㅤࣩࣸࣻ)var4.next()).kind().equals(var1.kind())
                && var3.channel().equals(var1.channel())
                && var3.source().equals(var1.source())
                && (var5 = ㅤࣦࣹ࣪.ㅤࣦࣵࣥ(this.ㅤࣦࣨࣻ(), this.ㅤ࣯ࣴ࣪(), var3.id())) != null) {
                return var5;
            }
        }

        return null;
    }

    @OnlyIn(Dist.CLIENT)
    @Override
    public void ㅤࣦࣵࣥ(ㅤࣩࣤ࣪.ㅤ࣯ࣩࣥ var1, double var2, double var4) {
        ㅤࣦࣹ࣪.ㅤࣦࣵࣥ(this, var1, var2, var4);
    }

    @OnlyIn(Dist.CLIENT)
    @Nullable
    @Override
    public ㅤࣩࣤ࣪.ㅤ࣯ࣩࣥ ㅤ࣭ࣩࣶ() {
        return ㅤࣦࣹ࣪.ㅤࣦࣵࣥ();
    }

    public ㅤࣹࣷࣤ ㅤࣹࣦ࣪() {
        return this.ㅤࣲࣶࣥ;
    }

    private Popup ㅤࣦࣨࣻ(int var1) {
        ㅤࣺࣣࣻ var2;
        ㅤࣺࣣࣻ.ㅤࣩࣸࣻ var4;
        return Popup.of(() -> (Component)(var0 == null ? Component.empty() : var0.ㅤࣦࣨࣻ()), var3 -> {
            if (var4 != null) {
                ㅤࣦࣦ࣪.ㅤࣦࣵࣥ(var3, var4, new ㅤࣾࣨࣸ.ㅤࣩࣸࣻ(var1));
            }
        });
    }

    @OnlyIn(Dist.CLIENT)
    void ㅤ࣯ࣴ࣪(int var1) {
        ㅤࣺࣣࣻ var2;
        if ((var2 = this.ㅤࣦࣨࣻ.ㅤ࣮࣭ࣺ()) != null) {
            this.ㅤ࣭ࣤࣳ.send(new ㅤࣲࣦࣣ.ㅤࣩࣸࣻ.ㅤࣩࣶࣤ(var2.ㅤࣥࣼࣷ, var1));
            this.ㅤ࣮ࣽࣨ.close();
            this.ㅤࣹࣦ࣪.ㅤࣦࣵࣥ();
        }
    }

    ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ ㅤࣱࣳࣥ(int var1) {
        ㅤࣺࣣࣻ var2;
        ㅤࣺࣣࣻ.ㅤࣩࣸࣻ var3;
        return (var3 = (var2 = this.ㅤࣦࣨࣻ.ㅤ࣮࣭ࣺ()) == null ? null : var2.ㅤࣦࣵࣥ(var1)) == null ? ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ.ㅤࣦࣵࣥ : var3.params();
    }

    void ㅤࣦࣵࣥ(int var1, UnaryOperator<ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ> var2) {
        if (!this.ㅤ࣯ࣴ࣪.level().isClientSide) {
            this.ㅤࣱࣳࣥ.ㅤࣦࣵࣥ(this.ㅤ࣯ࣴ࣪, var1, var2.apply(this.ㅤࣱࣳࣥ(var1)));
        }
    }

    @OnlyIn(Dist.CLIENT)
    public void updateScreen() {
        super.updateScreen();
        this.ㅤ࣯࣫ࣼ.ㅤࣺ࣬ࣾ();
        this.ㅤࣹ࣪ࣵ.setMaxHeight(this.getSizeHeight() - 8);
    }

    @OnlyIn(Dist.CLIENT)
    public boolean mouseClicked(double var1, double var3, int var5) {
        return this.ㅤ࣯࣫ࣼ.ㅤࣦࣵࣥ(var1, var3, var5) || super.mouseClicked(var1, var3, var5);
    }

    @OnlyIn(Dist.CLIENT)
    public boolean mouseDragged(double var1, double var3, int var5, double var6, double var8) {
        return this.ㅤ࣯࣫ࣼ.ㅤࣦࣵࣥ(var1, var3) || super.mouseDragged(var1, var3, var5, var6, var8);
    }

    @OnlyIn(Dist.CLIENT)
    public boolean mouseReleased(double var1, double var3, int var5) {
        return this.ㅤ࣯࣫ࣼ.ㅤࣦࣵࣥ() || super.mouseReleased(var1, var3, var5);
    }

    @OnlyIn(Dist.CLIENT)
    public void drawInForeground(GuiGraphics var1, int var2, int var3, float var4) {
        super.drawInForeground(var1, var2, var3, var4);
        this.ㅤ࣯࣫ࣼ.ㅤࣦࣵࣥ(var1, var2, var3);
        List var5;
        if (!(var5 = this.ㅤ࣯࣫ࣼ.ㅤࣦࣵࣥ(var2, var3)).isEmpty() && this.gui != null && this.gui.getModularUIGui() != null) {
            this.gui.getModularUIGui().setHoverTooltip(var5, ItemStack.EMPTY, null, null);
        }
    }

    @OnlyIn(Dist.CLIENT)
    public boolean keyPressed(int var1, int var2, int var3) {
        return ㅤࣦࣹ࣪.ㅤࣦࣵࣥ(this, var1, var3) ? true : super.keyPressed(var1, var2, var3);
    }

    final class ㅤࣩࣸࣻ implements ㅤࣦࣦ࣪.ㅤࣩࣶࣤ {
        private final int ㅤࣺ࣬ࣾ;

        ㅤࣩࣸࣻ(int var2) {
            this.ㅤࣺ࣬ࣾ = var2;
        }

        @Override
        public ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ() {
            return ㅤࣾࣨࣸ.this.ㅤࣱࣳࣥ(this.ㅤࣺ࣬ࣾ);
        }

        @Override
        public void ㅤࣦࣵࣥ(UnaryOperator<ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ> var1) {
            ㅤࣾࣨࣸ.this.ㅤࣦࣵࣥ(this.ㅤࣺ࣬ࣾ, var1);
        }

        @Override
        public void ㅤࣺ࣬ࣾ() {
            ㅤࣾࣨࣸ.this.ㅤ࣯ࣴ࣪(this.ㅤࣺ࣬ࣾ);
        }

        @Override
        public Component ㅤ࣮࣭ࣺ() {
            ㅤࣺࣣࣻ var1;
            ㅤࣺࣣࣻ.ㅤࣩࣸࣻ var4 = (var1 = ㅤࣾࣨࣸ.this.ㅤࣦࣵࣥ()) == null ? null : var1.ㅤࣦࣵࣥ(this.ㅤࣺ࣬ࣾ);
            ㅤ࣯࣮ࣽ var2 = ㅤࣾࣨࣸ.this.ㅤࣦࣨࣻ.ㅤࣺ࣬ࣾ();
            net.minecraft.world.level.Level var3;
            if (var4 != null && var2 != null && (var3 = ㅤࣾࣨࣸ.this.ㅤ࣯ࣴ࣪.level()) instanceof ServerLevel) {
                ServerLevel var5 = (ServerLevel)var3;
                return ㅤࣲࣦࣾ.ㅤࣦࣵࣥ(var5, ㅤࣾࣨࣸ.this.ㅤࣦࣨࣻ.ㅤࣦࣵࣥ, ㅤࣾࣨࣸ.this.ㅤࣦࣨࣻ.ㅤࣺ࣬ࣾ, var2, var4.source());
            } else {
                return Component.empty();
            }
        }

        @Override
        public Player ㅤࣦࣨࣻ() {
            return ㅤࣾࣨࣸ.this.ㅤ࣯ࣴ࣪;
        }
    }
}
