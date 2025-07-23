package com.medilabosolutions.models

import kotlinx.serialization.Serializable

/** List of [Symptoms] that a [User] can have, and are detected during a [Consultation]. */
@Serializable
enum class Symptoms {
    Anormal,
    Antibody,
    Cholesterol,
    Glycohemoglobin,
    Height,
    Microalbuminuria,
    Reaction,
    Relapse,
    Smoker,
    Vertigo,
    Weight,
}
