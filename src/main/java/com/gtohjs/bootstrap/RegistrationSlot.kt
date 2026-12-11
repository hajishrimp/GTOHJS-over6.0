package com.gtohjs.bootstrap

import java.util.function.Consumer
import java.util.function.Supplier

/** Publishes a complete group of definitions from one native registration window. */
internal class RegistrationSlot<T : Any> @JvmOverloads constructor(
    private val label: String,
    private val reportDeferredFailure: Consumer<Exception>? = null
) {
    enum class State { NOT_STARTED, REGISTERING, REGISTERED, FAILED }

    @Volatile
    var state = State.NOT_STARTED
        private set

    @Volatile
    var definition: T? = null
        private set

    private var failure: Exception? = null

    @Synchronized
    fun register(create: Supplier<T>) {
        if (state == State.REGISTERED || state == State.REGISTERING) return
        state = State.REGISTERING
        failure = null
        try {
            definition = checkNotNull(create.get()) { "No definitions returned for $label" }
            state = State.REGISTERED
        } catch (error: Exception) {
            failure = error
            if (reportDeferredFailure == null) {
                throw (error as? RuntimeException ?: IllegalStateException(error))
            }
            reportDeferredFailure.accept(error)
        } finally {
            if (state == State.REGISTERING) state = State.FAILED
        }
    }

    @Synchronized
    fun requireRegistered(): T = definition
        ?: throw IllegalStateException("$label did not register (state=$state)", failure)
}
