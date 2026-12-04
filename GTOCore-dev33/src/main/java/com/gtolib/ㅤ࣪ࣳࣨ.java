package com.gtolib;

import com.gtolib.drone.client.DroneClient;
import java.util.Iterator;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.BlockPos;
import net.minecraft.locale.Language;
import org.jetbrains.annotations.Nullable;
import snownee.jade.api.BlockAccessor;
import snownee.jade.api.Accessor.ClientHandler;
import snownee.jade.api.callback.JadeTooltipCollectedCallback;
import snownee.jade.api.config.IWailaConfig;
import snownee.jade.api.config.IWailaConfig.DisplayMode;
import snownee.jade.api.theme.Theme;
import snownee.jade.impl.Tooltip;
import snownee.jade.impl.WailaClientRegistration;
import snownee.jade.impl.WailaCommonRegistration;
import snownee.jade.impl.BlockAccessorImpl.Builder;
import snownee.jade.overlay.OverlayRenderer;
import snownee.jade.overlay.TooltipRenderer;

public final class ㅤ࣪ࣳࣨ {
    @Nullable
    private static ㅤࣰ࣯ࣶ.ㅤࣩࣸࣻ ㅤࣦࣵࣥ;
    @Nullable
    private static TooltipRenderer ㅤࣺ࣬ࣾ;
    private static Language ㅤ࣮࣭ࣺ;
    private static Theme ㅤࣦࣨࣻ;
    private static boolean ㅤ࣯ࣴ࣪;
    private static boolean ㅤࣱࣳࣥ;

    private ㅤ࣪ࣳࣨ() {
    }

    public static void ㅤࣦࣵࣥ() {
        ㅤࣱࣳࣥ = false;
        ㅤࣺ࣬ࣾ();
    }

    static void ㅤࣺ࣬ࣾ() {
        ㅤࣦࣵࣥ = null;
        ㅤࣺ࣬ࣾ = null;
        ㅤ࣮࣭ࣺ = null;
        ㅤࣦࣨࣻ = null;
    }

    public static void ㅤ࣮࣭ࣺ() {
        boolean var0 = DroneClient.ㅤࣦࣨࣻ() == ㅤࣲ࣭࣫.OBSERVE && WailaClientRegistration.INSTANCE.isShowDetailsPressed();
        if (ㅤࣱࣳࣥ != var0) {
            ㅤࣱࣳࣥ = var0;
            ㅤࣻࣽࣨ.ㅤࣦࣵࣥ(var0);
        }
    }

    @Nullable
    static TooltipRenderer ㅤࣦࣵࣥ(ㅤࣰ࣯ࣶ.ㅤࣩࣸࣻ var0) {
        Language var1 = Language.getInstance();
        Theme var2 = IWailaConfig.get().getOverlay().getTheme();
        boolean var3 = WailaClientRegistration.INSTANCE.isShowDetailsPressed();
        if (ㅤࣦࣵࣥ != var0 || ㅤ࣮࣭ࣺ != var1 || ㅤࣦࣨࣻ != var2 || ㅤ࣯ࣴ࣪ != var3) {
            ㅤࣦࣵࣥ = var0;
            ㅤ࣮࣭ࣺ = var1;
            ㅤࣦࣨࣻ = var2;
            ㅤ࣯ࣴ࣪ = var3;
            ㅤࣺ࣬ࣾ = ㅤࣦࣵࣥ(var0, var3, var2);
        }

        return ㅤࣺ࣬ࣾ;
    }

    @Nullable
    private static TooltipRenderer ㅤࣦࣵࣥ(ㅤࣰ࣯ࣶ.ㅤࣩࣸࣻ var0, boolean var1, Theme var2) {
        Minecraft var3 = Minecraft.getInstance();
        BlockPos var4 = var0.hit().getBlockPos();
        BlockAccessor var9 = new Builder()
            .level(var3.level)
            .player(var3.player)
            .serverConnected(true)
            .blockState(var0.blockState())
            .blockEntity(() -> var3.level.getBlockEntity(var4))
            .serverData(var0.data())
            .hit(var0.hit())
            .showDetails(var1)
            .requireVerification()
            .build();
        WailaClientRegistration var13;
        ClientHandler var14;
        if ((var14 = (var13 = WailaClientRegistration.INSTANCE).getAccessorHandler(var9.getAccessorType())).shouldDisplay(var9)
            && var9.verifyData(var9.getServerData())) {
            Theme var5 = (Theme)OverlayRenderer.theme.getValue();
            OverlayRenderer.theme.setValue(var2);

            try {
                Tooltip var6 = new Tooltip();
                if (IWailaConfig.get().getGeneral().getDisplayMode() == DisplayMode.LITE && !var1) {
                    Tooltip var10 = new Tooltip();
                    var14.gatherComponents(var9, var2x -> Math.abs(WailaCommonRegistration.INSTANCE.priorities.byValue(var2x)) > 5000 ? var6 : var10);
                    var6.sneakyDetails = !var10.isEmpty();
                } else {
                    var14.gatherComponents(var9, var1x -> var6);
                }

                Iterator var11 = var13.tooltipCollectedCallback.callbacks().iterator();

                while (var11.hasNext()) {
                    ((JadeTooltipCollectedCallback)var11.next()).onTooltipCollected(var6, var9);
                }

                if (var6.isEmpty()) {
                    return null;
                }

                TooltipRenderer var12;
                (var12 = new TooltipRenderer(var6, true)).setIcon(var14.getIcon(var9));
                var12.setPaddingFromTheme(var2);
                return var12;
            } finally {
                OverlayRenderer.theme.setValue(var5);
            }
        } else {
            return null;
        }
    }

    static void ㅤࣦࣵࣥ(GuiGraphics var0, TooltipRenderer var1) {
        float var2 = OverlayRenderer.alpha;
        Theme var3 = (Theme)OverlayRenderer.theme.getValue();
        OverlayRenderer.alpha = 1.0F;
        OverlayRenderer.theme.setValue(ㅤࣦࣨࣻ);

        try {
            var1.draw(var0);
        } finally {
            OverlayRenderer.alpha = var2;
            OverlayRenderer.theme.setValue(var3);
        }
    }
}
