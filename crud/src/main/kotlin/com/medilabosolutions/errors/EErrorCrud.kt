package com.medilabosolutions.errors

import kotlinx.serialization.EncodeDefault
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.Serializable
import kotlinx.serialization.Transient
import org.apache.logging.log4j.kotlin.KotlinLogger
import org.apache.logging.log4j.kotlin.logger
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@Serializable
@OptIn(ExperimentalUuidApi::class, ExperimentalSerializationApi::class)
sealed class EErrorCrud : EError() {
    @Serializable data class Value(
        val id: Uuid,
    )

    @Serializable
    class AlreadyExist
        private constructor(
            val value: Value,
            @Transient override val logger: KotlinLogger = LOGGER,
        ) : EErrorCrud() {
            companion object {
                internal val LOGGER = logger()
            }

            @EncodeDefault
            override val message = "Item '${value.id}' already exist.".also { logger.warn { it } }

            constructor(id: Uuid, logger: KotlinLogger = LOGGER) : this(Value(id), logger)
        }

    @Serializable
    class DoesNotExist
        private constructor(
            val value: Value,
            @Transient override val logger: KotlinLogger = LOGGER,
        ) : EErrorCrud() {
            companion object {
                internal val LOGGER = logger()
            }

            @EncodeDefault
            override val message = "Item '${value.id}' does not exist.".also { logger.warn { it } }

            constructor(id: Uuid, logger: KotlinLogger = LOGGER) : this(Value(id), logger)
        }
}
