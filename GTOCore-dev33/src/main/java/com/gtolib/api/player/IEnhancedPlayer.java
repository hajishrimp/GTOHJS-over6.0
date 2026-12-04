package com.gtolib.api.player;

import appeng.api.config.Actionable;
import appeng.api.networking.IGridNode;
import appeng.api.networking.crafting.ICraftingLink;
import appeng.api.networking.crafting.ICraftingRequester;
import appeng.api.networking.storage.IStorageService;
import appeng.api.stacks.AEKey;
import appeng.crafting.CraftingLink;
import com.google.common.collect.ImmutableSet;
import com.gregtechceu.gtceu.api.capability.GTCapabilityHelper;
import com.gregtechceu.gtceu.api.capability.IMedicalConditionTracker;
import com.gregtechceu.gtceu.api.data.chemical.material.Material;
import com.gregtechceu.gtceu.api.data.chemical.material.properties.HazardProperty;
import com.gregtechceu.gtceu.api.data.chemical.material.properties.PropertyKey;
import com.gregtechceu.gtceu.api.item.armor.ArmorComponentItem;
import com.gtocore.common.item.armor.SpaceArmorComponentItem;
import com.gtocore.mixin.ae2.wtlib.CraftingTerminalHandlerAccessor;
import com.gtolib.api.data.GTODimensions;
import com.gtolib.api.player.attribute.PlayerAttributes;
import com.gtolib.utils.RegistriesUtils;
import de.mari_023.ae2wtlib.wct.CraftingTerminalHandler;
import java.util.Iterator;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.items.IItemHandler;
import org.jetbrains.annotations.Nullable;

public interface IEnhancedPlayer extends ICraftingRequester {
    PlayerData getPlayerData();

    static IEnhancedPlayer of(Player var0) {
        return (IEnhancedPlayer)var0;
    }

    static boolean ㅤࣦࣵࣥ(ServerLevel var0, LivingEntity var1) {
        if (var1 instanceof IEnhancedPlayer) {
            IEnhancedPlayer var2;
            if ((var2 = (IEnhancedPlayer)var1).getPlayerData().ㅤࣲ࣯ࣣ().ㅤࣺ࣬ࣾ(PlayerAttributes.ㅤࣹࣦ࣪)) {
                return false;
            }

            if (((Player)var1).getInventory().getArmor(2).getItem() instanceof SpaceArmorComponentItem && SpaceArmorComponentItem.hasOxygen(var1)) {
                Iterator var4 = var1.getArmorSlots().iterator();

                while (var4.hasNext()) {
                    Item var5;
                    ArmorComponentItem var6;
                    if (!((var5 = ((ItemStack)var4.next()).getItem()) instanceof ArmorComponentItem)
                        || !RegistriesUtils.getIdLocation(var6 = (ArmorComponentItem)var5).getPath().contains("nanomuscle")
                            && !RegistriesUtils.getIdLocation(var6).getPath().contains("quarktech")) {
                        return true;
                    }
                }

                return false;
            } else {
                return !var2.getPlayerData().ㅤࣲ࣯ࣣ().ㅤࣺ࣬ࣾ(PlayerAttributes.WARDEN_STATE) || var0.dimension() != GTODimensions.OTHERSIDE;
            }
        } else {
            return true;
        }
    }

    default ImmutableSet<ICraftingLink> getRequestedJobs() {
        return ImmutableSet.copyOf(this.getPlayerData().ㅤ࣯ࣴ࣪);
    }

    default long insertCraftedItems(ICraftingLink var1, AEKey var2, long var3, Actionable var5) {
        return 0L;
    }

    default void jobStateChange(ICraftingLink var1) {
        if (var1.isCanceled() || var1.isDone()) {
            this.getPlayerData().ㅤ࣯ࣴ࣪.remove((CraftingLink)var1);
        }
    }

    @Nullable
    default IGridNode getActionableNode() {
        IEnhancedPlayer var1 = this;
        if (this instanceof ServerPlayer) {
            ServerPlayer var2 = (ServerPlayer)var1;
            CraftingTerminalHandler var3;
            return (var3 = CraftingTerminalHandler.getCraftingTerminalHandler(var2)).getLocator() != null && var3.getTargetGrid() != null
                ? ((CraftingTerminalHandlerAccessor)var3).gto$getMenuHost().getActionableNode()
                : null;
        } else {
            return null;
        }
    }

    static float ㅤࣦࣵࣥ(Entity var0, float var1) {
        IEnhancedPlayer var2;
        return var0 instanceof IEnhancedPlayer && (var2 = (IEnhancedPlayer)var0).getPlayerData().ㅤࣲ࣯ࣣ().ㅤࣺ࣬ࣾ(PlayerAttributes.ㅤࣰࣥࣳ) ? 0.0F : var1;
    }

    static void ㅤࣦࣵࣥ(ServerPlayer var0) {
        if (!OrganEffects.ㅤࣰࣶࣷ.ㅤࣦࣵࣥ(of(var0).getPlayerData().organs)) {
            IMedicalConditionTracker var1;
            if ((var1 = GTCapabilityHelper.getMedicalConditionTracker(var0)) != null) {
                IItemHandler var2;
                if ((var2 = (IItemHandler)var0.getCapability(ForgeCapabilities.ITEM_HANDLER, null).orElse(null)) == null) {
                    return;
                }

                var1.tick();

                for (int var3 = 0; var3 < var2.getSlots(); var3++) {
                    Material var4;
                    if ((var4 = HazardProperty.getValidHazardMaterial(var2.getStackInSlot(var3))) != null && var4.hasProperty(PropertyKey.HAZARD)) {
                        HazardProperty var5;
                        if ((var5 = (HazardProperty)var4.getProperty(PropertyKey.HAZARD)).hazardTrigger.protectionType().isProtected(var0)) {
                            var5.hazardTrigger.protectionType().damageEquipment(var0, 1);
                        } else {
                            var1.progressRelatedCondition(var4);
                        }
                    }
                }
            }
        }
    }

    @Nullable
    static IStorageService getMEStorageService(ServerPlayer var0) {
        CraftingTerminalHandler var1;
        return (var1 = CraftingTerminalHandler.getCraftingTerminalHandler(var0)).getLocator() != null
                && var1.getTargetGrid() != null
                && var1.getTargetGrid().getStorageService() != null
            ? var1.getTargetGrid().getStorageService()
            : null;
    }

    static long ㅤࣦࣵࣥ(Player var0, AEKey var1) {
        return of(var0).getPlayerData().ㅤࣹࣳࣷ().ㅤࣦࣵࣥ.ㅤࣺ࣬ࣾ(var1);
    }

    static MutableComponent getClientAEStatusText(Player var0, AEKey var1) {
        return of(var0).getPlayerData().ㅤࣹࣳࣷ().ㅤࣦࣵࣥ.ㅤࣦࣵࣥ(var1);
    }

    static boolean isClientAEReachable(Player var0) {
        return of(var0).getPlayerData().ㅤࣹࣳࣷ().ㅤࣦࣵࣥ.ㅤࣦࣵࣥ();
    }

    static void fetchClientAEData(Player var0, AEKey var1) {
        of(var0).getPlayerData().ㅤࣹࣳࣷ().ㅤࣦࣵࣥ(var1);
    }
}
