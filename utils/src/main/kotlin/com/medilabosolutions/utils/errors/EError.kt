package com.medilabosolutions.utils.errors

import kotlinx.serialization.EncodeDefault
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.Serializable
import org.apache.logging.log4j.kotlin.KotlinLogger

@Serializable
@OptIn(ExperimentalSerializationApi::class)
abstract class EError : Exception() {
    abstract val logger: KotlinLogger
    abstract override val message: String

    @EncodeDefault val error: String = this::class.toString().substringAfterLast('.')

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (javaClass != other?.javaClass) return false

        other as EError

        return error == other.error
    }

    override fun hashCode() = message.hashCode().let { 31 * it + error.hashCode() }

    override fun toString() = message
}
