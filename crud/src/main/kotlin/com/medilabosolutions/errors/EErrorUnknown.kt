package com.medilabosolutions.errors

import kotlinx.serialization.Serializable
import kotlinx.serialization.Transient
import org.apache.logging.log4j.kotlin.KotlinLogger
import org.apache.logging.log4j.kotlin.logger

@Serializable
internal class EErrorUnknown(
    val unknownError: String,
    override val message: String,
    @Transient override val logger: KotlinLogger = LOGGER,
) : EError() {
    companion object {
        internal val LOGGER = logger()
    }
}
