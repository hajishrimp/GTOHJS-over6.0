package com.gtolib.api.rule;

import com.gtolib.ㅤࣣ࣫ࣳ;
import com.gtolib.ㅤࣱࣱࣨ;
import com.gtolib.ㅤࣱࣾ࣫;
import com.gtolib.ㅤࣩࣽࣵ;
import com.mojang.logging.LogUtils;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraftforge.fml.CrashReportCallables;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.ApiStatus.ScheduledForRemoval;
import org.slf4j.Logger;

public final class RuleManager {
    private static final Logger ㅤࣦࣵࣥ = LogUtils.getLogger();
    private static final Object ㅤࣺ࣬ࣾ = new Object();
    private static Path ㅤ࣮࣭ࣺ;
    private static ㅤࣱࣾ࣫ ㅤࣦࣨࣻ;
    private static volatile RuleSelection ㅤ࣯ࣴ࣪;
    private static volatile ㅤࣱࣾ࣫ ㅤࣱࣳࣥ;
    private static volatile boolean ㅤࣥࣼࣷ;
    private static volatile RuleManager.ㅤࣩࣸࣻ ㅤࣹࣳࣷ;

    private RuleManager() {
    }

    public static void bootstrap(Path var0, Supplier<RuleSelection> var1) {
        synchronized (ㅤࣺ࣬ࣾ) {
            if (ㅤࣦࣨࣻ == null) {
                ㅤ࣮࣭ࣺ = var0;
                RuleSelection var3 = null;
                boolean var4 = false;
                boolean var5 = true;
                if (Files.exists(var0)) {
                    try {
                        ㅤࣱࣱࣨ.ㅤࣩࣸࣻ var6;
                        var3 = (var6 = ㅤࣱࣱࣨ.ㅤࣦࣵࣥ(var0)).selection();
                        if (var6.problems().isEmpty()) {
                            var4 = !ㅤࣱࣱࣨ.ㅤࣦࣵࣥ(var3).equals(Files.readString(var0, StandardCharsets.UTF_8));
                        } else {
                            for (String var7 : var6.problems()) {
                                ㅤࣦࣵࣥ.warn("Rule config {}: {}", var0, var7);
                            }
                        }
                    } catch (IOException var8) {
                        var5 = false;
                        ㅤࣦࣵࣥ.error("Failed to read rule config {}, using preset values", var0, var8);
                    }
                }

                if (var3 == null) {
                    if ((var3 = (RuleSelection)var1.get()) == null) {
                        var3 = new RuleSelection(RulePreset.NORMAL);
                    }

                    var4 = var5;
                }

                ㅤࣱࣾ࣫ var11;
                if ((var11 = ㅤࣩࣽࣵ.ㅤࣦࣵࣥ()) != null) {
                    RuleSelection var12 = RuleSelection.ㅤࣦࣵࣥ(var11);
                    var4 |= !var12.equals(var3);
                    var3 = var12;
                    ㅤࣦࣵࣥ.info("Using the existing dedicated-server world's GTO rules");
                }

                ㅤ࣯ࣴ࣪ = var3;
                ㅤࣦࣨࣻ = var3.ㅤ࣯ࣴ࣪();
                Iterator var13 = RuleRegistry.ㅤ࣮࣭ࣺ().iterator();

                while (var13.hasNext()) {
                    ㅤࣣ࣫ࣳ var14;
                    (var14 = (ㅤࣣ࣫ࣳ)var13.next()).ㅤࣱࣳࣥ(ㅤࣦࣨࣻ.ㅤࣺ࣬ࣾ(var14));
                }

                RuleRegistry.ㅤࣦࣵࣥ();
                if (var4 && !var5) {
                    var4 = ㅤࣦࣵࣥ(var0);
                }

                if (var4) {
                    ㅤ࣭ࣤࣳ();
                }

                CrashReportCallables.registerCrashCallable("GTO Rules", RuleManager::ㅤࣰࣥࣳ);
                ㅤࣦࣵࣥ.info("GTO rules loaded from {}: {}", var0, ㅤࣦࣨࣻ(ㅤࣦࣨࣻ));
            }
        }
    }

    private static boolean ㅤࣦࣵࣥ(Path var0) {
        Path var1 = var0.resolveSibling(var0.getFileName() + ".unreadable");

        try {
            Files.copy(var0, var1);
            ㅤࣦࣵࣥ.warn("Backed up the unreadable rule config {} to {} before writing the world's rules", var0, var1.getFileName());
            return true;
        } catch (IOException var3) {
            ㅤࣦࣵࣥ.warn("Left the unreadable rule config {} unchanged because it could not be backed up to {}", new Object[]{var0, var1.getFileName(), var3});
            return false;
        }
    }

    private static boolean ㅤ࣭ࣤࣳ() {
        try {
            ㅤࣱࣱࣨ.ㅤࣦࣵࣥ(ㅤ࣮࣭ࣺ, ㅤ࣯ࣴ࣪);
            return true;
        } catch (IOException var1) {
            ㅤࣦࣵࣥ.error("Failed to write rule config {}", ㅤ࣮࣭ࣺ, var1);
            return false;
        }
    }

    public static ㅤࣱࣾ࣫ ㅤࣦࣵࣥ() {
        ㅤࣱࣾ࣫ var0 = ㅤࣦࣨࣻ;
        if (ㅤࣦࣨࣻ == null) {
            throw new IllegalStateException("GTO rules are not loaded yet");
        } else {
            return var0;
        }
    }

    public static RuleSelection ㅤࣺ࣬ࣾ() {
        synchronized (ㅤࣺ࣬ࣾ) {
            return ㅤ࣯ࣴ࣪.ㅤࣦࣵࣥ();
        }
    }

    public static boolean ㅤࣦࣵࣥ(RuleSelection var0) {
        synchronized (ㅤࣺ࣬ࣾ) {
            if (var0.equals(ㅤ࣯ࣴ࣪)) {
                return true;
            }

            ㅤࣱࣾ࣫ var2 = ㅤ࣯ࣴ࣪.ㅤ࣯ࣴ࣪();
            ㅤ࣯ࣴ࣪ = var0.ㅤࣦࣵࣥ();
            boolean var5 = ㅤ࣭ࣤࣳ();
            ㅤࣱࣾ࣫ var3 = ㅤ࣯ࣴ࣪.ㅤ࣯ࣴ࣪();
            ㅤࣦࣵࣥ.info(
                "GTO rules config {} changed to preset {}: {}{}",
                new Object[]{ㅤ࣮࣭ࣺ, var3.ㅤࣦࣵࣥ().id, ㅤࣦࣵࣥ(var3.ㅤࣦࣵࣥ(var2), var2, var3, "old", "new"), var3.ㅤࣺ࣬ࣾ(ㅤࣦࣵࣥ()) ? "" : "\n    restart required"}
            );
            return var5;
        }
    }

    public static RuleManager.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(ㅤࣱࣾ࣫ var0) {
        ㅤࣱࣾ࣫ var1 = ㅤࣦࣵࣥ();
        List var2 = var0.ㅤࣦࣵࣥ(var1);
        ㅤࣦࣵࣥ.warn("The server uses different GTO rules, {} rules differ: {}", var2.size(), ㅤࣦࣵࣥ(var2, var0, var1, "server", "local"));
        ㅤࣦࣵࣥ.warn("Server GTO rules: {}", ㅤࣦࣨࣻ(var0));
        boolean var3;
        if (var3 = ㅤࣦࣵࣥ(RuleSelection.ㅤࣦࣵࣥ(var0))) {
            ㅤࣦࣵࣥ.warn("The server's GTO rules have been written to {}, restart the game to join", ㅤ࣮࣭ࣺ);
        }

        RuleManager.ㅤࣩࣸࣻ var4;
        ㅤࣹࣳࣷ = var4 = new RuleManager.ㅤࣩࣸࣻ(var0, var1, var2, var3);
        return var4;
    }

    @Nullable
    public static RuleManager.ㅤࣩࣸࣻ ㅤ࣮࣭ࣺ() {
        RuleManager.ㅤࣩࣸࣻ var0 = ㅤࣹࣳࣷ;
        ㅤࣹࣳࣷ = null;
        return var0;
    }

    public static boolean ㅤࣺ࣬ࣾ(RuleSelection var0) {
        return !var0.ㅤ࣯ࣴ࣪().ㅤࣺ࣬ࣾ(ㅤࣦࣵࣥ());
    }

    public static ㅤࣱࣾ࣫ ㅤࣦࣨࣻ() {
        ㅤࣱࣾ࣫ var0;
        return (var0 = ㅤࣺ࣬ࣾ().ㅤ࣯ࣴ࣪()).ㅤࣺ࣬ࣾ(ㅤࣦࣵࣥ()) ? var0 : ㅤࣦࣵࣥ();
    }

    @Deprecated(since = "0.6.0", forRemoval = true)
    @ScheduledForRemoval(inVersion = "0.7.0")
    public static ㅤࣱࣾ࣫ ㅤࣦࣵࣥ(RulePreset var0) {
        return ㅤࣱࣾ࣫.ㅤࣦࣵࣥ(var0);
    }

    public static void ㅤࣺ࣬ࣾ(ㅤࣱࣾ࣫ var0) {
        ㅤࣦࣵࣥ(var0, false);
    }

    public static void ㅤ࣮࣭ࣺ(ㅤࣱࣾ࣫ var0) {
        ㅤࣦࣵࣥ(var0, true);
    }

    public static void ㅤ࣯ࣴ࣪() {
        ㅤࣦࣵࣥ(false);
    }

    public static void leaveRemoteWorld() {
        ㅤࣦࣵࣥ(true);
    }

    private static void ㅤࣦࣵࣥ(ㅤࣱࣾ࣫ var0, boolean var1) {
        synchronized (ㅤࣺ࣬ࣾ) {
            if (var1) {
                ㅤࣹࣳࣷ = null;
            }

            if (ㅤࣥࣼࣷ != var1 || !var0.equals(ㅤࣱࣳࣥ)) {
                ㅤࣱࣳࣥ = var0;
                ㅤࣥࣼࣷ = var1;
                ㅤࣦࣵࣥ.info("Entered {} with GTO rules: {}", var1 ? "a server" : "a world", ㅤࣦࣨࣻ(var0));
            }
        }
    }

    private static void ㅤࣦࣵࣥ(boolean var0) {
        synchronized (ㅤࣺ࣬ࣾ) {
            if (ㅤࣱࣳࣥ != null && ㅤࣥࣼࣷ == var0) {
                ㅤࣱࣳࣥ = null;
                ㅤࣥࣼࣷ = false;
            }
        }
    }

    @Nullable
    public static ㅤࣱࣾ࣫ ㅤࣥࣼࣷ() {
        return ㅤࣱࣳࣥ;
    }

    public static ㅤࣱࣾ࣫ current() {
        ㅤࣱࣾ࣫ var0 = ㅤࣱࣳࣥ;
        return ㅤࣱࣳࣥ != null ? var0 : ㅤࣦࣵࣥ();
    }

    public static RulePreset preset() {
        return ㅤࣦࣵࣥ().ㅤࣦࣵࣥ();
    }

    public static String ㅤࣦࣨࣻ(ㅤࣱࣾ࣫ var0) {
        StringBuilder var1;
        (var1 = new StringBuilder())
            .append("preset ")
            .append(var0.ㅤࣦࣵࣥ().id)
            .append(", ")
            .append(var0.ㅤ࣮࣭ࣺ())
            .append(" changed, fingerprint ")
            .append(Long.toHexString(var0.ㅤࣦࣨࣻ()));

        for (RuleGroup var3 : RuleRegistry.ㅤࣦࣨࣻ()) {
            Iterator var4 = RuleRegistry.ㅤ࣮࣭ࣺ().iterator();

            while (var4.hasNext()) {
                ㅤࣣ࣫ࣳ var5;
                if ((var5 = (ㅤࣣ࣫ࣳ)var4.next()).ㅤࣦࣨࣻ == var3) {
                    var1.append('\n')
                        .append(var0.ㅤ࣮࣭ࣺ(var5) ? "  * " : "    ")
                        .append(var5.ㅤ࣮࣭ࣺ)
                        .append(" = ")
                        .append(var5.ㅤࣥࣼࣷ(var0.ㅤࣺ࣬ࣾ(var5)))
                        .append("  [easy ")
                        .append(var5.ㅤࣥࣼࣷ(var5.ㅤࣺ࣬ࣾ(RulePreset.EASY)))
                        .append(", normal ")
                        .append(var5.ㅤࣥࣼࣷ(var5.ㅤࣺ࣬ࣾ(RulePreset.NORMAL)))
                        .append(", expert ")
                        .append(var5.ㅤࣥࣼࣷ(var5.ㅤࣺ࣬ࣾ(RulePreset.EXPERT)))
                        .append(']');
                }
            }
        }

        return var1.toString();
    }

    public static String ㅤࣦࣵࣥ(List<ㅤࣣ࣫ࣳ<?>> var0, ㅤࣱࣾ࣫ var1, ㅤࣱࣾ࣫ var2, String var3, String var4) {
        if (var0.isEmpty()) {
            return "none";
        }

        StringBuilder var5 = new StringBuilder();

        for (ㅤࣣ࣫ࣳ var6 : var0) {
            var5.append("\n    ")
                .append(var6.ㅤ࣮࣭ࣺ)
                .append(": ")
                .append(var3)
                .append(' ')
                .append(var6.ㅤࣥࣼࣷ(var1.ㅤࣺ࣬ࣾ(var6)))
                .append(", ")
                .append(var4)
                .append(' ')
                .append(var6.ㅤࣥࣼࣷ(var2.ㅤࣺ࣬ࣾ(var6)));
        }

        return var5.toString();
    }

    public static String ㅤࣲࣦࣻ() {
        ㅤࣱࣾ࣫ var0 = ㅤࣦࣨࣻ;
        if (ㅤࣦࣨࣻ == null) {
            return "not loaded";
        }

        StringBuilder var1 = new StringBuilder(ㅤࣱࣳࣥ(var0));
        ㅤࣱࣾ࣫ var2 = ㅤࣱࣳࣥ;
        if (ㅤࣱࣳࣥ != null && !var2.equals(var0)) {
            var1.append("; ").append(ㅤࣥࣼࣷ ? "server " : "world ").append(ㅤࣱࣳࣥ(var2));
        }

        return var1.toString();
    }

    private static String ㅤࣱࣳࣥ(ㅤࣱࣾ࣫ var0) {
        return var0.ㅤࣦࣵࣥ().id + ", " + var0.ㅤ࣮࣭ࣺ() + " changed " + var0.ㅤࣺ࣬ࣾ() + ", fingerprint " + Long.toHexString(var0.ㅤࣦࣨࣻ());
    }

    private static String ㅤࣰࣥࣳ() {
        try {
            ㅤࣱࣾ࣫ var0 = ㅤࣦࣨࣻ;
            if (ㅤࣦࣨࣻ == null) {
                return "not loaded";
            }

            ㅤࣱࣾ࣫ var1 = ㅤࣱࣳࣥ;
            StringBuilder var2;
            (var2 = new StringBuilder()).append("\n\t\tLoaded: ").append(ㅤࣱࣳࣥ(var0));
            if (var1 != null) {
                var2.append("\n\t\t").append(ㅤࣥࣼࣷ ? "Server: " : "World: ").append(ㅤࣱࣳࣥ(var1));
            }

            ㅤࣱࣾ࣫ var3;
            if (!(var3 = ㅤ࣯ࣴ࣪.ㅤ࣯ࣴ࣪()).equals(var0)) {
                var2.append("\n\t\tConfig: ").append(ㅤࣱࣳࣥ(var3));
            }

            var0 = Objects.requireNonNullElse(var1, var0);
            var2.append("\n\t\t").append(var1 == null ? "Loaded rules:" : (ㅤࣥࣼࣷ ? "Server rules:" : "World rules:"));
            String[] var7;
            int var8 = (var7 = ㅤࣦࣨࣻ(var0).split("\n")).length;

            for (int var9 = 0; var9 < var8; var9++) {
                String var4;
                if ((var4 = var7[var9]).startsWith(" ")) {
                    var2.append("\n\t\t").append(var4);
                }
            }

            return var2.toString();
        } catch (Throwable var5) {
            return "failed to describe: " + var5;
        }
    }

    public static List<Component> ㅤ࣯ࣴ࣪(ㅤࣱࣾ࣫ var0) {
        ArrayList var1;
        (var1 = new ArrayList()).add(Component.translatable("gtocore.rule.command.header", new Object[]{var0.ㅤ࣯ࣴ࣪()}));
        List var2;
        if ((var2 = var0.ㅤࣺ࣬ࣾ()).isEmpty()) {
            var1.add(Component.translatable("gtocore.rule.command.none").withStyle(ChatFormatting.GRAY));
        }

        for (ㅤࣣ࣫ࣳ var3 : var2) {
            var1.add(
                Component.translatable("gtocore.rule.command.line", new Object[]{var3.ㅤࣹࣳࣷ(), var3.ㅤࣹࣳࣷ(var0.ㅤࣺ࣬ࣾ(var3)), var3.ㅤࣹࣳࣷ(var3.ㅤࣺ࣬ࣾ(var0.ㅤࣦࣵࣥ()))})
            );
        }

        return var1;
    }

    public static List<Component> ㅤࣦࣵࣥ(List<ㅤࣣ࣫ࣳ<?>> var0, ㅤࣱࣾ࣫ var1, ㅤࣱࣾ࣫ var2, String var3, int var4) {
        ArrayList var5;
        (var5 = new ArrayList()).add(Component.translatable("gtocore.rule.diff.header", new Object[]{var0.size()}));

        for (int var6 = 0; var6 < var0.size() && var6 < var4; var6++) {
            ㅤࣣ࣫ࣳ var7 = (ㅤࣣ࣫ࣳ)var0.get(var6);
            var5.add(Component.translatable(var3, new Object[]{var7.ㅤࣹࣳࣷ(), var7.ㅤࣹࣳࣷ(var1.ㅤࣺ࣬ࣾ(var7)), var7.ㅤࣹࣳࣷ(var2.ㅤࣺ࣬ࣾ(var7))}));
        }

        if (var0.size() > var4) {
            var5.add(Component.translatable("gtocore.rule.diff.more", new Object[]{var0.size() - var4}));
        }

        return var5;
    }

    public record ㅤࣩࣸࣻ(ㅤࣱࣾ࣫ server, ㅤࣱࣾ࣫ local, List<ㅤࣣ࣫ࣳ<?>> differences, boolean written) {
        public ㅤࣩࣸࣻ(ㅤࣱࣾ࣫ server, ㅤࣱࣾ࣫ local, List<ㅤࣣ࣫ࣳ<?>> differences, boolean written) {
            this.server = server;
            this.local = local;
            this.differences = differences;
            this.written = written;
        }
    }
}
