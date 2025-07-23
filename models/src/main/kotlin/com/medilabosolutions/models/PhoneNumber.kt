package com.medilabosolutions.models

import com.github.michaelbull.result.Result
import com.github.michaelbull.result.mapError
import com.github.michaelbull.result.runCatching
import com.medilabosolutions.models.errors.EErrorPhoneNumber
import kotlinx.serialization.KSerializer
import kotlinx.serialization.Serializable
import kotlinx.serialization.descriptors.PrimitiveKind
import kotlinx.serialization.descriptors.PrimitiveSerialDescriptor
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder
import org.apache.logging.log4j.kotlin.logger

/**
 * [Newtype](https://doc.rust-lang.org/rust-by-example/generics/new_types.html) for a phone number,
 * of the format `xxx-xxx-xxxx`, with `x` being digits.
 */
@Serializable(with = PhoneNumberSerializer::class)
data class PhoneNumber(
    val phoneNumber: String,
) {
    companion object {
        private val LOGGER = logger()

        private val REGEX =
            Regex(
                """
                ^(\d{3}-)
                {2}
                \d{4}$
                """.trimIndent()
                    .replace("\n", ""),
            )

        /** Try to construct a [PhoneNumber] from a [String]. */
        fun tryNew(phoneNumber: String): Result<PhoneNumber, EErrorPhoneNumber.Invalid> =
            runCatching { PhoneNumber(phoneNumber) }.mapError { it as EErrorPhoneNumber.Invalid }
    }

    /**
     * Construct a [PhoneNumber] from a [String].
     *
     * ## Exceptions
     * - [EErrorPhoneNumber.Invalid]: The given [String] was not a valid [PhoneNumber].
     */
    init {
        if (!REGEX.matches(phoneNumber)) {
            throw EErrorPhoneNumber.Invalid(phoneNumber, LOGGER)
        }

        LOGGER.debug { "Valid PhoneNumber: '$phoneNumber'" }
    }

    override fun toString() = phoneNumber
}

private object PhoneNumberSerializer : KSerializer<PhoneNumber> {
    override val descriptor =
        PrimitiveSerialDescriptor(PhoneNumber::class.qualifiedName!!, PrimitiveKind.STRING)

    override fun serialize(
        encoder: Encoder,
        value: PhoneNumber,
    ) = encoder.encodeString(value.phoneNumber)

    override fun deserialize(decoder: Decoder) = PhoneNumber(decoder.decodeString())
}
