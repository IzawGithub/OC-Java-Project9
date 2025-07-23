package com.medilabosolutions.utils.errors

import kotlinx.serialization.EncodeDefault
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.Serializable
import kotlinx.serialization.Transient
import org.apache.logging.log4j.kotlin.KotlinLogger
import org.apache.logging.log4j.kotlin.logger

@Serializable
@OptIn(ExperimentalSerializationApi::class)
sealed class EErrorArgon2 : EError() {
    @Serializable
    class Invalid(
        @Transient override val logger: KotlinLogger = LOGGER,
    ) : EErrorArgon2() {
        companion object {
            internal val LOGGER = logger()
        }

        @EncodeDefault
        override val message =
            """
            Argon2 invalid:
                Expected form: '${'$'}argon2<Type>${'$'}v=<Version>${'$'}m=<Memory>,t=<Iterations>,p=<Parallelism>$<Salt>$<Digest>'
            """.trimIndent()
                .also { logger.warn { it } }
    }
}
