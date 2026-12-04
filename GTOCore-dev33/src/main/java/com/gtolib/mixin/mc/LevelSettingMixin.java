package com.gtolib.mixin.mc;

import com.gtolib.ㅤࣩ࣯ࣧ;
import com.gtolib.ㅤࣲ࣮ࣽ;
import com.gtolib.ㅤ࣮ࣶࣳ;
import com.mojang.serialization.Dynamic;
import net.minecraft.world.level.LevelSettings;
import net.minecraft.world.level.WorldDataConfiguration;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = LevelSettings.class, priority = 0)
public class LevelSettingMixin implements ㅤࣩ࣯ࣧ {
    @Unique
    @Nullable
    private ㅤ࣮ࣶࣳ gto$ruleData;
    @Unique
    private boolean gto$srm = false;
    @Unique
    private boolean gto$dev = false;

    @Inject(method = "parse", at = @At("RETURN"))
    private static void parse(Dynamic<?> var0, WorldDataConfiguration var1, CallbackInfoReturnable<LevelSettings> var2) {
        ㅤࣲ࣮ࣽ.ㅤࣦࣵࣥ(var0, var2);
    }

    @Inject(method = {"copy", "withGameType", "withDifficulty", "withDataConfiguration"}, at = @At("RETURN"))
    private void gto$copy(CallbackInfoReturnable<LevelSettings> var1) {
        ㅤࣲ࣮ࣽ.ㅤࣦࣵࣥ((LevelSettings)this, (LevelSettings)var1.getReturnValue());
    }

    @Inject(method = "withLifecycle", at = @At("RETURN"), remap = false)
    private void gto$copyLifecycle(CallbackInfoReturnable<LevelSettings> var1) {
        ㅤࣲ࣮ࣽ.ㅤࣦࣵࣥ((LevelSettings)this, (LevelSettings)var1.getReturnValue());
    }

    @Nullable
    @Override
    public ㅤ࣮ࣶࣳ gto$getRuleData() {
        return this.gto$ruleData;
    }

    @Override
    public void gto$initRuleData(ㅤ࣮ࣶࣳ var1) {
        if (this.gto$ruleData != null) {
            throw new IllegalStateException("World rules are already initialized");
        }

        this.gto$ruleData = var1;
    }

    @Override
    public boolean gto$isSrm() {
        return this.gto$srm;
    }

    @Override
    public void gto$setSrm(boolean var1) {
        this.gto$srm = var1;
    }

    @Override
    public boolean gto$isDevMode() {
        return this.gto$dev;
    }

    @Override
    public void gto$setDevMode(boolean var1) {
        this.gto$dev = var1;
    }
}
