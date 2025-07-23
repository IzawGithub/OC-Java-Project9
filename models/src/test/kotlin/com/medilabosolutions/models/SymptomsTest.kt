package com.medilabosolutions.models

import com.diffplug.selfie.StringSelfie
import com.medilabosolutions.utils.LocaleSelfie
import com.medilabosolutions.utils.specs.enum
import io.kotest.core.spec.style.FunSpec

private class SymptomsSelfie : LocaleSelfie {
    override suspend fun selfie(
        selfie: StringSelfie,
        name: String,
    ) = selfie.toMatchDisk(name).let {}
}

class SymptomsTest : FunSpec({ include(enum<Symptoms>(fixture = Symptoms.Anormal, selfie = SymptomsSelfie())) })
