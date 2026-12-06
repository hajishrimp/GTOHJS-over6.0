package com.gtohjs.item

import appeng.api.stacks.AEFluidKey
import appeng.api.stacks.AEItemKey
import com.gregtechceu.gtceu.api.machine.MetaMachine
import com.gregtechceu.gtceu.api.recipe.GTRecipeDefinition
import com.gregtechceu.gtceu.api.recipe.content.KeyIngredient
import com.gregtechceu.gtceu.api.transfer.key.KeyInventory
import com.gregtechceu.gtceu.uipro.UIElement
import com.gregtechceu.gtceu.uipro.elements.Button
import com.gregtechceu.gtceu.uipro.window.MachineWindow
import com.gtohjs.GTOHJS
import com.gtohjs.api.RecipeSourceSupport
import com.gtohjs.util.ModLog
import com.gtolib.api.recipe.RecipeType
import com.lowdragmc.lowdraglib.gui.factory.HeldItemUIFactory.HeldItemHolder
import net.minecraft.network.chat.Component
import net.minecraft.resources.ResourceLocation
import net.minecraft.server.level.ServerPlayer
import net.minecraft.world.item.ItemStack
import net.minecraft.world.item.crafting.Ingredient
import net.minecraftforge.registries.ForgeRegistries
import java.lang.reflect.InvocationTargetException
import java.nio.file.Path
import java.security.MessageDigest
import java.util.HexFormat

/** Adds Java source export to the native dev33 recipe editor. */
internal object RecipeEditorJavaExport {
    private const val EDITOR = "com.gtolib.ㅤࣲ࣬ࣤ"
    private const val MESSAGES = "gtohjs.recipe_editor."

    @JvmStatic
    fun install() {
        MachineWindow.registerRightAccessory(GTOHJS.id("recipe_editor_java_export"), ::createAccessory)
    }

    private fun createAccessory(window: MachineWindow): UIElement {
        val panel = UIElement.column(0)
        val provider = window.mainPage
        if (provider.javaClass.name != EDITOR) return hidden(panel)

        val holder = provider.javaClass.field("ㅤࣦࣨࣻ").get(provider) as? HeldItemHolder
        if (holder == null || !holder.held.`is`(GTOHJSItems.RECIPE_EDITOR.get())) return hidden(panel)

        return panel.addChild(
            Button.text(104, Component.translatable(MESSAGES + "export_java")).setOnServerClick(Runnable {
                val player = holder.player as? ServerPlayer ?: return@Runnable
                if (!player.getItemInHand(holder.hand).`is`(GTOHJSItems.RECIPE_EDITOR.get())) return@Runnable
                try {
                    val session = EditorSession(provider)
                    val target = if (session.machineMode) exportMachine(session) else exportCrafting(session)
                    player.sendSystemMessage(Component.translatable(MESSAGES + "saved", target.toString()))
                } catch (failure: Exception) {
                    val cause = (failure as? InvocationTargetException)?.targetException ?: failure
                    ModLog.error("Could not export Java recipe source", cause)
                    val reason = (cause as? DraftFailure)?.component ?: Component.literal(cause.message ?: cause.javaClass.simpleName)
                    player.sendSystemMessage(Component.translatable(MESSAGES + "save_failed", reason))
                }
            })
        )
    }

    private fun hidden(panel: UIElement): UIElement = panel.apply { setVisible(false) }

    private fun exportMachine(session: EditorSession): Path {
        val type = session.machineRecipeType as? RecipeType ?: fail("unregistered_recipe_type")
        val diagnostic = session.machineValidation()
        if (diagnostic.isNotBlank()) throw DraftFailure(Component.literal(diagnostic))

        val recipeId = recipeId(session.id, session.suggestedId())
        val definition = session.machineDefinition(recipeId)
        if (definition.duration <= 0) fail("missing_duration")
        val className = className(type.registryName, recipeId)
        val payload = RecipeSourceSupport.encodeDraft(definition)
        val arguments = payload.chunked(1024).joinToString(",\n                        ") { literal(it) }
        val source = """
            package com.gtohjs.recipes;

            import com.gregtechceu.gtceu.api.recipe.GTRecipeDefinition;
            import com.gtohjs.api.GTRecipeSource;
            import com.gtohjs.api.RecipeSourceSupport;
            import com.gtolib.api.recipe.RecipeBuilder;
            import com.gtolib.api.recipe.RecipeType;
            import net.minecraft.resources.ResourceLocation;

            public final class $className implements GTRecipeSource {
                @Override
                public ResourceLocation rawId() {
                    return ResourceLocation.parse(${literal(recipeId.toString())});
                }

                @Override
                public RecipeType recipeType() {
                    return RecipeSourceSupport.recipeType(${literal(type.registryName.toString())});
                }

                @Override
                public void configure(RecipeBuilder builder) {
                    // Native dev33 recipe data, including ingredients, conditions and extensions.
                    RecipeSourceSupport.configureDraft(builder, String.join("",
                        $arguments));
                }

                @Override
                public void accept(GTRecipeDefinition definition, int index) {
                    GTRecipeSource.super.accept(definition, index);
                    RecipeSourceSupport.indexDraftOutputs(definition);
                }
            }
        """.trimIndent()
        return RecipeDraftWriter.write(session.machineId, type.registryName, recipeId.path, className, source)
    }

    private fun exportCrafting(session: EditorSession): Path {
        val output = session.craftingOutput()
        if (output.isEmpty) fail("missing_crafting_output")
        val ingredients = session.craftingIngredients()
        if (ingredients.all { it == null }) fail("missing_crafting_input")

        val recipeId = recipeId(session.id, ForgeRegistries.ITEMS.getKey(output.item)?.path)
        val className = className(null, recipeId)
        val helper = if (session.shapeless) "addShapelessRecipe" else "addShapedRecipe"
        val pattern = if (session.shapeless) ingredients.filterNotNull() else shapedPattern(ingredients)
        val arguments = pattern.joinToString(",\n                        ")
        val source = """
            package com.gtohjs.recipes;

            import com.google.gson.JsonParser;
            import com.gregtechceu.gtceu.data.recipe.VanillaRecipeHelper;
            import com.gtohjs.api.CraftingRecipeSource;
            import com.gtohjs.api.RecipeSourceSupport;
            import net.minecraft.resources.ResourceLocation;
            import net.minecraft.tags.ItemTags;
            import net.minecraft.world.item.crafting.Ingredient;
            import net.minecraftforge.common.crafting.StrictNBTIngredient;
            import java.util.Collection;
            import java.util.List;

            public final class $className implements CraftingRecipeSource {
                private static final ResourceLocation ID = ResourceLocation.parse(${literal(recipeId.toString())});

                @Override
                public Collection<ResourceLocation> rawIds() {
                    return List.of(ID);
                }

                @Override
                public void register() {
                    VanillaRecipeHelper.$helper(
                        ID,
                        ${stackSource(output)},
                        $arguments);
                }
            }
        """.trimIndent()
        val crafting = ResourceLocation.parse("minecraft:crafting")
        return RecipeDraftWriter.write(ResourceLocation.parse("minecraft:crafting_table"), crafting, recipeId.path, className, source)
    }

    private fun shapedPattern(ingredients: List<String?>): List<String> {
        val symbols = linkedMapOf<String, Char>()
        val rows = ingredients.chunked(3).map { row ->
            literal(row.map { ingredient -> ingredient?.let { symbols.getOrPut(it) { 'A' + symbols.size } } ?: ' ' }
                .joinToString(""))
        }
        return rows + symbols.map { (ingredient, symbol) -> "'$symbol', $ingredient" }
    }

    private fun stackSource(stack: ItemStack): String {
        val itemId = requireNotNull(ForgeRegistries.ITEMS.getKey(stack.item)) { "Unregistered crafting ingredient" }
        val tag = stack.tag?.toString()?.let(::literal) ?: "null"
        return "RecipeSourceSupport.itemStack(${literal(itemId.toString())}, ${stack.count}, $tag)"
    }

    private fun recipeId(explicit: String, suggested: String?): ResourceLocation {
        val path = explicit.ifBlank { suggested ?: fail("missing_id") }
        val id = if (':' in path) ResourceLocation.tryParse(path)
            else if (RecipeDraftWriter.isValidRecipeId(path)) GTOHJS.id(path) else null
        return id?.takeIf { RecipeDraftWriter.isValidRecipeId(it.path) } ?: fail("invalid_id", path)
    }

    private fun className(type: ResourceLocation?, id: ResourceLocation): String {
        val identity = "$type|$id"
        val suffix = HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(identity.toByteArray()), 0, 8)
        val path = id.path.takeLast(48).replace(Regex("[^a-z0-9_]"), "_")
        return "Generated_${path}_$suffix"
    }

    private fun literal(value: String): String = "\"${escapeJavaDraftLiteral(value)}\""

    private fun fail(key: String, vararg args: Any): Nothing =
        throw DraftFailure(Component.translatable(MESSAGES + key, *args))

    private class DraftFailure(val component: Component) : IllegalArgumentException(component.string)

    private fun Class<*>.field(name: String) = getDeclaredField(name).apply {
        check(trySetAccessible()) { "Cannot read native recipe editor field $name" }
    }

    /** Links only native editor members present in the pinned dev33 Core. */
    private class EditorSession(private val provider: Any) {
        private val value = checkNotNull(provider.javaClass.field("ㅤ࣮࣭ࣺ").get(provider))
        private val type = value.javaClass
        private val machine = checkNotNull(type.field("ㅤࣦࣵࣥ").get(value)) as MetaMachine
        private val machineType = machine.javaClass
        private val itemOutput = machineType.field("ㅤࣲ࣯ࣣ").get(machine) as KeyInventory<*>
        val machineId: ResourceLocation get() = machine.definition.id
        val machineMode: Boolean get() = type.field("ㅤࣺ࣬ࣾ").getBoolean(value)
        val shapeless: Boolean get() = type.field("ㅤࣹࣦ࣪").getBoolean(value)
        val id: String get() = machineType.field("ㅤࣦࣵࣥ").get(machine) as String
        val machineRecipeType: Any? get() = machineType.field("ㅤࣥࣼࣷ").get(machine)

        fun suggestedId(): String? {
            for (slot in 0 until itemOutput.size()) {
                val key = itemOutput.keyAt(slot) as? AEItemKey ?: continue
                return ForgeRegistries.ITEMS.getKey(key.item)?.path
            }
            val fluidOutput = machineType.field("ㅤ࣭ࣤࣳ").get(machine) as KeyInventory<*>
            for (slot in 0 until fluidOutput.size()) {
                val key = fluidOutput.keyAt(slot) as? AEFluidKey ?: continue
                return ForgeRegistries.FLUIDS.getKey(key.fluid)?.path
            }
            return null
        }

        fun machineValidation(): String =
            type.getDeclaredMethod("ㅤࣺ࣬ࣾ").apply { check(trySetAccessible()) }.invoke(value) as String

        fun machineDefinition(id: ResourceLocation): GTRecipeDefinition =
            type.getDeclaredMethod("ㅤࣦࣵࣥ", String::class.java).apply { check(trySetAccessible()) }
                .invoke(value, id.toString()) as GTRecipeDefinition

        fun craftingOutput(): ItemStack {
            val key = (if (itemOutput.size() > 0) itemOutput.keyAt(0) else null) as? AEItemKey ?: return ItemStack.EMPTY
            val amount = itemOutput.amountAt(0)
            require(amount in 1..Int.MAX_VALUE) { "Invalid crafting output count: $amount" }
            return key.toStack(amount.toInt())
        }

        fun craftingIngredients(): List<String?> {
            val itemInput = machineType.field("ㅤࣹࣳࣷ").get(machine) as KeyInventory<*>
            val metadata = type.field("ㅤ࣯ࣴ࣪").get(value) as Array<*>
            val toIngredient = provider.javaClass.getDeclaredMethod("ㅤࣦࣵࣥ", AEItemKey::class.java)
                .apply { check(trySetAccessible()) }
            return (0 until 9).map { slot ->
                val key = (if (slot < itemInput.size()) itemInput.keyAt(slot) else null) as? AEItemKey
                    ?: return@map null
                val entry = checkNotNull(metadata[slot])
                val original = entry.javaClass.field("ㅤࣲ࣯ࣣ").get(entry) as? Ingredient
                if (original != null && entry.javaClass.field("ㅤࣲࣦࣻ").get(entry) === key) {
                    return@map "Ingredient.fromJson(JsonParser.parseString(${literal(original.toJson().toString())}))"
                }
                val ingredient = toIngredient.invoke(null, key) as KeyIngredient
                val tag = ingredient.itemTagKey()
                if (tag != null) {
                    "Ingredient.of(ItemTags.create(ResourceLocation.parse(${literal(tag.location().toString())})))"
                } else {
                    val stack = stackSource(key.toStack(1))
                    if (key.hasTag()) "StrictNBTIngredient.of($stack)" else stack
                }
            }
        }
    }
}
