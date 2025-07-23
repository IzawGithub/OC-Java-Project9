package com.medilabosolutions.models

import com.diffplug.selfie.StringSelfie
import com.diffplug.selfie.coroutines.expectSelfie
import com.github.michaelbull.result.unwrapError
import com.medilabosolutions.models.errors.EErrorPhoneNumber
import com.medilabosolutions.utils.FIXTURE
import com.medilabosolutions.utils.LocaleSelfie
import com.medilabosolutions.utils.Logs
import com.medilabosolutions.utils.Tags
import com.medilabosolutions.utils.specs.json
import io.kotest.common.ExperimentalKotest
import io.kotest.core.spec.style.FunSpec
import io.kotest.matchers.equals.shouldBeEqual
import io.kotest.property.Arb
import io.kotest.property.arbitrary.element
import io.kotest.property.arbitrary.string
import io.kotest.property.assume
import io.kotest.property.checkAll

private class PhoneNumberSelfie : LocaleSelfie {
    override suspend fun selfie(
        selfie: StringSelfie,
        name: String,
    ) = selfie.toMatchDisk(name).let {}
}

@OptIn(ExperimentalKotest::class)
class PhoneNumberTest :
    FunSpec({
        context("Constructor").config(tags = setOf(Tags.Constructor)) {
            context("Error").config(tags = setOf(Tags.Error)) {
                fun phoneNumberErrorInvalid(string: String) {
                    val expected = EErrorPhoneNumber.Invalid(string)
                    val actual = PhoneNumber.tryNew(string).also { assume(it.isErr) }.unwrapError()

                    expected.shouldBeEqual(actual)
                }
                context("Property").config(tags = setOf(Tags.Property)) {
                    checkAll(Arb.string()) { phoneNumberErrorInvalid(it) }
                }
                test("PhoneNumber(String): '${EErrorPhoneNumber.Invalid::class.simpleName}'")
                    .config(tags = setOf(Tags.Log)) {
                        val logs = Logs<PhoneNumber>()
                        phoneNumberErrorInvalid(String.FIXTURE)
                        expectSelfie(logs.toString()).toMatchDisk()
                    }
            }
            context("Success").config(tags = setOf(Tags.Success)) {
                context("Property").config(tags = setOf(Tags.Property)) {
                    checkAll(Arb.phoneNumber()) {}
                }
            }
        }

        include(
            com.medilabosolutions.utils.specs.toString(
                arb = Arb.element(PhoneNumber.FIXTURE),
                selfie = PhoneNumberSelfie(),
            ),
        )

        include(
            json(
                arb = Arb.phoneNumber(),
                fixture = { PhoneNumber.FIXTURE },
                selfie = PhoneNumberSelfie(),
            ),
        )
    })
