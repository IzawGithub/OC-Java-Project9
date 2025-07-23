package com.medilabosolutions.models.errors

import com.medilabosolutions.utils.errors.EError
import kotlinx.serialization.EncodeDefault
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.Serializable
import kotlinx.serialization.Transient
import org.apache.logging.log4j.kotlin.KotlinLogger
import org.apache.logging.log4j.kotlin.logger

@Serializable
@OptIn(ExperimentalSerializationApi::class)
sealed class EErrorPhoneNumber : EError() {
    @Serializable
    class Invalid
        private constructor(
            val value: Value,
            @Transient override val logger: KotlinLogger = LOGGER,
        ) : EErrorPhoneNumber() {
            companion object {
                internal val LOGGER = logger()

                @Serializable data class Value(
                    val invalidValue: String,
                )
            }

            @EncodeDefault
            override val message =
                """
                Value '${value.invalidValue}' is not a valid phone number.
                    Expected form: 'xxx-xxx-xxxx'
                """.trimIndent()

            constructor(
                invalidValue: String,
                logger: KotlinLogger = LOGGER,
            ) : this(Value(invalidValue), logger)

            init {
                logger.warn { message }
            }
        }
}
