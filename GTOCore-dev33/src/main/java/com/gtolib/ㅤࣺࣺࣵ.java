package com.gtolib;

import com.gtocore.integration.emi.multipage.CustomModularEmiRecipe;
import dev.emi.emi.api.widget.Widget;
import dev.emi.emi.screen.WidgetGroup;
import dev.ftb.mods.ftblibrary.ui.ScreenWrapper;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

public final class ㅤࣺࣺࣵ {
    private ㅤࣺࣺࣵ() {
    }

    public static void ㅤࣦࣵࣥ(ScreenWrapper var0, CallbackInfo var1) {
        if (var0 != null) {
            Minecraft.getInstance().setScreen(var0);
            var1.cancel();
        }
    }

    public static void ㅤࣦࣵࣥ(List<WidgetGroup> var0, int var1, int var2, int var3, CallbackInfoReturnable<Boolean> var4) {
        Iterator var7 = var0.iterator();

        while (var7.hasNext()) {
            Iterator var5 = ((WidgetGroup)var7.next()).widgets.iterator();

            while (var5.hasNext()) {
                Widget var6;
                CustomModularEmiRecipe var8;
                if ((var6 = (Widget)var5.next()) instanceof CustomModularEmiRecipe && (var8 = (CustomModularEmiRecipe)var6).keyPressed(var1, var2, var3)) {
                    var4.setReturnValue(Boolean.TRUE);
                }
            }
        }
    }
}
