package com.gtolib;

import com.gtolib.api.rule.RuleGroup;
import com.gtolib.api.rule.RulePreset;
import com.gtolib.api.rule.RuleRegistry;
import com.gtolib.api.rule.RuleSelection;
import it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map.Entry;

public final class ㅤࣱࣱࣨ {
    private static final String ㅤࣦࣵࣥ = "preset";

    private ㅤࣱࣱࣨ() {
    }

    public static ㅤࣱࣱࣨ.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(Path var0) throws IOException {
        return ㅤࣦࣵࣥ(Files.readAllLines(var0, StandardCharsets.UTF_8));
    }

    static ㅤࣱࣱࣨ.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(List<String> var0) {
        ArrayList var1 = new ArrayList();
        LinkedHashMap var2 = new LinkedHashMap();
        Reference2IntOpenHashMap var3 = new Reference2IntOpenHashMap();
        RulePreset var4 = null;

        for (int var5 = 0; var5 < var0.size(); var5++) {
            String var6 = (String)var0.get(var5);
            if (var5 == 0 && !var6.isEmpty() && var6.charAt(0) == '\ufeff') {
                var6 = var6.substring(1);
            }

            if (!(var6 = var6.strip()).isEmpty() && !var6.startsWith("#")) {
                int var7;
                if ((var7 = var6.indexOf(61)) < 0) {
                    var1.add("line " + (var5 + 1) + ": expected key = value");
                } else {
                    String var8 = var6.substring(0, var7).strip();
                    var6 = var6.substring(var7 + 1).strip();
                    if (var8.equals("preset")) {
                        if ((var4 = RulePreset.byId(var6)) == null) {
                            var1.add("line " + (var5 + 1) + ": unknown preset " + var6);
                        }
                    } else {
                        ㅤࣣ࣫ࣳ var15;
                        if ((var15 = RuleRegistry.ㅤࣦࣵࣥ(var8)) == null) {
                            var1.add("line " + (var5 + 1) + ": unknown rule " + var8);
                        } else {
                            try {
                                if (var2.put(var15, var15.ㅤࣺ࣬ࣾ(var6)) != null) {
                                    var1.add("line " + (var5 + 1) + ": duplicate rule " + var8);
                                }

                                var3.put(var15, var5 + 1);
                            } catch (RuntimeException var10) {
                                var1.add(
                                    "line " + (var5 + 1) + ": invalid value " + var6 + " for " + var8 + (var15.ㅤ࣯ࣴ࣪() == null ? "" : " (" + var15.ㅤ࣯ࣴ࣪() + ")")
                                );
                            }
                        }
                    }
                }
            }
        }

        if (var4 == null) {
            var1.add("missing preset, using normal");
            var4 = RulePreset.NORMAL;
        }

        RuleSelection var11 = new RuleSelection(var4);
        Iterator var14 = var2.entrySet().iterator();

        while (var14.hasNext()) {
            Entry var16;
            ㅤࣣ࣫ࣳ var17;
            if ((var17 = (ㅤࣣ࣫ࣳ)(var16 = (Entry)var14.next()).getKey()).ㅤ࣮࣭ࣺ(var4)) {
                var11.ㅤࣺ࣬ࣾ(var17, var16.getValue());
            } else {
                var1.add("line " + var3.getInt(var17) + ": " + var17.ㅤ࣮࣭ࣺ + " follows the preset and can only be changed with preset = custom, ignored");
            }
        }

        return new ㅤࣱࣱࣨ.ㅤࣩࣸࣻ(var11, var1);
    }

    public static String ㅤࣦࣵࣥ(RuleSelection var0) {
        StringBuilder var1;
        (var1 = new StringBuilder()).append("# GTO \u89c4\u5219 / GTO Rules\n");
        var1.append(
            "# \u521b\u5efa\u4e16\u754c\u65f6\uff0c\u9884\u8bbe\u548c\u5355\u72ec\u4fee\u6539\u8fc7\u7684\u89c4\u5219\u4f1a\u5199\u5165\u5b58\u6863\u5e76\u9501\u5b9a\uff1b\u5df2\u6709\u7684\u5b58\u6863\u4e0d\u53d7\u6b64\u6587\u4ef6\u5f71\u54cd\u3002\n"
        );
        var1.append(
            "# The preset and any individually changed rules are written into a world when it is created and stay locked there; existing worlds are not affected by this file.\n"
        );
        var1.append(
            "# \u89c4\u5219\u6570\u503c\u7531\u9884\u8bbe\u51b3\u5b9a\uff0c\u53ea\u6709\u6807\u8bb0 [\u53ef\u8c03] \u7684\u89c4\u5219\u53ef\u4ee5\u5728\u4e0b\u9762\u5355\u72ec\u4fee\u6539\uff1b\u6240\u6709\u6539\u52a8\u90fd\u8981\u91cd\u542f\u6e38\u620f\u624d\u80fd\u751f\u6548\uff1b\u4ee5 # \u5f00\u5934\u7684\u884c\u4f1a\u88ab\u5ffd\u7565\u3002\n"
        );
        var1.append(
            "# Rule values come from the preset; only rules marked [adjustable] can be changed below. Every change requires a game restart. Lines starting with # are ignored.\n"
        );
        var1.append(
            "# \u81ea\u5b9a\u4e49\u9884\u8bbe\uff08custom\uff09\u4e0b\u6240\u6709\u89c4\u5219\u90fd\u53ef\u4ee5\u4fee\u6539\uff0c\u672a\u4fee\u6539\u7684\u89c4\u5219\u4f7f\u7528\u666e\u901a\u9884\u8bbe\u7684\u6570\u503c\u3002\n"
        );
        var1.append("# With the custom preset every rule can be changed; unchanged rules use the normal preset values.\n");
        var1.append("#\n");
        var1.append("# preset: easy | normal | expert | custom\n");
        RulePreset var2 = var0.ㅤࣺ࣬ࣾ();
        var1.append("preset = ").append(var2.id).append('\n');

        for (RuleGroup var4 : RuleRegistry.ㅤࣦࣨࣻ()) {
            var1.append("\n# ===== ").append(var4.name().cn()).append(" / ").append(var4.name().en()).append(" =====\n");
            Iterator var5 = RuleRegistry.ㅤ࣮࣭ࣺ().iterator();

            while (var5.hasNext()) {
                ㅤࣣ࣫ࣳ var6;
                if ((var6 = (ㅤࣣ࣫ࣳ)var5.next()).ㅤࣦࣨࣻ == var4) {
                    var1.append('\n');
                    var1.append("# ").append(var6.ㅤ࣯ࣴ࣪.cn()).append(" / ").append(var6.ㅤ࣯ࣴ࣪.en());
                    if (var6.ㅤ࣮࣭ࣺ(var2)) {
                        var1.append(" [\u53ef\u8c03 / adjustable]");
                    }

                    var1.append('\n');
                    if (var6.ㅤࣺ࣬ࣾ() == ㅤࣩ࣮ࣼ.TIER) {
                        var1.append(
                            "# \u9884\u8bbe\u503c\u540c\u57fa\u7840\u9884\u8bbe\uff0c\u81ea\u5b9a\u4e49\u4e3a\u666e\u901a / same as the base preset, normal for custom | easy, normal, expert"
                        );
                    } else {
                        var1.append("# ")
                            .append(RulePreset.EASY.id)
                            .append(' ')
                            .append(var6.ㅤࣥࣼࣷ(var6.ㅤࣺ࣬ࣾ(RulePreset.EASY)))
                            .append(" | ")
                            .append(RulePreset.NORMAL.id)
                            .append(' ')
                            .append(var6.ㅤࣥࣼࣷ(var6.ㅤࣺ࣬ࣾ(RulePreset.NORMAL)))
                            .append(" | ")
                            .append(RulePreset.EXPERT.id)
                            .append(' ')
                            .append(var6.ㅤࣥࣼࣷ(var6.ㅤࣺ࣬ࣾ(RulePreset.EXPERT)));
                        String var7;
                        if ((var7 = var6.ㅤ࣯ࣴ࣪()) != null) {
                            var1.append(" | ").append(var7);
                        }

                        if (var6.ㅤࣺ࣬ࣾ() == ㅤࣩ࣮ࣼ.BOOL) {
                            var1.append(" | true, false");
                        }
                    }

                    var1.append('\n');
                    if (var6.ㅤ࣮࣭ࣺ(var2)) {
                        Object var8;
                        if ((var8 = var0.ㅤࣦࣨࣻ(var6)) == null) {
                            var1.append('#').append(var6.ㅤ࣮࣭ࣺ).append(" = ").append(var6.ㅤࣥࣼࣷ(var6.ㅤࣺ࣬ࣾ(var2))).append('\n');
                        } else {
                            var1.append(var6.ㅤ࣮࣭ࣺ).append(" = ").append(var6.ㅤࣥࣼࣷ(var8)).append('\n');
                        }
                    }
                }
            }
        }

        return var1.toString();
    }

    public static void ㅤࣦࣵࣥ(Path var0, RuleSelection var1) throws IOException {
        Path var2;
        if ((var2 = var0.getParent()) != null) {
            Files.createDirectories(var2);
        }

        Files.writeString(var2 = var0.resolveSibling(var0.getFileName() + ".tmp"), ㅤࣦࣵࣥ(var1), StandardCharsets.UTF_8);

        try {
            Files.move(var2, var0, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
        } catch (IOException var3) {
            Files.move(var2, var0, StandardCopyOption.REPLACE_EXISTING);
        }
    }

    public record ㅤࣩࣸࣻ(RuleSelection selection, List<String> problems) {
        public ㅤࣩࣸࣻ(RuleSelection selection, List<String> problems) {
            this.selection = selection;
            this.problems = problems;
        }
    }
}
