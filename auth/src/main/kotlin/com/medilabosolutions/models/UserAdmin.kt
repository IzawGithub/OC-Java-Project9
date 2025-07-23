package com.medilabosolutions.models

import com.medilabosolutions.utils.Argon2
import com.medilabosolutions.utils.DotEnv
import kotlinx.datetime.Instant
import kotlinx.datetime.LocalDate
import kotlin.uuid.Uuid
import kotlin.uuid.ExperimentalUuidApi

@OptIn(ExperimentalUuidApi::class)
object UserAdmin {
    internal val ADMIN_UUID = DotEnv.env["ADMIN_UUID"]!!
        .let { Uuid.parse(it) }
    internal val ADMIN_PASSWORD = DotEnv.env["ADMIN_PASSWORD"]!!

    val ADMIN =
        User(
            id = ADMIN_UUID,
            surname = "MediLabo",
            name = "MediLabo Admin",
            role = Role.Admin,
            password = Argon2(ADMIN_PASSWORD),
            birthday = LocalDate.fromEpochDays(0),
            gender = Gender.Man,
            timestamp = Instant.fromEpochMilliseconds(0),
        )
}
