package com.medilabosolutions.utils

import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

val Argon2.Companion.FIXTURE: Argon2
    get() = Argon2(String.FIXTURE, String.FIXTURE)

val Base64String.Companion.FIXTURE: Base64String
    get() = Base64String(String.FIXTURE)

val Int.Companion.FIXTURE: Int
    get() = 1337

val String.Companion.FIXTURE: String
    get() = "0xDEADBEEF"

@OptIn(ExperimentalUuidApi::class)
val Uuid.Companion.FIXTURE: Uuid
    get() = Uuid.parse("01234567-abcd-1abc-abcd-0123456789ab")
