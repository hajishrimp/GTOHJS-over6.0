package com.gtohjs.client.renderer

import com.gregtechceu.gtceu.GTCEu
import com.gregtechceu.gtceu.api.capability.IWorkable
import com.gregtechceu.gtceu.api.machine.MachineDefinition
import com.gregtechceu.gtceu.api.machine.MetaMachine
import com.gregtechceu.gtceu.client.model.WorkableOverlayModel
import com.gregtechceu.gtceu.client.renderer.machine.TieredHullMachineRenderer
import com.gregtechceu.gtceu.client.util.StaticFaceBakery
import com.gtocore.client.renderer.machine.IHeaterRenderer
import com.lowdragmc.lowdraglib.client.bakedpipeline.Quad
import net.minecraft.client.renderer.block.model.BakedQuad
import net.minecraft.client.renderer.texture.TextureAtlas
import net.minecraft.client.resources.model.ModelState
import net.minecraft.core.Direction
import net.minecraft.resources.ResourceLocation
import net.minecraft.util.RandomSource
import net.minecraftforge.api.distmarker.Dist
import net.minecraftforge.api.distmarker.OnlyIn
import org.jetbrains.annotations.Nullable
import java.util.function.Consumer

/** MV hull, the user-drawn normal front overlay, and GTO's dynamic side thermometer layers. */
class ElectromagneticThermalControlRenderer(
    tier: Int,
    workableModel: ResourceLocation
) : TieredHullMachineRenderer(tier, GTCEu.id("block/machine/hull_machine")), IHeaterRenderer {
    private val normalFrontOverlay = WorkableOverlayModel(workableModel)

    @OnlyIn(Dist.CLIENT)
    override fun renderMachine(
        quads: MutableList<BakedQuad>,
        definition: MachineDefinition,
        @Nullable machine: MetaMachine?,
        frontFacing: Direction,
        @Nullable side: Direction?,
        rand: RandomSource,
        modelFacing: Direction?,
        modelState: ModelState
    ) {
        super.renderMachine(quads, definition, machine, frontFacing, side, rand, modelFacing, modelState)
        val workable = machine as? IWorkable
        val active = workable?.isActive == true
        val workingEnabled = workable?.isWorkingEnabled == true
        renderNormalFrontOverlay(quads, side, modelState, active, workingEnabled)
        renderHeater(quads, definition, machine, frontFacing, side, rand, modelFacing, modelState)
    }

    /**
     * WorkableOverlayModel normally appends a same-named `_emissive` texture. The thermal hatch
     * intentionally uses only the user's ordinary front animation; its thermometer remains on the sides.
     */
    @OnlyIn(Dist.CLIENT)
    private fun renderNormalFrontOverlay(
        quads: MutableList<BakedQuad>,
        @Nullable side: Direction?,
        modelState: ModelState,
        active: Boolean,
        workingEnabled: Boolean
    ) {
        for (renderSide in Direction.values()) {
            val predicate = normalFrontOverlay.sprites[WorkableOverlayModel.OverlayFace.bySide(renderSide)]
                ?: continue
            val texture = predicate.getSprite(active, workingEnabled) ?: continue
            val quad = StaticFaceBakery.bakeFace(
                StaticFaceBakery.SLIGHTLY_OVER_BLOCK,
                renderSide,
                texture,
                modelState,
                -1,
                0,
                true,
                true
            )
            if (quad.direction == side) {
                quads.add(Quad.from(quad, overlayQuadsOffset()).rebake())
            }
        }
    }

    @OnlyIn(Dist.CLIENT)
    override fun onPrepareTextureAtlas(atlasName: ResourceLocation, register: Consumer<ResourceLocation>) {
        super.onPrepareTextureAtlas(atlasName, register)
        if (atlasName == TextureAtlas.LOCATION_BLOCKS) {
            normalFrontOverlay.registerTextureAtlas(register)
        }
    }

    private fun overlayQuadsOffset(): Float = 0.002f
}
