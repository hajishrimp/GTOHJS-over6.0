package com.gtohjs.bootstrap

import com.gregtechceu.gtceu.api.cover.CoverDefinition
import com.gregtechceu.gtceu.api.registry.GTRegistries
import com.gregtechceu.gtceu.client.renderer.cover.SimpleCoverRenderer
import com.gtohjs.GTOHJS
import com.gtohjs.cover.VacuumCoverBehavior
import com.gtohjs.util.ModLog
import net.minecraft.resources.ResourceLocation

/** Registers the vacuum cover while GTCEu's cover registry is still mutable. */
object VacuumCoverRegistration {
    @JvmField
    val ID: ResourceLocation = GTOHJS.id("vacuum_cover")

    private var definition: CoverDefinition? = null
    private var state = State.NOT_STARTED

    @JvmStatic
    @Synchronized
    fun register() {
        if (state == State.REGISTERED) {
            return
        }

        val existing = GTRegistries.COVERS.get(ID)
        if (existing != null) {
            definition = existing
            state = State.REGISTERED
            return
        }

        state = State.REGISTERING
        val created = CoverDefinition(
                ID,
                ::VacuumCoverBehavior,
                SimpleCoverRenderer(GTOHJS.id("block/cover/vacuum_cover")))
        definition = created
        GTRegistries.COVERS.register(ID, created)

        if (GTRegistries.COVERS.get(ID) !== definition) {
            state = State.FAILED
            throw IllegalStateException("Vacuum cover registration failed: " + ID)
        }
        state = State.REGISTERED
        ModLog.info("Registered vacuum cover {} with vacuum tier {}", ID, VacuumCoverBehavior.VACUUM_TIER)
    }

    @JvmStatic
    fun definition(): CoverDefinition {
        val definition = definition
        if (definition == null) {
            throw IllegalStateException("Vacuum cover definition was requested before native cover registration")
        }
        return definition
    }

    @JvmStatic
    fun validateLoaded() {
        if (state != State.REGISTERED || definition == null || GTRegistries.COVERS.get(ID) !== definition) {
            throw IllegalStateException("Vacuum cover is not registered correctly: state=" + state)
        }
    }

    @JvmStatic
    fun state(): State = state

    enum class State {
        NOT_STARTED,
        REGISTERING,
        REGISTERED,
        FAILED
    }
}
