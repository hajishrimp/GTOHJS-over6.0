
package com.gtohjs.util

import com.mojang.logging.LogUtils

object ModLog {
    private val logger = LogUtils.getLogger()

    @JvmStatic
    fun info(message: String, vararg arguments: Any?) = logger.info(message, *arguments)

    @JvmStatic
    fun warn(message: String, vararg arguments: Any?) = logger.warn(message, *arguments)

    @JvmStatic
    fun error(message: String, cause: Throwable) = logger.error(message, cause)

    @JvmStatic
    fun errorf(message: String, vararg arguments: Any?) = logger.error(message, *arguments)
}
