package com.gtolib.api.rule.client;

import com.gtolib.ㅤࣩ࣮ࣼ;
import com.gtolib.ㅤࣣ࣫ࣳ;
import com.gtolib.ㅤࣱࣾ࣫;
import com.gtolib.ㅤࣴࣧࣼ;
import com.gtolib.api.rule.RuleGroup;
import com.gtolib.api.rule.RuleManager;
import com.gtolib.api.rule.RulePreset;
import com.gtolib.api.rule.RuleRegistry;
import com.gtolib.api.rule.RuleSelection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.function.Consumer;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.ContainerObjectSelectionList;
import net.minecraft.client.gui.components.CycleButton;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.components.ContainerObjectSelectionList.Entry;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.narration.NarratableEntry;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.locale.Language;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.util.FormattedCharSequence;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class RulesScreen extends Screen {
    private static final int ㅤࣦࣵࣥ = 320;
    private static final int ㅤࣺ࣬ࣾ = 110;
    @Nullable
    private final Screen ㅤ࣮࣭ࣺ;
    @Nullable
    final RuleSelection ㅤࣦࣨࣻ;
    @Nullable
    private final ㅤࣱࣾ࣫ ㅤ࣯ࣴ࣪;
    @Nullable
    private final Consumer<RuleSelection> ㅤࣱࣳࣥ;
    private RulesScreen.ㅤ࣮ࣤ࣪ ㅤࣥࣼࣷ;
    private EditBox ㅤࣹࣳࣷ;
    private String ㅤࣲ࣯ࣣ = "";

    private RulesScreen(@Nullable Screen var1, @Nullable RuleSelection var2, @Nullable ㅤࣱࣾ࣫ var3, @Nullable Consumer<RuleSelection> var4) {
        super(Component.translatable(var2 != null ? "gtocore.rule.screen.title" : "gtocore.rule.screen.title_locked"));
        this.ㅤ࣮࣭ࣺ = var1;
        this.ㅤࣦࣨࣻ = var2;
        this.ㅤ࣯ࣴ࣪ = var3;
        this.ㅤࣱࣳࣥ = var4;
    }

    public static RulesScreen ㅤࣦࣵࣥ(@Nullable Screen var0, RuleSelection var1, Consumer<RuleSelection> var2) {
        return new RulesScreen(var0, var1.ㅤࣦࣵࣥ(), null, var2);
    }

    public static RulesScreen view(@Nullable Screen var0, ㅤࣱࣾ࣫ var1) {
        return new RulesScreen(var0, null, var1, null);
    }

    private boolean ㅤࣦࣵࣥ() {
        return this.ㅤࣦࣨࣻ != null;
    }

    boolean ㅤࣦࣵࣥ(ㅤࣣ࣫ࣳ<?> var1) {
        return this.ㅤࣦࣨࣻ != null && var1.ㅤ࣮࣭ࣺ(this.ㅤࣦࣨࣻ.ㅤࣺ࣬ࣾ());
    }

    private static boolean ㅤࣦࣵࣥ(RulePreset var0) {
        Iterator var1 = RuleRegistry.ㅤ࣮࣭ࣺ().iterator();

        while (var1.hasNext()) {
            if (((ㅤࣣ࣫ࣳ)var1.next()).ㅤ࣮࣭ࣺ(var0)) {
                return true;
            }
        }

        return false;
    }

    private RulePreset ㅤࣺ࣬ࣾ() {
        return this.ㅤࣦࣨࣻ != null ? this.ㅤࣦࣨࣻ.ㅤࣺ࣬ࣾ() : this.ㅤ࣯ࣴ࣪.ㅤࣦࣵࣥ();
    }

    Object ㅤࣺ࣬ࣾ(ㅤࣣ࣫ࣳ<?> var1) {
        return this.ㅤࣦࣨࣻ != null ? this.ㅤࣦࣨࣻ.ㅤࣦࣵࣥ(var1) : this.ㅤ࣯ࣴ࣪.ㅤࣦࣵࣥ(var1);
    }

    boolean ㅤ࣮࣭ࣺ(ㅤࣣ࣫ࣳ<?> var1) {
        return this.ㅤࣦࣨࣻ != null ? this.ㅤࣦࣨࣻ.ㅤࣺ࣬ࣾ(var1) : this.ㅤ࣯ࣴ࣪.ㅤ࣮࣭ࣺ(var1);
    }

    private int ㅤ࣮࣭ࣺ() {
        return this.ㅤࣦࣨࣻ != null ? this.ㅤࣦࣨࣻ.ㅤࣦࣨࣻ() : this.ㅤ࣯ࣴ࣪.ㅤ࣮࣭ࣺ();
    }

    static <T> MutableComponent ㅤࣦࣵࣥ(ㅤࣣ࣫ࣳ<T> var0, Object var1) {
        return var0.ㅤࣺ࣬ࣾ(var1);
    }

    static <T> String ㅤࣺ࣬ࣾ(ㅤࣣ࣫ࣳ<T> var0, Object var1) {
        return var0.ㅤࣦࣨࣻ(var1);
    }

    static <T> void ㅤࣦࣵࣥ(RuleSelection var0, ㅤࣣ࣫ࣳ<T> var1, Object var2) {
        var0.ㅤࣦࣵࣥ(var1, var2);
    }

    protected void init() {
        int var1 = this.width / 2;
        if (this.ㅤࣦࣵࣥ()) {
            boolean var2 = ㅤࣦࣵࣥ(this.ㅤࣦࣨࣻ.ㅤࣺ࣬ࣾ());
            this.addRenderableWidget(
                CycleButton.builder(RulePreset::ㅤ࣯ࣴ࣪)
                    .withValues(RulePreset.values())
                    .withInitialValue(this.ㅤࣦࣨࣻ.ㅤࣺ࣬ࣾ())
                    .create(var1 - 160, 24, var2 ? 155 : 320, 20, Component.translatable("selectWorld.gto_difficulty.no_suffix"), (var1x, var2x) -> {
                        this.ㅤࣦࣨࣻ.ㅤࣦࣵࣥ(var2x);
                        double var3 = this.ㅤࣥࣼࣷ.getScrollAmount();
                        this.rebuildWidgets();
                        this.ㅤࣥࣼࣷ.setScrollAmount(var3);
                    })
            );
            if (var2) {
                this.addRenderableWidget(Button.builder(Component.translatable("gtocore.rule.screen.reset_all"), var1x -> {
                    this.ㅤࣦࣨࣻ.ㅤ࣮࣭ࣺ();
                    this.ㅤࣥࣼࣷ.ㅤࣺ࣬ࣾ();
                }).bounds(var1 + 5, 24, 155, 20).build());
            }
        }

        this.ㅤࣹࣳࣷ = new EditBox(this.font, var1 - 160, 48, 320, 18, Component.translatable("gtocore.rule.screen.search"));
        this.ㅤࣹࣳࣷ.setHint(Component.translatable("gtocore.rule.screen.search").withStyle(ChatFormatting.GRAY));
        this.ㅤࣹࣳࣷ.setMaxLength(64);
        this.ㅤࣹࣳࣷ.setValue(this.ㅤࣲ࣯ࣣ);
        this.ㅤࣹࣳࣷ.setResponder(var1x -> {
            this.ㅤࣲ࣯ࣣ = var1x;
            this.ㅤࣥࣼࣷ.ㅤࣦࣵࣥ();
        });
        this.addRenderableWidget(this.ㅤࣹࣳࣷ);
        this.ㅤࣥࣼࣷ = new RulesScreen.ㅤ࣮ࣤ࣪(this.minecraft, this.width, this.height, 72, this.height - 52, 24);
        this.addWidget(this.ㅤࣥࣼࣷ);
        if (this.ㅤࣦࣵࣥ()) {
            this.addRenderableWidget(Button.builder(CommonComponents.GUI_DONE, var1x -> {
                this.ㅤࣱࣳࣥ.accept(this.ㅤࣦࣨࣻ.ㅤࣦࣵࣥ());
                this.minecraft.setScreen(this.ㅤ࣮࣭ࣺ);
            }).bounds(var1 - 160, this.height - 28, 155, 20).build());
            this.addRenderableWidget(Button.builder(CommonComponents.GUI_CANCEL, var1x -> this.onClose()).bounds(var1 + 5, this.height - 28, 155, 20).build());
        } else {
            this.addRenderableWidget(Button.builder(CommonComponents.GUI_DONE, var1x -> this.onClose()).bounds(var1 - 100, this.height - 28, 200, 20).build());
        }
    }

    public void onClose() {
        this.minecraft.setScreen(this.ㅤ࣮࣭ࣺ);
    }

    public void render(@NotNull GuiGraphics var1, int var2, int var3, float var4) {
        this.renderBackground(var1);
        this.ㅤࣥࣼࣷ.render(var1, var2, var3, var4);
        var1.drawCenteredString(this.font, this.title, this.width / 2, 8, 16777215);
        if (!this.ㅤࣦࣵࣥ()) {
            var1.drawCenteredString(
                this.font,
                Component.translatable("gtocore.rule.screen.preset", new Object[]{this.ㅤࣺ࣬ࣾ().ㅤ࣯ࣴ࣪().withStyle(this.ㅤࣺ࣬ࣾ().color)}),
                this.width / 2,
                30,
                16777215
            );
        }

        MutableComponent var5 = Component.empty();
        if (this.ㅤࣺ࣬ࣾ().ㅤࣦࣵࣥ()) {
            var5.append(Component.translatable("gtocore.rule.screen.custom_hint").withStyle(ChatFormatting.GRAY)).append("  ");
        }

        if (this.ㅤ࣮࣭ࣺ() > 0) {
            var5.append(Component.translatable("gtocore.rule.screen.changed", new Object[]{this.ㅤ࣮࣭ࣺ()}).withStyle(ChatFormatting.GRAY)).append("  ");
        }

        if (this.ㅤࣦࣵࣥ() && RuleManager.ㅤࣺ࣬ࣾ(this.ㅤࣦࣨࣻ)) {
            var5.append(Component.translatable("gtocore.rule.screen.restart").withStyle(ChatFormatting.YELLOW));
        }

        var1.drawCenteredString(this.font, var5, this.width / 2, this.height - 44, 16777215);
        super.render(var1, var2, var3, var4);
    }

    List<FormattedCharSequence> ㅤࣦࣨࣻ(ㅤࣣ࣫ࣳ<?> var1) {
        ArrayList var2;
        (var2 = new ArrayList()).add(var1.ㅤࣹࣳࣷ().withStyle(ChatFormatting.BOLD).getVisualOrderText());

        for (ㅤࣴࣧࣼ var4 : var1.ㅤࣱࣳࣥ) {
            var2.addAll(this.font.split(var4.ㅤࣦࣵࣥ().withStyle(ChatFormatting.GRAY), 280));
        }

        String var6 = ㅤࣺ࣬ࣾ(var1, this.ㅤࣺ࣬ࣾ(var1));
        Object[] var9 = new Object[]{var6, var6, var6, var6};

        for (ㅤࣴࣧࣼ var5 : var1.ㅤࣹࣳࣷ) {
            var2.addAll(this.font.split(var5.ㅤࣦࣵࣥ(var9).withStyle(ChatFormatting.GRAY), 280));
        }

        var2.addAll(
            this.font
                .split(
                    Component.translatable(
                            "gtocore.rule.defaults",
                            new Object[]{
                                ㅤࣦࣵࣥ(var1, var1.ㅤࣺ࣬ࣾ(RulePreset.EASY)), ㅤࣦࣵࣥ(var1, var1.ㅤࣺ࣬ࣾ(RulePreset.NORMAL)), ㅤࣦࣵࣥ(var1, var1.ㅤࣺ࣬ࣾ(RulePreset.EXPERT))
                            }
                        )
                        .withStyle(ChatFormatting.DARK_AQUA),
                    280
                )
        );
        if ((var6 = var1.ㅤ࣯ࣴ࣪()) != null) {
            var2.add(Component.translatable("gtocore.rule.range", new Object[]{var6}).withStyle(ChatFormatting.DARK_AQUA).getVisualOrderText());
        }

        if (!var1.ㅤ࣮࣭ࣺ(this.ㅤࣺ࣬ࣾ())) {
            var2.add(Component.translatable("gtocore.rule.follows_preset").withStyle(ChatFormatting.GRAY).getVisualOrderText());
        }

        var2.add(Component.literal(var1.ㅤ࣮࣭ࣺ).withStyle(ChatFormatting.DARK_GRAY).getVisualOrderText());
        return var2;
    }

    boolean ㅤ࣯ࣴ࣪(ㅤࣣ࣫ࣳ<?> var1) {
        if (this.ㅤࣲ࣯ࣣ.isBlank()) {
            return true;
        }

        String var2 = this.ㅤࣲ࣯ࣣ.trim().toLowerCase(Locale.ROOT);
        return var1.ㅤ࣮࣭ࣺ.toLowerCase(Locale.ROOT).contains(var2)
            || var1.ㅤࣹࣳࣷ().getString().toLowerCase(Locale.ROOT).contains(var2)
            || var1.ㅤ࣯ࣴ࣪.cn().contains(var2)
            || var1.ㅤ࣯ࣴ࣪.en().toLowerCase(Locale.ROOT).contains(var2);
    }

    final class ㅤ࣮ࣤ࣪ extends ContainerObjectSelectionList<RulesScreen.ㅤࣩࣸࣻ> {
        ㅤ࣮ࣤ࣪(Minecraft var2, int var3, int var4, int var5, int var6, int var7) {
            super(var2, var3, var4, var5, var6, var7);
            this.ㅤࣦࣵࣥ();
        }

        void ㅤࣦࣵࣥ() {
            this.clearEntries();
            this.setScrollAmount(0.0);

            for (RuleGroup var2 : RuleRegistry.ㅤࣦࣨࣻ()) {
                List var3;
                if (!(var3 = RuleRegistry.ㅤ࣮࣭ࣺ().stream().filter(var2x -> var2x.ㅤࣦࣨࣻ == var2 && RulesScreen.this.ㅤ࣯ࣴ࣪((ㅤࣣ࣫ࣳ<?>)var2x)).toList()).isEmpty()) {
                    this.addEntry(RulesScreen.this.new ㅤ࣯ࣩࣥ(var2));

                    for (ㅤࣣ࣫ࣳ var5 : var3) {
                        this.addEntry(RulesScreen.this.new ㅤࣩࣶࣤ(var5));
                    }
                }
            }
        }

        void ㅤࣺ࣬ࣾ() {
            Iterator var1 = this.children().iterator();

            while (var1.hasNext()) {
                RulesScreen.ㅤࣩࣸࣻ var2;
                if ((var2 = (RulesScreen.ㅤࣩࣸࣻ)var1.next()) instanceof RulesScreen.ㅤࣩࣶࣤ) {
                    RulesScreen.ㅤࣩࣶࣤ var3;
                    (var3 = (RulesScreen.ㅤࣩࣶࣤ)var2).ㅤࣦࣵࣥ();
                }
            }
        }

        public int getRowWidth() {
            return 320;
        }

        protected int getScrollbarPosition() {
            return this.width / 2 + 160 + 8;
        }
    }

    final class ㅤࣩࣶࣤ extends RulesScreen.ㅤࣩࣸࣻ {
        private final ㅤࣣ࣫ࣳ<?> ㅤࣺ࣬ࣾ;
        private final AbstractWidget ㅤ࣮࣭ࣺ;
        private Button ㅤࣦࣨࣻ;
        private boolean ㅤ࣯ࣴ࣪;

        ㅤࣩࣶࣤ(ㅤࣣ࣫ࣳ<?> var2) {
            this.ㅤࣺ࣬ࣾ = var2;
            if (var2.ㅤࣺ࣬ࣾ() != ㅤࣩ࣮ࣼ.BOOL && var2.ㅤࣺ࣬ࣾ() != ㅤࣩ࣮ࣼ.TIER) {
                EditBox var4;
                (var4 = new EditBox(RulesScreen.this.font, 0, 0, 110, 18, var2.ㅤࣹࣳࣷ())).setMaxLength(32);
                var4.setValue(RulesScreen.ㅤࣺ࣬ࣾ(var2, RulesScreen.this.ㅤࣺ࣬ࣾ(var2)));
                var4.setResponder(var3x -> {
                    if (!this.ㅤ࣯ࣴ࣪ && RulesScreen.this.ㅤࣦࣨࣻ != null) {
                        try {
                            RulesScreen.ㅤࣦࣵࣥ(RulesScreen.this.ㅤࣦࣨࣻ, var2, var2.ㅤࣺ࣬ࣾ(var3x));
                            var4.setTextColor(14737632);
                        } catch (RuntimeException var4x) {
                            var4.setTextColor(16733525);
                        }

                        this.ㅤࣦࣨࣻ.active = RulesScreen.this.ㅤ࣮࣭ࣺ(var2);
                    }
                });
                var4.setEditable(RulesScreen.this.ㅤࣦࣵࣥ(var2));
                this.ㅤ࣮࣭ࣺ = var4;
            } else {
                List var3 = var2.ㅤࣺ࣬ࣾ() == ㅤࣩ࣮ࣼ.BOOL ? List.of(Boolean.TRUE, Boolean.FALSE) : Arrays.asList(RulePreset.TIERS);
                this.ㅤ࣮࣭ࣺ = CycleButton.builder(var1x -> RulesScreen.ㅤࣦࣵࣥ(var2, var1x))
                    .withValues(var3)
                    .withInitialValue(RulesScreen.this.ㅤࣺ࣬ࣾ(var2))
                    .displayOnlyValue()
                    .create(0, 0, 110, 20, var2.ㅤࣹࣳࣷ(), (var2x, var3x) -> {
                        if (!this.ㅤ࣯ࣴ࣪ && RulesScreen.this.ㅤࣦࣨࣻ != null) {
                            RulesScreen.ㅤࣦࣵࣥ(RulesScreen.this.ㅤࣦࣨࣻ, var2, var3x);
                            this.ㅤࣦࣨࣻ.active = RulesScreen.this.ㅤ࣮࣭ࣺ(var2);
                        }
                    });
            }

            this.ㅤ࣮࣭ࣺ.active = RulesScreen.this.ㅤࣦࣵࣥ(var2);
            this.ㅤࣦࣨࣻ = Button.builder(Component.literal("\u21ba"), var2x -> {
                if (RulesScreen.this.ㅤࣦࣨࣻ != null) {
                    RulesScreen.this.ㅤࣦࣨࣻ.ㅤ࣮࣭ࣺ(var2);
                    this.ㅤࣦࣵࣥ();
                }
            }).bounds(0, 0, 20, 20).tooltip(Tooltip.create(Component.translatable("gtocore.rule.screen.reset"))).build();
            this.ㅤࣦࣨࣻ.active = RulesScreen.this.ㅤࣦࣵࣥ(var2) && RulesScreen.this.ㅤ࣮࣭ࣺ(var2);
        }

        void ㅤࣦࣵࣥ() {
            this.ㅤ࣯ࣴ࣪ = true;
            AbstractWidget var1 = this.ㅤ࣮࣭ࣺ;
            if (this.ㅤ࣮࣭ࣺ instanceof CycleButton) {
                CycleButton var2;
                ㅤࣦࣵࣥ(var2 = (CycleButton)var1, RulesScreen.this.ㅤࣺ࣬ࣾ(this.ㅤࣺ࣬ࣾ));
            } else {
                var1 = this.ㅤ࣮࣭ࣺ;
                if (this.ㅤ࣮࣭ࣺ instanceof EditBox) {
                    EditBox var4;
                    (var4 = (EditBox)var1).setValue(RulesScreen.ㅤࣺ࣬ࣾ(this.ㅤࣺ࣬ࣾ, RulesScreen.this.ㅤࣺ࣬ࣾ(this.ㅤࣺ࣬ࣾ)));
                    var4.setTextColor(14737632);
                }
            }

            this.ㅤ࣯ࣴ࣪ = false;
            this.ㅤࣦࣨࣻ.active = RulesScreen.this.ㅤࣦࣵࣥ(this.ㅤࣺ࣬ࣾ) && RulesScreen.this.ㅤ࣮࣭ࣺ(this.ㅤࣺ࣬ࣾ);
        }

        private static <T> void ㅤࣦࣵࣥ(CycleButton<T> var0, Object var1) {
            var0.setValue(var1);
        }

        public void render(@NotNull GuiGraphics var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, boolean var9, float var10) {
            MutableComponent var11 = this.ㅤࣺ࣬ࣾ.ㅤࣹࣳࣷ();
            if (RulesScreen.this.ㅤ࣮࣭ࣺ(this.ㅤࣺ࣬ࣾ)) {
                var11 = Component.literal("* ").withStyle(ChatFormatting.GOLD).append(var11.withStyle(ChatFormatting.WHITE));
            }

            var6 = var5 - 110 - 30;
            FormattedCharSequence var12 = Language.getInstance().getVisualOrder(RulesScreen.this.font.substrByWidth(var11, var6));
            var1.drawString(RulesScreen.this.font, var12, var4, var3 + 6, 16777215, false);
            this.ㅤ࣮࣭ࣺ.setX(var4 + var5 - 110 - 24);
            this.ㅤ࣮࣭ࣺ.setY(var3 + (this.ㅤ࣮࣭ࣺ instanceof EditBox ? 1 : 0));
            this.ㅤ࣮࣭ࣺ.render(var1, var7, var8, var10);
            if (RulesScreen.this.ㅤࣦࣵࣥ(this.ㅤࣺ࣬ࣾ)) {
                this.ㅤࣦࣨࣻ.setX(var4 + var5 - 20);
                this.ㅤࣦࣨࣻ.setY(var3);
                this.ㅤࣦࣨࣻ.render(var1, var7, var8, var10);
            }

            if (var7 >= var4 && var7 < var4 + var6 && var8 >= var3 && var8 < var3 + 20) {
                RulesScreen.this.setTooltipForNextRenderPass(RulesScreen.this.ㅤࣦࣨࣻ(this.ㅤࣺ࣬ࣾ));
            }
        }

        @NotNull
        public List<? extends GuiEventListener> children() {
            return RulesScreen.this.ㅤࣦࣵࣥ(this.ㅤࣺ࣬ࣾ) ? List.of(this.ㅤ࣮࣭ࣺ, this.ㅤࣦࣨࣻ) : List.of(this.ㅤ࣮࣭ࣺ);
        }

        @NotNull
        public List<? extends NarratableEntry> narratables() {
            return RulesScreen.this.ㅤࣦࣵࣥ(this.ㅤࣺ࣬ࣾ) ? List.of(this.ㅤ࣮࣭ࣺ, this.ㅤࣦࣨࣻ) : List.of(this.ㅤ࣮࣭ࣺ);
        }
    }

    final class ㅤ࣯ࣩࣥ extends RulesScreen.ㅤࣩࣸࣻ {
        private final Component ㅤࣺ࣬ࣾ;

        ㅤ࣯ࣩࣥ(RuleGroup var2) {
            this.ㅤࣺ࣬ࣾ = var2.name().ㅤࣦࣵࣥ().withStyle(new ChatFormatting[]{ChatFormatting.YELLOW, ChatFormatting.BOLD});
        }

        public void render(@NotNull GuiGraphics var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, boolean var9, float var10) {
            var1.drawCenteredString(RulesScreen.this.font, this.ㅤࣺ࣬ࣾ, var4 + var5 / 2, var3 + 8, 16777215);
        }

        @NotNull
        public List<? extends GuiEventListener> children() {
            return List.of();
        }

        @NotNull
        public List<? extends NarratableEntry> narratables() {
            return List.of();
        }
    }

    abstract static class ㅤࣩࣸࣻ extends Entry<RulesScreen.ㅤࣩࣸࣻ> {
    }
}
