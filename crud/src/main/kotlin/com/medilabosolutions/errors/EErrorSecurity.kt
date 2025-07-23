package com.medilabosolutions.errors

import com.medilabosolutions.models.Role
import kotlinx.serialization.EncodeDefault
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.KSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.Transient
import kotlinx.serialization.descriptors.SerialDescriptor
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder
import org.apache.logging.log4j.kotlin.KotlinLogger
import org.apache.logging.log4j.kotlin.logger
import org.springframework.http.HttpStatus

@Serializable
@OptIn(ExperimentalSerializationApi::class)
sealed class EErrorSecurity : EError() {
    @Serializable
    class Authentication(
        @Transient override val logger: KotlinLogger = LOGGER,
    ) : EErrorSecurity() {
        companion object {
            internal val LOGGER = logger()
        }

        @EncodeDefault
        override val message = "Ressource need authentication.".also { logger.warn { it } }

        override val status: HttpStatus
            get() = HttpStatus.UNAUTHORIZED
    }

    @Serializable
    class Authorisation(
        val value: Value,
        @Transient override val logger: KotlinLogger = LOGGER,
    ) : EErrorSecurity() {
        companion object {
            internal val LOGGER = logger()

            @Serializable
            @SerialName("Value")
            private data class ValueSurrogate(
                val expected: List<Role>,
                val actual: Role,
            )

            @Serializable(with = ValueSerializer::class)
            data class Value(
                val expected: Role,
                // TODO: Maybe put the ID in the message?
                val actual: Role,
            ) {
                val listExpected: List<Role>
                    get() = Role.entries.filter { expected.ordinal >= it.ordinal }
            }

            object ValueSerializer : KSerializer<Value> {
                override val descriptor =
                    SerialDescriptor(
                        Value::class.qualifiedName!!,
                        ValueSurrogate.serializer().descriptor,
                    )

                override fun serialize(
                    encoder: Encoder,
                    value: Value,
                ) = ValueSurrogate(value.listExpected, value.actual).let {
                    encoder.encodeSerializableValue(ValueSurrogate.serializer(), it)
                }

                override fun deserialize(decoder: Decoder) =
                    decoder.decodeSerializableValue(ValueSurrogate.serializer()).let {
                        Value(it.expected.minBy { it.ordinal }, it.actual)
                    }
            }
        }

        override val status: HttpStatus
            get() = HttpStatus.FORBIDDEN

        @EncodeDefault
        override val message =
            """
            Resource is not available for this user.
                Expected role: '${value.listExpected}'
                Actual role: '${value.actual}'
            """.trimIndent()
                .also { logger.warn { it } }

        constructor(
            expected: Role,
            actual: Role,
            logger: KotlinLogger = LOGGER,
        ) : this(Value(expected, actual), logger)
    }
}
