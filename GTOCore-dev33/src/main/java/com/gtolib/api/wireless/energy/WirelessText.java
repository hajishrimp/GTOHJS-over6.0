package com.gtolib.api.wireless.energy;

import com.gregtechceu.gtceu.api.GTValues;
import com.gregtechceu.gtceu.api.tooltip.ElectricText;
import com.gregtechceu.gtceu.utils.GTUtil;
import com.gtolib.api.annotation.DataGeneratorScanned;
import com.gtolib.api.annotation.language.RegisterLanguage;
import com.gtolib.api.data.Dimension;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

@DataGeneratorScanned
public final class WirelessText {
    @RegisterLanguage(cn = "\u65e0\u8986\u76d6", en = "No coverage")
    public static final String ㅤࣦࣵࣥ = "gtocore.wireless_energy.no_coverage";
    @RegisterLanguage(cn = "\u672c\u5730 %s", en = "Local %s")
    public static final String ㅤࣺ࣬ࣾ = "gtocore.wireless_energy.node_local";
    @RegisterLanguage(cn = "\u4ec5\u7ecf\u7ebf\u8def \u00b7 \u6700\u9ad8 %s", en = "Via lines only \u00b7 up to %s")
    public static final String ㅤ࣮࣭ࣺ = "gtocore.wireless_energy.node_remote";
    @RegisterLanguage(cn = "%s\uff08\u6bcf\u4e2a\u65b9\u5411\uff09", en = "%s (each way)")
    public static final String ㅤࣦࣨࣻ = "gtocore.wireless_energy.line";
    @RegisterLanguage(cn = "%s\uff08\u542b\u8f68\u9053\uff09", en = "%s (incl. orbit)")
    public static final String ㅤ࣯ࣴ࣪ = "gtocore.wireless_energy.with_orbit";
    @RegisterLanguage(cn = "\u4e0d\u8fde\u63a5", en = "Not connected")
    public static final String ㅤࣱࣳࣥ = "gtocore.wireless_energy.not_connected";
    @RegisterLanguage(cn = "\u672c\u7ef4\u5ea6\u7535\u7f51\uff1a%s", en = "Grid in this dimension: %s")
    public static final String ㅤࣥࣼࣷ = "gtocore.wireless_energy.dimension_coverage";
    @RegisterLanguage(
        cn = "\u53ea\u6709\u6240\u6709\u8005\u3001\u540c\u961f\u6210\u5458\u6216\u7ba1\u7406\u5458\u53ef\u4ee5\u6539\u7ed1",
        en = "Only the owner, a teammate or an operator can rebind this"
    )
    public static final String ㅤࣹࣳࣷ = "gtocore.wireless_energy.rebind_denied";
    public static final Component ZERO_POWER = ElectricText.amps(0.0);
    private static final double ㅤࣲࣦࣻ = 72000.0;

    private WirelessText() {
    }

    public static Component ㅤࣦࣵࣥ(int var0) {
        return var0 < 0 ? Component.translatable("gtocore.wireless_energy.no_coverage") : Component.literal(GTValues.VNF[var0]);
    }

    public static Component ㅤࣦࣵࣥ(int var0, int var1, double var2, double var4, String[] var6) {
        if (var0 >= 0) {
            return Component.translatable("gtocore.wireless_energy.node_local", new Object[]{ElectricText.charge(var2, var4, var0, var6[var0])});
        } else {
            return var1 >= 0
                ? Component.translatable("gtocore.wireless_energy.node_remote", new Object[]{var6[var1]})
                : Component.translatable("gtocore.wireless_energy.no_coverage");
        }
    }

    public static Component node(GridNode var0) {
        return ㅤࣦࣵࣥ(var0.ㅤࣺ࣬ࣾ(), var0.ㅤ࣮࣭ࣺ(), var0.ㅤࣱࣳࣥ(), var0.ㅤࣥࣼࣷ(), GTValues.VNF);
    }

    public static Component ㅤࣺ࣬ࣾ(GridNode var0) {
        return ㅤࣦࣵࣥ(var0.ㅤࣺ࣬ࣾ(), var0.ㅤ࣮࣭ࣺ(), var0.ㅤࣱࣳࣥ(), var0.ㅤࣥࣼࣷ(), GTValues.VN);
    }

    public static Component ㅤࣦࣵࣥ(int var0, long var1) {
        return Component.translatable("gtocore.wireless_energy.line", new Object[]{ElectricText.flow((double)var1 / GTValues.V[var0], var0)});
    }

    public static int voltageTier(double var0, int var2) {
        return var2 >= 0 && var2 <= 14 ? var2 : powerTier(var0);
    }

    public static int powerTier(double var0) {
        double var2;
        if (!((var2 = Math.abs(var0)) >= GTValues.V[1])) {
            return 0;
        } else {
            return var2 >= GTValues.V[14] ? 14 : GTUtil.getFloorTierByVoltage((long)var2);
        }
    }

    public static double powerAmps(double var0, int var2) {
        double var3;
        return Double.isFinite(var3 = Math.abs(var0) / GTValues.V[var2]) ? var3 : 0.0;
    }

    public static Component power(double var0, int var2) {
        return power(var0, var2, GTValues.VNF);
    }

    public static Component power(double var0, int var2, String[] var3) {
        if (!(Math.abs(var0) >= 1.0)) {
            return ZERO_POWER;
        }

        var2 = voltageTier(var0, var2);
        return ElectricText.flow(powerAmps(var0, var2), var3[var2]);
    }

    public static Component signedPower(double var0, int var2) {
        Component var3 = power(var0, var2);
        return (Component)(!(Math.abs(var0) >= 1.0) ? var3 : Component.literal(var0 > 0.0 ? "+" : "-").append(var3));
    }

    public static Component powerUsage(double var0, double var2, int var4) {
        return powerUsage(var0, var2, var4, GTValues.VNF);
    }

    public static Component powerUsage(double var0, double var2, int var4, String[] var5) {
        var4 = voltageTier(var2, var4);
        return ElectricText.flowUsage(powerAmps(var0, var4), powerAmps(var2, var4), var5[var4]);
    }

    public static MutableComponent ㅤࣦࣵࣥ(double var0, double var2, int var4, ChatFormatting var5) {
        var4 = voltageTier(Math.max(Math.abs(var0), var2), var4);
        double var6;
        return ElectricText.flowUsage(
            Component.literal((!((var6 = powerAmps(var0, var4)) > 0.0) ? "" : (var0 > 0.0 ? "+" : "-")) + ElectricText.ampsOf(var6, powerAmps(var2, var4)))
                .withStyle(var5),
            powerAmps(var2, var4),
            GTValues.VNF[var4]
        );
    }

    public static Component energy(double var0, int var2) {
        var2 = var2 > 0 && var2 <= 14 ? var2 : powerTier(var0 / 72000.0);
        return ElectricText.energy(var0, var2);
    }

    public static Component dimension(@Nullable ResourceKey<Level> var0) {
        if (var0 == null) {
            return Component.translatable("gtocore.wireless_energy.not_connected");
        }

        Dimension var1;
        if ((var1 = Dimension.getIncludingOrbits(var0)) == null) {
            return Component.literal(var0.location().toString());
        }

        MutableComponent var2 = Component.translatable(var1.ㅤ࣭ࣤࣳ());
        return var1.hasOrbitDimension() ? Component.translatable("gtocore.wireless_energy.with_orbit", new Object[]{var2}) : var2;
    }

    public static String ㅤࣺ࣬ࣾ(double var0) {
        return ElectricText.ampsValue(var0);
    }
}
