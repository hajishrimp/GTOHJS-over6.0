package com.gtolib;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import org.jetbrains.annotations.Nullable;

public enum ㅤࣺࣸࣽ {
    ORIGINAL(1),
    DOUBLE(2),
    QUADRUPLE(4),
    OCTUPLE(8),
    SIXTEEN(16),
    THIRTY_TWO(32),
    SIXTY_FOUR(64);

    public final int scale;
    public final Component label;
    public final Component tooltip;
    @Nullable
    public final Component warning;

    ㅤࣺࣸࣽ(int var3) {
        this.scale = var3;
        MutableComponent var4 = Component.translatable(var3 == 1 ? "gtocore.drone.capture_original" : "gtocore.drone.capture_scale", new Object[]{var3});
        this.warning = var3 >= 4
            ? Component.translatable("gtocore.drone.capture_warning", new Object[]{var3, var3 * var3}).withStyle(ChatFormatting.YELLOW)
            : null;
        if (this.warning != null) {
            var4.withStyle(ChatFormatting.YELLOW);
        }

        this.label = var4;
        MutableComponent var5 = Component.translatable("gtocore.drone.capture_resolution")
            .append(": ")
            .append(var4)
            .append("\n")
            .append(Component.translatable("gtocore.drone.capture_resolution_info"));
        if (this.warning != null) {
            var5.append("\n").append(this.warning);
        }

        this.tooltip = var5;
    }

    public boolean ㅤࣦࣵࣥ(int var1, int var2, int var3, int var4) {
        long var5 = (long)var1 * this.scale;
        long var7 = (long)var2 * this.scale;
        return var5 > 0L && var7 > 0L && var5 <= var3 && var7 <= var4 && var5 * var7 <= 536870911L;
    }
}
