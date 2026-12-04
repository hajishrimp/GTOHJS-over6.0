package com.gtolib.api.player;

import com.gtocore.common.data.GTOOrganItems;
import com.gtocore.common.item.misc.OrganType;
import com.gtocore.common.item.misc.WingOrganItem;
import com.gtocore.common.item.misc.WingTrails;
import com.gtolib.ㅤࣺࣩࣻ;
import com.gtolib.api.player.attribute.PlayerAttributes;
import com.gtolib.api.scope.GTOScopes;
import it.unimi.dsi.fastutil.objects.ObjectList;
import java.util.List;
import java.util.UUID;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;

public final class OrganService {
    public static final double HEALTH_LOSS_PER_MISSING = 0.1;
    private static final float ㅤࣺ࣬ࣾ = 0.3F;
    private static final UUID ㅤ࣮࣭ࣺ = UUID.nameUUIDFromBytes("gtocore:organ_missing_health".getBytes());

    private OrganService() {
    }

    public static void ㅤࣦࣵࣥ() {
        GTOScopes.PLAYER.install("planet_hazard", (var0, var1) -> OrganEffects.ㅤࣦࣵࣥ(var0, var1, IEnhancedPlayer.of(var1).getPlayerData()));
    }

    static void ㅤࣦࣵࣥ(ServerPlayer var0, PlayerData var1, boolean var2) {
        OrganInventory var3 = var1.organs;
        ObjectList var4 = OrganEffects.ㅤࣦࣵࣥ();
        float[] var5 = var1.ㅤ࣯ࣴ࣪();
        ObjectList var6 = ㅤࣺࣩࣻ.ㅤࣦࣵࣥ();
        int var7 = 0;

        for (int var8 = var6.size(); var7 < var8; var7++) {
            var5[var7] = ((ㅤࣺࣩࣻ)var6.get(var7)).ㅤ࣮࣭ࣺ();
        }

        var7 = 0;

        for (int var13 = var4.size(); var7 < var13; var7++) {
            OrganEffect var9;
            OrganTier var10;
            if ((var10 = (var9 = (OrganEffect)var4.get(var7)).ㅤࣺ࣬ࣾ(var3)) != null) {
                var9.ㅤࣦࣵࣥ(var10, var5);
            }

            if (var2 && var10 != null) {
                var9.ㅤࣦࣵࣥ(var0, var1, var10);
            }
        }

        var7 = 0;

        for (int var14 = var6.size(); var7 < var14; var7++) {
            ((ㅤࣺࣩࣻ)var6.get(var7)).ㅤࣦࣵࣥ(var0, var1, var5[var7]);
        }

        ㅤࣦࣵࣥ(var0, var1, var3, var2);
        ㅤࣦࣵࣥ(var0, var3.getMissingBodyCount());
    }

    private static void ㅤࣦࣵࣥ(ServerPlayer var0, PlayerData var1, OrganInventory var2, boolean var3) {
        PlayerAttributes var4;
        boolean var5 = (var4 = var1.ㅤࣲ࣯ࣣ()).ㅤࣺ࣬ࣾ(PlayerAttributes.WARDEN_STATE);
        boolean var6 = OrganEffects.ㅤࣱࣾࣧ.ㅤࣦࣵࣥ(var2);
        float var7 = PlayerAttributes.ㅤࣦࣨࣻ.ㅤࣱࣳࣥ;
        if (var5) {
            var7 = Math.max(var7, 0.3F);
        }

        if (var6) {
            var7 = Math.max(var7, 0.3F);
        }

        var5 = var5 || var6;
        if (var3) {
            ㅤࣦࣵࣥ(var1, var2);
            var1.ㅤࣥࣼࣷ = ㅤࣦࣵࣥ(var0, var1, var2, var5 ? var7 : -1.0F / 0.0F);
            WingTrails.update(var0, var2, var1.ㅤࣥࣼࣷ == null ? null : var1.ㅤࣥࣼࣷ.item());
        } else if (var1.ㅤࣥࣼࣷ != null && var2.getStackInSlot(var1.ㅤࣥࣼࣷ.slot()).getItem() != var1.ㅤࣥࣼࣷ.item()) {
            var1.ㅤࣥࣼࣷ = null;
        }

        PlayerData.ㅤࣩࣸࣻ var8;
        if ((var8 = var1.ㅤࣥࣼࣷ) != null) {
            var7 = Math.max(var7, var8.item().getMaxFlySpeed());
        }

        var4.ㅤࣦࣵࣥ(PlayerAttributes.ㅤࣦࣨࣻ, var7);
        var4.ㅤࣺ࣬ࣾ(PlayerAttributes.ㅤࣩࣴࣻ, var8 != null);
        var4.ㅤࣺ࣬ࣾ(PlayerAttributes.ㅤ࣮࣭ࣺ, !var0.gameMode.isSurvival() || var5 || var8 != null);
    }

    private static void ㅤࣦࣵࣥ(PlayerData var0, OrganInventory var1) {
        for (int var2 = 0; var2 < OrganType.WING.slotCount; var2++) {
            int var3 = OrganType.WING.firstSlot() + var2;
            ItemStack var4;
            Item var5;
            WingOrganItem var6;
            if ((var5 = (var4 = var1.getStackInSlot(var3)).getItem()) instanceof WingOrganItem && (var6 = (WingOrganItem)var5).isElectric()) {
                var6.chargeWireless(var4, var3, var0);
            }
        }
    }

    @Nullable
    private static PlayerData.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(ServerPlayer var0, PlayerData var1, OrganInventory var2, float var3) {
        for (int var4 = 0; var4 < OrganType.WING.slotCount; var4++) {
            int var5 = OrganType.WING.firstSlot() + var4;
            ItemStack var6;
            Item var7;
            WingOrganItem var8;
            if ((var7 = (var6 = var2.getStackInSlot(var5)).getItem()) instanceof WingOrganItem
                && (var8 = (WingOrganItem)var7).getMaxFlySpeed() > var3
                && var8.fly(var6, var5, var0, var1)) {
                return new PlayerData.ㅤࣩࣸࣻ(var5, var8);
            }
        }

        return null;
    }

    private static void ㅤࣦࣵࣥ(ServerPlayer var0, int var1) {
        ㅤࣦࣵࣥ(var0, ㅤ࣮࣭ࣺ, "gtocore:organ_missing_health", -0.1 * var1, Operation.MULTIPLY_TOTAL);
    }

    static void ㅤࣦࣵࣥ(ServerPlayer var0, UUID var1, String var2, double var3, Operation var5) {
        AttributeInstance var6;
        if ((var6 = var0.getAttribute(Attributes.MAX_HEALTH)) != null) {
            AttributeModifier var7;
            if ((var7 = var6.getModifier(var1)) == null) {
                if (var3 == 0.0) {
                    return;
                }
            } else if (var7.getAmount() == var3) {
                return;
            }

            if (var7 != null) {
                var6.removeModifier(var1);
            }

            if (var3 != 0.0) {
                var6.addPermanentModifier(new AttributeModifier(var1, var2, var3, var5));
            }

            if (var0.getHealth() > var0.getMaxHealth()) {
                var0.setHealth(var0.getMaxHealth());
            }
        }
    }

    public static void ㅤࣦࣵࣥ(ServerPlayer var0, PlayerData var1) {
        OrganInventory var2;
        if (!(var2 = var1.organs).ㅤࣹࣳࣷ()) {
            var2.ㅤࣦࣵࣥ(var0);
            var2.ㅤࣲ࣯ࣣ();
        }

        if (!var2.ㅤࣱࣳࣥ()) {
            var2.ㅤࣺ࣬ࣾ((Item)GTOOrganItems.MIND_IMPLANT.get());
            var2.ㅤࣥࣼࣷ();
        }

        ㅤࣦࣵࣥ(var0, var2);
    }

    public static void ㅤࣦࣵࣥ(Player var0, PlayerData var1, PlayerData var2, boolean var3) {
        var2.organs.ㅤࣦࣵࣥ(var1.organs);
        if (var3) {
            var2.organs.ㅤࣦࣵࣥ(var0);
            var2.organs.ㅤࣺ࣬ࣾ((Item)GTOOrganItems.MIND_IMPLANT.get());
        }
    }

    public static void ㅤࣦࣵࣥ(ServerPlayer var0, OrganInventory var1) {
        List var4;
        if (!(var4 = var1.ㅤࣲࣦࣻ()).isEmpty() && !var0.isDeadOrDying()) {
            for (ItemStack var3 : var4) {
                var0.getInventory().placeItemBackInInventory(var3);
            }

            var4.clear();
        }
    }
}
