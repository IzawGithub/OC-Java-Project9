@file:OptIn(ExperimentalUuidApi::class)

package com.medilabosolutions.models

import com.diffplug.selfie.StringSelfie
import com.medilabosolutions.utils.LocaleSelfie
import com.medilabosolutions.utils.argon2WeakHashing
import com.medilabosolutions.utils.specs.json
import io.kotest.core.spec.style.FunSpec
import io.kotest.property.Arb
import io.kotest.property.arbitrary.map
import kotlin.uuid.ExperimentalUuidApi

private class UserSelfie : LocaleSelfie {
    override suspend fun selfie(
        selfie: StringSelfie,
        name: String,
    ) = selfie.toMatchDisk(name).let {}
}

class UserTest :
    FunSpec({
        include(
            json(
                arb = Arb.user(password = Arb.argon2WeakHashing()),
                fixture = { User.FIXTURE_JOHN_DOE },
                selfie = UserSelfie(),
            ),
        )
    })

class UserNullableTest :
    FunSpec({
        include(
            json(
                arb =
                    Arb.user(password = Arb.argon2WeakHashing()).map {
                        it.toNullable().copy(lastUpdatedTimestamp = it.timestamp)
                    },
                fixture = {
                    User.FIXTURE_JOHN_DOE.let {
                        it.toNullable().copy(lastUpdatedTimestamp = it.timestamp)
                    }
                },
                selfie = UserSelfie(),
            ),
        )
    })
