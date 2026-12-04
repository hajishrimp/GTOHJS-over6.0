package com.gtolib;

import com.gregtechceu.gtceu.api.addon.IGTAddon;
import com.gto.fastcollection.fastutil.OpenCacheHashSet;
import com.gtocore.config.GTOConfig;
import com.gtolib.cache.CacheManager;
import java.lang.management.ManagementFactory;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;
import net.minecraftforge.client.event.ScreenEvent.Init;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.GameShuttingDownEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.internal.BrandingControl;

public final class ㅤࣩࣸࣻ {
    public static final List<IGTAddon> ㅤࣦࣵࣥ = Collections.singletonList(ㅤ࣯ࣩࣥ.ㅤࣦࣵࣥ);
    public static boolean ㅤࣺ࣬ࣾ;
    public static final Set<ResourceKey<Level>> ㅤ࣮࣭ࣺ = new OpenCacheHashSet();
    public static boolean ㅤࣦࣨࣻ;
    public static UUID ㅤ࣯ࣴ࣪;
    public static String ㅤࣱࣳࣥ = GTOConfig.INSTANCE.gamePlay.renamePatternDefaultString;

    static void ㅤࣦࣵࣥ() {
        ㅤࣩࣼࣸ.ㅤࣦࣵࣥ();
        com.gtolib.ㅤࣩࣸࣻ.ㅤࣩࣸࣻ.ㅤࣦࣵࣥ();
    }

    static class ㅤࣩࣸࣻ {
        private static boolean ㅤࣦࣵࣥ;

        private ㅤࣩࣸࣻ() {
        }

        static void ㅤࣦࣵࣥ() {
            MinecraftForge.EVENT_BUS.addListener(EventPriority.LOWEST, com.gtolib.ㅤࣩࣸࣻ.ㅤࣩࣸࣻ::ㅤࣦࣵࣥ);
            MinecraftForge.EVENT_BUS.addListener(EventPriority.LOWEST, com.gtolib.ㅤࣩࣸࣻ.ㅤࣩࣸࣻ::ㅤࣦࣵࣥ);
            MinecraftForge.EVENT_BUS.addListener(ㅤࣹ࣫ࣨ::ㅤࣦࣵࣥ);
        }

        private static void ㅤࣦࣵࣥ(GameShuttingDownEvent var0) {
            if (CacheManager.ㅤ࣯ࣴ࣪()) {
                ㅤࣲࣺࣶ.ㅤ࣮࣭ࣺ();
            }
        }

        private static void ㅤࣦࣵࣥ(Init var0) {
            if (var0.getScreen() instanceof TitleScreen && !ㅤࣦࣵࣥ) {
                ㅤࣦࣵࣥ = true;

                try {
                    long var1 = ManagementFactory.getRuntimeMXBean().getUptime() / 1000L;
                    ㅤࣥࣥࣵ.ㅤࣦࣵࣥ(BrandingControl.class, "computeBranding").ㅤࣦࣵࣥ();
                    List var3;
                    ㅤࣲࣥࣸ var5;
                    if ((var3 = (List)(var5 = ㅤࣲࣥࣸ.ㅤࣦࣵࣥ(BrandingControl.class, "brandings")).ㅤࣦࣵࣥ()).size() > 1) {
                        var3 = new ArrayList(var3);
                        var5.ㅤࣦࣵࣥ(var3);
                        var3.add("Launch took " + var1 + "s");
                    }
                } catch (Exception var4) {
                }
            }
        }
    }
}
