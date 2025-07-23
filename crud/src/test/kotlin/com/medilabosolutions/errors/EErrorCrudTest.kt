@file:OptIn(ExperimentalUuidApi::class)

package com.medilabosolutions.errors

import com.diffplug.selfie.StringSelfie
import com.medilabosolutions.utils.FIXTURE
import com.medilabosolutions.utils.LocaleSelfie
import com.medilabosolutions.utils.specs.error
import io.kotest.core.spec.style.FunSpec
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

private class EErrorCrudSelfie : LocaleSelfie {
    override suspend fun selfie(
        selfie: StringSelfie,
        name: String,
    ) = selfie.toMatchDisk(name).let {}
}

class EErrorCrudAlreadyExistTest :
    FunSpec({
        include(
            error<EErrorCrud.AlreadyExist>(
                ctor = {
                    it?.let { EErrorCrud.AlreadyExist(Uuid.FIXTURE, it) }
                        ?: EErrorCrud.AlreadyExist(Uuid.FIXTURE)
                },
                selfie = EErrorCrudSelfie(),
            ),
        )
    })

class EErrorCrudDoesNotExistTest :
    FunSpec({
        include(
            error<EErrorCrud.DoesNotExist>(
                ctor = {
                    it?.let { EErrorCrud.DoesNotExist(Uuid.FIXTURE, it) }
                        ?: EErrorCrud.DoesNotExist(Uuid.FIXTURE)
                },
                selfie = EErrorCrudSelfie(),
            ),
        )
    })
