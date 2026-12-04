package com.gtolib;

import com.mojang.logging.LogUtils;
import java.nio.file.Files;
import java.nio.file.Path;
import joptsimple.OptionSet;
import net.minecraft.server.dedicated.Settings;
import org.jetbrains.annotations.Nullable;

public final class ㅤࣩࣽࣵ {
    private static OptionSet ㅤࣦࣵࣥ;

    private ㅤࣩࣽࣵ() {
    }

    public static void ㅤࣦࣵࣥ(OptionSet var0) {
        ㅤࣦࣵࣥ = var0;
    }

    @Nullable
    public static ㅤࣱࣾ࣫ ㅤࣦࣵࣥ() {
        if (ㅤࣦࣵࣥ == null) {
            return null;
        }

        try {
            String var0;
            if ((var0 = (String)ㅤࣦࣵࣥ.valueOf("world")) == null) {
                Path var2;
                var0 = Files.exists(var2 = Path.of("server.properties")) ? Settings.loadFromFile(var2).getProperty("level-name", "world") : "world";
            }

            Path var10000 = Path.of((String)ㅤࣦࣵࣥ.valueOf("universe")).resolve(var0);
            ㅤ࣮ࣶࣳ var3;
            return (var3 = ㅤࣲ࣫࣬.ㅤࣦࣵࣥ(var10000, ㅤࣲ࣫࣬.ㅤࣺ࣬ࣾ(var10000.resolve("level.dat")))) == null ? null : var3.ㅤࣦࣵࣥ();
        } catch (RuntimeException var1) {
            LogUtils.getLogger().warn("Failed to locate the dedicated-server world's GTO rules, using the rule config", var1);
            return null;
        }
    }
}
