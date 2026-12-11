package com.gtohjs.bootstrap

import com.gtohjs.client.renderer.AmprosiumPatternBufferRenderer
import com.gtohjs.config.MEPatternBufferConfig
import com.gtohjs.machine.MESuperPatternBufferPartMachine
import com.gtocore.common.data.translation.GTOMachineTooltips
import com.gtocore.common.machine.multiblock.part.ae.MEPatternBufferProxyPartMachine
import com.gtocore.common.machine.multiblock.part.ae.PatternBufferType
import com.gtocore.utils.register.MachineRegisterUtils
import com.gtolib.api.registries.GTORegistration
import com.gregtechceu.gtceu.GTCEu
import com.gregtechceu.gtceu.api.GTValues
import com.gregtechceu.gtceu.api.machine.MachineDefinition
import com.gregtechceu.gtceu.api.machine.multiblock.PartAbility
import com.gregtechceu.gtceu.api.registry.GTRegistries
import com.gtohjs.util.ModLog
import net.minecraft.core.registries.Registries
import net.minecraft.resources.ResourceLocation
import net.minecraftforge.fml.loading.FMLEnvironment
import java.util.function.IntSupplier

/** Registers the configurable ME pattern buffer and its native GTO proxy part. */
object MESuperPatternBufferRegistration {
    @JvmField
    val BUFFER_ID: ResourceLocation =
            ResourceLocation.parse("gtocore:me_super_pattern_buffer")
    @JvmField
    val PROXY_ID: ResourceLocation =
            ResourceLocation.parse("gtocore:me_super_pattern_buffer_proxy")

    private val slot: RegistrationSlot<Definitions> =
            RegistrationSlot("ME super pattern buffer")
    private val outputAbilities = arrayOf(PartAbility.EXPORT_ITEMS, PartAbility.EXPORT_FLUIDS,
            PartAbility.DUAL_OUTPUT)
    private val requiredAbilities = arrayOf(PartAbility.IMPORT_ITEMS, PartAbility.IMPORT_FLUIDS,
            PartAbility.DUAL_INPUT, *outputAbilities)

    private data class Definitions(
        val bufferDefinition: MachineDefinition,
        val proxyDefinition: MachineDefinition
    )

    @JvmStatic
    fun register() {
        slot.register {
            val bufferDefinition = findOrRegisterBuffer()
            val proxyDefinition = findOrRegisterProxy()
            validateRegistryIdentity(bufferDefinition, BUFFER_ID)
            validateRegistryIdentity(proxyDefinition, PROXY_ID)
            registerOutputAbilitiesWithBlock(bufferDefinition)
            ModLog.info("Registered configurable ME pattern assemblies: buffer={}, proxy={}, capacity={} ({}x{}x{})",
                    BUFFER_ID, PROXY_ID, MEPatternBufferConfig.patternCount(),
                    MEPatternBufferConfig.columns(), MEPatternBufferConfig.rows(), MEPatternBufferConfig.pages())
            Definitions(bufferDefinition, proxyDefinition)
        }
    }

    private fun findOrRegisterBuffer(): MachineDefinition {
        val existing = GTRegistries.MACHINES.get(BUFFER_ID)
        if (existing != null) {
            return existing
        }
        val overlay = GTCEu.id("block/machine/part/me_pattern_buffer")
        return PatternBufferType.builder(GTORegistration.GTO, BUFFER_ID.path)
            .name("ME超级样板总成", "ME Super Pattern Buffer")
            .tier(GTValues.UHV)
            .slots(IntSupplier(MEPatternBufferConfig::patternCount))
            .machine(::MESuperPatternBufferPartMachine)
            .register()
            .also { useAmprosiumRenderer(it, overlay) }
    }

    private fun findOrRegisterProxy(): MachineDefinition {
        val existing = GTRegistries.MACHINES.get(PROXY_ID)
        if (existing != null) {
            return existing
        }
        return MachineRegisterUtils.machine(
                        PROXY_ID.getPath(),
                        "ME超级样板总成镜像",
                        ::MEPatternBufferProxyPartMachine)
                .langValue("ME Super Pattern Buffer Proxy")
                .tier(6)
                .allRotation()
                .abilities(*requiredAbilities)
                .renderer {
                    AmprosiumPatternBufferRenderer(GTValues.UHV,
                        GTCEu.id("block/machine/part/me_pattern_buffer_proxy"))
                }
                .tips(GTOMachineTooltips.AutoConnectMETooltips)
                .register()
    }

    internal fun useAmprosiumRenderer(definition: MachineDefinition, overlay: ResourceLocation) {
        if (FMLEnvironment.dist.isClient) {
            definition.setRenderer(AmprosiumPatternBufferRenderer(GTValues.UHV, overlay))
        }
    }

    internal fun registerOutputAbilitiesWithBlock(definition: MachineDefinition) {
        // GTM snapshots each ability's blocks on first use. Bind after the block
        // is registered, before common setup builds the multiblock predicates.
        GTORegistration.GTO.addRegisterCallback(Registries.BLOCK) {
            val block = definition.get()
            for (ability in outputAbilities) {
                ability.register(definition.tier, block)
            }
        }
    }

    private fun validateRegistryIdentity(definition: MachineDefinition?, id: ResourceLocation) {
        if (definition == null || GTRegistries.MACHINES.get(id) !== definition) {
            throw IllegalStateException("Missing ME super pattern registry entry: " + id)
        }
    }

    internal fun validateAbilities(definition: MachineDefinition) {
        val block = definition.get()
        val missing = requiredAbilities.filterNot { it.isApplicable(block) }
        if (missing.isNotEmpty()) {
            throw IllegalStateException("ME super pattern ability registration is incomplete for " +
                    "${definition.id}. Missing abilities: ${missing.joinToString { it.name }}")
        }
    }

    @JvmStatic
    fun validateLoaded() {
        val definitions = slot.requireRegistered()
        validateRegistryIdentity(definitions.bufferDefinition, BUFFER_ID)
        validateRegistryIdentity(definitions.proxyDefinition, PROXY_ID)
        validateAbilities(definitions.bufferDefinition)
        validateAbilities(definitions.proxyDefinition)
    }

    @JvmStatic
    fun bufferDefinition(): MachineDefinition? = slot.definition?.bufferDefinition
    @JvmStatic
    fun proxyDefinition(): MachineDefinition? = slot.definition?.proxyDefinition
}
