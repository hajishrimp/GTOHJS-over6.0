package com.gtohjs.adaptivenet

import com.gtohjs.adaptivenet.AdaptiveTeamAccess.teamOf
import com.mojang.brigadier.Command
import com.mojang.brigadier.context.CommandContext
import com.mojang.brigadier.exceptions.CommandSyntaxException
import net.minecraft.commands.CommandSourceStack
import net.minecraft.commands.Commands
import net.minecraft.network.chat.Component
import net.minecraft.resources.ResourceLocation
import net.minecraft.world.item.Item
import net.minecraft.world.level.storage.LevelResource
import net.minecraftforge.event.RegisterCommandsEvent
import net.minecraftforge.registries.ForgeRegistries
import java.io.IOException
import java.lang.String
import java.nio.charset.StandardCharsets
import java.nio.file.Files
import java.util.*
import java.util.function.Predicate
import java.util.function.Supplier
import kotlin.Int
import kotlin.Long
import kotlin.Throws

/** Server-side export of the current runtime whitelist for pack maintainers. */
object AdaptiveTemplateCommand {
    @JvmStatic
    fun register(event: RegisterCommandsEvent) {
        val root = Commands.literal("gtohjs")
            .then(
                Commands.literal("netmap").executes(Command { context: CommandContext<CommandSourceStack?>? ->
                    AdaptiveTemplateCommand.netMap(context!!.getSource()!!)
                })
            )
            .then(
                Commands.literal("dumptemplates")
                    .requires(Predicate { source: CommandSourceStack? -> source!!.hasPermission(2) })
                    .executes(Command { context: CommandContext<CommandSourceStack?>? ->
                        AdaptiveTemplateCommand.dump(
                            context!!.getSource()!!
                        )
                    })
            )
        event.getDispatcher().register(root)
    }

    /** 0.5.6 has no dev19 grid map card; expose its frequency readout as a command. */
    @Throws(CommandSyntaxException::class)
    private fun netMap(source: CommandSourceStack): Int {
        val player = source.getPlayerOrException()
        val team = teamOf(player.getUUID())
        val frequencies = FrequencyRegistry.get(source.getServer()).frequenciesOf(team, player.level().dimension())
        val line = if (frequencies.isEmpty()) "-" else frequencies.joinToString(", ")
        source.sendSuccess(Supplier { Component.translatable("gtocore.adaptive_net.map", line) }, false)
        return frequencies.size
    }

    private fun dump(source: CommandSourceStack): Int {
        val markdown = StringBuilder("# Adaptive network template whitelist\n\n")
        for (family in AdaptiveTemplateRegistry.Family.entries) {
            markdown.append("## ").append(family).append("\n\n")
                .append("| Item ID | Name | Tier | Voltage | Amperage | Ability |\n")
                .append("| --- | --- | ---: | ---: | ---: | --- |\n")
            val registered = TreeMap<ResourceLocation, Map.Entry<Item, AdaptiveTemplateRegistry.Spec>>()
            for (entry in AdaptiveTemplateRegistry.entries(family).entries) {
                val id = ForgeRegistries.ITEMS.getKey(entry.key)
                if (id != null) registered.put(id, entry)
            }
            registered.forEach { (id, entry) ->
                val spec = entry.value
                markdown.append('|').append(id).append('|').append(entry.key.getDescription().getString())
                    .append('|').append(spec.tier).append('|').append(spec.voltage)
                    .append('|').append(spec.amperage).append('|').append(family.ability.getName())
                    .append("|\n")
            }
            markdown.append('\n')
        }
        try {
            val path = source.getServer().getWorldPath(LevelResource.ROOT).resolve("ADAPTIVE_NET_TEMPLATE_WHITELIST.md")
            Files.writeString(path, markdown, StandardCharsets.UTF_8)
            source.sendSuccess(Supplier { Component.literal("Template whitelist exported: " + path) }, true)
            return 1
        } catch (error: IOException) {
            source.sendFailure(Component.literal("Template whitelist export failed: " + error.message))
            return 0
        }
    }
}
