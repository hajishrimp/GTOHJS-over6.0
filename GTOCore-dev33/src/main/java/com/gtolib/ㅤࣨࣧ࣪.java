package com.gtolib;

import com.gregtechceu.gtceu.uipro.UIElement;
import com.gregtechceu.gtceu.uipro.elements.ButtonGroup;
import com.gregtechceu.gtceu.uipro.elements.Form;
import com.gregtechceu.gtceu.uipro.elements.NumberField;
import com.gregtechceu.gtceu.uipro.elements.ServerList;
import com.gregtechceu.gtceu.uipro.elements.Switch;
import com.gregtechceu.gtceu.uipro.elements.TextLine;
import com.gregtechceu.gtceu.uipro.styletemplate.UITheme;
import com.gregtechceu.gtceu.uipro.window.Popup;
import com.gto.datasynclib.datastream.codec.ByteBufCodecs;
import com.gtocore.api.electrochemistry.ElectrolyteType;
import com.gtocore.api.electrochemistry.HalfReaction;
import com.gtocore.api.electrochemistry.IonAmount;
import com.gtocore.api.electrochemistry.IonDefinition;
import com.gtocore.api.electrochemistry.Ions;
import com.lowdragmc.lowdraglib.gui.widget.Widget;
import it.unimi.dsi.fastutil.objects.Reference2LongOpenHashMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.Nullable;

final class ㅤࣨࣧ࣪ {
    private static final ElectrolyteType[] ㅤ࣯ࣴ࣪ = ElectrolyteType.values();
    private static final Component ㅤࣱࣳࣥ = Component.literal("\u7535\u5316\u5b66\u534a\u53cd\u5e94");
    private static final String ㅤࣥࣼࣷ = "\u8bf7\u9009\u62e9\u7535\u89e3\u8d28\u4f53\u7cfb";
    private static final String ㅤࣹࣳࣷ = "\u534a\u53cd\u5e94\u7684\u51c0\u8f6c\u79fb\u7535\u8377\u4e0d\u80fd\u4e3a 0";
    private static final String ㅤࣲ࣯ࣣ = "\u79bb\u5b50\u6570\u91cf\u6216\u534a\u53cd\u5e94\u7535\u8377\u6ea2\u51fa";
    private static final Component ㅤࣲࣦࣻ = Component.literal("\u8bf7\u9009\u62e9\u7535\u89e3\u8d28\u4f53\u7cfb");
    private static final Component ㅤ࣭ࣤࣳ = Component.literal("\u534a\u53cd\u5e94\u7684\u51c0\u8f6c\u79fb\u7535\u8377\u4e0d\u80fd\u4e3a 0");
    private static final Component ㅤࣰࣥࣳ = Component.literal("\u79bb\u5b50\u6570\u91cf\u6216\u534a\u53cd\u5e94\u7535\u8377\u6ea2\u51fa");
    static final Component ㅤ࣭ࣩࣶ = Component.literal("\u4ece EMI \u62d6\u5165\u79bb\u5b50");
    final ArrayList<ㅤࣨࣧ࣪.ㅤࣩࣸࣻ> ㅤࣦࣵࣥ = new ArrayList<>(4);
    private final ArrayList<Integer> ㅤࣹࣦ࣪ = new ArrayList<>(4);
    private final Reference2LongOpenHashMap<IonDefinition> ㅤࣲࣶࣥ = new Reference2LongOpenHashMap(Ions.REGISTRY_KEY.values().size());
    private final Reference2LongOpenHashMap<IonDefinition> ㅤࣩࣴࣻ = new Reference2LongOpenHashMap(Ions.REGISTRY_KEY.values().size());
    private int ㅤ࣮ࣽࣨ;
    boolean ㅤࣺ࣬ࣾ;
    boolean ㅤ࣮࣭ࣺ;
    ElectrolyteType ㅤࣦࣨࣻ;
    private static final Component ㅤࣹ࣪ࣵ = Component.literal("\u6570\u91cf (mol)");

    ㅤࣨࣧ࣪() {
        this.ㅤࣦࣨࣻ();
    }

    void ㅤࣦࣵࣥ(@Nullable HalfReaction var1) {
        this.ㅤࣦࣵࣥ.clear();
        this.ㅤࣹࣦ࣪.clear();
        this.ㅤࣦࣨࣻ();
        this.ㅤࣺ࣬ࣾ = var1 != null;
        this.ㅤ࣮࣭ࣺ = var1 != null && var1.fuel();
        this.ㅤࣦࣨࣻ = var1 == null ? null : var1.electrolyteType();
        if (var1 != null) {
            for (IonAmount var3 : var1.ions()) {
                this.ㅤࣦࣵࣥ(var3, false);
            }

            for (IonAmount var5 : var1.requiredIons()) {
                this.ㅤࣦࣵࣥ(var5, true);
            }
        }
    }

    private void ㅤࣦࣵࣥ(IonAmount var1, boolean var2) {
        int var3 = this.ㅤࣦࣵࣥ.size() - 1;
        ㅤࣨࣧ࣪.ㅤࣩࣸࣻ var4;
        (var4 = this.ㅤࣦࣵࣥ.get(var3)).ㅤࣦࣨࣻ = var1.amount();
        var4.ㅤ࣯ࣴ࣪ = var2;
        this.ㅤࣦࣵࣥ(var3, var1.ion());
    }

    private void ㅤࣦࣨࣻ() {
        this.ㅤࣹࣦ࣪.add(this.ㅤࣦࣵࣥ.size());
        this.ㅤࣦࣵࣥ.add(new ㅤࣨࣧ࣪.ㅤࣩࣸࣻ());
        this.ㅤ࣮ࣽࣨ++;
    }

    private ㅤࣨࣧ࣪.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(int var1) {
        while (this.ㅤࣦࣵࣥ.size() <= var1) {
            this.ㅤࣦࣨࣻ();
        }

        return this.ㅤࣦࣵࣥ.get(var1);
    }

    void ㅤࣦࣵࣥ(int var1, @Nullable IonDefinition var2) {
        ㅤࣨࣧ࣪.ㅤࣩࣸࣻ var3;
        if ((var3 = this.ㅤࣦࣵࣥ.get(var1)).ㅤࣦࣵࣥ != var2) {
            var3.ㅤࣦࣵࣥ = var2;
            var3.ㅤࣺ࣬ࣾ = (Component)(var2 == null ? ㅤ࣭ࣩࣶ : Component.translatable(var2.translationKey()).append(" (" + var2.getSymbol() + ")"));
            var3.ㅤ࣮࣭ࣺ = var2 == null ? "" : "Ions." + var2.getName().toUpperCase(Locale.ROOT);
            if (var2 != null && var1 == this.ㅤࣦࣵࣥ.size() - 1 && this.ㅤࣦࣵࣥ.size() < 1024) {
                this.ㅤࣦࣨࣻ();
            }
        }
    }

    Popup ㅤࣦࣵࣥ() {
        return Popup.of(
            () -> ㅤࣱࣳࣥ,
            var1 -> {
                var1.addChild(ㅤࣱࣲ࣮.ㅤࣦࣵࣥ("\u6dfb\u52a0\u534a\u53cd\u5e94", Switch.of(() -> this.ㅤࣺ࣬ࣾ, var1x -> this.ㅤࣺ࣬ࣾ = var1x)));
                UIElement var2;
                (var2 = UIElement.column(-1).disabled(() -> !this.ㅤࣺ࣬ࣾ, null))
                    .addChildren(
                        new Widget[]{
                            TextLine.constant(-1, Component.literal("\u7535\u89e3\u8d28\u4f53\u7cfb")).bindClientColor(UITheme::panelText),
                            ButtonGroup.single(
                                ㅤ࣯ࣴ࣪.length + 1,
                                var0 -> (Component)(var0 == 0 ? ㅤࣲࣦࣻ : Component.translatable(ㅤ࣯ࣴ࣪[var0 - 1].translationKey())),
                                () -> this.ㅤࣦࣨࣻ == null ? 0 : this.ㅤࣦࣨࣻ.ordinal() + 1,
                                var1x -> this.ㅤࣦࣨࣻ = var1x == 0 ? null : ㅤ࣯ࣴ࣪[var1x - 1]
                            ),
                            ㅤࣱࣲ࣮.ㅤࣦࣵࣥ("\u71c3\u6599\u534a\u53cd\u5e94", Switch.of(() -> this.ㅤ࣮࣭ࣺ, var1x -> this.ㅤ࣮࣭ࣺ = var1x)),
                            TextLine.constant(-1, Component.literal("EMI \u62d6\u5165\u79bb\u5b50\uff1b\u4e2d\u952e\u6e05\u7a7a\u69fd\u4f4d")),
                            TextLine.constant(-1, Component.literal("\u6570\u91cf\u5355\u4f4d\uff1amol\uff1b0 \u8868\u793a\u4e0d\u6dfb\u52a0")),
                            TextLine.constant(-1, Component.literal("\u6d88\u8017\u79bb\u5b50\u7531\u53e6\u4e00\u534a\u53cd\u5e94\u7ecf\u819c\u4f9b\u7ed9")),
                            ServerList.of(ByteBufCodecs.VAR_INT, () -> this.ㅤࣹࣦ࣪, this::ㅤࣺ࣬ࣾ).version(() -> this.ㅤ࣮ࣽࣨ)
                        }
                    );
                var1.addChildren(new Widget[]{var2, TextLine.of(-1, this::ㅤ࣯ࣴ࣪)});
            }
        );
    }

    private UIElement ㅤࣺ࣬ࣾ(int var1) {
        ㅤࣨࣧ࣪.ㅤࣩࣸࣻ var2 = this.ㅤࣦࣵࣥ(var1);
        UIElement var3;
        (var3 = UIElement.column(-1).layout(var0 -> var0.gapAll(2.0F)).disabled(() -> var2.ㅤࣦࣵࣥ == null, null))
            .addChildren(
                new Widget[]{
                    ButtonGroup.single(
                            2, var0 -> Component.literal(var0 == 0 ? "\u4ea7\u51fa" : "\u6d88\u8017"), () -> var2.ㅤ࣯ࣴ࣪ ? 1 : 0, var1x -> var2.ㅤ࣯ࣴ࣪ = var1x == 1
                        )
                        .horizontal(),
                    Form.inlineNumberRow(ㅤࣹ࣪ࣵ, NumberField.ofLong(-1, () -> var2.ㅤࣦࣨࣻ, var1x -> var2.ㅤࣦࣨࣻ = var1x, 0L, 9223372036854775807L), new Component[0])
                }
            );
        return UIElement.section()
            .addChildren(
                new Widget[]{
                    UIElement.centeredRow(18)
                        .addChildren(
                            new Widget[]{
                                new ㅤࣱࣷࣴ(this, var1, var2), TextLine.of(0, () -> var2.ㅤࣺ࣬ࣾ).bindClientColor(UITheme::panelText).layout(var0 -> var0.flex(1.0F))
                            }
                        ),
                    var3
                }
            );
    }

    private Component ㅤ࣯ࣴ࣪() {
        switch (this.ㅤࣺ࣬ࣾ()) {
            case "\u8bf7\u9009\u62e9\u7535\u89e3\u8d28\u4f53\u7cfb":
                return ㅤࣲࣦࣻ;
            case "\u534a\u53cd\u5e94\u7684\u51c0\u8f6c\u79fb\u7535\u8377\u4e0d\u80fd\u4e3a 0":
                return ㅤ࣭ࣤࣳ;
            case "\u79bb\u5b50\u6570\u91cf\u6216\u534a\u53cd\u5e94\u7535\u8377\u6ea2\u51fa":
                return ㅤࣰࣥࣳ;
            default:
                return Component.empty();
        }
    }

    String ㅤࣺ࣬ࣾ() {
        if (!this.ㅤࣺ࣬ࣾ) {
            return "";
        }

        if (this.ㅤࣦࣨࣻ == null) {
            return "\u8bf7\u9009\u62e9\u7535\u89e3\u8d28\u4f53\u7cfb";
        }

        long var1 = 0L;
        this.ㅤࣲࣶࣥ.clear();
        this.ㅤࣩࣴࣻ.clear();

        try {
            Iterator var3 = this.ㅤࣦࣵࣥ.iterator();

            while (var3.hasNext()) {
                ㅤࣨࣧ࣪.ㅤࣩࣸࣻ var4;
                if ((var4 = (ㅤࣨࣧ࣪.ㅤࣩࣸࣻ)var3.next()).ㅤࣦࣵࣥ != null && !var4.ㅤ࣯ࣴ࣪ && var4.ㅤࣦࣨࣻ != 0L) {
                    this.ㅤࣲࣶࣥ.put(var4.ㅤࣦࣵࣥ, Math.addExact(this.ㅤࣲࣶࣥ.getLong(var4.ㅤࣦࣵࣥ), var4.ㅤࣦࣨࣻ));
                    var1 = Math.addExact(var1, Math.multiplyExact(var4.ㅤࣦࣨࣻ, var4.ㅤࣦࣵࣥ.getCharge()));
                }
            }

            var3 = this.ㅤࣦࣵࣥ.iterator();

            while (var3.hasNext()) {
                ㅤࣨࣧ࣪.ㅤࣩࣸࣻ var7;
                if ((var7 = (ㅤࣨࣧ࣪.ㅤࣩࣸࣻ)var3.next()).ㅤࣦࣵࣥ != null && var7.ㅤ࣯ࣴ࣪ && var7.ㅤࣦࣨࣻ != 0L) {
                    this.ㅤࣩࣴࣻ.put(var7.ㅤࣦࣵࣥ, Math.addExact(this.ㅤࣩࣴࣻ.getLong(var7.ㅤࣦࣵࣥ), var7.ㅤࣦࣨࣻ));
                    var1 = Math.subtractExact(var1, Math.multiplyExact(var7.ㅤࣦࣨࣻ, var7.ㅤࣦࣵࣥ.getCharge()));
                }
            }
        } catch (ArithmeticException var5) {
            return "\u79bb\u5b50\u6570\u91cf\u6216\u534a\u53cd\u5e94\u7535\u8377\u6ea2\u51fa";
        }

        return var1 == 0L ? "\u534a\u53cd\u5e94\u7684\u51c0\u8f6c\u79fb\u7535\u8377\u4e0d\u80fd\u4e3a 0" : "";
    }

    void ㅤࣦࣵࣥ(StringBuilder var1, String var2, String var3) {
        var1.append('\n');
        var1.append(var2);
        if (var3.indexOf(58) >= 0) {
            var1.append(".recipeBuilder(new ResourceLocation(").append(ㅤࣱࣲ࣮.ㅤࣺ࣬ࣾ(var3)).append("))");
        } else {
            var1.append(".builder(").append(ㅤࣱࣲ࣮.ㅤࣺ࣬ࣾ(var3)).append(')');
        }

        if (this.ㅤࣺ࣬ࣾ) {
            var1.append("\n.halfReaction(\nHalfReaction.builder(ElectrolyteType.").append(this.ㅤࣦࣨࣻ.name()).append(')');
            this.ㅤࣦࣵࣥ(var1, false);
            this.ㅤࣦࣵࣥ(var1, true);
            if (this.ㅤ࣮࣭ࣺ) {
                var1.append("\n.fuel(true)");
            }

            var1.append("\n.build())");
        }

        var1.append('\n');
    }

    @Nullable
    HalfReaction ㅤ࣮࣭ࣺ() {
        if (!this.ㅤࣺ࣬ࣾ) {
            return null;
        }

        ArrayList var1 = new ArrayList(this.ㅤࣦࣵࣥ.size());
        ArrayList var2 = new ArrayList(this.ㅤࣦࣵࣥ.size());
        Iterator var3 = this.ㅤࣦࣵࣥ.iterator();

        while (var3.hasNext()) {
            ㅤࣨࣧ࣪.ㅤࣩࣸࣻ var4;
            if ((var4 = (ㅤࣨࣧ࣪.ㅤࣩࣸࣻ)var3.next()).ㅤࣦࣵࣥ != null && var4.ㅤࣦࣨࣻ != 0L) {
                IonAmount var5 = new IonAmount(var4.ㅤࣦࣵࣥ, var4.ㅤࣦࣨࣻ);
                if (var4.ㅤ࣯ࣴ࣪) {
                    var2.add(var5);
                } else {
                    var1.add(var5);
                }
            }
        }

        return HalfReaction.builder(this.ㅤࣦࣨࣻ).fuel(this.ㅤ࣮࣭ࣺ).ions(var1.toArray(IonAmount[]::new)).requiredIons(var2.toArray(IonAmount[]::new)).build();
    }

    private void ㅤࣦࣵࣥ(StringBuilder var1, boolean var2) {
        boolean var3 = true;
        Iterator var4 = this.ㅤࣦࣵࣥ.iterator();

        while (var4.hasNext()) {
            ㅤࣨࣧ࣪.ㅤࣩࣸࣻ var5;
            long var6 = (var5 = (ㅤࣨࣧ࣪.ㅤࣩࣸࣻ)var4.next()).ㅤࣦࣨࣻ;
            if (var5.ㅤࣦࣵࣥ != null && var5.ㅤ࣯ࣴ࣪ == var2 && var6 != 0L) {
                if (var3) {
                    var1.append(var2 ? "\n.requiredIons(" : "\n.ions(");
                    var3 = false;
                } else {
                    var1.append(", ");
                }

                var1.append("new IonAmount(").append(var5.ㅤ࣮࣭ࣺ).append(", ").append(var6).append("L)");
            }
        }

        if (!var3) {
            var1.append(')');
        }
    }

    static final class ㅤࣩࣸࣻ {
        @Nullable
        IonDefinition ㅤࣦࣵࣥ;
        Component ㅤࣺ࣬ࣾ = ㅤࣨࣧ࣪.ㅤ࣭ࣩࣶ;
        String ㅤ࣮࣭ࣺ = "";
        long ㅤࣦࣨࣻ = 1L;
        boolean ㅤ࣯ࣴ࣪;
    }
}
