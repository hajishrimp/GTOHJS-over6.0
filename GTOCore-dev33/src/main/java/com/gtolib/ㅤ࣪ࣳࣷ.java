package com.gtolib;

import appeng.client.Point;
import appeng.client.gui.AEBaseScreen;
import appeng.client.gui.Tooltip;
import appeng.client.gui.me.common.Repo;
import appeng.client.gui.me.common.RepoSlot;
import appeng.client.gui.style.Blitter;
import appeng.client.gui.style.ScreenStyle;
import appeng.client.gui.style.StyleManager;
import appeng.client.gui.widgets.AETextField;
import appeng.client.gui.widgets.Scrollbar;
import appeng.client.gui.widgets.UpgradesPanel;
import appeng.client.gui.widgets.VerticalButtonBar;
import appeng.core.localization.GuiText;
import appeng.menu.SlotSemantics;
import com.gtolib.api.ae2.gui.BlitterHelper;
import com.gtolib.api.ae2.gui.MePanelFrame;
import com.gtolib.api.ae2.me2in1.Me2in1Menu;
import com.gtolib.api.ae2.me2in1.Me2in1Screen;
import com.gtolib.api.ae2.me2in1.Wireless;
import de.mari_023.ae2wtlib.AE2wtlibSlotSemantics;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;
import lombok.Generated;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.renderer.Rect2i;
import net.minecraft.world.inventory.Slot;
import org.jetbrains.annotations.Nullable;

public class ㅤ࣪ࣳࣷ extends ㅤ࣯ࣵࣷ {
    public static final int ㅤࣦࣵࣥ = 4;
    private static final Blitter ㅤࣹࣦ࣪;
    private static final Blitter ㅤࣲࣶࣥ = (ㅤࣹࣦ࣪ = Blitter.texture("guis/me_panel.png").src(0, 0, 101, 112)).copy().src(20, 31, 18, 18);
    private static final Blitter ㅤࣩࣴࣻ = ㅤࣹࣦ࣪.copy().src(38, 31, 18, 18);
    private static final Blitter ㅤ࣮ࣽࣨ = ㅤࣹࣦ࣪.copy().src(74, 31, 18, 18);
    private static final Blitter ㅤࣹ࣪ࣵ = ㅤࣹࣦ࣪.copy().src(20, 49, 18, 18);
    private static final Blitter ㅤ࣫ࣼࣴ = ㅤࣹࣦ࣪.copy().src(38, 49, 18, 18);
    private static final Blitter ㅤࣱࣾࣧ = ㅤࣹࣦ࣪.copy().src(74, 49, 18, 18);
    private static final Blitter ㅤࣰࣶࣷ = ㅤࣹࣦ࣪.copy().src(20, 85, 18, 18);
    private static final Blitter ㅤࣩ࣭ࣨ = ㅤࣹࣦ࣪.copy().src(38, 85, 18, 18);
    private static final Blitter ㅤ࣬ࣾࣨ = ㅤࣹࣦ࣪.copy().src(74, 85, 18, 18);
    private static final Blitter[] ㅤࣲ࣮ࣤ = new Blitter[]{ㅤࣲࣶࣥ, ㅤࣩࣴࣻ, ㅤ࣮ࣽࣨ, ㅤࣹ࣪ࣵ, ㅤ࣫ࣼࣴ, ㅤࣱࣾࣧ, ㅤࣰࣶࣷ, ㅤࣩ࣭ࣨ, ㅤ࣬ࣾࣨ};
    private static final Blitter ㅤࣶࣵࣤ = Blitter.texture("guis/terminal.png").src(2, 206, 14, 14);
    private final Blitter ㅤࣲࣦࣵ;
    private static final Blitter ㅤࣶࣾࣷ = Blitter.texture("guis/extra_panels.png", 128, 128).src(0, 0, 32, 32);
    public static String ㅤࣺ࣬ࣾ;
    private static final int ㅤ࣬ࣻࣤ = -9;
    private static final int ㅤࣶࣻࣧ = -8;
    private static final int ㅤࣳࣥࣸ = 12;
    private static final int ㅤࣺ࣪ࣼ = 24;
    private static final int ㅤࣶࣹࣳ = 108;
    private static final int ㅤ࣯࣫ࣼ = 93;
    private static final int ㅤࣣࣻ࣬ = -8;
    private static final int ㅤࣩࣨࣴ = 10;
    private static final int ㅤ࣮࣮ࣷ = 2;
    private static final int ㅤࣲࣹ࣬ = -10;
    private static final int ㅤࣾࣼࣼ = -2;
    private static final int ㅤ࣮ࣩࣳ = 3;
    private static final int ㅤࣥࣨࣻ = 24;
    private static final int ㅤ࣯ࣸࣨ = -8;
    private static final int ㅤࣼࣨࣽ = -6;
    private final AETextField ㅤࣣࣸࣴ;
    private RepoSlot[] ㅤࣦࣻࣧ;
    private final VerticalButtonBar ㅤࣲ࣮࣭;
    private final Scrollbar ㅤࣧࣼࣤ;
    private final UpgradesPanel ㅤࣰࣹࣳ;
    private final boolean ㅤࣲࣺ࣬;
    private static boolean ㅤࣰࣱࣽ = true;

    public ㅤ࣪ࣳࣷ(Me2in1Screen<?> var1, Scrollbar var2, Consumer<String> var3, RepoSlot[] var4) {
        super(var1, -130, 12, "mePanel");
        this.ㅤࣲࣺ࣬ = var1 instanceof Wireless.Screen;
        ScreenStyle var5 = StyleManager.loadStyleDoc("/screens/terminals/terminal.json");
        this.ㅤࣲ࣮࣭ = new VerticalButtonBar();
        List var6 = Collections.singletonList(GuiText.TerminalViewCellsTooltip.text());
        this.ㅤࣰࣹࣳ = new UpgradesPanel(((Me2in1Menu)var1.getMenu()).getSlots(SlotSemantics.VIEW_CELL), () -> var6);
        this.ㅤࣧࣼࣤ = var2;
        this.ㅤࣲࣦࣵ = var5.getImage("toolbox");
        this.ㅤࣣࣸࣴ = new AETextField(var5, Minecraft.getInstance().font, 0, 0, 0, 0);
        this.ㅤࣣࣸࣴ.setBordered(false);
        this.ㅤࣣࣸࣴ.setMaxLength(25);
        this.ㅤࣣࣸࣴ.setTextColor(16777215);
        this.ㅤࣣࣸࣴ.setSelectionColor(-16777088);
        this.ㅤࣣࣸࣴ.setVisible(true);
        this.ㅤࣣࣸࣴ.setWidth(64);
        this.ㅤࣣࣸࣴ.setHeight(9 + 2);
        this.ㅤࣣࣸࣴ.setPlaceholder(GuiText.SearchPlaceholder.text());
        this.ㅤࣣࣸࣴ.setResponder(var3);
        var1.getWidgets().add("mePanelSearchField", this.ㅤࣦࣵࣥ(this.ㅤࣣࣸࣴ));
        var1.getWidgets().add("mePanelWidgetScrollbar", this.ㅤࣦࣵࣥ(var2));

        for (Slot var9 : ((Me2in1Menu)var1.getMenu()).getSlots(SlotSemantics.VIEW_CELL)) {
            var1.ㅤࣦࣵࣥ(this, var9);
        }

        this.ㅤࣦࣻࣧ = var4;
        ㅤ࣭ࣻ࣪.ㅤࣩࣸࣻ var8;
        if ((var8 = ((Me2in1Menu)var1.getMenu()).ㅤ࣭ࣩࣶ() == null ? null : ((Me2in1Menu)var1.getMenu()).ㅤ࣭ࣩࣶ().map().ㅤࣦࣵࣥ(this.ㅤࣩࣨࣴ())) != null) {
            this.ㅤࣺ࣬ࣾ(var8.ㅤࣺ࣬ࣾ, var8.ㅤ࣮࣭ࣺ);
        }

        this.ㅤࣶࣹࣳ();
    }

    public void populateScreen(Consumer<AbstractWidget> var1, Rect2i var2, AEBaseScreen<?> var3) {
        this.ㅤࣲ࣮࣭.populateScreen(var1, var2, var3);
    }

    @Override
    public void ㅤࣦࣵࣥ(Consumer<Rect2i> var1) {
        super.ㅤࣦࣵࣥ(var1);
        if (!this.ㅤࣥࣨࣻ() && !this.ㅤࣲ࣮࣭.buttons.isEmpty()) {
            var1.accept(this.ㅤࣲ࣮࣭.getBounds());
        }
    }

    @Override
    public void ㅤࣺ࣬ࣾ(Consumer<AbstractWidget> var1) {
        super.ㅤࣺ࣬ࣾ(var1);

        for (Button var3 : this.ㅤࣲ࣮࣭.buttons) {
            var1.accept(var3);
        }
    }

    @Nullable
    public Tooltip getTooltip(int var1, int var2) {
        if (this.ㅤࣥࣨࣻ()) {
            return super.getTooltip(var1, var2);
        } else {
            return this.ㅤࣰࣹࣳ.getBounds().contains(var1, var2) ? this.ㅤࣰࣹࣳ.getTooltip(var1, var2) : super.getTooltip(var1, var2);
        }
    }

    public boolean onMouseWheel(Point var1, double var2) {
        return this.ㅤࣥࣨࣻ() || this.ㅤࣦࣵࣥ(var1) ? false : !Screen.hasShiftDown() && this.ㅤࣧࣼࣤ.onMouseWheel(var1, var2);
    }

    @Override
    public void drawBackgroundLayer(GuiGraphics var1, Rect2i var2, Point var3) {
        if (this.ㅤࣥࣨࣻ()) {
            super.drawBackgroundLayer(var1, var2, var3);
        } else {
            super.drawBackgroundLayer(var1, var2, var3);
            this.ㅤࣦࣵࣥ(var1);
            if (!ㅤࣰࣱࣽ) {
                if (((Me2in1Menu)this.ㅤࣱࣳࣥ.getMenu()).ㅤࣲ࣮ࣤ().isPresent()) {
                    this.ㅤࣲࣦࣵ.dest(13 + this.ㅤࣹࣳࣷ + this.ㅤࣲࣦࣵ() + this.ㅤࣼࣨࣽ(), 108 + this.ㅤࣲ࣯ࣣ + this.ㅤࣶࣾࣷ() + this.ㅤ࣯ࣸࣨ()).blit(var1);
                }

                Rect2i var4 = this.ㅤࣰࣹࣳ.getBounds();
                this.ㅤࣰࣹࣳ.setPosition(new Point(var4.getX() + this.ㅤࣲࣦࣵ(), var4.getY() + this.ㅤࣶࣾࣷ()));
                this.ㅤࣰࣹࣳ.drawBackgroundLayer(var1, var2, var3);
                this.ㅤࣰࣹࣳ.setPosition(new Point(var4.getX(), var4.getY()));
                if (this.ㅤࣲࣺ࣬) {
                    ㅤࣶࣾࣷ.dest(this.ㅤࣹࣳࣷ + -9 + this.ㅤࣲࣦࣵ() - 32 + 133 + this.ㅤࣼࣨࣽ(), this.ㅤࣲ࣯ࣣ + -8 + this.ㅤࣶࣾࣷ() + 110 + this.ㅤ࣯ࣸࣨ()).blit(var1);
                }
            }
        }
    }

    public Rect2i getBounds() {
        if (this.ㅤࣥࣨࣻ()) {
            return this.ㅤ࣯࣫ࣼ();
        }

        int var1 = this.ㅤ࣭ࣤࣳ() + -10 - -9;
        int var2 = this.ㅤࣰࣥࣳ();
        return new Rect2i(var1, var2, this.ㅤࣣࣸࣴ() - var1, this.ㅤࣦࣻࣧ() - var2);
    }

    @Override
    public void addExclusionZones(List<Rect2i> var1, Rect2i var2) {
        super.addExclusionZones(var1, var2);
        if (!this.ㅤࣥࣨࣻ()) {
            this.ㅤࣲ࣮࣭.addExclusionZones(var1, var2);
        }
    }

    @Override
    public void updateBeforeRender() {
        super.updateBeforeRender();
        int var1 = this.ㅤࣥࣨࣻ();
        this.ㅤࣣࣸࣴ.setVisible(!var1);
        this.ㅤࣧࣼࣤ.setVisible(!var1);
        Iterator var2 = this.ㅤࣲ࣮࣭.buttons.iterator();

        while (var2.hasNext()) {
            Button var3;
            (var3 = (Button)var2.next()).visible = !var1;
            var3.active = !var1;
        }

        RepoSlot[] var9 = this.ㅤࣦࣻࣧ == null ? new RepoSlot[0] : this.ㅤࣦࣻࣧ;
        if (var1) {
            if (this.ㅤࣣࣸࣴ.isFocused()) {
                this.ㅤࣣࣸࣴ.setFocused(false);
            }

            RepoSlot[] var14 = var9;
            var1 = var9.length;

            for (int var12 = 0; var12 < var1; var12++) {
                RepoSlot var16;
                if ((var16 = var14[var12]) != null) {
                    this.ㅤࣦࣵࣥ(var16, -9999, -9999);
                }
            }

            this.ㅤࣱࣳࣥ.setSlotsHidden(SlotSemantics.TOOLBOX, true);
            this.ㅤࣱࣳࣥ.setSlotsHidden(SlotSemantics.VIEW_CELL, true);
            this.ㅤࣱࣳࣥ.setSlotsHidden(AE2wtlibSlotSemantics.SINGULARITY, true);
        } else {
            this.ㅤࣣࣸࣴ.setPosition(this.ㅤࣹࣳࣷ + 10 + this.ㅤࣲࣦࣵ(), this.ㅤࣲ࣯ࣣ + 2 + this.ㅤࣶࣾࣷ());
            int var13 = 0;
            RepoSlot[] var6 = var9;
            int var10 = var9.length;

            for (int var4 = 0; var4 < var10; var4++) {
                RepoSlot var5;
                if ((var5 = var6[var4]) != null) {
                    this.ㅤࣦࣵࣥ(var5, this.ㅤࣹࣳࣷ + 12 + var13 % this.ㅤ࣭ࣤࣳ * 18, this.ㅤࣲ࣯ࣣ + 24 + var13 / this.ㅤ࣭ࣤࣳ * 18);
                }

                var13++;
            }

            if (!ㅤࣰࣱࣽ) {
                this.ㅤࣱࣳࣥ.setSlotsHidden(SlotSemantics.TOOLBOX, false);
                this.ㅤࣱࣳࣥ.setSlotsHidden(SlotSemantics.VIEW_CELL, false);
                this.ㅤࣱࣳࣥ.setSlotsHidden(AE2wtlibSlotSemantics.SINGULARITY, !this.ㅤࣲࣺ࣬);
                if (((Me2in1Menu)this.ㅤࣱࣳࣥ.getMenu()).ㅤࣲ࣮ࣤ().isPresent()) {
                    var1 = 0;

                    for (Slot var15 : ((Me2in1Menu)this.ㅤࣱࣳࣥ.getMenu()).getSlots(SlotSemantics.TOOLBOX)) {
                        int var17 = var1++;
                        this.ㅤࣦࣵࣥ(
                            var15, this.ㅤࣹࣳࣷ + 12 + var17 % 3 * 18 + 9 + this.ㅤࣼࣨࣽ(), this.ㅤࣲ࣯ࣣ + 108 + var17 / 3 * 18 + 8 + (var1 > 9 ? 999 : 0) + this.ㅤ࣯ࣸࣨ()
                        );
                    }
                }

                if (this.ㅤࣲࣺ࣬) {
                    this.ㅤࣦࣵࣥ(
                        ((Wireless)((Wireless.Screen)this.ㅤࣱࣳࣥ).getMenu()).ㅤࣲࣦࣵ(),
                        this.ㅤࣹࣳࣷ + -9 - 24 + 133 + this.ㅤࣼࣨࣽ(),
                        this.ㅤࣲ࣯ࣣ + -8 + 110 + 8 + this.ㅤ࣯ࣸࣨ()
                    );
                }
            } else {
                this.ㅤࣱࣳࣥ.setSlotsHidden(SlotSemantics.TOOLBOX, true);
                this.ㅤࣱࣳࣥ.setSlotsHidden(SlotSemantics.VIEW_CELL, true);
                this.ㅤࣱࣳࣥ.setSlotsHidden(AE2wtlibSlotSemantics.SINGULARITY, true);
            }

            this.ㅤࣧࣼࣤ.setPosition(new Point(this.ㅤࣹࣳࣷ + 3, this.ㅤࣲ࣯ࣣ + 24));
            if (!ㅤࣰࣱࣽ) {
                this.ㅤࣰࣹࣳ.setPosition(new Point(this.ㅤࣹࣳࣷ + 93 + this.ㅤࣼࣨࣽ(), this.ㅤࣲ࣯ࣣ + -8 + this.ㅤ࣯ࣸࣨ()));
                this.ㅤࣰࣹࣳ.updateBeforeRender();
            }

            this.ㅤࣲ࣮࣭.setPosition(new Point(this.ㅤࣹࣳࣷ + -10, this.ㅤࣲ࣯ࣣ + -2));
            this.ㅤࣲ࣮࣭.updateBeforeRender();
        }
    }

    public <BUTTON extends Button> BUTTON ㅤࣦࣵࣥ(BUTTON var1) {
        this.ㅤࣲ࣮࣭.add(var1);
        return (BUTTON)var1;
    }

    @Override
    int ㅤࣥࣼࣷ() {
        return -8;
    }

    @Override
    int ㅤࣹࣳࣷ() {
        return -6;
    }

    @Override
    protected int ㅤࣱࣳࣥ() {
        return 4;
    }

    @Override
    protected int ㅤ࣮࣭ࣺ() {
        return 4;
    }

    @Override
    protected int ㅤ࣯ࣴ࣪() {
        return 4;
    }

    @Override
    protected int ㅤࣺ࣬ࣾ() {
        return 4;
    }

    @Override
    protected int ㅤࣲ࣯ࣣ() {
        return ㅤࣹࣦ࣪.getSrcWidth();
    }

    @Override
    protected int ㅤࣲࣦࣻ() {
        return ㅤࣹࣦ࣪.getSrcHeight();
    }

    @Override
    protected int ㅤ࣭ࣤࣳ() {
        return this.ㅤࣹࣳࣷ + -9;
    }

    @Override
    protected int ㅤࣰࣥࣳ() {
        return this.ㅤࣲ࣯ࣣ + -8;
    }

    @Override
    protected int ㅤ࣭ࣩࣶ() {
        return -2;
    }

    @Override
    protected int ㅤࣹࣦ࣪() {
        return -2;
    }

    @Override
    protected void ㅤࣦࣵࣥ(int var1, int var2) {
        this.ㅤࣱࣳࣥ.ㅤࣦࣵࣥ(var1, var2);
    }

    private int ㅤ࣯ࣸࣨ() {
        return (this.ㅤࣲࣦࣻ - 4) * 18;
    }

    private int ㅤࣼࣨࣽ() {
        return (this.ㅤ࣭ࣤࣳ - 4) * 18;
    }

    public void ㅤࣩࣴࣻ() {
        this.ㅤࣧࣼࣤ.setHeight(this.ㅤࣲࣦࣻ * 18 - 2);
        Repo var1 = (Repo)((Me2in1Menu)this.ㅤࣱࣳࣥ.getMenu()).getClientRepo();
        int var2 = 0;
        if (var1 != null) {
            var2 = var1.getTotalDisplayRows();
        }

        this.ㅤࣧࣼࣤ.setRange(0, var2 - this.ㅤࣲࣦࣻ, 1);
    }

    public int ㅤ࣮ࣽࣨ() {
        return this.ㅤࣲࣦࣻ * this.ㅤ࣭ࣤࣳ;
    }

    private int ㅤࣣࣸࣴ() {
        int var1 = this.ㅤ࣭ࣤࣳ() + this.ㅤ࣬ࣻࣤ();
        int var2 = this.ㅤ࣭ࣤࣳ() + -1 + this.ㅤ࣬ࣻࣤ() + (ㅤࣰࣱࣽ ? 0 : 45);
        return Math.max(var1, var2);
    }

    private int ㅤࣦࣻࣧ() {
        int var1 = this.ㅤࣰࣥࣳ() + this.ㅤࣲࣶࣥ();
        int var2 = this.ㅤࣰࣥࣳ() + 10 + this.ㅤࣲࣶࣥ() + (ㅤࣰࣱࣽ ? 0 : 66);
        return Math.max(var1, var2);
    }

    private void ㅤࣦࣵࣥ(GuiGraphics var1) {
        int var2 = this.ㅤࣲ࣮ࣤ();
        int var3 = this.ㅤࣶࣵࣤ();
        MePanelFrame.draw(var1, var2, var3, this.ㅤ࣬ࣻࣤ(), this.ㅤࣲࣦࣻ * 18);
        var3 += 31;
        var2 += 20;
        BlitterHelper.of(var1).ㅤࣦࣵࣥ(ㅤࣲ࣮ࣤ, var2, var3, this.ㅤ࣭ࣤࣳ, this.ㅤࣲࣦࣻ);

        for (int var4 = 0; var4 < this.ㅤࣲࣦࣻ; var4++) {
            boolean var5 = var4 < this.ㅤࣱࣳࣥ.ㅤࣺ࣬ࣾ.getPinnedRowCount();

            for (int var6 = 0; var6 < this.ㅤ࣭ࣤࣳ; var6++) {
                if (var5) {
                    ㅤࣶࣵࣤ.dest(var2 + var6 * 18 + 2, var3 + var4 * 18 + 2).blit(var1);
                }
            }
        }
    }

    @Generated
    public AETextField ㅤࣹ࣪ࣵ() {
        return this.ㅤࣣࣸࣴ;
    }

    @Generated
    public void ㅤࣦࣵࣥ(RepoSlot[] var1) {
        this.ㅤࣦࣻࣧ = var1;
    }

    @Generated
    public VerticalButtonBar ㅤ࣫ࣼࣴ() {
        return this.ㅤࣲ࣮࣭;
    }

    @Generated
    public boolean ㅤࣱࣾࣧ() {
        return this.ㅤࣲࣺ࣬;
    }

    @Generated
    public static boolean ㅤࣰࣶࣷ() {
        return ㅤࣰࣱࣽ;
    }

    @Generated
    public static void ㅤࣦࣵࣥ(boolean var0) {
        ㅤࣰࣱࣽ = var0;
    }
}
