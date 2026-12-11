package com.gtohjs.client.renderer

import com.gregtechceu.gtceu.client.renderer.machine.OverlayTieredMachineRenderer
import net.minecraft.resources.ResourceLocation

/** Keeps the native hatch overlay while replacing its hull with the manipulator model. */
class ManipulatorCasingRenderer(tier: Int, front: ResourceLocation?) :
    OverlayTieredMachineRenderer(tier, front) {

    init {
        updateModelWithoutReloadingResource(CASING)
        setTextureOverride(mapOf("all" to CASING, "side" to CASING))
    }

    companion object {
        @JvmField
        val CASING: ResourceLocation = ResourceLocation.parse("gtocore:block/manipulator")
    }
}
