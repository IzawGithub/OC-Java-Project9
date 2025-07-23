package com.medilabosolutions.models.errors

import com.diffplug.selfie.StringSelfie
import com.medilabosolutions.utils.FIXTURE
import com.medilabosolutions.utils.LocaleSelfie
import com.medilabosolutions.utils.specs.error
import io.kotest.core.spec.style.FunSpec

class EErrorPhoneNumberTest

private class EErrorPhoneNumberSelfie : LocaleSelfie {
    override suspend fun selfie(
        selfie: StringSelfie,
        name: String,
    ) = selfie.toMatchDisk(name).let {}
}

class EErrorPhoneNumberInvalidTest :
    FunSpec({
        include(
            error<EErrorPhoneNumber.Invalid>(
                ctor = {
                    it?.let { EErrorPhoneNumber.Invalid(String.FIXTURE, it) }
                        ?: EErrorPhoneNumber.Invalid(String.FIXTURE)
                },
                selfie = EErrorPhoneNumberSelfie(),
            ),
        )
    })
