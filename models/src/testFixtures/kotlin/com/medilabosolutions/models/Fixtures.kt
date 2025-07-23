@file:OptIn(ExperimentalUuidApi::class)

package com.medilabosolutions.models

import com.medilabosolutions.utils.Argon2
import com.medilabosolutions.utils.FIXTURE
import kotlinx.datetime.Instant
import kotlinx.datetime.LocalDate
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

val Consultation.Companion.FIXTURE_JOHN_DOE: Consultation
    get() =
        {
            val johnDoe = User.FIXTURE_JOHN_DOE

            Consultation(
                id = Uuid.FIXTURE,
                user = johnDoe.intoConsultationUser(),
                symptoms = setOf(Symptoms.Smoker),
                notes = listOf("${johnDoe.surname} ${johnDoe.name} notes"),
                timestamp = Instant.fromEpochMilliseconds(0),
            )
        }()

val PhoneNumber.Companion.FIXTURE: PhoneNumber
    get() = PhoneNumber("111-222-1337")

val User.Companion.FIXTURE_PASSWORD_JOHN_DOE: String
    get() = "Password John Doe"
val User.Companion.FIXTURE_PASSWORD_JANE_DOE: String
    get() = "Password Jane Doe"

val User.Companion.FIXTURE_JOHN_DOE: User
    get() =
        User(
            id = Uuid.FIXTURE,
            surname = "John",
            name = "Doe",
            role = Role.Patient,
            password = Argon2(User.FIXTURE_PASSWORD_JOHN_DOE, String.FIXTURE),
            birthday = LocalDate.fromEpochDays(0),
            gender = Gender.Man,
            address = "John Doe Address",
            phoneNumber = PhoneNumber.FIXTURE,
            timestamp = Instant.fromEpochMilliseconds(0),
        )

val User.Companion.FIXTURE_JANE_DOE: User
    get() =
        User(
            id = Uuid.parse("76543210-dcba-cba1-dcba-ba9876543210"),
            surname = "Jane",
            name = "Doe",
            role = Role.Patient,
            password = Argon2(User.FIXTURE_PASSWORD_JANE_DOE, String.FIXTURE),
            birthday = LocalDate.fromEpochDays(0),
            gender = Gender.Woman,
            address = "Jane Doe Address",
            phoneNumber = PhoneNumber.FIXTURE,
            timestamp = Instant.fromEpochMilliseconds(0),
        )
