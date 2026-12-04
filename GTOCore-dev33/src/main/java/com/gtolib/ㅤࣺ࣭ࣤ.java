package com.gtolib;

import com.gregtechceu.gtceu.uipro.Level;
import com.gregtechceu.gtceu.uipro.UIElement;
import com.gregtechceu.gtceu.uipro.elements.Button;
import com.gregtechceu.gtceu.uipro.elements.Form;
import com.gregtechceu.gtceu.uipro.elements.ScrollerView;
import com.gregtechceu.gtceu.uipro.elements.ServerList;
import com.gregtechceu.gtceu.uipro.elements.StatusPanel;
import com.gregtechceu.gtceu.uipro.elements.TextField;
import com.gregtechceu.gtceu.uipro.elements.TextLine;
import com.gregtechceu.gtceu.uipro.styletemplate.UITheme;
import com.gto.datasynclib.datastream.codec.ByteBufCodecs;
import com.gtolib.monitor.MonitorControlFactory;
import com.gtolib.monitor.MonitorPanelType;
import com.lowdragmc.lowdraglib.gui.widget.Widget;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.jetbrains.annotations.Nullable;

public final class ㅤࣺ࣭ࣤ extends UIElement {
    private static final Component ㅤࣦࣵࣥ = Component.translatable("gtocore.monitor.share.label");
    private static final Component ㅤࣺ࣬ࣾ = Component.translatable("gtocore.monitor.share.label.hint");
    private static final Component ㅤ࣮࣭ࣺ = Component.translatable("gtocore.monitor.share.members");
    private static final Component ㅤࣦࣨࣻ = Component.translatable("gtocore.monitor.share.members.hint");
    private static final Component ㅤ࣯ࣴ࣪ = Component.translatable("gtocore.monitor.share.members.empty");
    private static final Component ㅤࣱࣳࣥ = Component.translatable("gtocore.monitor.share.join");
    private static final Component ㅤࣥࣼࣷ = Component.translatable("gtocore.monitor.share.join.hint");
    private static final Component ㅤࣹࣳࣷ = Component.translatable("gtocore.monitor.share.join.exists");
    private static final Component ㅤࣲ࣯ࣣ = Component.translatable("gtocore.monitor.share.join.full", new Object[]{32});
    private static final Component ㅤࣲࣦࣻ = Component.translatable("gtocore.monitor.share.leave");
    private static final Component ㅤ࣭ࣤࣳ = Component.translatable("gtocore.monitor.share.leave.hint");
    private static final Component ㅤࣰࣥࣳ = Component.translatable("gtocore.monitor.share.leave.absent");
    private static final Component ㅤ࣭ࣩࣶ = Component.translatable("gtocore.monitor.share.remove");
    private static final Component ㅤࣹࣦ࣪ = Component.translatable("gtocore.monitor.control.manage_denied");
    private static final int ㅤࣲࣶࣥ = 14;
    private final MonitorControlFactory.ㅤ࣯ࣩࣥ ㅤࣩࣴࣻ;
    private final Object2ObjectOpenHashMap<UUID, Component> ㅤ࣮ࣽࣨ = new Object2ObjectOpenHashMap();
    private long ㅤࣹ࣪ࣵ = -9223372036854775808L;
    @Nullable
    private ㅤ࣯࣮ࣽ ㅤ࣫ࣼࣴ;
    private int ㅤࣱࣾࣧ = -1;
    private Component ㅤࣰࣶࣷ = Component.empty();

    public ㅤࣺ࣭ࣤ(MonitorControlFactory.ㅤ࣯ࣩࣥ var1) {
        this.ㅤࣩࣴࣻ = var1;
        MonitorPanelType var4 = var1.ㅤ࣮࣭ࣺ;
        this.layout(var0 -> var0.column().minWidth(162.0F).gapAll(4.0F));
        StatusPanel var2;
        (var2 = new StatusPanel()).addLine(ㅤ࣮࣭ࣺ, this::ㅤࣱࣳࣥ).bindLevel(() -> this.ㅤ࣯ࣴ࣪().isEmpty() ? Level.WARNING : Level.GOOD).bindDetail(() -> ㅤࣦࣨࣻ);
        this.addChild(var2);
        TextField var5;
        (var5 = TextField.of(104, this::ㅤࣹࣳࣷ, this::ㅤ࣮࣭ࣺ).commitOnSubmit(var0 -> var0.length() <= 32)).getInput().setMaxStringLength(32);
        var5.setPlaceholder(Component.translatable("gtocore.monitor.share.label.placeholder"));
        var5.disabled(() -> !this.ㅤࣦࣨࣻ(), ㅤࣹࣦ࣪);
        this.addChild(Form.controlRow(ㅤࣦࣵࣥ, var5, new Component[]{ㅤࣺ࣬ࣾ}));
        Button var6;
        (var6 = Button.text(-1, ㅤࣱࣳࣥ).layout(var0 -> var0.flex(1.0F)).disabled(this::ㅤ࣮࣭ࣺ, ㅤࣹࣳࣷ).setOnServerClick(this::ㅤࣲ࣯ࣣ)).tooltips(new Component[]{ㅤࣥࣼࣷ});
        UIElement var7 = UIElement.row(14).layout(var0 -> var0.flex(1.0F)).disabled(() -> !this.ㅤ࣮࣭ࣺ() && this.ㅤ࣯ࣴ࣪().size() >= 32, ㅤࣲ࣯ࣣ).addChild(var6);
        Button var3;
        (var3 = Button.text(-1, ㅤࣲࣦࣻ).layout(var0 -> var0.flex(1.0F)).disabled(() -> !this.ㅤ࣮࣭ࣺ(), ㅤࣰࣥࣳ).setOnServerClick(this::ㅤࣲࣦࣻ))
            .tooltips(new Component[]{ㅤ࣭ࣤࣳ});
        this.addChild(UIElement.row(14).layout(var0 -> var0.gapAll(2.0F)).addChildren(new Widget[]{var7, var3}));
        ServerList var8 = ServerList.of(ByteBufCodecs.STRING_UTF8, this::ㅤࣥࣼࣷ, this::ㅤࣦࣵࣥ)
            .version(() -> this.ㅤ࣯ࣴ࣪().hashCode())
            .emptyText(ㅤ࣯ࣴ࣪)
            .rowHeight(14)
            .maxRows(32);
        int var9 = StatusPanel.heightFor(1) + 28 + 12;
        ScrollerView var10;
        (var10 = ScrollerView.page("monitor.control." + var4.id(), 162).reservePageHeight(var9)).setBackground(UITheme.TRAY);
        var10.setViewportInset(1)
            .addScrollViewChild(
                UIElement.column(-1)
                    .layout(var0 -> var0.paddingAll(2.0F).gapAll(2.0F))
                    .addChildren(new Widget[]{Form.section(ㅤ࣮࣭ࣺ).addChild(var8), new ㅤࣦࣸࣼ(var4)})
            );
        this.addChild(var10);
    }

    @Nullable
    private ㅤ࣯࣮ࣽ ㅤࣦࣵࣥ() {
        net.minecraft.world.level.Level var1 = this.ㅤࣩࣴࣻ.ㅤࣦࣨࣻ;
        if (this.ㅤࣩࣴࣻ.ㅤࣦࣨࣻ == null) {
            return null;
        }

        long var2;
        if ((var2 = var1.getGameTime()) != this.ㅤࣹ࣪ࣵ) {
            this.ㅤࣹ࣪ࣵ = var2;
            ㅤ࣯࣮ࣽ var4 = this.ㅤࣩࣴࣻ.ㅤࣦࣵࣥ();
            this.ㅤ࣫ࣼࣴ = var4 != null && var4.ㅤࣦࣨࣻ() ? var4 : null;
        }

        return this.ㅤ࣫ࣼࣴ;
    }

    @Nullable
    private Player ㅤࣺ࣬ࣾ() {
        return this.gui == null ? null : this.gui.entityPlayer;
    }

    private boolean ㅤ࣮࣭ࣺ() {
        Player var1 = this.ㅤࣺ࣬ࣾ();
        ㅤ࣯࣮ࣽ var2 = this.ㅤࣦࣵࣥ();
        return var1 != null && var2 != null && var2.ㅤࣦࣵࣥ(var1.getUUID());
    }

    private boolean ㅤࣦࣨࣻ() {
        Player var1 = this.ㅤࣺ࣬ࣾ();
        ㅤ࣯࣮ࣽ var2 = this.ㅤࣦࣵࣥ();
        return var1 != null && var2 != null && this.ㅤࣩࣴࣻ.ㅤࣦࣨࣻ != null && ㅤࣩࣼࣸ.ㅤࣦࣵࣥ(this.ㅤࣩࣴࣻ.ㅤࣦࣨࣻ, var1, var2.ㅤࣲ࣯ࣣ);
    }

    private List<ㅤ࣯ࣦࣴ.ㅤ࣯ࣩࣥ> ㅤ࣯ࣴ࣪() {
        ㅤ࣯࣮ࣽ var1;
        return (var1 = this.ㅤࣦࣵࣥ()) == null ? Collections.emptyList() : var1.ㅤ࣫ࣼࣴ;
    }

    private Component ㅤࣱࣳࣥ() {
        int var1;
        if ((var1 = this.ㅤ࣯ࣴ࣪().size()) != this.ㅤࣱࣾࣧ) {
            this.ㅤࣱࣾࣧ = var1;
            this.ㅤࣰࣶࣷ = Component.translatable("gtocore.monitor.share.members.count", new Object[]{var1, 32});
        }

        return this.ㅤࣰࣶࣷ;
    }

    private List<String> ㅤࣥࣼࣷ() {
        ArrayList var1 = new ArrayList();

        for (ㅤ࣯ࣦࣴ.ㅤ࣯ࣩࣥ var3 : this.ㅤ࣯ࣴ࣪()) {
            var1.add(var3.id().toString());
        }

        return var1;
    }

    private UIElement ㅤࣦࣵࣥ(String var1) {
        UUID var2 = ㅤࣺ࣬ࣾ(var1);
        UIElement var3 = UIElement.centeredRow(14);
        TextLine var4;
        (var4 = TextLine.of(0, () -> this.ㅤࣦࣵࣥ(var2, var1))).layout(var0 -> var0.flex(1.0F));
        Button var5;
        (var5 = Button.glyph("\u00d7").disabled(() -> !this.ㅤࣦࣵࣥ(var2), ㅤࣹࣦ࣪).setOnServerClick(() -> this.ㅤࣺ࣬ࣾ(var2))).tooltips(new Component[]{ㅤ࣭ࣩࣶ});
        return var3.addChildren(new Widget[]{var4, var5});
    }

    @Nullable
    private static UUID ㅤࣺ࣬ࣾ(String var0) {
        try {
            return UUID.fromString(var0);
        } catch (IllegalArgumentException var1) {
            return null;
        }
    }

    private Component ㅤࣦࣵࣥ(@Nullable UUID var1, String var2) {
        if (var1 == null) {
            return Component.literal(var2);
        }

        Component var3;
        if ((var3 = (Component)this.ㅤ࣮ࣽࣨ.get(var1)) != null) {
            return var3;
        }

        Iterator var6 = this.ㅤ࣯ࣴ࣪().iterator();

        while (var6.hasNext()) {
            ㅤ࣯ࣦࣴ.ㅤ࣯ࣩࣥ var4;
            if ((var4 = (ㅤ࣯ࣦࣴ.ㅤ࣯ࣩࣥ)var6.next()).id().equals(var1)) {
                MutableComponent var5 = Component.literal(var4.name().isEmpty() ? var2 : var4.name());
                this.ㅤ࣮ࣽࣨ.put(var1, var5);
                return var5;
            }
        }

        return Component.literal(var2);
    }

    private boolean ㅤࣦࣵࣥ(@Nullable UUID var1) {
        Player var2 = this.ㅤࣺ࣬ࣾ();
        return var1 != null && var2 != null && (var1.equals(var2.getUUID()) || this.ㅤࣦࣨࣻ());
    }

    private String ㅤࣹࣳࣷ() {
        ㅤ࣯࣮ࣽ var1;
        return (var1 = this.ㅤࣦࣵࣥ()) == null ? "" : var1.ㅤࣹ࣪ࣵ;
    }

    private void ㅤ࣮࣭ࣺ(String var1) {
        ㅤ࣯࣮ࣽ var2;
        if ((var2 = this.ㅤࣦࣵࣥ()) != null && this.ㅤࣦࣨࣻ() && var1.length() <= 32 && !var1.equals(var2.ㅤࣹ࣪ࣵ)) {
            var2.ㅤࣹ࣪ࣵ = var1;
            this.ㅤࣦࣵࣥ(var2);
        }
    }

    private void ㅤࣲ࣯ࣣ() {
        ㅤ࣯࣮ࣽ var1 = this.ㅤࣦࣵࣥ();
        Player var2 = this.ㅤࣺ࣬ࣾ();
        if (var1 != null && var2 != null && !this.ㅤ࣮࣭ࣺ() && var1.ㅤ࣫ࣼࣴ.size() < 32) {
            var1.ㅤ࣫ࣼࣴ.add(ㅤ࣯ࣦࣴ.ㅤ࣯ࣩࣥ.ㅤࣦࣵࣥ(var2));
            this.ㅤࣦࣵࣥ(var1);
        }
    }

    private void ㅤࣲࣦࣻ() {
        ㅤ࣯࣮ࣽ var1 = this.ㅤࣦࣵࣥ();
        Player var2 = this.ㅤࣺ࣬ࣾ();
        if (var1 != null && var2 != null && var1.ㅤ࣫ࣼࣴ.removeIf(var1x -> var1x.id().equals(var2.getUUID()))) {
            this.ㅤࣦࣵࣥ(var1);
        }
    }

    private void ㅤࣺ࣬ࣾ(@Nullable UUID var1) {
        ㅤ࣯࣮ࣽ var2;
        if ((var2 = this.ㅤࣦࣵࣥ()) != null && this.ㅤࣦࣵࣥ(var1) && var2.ㅤ࣫ࣼࣴ.removeIf(var1x -> var1x.id().equals(var1))) {
            this.ㅤࣦࣵࣥ(var2);
        }
    }

    private void ㅤࣦࣵࣥ(ㅤ࣯࣮ࣽ var1) {
        net.minecraft.world.level.Level var3 = this.ㅤࣩࣴࣻ.ㅤࣦࣨࣻ;
        ServerLevel var2;
        BlockEntity var4;
        if (this.ㅤࣩࣴࣻ.ㅤࣦࣨࣻ instanceof ServerLevel && (var4 = (var2 = (ServerLevel)var3).getBlockEntity(this.ㅤࣩࣴࣻ.ㅤࣦࣵࣥ)) instanceof ㅤ࣭ࣧ࣫) {
            ㅤ࣭ࣧ࣫ var5 = (ㅤ࣭ࣧ࣫)var4;
            var5.setChanged();
            ㅤ࣯ࣦࣴ.ㅤࣦࣵࣥ(var2.getServer()).ㅤࣦࣵࣥ(var2, this.ㅤࣩࣴࣻ.ㅤࣦࣵࣥ, this.ㅤࣩࣴࣻ.ㅤࣺ࣬ࣾ, var1);
        }
    }
}
