package com.gtolib;

import com.gregtechceu.gtceu.uipro.UIElement;
import com.gregtechceu.gtceu.uipro.elements.Button;
import com.gregtechceu.gtceu.uipro.elements.ScrollerView;
import com.gregtechceu.gtceu.uipro.elements.StatusPanel;
import com.gregtechceu.gtceu.uipro.styletemplate.UITheme;
import com.gtolib.monitor.MonitorControlFactory;
import com.gtolib.monitor.MonitorPanelType;
import com.lowdragmc.lowdraglib.gui.widget.Widget;
import java.util.UUID;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.jetbrains.annotations.Nullable;

public final class ㅤࣱࣷࣵ extends UIElement {
    private static final Component ㅤࣦࣵࣥ = Component.translatable("gtocore.monitor.download.bound");
    private static final Component ㅤࣺ࣬ࣾ = Component.translatable("gtocore.monitor.download.bound.hint");
    private static final Component ㅤ࣮࣭ࣺ = Component.translatable("gtocore.monitor.download.bound.none");
    private static final Component ㅤࣦࣨࣻ = Component.translatable("gtocore.monitor.download.implant");
    private static final Component ㅤ࣯ࣴ࣪ = Component.translatable("gtocore.monitor.download.implant.hint");
    private static final Component ㅤࣱࣳࣥ = Component.translatable("gtocore.monitor.download.implant.yes");
    private static final Component ㅤࣥࣼࣷ = Component.translatable("gtocore.monitor.download.implant.no");
    private static final Component ㅤࣹࣳࣷ = Component.translatable("gtocore.monitor.download.implant.offline");
    private static final Component ㅤࣲ࣯ࣣ = Component.translatable("gtocore.monitor.download.bind");
    private static final Component ㅤࣲࣦࣻ = Component.translatable("gtocore.monitor.download.bind.hint");
    private static final Component ㅤ࣭ࣤࣳ = Component.translatable("gtocore.monitor.download.bind.self");
    private static final Component ㅤࣰࣥࣳ = Component.translatable("gtocore.monitor.download.bind.other");
    private static final Component ㅤ࣭ࣩࣶ = Component.translatable("gtocore.monitor.download.unbind");
    private static final Component ㅤࣹࣦ࣪ = Component.translatable("gtocore.monitor.download.unbind.hint");
    private static final Component ㅤࣲࣶࣥ = Component.translatable("gtocore.monitor.download.unbind.none");
    private static final Component ㅤࣩࣴࣻ = Component.translatable("gtocore.monitor.control.manage_denied");
    private final MonitorControlFactory.ㅤ࣯ࣩࣥ ㅤ࣮ࣽࣨ;
    private long ㅤࣹ࣪ࣵ = -9223372036854775808L;
    @Nullable
    private ㅤ࣯࣮ࣽ ㅤ࣫ࣼࣴ;
    @Nullable
    private ServerPlayer ㅤࣱࣾࣧ;
    @Nullable
    private UUID ㅤࣰࣶࣷ;
    private boolean ㅤࣩ࣭ࣨ;
    private Component ㅤ࣬ࣾࣨ = ㅤ࣮࣭ࣺ;

    public ㅤࣱࣷࣵ(MonitorControlFactory.ㅤ࣯ࣩࣥ var1) {
        this.ㅤ࣮ࣽࣨ = var1;
        MonitorPanelType var4 = var1.ㅤ࣮࣭ࣺ;
        this.layout(var0 -> var0.column().minWidth(162.0F).gapAll(4.0F));
        StatusPanel var2;
        (var2 = new StatusPanel()).addLine(ㅤࣦࣵࣥ, this::ㅤࣹࣳࣷ).bindLevel(this::ㅤࣲ࣯ࣣ).bindDetail(() -> ㅤࣺ࣬ࣾ);
        var2.addLine(ㅤࣦࣨࣻ, this::ㅤࣲࣦࣻ).bindLevel(this::ㅤ࣭ࣤࣳ).bindDetail(() -> ㅤ࣯ࣴ࣪);
        this.addChild(var2);
        Button var5;
        (var5 = Button.text(-1, ㅤࣲ࣯ࣣ).layout(var0 -> var0.flex(1.0F)).disabled(this::ㅤࣱࣳࣥ, ㅤ࣭ࣤࣳ).setOnServerClick(this::ㅤࣰࣥࣳ)).tooltips(new Component[]{ㅤࣲࣦࣻ});
        UIElement var6 = UIElement.row(14).layout(var0 -> var0.flex(1.0F)).disabled(() -> this.ㅤ࣮࣭ࣺ() != null && !this.ㅤࣱࣳࣥ(), ㅤࣰࣥࣳ).addChild(var5);
        Button var3;
        (var3 = Button.text(-1, ㅤ࣭ࣩࣶ).layout(var0 -> var0.flex(1.0F)).disabled(() -> this.ㅤ࣮࣭ࣺ() == null, ㅤࣲࣶࣥ).setOnServerClick(this::ㅤ࣭ࣩࣶ))
            .tooltips(new Component[]{ㅤࣹࣦ࣪});
        UIElement var9 = UIElement.row(14).layout(var0 -> var0.flex(1.0F)).disabled(() -> this.ㅤ࣮࣭ࣺ() != null && !this.ㅤࣥࣼࣷ(), ㅤࣩࣴࣻ).addChild(var3);
        this.addChild(UIElement.row(14).layout(var0 -> var0.gapAll(2.0F)).addChildren(new Widget[]{var6, var9}));
        int var7 = StatusPanel.heightFor(2) + 14 + 8;
        ScrollerView var8;
        (var8 = ScrollerView.page("monitor.control." + var4.id(), 162).reservePageHeight(var7)).setBackground(UITheme.TRAY);
        var8.setViewportInset(1).addScrollViewChild(UIElement.column(-1).layout(var0 -> var0.paddingAll(2.0F).gapAll(2.0F)).addChild(new ㅤࣦࣸࣼ(var4)));
        this.addChild(var8);
    }

    private void ㅤࣦࣵࣥ() {
        Level var1 = this.ㅤ࣮ࣽࣨ.ㅤࣦࣨࣻ;
        if (this.ㅤ࣮ࣽࣨ.ㅤࣦࣨࣻ != null) {
            long var2;
            if ((var2 = var1.getGameTime()) != this.ㅤࣹ࣪ࣵ) {
                this.ㅤࣹ࣪ࣵ = var2;
                ㅤ࣯࣮ࣽ var5 = this.ㅤ࣮ࣽࣨ.ㅤࣦࣵࣥ();
                this.ㅤ࣫ࣼࣴ = var5 != null && var5.ㅤ࣯ࣴ࣪() ? var5 : null;
                ㅤ࣯ࣦࣴ.ㅤ࣯ࣩࣥ var6 = this.ㅤ࣫ࣼࣴ == null ? null : this.ㅤ࣫ࣼࣴ.ㅤࣱࣳࣥ();
                this.ㅤࣱࣾࣧ = var6 != null && var1 instanceof ServerLevel var4 ? var4.getServer().getPlayerList().getPlayer(var6.id()) : null;
            }
        }
    }

    @Nullable
    private ㅤ࣯࣮ࣽ ㅤࣺ࣬ࣾ() {
        this.ㅤࣦࣵࣥ();
        return this.ㅤ࣫ࣼࣴ;
    }

    @Nullable
    private ㅤ࣯ࣦࣴ.ㅤ࣯ࣩࣥ ㅤ࣮࣭ࣺ() {
        ㅤ࣯࣮ࣽ var1;
        return (var1 = this.ㅤࣺ࣬ࣾ()) == null ? null : var1.ㅤࣱࣳࣥ();
    }

    @Nullable
    private ServerPlayer ㅤࣦࣨࣻ() {
        this.ㅤࣦࣵࣥ();
        return this.ㅤࣱࣾࣧ;
    }

    @Nullable
    private Player ㅤ࣯ࣴ࣪() {
        return this.gui == null ? null : this.gui.entityPlayer;
    }

    private boolean ㅤࣱࣳࣥ() {
        ㅤ࣯ࣦࣴ.ㅤ࣯ࣩࣥ var1 = this.ㅤ࣮࣭ࣺ();
        Player var2 = this.ㅤ࣯ࣴ࣪();
        return var1 != null && var2 != null && var1.id().equals(var2.getUUID());
    }

    private boolean ㅤࣥࣼࣷ() {
        ㅤ࣯࣮ࣽ var1 = this.ㅤࣺ࣬ࣾ();
        Player var2 = this.ㅤ࣯ࣴ࣪();
        return var1 != null && var2 != null && this.ㅤ࣮ࣽࣨ.ㅤࣦࣨࣻ != null && (this.ㅤࣱࣳࣥ() || ㅤࣩࣼࣸ.ㅤࣦࣵࣥ(this.ㅤ࣮ࣽࣨ.ㅤࣦࣨࣻ, var2, var1.ㅤࣲ࣯ࣣ));
    }

    private Component ㅤࣹࣳࣷ() {
        ㅤ࣯ࣦࣴ.ㅤ࣯ࣩࣥ var1;
        if ((var1 = this.ㅤ࣮࣭ࣺ()) == null) {
            return ㅤ࣮࣭ࣺ;
        }

        boolean var2 = this.ㅤࣦࣨࣻ() != null;
        if (!var1.id().equals(this.ㅤࣰࣶࣷ) || var2 != this.ㅤࣩ࣭ࣨ) {
            this.ㅤࣰࣶࣷ = var1.id();
            this.ㅤࣩ࣭ࣨ = var2;
            this.ㅤ࣬ࣾࣨ = Component.translatable(
                var2 ? "gtocore.monitor.download.bound.online" : "gtocore.monitor.download.bound.offline", new Object[]{var1.name()}
            );
        }

        return this.ㅤ࣬ࣾࣨ;
    }

    private com.gregtechceu.gtceu.uipro.Level ㅤࣲ࣯ࣣ() {
        if (this.ㅤ࣮࣭ࣺ() == null) {
            return com.gregtechceu.gtceu.uipro.Level.WARNING;
        } else {
            return this.ㅤࣦࣨࣻ() == null ? com.gregtechceu.gtceu.uipro.Level.NORMAL : com.gregtechceu.gtceu.uipro.Level.GOOD;
        }
    }

    private Component ㅤࣲࣦࣻ() {
        if (this.ㅤ࣮࣭ࣺ() == null) {
            return ㅤ࣮࣭ࣺ;
        } else {
            ServerPlayer var1;
            if ((var1 = this.ㅤࣦࣨࣻ()) == null) {
                return ㅤࣹࣳࣷ;
            } else {
                return ㅤ࣭ࣦࣼ.ㅤࣥࣼࣷ().ㅤࣦࣵࣥ(var1) ? ㅤࣱࣳࣥ : ㅤࣥࣼࣷ;
            }
        }
    }

    private com.gregtechceu.gtceu.uipro.Level ㅤ࣭ࣤࣳ() {
        ServerPlayer var1;
        if ((var1 = this.ㅤࣦࣨࣻ()) == null) {
            return com.gregtechceu.gtceu.uipro.Level.NORMAL;
        } else {
            return ㅤ࣭ࣦࣼ.ㅤࣥࣼࣷ().ㅤࣦࣵࣥ(var1) ? com.gregtechceu.gtceu.uipro.Level.GOOD : com.gregtechceu.gtceu.uipro.Level.ERROR;
        }
    }

    private void ㅤࣰࣥࣳ() {
        ㅤ࣯࣮ࣽ var1 = this.ㅤࣺ࣬ࣾ();
        Player var2 = this.ㅤ࣯ࣴ࣪();
        if (var1 != null && var2 != null && var1.ㅤࣱࣳࣥ() == null) {
            var1.ㅤ࣫ࣼࣴ.clear();
            var1.ㅤ࣫ࣼࣴ.add(ㅤ࣯ࣦࣴ.ㅤ࣯ࣩࣥ.ㅤࣦࣵࣥ(var2));
            this.ㅤࣹࣦ࣪();
        }
    }

    private void ㅤ࣭ࣩࣶ() {
        ㅤ࣯࣮ࣽ var1;
        if ((var1 = this.ㅤࣺ࣬ࣾ()) != null && !var1.ㅤ࣫ࣼࣴ.isEmpty() && this.ㅤࣥࣼࣷ()) {
            var1.ㅤ࣫ࣼࣴ.clear();
            this.ㅤࣹࣦ࣪();
        }
    }

    private void ㅤࣹࣦ࣪() {
        this.ㅤࣹ࣪ࣵ = -9223372036854775808L;
        Level var2 = this.ㅤ࣮ࣽࣨ.ㅤࣦࣨࣻ;
        ServerLevel var1;
        BlockEntity var3;
        if (this.ㅤ࣮ࣽࣨ.ㅤࣦࣨࣻ instanceof ServerLevel && (var3 = (var1 = (ServerLevel)var2).getBlockEntity(this.ㅤ࣮ࣽࣨ.ㅤࣦࣵࣥ)) instanceof ㅤ࣭ࣧ࣫) {
            ㅤ࣭ࣧ࣫ var4 = (ㅤ࣭ࣧ࣫)var3;
            var4.setChanged();
            ㅤࣩࣵࣸ.ㅤࣦࣵࣥ(var1).ㅤࣦࣨࣻ();
        }
    }
}
