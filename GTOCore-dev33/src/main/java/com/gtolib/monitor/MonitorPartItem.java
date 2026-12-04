package com.gtolib.monitor;

import com.gregtechceu.gtceu.api.tooltip.TipSpec;
import com.gregtechceu.gtceu.api.tooltip.Tips;
import com.gtolib.ㅤࣩࣼࣸ;
import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

public class MonitorPartItem extends Item {
    private static final Component ㅤࣺ࣬ࣾ = Component.translatable("gtocore.monitor.tip.key.wrench");
    private static final Component ㅤ࣮࣭ࣺ = Component.translatable("gtocore.monitor.tip.remove_panel");
    private static final Component ㅤࣦࣨࣻ = Component.translatable("gtocore.monitor.tip.data.link");
    private static final Component ㅤ࣯ࣴ࣪ = Component.translatable("gtocore.monitor.tip.place_facing");
    public static final Component ㅤࣦࣵࣥ = Component.translatable("gtocore.monitor.tip.series").withStyle(ChatFormatting.AQUA);
    private static final TipSpec ㅤࣱࣳࣥ = TipSpec.builder()
        .summary(ㅤࣦࣵࣥ)
        .summary(Component.translatable("gtocore.monitor.tip.display"))
        .lines(
            var0 -> var0.feature(Component.translatable("gtocore.monitor.tip.display.screen"))
                .feature(Component.translatable("gtocore.monitor.tip.display.builtin"))
                .feature(Component.translatable("gtocore.monitor.tip.display.data"))
                .rightClick(Tips.keyAction(Component.translatable("gtocore.monitor.tip.key.widget"), Component.translatable("gtocore.monitor.tip.operate")))
                .rightClick(Tips.keyAction(Component.translatable("gtocore.monitor.tip.key.screen"), Component.translatable("gtocore.monitor.tip.open_editor")))
                .rightClick(Tips.keyAction(ㅤࣺ࣬ࣾ, ㅤ࣮࣭ࣺ))
        )
        .details(
            Component.translatable("gtocore.monitor.tip.editor"),
            var0 -> var0.leftClick(
                    Tips.keyAction(Component.translatable("gtocore.monitor.tip.key.click_card"), Component.translatable("gtocore.monitor.tip.select"))
                )
                .leftClick(Tips.keyAction(Component.translatable("gtocore.monitor.tip.key.drag_card"), Component.translatable("gtocore.monitor.tip.move")))
                .leftClick(Tips.keyAction(Component.translatable("gtocore.monitor.tip.key.drag_handle"), Component.translatable("gtocore.monitor.tip.resize")))
                .leftClick(Tips.keyAction(Component.translatable("gtocore.monitor.tip.key.drag_library"), Component.translatable("gtocore.monitor.tip.create")))
                .rightClick(Tips.keyAction(Component.translatable("gtocore.monitor.tip.key.pan"), Component.translatable("gtocore.monitor.tip.pan")))
                .control(Tips.keyAction(Component.translatable("gtocore.monitor.tip.key.delete"), Component.translatable("gtocore.monitor.tip.delete")))
                .control(Tips.keyAction(Component.translatable("gtocore.monitor.tip.key.undo"), Component.translatable("gtocore.monitor.tip.undo")))
        )
        .build();
    private final byte ㅤࣥࣼࣷ;
    @Nullable
    private final MonitorPanelType ㅤࣹࣳࣷ;
    private final TipSpec ㅤࣲ࣯ࣣ;

    public static int ㅤࣦࣵࣥ(ItemStack var0, int var1) {
        return var1 == 2 ? -10065036 : -1;
    }

    public MonitorPartItem(Properties var1, byte var2, @Nullable MonitorPanelType var3) {
        super(var1);
        this.ㅤࣥࣼࣷ = var2;
        this.ㅤࣹࣳࣷ = var3;
        this.ㅤࣲ࣯ࣣ = var3 == null ? ㅤࣱࣳࣥ : var3.tips();
    }

    public static TipSpec dataTips(Component var0, Component var1, Component var2, Component... var3) {
        return TipSpec.builder()
            .summary(ㅤࣦࣵࣥ)
            .summary(var0)
            .lines(
                var3x -> {
                    var3x.feature(var1);
                    Component[] var6 = var3;
                    int var7 = var3.length;

                    for (int var4 = 0; var4 < var7; var4++) {
                        Component var5 = var6[var4];
                        var3x.feature(var5);
                    }

                    var3x.feature(ㅤࣦࣨࣻ)
                        .rightClick(
                            Tips.keyAction(
                                Component.translatable("gtocore.monitor.tip.key.control"), Component.translatable("gtocore.monitor.tip.open_control")
                            )
                        )
                        .rightClick(Tips.keyAction(var2, ㅤ࣯ࣴ࣪))
                        .rightClick(Tips.keyAction(ㅤࣺ࣬ࣾ, ㅤ࣮࣭ࣺ));
                }
            )
            .build();
    }

    public byte ㅤࣦࣵࣥ() {
        return this.ㅤࣥࣼࣷ;
    }

    @Nullable
    public MonitorPanelType ㅤࣺ࣬ࣾ() {
        return this.ㅤࣹࣳࣷ;
    }

    public InteractionResult useOn(UseOnContext var1) {
        return ㅤࣩࣼࣸ.ㅤࣦࣵࣥ(var1, this);
    }

    public void appendHoverText(ItemStack var1, @Nullable Level var2, List<Component> var3, TooltipFlag var4) {
        var3.addAll(this.ㅤࣲ࣯ࣣ.get());
    }
}
