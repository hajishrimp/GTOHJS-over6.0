package com.gtolib.monitor.client;

import com.gtolib.ㅤࣩ࣯ࣴ;
import com.gtolib.ㅤ࣬ࣷࣾ;
import com.gtolib.ㅤ࣮ࣼࣻ;
import java.time.LocalTime;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public final class InfoReadouts {
    public static final ㅤ࣮ࣼࣻ FPS = new InfoReadouts.ㅤ࣯ࣩࣥ();
    public static final ㅤ࣮ࣼࣻ CLOCK = new InfoReadouts.ㅤࣩࣸࣻ();
    public static final ㅤ࣮ࣼࣻ RENDERED = new InfoReadouts.ㅤࣩࣶࣤ();
    private static final long ㅤࣦࣨࣻ = 500L;

    private InfoReadouts() {
    }

    static ㅤ࣬ࣷࣾ ㅤࣦࣵࣥ(Component var0, Component var1) {
        return new ㅤ࣬ࣷࣾ.ㅤ࣮ࣤ࣪(ㅤࣩ࣯ࣴ.ㅤࣦࣵࣥ(var0, var1), null);
    }

    static final class ㅤࣩࣶࣤ implements ㅤ࣮ࣼࣻ {
        private static final Component ㅤࣦࣵࣥ = Component.translatable("gtocore.monitor.readout.rendered");
        private long ㅤࣺ࣬ࣾ;
        private int ㅤ࣮࣭ࣺ = -1;
        private int ㅤࣦࣨࣻ = -1;
        private ㅤ࣬ࣷࣾ ㅤ࣯ࣴ࣪ = InfoReadouts.ㅤࣦࣵࣥ(ㅤࣦࣵࣥ, Component.empty());

        @Override
        public ㅤ࣬ࣷࣾ ㅤࣺ࣬ࣾ() {
            long var1;
            if ((var1 = System.currentTimeMillis()) - this.ㅤࣺ࣬ࣾ < 500L) {
                return this.ㅤ࣯ࣴ࣪;
            }

            this.ㅤࣺ࣬ࣾ = var1;
            String var5;
            int var2 = (var5 = Minecraft.getInstance().levelRenderer.getEntityStatistics()).indexOf(47);
            int var3 = var5.indexOf(44);
            if (var5.startsWith("E: ") && var2 >= 0 && var3 >= var2) {
                int var4 = ㅤࣦࣵࣥ(var5.substring(3, var2));
                int var6 = ㅤࣦࣵࣥ(var5.substring(var2 + 1, var3));
                if (var4 != this.ㅤ࣮࣭ࣺ || var6 != this.ㅤࣦࣨࣻ) {
                    this.ㅤ࣮࣭ࣺ = var4;
                    this.ㅤࣦࣨࣻ = var6;
                    this.ㅤ࣯ࣴ࣪ = InfoReadouts.ㅤࣦࣵࣥ(ㅤࣦࣵࣥ, Component.literal(var4 + " / " + var6));
                }

                return this.ㅤ࣯ࣴ࣪;
            } else {
                return this.ㅤ࣯ࣴ࣪;
            }
        }

        private static int ㅤࣦࣵࣥ(String var0) {
            try {
                return Integer.parseInt(var0.trim());
            } catch (NumberFormatException var1) {
                return 0;
            }
        }
    }

    static final class ㅤ࣯ࣩࣥ implements ㅤ࣮ࣼࣻ {
        private static final Component ㅤࣦࣵࣥ = Component.translatable("gtocore.monitor.readout.fps");
        private int ㅤࣺ࣬ࣾ = -1;
        private ㅤ࣬ࣷࣾ ㅤ࣮࣭ࣺ = InfoReadouts.ㅤࣦࣵࣥ(ㅤࣦࣵࣥ, Component.empty());

        @Override
        public ㅤ࣬ࣷࣾ ㅤࣺ࣬ࣾ() {
            int var1;
            if ((var1 = Minecraft.getInstance().getFps()) != this.ㅤࣺ࣬ࣾ) {
                this.ㅤࣺ࣬ࣾ = var1;
                this.ㅤ࣮࣭ࣺ = InfoReadouts.ㅤࣦࣵࣥ(ㅤࣦࣵࣥ, Component.literal(String.valueOf(var1)));
            }

            return this.ㅤ࣮࣭ࣺ;
        }
    }

    static final class ㅤࣩࣸࣻ implements ㅤ࣮ࣼࣻ {
        private static final Component ㅤࣦࣵࣥ = Component.translatable("gtocore.monitor.readout.clock");
        private long ㅤࣺ࣬ࣾ = -9223372036854775808L;
        private ㅤ࣬ࣷࣾ ㅤ࣮࣭ࣺ = InfoReadouts.ㅤࣦࣵࣥ(ㅤࣦࣵࣥ, Component.empty());

        @Override
        public ㅤ࣬ࣷࣾ ㅤࣺ࣬ࣾ() {
            long var1;
            if ((var1 = System.currentTimeMillis() / 60000L) != this.ㅤࣺ࣬ࣾ) {
                this.ㅤࣺ࣬ࣾ = var1;
                LocalTime var3 = LocalTime.now();
                this.ㅤ࣮࣭ࣺ = InfoReadouts.ㅤࣦࣵࣥ(ㅤࣦࣵࣥ, Component.literal(String.format("%02d:%02d", var3.getHour(), var3.getMinute())));
            }

            return this.ㅤ࣮࣭ࣺ;
        }
    }
}
