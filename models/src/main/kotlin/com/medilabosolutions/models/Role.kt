package com.medilabosolutions.models

import kotlinx.serialization.Serializable

/**
 * Define the authorisation that a [User] can have.
 *
 * The lower the [Role.ordinal] value, the higher the authorisation.
 */
@Serializable
enum class Role {
    // The position is important!
    // From most permission to lowest
    Admin,
    Organizer,
    Practitioner,
    Patient,
}
