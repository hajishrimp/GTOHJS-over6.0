package com.gtohjs.client

import com.gtohjs.GTOHJS
import com.gtohjs.bootstrap.LargePetalApothecaryRecipeTypeRegistration
import com.gtohjs.compat.GtoClientRecipeCache
import com.gtohjs.util.ModLog
import net.minecraftforge.api.distmarker.Dist
import net.minecraftforge.client.event.RecipesUpdatedEvent
import net.minecraftforge.eventbus.api.EventPriority
import net.minecraftforge.eventbus.api.SubscribeEvent
import net.minecraftforge.fml.common.Mod

/** Replaces this recipe type's entries in GTOCore's prebuilt client recipe cache. */
@Mod.EventBusSubscriber(
    modid = GTOHJS.MOD_ID,
    bus = Mod.EventBusSubscriber.Bus.FORGE,
    value = [Dist.CLIENT]
)
class LargePetalApothecaryClientSync private constructor() {
    companion object {
        // GTOCore fills EMI_RECIPES in Data.clientInit, before recipe sync.
        // Replace our entries before EMI handles this event and reads the prebuilt cache.
        @JvmStatic
        @SubscribeEvent(priority = EventPriority.HIGHEST)
        fun onRecipesUpdated(event: RecipesUpdatedEvent) {
            try {
                val recipes = LargePetalApothecaryRecipeTypeRegistration
                    .synchronizeClientRecipes(event.recipeManager)
                val injected = GtoClientRecipeCache.replacePetalRecipes(recipes)
                ModLog.info(
                    "Synchronized large petal apothecary client recipes; categoryRecipes={}, cachedDisplays={}",
                    recipes.size,
                    injected
                )
            } catch (error: Exception) {
                ModLog.error("Large petal apothecary client recipe synchronization failed for the GTOCore cache", error)
            } catch (error: LinkageError) {
                ModLog.error("Large petal apothecary client recipe synchronization failed for the GTOCore cache", error)
            }
        }
    }
}
