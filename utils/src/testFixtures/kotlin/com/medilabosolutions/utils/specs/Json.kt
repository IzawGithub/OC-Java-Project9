package com.medilabosolutions.utils.specs

import com.diffplug.selfie.coroutines.expectSelfie
import com.github.michaelbull.result.runCatching
import com.medilabosolutions.utils.LocaleSelfie
import com.medilabosolutions.utils.Logs
import com.medilabosolutions.utils.Tags
import com.medilabosolutions.utils.jsonString
import com.medilabosolutions.utils.nameTestWithParents
import io.kotest.assertions.throwables.shouldNotThrowAny
import io.kotest.common.ExperimentalKotest
import io.kotest.core.spec.style.funSpec
import io.kotest.matchers.equals.shouldBeEqual
import io.kotest.property.Arb
import io.kotest.property.assume
import io.kotest.property.checkAll
import kotlinx.serialization.json.Json

@OptIn(ExperimentalKotest::class)
inline fun <reified T : Any> json(
    arb: Arb<T>,
    crossinline fixture: () -> T,
    selfie: LocaleSelfie,
) = funSpec {
    context("Json").config(tags = setOf(Tags.Json)) {
        val json = Json { prettyPrint = true }

        context("Deserialize").config(tags = setOf(Tags.Deserialize)) {
            context("Error").config(tags = setOf(Tags.Error)) {
                context("Property").config(tags = setOf(Tags.Property)) {
                    checkAll(Arb.jsonString()) {
                        val resultDeserialize =
                            runCatching {
                                json.decodeFromString<T>(it.toString())
                            }
                        assume(resultDeserialize.isErr)
                    }
                }
            }
            context("Success").config(tags = setOf(Tags.Success)) {
                context("Property").config(tags = setOf(Tags.Property)) {
                    checkAll(arb) { expected ->
                        val actual = json.decodeFromString<T>(json.encodeToString(expected))

                        expected.shouldBeEqual(actual)
                    }
                }
            }
        }
        context("Serialize").config(tags = setOf(Tags.Serialize)) {
            context("Success").config(tags = setOf(Tags.Success)) {
                context("Property").config(tags = setOf(Tags.Property)) {
                    checkAll(arb) { shouldNotThrowAny { json.encodeToString(it) } }
                }
                test(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                    val logs = Logs<T>()

                    val actual = json.encodeToString(fixture())

                    expectSelfie(actual).let { selfie.selfie(it) }
                    expectSelfie(logs.toString()).let { selfie.selfie(it, "logs") }
                }
            }
        }
    }
}
