package com.medilabosolutions.utils

import com.diffplug.selfie.StringSelfie
import com.medilabosolutions.utils.specs.equal
import com.medilabosolutions.utils.specs.json
import com.medilabosolutions.utils.specs.toString
import io.kotest.assertions.throwables.shouldNotThrowAny
import io.kotest.common.ExperimentalKotest
import io.kotest.core.spec.style.FunSpec
import io.kotest.matchers.equals.shouldBeEqual
import io.kotest.property.Arb
import io.kotest.property.arbitrary.element
import io.kotest.property.arbitrary.string
import io.kotest.property.checkAll

private class Base64StringSelfie : LocaleSelfie {
    override suspend fun selfie(
        selfie: StringSelfie,
        name: String,
    ) = selfie.toMatchDisk(name).let {}
}

@OptIn(ExperimentalKotest::class)
class Base64StringTest :
    FunSpec({
        context("Constructor").config(tags = setOf(Tags.Constructor)) {
            context("Success").config(tags = setOf(Tags.Success)) {
                context("Property").config(tags = setOf(Tags.Property)) {
                    checkAll(Arb.string()) { expected ->
                        val actual = shouldNotThrowAny { Base64String(expected).decodedString }

                        expected.shouldBeEqual(actual)
                    }
                }
            }
        }

        include(equal(fixture = { Base64String.FIXTURE }, selfie = Base64StringSelfie()))

        include(toString(arb = Arb.element(Base64String.FIXTURE), selfie = Base64StringSelfie()))

        include(
            json(
                arb = Arb.base64String(),
                fixture = { Base64String.FIXTURE },
                selfie = Base64StringSelfie(),
            ),
        )
    })
