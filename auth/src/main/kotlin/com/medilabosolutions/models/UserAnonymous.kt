package com.medilabosolutions.models

import com.medilabosolutions.utils.Argon2
import kotlinx.datetime.Instant
import kotlinx.datetime.LocalDate
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@OptIn(ExperimentalUuidApi::class)
object UserAnonymous {
    internal const val ANON_PASSWORD = "Anonymous"

    val ANON =
        User(
            id = Uuid.NIL,
            surname = "Anonymous",
            name = "Anonymous",
            role = Role.Patient,
            password = Argon2(ANON_PASSWORD),
            birthday = LocalDate.fromEpochDays(0),
            gender = Gender.Man,
            timestamp = Instant.fromEpochMilliseconds(0),
        )
}
