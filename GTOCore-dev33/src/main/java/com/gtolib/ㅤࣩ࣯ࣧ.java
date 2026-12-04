package com.gtolib;

import com.gtolib.api.rule.RuleManager;
import net.minecraft.world.level.LevelSettings;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.ApiStatus.ScheduledForRemoval;

public interface ㅤࣩ࣯ࣧ {
    @Nullable
    ㅤ࣮ࣶࣳ gto$getRuleData();

    void gto$initRuleData(ㅤ࣮ࣶࣳ var1);

    @Nullable
    default ㅤࣱࣾ࣫ ㅤࣦࣵࣥ() {
        ㅤ࣮ࣶࣳ var1;
        return (var1 = this.gto$getRuleData()) == null ? null : var1.ㅤࣦࣵࣥ();
    }

    boolean gto$isSrm();

    void gto$setSrm(boolean var1);

    boolean gto$isDevMode();

    void gto$setDevMode(boolean var1);

    @Nullable
    static ㅤࣱࣾ࣫ ㅤࣦࣵࣥ(LevelSettings var0) {
        ㅤࣩ࣯ࣧ var1;
        return var0 instanceof ㅤࣩ࣯ࣧ ? (var1 = (ㅤࣩ࣯ࣧ)var0).ㅤࣦࣵࣥ() : null;
    }

    @Deprecated(since = "0.6.0", forRemoval = true)
    @ScheduledForRemoval(inVersion = "0.7.0")
    default int ㅤࣺ࣬ࣾ() {
        ㅤࣱࣾ࣫ var1;
        return (var1 = this.ㅤࣦࣵࣥ()) == null ? 0 : var1.ㅤࣦࣵࣥ().ㅤ࣮࣭ࣺ();
    }

    @Deprecated(since = "0.6.0", forRemoval = true)
    @ScheduledForRemoval(inVersion = "0.7.0")
    static boolean ㅤࣺ࣬ࣾ(LevelSettings var0) {
        return ㅤ࣮࣭ࣺ(var0);
    }

    static boolean ㅤ࣮࣭ࣺ(LevelSettings var0) {
        ㅤࣱࣾ࣫ var1;
        return (var1 = ㅤࣦࣵࣥ(var0)) != null && var1.ㅤࣺ࣬ࣾ(RuleManager.ㅤࣦࣵࣥ());
    }
}
