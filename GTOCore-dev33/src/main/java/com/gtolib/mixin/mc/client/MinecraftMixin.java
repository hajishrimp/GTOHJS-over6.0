package com.gtolib.mixin.mc.client;

import com.gtolib.ㅤࣲࣻࣻ;
import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.server.IntegratedServer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = Minecraft.class, priority = 0)
public abstract class MinecraftMixin {
    @Shadow
    @Nullable
    private IntegratedServer f_91007_;

    @Shadow
    public abstract boolean m_91294_();

    @Shadow
    @Nullable
    public abstract ServerData m_91089_();

    @Shadow
    @Nullable
    public abstract ClientPacketListener m_91403_();

    @Redirect(method = "run", at = @At(value = "INVOKE", target = "Ljava/lang/Runtime;availableProcessors()I", remap = false))
    private int redirectAvailableProcessors(Runtime var1) {
        return 16;
    }

    @Inject(method = "createTitle", at = @At("HEAD"), cancellable = true)
    private void createTitle(CallbackInfoReturnable<String> var1) {
        var1.setReturnValue(ㅤࣲࣻࣻ.ㅤࣦࣵࣥ((Minecraft)this, this.f_91007_));
    }
}
