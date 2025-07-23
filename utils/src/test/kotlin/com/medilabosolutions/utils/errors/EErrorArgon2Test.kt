package com.medilabosolutions.utils.errors

import com.diffplug.selfie.StringSelfie
import com.medilabosolutions.utils.LocaleSelfie
import com.medilabosolutions.utils.specs.error
import io.kotest.core.spec.style.FunSpec

private class EErrorArgon2Selfie : LocaleSelfie {
    override suspend fun selfie(
        selfie: StringSelfie,
        name: String,
    ) = selfie.toMatchDisk(name).let {}
}

class EErrorArgon2Test

class EErrorArgon2InvalidTest :
    FunSpec({
        include(
            error<EErrorArgon2.Invalid>(
                ctor = { it?.let { EErrorArgon2.Invalid(it) } ?: EErrorArgon2.Invalid() },
                selfie = EErrorArgon2Selfie(),
            ),
        )
    })
