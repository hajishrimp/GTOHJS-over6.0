package com.gtolib;

import appeng.api.stacks.AEFluidKey;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import com.gtolib.utils.RegistriesUtils;
import java.util.Iterator;
import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.HoverEvent;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.ClickEvent.Action;

public final class ㅤ࣯ࣣ࣫ {
    public static Component ㅤࣦࣵࣥ(List<List<AEKey>> var0) {
        MutableComponent var1;
        ㅤࣦࣵࣥ(var1 = ㅤࣦࣵࣥ(var0.size()), var0);
        ㅤࣦࣵࣥ(var1, var0.size());
        return var1;
    }

    private static MutableComponent ㅤࣦࣵࣥ(int var0) {
        return Component.translatable("gtocore.ae.appeng.crafting.cycle_error.main")
            .withStyle(new ChatFormatting[]{ChatFormatting.RED, ChatFormatting.BOLD})
            .append(Component.translatable("gtocore.ae.appeng.crafting.cycle_error.count", new Object[]{var0}).withStyle(ChatFormatting.YELLOW));
    }

    private static void ㅤࣦࣵࣥ(MutableComponent var0, List<List<AEKey>> var1) {
        int var2 = Math.min(var1.size(), 5);

        for (int var3 = 0; var3 < var2; var3++) {
            List var4 = (List)var1.get(var3);
            ㅤࣦࣵࣥ(var0, var4, var3 + 1);
        }

        if (var1.size() > 5) {
            var0.append(
                Component.translatable("gtocore.ae.appeng.crafting.cycle_error.more_cycles", new Object[]{var1.size() - 5}).withStyle(ChatFormatting.GRAY)
            );
        }
    }

    private static void ㅤࣦࣵࣥ(MutableComponent var0, List<AEKey> var1, int var2) {
        var0.append(Component.translatable("gtocore.ae.appeng.crafting.cycle_error.cycle_number", new Object[]{var2}).withStyle(ChatFormatting.AQUA));
        Iterator var4 = var1.iterator();

        while (var4.hasNext()) {
            MutableComponent var3 = ㅤࣦࣵࣥ((AEKey)var4.next());
            var0.append(Component.translatable("gtocore.ae.appeng.crafting.cycle_error.indent")).append(var3);
        }

        if (!var1.isEmpty()) {
            MutableComponent var5 = ㅤࣦࣵࣥ((AEKey)var1.get(0));
            var0.append(Component.translatable("gtocore.ae.appeng.crafting.cycle_error.indent")).append(var5);
        }
    }

    private static void ㅤࣦࣵࣥ(MutableComponent var0, int var1) {
        var0.append(Component.translatable("gtocore.ae.appeng.crafting.cycle_error.footer").withStyle(ChatFormatting.RED))
            .append(
                Component.translatable("gtocore.ae.appeng.crafting.cycle_error.click_instruction")
                    .withStyle(new ChatFormatting[]{ChatFormatting.GRAY, ChatFormatting.ITALIC})
            );
    }

    private static MutableComponent ㅤࣦࣵࣥ(AEKey var0) {
        String var1 = ㅤࣺ࣬ࣾ(var0);
        String var2 = ㅤ࣮࣭ࣺ(var0);
        return Component.translatable("gtocore.ae.appeng.crafting.cycle_error.item_prefix")
            .withStyle(ChatFormatting.GRAY)
            .append(ㅤࣦࣵࣥ(var1))
            .append(Component.translatable("gtocore.ae.appeng.crafting.cycle_error.bracket_open").withStyle(ChatFormatting.GRAY))
            .append(ㅤࣺ࣬ࣾ(var2))
            .append(Component.translatable("gtocore.ae.appeng.crafting.cycle_error.bracket_close").withStyle(ChatFormatting.GRAY));
    }

    private static MutableComponent ㅤࣦࣵࣥ(String var0) {
        return Component.literal(var0)
            .withStyle(ChatFormatting.YELLOW)
            .withStyle(
                Style.EMPTY
                    .withClickEvent(new ClickEvent(Action.COPY_TO_CLIPBOARD, var0))
                    .withHoverEvent(
                        new HoverEvent(
                            net.minecraft.network.chat.HoverEvent.Action.SHOW_TEXT,
                            Component.translatable("gtocore.ae.appeng.crafting.cycle_error.click_to_copy", new Object[]{var0}).withStyle(ChatFormatting.GREEN)
                        )
                    )
            );
    }

    private static MutableComponent ㅤࣺ࣬ࣾ(String var0) {
        return Component.literal(var0)
            .withStyle(ChatFormatting.WHITE)
            .withStyle(
                Style.EMPTY
                    .withClickEvent(new ClickEvent(Action.COPY_TO_CLIPBOARD, var0))
                    .withHoverEvent(
                        new HoverEvent(
                            net.minecraft.network.chat.HoverEvent.Action.SHOW_TEXT,
                            Component.translatable("gtocore.ae.appeng.crafting.cycle_error.click_to_copy", new Object[]{var0}).withStyle(ChatFormatting.GREEN)
                        )
                    )
            );
    }

    private static String ㅤࣺ࣬ࣾ(AEKey var0) {
        if (var0 instanceof AEItemKey) {
            AEItemKey var2;
            return RegistriesUtils.ㅤࣦࣵࣥ((var2 = (AEItemKey)var0).getItem());
        } else {
            AEFluidKey var1;
            return var0 instanceof AEFluidKey ? RegistriesUtils.ㅤࣦࣵࣥ((var1 = (AEFluidKey)var0).getFluid()) : var0.toString();
        }
    }

    private static String ㅤ࣮࣭ࣺ(AEKey var0) {
        try {
            if (var0 instanceof AEItemKey) {
                AEItemKey var3;
                return (var3 = (AEItemKey)var0).getItem().getName(var3.toStack()).getString();
            } else {
                AEFluidKey var1;
                return var0 instanceof AEFluidKey
                    ? (var1 = (AEFluidKey)var0).getFluid().getFluidType().getDescription().getString()
                    : var0.getDisplayName().getString();
            }
        } catch (Exception var2) {
            return ㅤࣺ࣬ࣾ(var0);
        }
    }
}
