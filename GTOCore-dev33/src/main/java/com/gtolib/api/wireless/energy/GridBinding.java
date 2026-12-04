package com.gtolib.api.wireless.energy;

import com.gregtechceu.gtceu.api.machine.MetaMachine;
import com.hepdd.gtmthings.utils.TeamUtil;
import java.util.UUID;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import org.jetbrains.annotations.Nullable;

public final class GridBinding {
    private GridBinding() {
    }

    public static boolean ㅤࣦࣵࣥ(Player var0, @Nullable UUID var1) {
        return var1 != null && !var1.equals(var0.getUUID()) && !var0.hasPermissions(2)
            ? TeamUtil.getTeamUUID(var1).equals(TeamUtil.getTeamUUID(var0.getUUID()))
            : true;
    }

    public static boolean setOwner(MetaMachine var0, Player var1, boolean var2) {
        if (!ㅤࣦࣵࣥ(var1, var0.getOwnerUUID())) {
            var1.sendSystemMessage(Component.translatable("gtocore.wireless_energy.rebind_denied"));
            return false;
        }

        if (var2) {
            var0.setOwnerUUID(var1.getUUID());
            var1.sendSystemMessage(Component.translatable("gtmthings.machine.wireless_energy_hatch.tooltip.bind", new Object[]{TeamUtil.getName(var1)}));
        } else {
            var0.setOwnerUUID(null);
            var1.sendSystemMessage(Component.translatable("gtmthings.machine.wireless_energy_hatch.tooltip.unbind"));
        }

        return true;
    }
}
