package com.gtolib;

import com.gregtechceu.gtceu.uipro.UIElement;
import com.gregtechceu.gtceu.uipro.elements.Button;
import com.gregtechceu.gtceu.uipro.elements.ButtonGroup;
import com.gregtechceu.gtceu.uipro.elements.Form;
import com.gregtechceu.gtceu.uipro.elements.NumberField;
import com.gregtechceu.gtceu.uipro.elements.TextField;
import com.gregtechceu.gtceu.uipro.elements.TextLine;
import com.gregtechceu.gtceu.uipro.elements.ae.PhantomAEKeySlot;
import com.gregtechceu.gtceu.uipro.render.UIDraw;
import com.gregtechceu.gtceu.uipro.styletemplate.UISizes;
import com.gtolib.api.data.Galaxy;
import com.lowdragmc.lowdraglib.gui.texture.IGuiTexture;
import com.lowdragmc.lowdraglib.gui.widget.Widget;
import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import java.util.ArrayList;
import java.util.List;
import java.util.function.UnaryOperator;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

public final class ㅤࣦࣦ࣪ {
    static final int[] ㅤࣦࣵࣥ = new int[]{16, 24, 32};
    private static final Component[] ㅤࣺ࣬ࣾ = new Component[]{
        Component.translatable("gtocore.monitor.editor.text_size.0"),
        Component.translatable("gtocore.monitor.editor.text_size.1"),
        Component.translatable("gtocore.monitor.editor.text_size.2")
    };
    private static final Component[] ㅤ࣮࣭ࣺ = new Component[]{
        Component.translatable("gtocore.machine.monitor.custom_info.horizontal_alignment.0"),
        Component.translatable("gtocore.machine.monitor.custom_info.horizontal_alignment.1"),
        Component.translatable("gtocore.machine.monitor.custom_info.horizontal_alignment.2")
    };
    private static final Component[] ㅤࣦࣨࣻ = new Component[]{
        Component.translatable("gtocore.machine.monitor.custom_info.vertical_alignment.0"),
        Component.translatable("gtocore.machine.monitor.custom_info.vertical_alignment.1"),
        Component.translatable("gtocore.machine.monitor.custom_info.vertical_alignment.2")
    };
    private static final Component[] ㅤ࣯ࣴ࣪ = new Component[]{
        Component.translatable("gtocore.machine.monitor.chart_window.0"),
        Component.translatable("gtocore.machine.monitor.chart_window.1"),
        Component.translatable("gtocore.machine.monitor.chart_window.2")
    };
    private static final Component[] ㅤࣱࣳࣥ = new Component[]{
        Component.translatable("gtocore.monitor.editor.text_direction.0"), Component.translatable("gtocore.monitor.editor.text_direction.1")
    };
    private static final ㅤࣦࣦ࣪.ㅤࣩࣸࣻ[] ㅤࣥࣼࣷ = new ㅤࣦࣦ࣪.ㅤࣩࣸࣻ[]{
        new ㅤࣦࣦ࣪.ㅤࣩࣸࣻ(ChatFormatting.BOLD, ChatFormatting.BOLD + "B"),
        new ㅤࣦࣦ࣪.ㅤࣩࣸࣻ(ChatFormatting.ITALIC, ChatFormatting.ITALIC + "I"),
        new ㅤࣦࣦ࣪.ㅤࣩࣸࣻ(ChatFormatting.UNDERLINE, ChatFormatting.UNDERLINE + "U"),
        new ㅤࣦࣦ࣪.ㅤࣩࣸࣻ(ChatFormatting.STRIKETHROUGH, ChatFormatting.STRIKETHROUGH + "S"),
        new ㅤࣦࣦ࣪.ㅤࣩࣸࣻ(ChatFormatting.OBFUSCATED, "K")
    };
    private static final int ㅤࣹࣳࣷ = 8;
    private static final int[] ㅤࣲ࣯ࣣ = new int[]{64, 128, 192, 255};
    private static final Component[] ㅤࣲࣦࣻ = new Component[]{
        Component.translatable("gtocore.monitor.editor.canvas.opacity.0"),
        Component.translatable("gtocore.monitor.editor.canvas.opacity.1"),
        Component.translatable("gtocore.monitor.editor.canvas.opacity.2"),
        Component.translatable("gtocore.monitor.editor.canvas.opacity.3")
    };

    private ㅤࣦࣦ࣪() {
    }

    public static void ㅤࣦࣵࣥ(UIElement var0, ㅤࣺࣣࣻ.ㅤࣩࣸࣻ var1, ㅤࣦࣦ࣪.ㅤࣩࣶࣤ var2) {
        ㅤࣰࣻ࣪ var3;
        if ((var3 = ㅤࣰࣻ࣪.ㅤࣦࣵࣥ(var1.kind())) == null || !var3.ㅤࣺ࣬ࣾ()) {
            var0.addChild(TextLine.of(168, () -> Component.translatable("gtocore.monitor.editor.source", new Object[]{var2.ㅤ࣮࣭ࣺ()})));
        }

        ㅤࣦࣼࣸ var4;
        if ((var4 = var3 == ㅤࣰࣻ࣪.ㅤ࣭ࣤࣳ ? new ㅤࣦࣼࣸ(var2, var1.w(), var1.h()) : null) != null) {
            var0.addChild(ㅤࣦࣵࣥ(var2, var4));
        } else if (var3 == ㅤࣰࣻ࣪.ㅤࣰࣥࣳ) {
            var0.addChild(new ㅤࣹࣺࣻ(var2));
            var0.addChild(ㅤࣦࣵࣥ(var2));
        } else if (var3 == ㅤࣰࣻ࣪.ㅤࣲࣦࣻ) {
            TextField var5 = TextField.of(
                    168, () -> var2.ㅤࣦࣵࣥ().text(), var1x -> var2.ㅤࣦࣵࣥ(var1xx -> var1xx.ㅤࣦࣵࣥ(var1x, var1xx.fontSize(), var1xx.hAlign(), var1xx.vAlign()))
                )
                .commitOnSubmit(var0x -> var0x.length() <= 256)
                .setPlaceholder(Component.translatable("gtocore.monitor.editor.text.placeholder"));
            var0.addChild(
                UIElement.column(-1)
                    .layout(var0x -> var0x.gapAll(2.0F))
                    .addChildren(
                        new Widget[]{
                            Form.fieldLabel(
                                Component.translatable("gtocore.monitor.editor.text"),
                                new Component[]{Component.translatable("gtocore.monitor.editor.text.hint")}
                            ),
                            var5
                        }
                    )
            );
            var0.addChild(ㅤࣺ࣬ࣾ(var2));
            var0.addChild(
                Form.choiceRow(
                    Component.translatable("gtocore.monitor.editor.text_direction"),
                    ㅤࣱࣳࣥ.length,
                    var0x -> ㅤࣱࣳࣥ[var0x],
                    () -> var2.ㅤࣦࣵࣥ().vertical() ? 1 : 0,
                    var1x -> var2.ㅤࣦࣵࣥ(var1xx -> var1xx.ㅤࣦࣵࣥ(var1x == 1)),
                    new Component[0]
                )
            );
            var0.addChild(
                Form.choiceRow(
                    Component.translatable("gtocore.machine.monitor.custom_info.font_size"),
                    ㅤࣦࣵࣥ.length,
                    var0x -> ㅤࣺ࣬ࣾ[var0x],
                    () -> ㅤࣦࣵࣥ(var2.ㅤࣦࣵࣥ().fontSize()),
                    var1x -> var2.ㅤࣦࣵࣥ(var1xx -> var1xx.ㅤࣦࣵࣥ(var1xx.text(), ㅤࣦࣵࣥ[Math.floorMod(var1x, ㅤࣦࣵࣥ.length)], var1xx.hAlign(), var1xx.vAlign())),
                    new Component[0]
                )
            );
            var0.addChild(
                Form.choiceRow(
                    Component.translatable("gtocore.machine.monitor.custom_info.horizontal_alignment"),
                    3,
                    var0x -> ㅤ࣮࣭ࣺ[var0x],
                    () -> var2.ㅤࣦࣵࣥ().hAlign(),
                    var1x -> var2.ㅤࣦࣵࣥ(var1xx -> var1xx.ㅤࣦࣵࣥ(var1xx.text(), var1xx.fontSize(), var1x, var1xx.vAlign())),
                    new Component[0]
                )
            );
            var0.addChild(
                Form.choiceRow(
                    Component.translatable("gtocore.machine.monitor.custom_info.vertical_alignment"),
                    3,
                    var0x -> ㅤࣦࣨࣻ[var0x],
                    () -> var2.ㅤࣦࣵࣥ().vAlign(),
                    var1x -> var2.ㅤࣦࣵࣥ(var1xx -> var1xx.ㅤࣦࣵࣥ(var1xx.text(), var1xx.fontSize(), var1xx.hAlign(), var1x)),
                    new Component[0]
                )
            );
        } else {
            ㅤࣰࣤࣻ.ㅤࣩࣸࣻ var6;
            if ((var6 = ㅤࣩࣼࣨ.ㅤࣦࣵࣥ(var1)) != null && var6.needsKey()) {
                var0.addChild(
                    Form.controlRow(
                        18,
                        Component.translatable("gtocore.monitor.editor.item"),
                        PhantomAEKeySlot.of(() -> var2.ㅤࣦࣵࣥ().key(), var1x -> var2.ㅤࣦࣵࣥ(var1xx -> var1xx.ㅤࣦࣵࣥ(var1x)), var0x -> true).xeiPhantom(),
                        new Component[0]
                    )
                );
            }

            if (var6 != null && var6.galaxyScoped()) {
                List var8 = ㅤࣦࣵࣥ();
                var0.addChild(
                    UIElement.column(-1)
                        .layout(var0x -> var0x.gapAll(2.0F))
                        .addChildren(
                            new Widget[]{
                                Form.fieldLabel(Component.translatable("gtocore.monitor.editor.galaxy"), new Component[0]),
                                ButtonGroup.single(
                                    var8.size() + 1,
                                    var1x -> var1x == 0
                                        ? Component.translatable("gtocore.monitor.editor.galaxy.local")
                                        : Component.translatable(((Galaxy)var8.get(var1x - 1)).getTranslationKey()),
                                    () -> ㅤࣦࣵࣥ(var8, var2.ㅤࣦࣵࣥ().galaxy()),
                                    var2x -> var2.ㅤࣦࣵࣥ(var2xx -> var2xx.ㅤ࣮࣭ࣺ(var2x > 0 && var2x <= var8.size() ? ((Galaxy)var8.get(var2x - 1)).ㅤࣺ࣬ࣾ() : ""))
                                )
                            }
                        )
                );
            }

            if (var6 != null && var6.windowed()) {
                var0.addChild(
                    Form.choiceRow(
                        Component.translatable("gtocore.monitor.editor.window"),
                        3,
                        var0x -> ㅤ࣯ࣴ࣪[var0x],
                        () -> var2.ㅤࣦࣵࣥ().window(),
                        var1x -> var2.ㅤࣦࣵࣥ(var1xx -> var1xx.ㅤࣦࣵࣥ(var1x)),
                        new Component[0]
                    )
                );
            }
        }

        if (var2.ㅤ࣯ࣴ࣪() && !var1.ㅤࣦࣵࣥ() && !var1.ㅤࣺ࣬ࣾ()) {
            var0.addChild(
                Form.numberRow(
                    Component.translatable("gtocore.monitor.hud.background_opacity"),
                    NumberField.ofInt(168, () -> var2.ㅤࣦࣵࣥ().backgroundOpacity(), var1x -> var2.ㅤࣦࣵࣥ(var1xx -> var1xx.ㅤ࣮࣭ࣺ(var1x)), 0, 100),
                    new Component[0]
                )
            );
        }

        Button var7;
        (var7 = Button.text(-1, Component.translatable("gtocore.monitor.editor.delete"))).setOnClientClick(var2::ㅤࣺ࣬ࣾ);
        var0.addChild(var7);
    }

    private static UIElement ㅤࣦࣵࣥ(ㅤࣦࣦ࣪.ㅤࣩࣶࣤ var0, ㅤࣦࣼࣸ var1) {
        UIElement var2;
        (var2 = UIElement.column(-1).layout(var0x -> var0x.gapAll(2.0F))).addChild(var1);
        UIElement var3 = ㅤࣺ࣬ࣾ();
        int var4 = 0;
        ChatFormatting[] var5 = ChatFormatting.values();

        for (int var6 = 0; var6 < 16; var6++) {
            if (var4 == 8) {
                var2.addChild(var3);
                var3 = ㅤࣺ࣬ࣾ();
                var4 = 0;
            }

            int var7 = var6;
            Button var8;
            (var8 = Button.icon(new ㅤࣦࣦ࣪.ㅤ࣯ࣩࣥ(ㅤࣲࣣ࣫.ㅤ࣮࣭ࣺ(var6))).setSelected(() -> var1.ㅤࣦࣵࣥ() == var7).setOnClientClick(() -> var1.ㅤࣦࣵࣥ(var7)))
                .tooltips(new Component[]{ㅤࣦࣵࣥ(var5[var6])});
            var3.addChild(var8.layout(var0x -> var0x.flex(1.0F)));
            var4++;
        }

        var2.addChild(var3);
        Button var9;
        (var9 = Button.text(-1, Component.translatable("gtocore.monitor.editor.canvas.eraser"))
                .setSelected(() -> var1.ㅤࣦࣵࣥ() < 0)
                .setOnClientClick(() -> var1.ㅤࣦࣵࣥ(-1)))
            .tooltips(new Component[]{Component.translatable("gtocore.monitor.editor.canvas.eraser.desc")});
        Button var10;
        (var10 = Button.text(-1, Component.translatable("gtocore.monitor.editor.canvas.fill")).setOnClientClick(var1::ㅤࣺ࣬ࣾ))
            .tooltips(new Component[]{Component.translatable("gtocore.monitor.editor.canvas.fill.desc")});
        Button var11;
        (var11 = Button.text(-1, Component.translatable("gtocore.monitor.editor.canvas.clear")).setOnClientClick(var1::ㅤ࣮࣭ࣺ))
            .tooltips(new Component[]{Component.translatable("gtocore.monitor.editor.canvas.clear.desc")});
        var2.addChild(
            ㅤࣺ࣬ࣾ()
                .addChildren(
                    new Widget[]{var9.layout(var0x -> var0x.flex(1.0F)), var10.layout(var0x -> var0x.flex(1.0F)), var11.layout(var0x -> var0x.flex(1.0F))}
                )
        );
        var2.addChild(ㅤࣦࣵࣥ(var0));
        return var2;
    }

    private static UIElement ㅤࣦࣵࣥ(ㅤࣦࣦ࣪.ㅤࣩࣶࣤ var0) {
        return Form.choiceRow(
            Component.translatable("gtocore.monitor.editor.canvas.opacity"),
            ㅤࣲ࣯ࣣ.length,
            var0x -> ㅤࣲࣦࣻ[var0x],
            () -> ㅤࣺ࣬ࣾ(var0.ㅤࣦࣵࣥ().ㅤ࣮࣭ࣺ()),
            var1 -> var0.ㅤࣦࣵࣥ(var1x -> var1x.ㅤࣺ࣬ࣾ(ㅤࣲ࣯ࣣ[Math.floorMod(var1, ㅤࣲ࣯ࣣ.length)])),
            new Component[0]
        );
    }

    private static int ㅤࣺ࣬ࣾ(int var0) {
        for (int var1 = 0; var1 < ㅤࣲ࣯ࣣ.length; var1++) {
            if (ㅤࣲ࣯ࣣ[var1] >= var0) {
                return var1;
            }
        }

        return ㅤࣲ࣯ࣣ.length - 1;
    }

    private static List<Galaxy> ㅤࣦࣵࣥ() {
        ArrayList var0 = new ArrayList();
        ObjectListIterator var1 = Galaxy.all().iterator();

        while (var1.hasNext()) {
            Galaxy var2;
            if ((var2 = (Galaxy)var1.next()) != Galaxy.NONE) {
                var0.add(var2);
            }
        }

        return var0;
    }

    private static int ㅤࣦࣵࣥ(List<Galaxy> var0, String var1) {
        for (int var2 = 0; var2 < var0.size(); var2++) {
            if (((Galaxy)var0.get(var2)).ㅤࣺ࣬ࣾ().equals(var1)) {
                return var2 + 1;
            }
        }

        return 0;
    }

    private static UIElement ㅤࣺ࣬ࣾ(ㅤࣦࣦ࣪.ㅤࣩࣶࣤ var0) {
        MutableComponent var1;
        Button var9 = ((Button)Button.text(UISizes.widthFor((var1 = Component.translatable("gtocore.monitor.editor.format.clear")).getString()) + 8, var1)
                .tooltips(new Component[]{Component.translatable("gtocore.monitor.editor.format.clear.desc")}))
            .disabled(() -> !ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ.ㅤࣦࣵࣥ(var0.ㅤࣦࣵࣥ().text()), Component.translatable("gtocore.monitor.editor.format.clear.none"))
            .setOnServerClick(() -> var0.ㅤࣦࣵࣥ(var0xx -> var0xx.ㅤࣦࣵࣥ(ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ.ㅤࣺ࣬ࣾ(var0xx.text()), var0xx.fontSize(), var0xx.hAlign(), var0xx.vAlign())));
        UIElement var2;
        (var2 = UIElement.column(-1).layout(var0x -> var0x.gapAll(2.0F)))
            .addChild(Form.controlRow(Component.translatable("gtocore.monitor.editor.format"), var9, new Component[0]));
        var1 = Component.translatable("gtocore.monitor.editor.format.full", new Object[]{256});
        UIElement var3 = ㅤࣺ࣬ࣾ();
        int var4 = 0;
        ChatFormatting[] var5;
        int var6 = (var5 = ChatFormatting.values()).length;

        for (int var7 = 0; var7 < var6; var7++) {
            ChatFormatting var8;
            if ((var8 = var5[var7]).isColor()) {
                if (var4 == 8) {
                    var2.addChild(var3);
                    var3 = ㅤࣺ࣬ࣾ();
                    var4 = 0;
                }

                var3.addChild(ㅤࣦࣵࣥ(var0, Button.icon(new ㅤࣦࣦ࣪.ㅤ࣯ࣩࣥ(var8.getColor())), var8, ㅤࣦࣵࣥ(var8), var1).layout(var0x -> var0x.flex(1.0F)));
                var4++;
            }
        }

        var2.addChild(var3);
        UIElement var12 = ㅤࣺ࣬ࣾ();
        ㅤࣦࣦ࣪.ㅤࣩࣸࣻ[] var13 = ㅤࣥࣼࣷ;
        int var15 = ㅤࣥࣼࣷ.length;

        for (int var16 = 0; var16 < var15; var16++) {
            ㅤࣦࣦ࣪.ㅤࣩࣸࣻ var11 = var13[var16];
            var12.addChild(ㅤࣦࣵࣥ(var0, Button.glyph(var11.label()), var11.format(), ㅤࣦࣵࣥ(var11.format()), var1).layout(var0x -> var0x.flex(1.0F)));
        }

        var6 = 8 - ㅤࣥࣼࣷ.length;
        var12.addChild(
            ㅤࣦࣵࣥ(
                    var0,
                    Button.text(-1, ㅤࣦࣵࣥ(ChatFormatting.RESET)),
                    ChatFormatting.RESET,
                    Component.translatable("gtocore.monitor.editor.format.reset.desc"),
                    var1
                )
                .layout(var1x -> var1x.flex(var6).flexBasis(var6 - 1 << 1))
        );
        var2.addChild(var12);
        return var2;
    }

    private static Button ㅤࣦࣵࣥ(ㅤࣦࣦ࣪.ㅤࣩࣶࣤ var0, Button var1, ChatFormatting var2, Component var3, Component var4) {
        String var5 = "&" + var2.getChar();
        return ((Button)var1.tooltips(new Component[]{var3, Component.translatable("gtocore.monitor.editor.format.insert", new Object[]{var5})}))
            .disabled(() -> var0.ㅤࣦࣵࣥ().text().length() + var5.length() > 256, var4)
            .setOnServerClick(
                () -> var0.ㅤࣦࣵࣥ(
                    var1xx -> var1xx.text().length() + var5.length() > 256
                        ? var1xx
                        : var1xx.ㅤࣦࣵࣥ(var1xx.text() + var5, var1xx.fontSize(), var1xx.hAlign(), var1xx.vAlign())
                )
            );
    }

    private static UIElement ㅤࣺ࣬ࣾ() {
        return UIElement.row(14).layout(var0 -> var0.gapAll(2.0F));
    }

    private static Component ㅤࣦࣵࣥ(ChatFormatting var0) {
        switch (var0) {
            case BLACK:
                return Component.translatable("gtocore.monitor.editor.format.black");
            case DARK_BLUE:
                return Component.translatable("gtocore.monitor.editor.format.dark_blue");
            case DARK_GREEN:
                return Component.translatable("gtocore.monitor.editor.format.dark_green");
            case DARK_AQUA:
                return Component.translatable("gtocore.monitor.editor.format.dark_aqua");
            case DARK_RED:
                return Component.translatable("gtocore.monitor.editor.format.dark_red");
            case DARK_PURPLE:
                return Component.translatable("gtocore.monitor.editor.format.dark_purple");
            case GOLD:
                return Component.translatable("gtocore.monitor.editor.format.gold");
            case GRAY:
                return Component.translatable("gtocore.monitor.editor.format.gray");
            case DARK_GRAY:
                return Component.translatable("gtocore.monitor.editor.format.dark_gray");
            case BLUE:
                return Component.translatable("gtocore.monitor.editor.format.blue");
            case GREEN:
                return Component.translatable("gtocore.monitor.editor.format.green");
            case AQUA:
                return Component.translatable("gtocore.monitor.editor.format.aqua");
            case RED:
                return Component.translatable("gtocore.monitor.editor.format.red");
            case LIGHT_PURPLE:
                return Component.translatable("gtocore.monitor.editor.format.light_purple");
            case YELLOW:
                return Component.translatable("gtocore.monitor.editor.format.yellow");
            case WHITE:
                return Component.translatable("gtocore.monitor.editor.format.white");
            case OBFUSCATED:
                return Component.translatable("gtocore.monitor.editor.format.obfuscated");
            case BOLD:
                return Component.translatable("gtocore.monitor.editor.format.bold");
            case STRIKETHROUGH:
                return Component.translatable("gtocore.monitor.editor.format.strikethrough");
            case UNDERLINE:
                return Component.translatable("gtocore.monitor.editor.format.underline");
            case ITALIC:
                return Component.translatable("gtocore.monitor.editor.format.italic");
            case RESET:
                return Component.translatable("gtocore.monitor.editor.format.reset");
            default:
                throw new MatchException(null, null);
        }
    }

    static int ㅤࣦࣵࣥ(int var0) {
        for (int var1 = 0; var1 < ㅤࣦࣵࣥ.length; var1++) {
            if (ㅤࣦࣵࣥ[var1] >= var0) {
                return var1;
            }
        }

        return ㅤࣦࣵࣥ.length - 1;
    }

    public interface ㅤࣩࣶࣤ {
        ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ();

        void ㅤࣦࣵࣥ(UnaryOperator<ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ> var1);

        void ㅤࣺ࣬ࣾ();

        Component ㅤ࣮࣭ࣺ();

        Player ㅤࣦࣨࣻ();

        default boolean ㅤ࣯ࣴ࣪() {
            return false;
        }
    }

    record ㅤ࣯ࣩࣥ(int color) implements IGuiTexture {
        ㅤ࣯ࣩࣥ(int color) {
            this.color = color;
        }

        @OnlyIn(Dist.CLIENT)
        public void draw(GuiGraphics var1, int var2, int var3, float var4, float var5, int var6, int var7) {
            UIDraw.lamp(var1, (int)var4, (int)var5, Math.min(var6, var7), 0xFF000000 | this.color);
        }
    }

    record ㅤࣩࣸࣻ(ChatFormatting format, String label) {
        ㅤࣩࣸࣻ(ChatFormatting format, String label) {
            this.format = format;
            this.label = label;
        }
    }
}
