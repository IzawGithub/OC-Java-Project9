package com.medilabosolutions.utils

import com.github.michaelbull.result.Result
import com.github.michaelbull.result.getOrElse
import com.github.michaelbull.result.mapError
import com.github.michaelbull.result.runCatching
import com.medilabosolutions.utils.errors.EErrorArgon2
import kotlinx.serialization.KSerializer
import kotlinx.serialization.Serializable
import kotlinx.serialization.descriptors.PrimitiveKind
import kotlinx.serialization.descriptors.PrimitiveSerialDescriptor
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder
import org.apache.logging.log4j.kotlin.logger
import org.bouncycastle.crypto.generators.Argon2BytesGenerator
import org.bouncycastle.crypto.params.Argon2Parameters
import java.security.SecureRandom

/**
 * Represent a secret that should never be leaked.
 *
 * This is a [newtype](https://doc.rust-lang.org/rust-by-example/generics/new_types.html) around a
 * [String].
 *
 * This type make sure that the value given is always hashed using the
 * [Argon2 algorithm](https://en.wikipedia.org/wiki/Argon2). This way, the given secret can never be
 * leaked, even (and especially!) by accidents.
 */
@ConsistentCopyVisibility
@Serializable(with = Argon2Serializer::class)
data class Argon2
    private constructor(
        /** Argon2 paramteres */
        val parameters: Parameters,
        /**
         * Current salt.
         *
         * @see Base64String
         */
        val salt: Base64String,
        /**
         * Current digest.
         *
         * @see Base64String
         */
        val digest: Base64String,
    ) {
        data class Parameters(
            /**
             * The different type of hash that exist.
             *
             * @see Type
             */
            val type: Type = Type.ID,
            /**
             * The [Argon2] hash version.
             *
             * @see Version
             */
            val version: Version = Version.V1_9,
            /** Minimum amount of memory to use, in KiB. */
            val memory: UInt = 12288u,
            /** Number of iterations to run. */
            val iterations: UInt = 3u,
            /** Number of threads to use. */
            val parallelism: UInt = 1u,
        ) {
            private var _saltLength: UInt = 8u

            /** Length of the salt to generate. */
            val saltLength
                get() = _saltLength

            private var _digestLength: UInt = 32u

            /** Length of the digest to generate. */
            val digestLength
                get() = _digestLength

            constructor(
                type: Type = Type.ID,
                version: Version = Version.V1_9,
                memory: UInt = 12288u,
                iterations: UInt = 3u,
                parallelism: UInt = 1u,
                saltLength: UInt = 8u,
                digestLength: UInt = 32u,
            ) : this(type, version, memory, iterations, parallelism) {
                this._saltLength = saltLength
                this._digestLength = digestLength
            }

            /** Represent the different type of Argon2 hash that exist. */
            enum class Type(
                val value: Int,
            ) {
                /** GPU */
                D(Argon2Parameters.ARGON2_d),

                /** Side channel */
                I(Argon2Parameters.ARGON2_i),

                /** Both */
                ID(Argon2Parameters.ARGON2_id),
            }

            enum class Version(
                val value: Int,
            ) {
                /** Ox10 */
                V1(Argon2Parameters.ARGON2_VERSION_10),

                /** 0x13 */
                V1_9(Argon2Parameters.ARGON2_VERSION_13),
                ;

                companion object {
                    fun fromInt(value: Int): Version = entries.first { it.value == value }
                }
            }
        }

        /**
         * Return the string representation of the [Argon2] hash.
         *
         * Even though this is hashed, you should treat this field as a secret.
         */
        val argon2: String
            get() =
                $$"""
            $argon2$${parameters.type.toString().lowercase()}
            $v=$${parameters.version.value}
            $m=$${parameters.memory}
            ,t=$${parameters.iterations}
            ,p=$${parameters.parallelism}
            $$${salt.encodedString}
            $$${digest.encodedString}
                """.trimIndent()
                    .replace("\n", "")

        companion object {
            private val LOGGER = logger()

            private val REGEX =
                Regex(
                    $$"""
                ^\$argon2(?<Type>i?d?)
                \$v=(?<Version>\d+)
                \$m=(?<Memory>\d+)
                ,t=(?<Iterations>\d+)
                ,p=(?<Parallelism>\d)
                \$(?<Salt>.*?)
                \$(?<Digest>.*)
                $
                    """.trimIndent()
                        .replace("\n", ""),
                )

            /** Try to construct an [Argon2] from an already hashed [String]. */
            fun tryFromHashed(hashed: String): Result<Argon2, EErrorArgon2> =
                runCatching {
                    val matcher = REGEX.find(hashed)!!
                    val parameters =
                        Parameters(
                            type =
                                Parameters.Type.valueOf(matcher.groups["Type"]!!.value.uppercase()),
                            version =
                                Parameters.Version.fromInt(
                                    matcher.groups["Version"]!!.value.toInt(),
                                ),
                            memory = matcher.groups["Memory"]!!.value.toUInt(),
                            iterations = matcher.groups["Iterations"]!!.value.toUInt(),
                            parallelism = matcher.groups["Parallelism"]!!.value.toUInt(),
                        )
                    val salt = Base64String(matcher.groups["Salt"]!!.value, true)
                    val digest = Base64String(matcher.groups["Digest"]!!.value, true)

                    Argon2(parameters = parameters, salt = salt, digest = digest)
                }.mapError { EErrorArgon2.Invalid(LOGGER) }

            private fun generateSalt(parameters: Parameters): Base64String {
                val bytes = ByteArray(parameters.saltLength.toInt())
                SecureRandom.getInstanceStrong().nextBytes(bytes)

                return Base64String(bytes)
            }

            private fun generateDigest(
                rawSecret: String,
                salt: Base64String,
                parameters: Parameters,
            ): Base64String {
                val bytes = ByteArray(parameters.digestLength.toInt())

                val argon2Generator = Argon2BytesGenerator()
                argon2Generator.init(argon2Parameters(salt, parameters))
                argon2Generator.generateBytes(rawSecret.toByteArray(), bytes)

                return Base64String(bytes)
            }

            private fun argon2Parameters(
                salt: Base64String,
                parameters: Parameters,
            ): Argon2Parameters =
                Argon2Parameters
                    .Builder(parameters.type.value)
                    .withVersion(parameters.version.value)
                    .withSalt(salt.decodedString.toByteArray())
                    .withParallelism(parameters.parallelism.toInt())
                    .withMemoryAsKB(parameters.memory.toInt())
                    .withIterations(parameters.iterations.toInt())
                    .build()
        }

        /** Hash a [String] using the [Argon2 algorithm](https://en.wikipedia.org/wiki/Argon2). */
        constructor(
            rawSecret: String,
            parameters: Parameters = Parameters(),
        ) : this(
            rawSecret = rawSecret,
            salt = generateSalt(parameters).decodedString,
            parameters = parameters,
        )

        /** Hash a [String] using a custom salt. */
        constructor(
            rawSecret: String,
            salt: String,
            parameters: Parameters = Parameters(),
        ) : this(rawSecret, salt = Base64String(salt), parameters)

        constructor(
            rawSecret: String,
            salt: Base64String,
            parameters: Parameters,
        ) : this(parameters, salt, digest = generateDigest(rawSecret, salt, parameters)) {
            LOGGER.debug { "Argon2 hash generated." }
        }

        override fun toString() =
            LOGGER
                .warn {
                    """
                    `Argon2.toString()` was called.
                        Redacted the hash, check if something is not trying to get its value by reflection.
                    """.trimIndent()
                }.let { "${this::class.simpleName}[[REDACTED]]" }
    }

/** De/serialize an [Argon2] like if it was a [String]. */
private object Argon2Serializer : KSerializer<Argon2> {
    override val descriptor =
        PrimitiveSerialDescriptor(Argon2::class.qualifiedName!!, PrimitiveKind.STRING)

    override fun serialize(
        encoder: Encoder,
        value: Argon2,
    ) = encoder.encodeString(value.argon2)

    override fun deserialize(decoder: Decoder) =
        decoder.decodeString().let { string ->
            Argon2.tryFromHashed(string).getOrElse { Argon2(string) }
        }
}
