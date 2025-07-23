package com.medilabosolutions.utils

import kotlinx.serialization.KSerializer
import kotlinx.serialization.Serializable
import kotlinx.serialization.descriptors.PrimitiveKind
import kotlinx.serialization.descriptors.PrimitiveSerialDescriptor
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder
import kotlin.io.encoding.Base64
import kotlin.io.encoding.ExperimentalEncodingApi

/**
 * [Newtype](https://doc.rust-lang.org/rust-by-example/generics/new_types.html) for a
 * [Base64](https://en.wikipedia.org/wiki/Base64) encoded [String].
 */
@OptIn(ExperimentalEncodingApi::class)
@Serializable(with = Base64StringSerializer::class)
data class Base64String(
    private val originalByteArray: ByteArray,
    private val alreadyEncoded: Boolean = false,
) {
    val encodedString: String =
        {
            if (!alreadyEncoded) {
                BASE64.encode(originalByteArray)
            } else {
                String(originalByteArray)
            }
        }()
    val decodedString: String = encodedString.let { BASE64.decode(it) }.let { String(it) }

    companion object {
        private val BASE64 = Base64.Default.withPadding(Base64.PaddingOption.ABSENT_OPTIONAL)
    }

    constructor(
        string: String,
        alreadyEncoded: Boolean = false,
    ) : this(string.toByteArray(), alreadyEncoded)

    override fun toString(): String = encodedString

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (javaClass != other?.javaClass) return false

        other as Base64String

        if (encodedString != other.encodedString) return false
        if (decodedString != other.decodedString) return false

        return true
    }

    override fun hashCode() = encodedString.hashCode().let { 31 * it + decodedString.hashCode() }
}

private object Base64StringSerializer : KSerializer<Base64String> {
    override val descriptor =
        PrimitiveSerialDescriptor(Base64String::class.qualifiedName!!, PrimitiveKind.STRING)

    override fun serialize(
        encoder: Encoder,
        value: Base64String,
    ) = encoder.encodeString(value.toString())

    override fun deserialize(decoder: Decoder) = Base64String(decoder.decodeString(), true)
}
