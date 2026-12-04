package com.gtolib.api.client;

import com.gregtechceu.gtceu.GTCEu;
import net.irisshaders.iris.Iris;
import net.irisshaders.iris.pipeline.ShaderRenderingPipeline;
import net.irisshaders.iris.pipeline.WorldRenderingPhase;
import net.irisshaders.iris.pipeline.WorldRenderingPipeline;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.Nullable;

@OnlyIn(Dist.CLIENT)
public final class IrisState {
    private static final boolean ㅤࣦࣵࣥ = GTCEu.isModLoaded("oculus");

    private IrisState() {
    }

    @Nullable
    public static Object enterCustomSky() {
        return ㅤࣦࣵࣥ ? IrisState.ㅤࣩࣸࣻ.ㅤࣦࣵࣥ() : null;
    }

    public static void exitPhase(@Nullable Object var0) {
        if (var0 != null) {
            IrisState.ㅤࣩࣸࣻ.ㅤࣦࣵࣥ(var0);
        }
    }

    public static boolean mainBound() {
        return ㅤࣦࣵࣥ && IrisState.ㅤࣩࣸࣻ.ㅤࣺ࣬ࣾ();
    }

    public static void restoreMainBound(boolean var0) {
        if (var0) {
            IrisState.ㅤࣩࣸࣻ.ㅤ࣮࣭ࣺ();
        }
    }

    static final class ㅤࣩࣸࣻ {
        private ㅤࣩࣸࣻ() {
        }

        @Nullable
        static Object ㅤࣦࣵࣥ() {
            WorldRenderingPipeline var0;
            if ((var0 = Iris.getPipelineManager().getPipelineNullable()) == null) {
                return null;
            }

            WorldRenderingPhase var1 = var0.getPhase();
            var0.setPhase(WorldRenderingPhase.CUSTOM_SKY);
            return var1;
        }

        static void ㅤࣦࣵࣥ(Object var0) {
            WorldRenderingPipeline var1;
            if ((var1 = Iris.getPipelineManager().getPipelineNullable()) != null && var0 instanceof WorldRenderingPhase var2) {
                var1.setPhase(var2);
            }
        }

        static boolean ㅤࣺ࣬ࣾ() {
            WorldRenderingPipeline var0;
            ShaderRenderingPipeline var1;
            return (var0 = Iris.getPipelineManager().getPipelineNullable()) instanceof ShaderRenderingPipeline
                && (var1 = (ShaderRenderingPipeline)var0).shouldOverrideShaders();
        }

        static void ㅤ࣮࣭ࣺ() {
            WorldRenderingPipeline var0;
            if ((var0 = Iris.getPipelineManager().getPipelineNullable()) != null) {
                var0.getRenderTargetStateListener().setIsMainBound(true);
            }
        }
    }
}
