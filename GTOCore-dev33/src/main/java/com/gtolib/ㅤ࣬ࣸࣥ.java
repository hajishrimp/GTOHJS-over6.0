package com.gtolib;

import com.gregtechceu.gtceu.uipro.Level;
import com.gregtechceu.gtceu.uipro.UIElement;
import com.gregtechceu.gtceu.uipro.elements.ScrollerView;
import com.gregtechceu.gtceu.uipro.elements.StatusPanel;
import com.gregtechceu.gtceu.uipro.styletemplate.UITheme;
import com.gtolib.monitor.MonitorControlFactory;
import com.gtolib.monitor.MonitorPanelType;
import com.suried.gtoutils.schedule.OwnedScope;
import com.suried.gtoutils.schedule.Schedulers;
import com.suried.gtoutils.schedule.Scope;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.util.Arrays;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import org.jetbrains.annotations.Nullable;

public final class ㅤ࣬ࣸࣥ extends UIElement {
    private static final Component ㅤࣦࣵࣥ = Component.translatable("gtocore.monitor.control.facing");
    private static final Component ㅤࣺ࣬ࣾ = Component.translatable("gtocore.monitor.control.facing.ok");
    private static final Component ㅤ࣮࣭ࣺ = Component.translatable("gtocore.monitor.control.screens");
    private static final Component ㅤࣦࣨࣻ = Component.translatable("gtocore.monitor.control.screens.none");
    private static final Component ㅤ࣯ࣴ࣪ = Component.translatable("gtocore.monitor.tip.data.link");
    private static final Component ㅤࣱࣳࣥ = Component.literal("\u2014");
    private static final int ㅤࣥࣼࣷ = 10;
    private static final int ㅤࣹࣳࣷ = 40;
    private final MonitorControlFactory.ㅤ࣯ࣩࣥ ㅤࣲ࣯ࣣ;
    private final ㅤࣰࣤࣻ.ㅤࣩࣸࣻ[] ㅤࣲࣦࣻ;
    private final ㅤ࣬ࣸࣥ.ㅤࣩࣸࣻ<?>[] ㅤ࣭ࣤࣳ;
    @Nullable
    private OwnedScope ㅤࣰࣥࣳ;
    private final Component[] ㅤ࣭ࣩࣶ;
    private Component ㅤࣹࣦ࣪ = ㅤࣱࣳࣥ;
    private ItemStack ㅤࣲࣶࣥ = ItemStack.EMPTY;
    @Nullable
    private Block ㅤࣩࣴࣻ;
    private boolean ㅤ࣮ࣽࣨ;
    private int ㅤࣹ࣪ࣵ;
    private long ㅤ࣫ࣼࣴ = -9223372036854775808L;
    private long ㅤࣱࣾࣧ = -9223372036854775808L;

    public ㅤ࣬ࣸࣥ(MonitorControlFactory.ㅤ࣯ࣩࣥ var1) {
        this.ㅤࣲ࣯ࣣ = var1;
        MonitorPanelType var6 = var1.ㅤ࣮࣭ࣺ;
        ObjectArrayList var2 = new ObjectArrayList();

        for (String var4 : var6.statusChannels()) {
            ㅤࣰࣤࣻ.ㅤࣩࣸࣻ var5;
            if ((var5 = var6.source().ㅤࣦࣵࣥ(var4)) != null) {
                var2.add(var5);
            }
        }

        this.ㅤࣲࣦࣻ = (ㅤࣰࣤࣻ.ㅤࣩࣸࣻ[])var2.toArray(ㅤࣰࣤࣻ.ㅤࣩࣸࣻ[]::new);
        this.ㅤ࣭ࣤࣳ = new ㅤ࣬ࣸࣥ.ㅤࣩࣸࣻ[this.ㅤࣲࣦࣻ.length];
        this.ㅤ࣭ࣩࣶ = new Component[this.ㅤࣲࣦࣻ.length];
        Arrays.fill(this.ㅤ࣭ࣩࣶ, ㅤࣱࣳࣥ);
        this.layout(var0 -> var0.column().minWidth(162.0F).gapAll(4.0F));
        this.listenUIClose();
        StatusPanel var7;
        (var7 = new StatusPanel())
            .addLine(ㅤࣦࣵࣥ, () -> this.ㅤࣹࣦ࣪)
            .bindIcon(() -> this.ㅤࣲࣶࣥ)
            .bindLevel(() -> this.ㅤ࣮ࣽࣨ ? Level.GOOD : Level.WARNING)
            .bindDetail(() -> this.ㅤ࣮ࣽࣨ ? ㅤࣺ࣬ࣾ : var6.requirement());
        var7.addLine(ㅤ࣮࣭ࣺ, () -> (Component)(this.ㅤࣹ࣪ࣵ == 0 ? ㅤࣦࣨࣻ : Component.translatable("gtocore.monitor.control.screens.count", new Object[]{this.ㅤࣹ࣪ࣵ})))
            .bindLevel(() -> this.ㅤࣹ࣪ࣵ == 0 ? Level.WARNING : Level.GOOD)
            .bindDetail(() -> ㅤ࣯ࣴ࣪);

        for (int var8 = 0; var8 < this.ㅤࣲࣦࣻ.length; var8++) {
            int var10 = var8;
            var7.addLine(this.ㅤࣲࣦࣻ[var8].ㅤࣦࣵࣥ(), () -> this.ㅤ࣭ࣩࣶ[var10]);
        }

        this.addChild(var7);
        int var9 = StatusPanel.heightFor(2 + this.ㅤࣲࣦࣻ.length) + 18 - 11 + 4;
        ScrollerView var11;
        (var11 = ScrollerView.page("monitor.control." + var6.id(), 162).reservePageHeight(var9)).setBackground(UITheme.TRAY);
        var11.setViewportInset(1).addScrollViewChild(UIElement.column(-1).layout(var0 -> var0.paddingAll(2.0F)).addChild(new ㅤࣦࣸࣼ(var6)));
        this.addChild(var11);
    }

    public void detectAndSendChanges() {
        this.ㅤࣦࣵࣥ();
        super.detectAndSendChanges();
    }

    private void ㅤࣦࣵࣥ() {
        net.minecraft.world.level.Level var2 = this.ㅤࣲ࣯ࣣ.ㅤࣦࣨࣻ;
        if (this.ㅤࣲ࣯ࣣ.ㅤࣦࣨࣻ instanceof ServerLevel) {
            ServerLevel var1 = (ServerLevel)var2;
            long var7 = var1.getGameTime();
            if (this.ㅤ࣫ࣼࣴ == -9223372036854775808L || var7 - this.ㅤ࣫ࣼࣴ >= 10L) {
                this.ㅤ࣫ࣼࣴ = var7;
                ㅤ࣯࣮ࣽ var4;
                if ((var4 = this.ㅤࣲ࣯ࣣ.ㅤࣦࣵࣥ()) != null) {
                    BlockPos var5 = this.ㅤࣲ࣯ࣣ.ㅤࣦࣵࣥ.relative(this.ㅤࣲ࣯ࣣ.ㅤࣺ࣬ࣾ);
                    if (var1.isLoaded(var5)) {
                        Block var6;
                        if ((var6 = var1.getBlockState(var5).getBlock()) != this.ㅤࣩࣴࣻ) {
                            this.ㅤࣩࣴࣻ = var6;
                            this.ㅤࣹࣦ࣪ = var6.getName();
                            this.ㅤࣲࣶࣥ = new ItemStack(var6);
                        }

                        this.ㅤ࣮ࣽࣨ = this.ㅤࣲ࣯ࣣ.ㅤ࣮࣭ࣺ.source().ㅤࣦࣵࣥ(var1, var5, this.ㅤࣲ࣯ࣣ.ㅤࣺ࣬ࣾ.getOpposite());
                    }

                    ㅤࣰࣤࣻ.ㅤ࣯ࣩࣥ var9 = new ㅤࣰࣤࣻ.ㅤ࣯ࣩࣥ(var1, var4.ㅤࣲ࣯ࣣ, this.ㅤࣲ࣯ࣣ.ㅤࣦࣵࣥ, this.ㅤࣲ࣯ࣣ.ㅤࣺ࣬ࣾ);
                    if (this.ㅤࣰࣥࣳ == null) {
                        this.ㅤࣰࣥࣳ = OwnedScope.root("monitor control page", Schedulers.of(var1));
                    }

                    for (int var8 = 0; var8 < this.ㅤࣲࣦࣻ.length; var8++) {
                        if (this.ㅤ࣭ࣤࣳ[var8] == null) {
                            this.ㅤ࣭ࣤࣳ[var8] = ㅤ࣬ࣸࣥ.ㅤࣩࣸࣻ.ㅤࣦࣵࣥ(this.ㅤࣰࣥࣳ, this.ㅤࣲ࣯ࣣ.ㅤ࣮࣭ࣺ.source(), var9, this.ㅤࣲࣦࣻ[var8]);
                        }

                        this.ㅤ࣭ࣩࣶ[var8] = ㅤࣦࣵࣥ(this.ㅤ࣭ࣤࣳ[var8].ㅤࣦࣵࣥ(var9));
                    }

                    if (this.ㅤࣱࣾࣧ == -9223372036854775808L || var7 - this.ㅤࣱࣾࣧ >= 40L) {
                        this.ㅤࣱࣾࣧ = var7;
                        this.ㅤࣹ࣪ࣵ = ㅤࣹࣨࣸ.ㅤࣦࣵࣥ(var1, this.ㅤࣲ࣯ࣣ.ㅤࣦࣵࣥ);
                    }
                }
            }
        }
    }

    private static Component ㅤࣦࣵࣥ(@Nullable ㅤ࣬ࣷࣾ var0) {
        switch (var0) {
            case ㅤ࣬ࣷࣾ.ㅤ࣮ࣤ࣪ var6:
                ㅤ࣬ࣷࣾ.ㅤ࣮ࣤ࣪ var5;
                return (var5 = (ㅤ࣬ࣷࣾ.ㅤ࣮ࣤ࣪)var0).text();
            case ㅤ࣬ࣷࣾ.ㅤࣩࣻࣤ var7:
                ㅤ࣬ࣷࣾ.ㅤࣩࣻࣤ var4;
                return (var4 = (ㅤ࣬ࣷࣾ.ㅤࣩࣻࣤ)var0).label();
            case ㅤ࣬ࣷࣾ.ㅤࣩࣧࣷ var8:
                ㅤ࣬ࣷࣾ.ㅤࣩࣧࣷ var3;
                return (var3 = (ㅤ࣬ࣷࣾ.ㅤࣩࣧࣷ)var0).label();
            case ㅤ࣬ࣷࣾ.ㅤࣩࣶࣤ var9:
                ㅤ࣬ࣷࣾ.ㅤࣩࣶࣤ var2;
                return Component.literal((var2 = (ㅤ࣬ࣷࣾ.ㅤࣩࣶࣤ)var0).value() + " / " + var2.max());
            case null:
            default:
                return ㅤࣱࣳࣥ;
        }
    }

    protected void onUIClosed() {
        if (this.ㅤࣰࣥࣳ != null) {
            this.ㅤࣰࣥࣳ.dispose();
        }

        this.ㅤࣰࣥࣳ = null;
        Arrays.fill(this.ㅤ࣭ࣤࣳ, null);
    }

    record ㅤࣩࣸࣻ<S extends ㅤࣰࣤࣻ.ㅤࣩࣶࣤ>(ㅤࣰࣤࣻ<S> source, ㅤࣰࣤࣻ.ㅤࣩࣸࣻ channel, S state) {
        static <S extends ㅤࣰࣤࣻ.ㅤࣩࣶࣤ> ㅤ࣬ࣸࣥ.ㅤࣩࣸࣻ<S> ㅤࣦࣵࣥ(Scope var0, ㅤࣰࣤࣻ<S> var1, ㅤࣰࣤࣻ.ㅤ࣯ࣩࣥ var2, ㅤࣰࣤࣻ.ㅤࣩࣸࣻ var3) {
            return new ㅤ࣬ࣸࣥ.ㅤࣩࣸࣻ<>(var1, var3, (S)var1.ㅤࣦࣵࣥ(var0, var2, var3, ㅤࣷࣷࣧ.ㅤࣦࣵࣥ));
        }

        @Nullable
        ㅤ࣬ࣷࣾ ㅤࣦࣵࣥ(ㅤࣰࣤࣻ.ㅤ࣯ࣩࣥ var1) {
            return this.source.ㅤࣦࣵࣥ(var1, this.channel, ㅤࣷࣷࣧ.ㅤࣦࣵࣥ, this.state);
        }
    }
}
