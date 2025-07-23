package com.medilabosolutions.models

import com.diffplug.selfie.StringSelfie
import com.medilabosolutions.utils.LocaleSelfie
import com.medilabosolutions.utils.specs.enum
import io.kotest.core.spec.style.FunSpec

private class GenderSelfie : LocaleSelfie {
    override suspend fun selfie(
        selfie: StringSelfie,
        name: String,
    ) = selfie.toMatchDisk(name).let {}
}

class GenderTest : FunSpec({ include(enum<Gender>(fixture = Gender.Man, selfie = GenderSelfie())) })
