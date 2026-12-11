package com.gtohjs.item

import com.gtohjs.api.RecipeSourceDiscoveryChecks
import com.gtohjs.bootstrap.RegistrationSlot
import java.util.regex.Pattern

object SafetyReviewChecks {
    @JvmStatic
    fun main(args: Array<String>) {
        RecipeSourceDiscoveryChecks.run()
        verifyStructureRoleTranslations()
        check(RecipeDraftWriter.isValidRecipeId("stem_cells/import-2.1")) { "Valid recipe path" }
        check(!RecipeDraftWriter.isValidRecipeId(null)) { "Missing recipe path" }
        check(!RecipeDraftWriter.isValidRecipeId("wrong:namespace")) { "Unexpected namespace" }
        check(!RecipeDraftWriter.isValidRecipeId("invalid\nline")) { "Embedded newline" }
        check(!RecipeDraftWriter.isValidRecipeId("invalid\\u000aline")) { "Escaped newline" }
        check(escapeJavaDraftLiteral(null) == null) { "Null remains available to the draft writer" }
        val escaped = escapeJavaDraftLiteral("\"\\\b\t\n\u000C\r\u0001\u007F界🚀")
        check(escaped == "\\\"\\\\\\b\\t\\n\\f\\r\\u0001\u007F\\u754C\\uD83D\\uDE80") {
            "Java draft literal escaping lost a control character or Unicode code unit"
        }

        val reported = ArrayList<Exception>()
        val deferred = RegistrationSlot<String>("fixture", reported::add)
        check(deferred.definition == null) { "No definition before registration" }
        val failure = IllegalArgumentException("fixture supplier failed")
        deferred.register { throw failure }
        check(deferred.state == RegistrationSlot.State.FAILED) { "Failed state recorded" }
        check(reported == listOf(failure)) { "Deferred failure reported immediately" }
        try {
            deferred.requireRegistered()
            throw AssertionError("The slot returned an incomplete registration")
        } catch (error: IllegalStateException) {
            check(error.cause === failure) { "Validation retains the original registration error" }
        }
        deferred.register {
            deferred.register { throw AssertionError("Reentrant registration") }
            "complete"
        }
        deferred.register { throw AssertionError("Repeated registration") }
        check(deferred.requireRegistered() == "complete") { "Successful retry publishes one complete definition" }

        val fatal = RegistrationSlot<String>("fixture")
        val linkage = LinkageError("fixture ABI mismatch")
        try {
            fatal.register { throw linkage }
            throw AssertionError("The slot suppressed a linkage failure")
        } catch (error: LinkageError) {
            check(error === linkage) { "Linkage error propagates intact" }
            check(fatal.state == RegistrationSlot.State.FAILED) { "Linkage failure clears registering state" }
        }
        println("Recipe discovery, draft validation, role translations and native registration checks passed")
    }

    private fun verifyStructureRoleTranslations() {
        // Null exercises the fallback keys when selection is complete or the casing is selected.
        val roles = StructureSelectionRoles.ROLE_ORDER + listOf(StructureSelectionRoles.ROLE_CONTROLLER, null)
        for (locale in listOf("en_us", "zh_cn")) {
            val resource = "/assets/gtohjs/lang/$locale.json"
            val json = checkNotNull(javaClass.getResourceAsStream(resource)) { "Missing language resource $resource" }
                .bufferedReader(Charsets.UTF_8).use { it.readText() }
            for (role in roles) {
                checkTranslation(json, locale, StructureSelectionRoles.rolePromptKey(role))
                checkTranslation(json, locale, StructureSelectionRoles.roleMessageKey(role))
            }
        }
    }

    private fun checkTranslation(json: String, locale: String, key: String) {
        val entry = Pattern.compile(Pattern.quote("\"$key\"") + "\\s*:")
        check(entry.matcher(json).find()) { "Missing $locale translation for $key" }
    }
}
