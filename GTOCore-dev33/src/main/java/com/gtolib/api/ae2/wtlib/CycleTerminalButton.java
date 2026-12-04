package com.gtolib.api.ae2.wtlib;

import appeng.client.gui.AEBaseScreen;
import appeng.client.gui.Icon;
import appeng.client.gui.widgets.IconButton;
import com.gto.ae.client.gui.widgets.expandable.ExpandableGroup;
import com.gto.ae.client.gui.widgets.expandable.IExpandable;
import com.gto.ae.hooks.gui.IPopulateScreenWidget;
import com.gtolib.ㅤࣤ࣪ࣾ;
import com.gtolib.api.annotation.DataGeneratorScanned;
import com.gtolib.api.annotation.language.RegisterLanguage;
import de.mari_023.ae2wtlib.AE2wtlib;
import de.mari_023.ae2wtlib.TextConstants;
import de.mari_023.ae2wtlib.wut.WTDefinition;
import de.mari_023.ae2wtlib.wut.WUTHandler;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.renderer.Rect2i;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import org.jetbrains.annotations.Nullable;

@DataGeneratorScanned
public class CycleTerminalButton extends IconButton implements IExpandable, IPopulateScreenWidget {
    private static final int ㅤࣦࣨࣻ = 4;
    private final CycleTerminalButton.ㅤࣩࣸࣻ ㅤ࣯ࣴ࣪;
    private boolean ㅤࣱࣳࣥ = true;
    private final List<CycleTerminalButton.ㅤ࣯ࣩࣥ> ㅤࣥࣼࣷ = new ArrayList<>();
    private ExpandableGroup ㅤࣹࣳࣷ = null;
    @RegisterLanguage(cn = "\u5207\u6362\u5230%s", en = "Switch to %s")
    public static final String ㅤࣦࣵࣥ = "gtocore.config_button.switch_terminal_tooltip";
    @RegisterLanguage(cn = "\u9009\u62e9\u5207\u6362\u5230\u5176\u4ed6\u7ec8\u7aef", en = "Select to switch to other terminal")
    public static final String ㅤࣺ࣬ࣾ = "gtocore.config_button.cycle_terminal_button_tooltip";
    @RegisterLanguage(cn = "\u53d6\u6d88\u9009\u62e9\u5207\u6362\u7ec8\u7aef", en = "Cancel Switch Terminal")
    public static final String ㅤ࣮࣭ࣺ = "gtocore.config_button.cycle_terminal_button_cancel_tooltip";

    public void toggleCollapsed() {
        ㅤࣦࣵࣥ(this);
    }

    public boolean isCollapsed() {
        return this.ㅤࣱࣳࣥ;
    }

    public void setGroup(ExpandableGroup var1) {
        this.ㅤࣹࣳࣷ = var1;
    }

    public ExpandableGroup getGroup() {
        return this.ㅤࣹࣳࣷ;
    }

    public Rect2i getExpandedBound() {
        if (this.ㅤࣥࣼࣷ.isEmpty()) {
            return this.getBounds();
        }

        int var1 = 0;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        switch (this.ㅤ࣯ࣴ࣪) {
            case UP:
            case DOWN:
                var1 = this.ㅤࣥࣼࣷ.stream().mapToInt(AbstractWidget::getWidth).sum();
                var2 = 4 * (this.ㅤࣥࣼࣷ.size() - 1);
                var3 = Math.max(this.getWidth(), var1 + var2);
                int var10 = this.ㅤࣥࣼࣷ.stream().mapToInt(AbstractWidget::getHeight).max().orElse(0);
                var4 = this.getHeight() + 4 + var10;
                var1 = this.getX() + this.getWidth() / 2 - (var1 + var2) / 2;
                var2 = this.getY() + (this.ㅤ࣯ࣴ࣪ == CycleTerminalButton.ㅤࣩࣸࣻ.UP ? -4 - var10 : 0);
                break;
            case LEFT:
            case RIGHT:
                var1 = this.ㅤࣥࣼࣷ.stream().mapToInt(AbstractWidget::getWidth).max().orElse(0);
                var3 = this.getWidth() + 4 + var1;
                var2 = this.ㅤࣥࣼࣷ.stream().mapToInt(AbstractWidget::getHeight).sum();
                int var5 = 4 * (this.ㅤࣥࣼࣷ.size() - 1);
                var4 = Math.max(this.getHeight(), var2 + var5);
                var1 = this.getX() + (this.ㅤ࣯ࣴ࣪ == CycleTerminalButton.ㅤࣩࣸࣻ.LEFT ? -4 - var1 : 0);
                var2 = this.getY() + this.getHeight() / 2 - (var2 + var5) / 2;
        }

        return new Rect2i(var1, var2, var3, var4);
    }

    public void populate(Consumer<AbstractWidget> var1, Rect2i var2, AEBaseScreen<?> var3) {
        for (CycleTerminalButton.ㅤ࣯ࣩࣥ var5 : this.ㅤࣥࣼࣷ) {
            var1.accept(var5);
        }
    }

    public CycleTerminalButton(CycleTerminalButton.ㅤࣩࣸࣻ var1) {
        super(CycleTerminalButton::ㅤࣦࣵࣥ);
        this.ㅤ࣯ࣴ࣪ = var1;
        ㅤࣤ࣪ࣾ.ㅤ࣮࣭ࣺ.send();
    }

    public void ㅤࣦࣵࣥ(List<String> var1) {
        this.ㅤࣥࣼࣷ.clear();

        for (String var2 : var1) {
            CycleTerminalButton.ㅤ࣯ࣩࣥ var4;
            (var4 = new CycleTerminalButton.ㅤ࣯ࣩࣥ(var2)).visible = false;
            this.ㅤࣥࣼࣷ.add(var4);
        }

        this.ㅤࣦࣵࣥ();
    }

    public void renderWidget(GuiGraphics var1, int var2, int var3, float var4) {
        this.ㅤࣦࣵࣥ();
        super.renderWidget(var1, var2, var3, var4);
    }

    void ㅤࣦࣵࣥ(String var1) {
        ㅤࣤ࣪ࣾ.ㅤࣦࣵࣥ.send(var1);
        ㅤࣦࣵࣥ(this);
    }

    private static void ㅤࣦࣵࣥ(Button var0) {
        if (var0 instanceof CycleTerminalButton var1) {
            if (!var1.ㅤࣥࣼࣷ.isEmpty()) {
                if (var1.ㅤࣥࣼࣷ.size() == 1) {
                    var1.ㅤࣥࣼࣷ.getFirst().onPress();
                } else {
                    ㅤࣦࣵࣥ(var1);
                }
            }
        }
    }

    private static void ㅤࣦࣵࣥ(CycleTerminalButton var0) {
        if (var0.ㅤࣥࣼࣷ.size() > 1) {
            var0.ㅤࣱࣳࣥ = !var0.ㅤࣱࣳࣥ;
            var0.ㅤࣦࣵࣥ();
            if (var0.ㅤࣱࣳࣥ) {
                var0.onCollapse();
            } else {
                var0.onExpand();
            }
        }
    }

    public void ㅤࣦࣵࣥ() {
        if (!this.ㅤࣱࣳࣥ) {
            int var5;
            int var2 = (((var5 = this.ㅤࣥࣼࣷ.size()) << 4) + (var5 - 1 << 2)) / 2 - 8;

            for (int var3 = 0; var3 < var5; var3++) {
                CycleTerminalButton.ㅤ࣯ࣩࣥ var4 = this.ㅤࣥࣼࣷ.get(var3);
                switch (this.ㅤ࣯ࣴ࣪) {
                    case UP:
                        var4.setY(this.getY() - 4 - var4.getHeight());
                        var4.setX(this.getX() + this.getWidth() / 2 - var2 + var3 * (var4.getWidth() + 4));
                        break;
                    case DOWN:
                        var4.setY(this.getY() + this.getHeight() + 4);
                        var4.setX(this.getX() + this.getWidth() / 2 - var2 + var3 * (var4.getWidth() + 4));
                        break;
                    case LEFT:
                        var4.setX(this.getX() - 4 - var4.getWidth());
                        var4.setY(this.getY() + this.getHeight() / 2 - var2 + var3 * (var4.getHeight() + 4));
                        break;
                    case RIGHT:
                        var4.setX(this.getX() + this.getWidth() + 4);
                        var4.setY(this.getY() + this.getHeight() / 2 - var2 + var3 * (var4.getHeight() + 4));
                }

                var4.visible = true;
            }
        } else {
            Iterator var1 = this.ㅤࣥࣼࣷ.iterator();

            while (var1.hasNext()) {
                ((CycleTerminalButton.ㅤ࣯ࣩࣥ)var1.next()).visible = false;
            }
        }
    }

    protected Item getItemOverlay() {
        return AE2wtlib.UNIVERSAL_TERMINAL;
    }

    @Nullable
    protected Icon getIcon() {
        return Icon.TOOLBAR_BUTTON_BACKGROUND;
    }

    public List<Component> getTooltipMessage() {
        if (this.ㅤࣥࣼࣷ.size() <= 1) {
            return Collections.singletonList(TextConstants.CYCLE_TOOLTIP);
        }

        ArrayList var1;
        (var1 = new ArrayList())
            .add(
                this.ㅤࣱࣳࣥ
                    ? Component.translatable("gtocore.config_button.cycle_terminal_button_tooltip")
                    : Component.translatable("gtocore.config_button.cycle_terminal_button_cancel_tooltip")
            );
        return var1;
    }

    class ㅤ࣯ࣩࣥ extends IconButton {
        private final WTDefinition ㅤࣦࣵࣥ;

        public ㅤ࣯ࣩࣥ(String var2) {
            super(var2x -> CycleTerminalButton.this.ㅤࣦࣵࣥ(var2));
            this.ㅤࣦࣵࣥ = (WTDefinition)WUTHandler.wirelessTerminals.get(var2);
        }

        protected Item getItemOverlay() {
            return (Item)this.ㅤࣦࣵࣥ.item();
        }

        @Nullable
        protected Icon getIcon() {
            return Icon.TOOLBAR_BUTTON_BACKGROUND;
        }

        public List<Component> getTooltipMessage() {
            return Collections.singletonList(Component.translatable("gtocore.config_button.switch_terminal_tooltip", new Object[]{this.ㅤࣦࣵࣥ.terminalName()}));
        }
    }

    public enum ㅤࣩࣸࣻ {
        UP,
        DOWN,
        LEFT,
        RIGHT;
    }
}
