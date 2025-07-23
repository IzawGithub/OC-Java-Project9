@file:OptIn(ExperimentalUuidApi::class)

package com.medilabosolutions.models

import com.diffplug.selfie.StringSelfie
import com.medilabosolutions.utils.LocaleSelfie
import com.medilabosolutions.utils.Tags
import com.medilabosolutions.utils.argon2WeakHashing
import com.medilabosolutions.utils.specs.json
import io.kotest.common.ExperimentalKotest
import io.kotest.core.spec.style.FunSpec
import io.kotest.matchers.equals.shouldBeEqual
import io.kotest.property.Arb
import io.kotest.property.Exhaustive
import io.kotest.property.arbitrary.element
import io.kotest.property.arbitrary.list
import io.kotest.property.arbitrary.map
import io.kotest.property.checkAll
import io.kotest.property.exhaustive.enum
import io.kotest.property.kotlinx.datetime.date
import kotlinx.datetime.Clock
import kotlinx.datetime.LocalDate
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import kotlin.uuid.ExperimentalUuidApi

private class ConsultationSelfie : LocaleSelfie {
    override suspend fun selfie(
        selfie: StringSelfie,
        name: String,
    ) = selfie.toMatchDisk(name).let {}
}

fun UIntRange.toIntRange(): IntRange {
    require(this.first <= Int.MAX_VALUE.toUInt())
    require(this.last <= Int.MAX_VALUE.toUInt())
    return this.first.toInt()..this.last.toInt()
}

@OptIn(ExperimentalKotest::class)
class ConsultationTest :
    FunSpec({
        val currentYear =
            Clock.System
                .now()
                .toLocalDateTime(TimeZone.UTC)
                .year

        val youngRange = (currentYear - AgeRange.YOUNG_AGE.toInt() + 1)..currentYear
        val oldRange = LocalDate.fromEpochDays(0).year..<youngRange.min()

        val symptomGenerator: (UIntRange) -> Arb<Set<Symptoms>> = { range ->
            Arb.list(Exhaustive.enum<Symptoms>(), range.toIntRange()).map { it.toSortedSet() }
        }

        context("Risk").config(tags = setOf(Tags.Success)) {
            context("Property").config(tags = setOf(Tags.Property)) {
                context(Risk.None.name) {
                    checkAll(
                        Arb.consultation(
                            user = Arb.user(password = Arb.argon2WeakHashing()),
                            symptoms = symptomGenerator(0u..1u),
                        ),
                    ) {
                        it.risk.shouldBeEqual(Risk.None)
                    }
                }
                context("Young") {
                    context(Gender.Man.name) {
                        context(Risk.Danger.name) {
                            checkAll(
                                Arb.consultation(
                                    user =
                                        Arb.user(
                                            password = Arb.argon2WeakHashing(),
                                            gender = Arb.element(Gender.Man),
                                            birthday = Arb.date(youngRange),
                                        ),
                                    symptoms = symptomGenerator(AgeRange.YOUNG_MAN_DANGER),
                                ),
                            ) {
                                it.risk.shouldBeEqual(Risk.Danger)
                            }
                        }
                        context(Risk.EarlyOnset.name) {
                            checkAll(
                                Arb.consultation(
                                    user =
                                        Arb.user(
                                            password = Arb.argon2WeakHashing(),
                                            gender = Arb.element(Gender.Man),
                                            birthday = Arb.date(youngRange),
                                        ),
                                    symptoms = symptomGenerator(AgeRange.YOUNG_MAN_EARLY_ONSET),
                                ),
                            ) {
                                it.risk.shouldBeEqual(Risk.EarlyOnset)
                            }
                        }
                    }
                    context(Gender.Woman.name) {
                        context(Risk.Danger.name) {
                            checkAll(
                                Arb.consultation(
                                    user =
                                        Arb.user(
                                            password = Arb.argon2WeakHashing(),
                                            gender = Arb.element(Gender.Woman),
                                            birthday = Arb.date(youngRange),
                                        ),
                                    symptoms = symptomGenerator(AgeRange.YOUNG_WOMAN_DANGER),
                                ),
                            ) {
                                it.risk.shouldBeEqual(Risk.Danger)
                            }
                        }
                        context(Risk.EarlyOnset.name) {
                            checkAll(
                                Arb.consultation(
                                    user =
                                        Arb.user(
                                            password = Arb.argon2WeakHashing(),
                                            gender = Arb.element(Gender.Woman),
                                            birthday = Arb.date(youngRange),
                                        ),
                                    symptoms = symptomGenerator(AgeRange.YOUNG_WOMAN_EARLY_ONSET),
                                ),
                            ) {
                                it.risk.shouldBeEqual(Risk.EarlyOnset)
                            }
                        }
                    }
                }
                context("Old") {
                    context(Risk.Borderline.name) {
                        checkAll(
                            Arb.consultation(
                                user =
                                    Arb.user(
                                        password = Arb.argon2WeakHashing(),
                                        gender = Arb.element(Gender.Woman),
                                        birthday = Arb.date(oldRange),
                                    ),
                                symptoms = symptomGenerator(AgeRange.OLD_BORDERLINE),
                            ),
                        ) {
                            it.risk.shouldBeEqual(Risk.Borderline)
                        }
                    }
                    context(Risk.Danger.name) {
                        checkAll(
                            Arb.consultation(
                                user =
                                    Arb.user(
                                        password = Arb.argon2WeakHashing(),
                                        gender = Arb.element(Gender.Woman),
                                        birthday = Arb.date(oldRange),
                                    ),
                                symptoms = symptomGenerator(AgeRange.OLD_DANGER),
                            ),
                        ) {
                            it.risk.shouldBeEqual(Risk.Danger)
                        }
                    }
                }
                context(Risk.EarlyOnset.name) {
                    checkAll(
                        Arb.consultation(
                            user = Arb.user(password = Arb.argon2WeakHashing()),
                            symptoms = symptomGenerator(AgeRange.EARLY_ONSET),
                        ),
                    ) {
                        it.risk.shouldBeEqual(Risk.EarlyOnset)
                    }
                }
            }
        }

        include(
            json(
                arb = Arb.consultation(),
                fixture = { Consultation.FIXTURE_JOHN_DOE },
                selfie = ConsultationSelfie(),
            ),
        )
    })

class ConsultationNullableTest :
    FunSpec({
        include(
            json(
                arb =
                    Arb.consultation().map {
                        it.toNullable().copy(lastUpdatedTimestamp = it.timestamp)
                    },
                fixture = {
                    Consultation.FIXTURE_JOHN_DOE.let {
                        it.toNullable().copy(lastUpdatedTimestamp = it.timestamp)
                    }
                },
                selfie = ConsultationSelfie(),
            ),
        )
    })
