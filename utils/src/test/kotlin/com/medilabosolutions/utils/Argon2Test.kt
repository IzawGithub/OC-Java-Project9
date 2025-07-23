package com.medilabosolutions.utils

import com.diffplug.selfie.StringSelfie
import com.diffplug.selfie.coroutines.expectSelfie
import com.github.michaelbull.result.runCatching
import com.github.michaelbull.result.unwrap
import com.github.michaelbull.result.unwrapError
import com.medilabosolutions.utils.errors.EErrorArgon2
import com.medilabosolutions.utils.specs.json
import com.medilabosolutions.utils.specs.toString
import io.kotest.assertions.throwables.shouldNotThrowAny
import io.kotest.common.ExperimentalKotest
import io.kotest.core.spec.style.FunSpec
import io.kotest.matchers.equals.shouldBeEqual
import io.kotest.matchers.equals.shouldNotBeEqual
import io.kotest.property.Arb
import io.kotest.property.arbitrary.element
import io.kotest.property.arbitrary.string
import io.kotest.property.assume
import io.kotest.property.checkAll
import kotlinx.serialization.json.Json

private class Argon2Selfie : LocaleSelfie {
    override suspend fun selfie(
        selfie: StringSelfie,
        name: String,
    ) = selfie.toMatchDisk(name).let {}
}

@OptIn(ExperimentalKotest::class)
class Argon2Test :
    FunSpec({
        context("Constructor").config(tags = setOf(Tags.Constructor)) {
            context("Success").config(tags = setOf(Tags.Success)) {
                context("Property").config(tags = setOf(Tags.Property)) {
                    context("FromHashed") {
                        checkAll(Arb.argon2()) { expected ->
                            val actual = Argon2.tryFromHashed(expected.argon2).unwrap()

                            expected.shouldBeEqual(actual)
                        }
                    }
                    context("Argon2(String)") {
                        checkAll(Arb.string()) { shouldNotThrowAny { Argon2(it) } }
                    }
                }
            }
            context("Error").config(tags = setOf(Tags.Error)) {
                val fromHashedErrorInvalid: (String) -> Unit = {
                    val expected = EErrorArgon2.Invalid()
                    val actual = Argon2.tryFromHashed(it).also { assume(it.isErr) }.unwrapError()

                    expected.shouldBeEqual(actual)
                }
                context("Property").config(tags = setOf(Tags.Property)) {
                    checkAll(Arb.string()) { fromHashedErrorInvalid(it) }
                }
                test("Argon2.FromHashed(String) Error: '${EErrorArgon2.Invalid::class.simpleName}'")
                    .config(tags = setOf(Tags.Log)) {
                        val logs = Logs<Argon2>()

                        fromHashedErrorInvalid(String.FIXTURE)

                        expectSelfie(logs.toString()).toMatchDisk()
                    }
            }
            context("Success").config(tags = setOf(Tags.Success)) {
                test("Argon2(String)").config(tags = setOf(Tags.Log)) {
                    val logs = Logs<Argon2>()

                    shouldNotThrowAny { Argon2(String.FIXTURE) }
                    expectSelfie(logs.toString()).toMatchDisk()
                }
            }
        }

        context("Equal").config(tags = setOf(Tags.Equal)) {
            context("Error").config(tags = setOf(Tags.Error)) {
                test("Different salt") {
                    val notExpected = Argon2(String.FIXTURE)
                    val actual = Argon2(String.FIXTURE)

                    notExpected.shouldNotBeEqual(actual)
                }
            }
            context("Success").config(tags = setOf(Tags.Success)) {
                test("Same salt") {
                    val expected = Argon2(String.FIXTURE, String.FIXTURE)
                    val actual = Argon2(String.FIXTURE, String.FIXTURE)

                    expected.shouldBeEqual(actual)
                }
            }
        }

        include(toString(arb = Arb.element(Argon2.FIXTURE), selfie = Argon2Selfie()))

        include(json(arb = Arb.argon2(), fixture = { Argon2.FIXTURE }, selfie = Argon2Selfie()))
        context("Json").config(tags = setOf(Tags.Json)) {
            val json = Json { prettyPrint = true }

            context("Deserialize").config(tags = setOf(Tags.Deserialize)) {
                test("Not hashed").config(tags = setOf(Tags.Log)) {
                    val logs = Logs<Argon2>()

                    runCatching { json.decodeFromString<Argon2>("\"${String.FIXTURE}\"") }.unwrap()

                    expectSelfie(logs.toString()).toMatchDisk()
                }
            }
        }
    })
