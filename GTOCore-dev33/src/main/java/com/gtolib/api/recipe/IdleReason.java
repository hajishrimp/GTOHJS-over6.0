package com.gtolib.api.recipe;

import com.gregtechceu.gtceu.api.recipe.handler.IRecipeHandlerHolder;
import com.gregtechceu.gtceu.uiwidgets.icon.IdleReasonInfo;
import com.gregtechceu.gtceu.uiwidgets.icon.IdleReasonInfo.Severity;
import com.gregtechceu.gtceu.utils.FormattingUtil;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;
import lombok.Generated;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.Nullable;

public class IdleReason {
    private static final List<IdleReason> ㅤࣼࣨࣽ = new ArrayList<>();
    public static final IdleReason ㅤࣦࣵࣥ = new IdleReason(
        "gtocore.idle_reason.amount_not_enough", "%s requires %s, available %s", "%s \u9700\u8981 %s\uff0c\u5f53\u524d %s", null, null, null, Severity.BLOCKING
    );
    public static final IdleReason LACK_MATERIAL = new IdleReason(
        "gtocore.idle_reason.lack_material", "Lack of material", "\u7f3a\u5c11\u6750\u6599", null, null, null, Severity.BLOCKING
    );
    public static final IdleReason INVALID_INPUT = new IdleReason(
        "gtocore.idle_reason.invalid_input",
        "Invalid Input",
        "\u65e0\u6548\u8f93\u5165",
        "gtocore.issue.invalid_input.desc",
        "The inputs cannot be used by this machine.",
        "\u8f93\u5165\u7684\u5185\u5bb9\u4e0d\u80fd\u88ab\u672c\u673a\u5668\u4f7f\u7528\u3002",
        Severity.BLOCKING
    );
    public static final IdleReason ㅤࣦࣨࣻ = new IdleReason(
        "gtocore.idle_reason.no_match", "No Recipe Found", "\u6ca1\u6709\u627e\u5230\u914d\u65b9", null, null, null, Severity.INFO
    );
    public static final IdleReason ㅤ࣯ࣴ࣪ = new IdleReason(
        "gtocore.idle_reason.no_mana",
        "Mana Not Enough",
        "\u9b54\u529b\u4e0d\u8db3",
        "gtocore.issue.no_mana.desc",
        "Requires %s mana, available %s.",
        "\u9700\u8981 %s \u9b54\u529b\uff0c\u5f53\u524d %s\u3002",
        Severity.BLOCKING
    );
    public static final IdleReason ㅤࣱࣳࣥ = new IdleReason("gtceu.multiblock.computation.not_enough_computation", null, null);
    public static final IdleReason ㅤࣥࣼࣷ = new IdleReason("behavior.prospector.not_enough_energy", null, null);
    public static final IdleReason INSUFFICIENT_OUT = new IdleReason("gtceu.recipe_logic.insufficient_out", null, null);
    public static final IdleReason ㅤࣲ࣯ࣣ = new IdleReason(
        "gtocore.idle_reason.output_full", "Output Full", "\u8f93\u51fa\u69fd\u5df2\u6ee1", null, null, null, Severity.BLOCKING
    );
    public static final IdleReason MAINTENANCE_BROKEN = new IdleReason("gtceu.top.maintenance_broken", null, null);
    public static final IdleReason ㅤ࣭ࣤࣳ = new IdleReason("gtceu.multiblock.universal.muffler_obstructed", null, null);
    public static final IdleReason ㅤࣰࣥࣳ = new IdleReason(
        "gtceu.multiblock.universal.muffler_insufficient", "Muffler Hatch Tier Insufficient", "\u6d88\u58f0\u4ed3\u7b49\u7ea7\u4e0d\u8db3"
    );
    public static final IdleReason ㅤ࣭ࣩࣶ = new IdleReason(
        "gtocore.idle_reason.heat_accumulation", "Heat Accumulation", "\u70ed\u91cf\u5806\u79ef", null, null, null, Severity.BLOCKING
    );
    public static final IdleReason ㅤࣹࣦ࣪ = new IdleReason(
        "gtocore.idle_reason.machine_overheated",
        "Machine overheated above %s K",
        "\u673a\u5668\u8fc7\u70ed\uff0c\u6e29\u5ea6\u8d85\u8fc7 %s K",
        null,
        null,
        null,
        Severity.BLOCKING
    );
    public static final IdleReason INSUFFICIENT_TEMPERATURE = new IdleReason(
        "gtocore.idle_reason.insufficient_temperature",
        "Insufficient Temperature",
        "\u6e29\u5ea6\u4e0d\u8db3",
        "gtocore.issue.insufficient_temperature.desc",
        "Requires %s K, current %s K.",
        "\u9700\u8981 %s K\uff0c\u5f53\u524d %s K\u3002",
        Severity.BLOCKING
    );
    public static final IdleReason BLOCK_TIER_NOT_SATISFIES = new IdleReason(
        "gtocore.idle_reason.block_tier_not_satisfies",
        "Block Tier Not Satisfies",
        "\u65b9\u5757\u7b49\u7ea7\u672a\u8fbe\u5230\u8981\u6c42",
        "gtocore.issue.block_tier_not_satisfies.desc",
        "Requires block tier %s, current %s.",
        "\u9700\u8981\u65b9\u5757\u7b49\u7ea7 %s\uff0c\u5f53\u524d %s\u3002",
        Severity.BLOCKING
    );
    public static final IdleReason ㅤ࣮ࣽࣨ = new IdleReason(
        "gtocore.idle_reason.voltage_tier_not_satisfies",
        "Voltage Tier Not Satisfies",
        "\u7535\u538b\u7b49\u7ea7\u672a\u8fbe\u5230\u8981\u6c42",
        "gtocore.idle_reason.voltage_tier_not_satisfies.desc",
        "Requires %s, current %s.",
        "\u9700\u8981 %s\uff0c\u5f53\u524d %s\u3002",
        Severity.BLOCKING
    );
    public static final IdleReason NEUTRON_KINETIC_ENERGY_NOT_SATISFIES = new IdleReason(
        "gtocore.idle_reason.neutron_kinetic_energy_not_satisfies",
        "Neutron Kinetic Energy Not Satisfies",
        "\u4e2d\u5b50\u52a8\u80fd\u672a\u8fbe\u5230\u8981\u6c42",
        "gtocore.issue.neutron_kinetic_energy_not_satisfies.desc",
        "Requires %s eV, current %s eV.",
        "\u9700\u8981 %s eV\uff0c\u5f53\u524d %s eV\u3002",
        Severity.BLOCKING
    );
    public static final IdleReason INSUFFICIENT_ENERGY_BUFFER = new IdleReason(
        "gtocore.idle_reason.insufficient_energy_buffer",
        "Insufficient energy buffer",
        "\u80fd\u91cf\u7f13\u5b58\u4e0d\u8db3",
        "gtocore.issue.insufficient_energy_buffer.desc",
        "Requires %s in the buffer, stored %s.",
        "\u7f13\u5b58\u4e2d\u9700\u8981 %s\uff0c\u5f53\u524d %s\u3002",
        Severity.BLOCKING
    );
    public static final IdleReason ㅤࣱࣾࣧ = new IdleReason(
        "gtocore.idle_reason.no_crank",
        "Crank Not Enough",
        "\u52a8\u529b\u4e0d\u8db3",
        "gtocore.issue.no_crank.desc",
        "Requires %s kinetic power, available %s.",
        "\u9700\u8981 %s \u52a8\u529b\uff0c\u5f53\u524d %s\u3002",
        Severity.BLOCKING
    );
    public static final IdleReason ㅤࣰࣶࣷ = new IdleReason(
        "gtocore.idle_reason.space_no_workspace",
        "Outside Space Station",
        "\u4e0d\u5728\u7a7a\u95f4\u7ad9\u5185",
        "gtocore.issue.space_no_workspace.desc",
        "Must be placed inside a formed space station to work in space.",
        "\u9700\u653e\u7f6e\u5728\u5df2\u6210\u578b\u7684\u7a7a\u95f4\u7ad9\u5185\u90e8\u624d\u80fd\u5728\u592a\u7a7a\u4e2d\u5de5\u4f5c\u3002",
        Severity.BLOCKING
    );
    public static final IdleReason ㅤࣩ࣭ࣨ = new IdleReason(
        "gtocore.idle_reason.space_no_workspace_multiblock",
        "Outside Space Station",
        "\u4e0d\u5728\u7a7a\u95f4\u7ad9\u5185",
        "gtocore.issue.space_no_workspace_multiblock.desc",
        "The controller must be inside a formed space station to work in space; some structures can use a space shield hatch instead.",
        "\u63a7\u5236\u5668\u9700\u4f4d\u4e8e\u5df2\u6210\u578b\u7684\u7a7a\u95f4\u7ad9\u5185\u90e8\u624d\u80fd\u5728\u592a\u7a7a\u4e2d\u5de5\u4f5c\uff0c\u90e8\u5206\u7ed3\u6784\u53ef\u6539\u4e3a\u5b89\u88c5\u592a\u7a7a\u5c4f\u969c\u4ed3\u3002",
        Severity.BLOCKING
    );
    public static final IdleReason SPACE_SHIELD_NO_LASER = new IdleReason(
        "gtocore.idle_reason.space_shield_no_laser",
        "Space Shield Without Laser",
        "\u592a\u7a7a\u5c4f\u969c\u4ed3\u65e0\u6fc0\u5149\u4f9b\u5e94",
        "gtocore.issue.space_shield_no_laser.desc",
        "Install at least one laser target hatch in the structure.",
        "\u9700\u5728\u7ed3\u6784\u4e2d\u5b89\u88c5\u81f3\u5c11\u4e00\u4e2a\u8d85\u9ad8\u5b89\u4ed3\u3002",
        Severity.BLOCKING
    );
    public static final IdleReason SPACE_STATION_NOT_IN_SPACE = new IdleReason(
        "gtocore.idle_reason.space_station_not_in_space",
        "Space Only",
        "\u4ec5\u9650\u592a\u7a7a",
        "gtocore.issue.space_station_not_in_space.desc",
        "Space stations can only operate in space.",
        "\u7a7a\u95f4\u7ad9\u53ea\u80fd\u5728\u592a\u7a7a\u4e2d\u8fd0\u884c\u3002",
        Severity.BLOCKING
    );
    public static final IdleReason SPACE_STATION_NO_CORE = new IdleReason(
        "gtocore.idle_reason.space_station_no_core",
        "Space station module (%s) is not connected to a core module",
        "\u7a7a\u95f4\u7ad9\u8231\u6bb5\uff08%s\uff09\u672a\u8fde\u63a5\u6838\u5fc3\u8231",
        null,
        null,
        null,
        Severity.BLOCKING
    );
    public static final IdleReason SPACE_STATION_PAUSED = new IdleReason(
        "gtocore.idle_reason.space_station_paused",
        "Space station (%s) is paused",
        "\u7a7a\u95f4\u7ad9\uff08%s\uff09\u5df2\u6682\u505c",
        null,
        null,
        null,
        Severity.WARNING
    );
    public static final IdleReason SPACE_STATION_NOT_RUNNING = new IdleReason(
        "gtocore.idle_reason.space_station_not_running",
        "Space station (%s) is not running: %s",
        "\u7a7a\u95f4\u7ad9\uff08%s\uff09\u672a\u8fd0\u884c\uff1a%s",
        null,
        null,
        null,
        Severity.BLOCKING
    );
    public static final IdleReason SPACE_STATION_PREPARING = new IdleReason(
        "gtocore.idle_reason.space_station_preparing",
        "Space station (%s) is preparing: %s%%",
        "\u7a7a\u95f4\u7ad9\uff08%s\uff09\u6b63\u5728\u51c6\u5907\uff1a%s%%",
        null,
        null,
        null,
        Severity.INFO
    );
    public static final IdleReason ㅤࣶࣻࣧ = new IdleReason("gtceu.issue.not_applicable", null, null);
    public static final IdleReason NO_ENERGY_HATCH = new IdleReason("gtceu.issue.no_energy_hatch", null, null);
    public static final IdleReason ㅤࣺ࣪ࣼ = new IdleReason("gtceu.issue.miner_done", null, null);
    public static final IdleReason LOW_POWER = new IdleReason("gtceu.issue.low_power", null, null);
    public static final IdleReason ㅤ࣯࣫ࣼ = new IdleReason("gtceu.issue.eu_short", null, null);
    public static final IdleReason ㅤࣣࣻ࣬ = new IdleReason("gtceu.issue.no_lubricant", null, null);
    public static final IdleReason ㅤࣩࣨࣴ = new IdleReason("gtceu.issue.intake_obstructed", null, null);
    public static final IdleReason ㅤ࣮࣮ࣷ = new IdleReason("gtceu.issue.rotor_missing", null, null);
    public static final IdleReason NO_SUNLIGHT = new IdleReason("gtceu.issue.no_sunlight", null, null);
    public static final IdleReason START_ENERGY_CAPACITY = new IdleReason("gtceu.issue.start_energy_capacity", null, null);
    public static final IdleReason START_ENERGY_SHORT = new IdleReason("gtceu.issue.start_energy_short", null, null);
    public static final IdleReason ㅤࣥࣨࣻ = new IdleReason(
        "gtocore.issue.wireless_eu_short",
        "Wireless Energy Short",
        "\u65e0\u7ebf\u7535\u91cf\u4e0d\u8db3",
        "gtocore.issue.wireless_eu_short.desc",
        "Requires %s, the wireless network stores %s.",
        "\u9700\u8981 %s\uff0c\u65e0\u7ebf\u7f51\u7edc\u5b58\u6709 %s\u3002",
        Severity.BLOCKING
    );
    public static final IdleReason HEAT_SHORT = new IdleReason(
        "gtocore.issue.heat_short",
        "Heat Short",
        "\u70ed\u91cf\u4e0d\u8db3",
        "gtocore.issue.heat_short.desc",
        "Requires %s HU, available %s HU.",
        "\u9700\u8981 %s HU\uff0c\u5f53\u524d %s HU\u3002",
        Severity.BLOCKING
    );
    private static final Component ㅤࣣࣸࣴ = Component.literal("\u2014");
    private Component ㅤࣦࣻࣧ;
    private final Supplier<Component> ㅤࣲ࣮࣭ = this::ㅤࣺ࣬ࣾ;
    private final String ㅤࣧࣼࣤ;
    private final String ㅤࣰࣹࣳ;
    private final String ㅤࣲࣺ࣬;
    @Nullable
    private final String ㅤࣰࣱࣽ;
    @Nullable
    private final String ㅤ࣪ࣴ࣪;
    @Nullable
    private final String ㅤࣲࣵࣴ;

    public IdleReason(String var1, String var2, String var3) {
        this.ㅤࣧࣼࣤ = var1;
        this.ㅤࣰࣹࣳ = var2;
        this.ㅤࣲࣺ࣬ = var3;
        this.ㅤࣰࣱࣽ = null;
        this.ㅤ࣪ࣴ࣪ = null;
        this.ㅤࣲࣵࣴ = null;
        ㅤࣼࣨࣽ.add(this);
    }

    public IdleReason(String var1, String var2, String var3, @Nullable String var4, @Nullable String var5, @Nullable String var6, Severity var7) {
        this.ㅤࣧࣼࣤ = var1;
        this.ㅤࣰࣹࣳ = var2;
        this.ㅤࣲࣺ࣬ = var3;
        this.ㅤࣰࣱࣽ = var4;
        this.ㅤ࣪ࣴ࣪ = var5;
        this.ㅤࣲࣵࣴ = var6;
        IdleReasonInfo.register(var1, var4, var5 != null && var5.contains("%s"), var7);
        ㅤࣼࣨࣽ.add(this);
    }

    public static void ㅤࣦࣵࣥ() {
    }

    public Component ㅤࣺ࣬ࣾ() {
        if (this.ㅤࣦࣻࣧ == null) {
            this.ㅤࣦࣻࣧ = Component.translatable(this.ㅤࣧࣼࣤ);
        }

        return this.ㅤࣦࣻࣧ;
    }

    public Component ㅤࣦࣵࣥ(Object... var1) {
        Object[] var2 = new Object[var1.length];

        for (int var3 = 0; var3 < var1.length; var3++) {
            Object var4;
            if (!((var4 = var1[var3]) instanceof Integer) && !(var4 instanceof Long)) {
                var2[var3] = var4;
            } else {
                long var5 = ((Number)var4).longValue();
                var2[var3] = var5 < 0L ? ㅤࣣࣸࣴ : FormattingUtil.formatNumbers(var5);
            }
        }

        return Component.translatable(this.ㅤࣧࣼࣤ, var2);
    }

    public void ㅤࣦࣵࣥ(IRecipeHandlerHolder var1, Object... var2) {
        var1.setIdleReason(() -> this.ㅤࣦࣵࣥ(var2));
    }

    public void ㅤࣦࣵࣥ(IRecipeHandlerHolder var1) {
        var1.setIdleReason(this.ㅤࣲ࣮࣭);
    }

    public void ㅤࣦࣵࣥ(Object var1, Object... var2) {
        if (var1 instanceof IRecipeHandlerHolder) {
            IRecipeHandlerHolder var3;
            (var3 = (IRecipeHandlerHolder)var1).setIdleReason(() -> this.ㅤࣦࣵࣥ(var2));
        }
    }

    public void ㅤࣦࣵࣥ(Object var1) {
        if (var1 instanceof IRecipeHandlerHolder) {
            IRecipeHandlerHolder var2;
            (var2 = (IRecipeHandlerHolder)var1).setIdleReason(this.ㅤࣲ࣮࣭);
        }
    }

    public static List<IdleReason> values() {
        return ㅤࣼࣨࣽ;
    }

    @Generated
    public String ㅤࣦࣨࣻ() {
        return this.ㅤࣧࣼࣤ;
    }

    @Generated
    public String ㅤ࣯ࣴ࣪() {
        return this.ㅤࣰࣹࣳ;
    }

    @Generated
    public String ㅤࣱࣳࣥ() {
        return this.ㅤࣲࣺ࣬;
    }

    @Nullable
    @Generated
    public String ㅤࣥࣼࣷ() {
        return this.ㅤࣰࣱࣽ;
    }

    @Nullable
    @Generated
    public String ㅤࣹࣳࣷ() {
        return this.ㅤ࣪ࣴ࣪;
    }

    @Nullable
    @Generated
    public String ㅤࣲ࣯ࣣ() {
        return this.ㅤࣲࣵࣴ;
    }
}
