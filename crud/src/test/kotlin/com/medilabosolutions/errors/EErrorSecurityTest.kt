package com.medilabosolutions.errors

import com.diffplug.selfie.StringSelfie
import com.medilabosolutions.models.Role
import com.medilabosolutions.utils.LocaleSelfie
import com.medilabosolutions.utils.specs.error
import io.kotest.core.spec.style.FunSpec

private class EErrorSecuritySelfie : LocaleSelfie {
    override suspend fun selfie(
        selfie: StringSelfie,
        name: String,
    ) = selfie.toMatchDisk(name).let {}
}

class EErrorSecurityAuthenticationTest :
    FunSpec({
        include(
            error<EErrorSecurity.Authentication>(
                ctor = {
                    it?.let { EErrorSecurity.Authentication(it) } ?: EErrorSecurity.Authentication()
                },
                selfie = EErrorSecuritySelfie(),
            ),
        )
    })

class EErrorSecurityAuthorisationTest :
    FunSpec({
        include(
            error<EErrorSecurity.Authorisation>(
                ctor = {
                    it?.let { EErrorSecurity.Authorisation(Role.Organizer, Role.Patient, it) }
                        ?: EErrorSecurity.Authorisation(Role.Organizer, Role.Patient)
                },
                selfie = EErrorSecuritySelfie(),
            ),
        )
    })
