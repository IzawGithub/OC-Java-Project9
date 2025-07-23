@file:OptIn(ExperimentalUuidApi::class)

package com.medilabosolutions.utils

import com.medilabosolutions.models.FIXTURE_JOHN_DOE
import com.medilabosolutions.models.Role
import com.medilabosolutions.models.User
import kotlin.uuid.ExperimentalUuidApi

val User.Companion.FIXTURE_PATIENT
    get() = User.FIXTURE_JOHN_DOE.copy(surname = "Patient", name = "Patient", role = Role.Patient)
val User.Companion.FIXTURE_PRACTITIONER
    get() =
        User.FIXTURE_JOHN_DOE.copy(
            surname = "Practitioner",
            name = "Practitioner",
            role = Role.Practitioner,
        )
val User.Companion.FIXTURE_ORGANIZER
    get() =
        User.FIXTURE_JOHN_DOE.copy(surname = "Organizer", name = "Organizer", role = Role.Organizer)
