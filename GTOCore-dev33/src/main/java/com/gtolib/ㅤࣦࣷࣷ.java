package com.gtolib;

import appeng.api.config.ActionItems;
import appeng.api.stacks.AEItemKey;
import appeng.client.Point;
import appeng.client.gui.style.Blitter;
import appeng.client.gui.widgets.ActionButton;
import appeng.client.gui.widgets.Scrollbar;
import appeng.core.definitions.AEItems;
import appeng.menu.SlotSemantics;
import appeng.menu.slot.FakeSlot;
import appeng.menu.slot.RestrictedInputSlot;
import com.gto.ae.client.gui.slot.FixedRepoSlot;
import com.gto.ae.client.gui.widgets.AESlotWidget;
import com.gtolib.api.ae2.ModifyIcon;
import com.gtolib.api.ae2.ModifyIconButton;
import com.gtolib.api.ae2.gui.BlitterHelper;
import com.gtolib.api.ae2.me2in1.Me2in1Menu;
import com.gtolib.api.ae2.me2in1.Me2in1Screen;
import com.gtolib.api.ae2.me2in1.Wireless;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.renderer.Rect2i;
import net.minecraft.network.chat.Component;

public class ㅤࣦࣷࣷ extends ㅤ࣯ࣵࣷ implements GuiEventListener {
    private static final Blitter ㅤࣹࣦ࣪ = Blitter.texture("guis/pattern_buffer_area.png");
    private static final Blitter ㅤࣲࣶࣥ = Blitter.texture("guis/pattern_buffer_area.png").src(112, 50, 40, 88);
    private static final Blitter ㅤࣩࣴࣻ = ㅤࣹࣦ࣪.copy().src(0, 0, 98, 67);
    private static final Blitter ㅤ࣮ࣽࣨ = ㅤࣹࣦ࣪.copy().src(0, 67, 98, 18);
    private static final Blitter ㅤࣹ࣪ࣵ = ㅤࣹࣦ࣪.copy().src(0, 121, 98, 17);
    public static final int ㅤࣦࣵࣥ = 4;
    public static final int ㅤࣺ࣬ࣾ = 9;
    private static final int ㅤ࣫ࣼࣴ = 40;
    private static final int ㅤࣱࣾࣧ = 58;
    private static final int ㅤࣰࣶࣷ = 22;
    private static final int ㅤࣩ࣭ࣨ = 3;
    private static final int ㅤ࣬ࣾࣨ = 40;
    private static final int ㅤࣲ࣮ࣤ = -18;
    private static final int ㅤࣶࣵࣤ = 13;
    private static final int ㅤࣲࣦࣵ = 23;
    private static final int ㅤࣶࣾࣷ = 2;
    private static final int ㅤ࣬ࣻࣤ = -36;
    private static final int ㅤࣶࣻࣧ = 83;
    private static final int ㅤࣳࣥࣸ = 59;
    private static final int ㅤࣺ࣪ࣼ = -32;
    private static final int ㅤࣶࣹࣳ = 50;
    private static final int ㅤ࣯࣫ࣼ = -22;
    private static final int ㅤࣣࣻ࣬ = 77;
    private static final int ㅤࣩࣨࣴ = -22;
    private static final int ㅤ࣮࣮ࣷ = 101;
    private final ActionButton ㅤࣲࣹ࣬ = new ActionButton(ActionItems.ENCODE, var1x -> this.ㅤ࣮ࣽࣨ().ㅤࣺ࣬ࣾ(Screen.hasShiftDown()));
    private final ModifyIconButton ㅤࣾࣼࣼ;
    private final ActionButton ㅤ࣮ࣩࣳ;
    private final FixedRepoSlot ㅤࣥࣨࣻ;
    private final Scrollbar ㅤ࣯ࣸࣨ;
    private final ModifyIconButton ㅤࣼࣨࣽ;
    private final AESlotWidget ㅤࣣࣸࣴ;
    private final FakeSlot ㅤࣦࣻࣧ;

    public ㅤࣦࣷࣷ(Me2in1Screen<?> var1) {
        super(var1, 240, 136, "bufferPanel");
        var1.ㅤ࣮ࣽࣨ().put("encodeBtn", this.ㅤࣦࣵࣥ(this.ㅤࣲࣹ࣬));
        this.ㅤࣾࣼࣼ = new ModifyIconButton(
            var1x -> this.ㅤ࣮ࣽࣨ().ㅤࣦࣨࣻ(),
            ModifyIcon.DIRECTLY_ENCODE_TO_GRID,
            Component.translatable("gtocore.ae.appeng.me2in1.encode_to.accessor.title"),
            Component.translatable("gtocore.ae.appeng.me2in1.encode_to.accessor")
        );
        this.ㅤࣾࣼࣼ.ㅤࣦࣵࣥ(false);
        var1.ㅤ࣮ࣽࣨ().put("encodeToPatternBtn", this.ㅤࣦࣵࣥ(this.ㅤࣾࣼࣼ));
        this.ㅤ࣮ࣩࣳ = new ActionButton(ActionItems.CLOSE, var1x -> this.ㅤ࣮ࣽࣨ().ㅤ࣯ࣴ࣪());
        var1.ㅤ࣮ࣽࣨ().put("clrPatternBtn", this.ㅤࣦࣵࣥ(this.ㅤ࣮ࣩࣳ));
        ((Me2in1Menu)this.ㅤࣣࣻ࣬().getMenu())
            .addClientSideSlot(
                this.ㅤࣥࣨࣻ = new FixedRepoSlot(this.ㅤ࣮ࣽࣨ().ㅤࣰࣥࣳ(), AEItemKey.of(AEItems.BLANK_PATTERN.asItem()), 0, 0), SlotSemantics.BLANK_PATTERN
            );
        this.ㅤ࣯ࣸࣨ = new Scrollbar(Scrollbar.SMALL);
        this.ㅤ࣯ࣸࣨ.setCaptureMouseWheel(false);
        this.ㅤ࣯ࣸࣨ.setHeight(this.ㅤࣲࣦࣻ * 18 - 2);
        this.ㅤ࣯ࣸࣨ.setRange(0, 9 - this.ㅤࣲࣦࣻ, 1);
        this.ㅤࣼࣨࣽ = new ModifyIconButton(
            var1x -> ((Me2in1Menu)var1.getMenu()).getEncoding().ㅤࣦࣵࣥ(Wireless.Screen.hasShiftDown()),
            ModifyIcon.QUICK_REMOVE,
            Component.translatable("gtocore.ae.appeng.me2in1.quick_remove_pattern"),
            Component.translatable("gtocore.ae.appeng.me2in1.quick_remove_pattern.1")
        );
        this.ㅤࣼࣨࣽ.ㅤࣦࣵࣥ(false);
        var1.ㅤ࣮ࣽࣨ().put("quickRemovePatternBtn", this.ㅤࣦࣵࣥ(this.ㅤࣼࣨࣽ));
        this.ㅤࣦࣻࣧ = ((Me2in1Menu)var1.getMenu()).getEncoding().ㅤࣲ࣮ࣤ();
        this.ㅤࣣࣸࣴ = new AESlotWidget(this.ㅤࣦࣻࣧ, var1);
        var1.getWidgets().add("quickRemoveSlot", this.ㅤࣦࣵࣥ(this.ㅤࣣࣸࣴ));
        this.ㅤࣦࣻࣧ.setEmptyTooltip(() -> List.of(Component.translatable("gtocore.machine.monitor.ae.set_filter")));
        var1.getWidgets().add("bufferPanelWidget", this.ㅤࣦࣵࣥ(this.ㅤ࣯ࣸࣨ));
    }

    @Override
    protected int ㅤࣦࣵࣥ() {
        return 4;
    }

    @Override
    protected int ㅤࣺ࣬ࣾ() {
        return 4;
    }

    @Override
    protected int ㅤ࣮࣭ࣺ() {
        return 4;
    }

    @Override
    protected int ㅤࣦࣨࣻ() {
        return 9;
    }

    @Override
    protected int ㅤ࣯ࣴ࣪() {
        return 1;
    }

    @Override
    protected int ㅤࣱࣳࣥ() {
        return 4;
    }

    private ㅤࣵࣤ࣪ ㅤ࣮ࣽࣨ() {
        return ((Me2in1Menu)this.ㅤࣱࣳࣥ.getMenu()).getEncoding();
    }

    public boolean onMouseWheel(Point var1, double var2) {
        return this.ㅤࣥࣨࣻ() || this.ㅤࣦࣵࣥ(var1) ? false : !Screen.hasShiftDown() && this.ㅤ࣯ࣸࣨ.onMouseWheel(var1, var2);
    }

    @Override
    int ㅤࣥࣼࣷ() {
        return 4;
    }

    @Override
    int ㅤࣹࣳࣷ() {
        return -34;
    }

    public Rect2i getBounds() {
        return this.ㅤࣥࣨࣻ() ? this.ㅤ࣯࣫ࣼ() : new Rect2i(this.ㅤ࣭ࣤࣳ(), this.ㅤࣰࣥࣳ(), this.ㅤ࣬ࣻࣤ(), this.ㅤࣲࣶࣥ());
    }

    @Override
    protected int ㅤࣲ࣯ࣣ() {
        return 134;
    }

    @Override
    protected int ㅤࣲࣦࣻ() {
        return 138;
    }

    @Override
    protected int ㅤ࣭ࣤࣳ() {
        return this.ㅤࣹࣳࣷ + 2 - ㅤࣲࣶࣥ.getSrcWidth();
    }

    @Override
    protected int ㅤࣰࣥࣳ() {
        return this.ㅤࣲ࣯ࣣ + -36;
    }

    @Override
    protected int ㅤ࣭ࣩࣶ() {
        return 2;
    }

    @Override
    protected int ㅤࣹࣦ࣪() {
        return -2;
    }

    @Override
    public void updateBeforeRender() {
        super.updateBeforeRender();
        boolean var1 = this.ㅤࣥࣨࣻ();
        this.ㅤࣲࣹ࣬.setVisibility(!var1);
        this.ㅤࣾࣼࣼ.setVisibility(!var1);
        this.ㅤ࣮ࣩࣳ.setVisibility(!var1);
        this.ㅤࣼࣨࣽ.setVisibility(!var1);
        this.ㅤࣦࣻࣧ.setActive(!var1);
        this.ㅤ࣯ࣸࣨ.setVisible(!var1);
        if (var1) {
            this.ㅤࣱࣳࣥ.setSlotsHidden(SlotSemantics.BLANK_PATTERN, true);
            this.ㅤࣱࣳࣥ.setSlotsHidden(SlotSemantics.ENCODED_PATTERN, true);
            this.ㅤࣦࣵࣥ(this.ㅤࣥࣨࣻ, -9999, -9999);
            RestrictedInputSlot[] var8;
            int var9 = (var8 = this.ㅤ࣮ࣽࣨ().ㅤࣶࣵࣤ()).length;

            for (int var10 = 0; var10 < var9; var10++) {
                RestrictedInputSlot var11;
                (var11 = var8[var10]).setActive(false);
                this.ㅤࣦࣵࣥ(var11, -9999, -9999);
            }

            this.ㅤࣦࣵࣥ(this.ㅤࣦࣻࣧ, -9999, -9999);
        } else {
            this.ㅤࣱࣳࣥ.setSlotsHidden(SlotSemantics.BLANK_PATTERN, false);
            this.ㅤࣱࣳࣥ.setSlotsHidden(SlotSemantics.ENCODED_PATTERN, false);
            this.ㅤࣲࣹ࣬.setPosition(this.ㅤࣹࣳࣷ + this.ㅤࣲࣦࣵ() + 40, this.ㅤࣲ࣯ࣣ + 3 + this.ㅤࣶࣾࣷ());
            this.ㅤࣾࣼࣼ.setPosition(this.ㅤࣹࣳࣷ + this.ㅤࣲࣦࣵ() + 22, this.ㅤࣲ࣯ࣣ + 3 + this.ㅤࣶࣾࣷ());
            this.ㅤ࣮ࣩࣳ.setPosition(this.ㅤࣹࣳࣷ + this.ㅤࣲࣦࣵ() + 58, this.ㅤࣲ࣯ࣣ + 3 + this.ㅤࣶࣾࣷ());
            this.ㅤࣦࣵࣥ(this.ㅤࣥࣨࣻ, this.ㅤࣹࣳࣷ + 40, this.ㅤࣲ࣯ࣣ + -18);
            AtomicInteger var7 = new AtomicInteger(0);
            RestrictedInputSlot[] var2;
            int var3 = (var2 = this.ㅤ࣮ࣽࣨ().ㅤࣶࣵࣤ()).length;

            for (int var4 = 0; var4 < var3; var4++) {
                RestrictedInputSlot var5 = var2[var4];
                int var6 = var7.get() / 4;
                var5.setActive(var6 - this.ㅤ࣯ࣸࣨ.getCurrentScroll() >= 0 && var6 - this.ㅤ࣯ࣸࣨ.getCurrentScroll() < this.ㅤࣲࣦࣻ);
                this.ㅤࣦࣵࣥ(var5, this.ㅤࣹࣳࣷ + var7.getAndIncrement() % 4 * 18 + 13, this.ㅤࣲ࣯ࣣ + 23 + var6 * 18 - this.ㅤ࣯ࣸࣨ.getCurrentScroll() * 18);
            }

            this.ㅤࣼࣨࣽ.setPosition(this.ㅤࣹࣳࣷ + this.ㅤࣲࣦࣵ() + 2 + -22, this.ㅤࣲ࣯ࣣ + 101 + -36 + this.ㅤࣶࣾࣷ() + (this.ㅤࣲࣦࣻ - 4) * 18);
            this.ㅤࣦࣵࣥ(this.ㅤࣦࣻࣧ, this.ㅤࣹࣳࣷ + 2 + -22, this.ㅤࣲ࣯ࣣ + -36 + 77 + (this.ㅤࣲࣦࣻ - 4) * 18);
            this.ㅤ࣯ࣸࣨ.setPosition(new Point(this.ㅤࣹࣳࣷ + 83 + 2, this.ㅤࣲ࣯ࣣ + 59 + -36));
            this.ㅤ࣯ࣸࣨ.setHeight(this.ㅤࣲࣦࣻ * 18 - 2);
            this.ㅤ࣯ࣸࣨ.setRange(0, 9 - this.ㅤࣲࣦࣻ, 1);
        }
    }

    @Override
    public void drawBackgroundLayer(GuiGraphics var1, Rect2i var2, Point var3) {
        super.drawBackgroundLayer(var1, var2, var3);
        if (!this.ㅤࣥࣨࣻ()) {
            BlitterHelper.of(var1)
                .ㅤࣺ࣬ࣾ(
                    ㅤࣩࣴࣻ,
                    ㅤ࣮ࣽࣨ,
                    ㅤࣹ࣪ࣵ,
                    this.ㅤࣲ࣮ࣤ() + ㅤࣲࣶࣥ.getSrcWidth(),
                    this.ㅤࣶࣵࣤ(),
                    ㅤࣩࣴࣻ.getSrcWidth(),
                    ㅤࣩࣴࣻ.getSrcHeight() + (this.ㅤࣲࣦࣻ - 1) * ㅤ࣮ࣽࣨ.getSrcHeight() + ㅤࣹ࣪ࣵ.getSrcHeight()
                );
            BlitterHelper.of(var1).ㅤࣦࣵࣥ(this.ㅤࣲ࣮ࣤ() + ㅤࣲࣶࣥ.getSrcWidth() + 10, this.ㅤࣶࣵࣤ() + 58, 4, this.ㅤࣲࣦࣻ);
            ㅤࣲࣶࣥ.dest(this.ㅤࣹࣳࣷ + this.ㅤࣲࣦࣵ() + -32 + 2, this.ㅤࣲ࣯ࣣ + this.ㅤࣶࣾࣷ() + 50 + -36 + (this.ㅤࣲࣦࣻ - 4) * 18).blit(var1);
        }
    }

    public void setFocused(boolean var1) {
        this.ㅤࣲࣹ࣬.setFocused(var1);
    }

    public boolean isFocused() {
        return this.ㅤࣲࣹ࣬.isFocused();
    }
}
