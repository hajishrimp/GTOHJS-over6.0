package com.gtolib;

import com.mojang.logging.LogUtils;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtIo;
import net.minecraft.world.level.storage.LevelSummary;
import org.jetbrains.annotations.Nullable;

public final class ㅤࣲ࣫࣬ {
    private ㅤࣲ࣫࣬() {
    }

    public static LevelSummary ㅤࣦࣵࣥ(LevelSummary var0) {
        if (var0.getSettings() != null && !var0.isLocked() && !var0.requiresManualConversion() && var0.isCompatible()) {
            ㅤ࣮ࣶࣳ var1 = ((ㅤࣩ࣯ࣧ)var0.getSettings()).gto$getRuleData();
            ㅤ࣮ࣶࣳ var2;
            return (var2 = ㅤࣦࣵࣥ(var0.getIcon().getParent(), var1)) != null && var2 != var1
                ? new LevelSummary(
                    ㅤࣲ࣮ࣽ.ㅤࣦࣵࣥ(var0.getSettings(), var2),
                    var0.levelVersion(),
                    var0.getLevelId(),
                    var0.requiresManualConversion(),
                    var0.isLocked(),
                    var0.isExperimental(),
                    var0.getIcon()
                )
                : var0;
        } else {
            return var0;
        }
    }

    @Nullable
    public static ㅤ࣮ࣶࣳ ㅤࣦࣵࣥ(Path var0, @Nullable ㅤ࣮ࣶࣳ var1) {
        if (var1 != null && var1.ㅤࣦࣵࣥ() != null && var1.ㅤࣺ࣬ࣾ()) {
            return var1;
        } else {
            ㅤ࣮ࣶࣳ var2;
            if ((var2 = ㅤࣦࣵࣥ(var0)) == null || var1 != null && var1.ㅤࣦࣵࣥ() != null && !var2.ㅤࣺ࣬ࣾ()) {
                return var1 != null && var1.ㅤࣦࣵࣥ() != null ? var1 : null;
            } else {
                return var2;
            }
        }
    }

    @Nullable
    public static ㅤ࣮ࣶࣳ ㅤࣦࣵࣥ(Path var0) {
        Path var1;
        ㅤ࣮ࣶࣳ var2;
        ㅤ࣮ࣶࣳ var3;
        if (((var2 = ㅤ࣮࣭ࣺ(var1 = var0.resolve("data/common_data.dat"))) == null || !var2.ㅤࣺ࣬ࣾ())
            && (var3 = ㅤࣺ࣬ࣾ(var0.resolve("level.dat_old"))) != null
            && (var2 == null || var3.ㅤࣺ࣬ࣾ())) {
            var2 = var3;
        }

        ㅤ࣮ࣶࣳ var4;
        if ((var2 == null || !var2.ㅤࣺ࣬ࣾ()) && (var4 = ㅤ࣮࣭ࣺ(var1.resolveSibling("common_data.dat.legacy"))) != null && (var2 == null || var4.ㅤࣺ࣬ࣾ())) {
            var2 = var4;
        }

        return var2;
    }

    @Nullable
    private static ㅤ࣮ࣶࣳ ㅤ࣮࣭ࣺ(Path var0) {
        if (!Files.isRegularFile(var0)) {
            return null;
        }

        try {
            CompoundTag var1;
            ㅤ࣮ࣶࣳ var3;
            return (var3 = (var1 = ㅤࣦ࣭ࣻ.ㅤࣦࣵࣥ(var0.toFile())) == null ? null : ㅤ࣮ࣶࣳ.ㅤࣺ࣬ࣾ(var1)) != null && var3.ㅤࣦࣵࣥ() != null ? var3 : null;
        } catch (IOException | RuntimeException var2) {
            LogUtils.getLogger().warn("Failed to read GTO rules from {}", var0, var2);
            return null;
        }
    }

    @Nullable
    static ㅤ࣮ࣶࣳ ㅤࣺ࣬ࣾ(Path var0) {
        if (!Files.isRegularFile(var0)) {
            return null;
        }

        try {
            ㅤ࣮ࣶࣳ var1;
            return (var1 = ㅤ࣮ࣶࣳ.ㅤࣦࣵࣥ(NbtIo.readCompressed(var0.toFile()).getCompound("Data"))).ㅤࣦࣵࣥ() == null ? null : var1;
        } catch (IOException | RuntimeException var2) {
            LogUtils.getLogger().warn("Failed to read GTO rules from {}", var0, var2);
            return null;
        }
    }
}
