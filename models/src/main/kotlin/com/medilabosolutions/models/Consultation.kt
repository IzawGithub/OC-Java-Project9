@file:OptIn(ExperimentalUuidApi::class, ExperimentalSerializationApi::class)

package com.medilabosolutions.models

import kotlinx.datetime.Clock
import kotlinx.datetime.Instant
import kotlinx.datetime.LocalDate
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import kotlinx.serialization.EncodeDefault
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.Serializable
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

// ╔═════════════════════════════════╗
// ║                                 ║
// ║         BUSINESS  LOGIC         ║
// ║                                 ║
// ╚═════════════════════════════════╝
internal object AgeRange {
    val NONE = UInt.MIN_VALUE..1u
    val CALCULATE = 2u..7u
    val EARLY_ONSET = 8u..Symptoms.entries.size.toUInt()

    // TODO: Shouldn't it be borderline?
    // The document says borderline is only for older patient
    val YOUNG_MAN_NONE = 2u..2U
    val YOUNG_MAN_DANGER = 3u..4u
    val YOUNG_MAN_EARLY_ONSET = 5u..Symptoms.entries.size.toUInt()

    // TODO: Same here
    val YOUNG_WOMAN_NONE = 2u..3u
    val YOUNG_WOMAN_DANGER = 4u..6u
    val YOUNG_WOMAN_EARLY_ONSET = 7u..Symptoms.entries.size.toUInt()

    const val YOUNG_AGE = 30u

    val OLD_BORDERLINE = 2u..5u
    val OLD_DANGER = 6u..7u
}

/**
 * Store a [User] data that is needed to calculate the [Risk].
 *
 * This act like a snapshot of the state of the [User] at the time of the [Consultation].
 */
@Serializable
data class ConsultationUser(
    val id: Uuid,
    val gender: Gender,
    val birthday: LocalDate,
    val age: UInt,
) {
    @EncodeDefault val isYoung = age < AgeRange.YOUNG_AGE

    constructor(
        id: Uuid,
        gender: Gender,
        birthday: LocalDate,
        timestamp: Instant,
    ) : this(
        id,
        gender,
        birthday,
        (timestamp.toLocalDateTime(TimeZone.UTC).year - birthday.year).toUInt(),
    )
}

fun User.intoConsultationUser() = ConsultationUser(this.id, this.gender, this.birthday, Clock.System.now())

/**
 * Define a [Consultation] done by a [User].
 *
 * A consultation is defined as someone having a rendez-vous with a [Role.Practitioner].
 *
 * The practitioner needs to list the symptoms that a user have, and the [Consultation.risk] will
 * then be automatically calculated.
 *
 * // TODO: Should we have a field with practitioner id?
 */
@Serializable
data class Consultation(
    override val id: Uuid = Uuid.random(),
    val user: ConsultationUser,
    var symptoms: Set<Symptoms>,
    var notes: List<String>,
    @EncodeDefault override val timestamp: Instant = Clock.System.now(),
    @EncodeDefault override val lastUpdatedTimestamp: Instant = timestamp,
) : IModel<Consultation, ConsultationNullable> {
    @EncodeDefault
    val risk: Risk =
        when (symptoms.size.toUInt()) {
            in AgeRange.NONE -> Risk.None
            in AgeRange.CALCULATE ->
                when (user.isYoung) {
                    true ->
                        when (user.gender) {
                            Gender.Man ->
                                when (symptoms.size.toUInt()) {
                                    in AgeRange.YOUNG_MAN_NONE -> Risk.None
                                    in AgeRange.YOUNG_MAN_DANGER -> Risk.Danger
                                    in AgeRange.YOUNG_MAN_EARLY_ONSET -> Risk.EarlyOnset
                                    else -> error("Unreachable")
                                }
                            Gender.Woman -> {
                                when (symptoms.size.toUInt()) {
                                    in AgeRange.YOUNG_WOMAN_NONE -> Risk.None
                                    in AgeRange.YOUNG_WOMAN_DANGER -> Risk.Danger
                                    in AgeRange.YOUNG_WOMAN_EARLY_ONSET -> Risk.EarlyOnset
                                    else -> error("Unreachable")
                                }
                            }
                        }
                    false ->
                        when (symptoms.size.toUInt()) {
                            in AgeRange.OLD_BORDERLINE -> Risk.Borderline
                            in AgeRange.OLD_DANGER -> Risk.Danger
                            else -> error("Unreachable")
                        }
                }
            in AgeRange.EARLY_ONSET -> Risk.EarlyOnset
            else -> error("Unreachable")
        }

    override fun toNullable() = ConsultationNullable(id, user, symptoms, notes)

    override fun copyFromUpdatable(nullableSelf: ConsultationNullable) =
        this.copy(
            id,
            nullableSelf.user ?: user,
            nullableSelf.symptoms ?: symptoms,
            nullableSelf.notes ?: notes,
            timestamp,
            nullableSelf.lastUpdatedTimestamp,
        )
}

@Serializable
data class ConsultationNullable(
    override var id: Uuid,
    var user: ConsultationUser? = null,
    var symptoms: Set<Symptoms>? = null,
    var notes: List<String>? = null,
    @EncodeDefault override var lastUpdatedTimestamp: Instant = Clock.System.now(),
) : IModelNullable<ConsultationNullable, Consultation>
