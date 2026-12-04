package com.gtolib.mixin.mc;

import com.gtolib.ㅤࣲ࣮ࣽ;
import com.gtolib.ㅤࣰ࣮࣫;
import net.minecraft.core.RegistryAccess;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.LevelSettings;
import net.minecraft.world.level.storage.PrimaryLevelData;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PrimaryLevelData.class)
public class PrimaryLevelDataMixin {
    @Redirect(
        method = "<init>(Lnet/minecraft/world/level/LevelSettings;Lnet/minecraft/world/level/levelgen/WorldOptions;Lnet/minecraft/world/level/storage/PrimaryLevelData$SpecialWorldProperty;Lcom/mojang/serialization/Lifecycle;)V",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/LevelSettings;copy()Lnet/minecraft/world/level/LevelSettings;")
    )
    private static LevelSettings gto$createWorldRules(LevelSettings var0) {
        return ㅤࣲ࣮ࣽ.ㅤࣦࣵࣥ(var0);
    }

    @Inject(method = "setTagData", at = @At("TAIL"))
    private void onSetTagData(RegistryAccess var1, CompoundTag var2, CompoundTag var3, CallbackInfo var4) {
        ㅤࣰ࣮࣫.ㅤࣦࣵࣥ((PrimaryLevelData)this, var2);
    }
}
