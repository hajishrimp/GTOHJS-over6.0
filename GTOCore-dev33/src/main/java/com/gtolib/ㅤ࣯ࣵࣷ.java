package com.gtolib;

import appeng.client.Point;
import appeng.client.gui.AEBaseScreen;
import appeng.client.gui.ICompositeWidget;
import appeng.client.gui.Rects;
import appeng.client.gui.Tooltip;
import appeng.client.gui.style.Blitter;
import com.gtolib.api.ae2.gui.BlitterHelper;
import com.gtolib.api.ae2.gui.MePanelFrame;
import com.gtolib.api.ae2.me2in1.ME2in1Helper;
import com.gtolib.api.ae2.me2in1.Me2in1Menu;
import com.gtolib.api.ae2.me2in1.Me2in1Screen;
import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import lombok.Generated;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.renderer.Rect2i;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import net.minecraft.world.inventory.Slot;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.glfw.GLFW;

public abstract class ㅤ࣯ࣵࣷ implements ICompositeWidget, ㅤࣦ࣮ࣧ {
    private static final Blitter ㅤࣦࣵࣥ = Blitter.texture("guis/panel_collapsed.png", 64, 64).src(0, 0, 16, 24);
    private static final Blitter ㅤࣺ࣬ࣾ = Blitter.texture("guis/panel_collapsed.png", 64, 64).src(17, 0, 1, 24);
    private static final Blitter ㅤࣹࣦ࣪ = Blitter.texture("guis/panel_collapsed.png", 64, 64).src(39, 0, 9, 24);
    private static final int ㅤࣲࣶࣥ = 4;
    private static final int ㅤࣩࣴࣻ = 8;
    private static final int ㅤ࣮ࣽࣨ = 18;
    private static final int ㅤࣹ࣪ࣵ = 8;
    private static final int ㅤ࣫ࣼࣴ = 2;
    protected static final int ㅤ࣮࣭ࣺ = -9999;
    protected static final int ㅤࣦࣨࣻ = 18;
    protected static final int ㅤ࣯ࣴ࣪ = 12;
    protected final Me2in1Screen<?> ㅤࣱࣳࣥ;
    protected final ㅤ࣯ࣵࣷ.ㅤࣩࣸࣻ ㅤࣥࣼࣷ;
    private final ArrayList<AbstractWidget> ㅤࣱࣾࣧ = new ArrayList<>();
    private final String ㅤࣰࣶࣷ;
    protected int ㅤࣹࣳࣷ;
    protected int ㅤࣲ࣯ࣣ;
    protected int ㅤࣲࣦࣻ = this.ㅤࣱࣳࣥ();
    protected int ㅤ࣭ࣤࣳ = this.ㅤ࣮࣭ࣺ();
    protected final int ㅤࣰࣥࣳ;
    protected final int ㅤ࣭ࣩࣶ;
    private boolean ㅤࣩ࣭ࣨ = false;
    private boolean ㅤ࣬ࣾࣨ = false;
    private boolean ㅤࣲ࣮ࣤ = false;
    private boolean ㅤࣶࣵࣤ = false;
    private int ㅤࣲࣦࣵ = 0;
    private int ㅤࣶࣾࣷ = 0;
    private int ㅤ࣬ࣻࣤ = this.ㅤࣱࣳࣥ();
    private int ㅤࣶࣻࣧ = this.ㅤ࣮࣭ࣺ();
    private boolean ㅤࣳࣥࣸ = false;
    private boolean ㅤࣺ࣪ࣼ = false;
    private static long ㅤࣶࣹࣳ = 0L;

    public void setPosition(Point var1) {
        this.ㅤࣹࣳࣷ = var1.getX();
        this.ㅤࣲ࣯ࣣ = var1.getY();
        if (this.ㅤ࣬ࣾࣨ) {
            this.ㅤࣩ࣭ࣨ = this.ㅤࣹࣳࣷ() + this.ㅤࣲ࣯ࣣ == 4;
        }
    }

    public void setSize(int var1, int var2) {
    }

    public void ㅤࣩ࣭ࣨ() {
        this.ㅤࣩ࣭ࣨ = false;
        this.ㅤࣹࣳࣷ = this.ㅤࣰࣥࣳ;
        this.ㅤࣲ࣯ࣣ = this.ㅤ࣭ࣩࣶ;
        this.ㅤࣶࣻࣧ();
    }

    public void ㅤ࣬ࣾࣨ() {
        this.ㅤࣺ࣬ࣾ(this.ㅤࣱࣳࣥ(), this.ㅤ࣮࣭ࣺ());
        this.ㅤࣳࣥࣸ();
    }

    public ㅤ࣯ࣵࣷ(Me2in1Screen<?> var1, int var2, int var3, String var4) {
        this.ㅤࣰࣶࣷ = var4;
        this.ㅤࣱࣳࣥ = var1;
        this.ㅤࣰࣥࣳ = var2;
        this.ㅤ࣭ࣩࣶ = var3;
        this.setPosition(new Point(var2, var3));
        this.ㅤࣥࣼࣷ = new ㅤ࣯ࣵࣷ.ㅤࣩࣸࣻ((var1x, var2x) -> {
            this.ㅤࣹࣳࣷ = var1x - this.ㅤࣥࣼࣷ();
            this.ㅤࣲ࣯ࣣ = var2x - this.ㅤࣹࣳࣷ();
        });
        this.ㅤࣲࣦࣻ = this.ㅤࣱࣳࣥ();
        this.ㅤ࣭ࣤࣳ = this.ㅤ࣮࣭ࣺ();
        this.ㅤ࣬ࣾࣨ = true;
        var1.ㅤࣦࣵࣥ(this);
        var1.getWidgets().add(var4 + "draggableMark", this.ㅤࣦࣵࣥ(this.ㅤࣥࣼࣷ));
    }

    public ICompositeWidget ㅤࣦࣵࣥ(ICompositeWidget var1) {
        return new ㅤࣲࣴ࣫(this.ㅤࣱࣳࣥ, this, var1);
    }

    public <W extends AbstractWidget> W ㅤࣦࣵࣥ(W var1) {
        this.ㅤࣱࣾࣧ.add(var1);
        return (W)var1;
    }

    public void ㅤࣺ࣬ࣾ(Consumer<AbstractWidget> var1) {
        int var2 = 0;

        for (int var3 = this.ㅤࣱࣾࣧ.size(); var2 < var3; var2++) {
            var1.accept(this.ㅤࣱࣾࣧ.get(var2));
        }
    }

    public void ㅤࣦࣵࣥ(Slot var1, int var2, int var3) {
        ME2in1Helper.ㅤࣦࣵࣥ(var1, var2, var3);
        this.ㅤࣱࣳࣥ.ㅤࣦࣵࣥ(this, var1);
    }

    public boolean ㅤࣦࣵࣥ(Slot var1) {
        return false;
    }

    public void ㅤࣦࣵࣥ(Consumer<Rect2i> var1) {
        var1.accept(this.getBounds());
    }

    protected final boolean ㅤࣦࣵࣥ(GuiGraphics var1, int var2, int var3, int var4, int var5) {
        return this.ㅤࣱࣳࣥ.ㅤࣦࣵࣥ(var1, this, var2, var3, var4, var5);
    }

    protected final boolean ㅤࣦࣵࣥ(Point var1) {
        return this.ㅤࣱࣳࣥ.ㅤࣦࣵࣥ(this, var1.getX(), var1.getY(), 1, 1);
    }

    public int ㅤࣲ࣮ࣤ() {
        return this.ㅤࣲࣦࣵ() + this.ㅤ࣭ࣤࣳ();
    }

    public int ㅤࣶࣵࣤ() {
        return this.ㅤࣶࣾࣷ() + this.ㅤࣰࣥࣳ();
    }

    public void updateBeforeRender() {
        if (this.ㅤࣩ࣭ࣨ) {
            this.ㅤࣱࣾࣧ();
        }

        this.ㅤࣥࣼࣷ.setPosition(new Point(this.ㅤࣥࣼࣷ() + this.ㅤࣹࣳࣷ, this.ㅤࣹࣳࣷ() + this.ㅤࣲ࣯ࣣ));
    }

    protected int ㅤࣲࣦࣵ() {
        return this.ㅤࣱࣳࣥ.getGuiLeft();
    }

    protected int ㅤࣶࣾࣷ() {
        return this.ㅤࣱࣳࣥ.getGuiTop();
    }

    abstract int ㅤࣥࣼࣷ();

    abstract int ㅤࣹࣳࣷ();

    protected int ㅤࣱࣳࣥ() {
        return 0;
    }

    protected int ㅤ࣮࣭ࣺ() {
        return 0;
    }

    protected int ㅤ࣯ࣴ࣪() {
        return 0;
    }

    protected int ㅤࣺ࣬ࣾ() {
        return 0;
    }

    protected int ㅤࣦࣨࣻ() {
        return 2147483647;
    }

    protected int ㅤࣦࣵࣥ() {
        return 2147483647;
    }

    protected int ㅤࣲ࣯ࣣ() {
        return 0;
    }

    protected int ㅤࣲࣦࣻ() {
        return 0;
    }

    protected int ㅤ࣭ࣤࣳ() {
        return this.ㅤࣹࣳࣷ;
    }

    protected int ㅤࣰࣥࣳ() {
        return this.ㅤࣲ࣯ࣣ;
    }

    protected int ㅤ࣬ࣻࣤ() {
        return this.ㅤࣲ࣯ࣣ() + (this.ㅤ࣭ࣤࣳ - this.ㅤ࣮࣭ࣺ()) * 18;
    }

    protected int ㅤࣲࣶࣥ() {
        return this.ㅤࣲࣦࣻ() + (this.ㅤࣲࣦࣻ - this.ㅤࣱࣳࣥ()) * 18;
    }

    protected void ㅤࣦࣵࣥ(int var1, int var2) {
    }

    protected final void ㅤࣶࣻࣧ() {
        ((Me2in1Menu)this.ㅤࣱࣳࣥ.getMenu()).ㅤࣦࣵࣥ(this);
    }

    protected final void ㅤࣳࣥࣸ() {
        ((Me2in1Menu)this.ㅤࣱࣳࣥ.getMenu()).ㅤࣺ࣬ࣾ(this);
    }

    protected boolean ㅤࣺ࣬ࣾ(Point var1) {
        if (!this.ㅤࣥࣨࣻ() && this.a_()) {
            int var2 = this.ㅤ࣭ࣤࣳ() + this.ㅤ࣬ࣻࣤ();
            int var3 = this.ㅤࣰࣥࣳ() + this.ㅤࣲࣶࣥ();
            return var1.getX() >= var2 - 12 && var1.getX() <= var2 && var1.getY() >= var3 - 12 && var1.getY() <= var3;
        } else {
            return false;
        }
    }

    protected boolean a_() {
        return this.ㅤ࣯ࣴ࣪() < this.ㅤࣦࣨࣻ() || this.ㅤࣺ࣬ࣾ() < this.ㅤࣦࣵࣥ();
    }

    protected int ㅤ࣭ࣩࣶ() {
        return 0;
    }

    protected int ㅤࣹࣦ࣪() {
        return 0;
    }

    protected void ㅤ࣮࣭ࣺ(Point var1) {
        this.ㅤࣦࣵࣥ(this.ㅤࣲ࣮ࣤ || this.ㅤࣺ࣬ࣾ(var1));
    }

    public void ㅤࣺ࣪ࣼ() {
        this.ㅤࣦࣵࣥ(false);
    }

    private void ㅤࣦࣵࣥ(boolean var1) {
        if (var1 != this.ㅤࣳࣥࣸ) {
            long var2 = Minecraft.getInstance().getWindow().getWindow();
            if (var1) {
                long var4;
                if ((var4 = ㅤ࣮ࣽࣨ()) == 0L) {
                    return;
                }

                GLFW.glfwSetCursor(var2, var4);
            } else {
                GLFW.glfwSetCursor(var2, 0L);
            }

            this.ㅤࣳࣥࣸ = var1;
        }
    }

    private static long ㅤ࣮ࣽࣨ() {
        if (ㅤࣶࣹࣳ == 0L && (ㅤࣶࣹࣳ = GLFW.glfwCreateStandardCursor(ㅤࣹ࣪ࣵ())) == 0L) {
            ㅤࣶࣹࣳ = GLFW.glfwCreateStandardCursor(221189);
        }

        return ㅤࣶࣹࣳ;
    }

    private static int ㅤࣹ࣪ࣵ() {
        try {
            return GLFW.class.getField("GLFW_RESIZE_NWSE_CURSOR").getInt(null);
        } catch (ReflectiveOperationException var1) {
            return 221189;
        }
    }

    public boolean ㅤࣺ࣬ࣾ(int var1, int var2) {
        var1 = Mth.clamp(var1, this.ㅤ࣯ࣴ࣪(), this.ㅤࣦࣨࣻ());
        var2 = Mth.clamp(var2, this.ㅤࣺ࣬ࣾ(), this.ㅤࣦࣵࣥ());
        if (this.ㅤࣲࣦࣻ == var1 && this.ㅤ࣭ࣤࣳ == var2) {
            return false;
        }

        this.ㅤࣲࣦࣻ = var1;
        this.ㅤ࣭ࣤࣳ = var2;
        if (this.ㅤ࣬ࣾࣨ && this.ㅤࣺ࣪ࣼ) {
            this.ㅤࣦࣵࣥ(this.ㅤࣲࣦࣻ, this.ㅤ࣭ࣤࣳ);
        }

        return true;
    }

    protected void ㅤࣶࣹࣳ() {
        this.ㅤࣺ࣪ࣼ = true;
    }

    protected Rect2i ㅤ࣯࣫ࣼ() {
        Font var1 = Minecraft.getInstance().font;
        int var2 = this.ㅤࣹࣳࣷ + this.ㅤࣥࣼࣷ();
        int var3 = this.ㅤࣲ࣯ࣣ + this.ㅤࣹࣳࣷ();
        int var4 = var1.width(this.ㅤ࣫ࣼࣴ());
        return new Rect2i(var2, var3, var4 + 20, 16);
    }

    private Component ㅤ࣫ࣼࣴ() {
        return Component.translatable(GTOCore.id(this.ㅤࣰࣶࣷ).withPrefix("ae.appeng.me2in1.panel.").toLanguageKey());
    }

    public void drawForegroundLayer(GuiGraphics var1, Rect2i var2, Point var3) {
        if (!this.ㅤࣩ࣭ࣨ) {
            this.ㅤࣦࣵࣥ(var1);
        } else {
            Font var6 = Minecraft.getInstance().font;
            int var7 = this.ㅤࣹࣳࣷ + this.ㅤࣥࣼࣷ();
            int var4 = this.ㅤࣲ࣯ࣣ + this.ㅤࣹࣳࣷ();
            Rect2i var5 = this.ㅤ࣯࣫ࣼ();
            if (this.ㅤࣦࣵࣥ(var1, var5.getX(), var5.getY(), var5.getWidth(), var5.getHeight())) {
                var1.drawString(var6, this.ㅤ࣫ࣼࣴ(), var7 + 20, var4 + 4, 16777215, true);
                var1.disableScissor();
            }
        }
    }

    private void ㅤࣦࣵࣥ(GuiGraphics var1) {
        if (this.a_()) {
            int var2 = this.ㅤ࣭ࣤࣳ() + this.ㅤ࣬ࣻࣤ() - 8 - 2 + this.ㅤ࣭ࣩࣶ();
            int var3 = this.ㅤࣰࣥࣳ() + this.ㅤࣲࣶࣥ() - 8 - 2 + this.ㅤࣹࣦ࣪();
            if (this.ㅤࣦࣵࣥ(var1, var2, var3, 8, 8)) {
                MePanelFrame.ㅤࣥࣼࣷ.copy().dest(var2, var3).blit(var1);
                var1.disableScissor();
            }
        }
    }

    public void drawBackgroundLayer(GuiGraphics var1, Rect2i var2, Point var3) {
        if (this.ㅤࣩ࣭ࣨ) {
            this.ㅤࣺ࣪ࣼ();
            var2 = this.ㅤ࣯࣫ࣼ();
            BlitterHelper.of(var1)
                .ㅤࣦࣵࣥ(
                    ㅤࣦࣵࣥ,
                    ㅤࣺ࣬ࣾ,
                    ㅤࣹࣦ࣪,
                    var2.getX() + this.ㅤࣱࣳࣥ.getGuiLeft() - 4,
                    var2.getY() + this.ㅤࣱࣳࣥ.getGuiTop() - 4,
                    var2.getWidth() + 10,
                    ㅤࣦࣵࣥ.getSrcHeight()
                );
        } else {
            this.ㅤ࣮࣭ࣺ(var3);
        }
    }

    public void addExclusionZones(List<Rect2i> var1, Rect2i var2) {
        Rect2i var3;
        if ((var3 = this.getBounds()).getWidth() > 0 && var3.getHeight() > 0) {
            if (var3.getX() < 0 || var3.getY() < 0 || var3.getX() + var3.getWidth() > var2.getWidth() || var3.getY() + var3.getHeight() > var2.getHeight()) {
                var1.add(Rects.expand(new Rect2i(var2.getX() + var3.getX(), var2.getY() + var3.getY(), var3.getWidth(), var3.getHeight()), 4));
            }
        }
    }

    private void ㅤࣱࣾࣧ() {
        this.ㅤࣲ࣯ࣣ = 4 - this.ㅤࣹࣳࣷ();
    }

    void ㅤࣦࣨࣻ(Point var1) {
        if (this.ㅤࣩ࣭ࣨ) {
            if (var1.getY() > 18) {
                this.ㅤࣩ࣭ࣨ = false;
            } else {
                this.ㅤࣱࣾࣧ();
            }
        } else {
            if (var1.getY() <= 8) {
                this.ㅤࣩ࣭ࣨ = true;
                this.ㅤࣱࣾࣧ();
            }
        }
    }

    public boolean wantsAllMouseUpEvents() {
        return this.ㅤࣲ࣮ࣤ;
    }

    public boolean onMouseDown(Point var1, int var2) {
        if (var2 == 0 && !this.ㅤࣥࣨࣻ() && this.ㅤࣺ࣬ࣾ(var1) && !this.ㅤࣦࣵࣥ(var1)) {
            this.ㅤࣲ࣮ࣤ = true;
            this.ㅤࣶࣵࣤ = false;
            this.ㅤࣲࣦࣵ = var1.getX();
            this.ㅤࣶࣾࣷ = var1.getY();
            this.ㅤ࣬ࣻࣤ = this.ㅤࣲࣦࣻ;
            this.ㅤࣶࣻࣧ = this.ㅤ࣭ࣤࣳ;
            this.ㅤࣦࣵࣥ(true);
            return true;
        } else {
            return false;
        }
    }

    public boolean onMouseDrag(Point var1, int var2) {
        if (this.ㅤࣲ࣮ࣤ && var2 == 0) {
            var2 = this.ㅤࣶࣻࣧ + (var1.getX() - this.ㅤࣲࣦࣵ) / 18;
            int var3 = this.ㅤ࣬ࣻࣤ + (var1.getY() - this.ㅤࣶࣾࣷ) / 18;
            if (this.ㅤࣺ࣬ࣾ(var3, var2)) {
                this.ㅤࣶࣵࣤ = true;
            }

            return true;
        } else {
            return false;
        }
    }

    public boolean onMouseUp(Point var1, int var2) {
        if (this.ㅤࣲ࣮ࣤ && var2 == 0) {
            this.ㅤࣲ࣮ࣤ = false;
            this.ㅤ࣮࣭ࣺ(var1);
            if (this.ㅤࣶࣵࣤ) {
                this.ㅤࣳࣥࣸ();
            }

            this.ㅤࣶࣵࣤ = false;
            return true;
        } else {
            return false;
        }
    }

    @Generated
    public Me2in1Screen<?> ㅤࣣࣻ࣬() {
        return this.ㅤࣱࣳࣥ;
    }

    @Generated
    public String ㅤࣩࣨࣴ() {
        return this.ㅤࣰࣶࣷ;
    }

    @Generated
    public int ㅤ࣮࣮ࣷ() {
        return this.ㅤࣹࣳࣷ;
    }

    @Generated
    public int ㅤࣲࣹ࣬() {
        return this.ㅤࣲ࣯ࣣ;
    }

    @Generated
    public int ㅤࣾࣼࣼ() {
        return this.ㅤࣲࣦࣻ;
    }

    @Generated
    public int ㅤ࣮ࣩࣳ() {
        return this.ㅤ࣭ࣤࣳ;
    }

    @Generated
    public boolean ㅤࣥࣨࣻ() {
        return this.ㅤࣩ࣭ࣨ;
    }

    public class ㅤࣩࣸࣻ implements ICompositeWidget {
        private final BiConsumer<Integer, Integer> ㅤࣺ࣬ࣾ;
        private boolean ㅤ࣮࣭ࣺ = false;
        private boolean ㅤࣦࣨࣻ = false;
        private int ㅤ࣯ࣴ࣪ = 0;
        private int ㅤࣱࣳࣥ = 0;

        public ㅤࣩࣸࣻ(BiConsumer<Integer, Integer> var2) {
            this.ㅤࣺ࣬ࣾ = var2;
        }

        public boolean wantsAllMouseUpEvents() {
            return true;
        }

        public boolean onMouseDown(Point var1, int var2) {
            if (var1.getX() >= this.ㅤ࣯ࣴ࣪ && var1.getX() <= this.ㅤ࣯ࣴ࣪ + 16 && var1.getY() >= this.ㅤࣱࣳࣥ && var1.getY() <= this.ㅤࣱࣳࣥ + 16) {
                this.ㅤ࣮࣭ࣺ = true;
                this.ㅤࣦࣨࣻ = false;
                return true;
            } else {
                return false;
            }
        }

        public boolean onMouseUp(Point var1, int var2) {
            boolean var3 = this.ㅤ࣮࣭ࣺ;
            this.ㅤ࣮࣭ࣺ = false;
            if (var3) {
                if (this.ㅤࣦࣨࣻ) {
                    ㅤ࣯ࣵࣷ.this.ㅤࣦࣨࣻ(var1);
                }

                ㅤ࣯ࣵࣷ.this.ㅤࣶࣻࣧ();
            }

            return false;
        }

        public boolean onMouseDrag(Point var1, int var2) {
            if (this.ㅤ࣮࣭ࣺ) {
                var2 = var1.getX() - 8;
                int var3 = var1.getY() - 8;
                this.ㅤࣺ࣬ࣾ.accept(var2, var3);
                this.ㅤࣦࣨࣻ = true;
                ㅤ࣯ࣵࣷ.this.ㅤࣦࣨࣻ(var1);
                return true;
            } else {
                return false;
            }
        }

        public void setPosition(Point var1) {
            this.ㅤ࣯ࣴ࣪ = var1.getX();
            this.ㅤࣱࣳࣥ = var1.getY();
        }

        public void setSize(int var1, int var2) {
        }

        public Rect2i getBounds() {
            return new Rect2i(this.ㅤ࣯ࣴ࣪, this.ㅤࣱࣳࣥ, 16, 16);
        }

        public void drawForegroundLayer(GuiGraphics var1, Rect2i var2, Point var3) {
            (this.ㅤ࣮࣭ࣺ ? MePanelFrame.ㅤࣲࣦࣻ : MePanelFrame.ㅤࣲ࣯ࣣ).copy().dest(this.ㅤ࣯ࣴ࣪ + var2.getX(), this.ㅤࣱࣳࣥ + var2.getY()).blit(var1);
        }

        @Nullable
        public Tooltip getTooltip(int var1, int var2) {
            return new Tooltip(
                new Component[]{
                    Component.translatable("gtocore.ae.appeng.me2in1.draggable_mark.tooltip"),
                    Component.translatable("gtocore.ae.appeng.me2in1.draggable_mark.tooltip.1")
                }
            );
        }

        public AEBaseScreen<?> ㅤࣦࣵࣥ() {
            return ㅤ࣯ࣵࣷ.this.ㅤࣱࣳࣥ;
        }
    }
}
