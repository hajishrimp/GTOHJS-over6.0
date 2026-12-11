package com.gtohjs.config

import com.gtohjs.machine.MESuperPatternBufferPartMachine
import com.gtohjs.machine.MESuperWildcardPatternBufferPartMachine
import com.gtocore.common.machine.multiblock.part.ae.MEPatternPartMachine
import dev.toma.configuration.Configuration
import dev.toma.configuration.config.Config
import dev.toma.configuration.config.ConfigHolder
import dev.toma.configuration.config.Configurable
import dev.toma.configuration.config.UpdateRestrictions
import dev.toma.configuration.config.Configurable.Comment
import dev.toma.configuration.config.Configurable.Range
import dev.toma.configuration.config.Configurable.UpdateRestriction
import dev.toma.configuration.config.format.ConfigFormats

/** In-game editable configuration for the custom ME pattern buffer. */
@Config(id = "gtohjs", group = "gtohjs")
class MEPatternBufferConfig {
    @field:Configurable(key = Configurable.LocalizationKey.FULL)
    @field:Comment(value = [
            "Configuration changes require a game restart.",
            "Saved patterns migrate by linear slot index; expanding keeps all slot data, while shrinking deletes overflow slots."
    ], localize = true)
    @JvmField
    var meSuperPatternBuffer: PatternBuffer = PatternBuffer()

    @field:Configurable(key = Configurable.LocalizationKey.FULL)
    @field:Comment(value = [
            "The wildcard buffer is one page only.",
            "Changing the grid requires a game restart; saved pattern slots migrate by linear index.",
            "When the new grid is smaller, patterns beyond the new capacity are deleted."
    ], localize = true)
    @JvmField
    var meSuperWildcardPatternBuffer: WildcardPatternBuffer = WildcardPatternBuffer()

    companion object {
        private var configHolder: ConfigHolder<MEPatternBufferConfig>? = null

        @JvmStatic
        fun instance(): MEPatternBufferConfig =
            checkNotNull(holder().configInstance) { "GTOHJS ME pattern buffer configuration did not initialize" }

        /** The holder is also required by Configuration's client screen/theme API. */
        @JvmStatic
        @Synchronized
        fun holder(): ConfigHolder<MEPatternBufferConfig> {
            configHolder?.let { return it }
            val loaded = try {
                Configuration.registerConfig(MEPatternBufferConfig::class.java, ConfigFormats.YAML)
            } catch (error: RuntimeException) {
                throw IllegalStateException("Unable to register the GTOHJS ME pattern buffer configuration", error)
            }
            check(loaded?.configInstance != null) { "GTOHJS ME pattern buffer configuration did not initialize" }
            configHolder = loaded
            return loaded
        }

        @JvmStatic
        fun columns(): Int = instance().meSuperPatternBuffer.columns

        @JvmStatic
        fun rows(): Int = instance().meSuperPatternBuffer.rows

        @JvmStatic
        fun pages(): Int = instance().meSuperPatternBuffer.pages

        @JvmStatic
        fun patternCount(): Int {
            val config = instance().meSuperPatternBuffer
            val count = config.columns.toLong() * config.rows * config.pages
            check(count in 1..1800) { "Invalid ME super pattern buffer capacity: $count" }
            return count.toInt()
        }

        @JvmStatic
        fun wildcardColumns(): Int = instance().meSuperWildcardPatternBuffer.columns

        @JvmStatic
        fun wildcardRows(): Int = instance().meSuperWildcardPatternBuffer.rows

        @JvmStatic
        fun wildcardPatternCount(): Int {
            val config = instance().meSuperWildcardPatternBuffer
            val count = config.columns.toLong() * config.rows
            check(count in 9..64) { "Invalid ME super wildcard pattern buffer capacity: $count" }
            return count.toInt()
        }

        /** Returns the configured grid only for HJS' custom buffer. */
        @JvmStatic
        fun columnsFor(machine: MEPatternPartMachine<*>?): Int = when (machine) {
            is MESuperWildcardPatternBufferPartMachine -> wildcardColumns()
            is MESuperPatternBufferPartMachine -> columns()
            else -> 9
        }

        @JvmStatic
        fun rowsFor(machine: MEPatternPartMachine<*>?): Int = when (machine) {
            is MESuperWildcardPatternBufferPartMachine -> wildcardRows()
            is MESuperPatternBufferPartMachine -> rows()
            else -> 6
        }

    }

    class PatternBuffer {
        @field:Configurable(key = Configurable.LocalizationKey.FULL)
        @field:Range(min = 1, max = 18)
        @field:UpdateRestriction(UpdateRestrictions.GAME_RESTART)
        @field:Comment(value = [
                "Patterns per row; page capacity is patterns per row multiplied by rows per page.",
                "Shrinking deletes patterns beyond the new capacity and all of their data.",
                "Restart the game after changing this value.",
                "Patterns migrate by linear slot index."
        ], localize = true)
        @JvmField
        var columns: Int = 9

        @field:Configurable(key = Configurable.LocalizationKey.FULL)
        @field:Range(min = 1, max = 10)
        @field:UpdateRestriction(UpdateRestrictions.GAME_RESTART)
        @field:Comment(value = [
                "Rows per page.",
                "Expanding keeps patterns and per-slot data such as catalysts, then repaginates by linear slot index.",
                "Restart the game after changing this value.",
                "Patterns migrate by linear slot index."
        ], localize = true)
        @JvmField
        var rows: Int = 6

        @field:Configurable(key = Configurable.LocalizationKey.FULL)
        @field:Range(min = 1, max = 10)
        @field:UpdateRestriction(UpdateRestrictions.GAME_RESTART)
        @field:Comment(value = [
                "Maximum pages; total capacity is patterns per row multiplied by rows per page and maximum pages.",
                "Shrinking deletes overflow patterns; only the fitting linear slot range is retained.",
                "Restart the game after changing this value.",
                "Patterns migrate by linear slot index."
        ], localize = true)
        @JvmField
        var pages: Int = 6
    }

    class WildcardPatternBuffer {
        @field:Configurable(key = Configurable.LocalizationKey.FULL)
        @field:Range(min = 3, max = 8)
        @field:UpdateRestriction(UpdateRestrictions.GAME_RESTART)
        @field:Comment(value = [
                "Patterns per row for the one-page wildcard buffer (3-8).",
                "Changing the grid repaginates by linear slot index; overflow patterns are deleted.",
                "Restart the game after changing this value."
        ], localize = true)
        @JvmField
        var columns: Int = 3

        @field:Configurable(key = Configurable.LocalizationKey.FULL)
        @field:Range(min = 3, max = 8)
        @field:UpdateRestriction(UpdateRestrictions.GAME_RESTART)
        @field:Comment(value = [
                "Rows in the one-page wildcard buffer (3-8).",
                "Changing the grid repaginates by linear slot index; overflow patterns are deleted.",
                "Restart the game after changing this value."
        ], localize = true)
        @JvmField
        var rows: Int = 3
    }
}
