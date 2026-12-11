package com.gtohjs.item

import com.gregtechceu.gtceu.api.gui.GuiTextures
import com.gregtechceu.gtceu.api.item.component.IItemUIFactory
import com.gtohjs.util.ModLog.error
import com.gtohjs.util.ModLog.info
import com.lowdragmc.lowdraglib.gui.factory.HeldItemUIFactory
import com.lowdragmc.lowdraglib.gui.factory.HeldItemUIFactory.HeldItemHolder
import com.lowdragmc.lowdraglib.gui.modular.ModularUI
import com.lowdragmc.lowdraglib.gui.texture.GuiTextureGroup
import com.lowdragmc.lowdraglib.gui.texture.TextTexture
import com.lowdragmc.lowdraglib.gui.util.ClickData
import com.lowdragmc.lowdraglib.gui.widget.ButtonWidget
import com.lowdragmc.lowdraglib.gui.widget.LabelWidget
import com.lowdragmc.lowdraglib.gui.widget.TextFieldWidget
import com.lowdragmc.lowdraglib.gui.widget.WidgetGroup
import com.lowdragmc.lowdraglib.utils.LocalizationUtils
import net.minecraft.core.BlockPos
import net.minecraft.core.BlockPos.MutableBlockPos
import net.minecraft.nbt.CompoundTag
import net.minecraft.nbt.ListTag
import net.minecraft.nbt.StringTag
import net.minecraft.nbt.Tag
import net.minecraft.network.chat.Component
import net.minecraft.resources.ResourceLocation
import net.minecraft.server.level.ServerPlayer
import net.minecraft.world.InteractionHand
import net.minecraft.world.InteractionResult
import net.minecraft.world.InteractionResultHolder
import net.minecraft.world.entity.player.Player
import net.minecraft.world.item.Item
import net.minecraft.world.item.ItemStack
import net.minecraft.world.item.context.UseOnContext
import net.minecraft.world.level.Level
import net.minecraft.world.level.block.Blocks
import net.minecraftforge.registries.ForgeRegistries
import java.io.IOException
import java.util.*
import java.util.function.Consumer
import java.util.function.Function
import java.util.function.Supplier
import kotlin.math.max
import kotlin.math.min

/** Configurable, portable two-point structure scanner and GTO source exporter. */
class MultiblockStructureGeneratorBehavior private constructor() : IItemUIFactory {
    override fun createUI(holder: HeldItemHolder, player: Player?): ModularUI {
        val configPage = WidgetGroup(8, 8, 324, 304)
        configPage.setBackground(GuiTextures.BACKGROUND_INVERSE)

        configPage.addWidget(
            LabelWidget(
                10, 8,
                Component.translatable("gtohjs.structure_generator.title")
            ).apply { setColor(0xFAF9F6) }
        )
        configPage.addWidget(LabelWidget(10, 29, Supplier {
            LocalizationUtils.format(
                "gtohjs.structure_generator.machine_type_label"
            )
        }).apply { setColor(0xFAF9F6) })

        val electricOptions = WidgetGroup(10, 52, 304, 150)
        electricOptions.addWidget(LabelWidget(0, 3, Supplier {
            LocalizationUtils.format(
                "gtohjs.structure_generator.energy_type"
            )
        }).apply { setColor(0xFAF9F6) })
        electricOptions.addWidget(LabelWidget(0, 25, Supplier {
            LocalizationUtils.format(
                "gtohjs.structure_generator.energy_max"
            )
        }).apply { setColor(0xFAF9F6) })
        electricOptions.addWidget(
            numberField(
                holder,
                218,
                21,
                74,
                1,
                64,
                Function { config: MachineConfig -> config.energyMax },
                ConfigMutator { config: MachineConfig, value: Int -> config.copy(energyMax = value).normalized() })
        )
        electricOptions.addWidget(LabelWidget(0, 47, Supplier {
            LocalizationUtils.format(
                "gtohjs.structure_generator.maintenance"
            )
        }).apply { setColor(0xFAF9F6) })
        electricOptions.addWidget(
            toggle(
                holder, 218, 43, Function { config: MachineConfig -> config.maintenanceRequired },
                ToggleMutator { config: MachineConfig, value: Boolean -> config.copy(maintenanceRequired = value).normalized() })
        )
        electricOptions.addWidget(LabelWidget(0, 69, Supplier {
            LocalizationUtils.format(
                "gtohjs.structure_generator.input_max"
            )
        }).apply { setColor(0xFAF9F6) })
        electricOptions.addWidget(
            numberField(
                holder,
                218,
                65,
                74,
                -1,
                64,
                Function { config: MachineConfig -> config.inputMax },
                ConfigMutator { config: MachineConfig, value: Int -> config.copy(inputMax = value).normalized() })
        )
        electricOptions.addWidget(LabelWidget(0, 91, Supplier {
            LocalizationUtils.format(
                "gtohjs.structure_generator.output_max"
            )
        }).apply { setColor(0xFAF9F6) })
        electricOptions.addWidget(
            numberField(
                holder,
                218,
                87,
                74,
                -1,
                64,
                Function { config: MachineConfig -> config.outputMax },
                ConfigMutator { config: MachineConfig, value: Int -> config.copy(outputMax = value).normalized() })
        )
        electricOptions.addWidget(LabelWidget(0, 113, Supplier {
            LocalizationUtils.format(
                "gtohjs.structure_generator.parallel"
            )
        }).apply { setColor(0xFAF9F6) })
        electricOptions.addWidget(
            toggle(
                holder, 218, 109, Function { config: MachineConfig -> config.parallelAllowed },
                ToggleMutator { config: MachineConfig, value: Boolean -> config.copy(parallelAllowed = value).normalized() })
        )
        electricOptions.addWidget(LabelWidget(0, 135, Supplier {
            LocalizationUtils.format(
                "gtohjs.structure_generator.accelerate"
            )
        }).apply { setColor(0xFAF9F6) })
        electricOptions.addWidget(
            toggle(
                holder, 218, 131, Function { config: MachineConfig -> config.accelerateAllowed },
                ToggleMutator { config: MachineConfig, value: Boolean -> config.copy(accelerateAllowed = value).normalized() })
        )
        configPage.addWidget(electricOptions)

        val steamOptions = WidgetGroup(10, 52, 304, 100)
        steamOptions.addWidget(LabelWidget(0, 3, Supplier {
            LocalizationUtils.format(
                "gtohjs.structure_generator.steam_type"
            )
        }).apply { setColor(0xFAF9F6) })
        steamOptions.addWidget(LabelWidget(0, 25, Supplier {
            LocalizationUtils.format(
                "gtohjs.structure_generator.steam_input_default"
            )
        }).apply { setColor(0xFAF9F6) })
        steamOptions.addWidget(LabelWidget(0, 47, Supplier {
            LocalizationUtils.format(
                "gtohjs.structure_generator.input_max"
            )
        }).apply { setColor(0xFAF9F6) })
        steamOptions.addWidget(
            numberField(
                holder,
                218,
                43,
                74,
                -1,
                64,
                Function { config: MachineConfig -> config.inputMax },
                ConfigMutator { config: MachineConfig, value: Int -> config.copy(inputMax = value).normalized() })
        )
        steamOptions.addWidget(LabelWidget(0, 69, Supplier {
            LocalizationUtils.format(
                "gtohjs.structure_generator.output_max"
            )
        }).apply { setColor(0xFAF9F6) })
        steamOptions.addWidget(
            numberField(
                holder,
                218,
                65,
                74,
                -1,
                64,
                Function { config: MachineConfig -> config.outputMax },
                ConfigMutator { config: MachineConfig, value: Int -> config.copy(outputMax = value).normalized() })
        )
        configPage.addWidget(steamOptions)

        val initialConfig: MachineConfig = readConfig(holder.getHeld())
        electricOptions.setVisible(!initialConfig.steam)
        steamOptions.setVisible(initialConfig.steam)
        configPage.addWidget(
            dynamicButton(
                10, 26, 304, 20,
                Supplier { machineTypeText(holder.getHeld()) }, Consumer { click: ClickData? ->
                    val next: MachineConfig =
                        readConfig(holder.getHeld()).let { it.copy(steam = !it.steam).normalized() }
                    if (!click!!.isRemote) setConfig(holder, next)
                    electricOptions.setVisible(!next.steam)
                    steamOptions.setVisible(next.steam)
                })
        )

        configPage.addWidget(
            LabelWidget(10, 211, Supplier { selectionStatus(holder.getHeld()) })
                .apply { setColor(0xFAF9F6) }
        )
        configPage.addWidget(
            LabelWidget(10, 228, Supplier { roleStatus(holder.getHeld()) })
                .apply { setColor(0xFAF9F6) }
        )
        configPage.addWidget(
            uiButton(
                10, 252, 96, 20,
                "gtohjs.structure_generator.begin", Consumer { click: ClickData? ->
                    val serverPlayer = holder.getPlayer() as? ServerPlayer
                    if (!click!!.isRemote && serverPlayer != null) {
                        clearSelectionData(holder.getHeld())
                        holder.markAsDirty()
                        serverPlayer.closeContainer()
                        promptNext(serverPlayer, holder.getHeld())
                    }
                })
        )
        configPage.addWidget(
            uiButton(
                114, 252, 96, 20,
                "gtohjs.structure_generator.export", Consumer { click: ClickData? ->
                    val serverPlayer = holder.getPlayer() as? ServerPlayer
                    if (!click!!.isRemote && serverPlayer != null) {
                        exportSnapshot(holder.getHeld(), serverPlayer)
                    }
                })
        )
        configPage.addWidget(
            uiButton(
                218, 252, 96, 20,
                "gtohjs.structure_generator.clear", Consumer { click: ClickData? ->
                    val serverPlayer = holder.getPlayer() as? ServerPlayer
                    if (!click!!.isRemote && serverPlayer != null) {
                        clearSelectionData(holder.getHeld())
                        holder.markAsDirty()
                        serverPlayer.sendSystemMessage(
                            Component.translatable(
                                "gtohjs.structure_generator.cleared"
                            )
                        )
                    }
                })
        )

        return ModularUI(340, 320, holder, player)
            .background(GuiTextures.BACKGROUND)
            .widget(configPage)
    }

    override fun onItemUseFirst(stack: ItemStack, context: UseOnContext): InteractionResult {
        val player = context.getPlayer()
        if (player == null) return InteractionResult.PASS
        val level = context.getLevel()
        val clickedPos = context.getClickedPos()
        if (level.isClientSide) return InteractionResult.SUCCESS

        if (player.isShiftKeyDown()) {
            clearSelectionData(stack)
            player.sendSystemMessage(Component.translatable("gtohjs.structure_generator.cleared"))
            return InteractionResult.CONSUME
        }

        val tag = stack.getOrCreateTag()
        if (!hasPoint(tag, POINT_A)) {
            writePoint(tag, POINT_A, clickedPos)
            tag.remove(SNAPSHOT)
            player.sendSystemMessage(
                Component.translatable(
                    "gtohjs.structure_generator.point_a_set",
                    formatPos(clickedPos)
                )
            )
            promptNext(player, stack)
            return InteractionResult.CONSUME
        }
        if (!hasPoint(tag, POINT_B)) {
            writePoint(tag, POINT_B, clickedPos)
            tag.remove(SNAPSHOT)
            player.sendSystemMessage(
                Component.translatable(
                    "gtohjs.structure_generator.point_b_set",
                    formatPos(clickedPos)
                )
            )
            promptNext(player, stack)
            return InteractionResult.CONSUME
        }

        val role: String? = nextRole(stack)
        if (role == null) {
            clearSelectionData(stack)
            writePoint(stack.getOrCreateTag(), POINT_A, clickedPos)
            player.sendSystemMessage(
                Component.translatable(
                    "gtohjs.structure_generator.point_a_reset",
                    formatPos(clickedPos)
                )
            )
            promptNext(player, stack)
            return InteractionResult.CONSUME
        }
        selectRole(stack, level, clickedPos, role, player)
        return InteractionResult.CONSUME
    }

    override fun use(
        item: Item?,
        level: Level,
        player: Player,
        usedHand: InteractionHand
    ): InteractionResultHolder<ItemStack?> {
        val stack = player.getItemInHand(usedHand)
        if (player.isShiftKeyDown()) {
            if (!level.isClientSide) {
                clearSelectionData(stack)
                player.sendSystemMessage(Component.translatable("gtohjs.structure_generator.cleared"))
            }
        } else if (player is ServerPlayer) {
            HeldItemUIFactory.INSTANCE.openUI(player, usedHand)
        }
        return InteractionResultHolder.success<ItemStack?>(stack)
    }

    @JvmRecord
    data class MachineConfig(
        val steam: Boolean, val energyMax: Int, val maintenanceRequired: Boolean,
        val inputMax: Int, val outputMax: Int, val parallelAllowed: Boolean,
        val accelerateAllowed: Boolean
    ) {
        internal fun normalized(): MachineConfig {
            return MachineConfig(
                steam, max(1, min(64, energyMax)),
                if (steam) false else maintenanceRequired, normalizeLimit(inputMax), normalizeLimit(outputMax),
                if (steam) false else parallelAllowed, if (steam) false else accelerateAllowed
            )
        }

        internal fun writeTo(root: CompoundTag) {
            val tag = CompoundTag()
            tag.putBoolean("steam", steam)
            tag.putInt("energy_max", energyMax)
            tag.putBoolean("maintenance", maintenanceRequired)
            tag.putInt("input_max", inputMax)
            tag.putInt("output_max", outputMax)
            tag.putBoolean("parallel", parallelAllowed)
            tag.putBoolean("accelerate", accelerateAllowed)
            root.put(CONFIG, tag)
        }

        companion object {
            val DEFAULT = MachineConfig(true, 1, false, -1, -1, false, false)

            private fun normalizeLimit(value: Int): Int {
                return max(-1, min(64, value))
            }
        }
    }

    private fun interface ConfigMutator {
        fun apply(config: MachineConfig, value: Int): MachineConfig
    }

    private fun interface ToggleMutator {
        fun apply(config: MachineConfig, value: Boolean): MachineConfig
    }

    class StructureSnapshot(
        @get:JvmName("minX") val minX: Int,
        @get:JvmName("minY") val minY: Int,
        @get:JvmName("minZ") val minZ: Int,
        @get:JvmName("maxX") val maxX: Int,
        @get:JvmName("maxY") val maxY: Int,
        @get:JvmName("maxZ") val maxZ: Int,
        @get:JvmName("placeholderBlock") val placeholderBlock: String?,
        rows: List<String?>,
        blockSymbols: Map<String?, Char?>,
        @get:JvmName("solidBlocks") val solidBlocks: Int,
        @get:JvmName("config") val config: MachineConfig,
        roleBlocks: Map<String?, String?>,
        @get:JvmName("abilityCasingBlock") val abilityCasingBlock: String?
    ) {
        fun width(): Int {
            return maxX - minX + 1
        }

        fun height(): Int {
            return maxY - minY + 1
        }

        fun depth(): Int {
            return maxZ - minZ + 1
        }

        internal fun toTag(): CompoundTag {
            val tag = CompoundTag()
            tag.putInt("schema", SNAPSHOT_SCHEMA)
            tag.putInt("min_x", minX)
            tag.putInt("min_y", minY)
            tag.putInt("min_z", minZ)
            tag.putInt("max_x", maxX)
            tag.putInt("max_y", maxY)
            tag.putInt("max_z", maxZ)
            tag.putString("placeholder_block", placeholderBlock!!)
            tag.putString("ability_casing_block", abilityCasingBlock!!)
            tag.putInt("solid_blocks", solidBlocks)
            val configTag = CompoundTag()
            config.normalized().writeTo(configTag)
            tag.put("config", configTag.getCompound(CONFIG))
            val roleTag = CompoundTag()
            roleBlocks.forEach { (key: String?, value: String?) -> roleTag.putString(key!!, value!!) }
            tag.put("roles", roleTag)

            val palette = ListTag()
            blockSymbols.forEach { (blockId: String?, symbol: Char?) ->
                val entry = CompoundTag()
                entry.putString("block", blockId!!)
                entry.putString("symbol", symbol.toString())
                palette.add(entry)
            }
            tag.put("palette", palette)
            val rowTags = ListTag()
            rows.forEach(Consumer { row: String? -> rowTags.add(StringTag.valueOf(row!!)) })
            tag.put("rows", rowTags)
            return tag
        }

        internal fun mappingComment(): String {
            val result = StringBuilder()
            result.append("// Machine type: ").append(if (config.steam) "steam" else "electric").append('\n')
            result.append("// Energy hatch max: ").append(config.energyMax).append('\n')
            result.append("// Input hatch max: ").append(config.inputMax).append('\n')
            result.append("// Output hatch max: ").append(config.outputMax).append('\n')
            result.append("// Maintenance required: ").append(config.maintenanceRequired).append('\n')
            result.append("// Parallel hatch allowed: ").append(config.parallelAllowed).append('\n')
            result.append("// Accelerate hatch allowed: ").append(config.accelerateAllowed).append('\n')
            result.append("// Ability casing: ").append(abilityCasingBlock).append('\n')
            roleBlocks.forEach { (role: String?, block: String?) ->
                result.append("// Role '").append(role).append("' = ")
                    .append(block).append('\n')
            }
            blockSymbols.forEach { (id: String?, symbol: Char?) ->
                result.append("//   '").append(symbol).append("' = ")
                    .append(id).append('\n')
            }
            return result.toString()
        }

        @get:JvmName("rows") val rows: List<String?>
        @get:JvmName("blockSymbols") val blockSymbols: Map<String?, Char?>
        @get:JvmName("roleBlocks") val roleBlocks: Map<String?, String?>

        init {
            this.rows = java.util.List.copyOf(rows)
            this.blockSymbols = Collections.unmodifiableMap(LinkedHashMap(blockSymbols))
            this.roleBlocks = Collections.unmodifiableMap(LinkedHashMap(roleBlocks))
        }

        override fun equals(other: Any?): Boolean =
            other is StructureSnapshot &&
                minX == other.minX &&
                minY == other.minY &&
                minZ == other.minZ &&
                maxX == other.maxX &&
                maxY == other.maxY &&
                maxZ == other.maxZ &&
                placeholderBlock == other.placeholderBlock &&
                rows == other.rows &&
                blockSymbols == other.blockSymbols &&
                solidBlocks == other.solidBlocks &&
                config == other.config &&
                roleBlocks == other.roleBlocks &&
                abilityCasingBlock == other.abilityCasingBlock

        override fun hashCode(): Int {
            var hash = minX
            hash = 31 * hash + minY
            hash = 31 * hash + minZ
            hash = 31 * hash + maxX
            hash = 31 * hash + maxY
            hash = 31 * hash + maxZ
            hash = 31 * hash + (placeholderBlock?.hashCode() ?: 0)
            hash = 31 * hash + rows.hashCode()
            hash = 31 * hash + blockSymbols.hashCode()
            hash = 31 * hash + solidBlocks
            hash = 31 * hash + config.hashCode()
            hash = 31 * hash + roleBlocks.hashCode()
            hash = 31 * hash + (abilityCasingBlock?.hashCode() ?: 0)
            return hash
        }

        override fun toString(): String =
            "StructureSnapshot[minX=$minX, minY=$minY, minZ=$minZ, maxX=$maxX, maxY=$maxY, maxZ=$maxZ, " +
                "placeholderBlock=$placeholderBlock, rows=$rows, blockSymbols=$blockSymbols, solidBlocks=$solidBlocks, " +
                "config=$config, roleBlocks=$roleBlocks, abilityCasingBlock=$abilityCasingBlock]"

        companion object {
            internal fun fromTag(tag: CompoundTag): StructureSnapshot? {
                if (tag.getInt("schema") != SNAPSHOT_SCHEMA) return null
                val minX = tag.getInt("min_x")
                val minY = tag.getInt("min_y")
                val minZ = tag.getInt("min_z")
                val maxX = tag.getInt("max_x")
                val maxY = tag.getInt("max_y")
                val maxZ = tag.getInt("max_z")
                val width = maxX - minX + 1
                val height = maxY - minY + 1
                val depth = maxZ - minZ + 1
                val volume = width.toLong() * height * depth
                if (width < 1 || height < 1 || depth < 1 || width > MAX_AXIS || height > MAX_AXIS || depth > MAX_AXIS || volume > MAX_VOLUME) return null
                val placeholder = tag.getString("placeholder_block")
                if (ResourceLocation.tryParse(placeholder) == null) return null
                val abilityCasingBlock = tag.getString("ability_casing_block")
                if (ResourceLocation.tryParse(abilityCasingBlock) == null) return null

                val configTag = tag.getCompound("config")
                val config = MachineConfig(
                    configTag.getBoolean("steam"), configTag.getInt("energy_max"),
                    configTag.getBoolean("maintenance"), configTag.getInt("input_max"),
                    configTag.getInt("output_max"), configTag.getBoolean("parallel"),
                    configTag.getBoolean("accelerate")
                ).normalized()
                val roleTag = tag.getCompound("roles")
                val roleBlocks: MutableMap<String?, String?> = LinkedHashMap<String?, String?>()
                for (role in roleTag.getAllKeys()) {
                    if (!StructureSelectionRoles.ROLE_ORDER.contains(role)) return null
                    val block = roleTag.getString(role)
                    if (ResourceLocation.tryParse(block) == null) return null
                    roleBlocks.put(role, block)
                }
                for (role in StructureSelectionRoles.ROLE_ORDER) {
                    if (roleEnabled(config, role) != roleBlocks.containsKey(role)) return null
                }
                val availableRoleSymbols: MutableSet<Char?> = HashSet<Char?>()
                for (roles in rolesByBlock(roleBlocks).values) {
                    availableRoleSymbols.add(roleSymbol(roles))
                }

                val palette = tag.getList("palette", Tag.TAG_COMPOUND.toInt())
                if (palette.size > SYMBOLS.length) return null
                val blockSymbols: MutableMap<String?, Char?> = LinkedHashMap<String?, Char?>()
                val usedSymbols: MutableSet<Char?> = HashSet<Char?>()
                for (index in palette.indices) {
                    val entry = palette.getCompound(index)
                    val blockId = entry.getString("block")
                    val symbolText = entry.getString("symbol")
                    if (ResourceLocation.tryParse(blockId) == null || symbolText.length != 1) return null
                    val symbol = symbolText.get(0)
                    if (symbol == CONTROLLER || symbol == ENERGY || symbol == STEAM || symbol == INPUT || symbol == OUTPUT || symbol == MAINTENANCE || symbol == PARALLEL || symbol == ACCELERATE || symbol == ' ' || !usedSymbols.add(
                            symbol
                        ) || blockSymbols.put(blockId, symbol) != null
                    ) {
                        return null
                    }
                }

                val rowTags = tag.getList("rows", Tag.TAG_STRING.toInt())
                if (rowTags.size != height * depth) return null
                val rows: MutableList<String?> = ArrayList<String?>(rowTags.size)
                var solidBlocks = 0
                var controllerCount = 0
                for (index in rowTags.indices) {
                    val row = rowTags.getString(index)
                    if (row.length != width) return null
                    for (column in 0..<row.length) {
                        val symbol = row.get(column)
                        if (symbol != ' ') solidBlocks++
                        if (symbol == CONTROLLER) controllerCount++
                        val roleSymbol =
                            symbol == CONTROLLER || symbol == ENERGY || symbol == STEAM || symbol == INPUT || symbol == OUTPUT || symbol == MAINTENANCE || symbol == PARALLEL || symbol == ACCELERATE
                        if (roleSymbol && symbol != CONTROLLER && !availableRoleSymbols.contains(symbol)) return null
                        if (symbol != ' ' && !roleSymbol && !usedSymbols.contains(symbol)) return null
                    }
                    rows.add(row)
                }
                if (controllerCount != 1) return null
                return StructureSnapshot(
                    minX, minY, minZ, maxX, maxY, maxZ, placeholder,
                    rows, blockSymbols, solidBlocks, config, roleBlocks, abilityCasingBlock
                )
            }
        }
    }

    companion object {
        @JvmField
        val INSTANCE: MultiblockStructureGeneratorBehavior = MultiblockStructureGeneratorBehavior()

        private const val POINT_A = "point_a"
        private const val POINT_B = "point_b"
        private const val PLACEHOLDER = "placeholder"
        private val PLACEHOLDER_BLOCK: String = PLACEHOLDER + "_block"
        private const val CONFIG = "machine_config"
        private const val SNAPSHOT = "structure_snapshot"
        private const val SNAPSHOT_SCHEMA = 4
        private const val MAX_AXIS = 32
        private const val MAX_VOLUME = 32768L

        // These symbols are reserved for configurable machine abilities.
        private const val ENERGY = 'E'
        private const val INPUT = 'I'
        private const val OUTPUT = 'O'
        private const val MAINTENANCE = 'M'
        private const val PARALLEL = 'P'
        private const val ACCELERATE = 'A'
        private const val STEAM = 'T'
        private const val CONTROLLER = 'S'
        private const val SYMBOLS = "BCDFGHJKLNQRUVWXYZbcdfghjklnqruvwxyz0123456789"

        private fun numberField(
            holder: HeldItemHolder, x: Int, y: Int,
            width: Int, min: Int, max: Int,
            getter: Function<MachineConfig?, Int?>,
            mutator: ConfigMutator
        ): TextFieldWidget? {
            val field = TextFieldWidget(
                x, y, width, 16,
                Supplier { getter.apply(readConfig(holder.getHeld())).toString() }, Consumer { value: String? ->
                    if (holder.isRemote()) return@Consumer
                    try {
                        val parsed = value!!.trim { it <= ' ' }.toInt()
                        Companion.setConfig(holder, mutator.apply(readConfig(holder.getHeld()), parsed))
                    } catch (ignored: NumberFormatException) {
                        // Keep the last valid value while the player is editing.
                    }
                })
            return field.setNumbersOnly(min, max).setBordered(true).setTextColor(0xFAF9F6)
        }

        private fun toggle(
            holder: HeldItemHolder, x: Int, y: Int,
            getter: Function<MachineConfig?, Boolean?>,
            mutator: ToggleMutator
        ): ButtonWidget? {
            return dynamicButton(x, y, 74, 16, Supplier {
                LocalizationUtils.format(
                    if (getter.apply(readConfig(holder.getHeld())) == true) "gtohjs.structure_generator.yes" else "gtohjs.structure_generator.no"
                )
            }, Consumer { click: ClickData? ->
                val next = !getter.apply(readConfig(holder.getHeld()))!!
                if (!click!!.isRemote) {
                    Companion.setConfig(holder, mutator.apply(readConfig(holder.getHeld()), next))
                }
            })
        }

        private fun uiButton(
            x: Int, y: Int, width: Int, height: Int, textKey: String?,
            callback: Consumer<ClickData?>?
        ): ButtonWidget? {
            return ButtonWidget(
                x, y, width, height,
                GuiTextureGroup(GuiTextures.BUTTON, TextTexture(textKey)), callback
            )
                .setHoverBorderTexture(1, -1)
        }

        private fun dynamicButton(
            x: Int, y: Int, width: Int, height: Int,
            textSupplier: Supplier<String?>?,
            callback: Consumer<ClickData?>?
        ): ButtonWidget? {
            return ButtonWidget(
                x, y, width, height,
                GuiTextureGroup(GuiTextures.BUTTON, TextTexture(textSupplier)), callback
            )
                .setHoverBorderTexture(1, -1)
        }

        private fun selectRole(stack: ItemStack, level: Level, position: BlockPos, role: String, player: Player) {
            val current = stack.getOrCreateTag()
            if (hasPoint(current, POINT_A) && hasPoint(current, POINT_B)) {
                val pointA: BlockPos = readPoint(current, POINT_A)
                val pointB: BlockPos = readPoint(current, POINT_B)
                if (!inside(
                        position, min(pointA.getX(), pointB.getX()), min(pointA.getY(), pointB.getY()),
                        min(pointA.getZ(), pointB.getZ()), max(pointA.getX(), pointB.getX()),
                        max(pointA.getY(), pointB.getY()), max(pointA.getZ(), pointB.getZ())
                    )
                ) {
                    player.sendSystemMessage(Component.translatable("gtohjs.structure_generator.role_outside"))
                    return
                }
            }
            val state = level.getBlockState(position)
            if (state.isAir() || state.getBlock() === Blocks.AIR) {
                player.sendSystemMessage(Component.translatable("gtohjs.structure_generator.placeholder_air"))
                return
            }
            val blockId = ForgeRegistries.BLOCKS.getKey(state.getBlock())
            if (blockId == null) {
                player.sendSystemMessage(Component.translatable("gtohjs.structure_generator.placeholder_unknown"))
                return
            }

            val tag = stack.getOrCreateTag()
            if (StructureSelectionRoles.ROLE_CONTROLLER == role) {
                writePoint(tag, PLACEHOLDER, position)
                tag.putString(PLACEHOLDER_BLOCK, blockId.toString())
            } else {
                tag.putString(roleKey(role), blockId.toString())
            }
            tag.remove(SNAPSHOT)
            player.sendSystemMessage(
                Component.translatable(
                    StructureSelectionRoles.roleMessageKey(role),
                    blockId.toString()
                )
            )
            info("Structure exporter role {} set to {} at {}", role, blockId, position)

            if (nextRole(stack) == null) {
                captureSnapshot(stack, level, player)
            } else {
                promptNext(player, stack)
            }
        }

        private fun promptNext(player: Player, stack: ItemStack) {
            val tag = stack.getTag()
            if (tag == null || !hasPoint(tag, POINT_A)) {
                player.sendSystemMessage(Component.translatable("gtohjs.structure_generator.select_point_a"))
                return
            }
            if (!hasPoint(tag, POINT_B)) {
                player.sendSystemMessage(Component.translatable("gtohjs.structure_generator.select_point_b"))
                return
            }
            val role: String? = nextRole(stack)
            if (role == null) {
                player.sendSystemMessage(Component.translatable("gtohjs.structure_generator.selection_complete"))
            } else {
                player.sendSystemMessage(Component.translatable(StructureSelectionRoles.rolePromptKey(role)))
            }
        }

        private fun nextRole(stack: ItemStack): String? {
            val tag = stack.getTag()
            if (tag == null || !hasPoint(tag, POINT_A)) return null
            if (!hasPoint(tag, POINT_B)) return null
            if (!hasPoint(tag, PLACEHOLDER) || !tag.contains(PLACEHOLDER_BLOCK, Tag.TAG_STRING.toInt())) {
                return StructureSelectionRoles.ROLE_CONTROLLER
            }
            val config: MachineConfig = readConfig(stack)
            for (role in StructureSelectionRoles.ROLE_ORDER) {
                if (roleEnabled(config, role) && !tag.contains(roleKey(role), Tag.TAG_STRING.toInt())) {
                    return role
                }
            }
            return null
        }

        private fun roleEnabled(config: MachineConfig, role: String): Boolean {
            return when (role) {
                StructureSelectionRoles.ROLE_INPUT -> config.inputMax != 0
                StructureSelectionRoles.ROLE_OUTPUT -> config.outputMax != 0
                StructureSelectionRoles.ROLE_MAINTENANCE -> config.maintenanceRequired
                StructureSelectionRoles.ROLE_PARALLEL -> config.parallelAllowed
                StructureSelectionRoles.ROLE_ACCELERATE -> config.accelerateAllowed
                else -> false
            }
        }

        private fun captureSnapshot(stack: ItemStack, level: Level, player: Player) {
            val tag = stack.getOrCreateTag()
            if (!hasPoint(tag, POINT_A) || !hasPoint(tag, POINT_B)) {
                player.sendSystemMessage(Component.translatable("gtohjs.structure_generator.missing_points"))
                return
            }
            if (!hasPoint(tag, PLACEHOLDER) || !tag.contains(PLACEHOLDER_BLOCK, Tag.TAG_STRING.toInt())) {
                player.sendSystemMessage(Component.translatable("gtohjs.structure_generator.missing_placeholder"))
                return
            }

            val pointA: BlockPos = readPoint(tag, POINT_A)
            val pointB: BlockPos = readPoint(tag, POINT_B)
            val placeholderPos: BlockPos = readPoint(tag, PLACEHOLDER)
            val minX = min(pointA.getX(), pointB.getX())
            val minY = min(pointA.getY(), pointB.getY())
            val minZ = min(pointA.getZ(), pointB.getZ())
            val maxX = max(pointA.getX(), pointB.getX())
            val maxY = max(pointA.getY(), pointB.getY())
            val maxZ = max(pointA.getZ(), pointB.getZ())
            val width = maxX - minX + 1
            val height = maxY - minY + 1
            val depth = maxZ - minZ + 1
            val volume = width.toLong() * height * depth
            if (width < 1 || height < 1 || depth < 1 || width > MAX_AXIS || height > MAX_AXIS || depth > MAX_AXIS || volume > MAX_VOLUME) {
                player.sendSystemMessage(
                    Component.translatable(
                        "gtohjs.structure_generator.too_large",
                        MAX_AXIS, MAX_VOLUME
                    )
                )
                return
            }
            if (!inside(placeholderPos, minX, minY, minZ, maxX, maxY, maxZ)) {
                player.sendSystemMessage(Component.translatable("gtohjs.structure_generator.placeholder_outside"))
                return
            }

            val placeholderBlock = ResourceLocation.tryParse(tag.getString(PLACEHOLDER_BLOCK))
            if (placeholderBlock == null || ForgeRegistries.BLOCKS.getValue(placeholderBlock) == null || ForgeRegistries.BLOCKS.getValue(
                    placeholderBlock
                ) === Blocks.AIR
            ) {
                player.sendSystemMessage(Component.translatable("gtohjs.structure_generator.placeholder_unknown"))
                return
            }

            try {
                val config: MachineConfig = readConfig(stack)
                val roles: MutableMap<String?, String?> = roleBlocks(stack, config)
                val snapshot: StructureSnapshot = scan(
                    level, minX, minY, minZ, maxX, maxY, maxZ,
                    placeholderPos, placeholderBlock, config, roles
                )
                tag.put(SNAPSHOT, snapshot.toTag())
                player.sendSystemMessage(
                    Component.translatable(
                        "gtohjs.structure_generator.snapshot_saved",
                        snapshot.width(), snapshot.height(), snapshot.depth(), snapshot.solidBlocks
                    )
                )
                info(
                    "Portable configurable snapshot captured: type={}, size={}x{}x{}, blocks={}, roles={}",
                    if (config.steam) "steam" else "electric", snapshot.width(), snapshot.height(), snapshot.depth(),
                    snapshot.solidBlocks, roles
                )
            } catch (error: Exception) {
                tag.remove(SNAPSHOT)
                error("Failed to capture configurable multiblock snapshot", error)
                player.sendSystemMessage(
                    Component.translatable(
                        "gtohjs.structure_generator.invalid",
                        errorMessage(error)
                    )
                )
            }
        }

        private fun exportSnapshot(stack: ItemStack, player: ServerPlayer) {
            val snapshot: StructureSnapshot? = getSnapshot(stack)
            if (snapshot == null) {
                player.sendSystemMessage(Component.translatable("gtohjs.structure_generator.no_snapshot"))
                return
            }
            try {
                val identity = StructureDraftWriter.createIdentity(
                    ResourceLocation.parse("gtocore:universal_steam_factory")
                )
                val source: String = buildSource(snapshot, identity.className)
                val output = StructureDraftWriter.write(
                    identity,
                    snapshot.minX, snapshot.minY, snapshot.minZ,
                    snapshot.maxX, snapshot.maxY, snapshot.maxZ,
                    ResourceLocation.parse(snapshot.placeholderBlock!!), snapshot.mappingComment(), source
                )
                player.sendSystemMessage(
                    Component.translatable(
                        "gtohjs.structure_generator.saved",
                        output.toAbsolutePath().toString()
                    )
                )
                info("Configurable structure draft exported from portable snapshot to {}", output)
            } catch (error: IOException) {
                error("Failed to write configurable multiblock structure draft", error)
                player.sendSystemMessage(
                    Component.translatable(
                        "gtohjs.structure_generator.save_failed",
                        errorMessage(error)
                    )
                )
            } catch (error: Exception) {
                error("Failed to export configurable multiblock structure snapshot", error)
                player.sendSystemMessage(
                    Component.translatable(
                        "gtohjs.structure_generator.invalid",
                        errorMessage(error)
                    )
                )
            }
        }

        private fun scan(
            level: Level, minX: Int, minY: Int, minZ: Int,
            maxX: Int, maxY: Int, maxZ: Int, placeholderPos: BlockPos?,
            placeholderBlock: ResourceLocation, config: MachineConfig,
            roles: MutableMap<String?, String?>
        ): StructureSnapshot {
            val blockIds = TreeSet<String?>()
            val rolesByBlock: MutableMap<String?, MutableList<String?>> = rolesByBlock(roles)
            val blockCounts = LinkedHashMap<String, Int>()
            val mutable = MutableBlockPos()
            var solidBlocks = 0
            for (z in minZ..maxZ) {
                for (y in minY..maxY) {
                    for (x in minX..maxX) {
                        mutable.set(x, y, z)
                        val state = level.getBlockState(mutable)
                        if (state.isAir()) continue
                        solidBlocks++
                        val actual = ForgeRegistries.BLOCKS.getKey(state.getBlock())
                        if (mutable == placeholderPos) {
                            require(placeholderBlock == actual) { "Controller substitute block changed before scanning" }
                        } else if (actual != null) {
                            val assignedRoles = rolesByBlock.get(actual.toString())
                            if (assignedRoles != null) {
                                for (role in assignedRoles) {
                                    require(
                                        !roleLimitIsZero(
                                            config,
                                            role
                                        )
                                    ) { role + " hatch limit is 0 but its substitute block is present" }
                                }
                            } else {
                                blockIds.add(actual.toString())
                            }
                            // A role substitute can also be the primary casing. Keep it in the
                            // frequency table so energy/steam abilities can share that symbol.
                            blockCounts.merge(actual.toString(), 1, Int::plus)
                        }
                    }
                }
            }
            require(blockIds.size <= SYMBOLS.length) { "Too many ordinary block types (maximum " + SYMBOLS.length + ")" }
            val abilityCasingBlock = blockCounts.entries.maxByOrNull { it.value }?.key
                ?: throw IllegalArgumentException("Structure needs at least one ordinary block for hatch abilities")

            val blockSymbols: MutableMap<String?, Char?> = LinkedHashMap<String?, Char?>()
            var symbolIndex = 0
            for (blockId in blockIds) blockSymbols.put(blockId, SYMBOLS.get(symbolIndex++))

            val height = maxY - minY + 1
            val rows: MutableList<String?> = ArrayList<String?>((maxZ - minZ + 1) * height)
            // GTO's native structure reader emits the far/back aisle first.
            for (z in maxZ downTo minZ) {
                for (row in 0..<height) {
                    val y = maxY - row
                    val line = StringBuilder(maxX - minX + 1)
                    for (x in minX..maxX) {
                        mutable.set(x, y, z)
                        val state = level.getBlockState(mutable)
                        if (mutable == placeholderPos) {
                            line.append(CONTROLLER)
                        } else if (state.isAir()) {
                            line.append(' ')
                        } else {
                            val blockId = ForgeRegistries.BLOCKS.getKey(state.getBlock())
                            val assignedRoles = rolesByBlock.get(if (blockId == null) "" else blockId.toString())
                            if (assignedRoles != null) {
                                line.append(roleSymbol(assignedRoles))
                            } else {
                                val symbol = blockSymbols.get(if (blockId == null) "" else blockId.toString())
                                line.append(if (symbol == null) ' ' else symbol)
                            }
                        }
                    }
                    rows.add(line.toString())
                }
            }
            return StructureSnapshot(
                minX, minY, minZ, maxX, maxY, maxZ, placeholderBlock.toString(),
                rows, blockSymbols, solidBlocks, config, roles, abilityCasingBlock
            )
        }

        private fun buildSource(snapshot: StructureSnapshot, className: String): String {
            val config = snapshot.config
            val source = StringBuilder()
                .append("// GTOHJS generated registration draft.\n")
                .append("// TODO(machine): verify id=gtocore:universal_steam_factory, names, and controller factory for this profile.\n")
                .append("// TODO(recipe): replace GTORecipeTypes.LAVA_FURNACE_RECIPES with the intended recipe type(s).\n")
                .append("// TODO(renderer): replace the default bronze-brick/steam-oven renderer IDs if the casing or machine differs.\n")
                .append("// Structure snapshot casing: ").append(snapshot.abilityCasingBlock).append("\n")
                .append("import com.gregtechceu.gtceu.api.machine.multiblockpro.Piece;\n")
                .append("import com.gregtechceu.gtceu.api.machine.multiblockpro.Structure;\n")
                .append("import com.gregtechceu.gtceu.api.machine.multiblockpro.Symbols;\n")
                .append("import com.gregtechceu.gtceu.api.pattern.Predicates;\n")
                .append("import com.gtocore.api.machine.part.GTOPartAbility;\n")
                .append("import com.gtocore.common.data.GTOMachines;\n")
                .append("import com.gtocore.common.data.GTORecipeTypes;\n")
                .append("import com.gtocore.utils.register.MachineRegisterUtils;\n")
                .append("import com.gregtechceu.gtceu.GTCEu;\n")
                .append("import java.util.Objects;\n")
                .append("import net.minecraft.resources.ResourceLocation;\n")
                .append("import net.minecraft.world.level.block.Block;\n")
                .append("import net.minecraftforge.registries.ForgeRegistries;\n")
                .append("import static com.gregtechceu.gtceu.api.machine.multiblock.PartAbility.*;\n")
                .append("import static com.gregtechceu.gtceu.api.pattern.util.RelativeDirection.*;\n")
            if (config.steam) {
                source.append("import com.gregtechceu.gtceu.api.GTValues;\n")
                    .append("import com.gtocore.ㅤ࣭ࣶࣥ; // Stock dev33 low-pressure SteamMultiblockMachine\n")
            } else {
                source.append("import com.gtolib.api.machine.multiblock.ElectricMultiblockMachine;\n")
                    .append("import com.gtolib.api.recipe.GTORecipeModifiers;\n")
            }
            source.append("\npublic final class ").append(className).append(" {\n")
                .append("    private ").append(className).append("() {}\n\n")
                .append("    public static void register() {\n")
                .append("        MachineRegisterUtils.multiblock(\n")
                .append("                        \"universal_steam_factory\",\n")
                .append("                        \"\\u901a\\u7528\\u84b8\\u6c7d\\u5382\",\n")
                .append("                        ")
                .append(if (config.steam) "ㅤ࣭ࣶࣥ::new" else "ElectricMultiblockMachine::new")
                .append(")\n")
                .append("                .block(() -> block(\"")
                .append(escapeJavaDraftLiteral(snapshot.abilityCasingBlock)).append("\"))\n")
            if (config.steam) {
                source.append("                .ㅤࣦࣨࣻ() // Stock dev33 steam rule tooltips\n")
                    .append("                .steamOverclock(GTValues.LV)\n")
            } else {
                source.append("                .recipeModifier(GTORecipeModifiers.UPGRADE_OVERCLOCK)\n")
            }
            source.append("                .langValue(\"Universal Steam Factory\")\n")
                .append("                .allRotation()\n")
                .append("                .recipeTypes(GTORecipeTypes.LAVA_FURNACE_RECIPES)\n")
                .append("                .structure(machine -> {\n")
                .append("                    var piece = Piece.start(LEFT, UP, FRONT)\n")

            var index = 0
            while (index < snapshot.rows.size) {
                source.append("                            .aisle(")
                for (row in 0..<snapshot.height()) {
                    if (row > 0) source.append(", ")
                    source.append('"').append(escapeJavaDraftLiteral(snapshot.rows.get(index + row)))
                        .append('"')
                }
                source.append(")\n")
                index += snapshot.height()
            }
            source.append("                            .build();\n")
                .append("                    var symbols = Symbols.create()\n")
                .append("                            .where('").append(CONTROLLER)
                .append("', Predicates.controller(machine))\n")
            for ((blockId, symbol) in snapshot.blockSymbols) {
                source.append("                            .where('").append(symbol).append("', ")
                    .append(predicateSource(snapshot, blockId!!, emptyList())).append(")\n")
            }
            for ((blockId, roles) in rolesByBlock(snapshot.roleBlocks)) {
                source.append("                            .where('").append(roleSymbol(roles)).append("', ")
                    .append(predicateSource(snapshot, blockId!!, roles)).append(")\n")
            }
            source.append("                            .where(' ', Predicates.any());\n")
                .append("                    return Structure.root(piece).symbols(symbols).build();\n")
                .append("                })\n")
                .append("                .workableCasingRenderer(\n")
                .append("                        GTCEu.id(\"block/casings/solid/machine_casing_bronze_plated_bricks\"),\n")
                .append("                        GTCEu.id(\"block/multiblock/steam_oven\"))\n")
                .append("                .register();\n")
                .append("    }\n\n")
                .append("    private static Block block(String id) {\n")
                .append("        return Objects.requireNonNull(ForgeRegistries.BLOCKS.getValue(ResourceLocation.parse(id)), id);\n")
                .append("    }\n}\n")
            return source.toString()
        }

        private fun predicateSource(snapshot: StructureSnapshot, blockId: String, roles: List<String?>): String {
            var result = "Predicates.blocks(block(\"" + escapeJavaDraftLiteral(blockId) + "\"))"
            if (blockId == snapshot.abilityCasingBlock) {
                for (predicate in machineAbilityPredicates(snapshot.config)) {
                    result += ".or(" + predicate + ")"
                }
            }
            for (role in roles) {
                val predicate: String? = rolePredicate(snapshot.config, checkNotNull(role))
                if (predicate != null) result += ".or(" + predicate + ")"
            }
            return result
        }

        private fun machineAbilityPredicates(config: MachineConfig): MutableList<String?> {
            val result: MutableList<String?> = ArrayList<String?>()
            if (config.steam) {
                result.add(rolePredicate(config, StructureSelectionRoles.ROLE_STEAM))
                result.add("Predicates.blocks(GTOMachines.STEAM_VENT_HATCH.get()).setExactLimit(1).setPreviewCount(1)")
            } else {
                result.add(rolePredicate(config, StructureSelectionRoles.ROLE_ENERGY))
            }
            return result
        }

        private fun rolePredicate(config: MachineConfig, role: String): String? {
            return when (role) {
                StructureSelectionRoles.ROLE_ENERGY -> ("Predicates.abilities(INPUT_ENERGY).setMinGlobalLimited(1).setMaxGlobalLimited("
                        + config.energyMax + ").setPreviewCount(1)")

                StructureSelectionRoles.ROLE_STEAM -> "Predicates.abilities(STEAM).setExactLimit(1).setPreviewCount(1)"
                StructureSelectionRoles.ROLE_INPUT -> ability(
                    if (config.steam) "STEAM_IMPORT_ITEMS" else "IMPORT_ITEMS",
                    config.inputMax
                )

                StructureSelectionRoles.ROLE_OUTPUT -> ability(
                    if (config.steam) "STEAM_EXPORT_ITEMS" else "EXPORT_ITEMS",
                    config.outputMax
                )

                StructureSelectionRoles.ROLE_MAINTENANCE -> "Predicates.abilities(MAINTENANCE).setExactLimit(1).setPreviewCount(1)"
                StructureSelectionRoles.ROLE_PARALLEL -> "Predicates.abilities(PARALLEL_HATCH).setMaxGlobalLimited(1).setPreviewCount(1)"
                StructureSelectionRoles.ROLE_ACCELERATE -> "Predicates.abilities(GTOPartAbility.ACCELERATE_HATCH).setMaxGlobalLimited(1).setPreviewCount(1)"
                else -> null
            }
        }

        private fun ability(ability: String?, max: Int): String {
            var result = "Predicates.abilities(" + ability + ")"
            if (max >= 0) result += ".setMaxGlobalLimited(" + max + ")"
            // Unlimited abilities still need one preview candidate for EMI/XEI shape generation.
            result += ".setPreviewCount(1)"
            return result
        }

        private fun roleBlocks(stack: ItemStack, config: MachineConfig): MutableMap<String?, String?> {
            val tag = stack.getTag()
            checkNotNull(tag) { "Missing structure selection data" }
            val result: MutableMap<String?, String?> = LinkedHashMap<String?, String?>()
            for (role in StructureSelectionRoles.ROLE_ORDER) {
                if (!roleEnabled(config, role)) continue
                val key: String = roleKey(role)
                check(tag.contains(key, Tag.TAG_STRING.toInt())) { "Missing substitute block for role: " + role }
                val blockId = tag.getString(key)
                val id = ResourceLocation.tryParse(blockId)
                check(!(id == null || ForgeRegistries.BLOCKS.getValue(id) == null || ForgeRegistries.BLOCKS.getValue(id) === Blocks.AIR)) { "Invalid substitute block for role " + role + ": " + blockId }
                result.put(role, blockId)
            }
            return result
        }

        private fun rolesByBlock(roleBlocks: Map<String?, String?>): MutableMap<String?, MutableList<String?>> {
            val result: MutableMap<String?, MutableList<String?>> = LinkedHashMap<String?, MutableList<String?>>()
            for (entry in roleBlocks.entries) {
                result.computeIfAbsent(entry.value) { ignored: String? -> ArrayList<String?>() }.add(entry.key)
            }
            return result
        }

        private fun roleSymbol(roles: MutableList<String?>): Char {
            for (role in java.util.List.of<String?>(
                StructureSelectionRoles.ROLE_ENERGY,
                StructureSelectionRoles.ROLE_STEAM,
                StructureSelectionRoles.ROLE_INPUT,
                StructureSelectionRoles.ROLE_OUTPUT,
                StructureSelectionRoles.ROLE_MAINTENANCE,
                StructureSelectionRoles.ROLE_PARALLEL,
                StructureSelectionRoles.ROLE_ACCELERATE
            )) {
                if (roles.contains(role)) {
                    return when (role) {
                        StructureSelectionRoles.ROLE_ENERGY -> ENERGY
                        StructureSelectionRoles.ROLE_STEAM -> STEAM
                        StructureSelectionRoles.ROLE_INPUT -> INPUT
                        StructureSelectionRoles.ROLE_OUTPUT -> OUTPUT
                        StructureSelectionRoles.ROLE_MAINTENANCE -> MAINTENANCE
                        StructureSelectionRoles.ROLE_PARALLEL -> PARALLEL
                        StructureSelectionRoles.ROLE_ACCELERATE -> ACCELERATE
                        else -> INPUT
                    }
                }
            }
            return INPUT
        }

        private fun roleLimitIsZero(config: MachineConfig, role: String?): Boolean {
            return (StructureSelectionRoles.ROLE_INPUT == role && config.inputMax == 0) ||
                    (StructureSelectionRoles.ROLE_OUTPUT == role && config.outputMax == 0)
        }

        @JvmStatic
        fun getSnapshot(stack: ItemStack): StructureSnapshot? {
            val root = stack.getTag()
            if (root == null || !root.contains(SNAPSHOT, Tag.TAG_COMPOUND.toInt())) return null
            return StructureSnapshot.Companion.fromTag(root.getCompound(SNAPSHOT))
        }

        private fun readConfig(stack: ItemStack): MachineConfig {
            val root = stack.getTag()
            if (root == null || !root.contains(CONFIG, Tag.TAG_COMPOUND.toInt())) return MachineConfig.Companion.DEFAULT
            val tag = root.getCompound(CONFIG)
            return MachineConfig(
                tag.getBoolean("steam"), tag.getInt("energy_max"),
                tag.getBoolean("maintenance"), tag.getInt("input_max"), tag.getInt("output_max"),
                tag.getBoolean("parallel"), tag.getBoolean("accelerate")
            ).normalized()
        }

        private fun setConfig(holder: HeldItemHolder, config: MachineConfig) {
            if (holder.isRemote()) return
            val stack = holder.getHeld()
            val root = stack.getOrCreateTag()
            config.normalized().writeTo(root)
            clearSelectionData(stack)
            holder.markAsDirty()
        }

        private fun machineTypeText(stack: ItemStack): String? {
            return LocalizationUtils.format(if (readConfig(stack).steam) "gtohjs.structure_generator.machine_steam" else "gtohjs.structure_generator.machine_electric")
        }

        private fun selectionStatus(stack: ItemStack): String? {
            if (getSnapshot(stack) != null) return LocalizationUtils.format("gtohjs.structure_generator.selection_done")
            val role: String? = nextRole(stack)
            if (role == null) {
                val tag = stack.getTag()
                if (tag == null || !hasPoint(
                        tag,
                        POINT_A
                    )
                ) return LocalizationUtils.format("gtohjs.structure_generator.wait_point_a")
                return LocalizationUtils.format("gtohjs.structure_generator.wait_point_b")
            }
            return LocalizationUtils.format(StructureSelectionRoles.rolePromptKey(role))
        }

        private fun roleStatus(stack: ItemStack): String? {
            if (getSnapshot(stack) != null) return LocalizationUtils.format("gtohjs.structure_generator.snapshot_ready")
            val tag = stack.getTag()
            var selected = 0
            if (tag != null) {
                if (hasPoint(tag, POINT_A)) selected++
                if (hasPoint(tag, POINT_B)) selected++
                if (hasPoint(tag, PLACEHOLDER)) selected++
                for (role in StructureSelectionRoles.ROLE_ORDER) if (tag.contains(
                        roleKey(role),
                        Tag.TAG_STRING.toInt()
                    )
                ) selected++
            }
            return LocalizationUtils.format("gtohjs.structure_generator.selection_count", selected)
        }

        private fun roleKey(role: String): String {
            return "role_" + role + "_block"
        }

        private fun clearSelectionData(stack: ItemStack) {
            val tag = stack.getTag()
            if (tag == null) return
            removePoint(tag, POINT_A)
            removePoint(tag, POINT_B)
            removePoint(tag, PLACEHOLDER)
            tag.remove(PLACEHOLDER_BLOCK)
            for (role in StructureSelectionRoles.ROLE_ORDER) tag.remove(roleKey(role))
            tag.remove(SNAPSHOT)
        }

        private fun hasPoint(tag: CompoundTag, key: String?): Boolean {
            return tag.contains(key + "_x", Tag.TAG_INT.toInt()) && tag.contains(key + "_y", Tag.TAG_INT.toInt()) &&
                    tag.contains(key + "_z", Tag.TAG_INT.toInt())
        }

        private fun writePoint(tag: CompoundTag, key: String?, position: BlockPos) {
            tag.putInt(key + "_x", position.getX())
            tag.putInt(key + "_y", position.getY())
            tag.putInt(key + "_z", position.getZ())
        }

        private fun removePoint(tag: CompoundTag, key: String?) {
            tag.remove(key + "_x")
            tag.remove(key + "_y")
            tag.remove(key + "_z")
        }

        private fun readPoint(tag: CompoundTag, key: String?): BlockPos {
            return BlockPos(tag.getInt(key + "_x"), tag.getInt(key + "_y"), tag.getInt(key + "_z"))
        }

        private fun inside(
            pos: BlockPos, minX: Int, minY: Int, minZ: Int,
            maxX: Int, maxY: Int, maxZ: Int
        ): Boolean {
            return pos.getX() >= minX && pos.getX() <= maxX && pos.getY() >= minY && pos.getY() <= maxY && pos.getZ() >= minZ && pos.getZ() <= maxZ
        }

        private fun formatPos(position: BlockPos): String {
            return "(" + position.getX() + ", " + position.getY() + ", " + position.getZ() + ")"
        }

        private fun errorMessage(error: Throwable): String {
            val message = error.message
            return if (message == null || message.isBlank()) error.javaClass.getSimpleName() else message
        }
    }
}
