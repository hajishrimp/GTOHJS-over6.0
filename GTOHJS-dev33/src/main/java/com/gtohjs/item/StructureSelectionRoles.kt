package com.gtohjs.item

/** Shared role identifiers for structure saves and translated selection messages. */
internal object StructureSelectionRoles {
    const val ROLE_CONTROLLER = "controller"
    const val ROLE_ENERGY = "energy"
    const val ROLE_STEAM = "steam"
    const val ROLE_INPUT = "input"
    const val ROLE_OUTPUT = "output"
    const val ROLE_MAINTENANCE = "maintenance"
    const val ROLE_PARALLEL = "parallel"
    const val ROLE_ACCELERATE = "accelerate"

    private const val TRANSLATION_PREFIX = "gtohjs.structure_generator."

    private enum class Role(val key: String) {
        CONTROLLER(ROLE_CONTROLLER),
        INPUT(ROLE_INPUT),
        OUTPUT(ROLE_OUTPUT),
        MAINTENANCE(ROLE_MAINTENANCE),
        PARALLEL(ROLE_PARALLEL),
        ACCELERATE(ROLE_ACCELERATE)
    }

    private val selectableRoles = Role.entries.associateBy(Role::key)

    @JvmField
    val ROLE_ORDER: List<String> = java.util.List.copyOf(Role.entries.drop(1).map(Role::key))

    @JvmStatic
    fun rolePromptKey(role: String?): String {
        val selection = selectableRoles[role]
        return TRANSLATION_PREFIX + if (selection == null) "selection_complete" else "select_${selection.key}"
    }

    @JvmStatic
    fun roleMessageKey(role: String?): String {
        val selection = selectableRoles[role]
        return TRANSLATION_PREFIX + if (selection == null) "placeholder_set" else "${selection.key}_set"
    }
}
