package com.gtolib;

import com.gtolib.api.rule.RuleManager;
import com.gtolib.api.rule.RulePreset;
import com.mojang.logging.LogUtils;
import java.io.IOException;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import org.jetbrains.annotations.Nullable;

public final class ㅤ࣮ࣶࣳ {
    private final CompoundTag ㅤࣦࣵࣥ;
    @Nullable
    private final ㅤࣱࣾ࣫ ㅤࣺ࣬ࣾ;

    private ㅤ࣮ࣶࣳ(CompoundTag var1, @Nullable ㅤࣱࣾ࣫ var2) {
        this.ㅤࣦࣵࣥ = var1;
        this.ㅤࣺ࣬ࣾ = var2;
    }

    public static ㅤ࣮ࣶࣳ ㅤࣦࣵࣥ(ㅤࣱࣾ࣫ var0) {
        CompoundTag var1;
        (var1 = new CompoundTag()).putByteArray("gto$Rules", var0.ㅤࣥࣼࣷ());
        var1.putInt("gto$Difficulty", var0.ㅤࣦࣵࣥ().ㅤ࣮࣭ࣺ());
        return new ㅤ࣮ࣶࣳ(var1, var0);
    }

    public static ㅤ࣮ࣶࣳ ㅤࣦࣵࣥ(CompoundTag var0) {
        return ㅤࣦࣵࣥ(var0, "gto$Rules", "gto$Difficulty");
    }

    public static ㅤ࣮ࣶࣳ ㅤࣺ࣬ࣾ(CompoundTag var0) {
        return ㅤࣦࣵࣥ(var0, "gto_rules", "difficulty");
    }

    private static ㅤ࣮ࣶࣳ ㅤࣦࣵࣥ(CompoundTag var0, String var1, String var2) {
        CompoundTag var3 = new CompoundTag();
        Tag var4;
        if ((var4 = var0.get(var1)) != null) {
            var3.put("gto$Rules", var4.copy());
        }

        if ((var4 = var0.get(var2)) != null) {
            var3.put("gto$Difficulty", var4.copy());
        }

        ㅤࣱࣾ࣫ var8 = null;
        if (var0.contains(var1, 7)) {
            try {
                var8 = ㅤࣱࣾ࣫.ㅤࣦࣵࣥ(var0.getByteArray(var1));
            } catch (IOException var5) {
                LogUtils.getLogger().error("Failed to read stored GTO rules", var5);
            }
        } else {
            RulePreset var6;
            if ((var6 = RulePreset.ㅤࣺ࣬ࣾ(var0.getInt(var2))) != null) {
                var8 = RuleManager.ㅤࣦࣵࣥ(var6);
            }
        }

        return new ㅤ࣮ࣶࣳ(var3, var8);
    }

    @Nullable
    public ㅤࣱࣾ࣫ ㅤࣦࣵࣥ() {
        return this.ㅤࣺ࣬ࣾ;
    }

    public boolean ㅤࣺ࣬ࣾ() {
        return this.ㅤࣦࣵࣥ.contains("gto$Rules", 7);
    }

    public void ㅤ࣮࣭ࣺ(CompoundTag var1) {
        for (String var3 : this.ㅤࣦࣵࣥ.getAllKeys()) {
            var1.put(var3, this.ㅤࣦࣵࣥ.get(var3).copy());
        }
    }
}
