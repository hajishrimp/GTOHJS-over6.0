package com.gtolib.api.lang;

import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.machine.multiblock.PartAbility;
import com.gregtechceu.gtceu.api.tooltip.StatKind;
import com.gregtechceu.gtceu.api.tooltip.TipRole;
import com.gregtechceu.gtceu.api.tooltip.Tips;
import com.gto.fastcollection.fastutil.O2OOpenCacheHashMap;
import com.gtolib.api.recipe.RecipeType;
import com.gtolib.utils.GTOUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import org.jetbrains.annotations.Nullable;

public final class GTOAttributes {
    public static final Map<String, CNEN> LANG = GTCEu.isDataGen() ? new O2OOpenCacheHashMap() : null;
    public static final int ㅤࣺ࣬ࣾ = 0;
    public static final int ㅤ࣮࣭ࣺ = 1;
    public static final int ㅤࣦࣨࣻ = 2;
    public static final int ㅤ࣯ࣴ࣪ = 3;
    public static final int ㅤࣱࣳࣥ = 4;
    public static final int ㅤࣥࣼࣷ = 5;
    public static final int ㅤࣹࣳࣷ = 6;
    public static final int ㅤࣲ࣯ࣣ = 7;
    public static final int ㅤࣲࣦࣻ = 8;
    public static final int ㅤ࣭ࣤࣳ = 9;
    public static final StatKind ㅤࣰࣥࣳ = ㅤࣦࣵࣥ("gtocore.tip.stat.recipe_tier", "\u914d\u65b9\u7b49\u7ea7", "Recipe Tier", 5636095, null);
    public static final StatKind ㅤ࣭ࣩࣶ = ㅤࣦࣵࣥ("gtocore.tip.stat.time_multiplier", "\u8017\u65f6\u500d\u7387", "Duration Multiplier", 6591981, null);
    public static final StatKind ㅤࣹࣦ࣪ = ㅤࣦࣵࣥ("gtocore.tip.stat.energy_multiplier", "\u8017\u80fd\u500d\u7387", "Energy Multiplier", 8179068, null);
    public static final StatKind ㅤࣲࣶࣥ = ㅤࣦࣵࣥ("gtocore.tip.stat.multiplier", "\u500d\u7387", "Multiplier", 14315734, null);
    public static final StatKind ㅤࣩࣴࣻ = ㅤࣦࣵࣥ("gtocore.tip.stat.capacity", "\u5bb9\u91cf", "Capacity", 16733695, null);
    public static final StatKind ㅤ࣮ࣽࣨ = ㅤࣦࣵࣥ("gtocore.tip.stat.amperage", "\u7535\u6d41", "Amperage", 50637, "gtceu.electric.amps");
    public static final StatKind ㅤࣹ࣪ࣵ = ㅤࣦࣵࣥ("gtocore.tip.stat.voltage", "\u7535\u538b", "Voltage", 13789470, null);
    public static final StatKind ㅤ࣫ࣼࣴ = ㅤࣦࣵࣥ("gtocore.tip.stat.main_function", "\u4e3b\u8981\u529f\u80fd", "Main Function", 16755200, null);
    public static final StatKind ㅤࣱࣾࣧ = ㅤࣦࣵࣥ("gtocore.tip.stat.runtime_requirement", "\u8fd0\u884c\u8981\u6c42", "Running Requirement", 16777045, null);

    private GTOAttributes() {
    }

    public static Component[] ㅤࣦࣵࣥ() {
        return new Component[]{
            ㅤࣦࣵࣥ(TipRole.SUPPORTED, "gtocore.tip.attribute.parallel_hatch", "\u652f\u6301\u5e76\u884c\u63a7\u5236\u4ed3", "Accepts Parallel Control Hatches"),
            ㅤ࣮࣭ࣺ(
                "gtocore.tip.attribute.parallel_hatch.note.0",
                "\u5141\u8bb8\u5b89\u88c5\u5e76\u884c\u63a7\u5236\u4ed3\u5b9e\u73b0\u5e76\u884c\u5904\u7406",
                "Allows the installation of parallel control hatches to achieve parallel processing"
            )
        };
    }

    public static Component[] ㅤࣺ࣬ࣾ() {
        return new Component[]{
            ㅤࣦࣵࣥ(TipRole.SUPPORTED, "gtocore.tip.attribute.special_parallel", "\u673a\u5668\u81ea\u5e26\u5e76\u884c\u673a\u5236", "Built-in Parallel Mechanism"),
            ㅤ࣮࣭ࣺ(
                "gtocore.tip.attribute.special_parallel.note.0",
                "\u673a\u5668\u81ea\u5e26\u5e76\u884c\u673a\u5236\uff0c\u65e0\u9700\u5b89\u88c5\u5e76\u884c\u63a7\u5236\u4ed3",
                "Built-in parallel processing, no parallel control hatch required"
            )
        };
    }

    public static Component[] ㅤ࣮࣭ࣺ() {
        return new Component[]{
            ㅤࣦࣵࣥ(
                TipRole.SUPPORTED,
                "gtocore.tip.attribute.multi_recipe",
                "\u53ef\u540c\u65f6\u5904\u7406\u591a\u79cd\u914d\u65b9",
                "Can process multiple recipes at once"
            ),
            ㅤ࣮࣭ࣺ(
                "gtocore.tip.attribute.multi_recipe.note.0",
                "\u5141\u8bb8\u5b89\u88c5\u7ebf\u7a0b\u4ed3\u5b9e\u73b0\u591a\u7ebf\u7a0b\u914d\u65b9\u5e76\u884c\u5904\u7406\u3002",
                "Allows the installation of thread hatches to achieve multi-threaded recipe parallel processing."
            ),
            ㅤ࣮࣭ࣺ(
                "gtocore.tip.attribute.multi_recipe.note.1",
                "\u96be\u4ee5\u60f3\u8c61\u7684\u5de5\u4f5c\u6548\u7387\uff0c\u5c3d\u7ba1\u53bb\u505a\u5427\uff01",
                "Imagine the unimaginable work efficiency, go ahead and do it!"
            )
        };
    }

    public static Component[] perfectOverclock() {
        return new Component[]{ㅤࣦࣵࣥ(TipRole.SUPPORTED, "gtocore.tip.attribute.perfect_overclock", "\u65e0\u635f\u8d85\u9891", "Perfect Overclock")};
    }

    public static Component[] ㅤ࣯ࣴ࣪() {
        return new Component[]{
            ㅤࣦࣵࣥ(TipRole.WARNING, "gtocore.tip.attribute.lossy_overclock", "\u6709\u635f\u8d85\u9891", "Lossy Overclock"),
            ㅤ࣮࣭ࣺ(
                "gtocore.tip.attribute.lossy_overclock.note.0",
                "\u673a\u5668\u529f\u7387\u6bcf\u4e58\u4ee54\uff0c\u8017\u65f6\u00d765%",
                "For every 4 times increase in power, the time cost is multiplied by 65%"
            )
        };
    }

    public static Component[] ㅤࣱࣳࣥ() {
        return new Component[]{
            ㅤࣦࣵࣥ(
                TipRole.SUPPORTED,
                "gtocore.tip.attribute.laser_hatch",
                "\u652f\u6301\u8d85\u9ad8\u5b89\u80fd\u6e90\u8f93\u5165",
                "Supports High-Amperage Energy Input"
            ),
            ㅤ࣮࣭ࣺ(
                "gtocore.tip.attribute.laser_hatch.note.0",
                "\u652f\u6301\u6fc0\u5149\u4ed3\u6216256A\u53ca\u4ee5\u4e0a\u65e0\u7ebf\u80fd\u6e90\u4ed3\u5927\u529f\u7387\u4f9b\u80fd",
                "Supports high-power input through Laser Hatches or wireless energy hatches rated at 256A or higher"
            )
        };
    }

    public static Component[] ㅤࣥࣼࣷ() {
        return new Component[]{
            ㅤࣦࣵࣥ(
                TipRole.UNSUPPORTED,
                "gtocore.tip.attribute.not_shared",
                "\u4ed3\u5ba4\u4e0d\u53ef\u4e0e\u5176\u4ed6\u673a\u5668\u5171\u4eab",
                "Hatches cannot be shared with other machines"
            ),
            ㅤ࣮࣭ࣺ(
                "gtocore.tip.attribute.not_shared.note.0",
                "\u4ee3\u8868\u6b64\u4ed3\u5ba4\u80fd\u5426\u88ab\u591a\u53f0\u591a\u65b9\u5757\u7ed3\u6784\u5171\u4eab",
                "Represents whether this hatch can be shared by multiple multi-block structures"
            )
        };
    }

    public static Component[] ㅤࣹࣳࣷ() {
        return new Component[]{
            ㅤࣦࣵࣥ(TipRole.SUPPORTED, "gtocore.tip.attribute.workable_in_space", "\u53ef\u5728\u592a\u7a7a\u4e2d\u8fd0\u884c", "Works in space"),
            ㅤ࣮࣭ࣺ(
                "gtocore.tip.attribute.workable_in_space.note.0",
                "\u8be5\u673a\u5668\u53ef\u4ee5\u5728\u542b\u6709\u5168\u771f\u7a7a\u3001\u5c04\u7ebf\u66b4\u9732\u3001\u5931\u91cd\u7b49\u7684\u590d\u6742\u592a\u7a7a\u73af\u5883\u4e0b\u5de5\u4f5c\u3002",
                "This machine can work in complex space environments such as vacuum, radiation exposure, and weightlessness."
            ),
            ㅤ࣮࣭ࣺ(
                "gtocore.tip.attribute.workable_in_space.note.1",
                "\u65e0\u9700\u7a7a\u95f4\u7ad9\u7b49\u63d0\u4f9b\u7684\u989d\u5916\u73af\u5883\u652f\u6301",
                "No additional environmental support is required, such as space stations"
            )
        };
    }

    public static Component[] ㅤࣦࣵࣥ(PartAbility[] var0, RecipeType[] var1) {
        ArrayList var2;
        (var2 = new ArrayList())
            .add(ㅤࣦࣵࣥ(TipRole.SUPPORTED, "gtocore.tip.attribute.modules", "\u53ef\u5b89\u88c5\u62d3\u5c55\u6a21\u5757", "Accepts expansion modules"));
        var2.add(
            ㅤ࣮࣭ࣺ(
                "gtocore.tip.attribute.modules.note.0",
                "\u5141\u8bb8\u62d3\u5c55\u7ed3\u6784\u63d0\u5347\u673a\u5668\u6548\u7387\u3002",
                "Allows the expansion of structures to improve machine efficiency."
            )
        );
        var2.add(
            ㅤ࣮࣭ࣺ(
                "gtocore.tip.attribute.modules.note.1",
                "\u6269\u5c55\u7ed3\u6784\u53ef\u5b89\u88c5\u989d\u5916\u7684\u4ed3\uff0c\u5e26\u6765\u989d\u5916\u7684\u52a0\u6210",
                "Expansion structures can install additional hatches to bring additional bonuses"
            )
        );
        if (var0.length > 0) {
            var2.add(
                Tips.detail(
                    Component.translatable(
                        "gtocore.applicable_modules",
                        new Object[]{
                            Arrays.stream(var0)
                                .map(PartAbility::getTranslationKey)
                                .<MutableComponent>map(Component::translatable)
                                .map(var0x -> var0x.withStyle(ChatFormatting.AQUA))
                                .collect(GTOUtils.ㅤࣦࣵࣥ(Component.literal(", ").withStyle(ChatFormatting.GRAY)))
                        }
                    )
                )
            );
        }

        if (var1.length > 0) {
            var2.add(
                Tips.detail(
                    Component.translatable(
                        "gtocore.applicable_recipes",
                        new Object[]{
                            Arrays.stream(var1)
                                .map(var0x -> "gtceu." + var0x.registryName.getPath())
                                .<MutableComponent>map(Component::translatable)
                                .map(var0x -> var0x.withStyle(ChatFormatting.YELLOW))
                                .collect(GTOUtils.ㅤࣦࣵࣥ(Component.literal(", ").withStyle(ChatFormatting.GRAY)))
                        }
                    )
                )
            );
        }

        return var2.toArray(new Component[0]);
    }

    public static Component[] ㅤࣲ࣯ࣣ() {
        return new Component[]{
            Tips.stat(
                StatKind.PARALLEL
                    .line(
                        ㅤࣺ࣬ࣾ(
                            "gtocore.tip.attribute.coil_parallel_number",
                            "\u7ebf\u5708\u6e29\u5ea6\u6bcf\u9ad8\u51fa900K\uff0c\u5e76\u884c\u6570x2",
                            "For every 900K increase in coil temperature, the parallel number doubles"
                        )
                    )
            ),
            ㅤ࣮࣭ࣺ(
                "gtocore.tip.attribute.coil_parallel_number.note.0",
                "\u516c\u5f0f\uff1a2^(\u5411\u4e0b\u53d6\u6574(\u6e29\u5ea6 / 900))",
                "Formula: 2^(Round down(temperature / 900))"
            )
        };
    }

    public static Component[] ㅤࣲࣦࣻ() {
        return new Component[]{
            Tips.stat(
                StatKind.PARALLEL
                    .line(ㅤࣺ࣬ࣾ("gtocore.tip.attribute.glass_parallel_number", "\u7531\u73bb\u7483\u7b49\u7ea7\u51b3\u5b9a", "Determined by glass tier"))
            ),
            ㅤ࣮࣭ࣺ("gtocore.tip.attribute.glass_parallel_number.note.0", "\u516c\u5f0f : 4^\u73bb\u7483\u7b49\u7ea7", "Formula: 4^(Glass Tier)")
        };
    }

    public static MutableComponent ㅤ࣭ࣤࣳ() {
        return ㅤࣺ࣬ࣾ("gtocore.tip.difficulty", "\u96be\u5ea6\u5f71\u54cd", "Difficulty Effects");
    }

    public static MutableComponent ㅤࣦࣵࣥ(Component var0) {
        ㅤࣦࣵࣥ("gtocore.tip.attribute.miraculous_tools", "\u5999\u5999\u5de5\u5177 : %s", "Wonderful Tools : %s");
        return Tips.stat(Component.translatable("gtocore.tip.attribute.miraculous_tools", new Object[]{var0}).withStyle(ChatFormatting.GOLD));
    }

    private static void ㅤࣦࣵࣥ(String var0, String var1, String var2) {
        if (LANG != null) {
            LANG.put(var0, new CNEN(var1, var2));
        }
    }

    private static MutableComponent ㅤࣺ࣬ࣾ(String var0, String var1, String var2) {
        ㅤࣦࣵࣥ(var0, var1, var2);
        return Component.translatable(var0);
    }

    private static MutableComponent ㅤࣦࣵࣥ(TipRole var0, String var1, String var2, String var3) {
        return Tips.line(var0, ㅤࣺ࣬ࣾ(var1, var2, var3));
    }

    private static MutableComponent ㅤ࣮࣭ࣺ(String var0, String var1, String var2) {
        return Tips.detail(ㅤࣺ࣬ࣾ(var0, var1, var2));
    }

    private static StatKind ㅤࣦࣵࣥ(String var0, String var1, String var2, int var3, @Nullable String var4) {
        ㅤࣦࣵࣥ(var0, var1, var2);
        return new StatKind(var0, var0, var3, var4);
    }
}
