package com.medilabosolutions.utils

import kotlinx.serialization.KSerializer
import kotlinx.serialization.Serializable
import kotlinx.serialization.descriptors.PrimitiveKind
import kotlinx.serialization.descriptors.PrimitiveSerialDescriptor
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder

@Serializable
data class BasicAuth<Username, Password>(
    val username: Username,
    val password: Password,
) {
    companion object {
        fun tryFrom(string: String): BasicAuth<String, String>? =
            string.split("Basic ").lastOrNull()?.let {
                val listBase64 = Base64String(it, true).decodedString.split(":")
                BasicAuth(listBase64.first(), listBase64.last())
            }
    }

    override fun toString() = "Basic ${"$username:$password".let { Base64String(it) }}"
}

private object BasicAuthSerializer : KSerializer<BasicAuth<*, *>> {
    override val descriptor =
        PrimitiveSerialDescriptor(Argon2::class.qualifiedName!!, PrimitiveKind.STRING)

    override fun serialize(
        encoder: Encoder,
        value: BasicAuth<*, *>,
    ) = encoder.encodeString(value.toString())

    override fun deserialize(decoder: Decoder) = decoder.decodeString().let { BasicAuth.tryFrom(it)!! }
}
