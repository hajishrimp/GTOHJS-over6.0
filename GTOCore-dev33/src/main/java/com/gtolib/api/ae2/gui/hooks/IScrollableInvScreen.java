package com.gtolib.api.ae2.gui.hooks;

import appeng.client.Point;
import appeng.client.gui.AEBaseScreen;
import appeng.client.gui.ICompositeWidget;
import appeng.client.gui.style.Blitter;
import appeng.client.gui.widgets.Scrollbar;
import appeng.menu.AEBaseMenu;
import appeng.menu.SlotSemantic;
import appeng.menu.slot.AppEngSlot;
import com.gtolib.ㅤࣱࣲࣣ;
import java.util.List;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.Rect2i;
import org.jetbrains.annotations.NotNull;

public interface IScrollableInvScreen<MENU extends AEBaseMenu, SCREEN extends AEBaseScreen<MENU>> {
    ㅤࣱࣲࣣ ㅤࣦࣵࣥ = ㅤࣱࣲࣣ.ㅤࣦࣵࣥ(Blitter.texture("guis/pattern_provider_scrollbar.png").src(0, 0, 21, 103), 17, 18);
    int ㅤࣺ࣬ࣾ = 18;
    int ㅤ࣮࣭ࣺ = 9;
    int ㅤࣦࣨࣻ = 21;

    @NotNull
    MENU ㅤࣦࣵࣥ();

    SCREEN ㅤࣺ࣬ࣾ();

    boolean ㅤ࣮࣭ࣺ();

    void ㅤࣦࣵࣥ(Scrollbar var1);

    Scrollbar ㅤࣦࣨࣻ();

    List<AppEngSlot> ㅤ࣯ࣴ࣪();

    SlotSemantic ㅤࣱࣳࣥ();

    int ㅤࣥࣼࣷ();

    int ㅤࣹࣳࣷ();

    String ㅤࣲ࣯ࣣ();

    default boolean ㅤࣲࣦࣻ() {
        return true;
    }

    default void ㅤ࣭ࣤࣳ() {
        if (this.ㅤ࣮࣭ࣺ()) {
            Scrollbar var1;
            (var1 = (new Scrollbar(Scrollbar.DEFAULT) {
                public boolean isVisible() {
                    return IScrollableInvScreen.this.ㅤࣲࣦࣻ();
                }
            }).setHeight(18 * this.ㅤࣥࣼࣷ())).setRange(0, (int)Math.ceil((this.ㅤࣦࣵࣥ().getSlots(this.ㅤࣱࣳࣥ()).size() - this.ㅤࣥࣼࣷ() * 9) / 9.0F), 1);
            ((AEBaseScreen)this).getWidgets().add(this.ㅤࣲ࣯ࣣ() + "Scrollbar", var1);
            this.ㅤࣦࣵࣥ(var1);
            ((AEBaseScreen)this)
                .getWidgets()
                .add(
                    this.ㅤࣲ࣯ࣣ() + "ScrollbarBackground",
                    new ICompositeWidget() {
                        private int ㅤࣺ࣬ࣾ = 0;
                        private int ㅤ࣮࣭ࣺ = 0;

                        public void setPosition(Point var1) {
                            this.ㅤࣺ࣬ࣾ = var1.getX();
                            this.ㅤ࣮࣭ࣺ = var1.getY();
                        }

                        public void setSize(int var1, int var2) {
                        }

                        public Rect2i getBounds() {
                            return new Rect2i(this.ㅤࣺ࣬ࣾ, this.ㅤ࣮࣭ࣺ, 21, IScrollableInvScreen.this.ㅤࣹࣳࣷ());
                        }

                        public void drawBackgroundLayer(GuiGraphics var1, Rect2i var2, Point var3) {
                            super.drawBackgroundLayer(var1, var2, var3);
                            IScrollableInvScreen.ㅤࣦࣵࣥ
                                .ㅤࣦࣵࣥ()
                                .ㅤࣦࣵࣥ(this.ㅤࣺ࣬ࣾ + IScrollableInvScreen.this.ㅤࣺ࣬ࣾ().getGuiLeft(), this.ㅤ࣮࣭ࣺ + IScrollableInvScreen.this.ㅤࣺ࣬ࣾ().getGuiTop())
                                .ㅤࣺ࣬ࣾ(var1, IScrollableInvScreen.this.ㅤࣹࣳࣷ());
                        }

                        public boolean isVisible() {
                            return IScrollableInvScreen.this.ㅤࣲࣦࣻ();
                        }
                    }
                );
        }
    }

    default void ㅤࣰࣥࣳ() {
        if (this.ㅤࣦࣨࣻ() != null && this.ㅤࣲࣦࣻ()) {
            this.ㅤࣺ࣬ࣾ().repositionSlots(this.ㅤࣱࣳࣥ());

            for (int var1 = 0; var1 < this.ㅤ࣯ࣴ࣪().size(); var1++) {
                AppEngSlot var2 = this.ㅤ࣯ࣴ࣪().get(var1);
                int var3 = var1 / 9 - this.ㅤࣦࣨࣻ().getCurrentScroll();
                var2.setActive(var3 >= 0 && var3 < this.ㅤࣥࣼࣷ());
                var2.y = var2.y - this.ㅤࣦࣨࣻ().getCurrentScroll() * 18;
            }
        }
    }
}
