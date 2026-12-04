package com.gtohjs.client;

import com.gtohjs.GTOHJS;
import com.gtohjs.bootstrap.LargePetalApothecaryRecipeTypeRegistration;
import com.gtohjs.compat.GtoClientRecipeCache;
import com.gtohjs.util.ModLog;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RecipesUpdatedEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/** Replaces this recipe type's entries in GTOCore's prebuilt client recipe cache. */
@Mod.EventBusSubscriber(modid = GTOHJS.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE,
        value = Dist.CLIENT)
public final class LargePetalApothecaryClientSync {
    private LargePetalApothecaryClientSync() {
    }

    // GTOCore 0.5.6-beta fills EMI_RECIPES in Data.clientInit, before recipe sync.
    // Replace our entries before EMI handles this event and reads the prebuilt cache.
    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public static void onRecipesUpdated(RecipesUpdatedEvent event) {
        var type = LargePetalApothecaryRecipeTypeRegistration.definition();
        if (type == null) {
            ModLog.warn("Large petal apothecary client recipe synchronization skipped; recipe type is unavailable");
            return;
        }
        try {
            var recipes = type.synchronizeClientRecipes(event.getRecipeManager());
            int injected = GtoClientRecipeCache.replacePetalRecipes(recipes);
            ModLog.info("Synchronized large petal apothecary client recipes; " +
                    "categoryRecipes={}, cachedDisplays={}", recipes.size(), injected);
        } catch (Exception | LinkageError error) {
            ModLog.error("Large petal apothecary client recipe synchronization failed for the GTOCore 0.5.6-beta cache", error);
        }
    }

}
