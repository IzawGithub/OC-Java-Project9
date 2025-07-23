package com.medilabosolutions.models

import kotlinx.serialization.Serializable

/**
 * Define the health risk factor of a [User].
 *
 * [Risk] is not stored per user, but per [Consultation], because increase/decrease with time.
 */
@Serializable
enum class Risk {
    None,
    Borderline,
    Danger,
    EarlyOnset,
}
