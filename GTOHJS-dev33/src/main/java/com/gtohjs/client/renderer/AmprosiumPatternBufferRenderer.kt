package com.gtohjs.client.renderer

import com.gregtechceu.gtceu.client.renderer.machine.OverlayTieredMachineRenderer
import net.minecraft.resources.ResourceLocation

/** Uses the native animated 12x12 ME front on an amprosium active casing. */
class AmprosiumPatternBufferRenderer(tier: Int, overlayModel: ResourceLocation) :
    OverlayTieredMachineRenderer(tier, overlayModel) {

    init {
        updateModelWithoutReloadingResource(CASING_MODEL)
        setTextureOverride(mapOf("all" to CASING_TEXTURE, "side" to CASING_TEXTURE))
    }

    companion object {
        private val CASING_MODEL = ResourceLocation.parse("gtocore:block/amprosium_active_casing")
        private val CASING_TEXTURE = ResourceLocation.parse("gtocore:block/neutronium_active_casing")
    }
}
