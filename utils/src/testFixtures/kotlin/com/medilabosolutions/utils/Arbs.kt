package com.medilabosolutions.utils

import io.kotest.property.Arb
import io.kotest.property.RandomSource
import io.kotest.property.arbitrary.arbitrary
import io.kotest.property.arbitrary.element
import io.kotest.property.arbitrary.enum
import io.kotest.property.arbitrary.string
import io.kotest.property.arbitrary.stringPattern
import io.kotest.property.arbitrary.uInt
import kotlinx.serialization.json.JsonPrimitive

/** Create arbitrary [Argon2] for testing. */
fun Arb.Companion.argon2(
    type: Arb<Argon2.Parameters.Type>? = null,
    version: Arb<Argon2.Parameters.Version>? = null,
    memory: Arb<UInt>? = null,
    iterations: Arb<UInt>? = null,
    parallelism: Arb<UInt>? = null,
    saltLength: Arb<UInt>? = null,
    digestLength: Arb<UInt>? = null,
    rawSecret: Arb<String>? = null,
    salt: Arb<String>? = null,
): Arb<Argon2> =
    object : Arb<Argon2>() {
        val ARB =
            arbitrary {
                val defaultParam = Argon2.Parameters()

                val param =
                    Argon2.Parameters(
                        type = type?.bind() ?: Arb.enum<Argon2.Parameters.Type>().bind(),
                        version = version?.bind() ?: Arb.enum<Argon2.Parameters.Version>().bind(),
                        // Try not to completely blow up the processing power needed for property
                        // testing
                        //
                        // Hopefully...
                        //
                        // Maybe...
                        // TODO: These should be a type and not magic values
                        memory = memory?.bind() ?: Arb.uInt(2u, defaultParam.memory).bind(),
                        iterations = iterations?.bind() ?: Arb.uInt(1u, defaultParam.iterations).bind(),
                        parallelism =
                            parallelism?.bind() ?: Arb.uInt(1u, defaultParam.parallelism).bind(),
                        saltLength = saltLength?.bind() ?: Arb.uInt(1u, defaultParam.saltLength).bind(),
                        digestLength =
                            digestLength?.bind() ?: Arb.uInt(4u, defaultParam.digestLength).bind(),
                    )

                Argon2(
                    rawSecret = rawSecret?.bind() ?: Arb.string(param.digestLength.toInt()).bind(),
                    salt = salt?.bind() ?: Arb.string(param.saltLength.toInt()).bind(),
                    parameters = param,
                )
            }

        override fun edgecase(rs: RandomSource) = null

        override fun sample(rs: RandomSource) = ARB.sample(rs)
    }

fun Arb.Companion.argon2WeakHashing() =
    Arb.argon2(
        memory = Arb.element(2u),
        iterations = Arb.element(1u),
        parallelism = Arb.element(1u),
        saltLength = Arb.element(1u),
        digestLength = Arb.element(4u),
    )

/** Create arbitrary [Base64String] for testing. */
fun Arb.Companion.base64String(): Arb<Base64String> =
    object : Arb<Base64String>() {
        val ARB = arbitrary { Base64String(Arb.string().bind()) }

        override fun edgecase(rs: RandomSource) = Base64String("")

        override fun sample(rs: RandomSource) = ARB.sample(rs)
    }

/** Create arbitrary [JsonPrimitive] constructed from a [String] for testing. */
fun Arb.Companion.jsonString(): Arb<JsonPrimitive> =
    object : Arb<JsonPrimitive>() {
        val ARB = arbitrary { JsonPrimitive(Arb.stringPattern("[^\\\\]*").bind()) }

        override fun edgecase(rs: RandomSource) = JsonPrimitive("")

        override fun sample(rs: RandomSource) = ARB.sample(rs)
    }
