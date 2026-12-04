package com.gtolib;

import com.gtolib.api.player.IEnhancedPlayer;
import com.gtolib.api.player.PlayerData;
import com.gtolib.api.player.attribute.PlayerAttributes;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;

public class ㅤࣱ࣮ࣨ {
    public static void ㅤࣦࣵࣥ(Player var0) {
        if (var0 instanceof ServerPlayer var1) {
            PlayerData var3;
            PlayerAttributes var2 = (var3 = IEnhancedPlayer.of(var0).getPlayerData()).ㅤࣲ࣯ࣣ();
            PlayerAttributes.ㅤࣦࣵࣥ.forEach(var2::ㅤࣺ࣬ࣾ);
            var3.ㅤࣺ࣬ࣾ();
            var1.onUpdateAbilities();
        }
    }
}
