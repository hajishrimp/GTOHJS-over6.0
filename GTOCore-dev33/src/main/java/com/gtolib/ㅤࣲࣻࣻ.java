package com.gtolib;

import com.gregtechceu.gtceu.GTCEu;
import com.gtocore.config.GTOConfig;
import com.gtolib.api.rule.RuleManager;
import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.resources.language.I18n;
import net.minecraft.client.server.IntegratedServer;
import net.minecraftforge.fml.loading.FMLLoader;
import net.minecraftforge.fml.loading.LoadingModList;

public final class ㅤࣲࣻࣻ {
    private ㅤࣲࣻࣻ() {
    }

    public static String ㅤࣦࣵࣥ(Minecraft var0, @Nullable IntegratedServer var1) {
        StringBuilder var2 = new StringBuilder("GregTech Odyssey");
        LoadingModList var3;
        if ((var3 = FMLLoader.getLoadingModList()) != null) {
            if (GTOCore.getPackVersion() == null) {
                var2.append(" | Loading... |");
            } else {
                var2.append(" | ").append(GTCEu.isDev() ? var3.getModFileById("gtocore").versionString() : GTOCore.getPackVersion());
                if (MixinConfigPlugin.hash != null) {
                    var2.append("-").append(MixinConfigPlugin.hash);
                }

                var2.append(" |");
            }
        }

        GTOConfig.init();
        var2.append(" [")
            .append(RuleManager.ㅤࣦࣵࣥ().ㅤࣦࣵࣥ().englishName)
            .append(RuleManager.ㅤࣦࣵࣥ().ㅤ࣮࣭ࣺ() > 0 ? "*" : "")
            .append(" Mode]")
            .append(GTCEu.isDev() ? " [Dev]" : "");
        ClientPacketListener var4;
        if ((var4 = var0.getConnection()) != null && var4.getConnection().isConnected()) {
            var2.append(" - ");
            if (var1 != null && !var1.isPublished()) {
                var2.append(I18n.get("title.singleplayer", new Object[0]));
            } else if (var0.isConnectedToRealms()) {
                var2.append(I18n.get("title.multiplayer.realms", new Object[0]));
            } else if (var1 != null || var0.getCurrentServer() != null && var0.getCurrentServer().isLan()) {
                var2.append(I18n.get("title.multiplayer.lan", new Object[0]));
            } else {
                var2.append(I18n.get("title.multiplayer.other", new Object[0]));
            }
        }

        return var2.toString();
    }
}
