package com.gtolib;

import appeng.api.networking.security.IActionSource;
import appeng.api.stacks.AEFluidKey;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import com.gtolib.api.annotation.DataGeneratorScanned;
import com.gtolib.api.annotation.language.RegisterLanguage;
import com.gtolib.utils.RegistriesUtils;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.HoverEvent;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.ClickEvent.Action;

@DataGeneratorScanned
public final class ㅤࣱࣹ࣬ {
    @RegisterLanguage(
        cn = "\u65e0\u6cd5\u6784\u5efa\uff1a\u68c0\u6d4b\u5230\u6837\u677f\u5faa\u73af\uff0c\u5171 %s \u4e2a\u8282\u70b9",
        en = "Unbuildable: crafting cycle detected with %s nodes"
    )
    public static final String ㅤࣦࣵࣥ = "gtocore.crafting2.translation.cycle.main";
    @RegisterLanguage(cn = " -> ", en = " -> ")
    public static final String ㅤࣺ࣬ࣾ = "gtocore.crafting2.translation.cycle.indent";
    @RegisterLanguage(cn = "[", en = "[")
    public static final String ㅤ࣮࣭ࣺ = "gtocore.crafting2.translation.common.bracket_open";
    @RegisterLanguage(cn = "]", en = "]")
    public static final String ㅤࣦࣨࣻ = "gtocore.crafting2.translation.common.bracket_close";
    @RegisterLanguage(
        cn = "\u8bf7\u68c0\u67e5\u76f8\u5173\u6837\u677f\uff0c\u5e76\u5c1d\u8bd5\u5173\u95ed\u4f7f\u7528\u5de5\u5177\u6216\u6a21\u7cca\u6a21\u5f0f\u7684\u6837\u677f\u3002",
        en = "Please review related patterns; try disabling tool-using or fuzzy patterns."
    )
    public static final String ㅤ࣯ࣴ࣪ = "gtocore.crafting2.translation.cycle.footer";
    @RegisterLanguage(cn = "\u70b9\u51fb\u590d\u5236\uff1a%s", en = "Click to copy: %s")
    public static final String ㅤࣱࣳࣥ = "gtocore.crafting2.translation.common.click_to_copy";
    @RegisterLanguage(
        cn = "\u5df2\u5f3a\u5236\u5207\u6362\u81f3\u5faa\u73af\u8fed\u4ee3\u6a21\u5f0f\u3002\u8ba1\u7b97\u590d\u6742\u5ea6\u8fc7\u9ad8\uff1a\u6700\u5927 %s\uff0c\u5f53\u524d %s\u3002",
        en = "Calculation too large: max %s, current %s. Forced to loop-iteration mode."
    )
    public static final String ㅤࣥࣼࣷ = "gtocore.crafting2.translation.too_large.main";
    @RegisterLanguage(
        cn = "\u8f93\u5165\u68c0\u67e5\uff1a\u8bf7\u5220\u9664\u5de5\u5177\uff0c\u5bb9\u5668\u3002",
        en = "Input requirement: please remove tools or containers."
    )
    public static final String ㅤࣹࣳࣷ = "gtocore.crafting2.translation.input.requirement.main";
    @RegisterLanguage(
        cn = "\u6700\u7ec8\u8f93\u51fa\u7684\u5408\u6210\u8def\u5f84\u4e2d\u5b58\u5728\u5408\u6210\u76ee\u6807\u4e3a\u81ea\u8eab\u7684\u81ea\u589e\u7b97\u5b50\uff0c\u65e0\u6cd5\u7ee7\u7eed\u540e\u7eed\u5408\u6210\u3002",
        en = "Self-increase operator detected in final output's crafting path, preventing further crafting."
    )
    public static final String ㅤࣲ࣯ࣣ = "gtocore.crafting2.translation.self_increase_operator.main";
    @RegisterLanguage(
        cn = "\u8bf7\u4f7f\u7528\u8ba2\u5355\u529f\u80fd\uff0c\u6216\u5728\u8bf7\u6c42\u4ed6\u7269\u65f6\u4f7f\u7528\u6b64\u7b97\u5b50(\u6837\u677f)",
        en = "Please use the order item, or use this operator (pattern) when requesting other items."
    )
    public static final String ㅤࣲࣦࣻ = "gtocore.crafting2.translation.self_increase_operator.help";
    @RegisterLanguage(cn = "\u6279\u91cf\u5408\u6210\u7b97\u5b50", en = "Batch crafting operator")
    public static final String ㅤ࣭ࣤࣳ = "gtocore.crafting2.component.multi_craft";
    @RegisterLanguage(cn = "\u6279\u91cf\u5904\u7406\u7b97\u5b50", en = "Batch processing operator")
    public static final String ㅤࣰࣥࣳ = "gtocore.crafting2.component.multi_process";
    @RegisterLanguage(cn = "\u5faa\u73af\u5408\u6210\u7b97\u5b50", en = "Iterative crafting operator")
    public static final String ㅤ࣭ࣩࣶ = "gtocore.crafting2.component.once_craft";
    @RegisterLanguage(cn = "\u591a\u8def\u5f84\u7b97\u5b50", en = "Multi-path operator")
    public static final String ㅤࣹࣦ࣪ = "gtocore.crafting2.component.multi_path";
    @RegisterLanguage(cn = "\u590d\u5408\u7b97\u5b50", en = "Composite operator")
    public static final String ㅤࣲࣶࣥ = "gtocore.crafting2.component.composite";
    @RegisterLanguage(cn = "\u4e3b\u8981", en = "Main")
    public static final String ㅤࣩࣴࣻ = "gtocore.crafting2.log_level.main";
    @RegisterLanguage(cn = "\u6b21\u8981", en = "Secondary")
    public static final String ㅤ࣮ࣽࣨ = "gtocore.crafting2.log_level.secondary";
    @RegisterLanguage(cn = "\u8be6\u60c5", en = "Detail")
    public static final String ㅤࣹ࣪ࣵ = "gtocore.crafting2.log_level.detail";
    @RegisterLanguage(cn = "\u4e0d\u6253\u5370\u8f93\u51fa", en = "Not printed")
    public static final String ㅤ࣫ࣼࣴ = "gtocore.crafting2.log_level.none";
    @RegisterLanguage(cn = "\u4e3b\u8bf7\u6c42", en = "Main request")
    public static final String ㅤࣱࣾࣧ = "gtocore.crafting2.stage.request";
    @RegisterLanguage(cn = "\u521d\u59cb\u5316\u7b97\u5b50", en = "Initialize operators")
    public static final String ㅤࣰࣶࣷ = "gtocore.crafting2.stage.init_components";
    @RegisterLanguage(
        cn = "\u521d\u59cb\u5316\u8ba1\u5212(\u7ec4\u7ec7\u6700\u7ec8\u8ba1\u5212\uff0c\u4f46\u5176\u4e2d\u7684\u6240\u6709\u7b97\u5b50\u4e3a\u7a7a)",
        en = "Initialize plan (final plan with empty operators)"
    )
    public static final String ㅤࣩ࣭ࣨ = "gtocore.crafting2.stage.init_plan";
    @RegisterLanguage(cn = "\u6784\u5efa\u7269\u54c1->\u6b64\u7269\u54c1\u53ef\u7528\u7b97\u5b50\u7684\u6620\u5c04", en = "Map items to their operators")
    public static final String ㅤ࣬ࣾࣨ = "gtocore.crafting2.stage.map_components";
    @RegisterLanguage(cn = "\u63d0\u53d6SCC", en = "Extract strongly connected components")
    public static final String ㅤࣲ࣮ࣤ = "gtocore.crafting2.stage.extract_scc";
    @RegisterLanguage(cn = "\u6784\u5efaSCC\u7b97\u5b50\u6620\u5c04", en = "Build cycle operators")
    public static final String ㅤࣶࣵࣤ = "gtocore.crafting2.stage.scc_components";
    @RegisterLanguage(cn = "\u6784\u5efa\u591a\u8def\u5f84\u9009\u62e9\u7b97\u5b50", en = "Build multi-path operators")
    public static final String ㅤࣲࣦࣵ = "gtocore.crafting2.stage.multi_path";
    @RegisterLanguage(cn = "\u62d3\u6251\u6392\u5e8f\u7b97\u5b50", en = "Sort operators topologically")
    public static final String ㅤࣶࣾࣷ = "gtocore.crafting2.stage.topo_sort";
    @RegisterLanguage(cn = "\u7b56\u7565 %s \u8ba1\u7b97", en = "Strategy %s calculation")
    public static final String ㅤ࣬ࣻࣤ = "gtocore.crafting2.stage.strategy";
    @RegisterLanguage(cn = "\u5f00\u59cb\u8ba1\u7b97 %s x%s", en = "Calculate %s x%s")
    public static final String ㅤࣶࣻࣧ = "gtocore.crafting2.stage.calculate";
    @RegisterLanguage(cn = "\u521d\u59cb\u5316\u8ba1\u7b97\u6570\u636e", en = "Initialize calculation data")
    public static final String ㅤࣳࣥࣸ = "gtocore.crafting2.stage.init_data";
    @RegisterLanguage(cn = "\u4e3b\u903b\u8f91\u5f00\u59cb\u8bf7\u6c42", en = "Run operator requests")
    public static final String ㅤࣺ࣪ࣼ = "gtocore.crafting2.stage.main_request";
    @RegisterLanguage(cn = "\u6574\u7406\u8ba1\u5212", en = "Settle plan")
    public static final String ㅤࣶࣹࣳ = "gtocore.crafting2.stage.sort_plan";
    @RegisterLanguage(cn = "\u6784\u5efa\u4e2d\u95f4\u7269\u54c1 %s", en = "Build operators for %s")
    public static final String ㅤ࣯࣫ࣼ = "gtocore.crafting2.stage.build_component";
    @RegisterLanguage(cn = "\u8bf7\u6c42 %s x%s, \u7b97\u5b50\u7c7b\u578b %s", en = "Request %s x%s, operator type %s")
    public static final String ㅤࣣࣻ࣬ = "gtocore.crafting2.stage.component_request";
    @RegisterLanguage(cn = "\u4f7f\u7528\u6837\u677f\u5206\u6790\u5668\u8ba1\u7b97", en = "Analyze pattern")
    public static final String ㅤࣩࣨࣴ = "gtocore.crafting2.stage.analyze";
    @RegisterLanguage(cn = "\u5faa\u73af\u5206\u6790\u5668\u5f00\u59cb\u8ba1\u7b97", en = "Analyze pattern with seeds")
    public static final String ㅤ࣮࣮ࣷ = "gtocore.crafting2.stage.analyze_cycle";
    @RegisterLanguage(cn = "\u591a\u8def\u5f84\u7b97\u5b50\u4efb\u52a1\u5206\u914d", en = "Allocate demand across paths")
    public static final String ㅤࣲࣹ࣬ = "gtocore.crafting2.stage.multi_path_allocate";
    @RegisterLanguage(cn = "OnceCraft \u8ba1\u7b97\u5f00\u59cb", en = "Iterative crafting calculation")
    public static final String ㅤࣾࣼࣼ = "gtocore.crafting2.stage.once_craft";
    @RegisterLanguage(cn = "\u751f\u6210\u7b97\u5b50\u65f6\u51fa\u9519: %s, \u539f\u56e0: %s", en = "Failed to build operator for %s: %s")
    public static final String ㅤ࣮ࣩࣳ = "gtocore.crafting2.error.build_component";
    @RegisterLanguage(
        cn = "\u65e0\u6cd5\u4e3a\u7269\u54c1 %s \u7684 %s \u751f\u6210\u7b97\u5b50\uff0c\u53ef\u80fd\u662f\u5176\u7b97\u5b50\u672a\u5b9a\u4e49",
        en = "Cannot build an operator for %s from %s; the pattern type may be unsupported"
    )
    public static final String ㅤࣥࣨࣻ = "gtocore.crafting2.error.component_undefined";
    @RegisterLanguage(
        cn = "\u65e0\u6cd5\u5728\u5f3a\u8fde\u901a\u5206\u91cf\u4e2d\u6784\u9020\u6709\u5411\u73af\u5e8f",
        en = "Cannot find a directed cycle in the strongly connected component"
    )
    public static final String ㅤ࣯ࣸࣨ = "gtocore.crafting2.error.no_cycle_order";
    @RegisterLanguage(
        cn = "\u65e0\u6cd5\u4e3a\u7269\u54c1 %s \u7684 %s \u6784\u5efa\u7ec4\u5408\u7b97\u5b50\uff0c\u53ef\u80fd\u662f\u5176\u7b97\u5b50\u672a\u5b9a\u4e49",
        en = "Cannot build a composite operator for %s from %s"
    )
    public static final String ㅤࣼࣨࣽ = "gtocore.crafting2.error.composite_undefined";
    @RegisterLanguage(
        cn = "\u62d3\u6251\u6392\u5e8f\u5931\u8d25\uff1a\u68c0\u6d4b\u5230\u73af\u6216\u672a\u538b\u7f29\u7684\u7ec4\u5408\u7b97\u5b50\u4f9d\u8d56",
        en = "Topological sort failed: cycle or uncompressed composite dependency"
    )
    public static final String ㅤࣣࣸࣴ = "gtocore.crafting2.error.topo_sort";
    @RegisterLanguage(
        cn = "\u65e0\u6cd5\u4e3a\u7269\u54c1 %s \u7684 %s \u751f\u6210\u7b97\u5b50\uff0c\u56e0\u4e3a\u5b83\u662f\u4e00\u4e2a\u975e\u81ea\u589e\u5faa\u73af\u7684\u590d\u6742\u5408\u6210",
        en = "Cannot build an operator for %s from %s: it consumes at least as much as it produces"
    )
    public static final String ㅤࣦࣻࣧ = "gtocore.crafting2.error.non_increasing_loop";
    @RegisterLanguage(
        cn = "\u5236\u4f5c\u6240\u5f97\u5c0f\u4e8e\u6b64\u7b97\u5b50\u7684\u8bf7\u6c42\u6570\u91cf: \u4ea7\u51fa\u91cf=%s, \u8ba1\u7b97\u65f6\u9700\u6c42=%s, \u5f53\u524d\u9700\u6c42=%s, \u5dee\u5f02=%s, \u76ee\u6807\u7269\u54c1=%s, \u6837\u677f=%s, \u51c0\u4ea7\u51fa/\u6b21=%s, \u5236\u4f5c\u6b21\u6570=%s, \u521d\u59cb\u8bf7\u6c42=%s, \u5b9e\u9645\u5e76\u884c=%s",
        en = "Operator output is less than requested: output=%s, requested=%s, current=%s, difference=%s, target=%s, pattern=%s, net per craft=%s, crafts=%s, initial request=%s, parallel=%s"
    )
    public static final String ㅤࣲ࣮࣭ = "gtocore.crafting2.error.output_short";
    @RegisterLanguage(cn = "\u6837\u677f\u4e0d\u4ea7\u51fa\u76ee\u6807\u7269\u54c1 %s", en = "Pattern does not produce the target output %s")
    public static final String ㅤࣧࣼࣤ = "gtocore.crafting2.error.no_target_output";
    @RegisterLanguage(
        cn = "\u6837\u677f\u5bf9 %s \u6ca1\u6709\u6b63\u51c0\u4ea7\u51fa\uff08\u8f93\u5165 %s\uff0c\u8f93\u51fa %s\uff09",
        en = "Pattern does not have positive net output for %s (input: %s, output: %s)"
    )
    public static final String ㅤࣰࣹࣳ = "gtocore.crafting2.error.no_net_output";
    @RegisterLanguage(cn = "\u4e0d\u652f\u6301\u7684\u6837\u677f\u7c7b\u578b\uff1a%s", en = "Unsupported pattern type: %s")
    public static final String ㅤࣲࣺ࣬ = "gtocore.crafting2.error.unsupported_pattern";
    @RegisterLanguage(
        cn = "\u4e0d\u662f\u76ee\u6807\u7269\u54c1\u7684\u81ea\u589e\u6837\u677f\uff0c\u6216\u6bcf\u6b21\u51c0\u4ea7\u51fa\u4e0d\u5927\u4e8e 0",
        en = "Not a self-increase pattern for target output or net output per craft <= 0"
    )
    public static final String ㅤࣰࣱࣽ = "gtocore.crafting2.error.not_self_increase";
    @RegisterLanguage(cn = "\u6837\u677f\u6ca1\u6709\u4efb\u4f55\u7269\u54c1", en = "Pattern has no stacks")
    public static final String ㅤ࣪ࣴ࣪ = "gtocore.crafting2.error.empty_pattern";
    @RegisterLanguage(cn = "\u5217\u8868\u4e3a\u7a7a", en = "List is empty")
    public static final String ㅤࣲࣵࣴ = "gtocore.crafting2.error.empty_list";
    @RegisterLanguage(cn = "\u5143\u7d20 %s \u4e0d\u5728\u5217\u8868\u4e2d", en = "Element %s is not in the list")
    public static final String ㅤࣰࣦࣸ = "gtocore.crafting2.error.not_in_list";
    @RegisterLanguage(cn = "\u79fb\u9664\u6570\u91cf\u4e0d\u80fd\u4e3a\u8d1f\u6570: %s", en = "Removed amount must not be negative: %s")
    public static final String ㅤࣣࣾࣤ = "gtocore.crafting2.error.negative_remove";
    @RegisterLanguage(cn = "\u6dfb\u52a0\u6570\u91cf\u4e0d\u80fd\u4e3a\u8d1f\u6570: %s", en = "Added amount must not be negative: %s")
    public static final String ㅤࣶࣶ࣫ = "gtocore.crafting2.error.negative_add";
    @RegisterLanguage(cn = "\u4ea7\u51fa\u6570\u91cf\u4e0d\u80fd\u4e3a\u8d1f\u6570: %s", en = "Produced amount must not be negative: %s")
    public static final String ㅤࣴ࣫ࣧ = "gtocore.crafting2.error.negative_produced";

    private ㅤࣱࣹ࣬() {
    }

    public static List<Component> ㅤࣦࣵࣥ(List<AEKey> var0) {
        ObjectArrayList var1;
        (var1 = new ObjectArrayList(var0.size() + 2))
            .add(
                Component.translatable("gtocore.crafting2.translation.cycle.main", new Object[]{var0.size()})
                    .withStyle(new ChatFormatting[]{ChatFormatting.RED, ChatFormatting.BOLD})
            );

        for (AEKey var3 : var0) {
            var1.add(ㅤ࣮࣭ࣺ(var3));
        }

        if (!var0.isEmpty()) {
            var1.add(ㅤ࣮࣭ࣺ((AEKey)var0.get(0)));
        }

        return var1;
    }

    public static List<Component> ㅤࣦࣵࣥ(long var0, long var2, AEKey var4) {
        ObjectArrayList var5;
        (var5 = new ObjectArrayList(3))
            .add(
                Component.translatable("gtocore.crafting2.translation.too_large.main", new Object[]{var0, var2})
                    .withStyle(new ChatFormatting[]{ChatFormatting.RED, ChatFormatting.BOLD})
            );
        var5.add(ㅤ࣮࣭ࣺ(var4));
        var5.add(Component.translatable("gtocore.crafting2.translation.cycle.footer").withStyle(ChatFormatting.AQUA));
        return var5;
    }

    public static List<Component> ㅤࣦࣵࣥ(AEKey var0) {
        ObjectArrayList var1;
        (var1 = new ObjectArrayList(2))
            .add(
                Component.translatable("gtocore.crafting2.translation.input.requirement.main")
                    .withStyle(new ChatFormatting[]{ChatFormatting.RED, ChatFormatting.BOLD})
            );
        var1.add(ㅤ࣮࣭ࣺ(var0));
        return var1;
    }

    public static List<Component> ㅤࣺ࣬ࣾ(AEKey var0) {
        ObjectArrayList var1;
        (var1 = new ObjectArrayList(3))
            .add(
                Component.translatable("gtocore.crafting2.translation.self_increase_operator.main")
                    .withStyle(new ChatFormatting[]{ChatFormatting.RED, ChatFormatting.BOLD})
            );
        var1.add(
            Component.translatable("gtocore.crafting2.translation.self_increase_operator.help")
                .withStyle(new ChatFormatting[]{ChatFormatting.GREEN, ChatFormatting.BOLD})
        );
        var1.add(ㅤ࣮࣭ࣺ(var0));
        return var1;
    }

    public static void ㅤࣦࣵࣥ(IActionSource var0, Component var1) {
        if (var0 != null) {
            var0.player().ifPresent(var1x -> var1x.sendSystemMessage(var1));
        }
    }

    private static MutableComponent ㅤ࣮࣭ࣺ(AEKey var0) {
        return Component.translatable("gtocore.crafting2.translation.cycle.indent").withStyle(ChatFormatting.GRAY).append(ㅤࣱࣳࣥ(var0));
    }

    private static String ㅤࣦࣨࣻ(AEKey var0) {
        if (var0 instanceof AEItemKey) {
            AEItemKey var2;
            return RegistriesUtils.ㅤࣦࣵࣥ((var2 = (AEItemKey)var0).getItem());
        } else {
            AEFluidKey var1;
            return var0 instanceof AEFluidKey ? RegistriesUtils.ㅤࣦࣵࣥ((var1 = (AEFluidKey)var0).getFluid()) : var0.toString();
        }
    }

    private static String ㅤ࣯ࣴ࣪(AEKey var0) {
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
            return ㅤࣦࣨࣻ(var0);
        }
    }

    private static MutableComponent ㅤࣱࣳࣥ(AEKey var0) {
        return ㅤࣦࣵࣥ(ㅤࣦࣨࣻ(var0), ChatFormatting.YELLOW)
            .append(Component.translatable("gtocore.crafting2.translation.common.bracket_open").withStyle(ChatFormatting.GRAY))
            .append(ㅤࣦࣵࣥ(ㅤ࣯ࣴ࣪(var0), ChatFormatting.WHITE))
            .append(Component.translatable("gtocore.crafting2.translation.common.bracket_close").withStyle(ChatFormatting.GRAY));
    }

    private static MutableComponent ㅤࣦࣵࣥ(String var0, ChatFormatting var1) {
        return Component.literal(var0)
            .withStyle(var1)
            .withStyle(
                Style.EMPTY
                    .withClickEvent(new ClickEvent(Action.COPY_TO_CLIPBOARD, var0))
                    .withHoverEvent(
                        new HoverEvent(
                            net.minecraft.network.chat.HoverEvent.Action.SHOW_TEXT,
                            Component.translatable("gtocore.crafting2.translation.common.click_to_copy", new Object[]{var0}).withStyle(ChatFormatting.GREEN)
                        )
                    )
            );
    }
}
