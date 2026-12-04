package com.gtolib;

import com.gregtechceu.gtceu.datasynclib.GTDataFixer;
import com.gto.datasynclib.DataSyncCodec;
import com.gtocore.config.GTOConfig;
import com.gtolib.api.beam.BeamManager;
import com.gtolib.api.machine.feature.multiblock.ICrossRecipeMachine;
import com.gtolib.api.recipe.IdleReason;
import com.gtolib.api.registries.ScanningClass;
import com.gtolib.api.rule.RuleManager;
import com.gtolib.api.rule.RulePreset;
import com.gtolib.api.wireless.ReceiverTransmitterHandler;
import com.lowdragmc.lowdraglib.Platform;
import dev.architectury.networking.simple.SimpleNetworkManager;
import java.io.File;
import lombok.Generated;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.fml.loading.FMLEnvironment;
import net.minecraftforge.fml.loading.FMLLoader;
import net.minecraftforge.fml.loading.LoadingModList;
import net.minecraftforge.fml.loading.moddiscovery.ModFileInfo;
import net.minecraftforge.forgespi.language.IModInfo;
import org.jetbrains.annotations.ApiStatus.ScheduledForRemoval;
import org.slf4j.Logger;

public final class GTOCore {
    public static final String ㅤࣦࣵࣥ = "gtocore";
    public static final String ㅤࣺ࣬ࣾ = "GTO Core";
    public static final Logger LOGGER = MixinConfigPlugin.LOGGER;
    @Deprecated(since = "0.6.0", forRemoval = true)
    @ScheduledForRemoval(inVersion = "0.7.0")
    public static final int ㅤࣦࣨࣻ = (ㅤࣱࣳࣥ = RuleManager.ㅤࣦࣵࣥ().ㅤࣦࣵࣥ().ㅤࣺ࣬ࣾ()).ㅤ࣮࣭ࣺ();
    private static final RulePreset ㅤࣱࣳࣥ;
    private static File ㅤࣥࣼࣷ;
    private static volatile String ㅤࣹࣳࣷ;
    private static boolean ㅤࣲ࣯ࣣ;
    public static final SimpleNetworkManager ㅤ࣯ࣴ࣪ = SimpleNetworkManager.create("gtocore");

    private GTOCore() {
    }

    public static void bootstrap() {
        if (!ㅤࣲ࣯ࣣ) {
            ㅤࣲ࣯ࣣ = true;
            ㅤࣹࣳࣷ = ㅤࣥࣼࣷ();
            if (FMLEnvironment.dist.isClient()) {
                ㅤࣩࣸࣻ.ㅤࣦࣵࣥ();
            }

            ScanningClass.ㅤࣦࣵࣥ();
            IdleReason.ㅤࣦࣵࣥ();
            BeamManager.ㅤࣦࣵࣥ();
            ㅤࣦࣧࣳ.ㅤࣦࣵࣥ();
            ReceiverTransmitterHandler.ㅤࣦࣵࣥ();
            ㅤࣥࣽࣾ.ㅤࣺ࣬ࣾ();
            DataSyncCodec.register(ICrossRecipeMachine.ㅤ࣯ࣩࣥ.class, GTDataFixer.VERSION, ICrossRecipeMachine.ㅤ࣯ࣩࣥ.ㅤࣦࣵࣥ);
        }
    }

    private static String ㅤࣥࣼࣷ() {
        try {
            LoadingModList var0;
            if ((var0 = FMLLoader.getLoadingModList()) == null) {
                return "unknown";
            }

            ModFileInfo var3;
            if ((var3 = var0.getModFileById("gtocore")) == null) {
                return "unknown";
            }

            for (IModInfo var1 : var3.getMods()) {
                if ("gtocore".equals(var1.getModId())) {
                    Object var5;
                    if ((var5 = (String)var1.getModProperties().get("pack_version")) == null) {
                        return "unknown";
                    }

                    if ((var5 = var5.toString().trim()).isEmpty()) {
                        return "unknown";
                    }

                    return var5;
                }
            }
        } catch (RuntimeException var2) {
            LOGGER.warn("Failed to load pack version from mod metadata", var2);
        }

        return "unknown";
    }

    public static ResourceLocation id(String var0) {
        return new ResourceLocation("gtocore", var0, null);
    }

    public static File getFile() {
        if (ㅤࣥࣼࣷ == null && (ㅤࣥࣼࣷ = new File(Platform.getGamePath().toFile(), "gtocore")).mkdir()) {
            LOGGER.info("create gtocore folder");
        }

        return ㅤࣥࣼࣷ;
    }

    public static File ㅤࣺ࣬ࣾ(String var0) {
        return new File(getFile(), var0);
    }

    @Deprecated(since = "0.6.0", forRemoval = true)
    @ScheduledForRemoval(inVersion = "0.7.0")
    public static boolean ㅤ࣮࣭ࣺ() {
        return ㅤࣱࣳࣥ == RulePreset.EASY;
    }

    @Deprecated(since = "0.6.0", forRemoval = true)
    @ScheduledForRemoval(inVersion = "0.7.0")
    public static boolean ㅤࣦࣨࣻ() {
        return ㅤࣱࣳࣥ == RulePreset.NORMAL;
    }

    @Deprecated(since = "0.6.0", forRemoval = true)
    @ScheduledForRemoval(inVersion = "0.7.0")
    public static boolean ㅤ࣯ࣴ࣪() {
        return ㅤࣱࣳࣥ == RulePreset.EXPERT;
    }

    @Generated
    public static String getPackVersion() {
        return ㅤࣹࣳࣷ;
    }

    static {
        GTOConfig.init();
    }
}
