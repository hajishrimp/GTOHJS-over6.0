package com.gtohjs.bootstrap

import com.gto.datasynclib.annotations.SaveToDisk
import com.gto.datasynclib.annotations.SyncToClient
import com.gregtechceu.gtceu.api.transfer.key.StackInventory
import com.gtocore.common.machine.multiblock.part.ae.slots.ExportOnlyAEFluidList
import com.gtocore.common.machine.multiblock.part.ae.slots.ExportOnlyAEItemList
import com.gtohjs.adaptivenet.AdaptiveNetHatchPartMachine
import com.gtohjs.adaptivenet.AdaptiveNetTerminalPartMachine
import com.gtohjs.machine.AdvancedInfiniteIntakeHatchPartMachine
import com.gtohjs.machine.ElectromagneticThermalControlHatchPartMachine
import com.gtohjs.machine.ElectromagneticThermalControlMachine
import com.gtohjs.machine.HyperdimensionalCoilMachine
import com.gtohjs.machine.ManaConverterMachine
import com.gtohjs.machine.solar.SolarStationMachine
import com.gtohjs.machine.MEInputAssemblyPartMachine
import com.gtohjs.machine.MEOutputCapablePatternBufferPartMachine
import com.gtohjs.machine.MEStockingInputAssemblyPartMachine
import com.gtohjs.machine.MESuperWildcardPatternBufferPartMachine
import com.gtolib.api.machine.heat.HeatHandler
import java.lang.reflect.Field
import java.lang.reflect.Modifier

/** Guards the persisted field names and current DataSync contracts during startup. */
object MachineFieldContracts {
    private data class FieldContract(
        val name: String,
        val descriptor: String,
        val isFinal: Boolean = false,
        val visibility: Int = Modifier.PRIVATE,
        val save: SaveToDisk? = null,
        val sync: SyncToClient? = null
    ) {
        fun matches(field: Field): Boolean {
            val expectedModifiers = visibility or if (isFinal) Modifier.FINAL else 0
            return field.type.descriptorString() == descriptor &&
                field.modifiers == expectedModifiers &&
                field.getAnnotation(SaveToDisk::class.java) == save &&
                field.getAnnotation(SyncToClient::class.java) == sync
        }
    }

    private val expected = mapOf(
        AdaptiveNetHatchPartMachine::class.java to listOf(
            FieldContract(
                "container",
                "Lcom/gregtechceu/gtceu/api/machine/trait/NotifiableEnergyContainer;",
                isFinal = true,
                save = SaveToDisk()
            ),
            FieldContract("frequency", "J", save = SaveToDisk(), sync = SyncToClient()),
            FieldContract("connected", "Z", save = SaveToDisk(), sync = SyncToClient()),
            FieldContract("configuredTier", "I", sync = SyncToClient()),
            FieldContract("effectiveRate", "J", sync = SyncToClient()),
            FieldContract("placedOwner", "Ljava/util/UUID;", save = SaveToDisk()),
            FieldContract("priority", "I", save = SaveToDisk())
        ),
        AdaptiveNetTerminalPartMachine::class.java to listOf(
            FieldContract("frequency", "J", save = SaveToDisk()),
            FieldContract(
                "templates",
                StackInventory::class.java.descriptorString(),
                isFinal = true,
                save = SaveToDisk()
            )
        ),
        AdvancedInfiniteIntakeHatchPartMachine::class.java to listOf(
            FieldContract(
                "filterMode",
                "I",
                save = SaveToDisk(defaultValue = "0"),
                sync = SyncToClient(scheduleUpdate = true)
            ),
            FieldContract(
                "autoOutputFluids",
                "Z",
                save = SaveToDisk(defaultValue = "true"),
                sync = SyncToClient(scheduleUpdate = true)
            ),
            FieldContract("allowInputFromOutputSideFluids", "Z", save = SaveToDisk(defaultValue = "false")),
            FieldContract(
                "outputFacingFluids",
                "Lnet/minecraft/core/Direction;",
                save = SaveToDisk(),
                sync = SyncToClient(scheduleUpdate = true)
            ),
            FieldContract("isWorking", "Z", sync = SyncToClient(scheduleUpdate = true))
        ),
        ElectromagneticThermalControlHatchPartMachine::class.java to listOf(
            FieldContract(
                "heatContainer",
                HeatHandler::class.java.descriptorString(),
                isFinal = true,
                save = SaveToDisk()
            ),
            FieldContract("storedHeatOutputFacing", "Lnet/minecraft/core/Direction;", save = SaveToDisk())
        ),
        ElectromagneticThermalControlMachine::class.java to listOf(
            FieldContract(
                "heatContainer",
                HeatHandler::class.java.descriptorString(),
                isFinal = true,
                save = SaveToDisk(),
                sync = SyncToClient()
            ),
            FieldContract(
                "targetTemperature",
                "J",
                save = SaveToDisk(defaultValue = "300"),
                sync = SyncToClient(scheduleUpdate = true)
            ),
            FieldContract(
                "heatOutputFacing",
                "Lnet/minecraft/core/Direction;",
                save = SaveToDisk(),
                sync = SyncToClient(scheduleUpdate = true)
            )
        ),
        HyperdimensionalCoilMachine::class.java to listOf(
            FieldContract("configuredParallel", "J", save = SaveToDisk(), sync = SyncToClient()),
            FieldContract("configuredThread", "I", save = SaveToDisk(), sync = SyncToClient())
        ),
        SolarStationMachine::class.java to listOf(
            FieldContract("steamMode", "Z", save = SaveToDisk(defaultValue = "false"),
                    sync = SyncToClient(scheduleUpdate = true)),
            FieldContract("carryFE", "J", save = SaveToDisk()),
            FieldContract("paidSteam", "J", save = SaveToDisk())
        ),
        ManaConverterMachine::class.java to listOf(
            FieldContract(
                "manaToElectricity",
                "Z",
                save = SaveToDisk(defaultValue = "false"),
                sync = SyncToClient(scheduleUpdate = true)
            ),
            FieldContract(
                "workingEnabled",
                "Z",
                save = SaveToDisk(defaultValue = "true"),
                sync = SyncToClient(scheduleUpdate = true)
            ),
            FieldContract("active", "Z", sync = SyncToClient())
        ),
        MEInputAssemblyPartMachine::class.java to listOf(
            FieldContract(
                "itemHandler",
                ExportOnlyAEItemList::class.java.descriptorString(),
                isFinal = true,
                visibility = Modifier.PROTECTED,
                save = SaveToDisk()
            ),
            FieldContract(
                "fluidHandler",
                ExportOnlyAEFluidList::class.java.descriptorString(),
                isFinal = true,
                visibility = Modifier.PROTECTED,
                save = SaveToDisk()
            ),
            FieldContract(
                "circuitInventory",
                "Lcom/gregtechceu/gtceu/api/machine/trait/NotifiableInventory;",
                isFinal = true,
                visibility = Modifier.PROTECTED,
                save = SaveToDisk()
            ),
            FieldContract("priority", "I", save = SaveToDisk(defaultValue = "0"))
        ),
        MEOutputCapablePatternBufferPartMachine::class.java to listOf(
            FieldContract(
                "gtohjsOutputItems",
                "Lcom/gregtechceu/gtceu/integration/ae2/utils/KeyStorage;",
                isFinal = true,
                save = SaveToDisk()
            ),
            FieldContract(
                "gtohjsOutputFluids",
                "Lcom/gregtechceu/gtceu/integration/ae2/utils/KeyStorage;",
                isFinal = true,
                save = SaveToDisk()
            )
        ),
        MEStockingInputAssemblyPartMachine::class.java to listOf(
            FieldContract("autoPullMode", "I", save = SaveToDisk(defaultValue = "0"))
        ),
        MESuperWildcardPatternBufferPartMachine::class.java to listOf(
            FieldContract("autoDetectedRecipeType", "Z", save = SaveToDisk()),
            FieldContract("patternPriority", "I", save = SaveToDisk()),
            FieldContract("maxFluidsOutput", "I", save = SaveToDisk()),
            FieldContract("maxItemsOutput", "I", save = SaveToDisk()),
            FieldContract(
                "blacklistedItems",
                "Lcom/gregtechceu/gtceu/api/transfer/key/StackInventory;",
                isFinal = true,
                save = SaveToDisk()
            ),
            FieldContract(
                "blacklistedItemsStorageTransfer",
                "Lcom/lowdragmc/lowdraglib/misc/ItemStackTransfer;",
                isFinal = true,
                save = SaveToDisk()
            ),
            FieldContract(
                "blacklistedFluids",
                "Lcom/gregtechceu/gtceu/api/transfer/key/KeyInventory;",
                isFinal = true,
                save = SaveToDisk()
            ),
            FieldContract(
                "blacklistedAltProcessableMachines",
                "Lcom/gregtechceu/gtceu/api/transfer/key/StackInventory;",
                isFinal = true,
                save = SaveToDisk()
            ),
            FieldContract(
                "blacklistedAltProcessableMachinesStorageTransfer",
                "Lcom/lowdragmc/lowdraglib/misc/ItemStackTransfer;",
                isFinal = true,
                save = SaveToDisk()
            )
        )
    )

    @JvmStatic
    fun validateLoaded() {
        for ((owner, contracts) in expected) {
            val actual = owner.declaredFields
                .filter { it.isAnnotationPresent(SaveToDisk::class.java) || it.isAnnotationPresent(SyncToClient::class.java) }
                .associateBy(Field::getName)
            val expectedNames = contracts.map(FieldContract::name).toSet()
            check(actual.keys == expectedNames) {
                "Persisted/synchronized field names differ for ${owner.name}: expected=$expectedNames, actual=${actual.keys}"
            }
            for (contract in contracts) {
                val field = actual.getValue(contract.name)
                check(contract.matches(field)) {
                    "Persisted/synchronized field contract changed for ${owner.name}.${field.name}: " +
                        "expected=$contract, actual=${Modifier.toString(field.modifiers)} " +
                        "${field.type.descriptorString()} ${field.annotations.contentToString()}"
                }
            }
        }
    }
}
