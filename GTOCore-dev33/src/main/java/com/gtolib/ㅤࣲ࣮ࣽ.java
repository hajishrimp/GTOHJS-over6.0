package com.gtolib;

import com.gtolib.api.rule.RuleManager;
import com.mojang.serialization.Dynamic;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.world.level.LevelSettings;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

public final class ㅤࣲ࣮ࣽ {
    private ㅤࣲ࣮ࣽ() {
    }

    public static void ㅤࣦࣵࣥ(Dynamic<?> var0, CallbackInfoReturnable<LevelSettings> var1) {
        ㅤࣩ࣯ࣧ var2;
        (var2 = (ㅤࣩ࣯ࣧ)var1.getReturnValue()).gto$initRuleData(ㅤ࣮ࣶࣳ.ㅤࣦࣵࣥ((CompoundTag)var0.convert(NbtOps.INSTANCE).getValue()));
        var2.gto$setSrm(var0.get("gto$SelfRestraint").asBoolean(false));
        var2.gto$setDevMode(var0.get("gto$Dev").asBoolean(false));
    }

    public static void ㅤࣦࣵࣥ(LevelSettings var0, LevelSettings var1) {
        ㅤࣩ࣯ࣧ var3 = (ㅤࣩ࣯ࣧ)var0;
        ㅤࣩ࣯ࣧ var4 = (ㅤࣩ࣯ࣧ)var1;
        ㅤ࣮ࣶࣳ var2;
        if ((var2 = var3.gto$getRuleData()) != null) {
            var4.gto$initRuleData(var2);
        }

        var4.gto$setSrm(var3.gto$isSrm());
        var4.gto$setDevMode(var3.gto$isDevMode());
    }

    public static LevelSettings ㅤࣦࣵࣥ(LevelSettings var0, ㅤ࣮ࣶࣳ var1) {
        LevelSettings var2 = new LevelSettings(
            var0.levelName(),
            var0.gameType(),
            var0.hardcore(),
            var0.difficulty(),
            var0.allowCommands(),
            var0.gameRules().copy(),
            var0.getDataConfiguration(),
            var0.getLifecycle()
        );
        ㅤࣩ࣯ࣧ var4 = (ㅤࣩ࣯ࣧ)var0;
        ㅤࣩ࣯ࣧ var3;
        (var3 = (ㅤࣩ࣯ࣧ)var2).gto$initRuleData(var1);
        var3.gto$setSrm(var4.gto$isSrm());
        var3.gto$setDevMode(var4.gto$isDevMode());
        return var2;
    }

    public static LevelSettings ㅤࣦࣵࣥ(LevelSettings var0) {
        return ㅤࣦࣵࣥ(var0, ㅤ࣮ࣶࣳ.ㅤࣦࣵࣥ(RuleManager.ㅤࣦࣨࣻ()));
    }
}
