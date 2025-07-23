package com.medilabosolutions.repositories

import com.diffplug.selfie.StringSelfie
import com.github.michaelbull.result.flatMap
import com.github.michaelbull.result.map
import com.github.michaelbull.result.unwrap
import com.github.michaelbull.result.unwrapError
import com.medilabosolutions.databases.MapDatabase
import com.medilabosolutions.errors.EErrorSecurity
import com.medilabosolutions.models.Consultation
import com.medilabosolutions.models.FIXTURE_JOHN_DOE
import com.medilabosolutions.models.Role
import com.medilabosolutions.models.User
import com.medilabosolutions.models.UserAdmin
import com.medilabosolutions.models.consultation
import com.medilabosolutions.specs.repository.repository
import com.medilabosolutions.specs.repository.testRepositoryWithLogs
import com.medilabosolutions.utils.FIXTURE_PATIENT
import com.medilabosolutions.utils.FIXTURE_PRACTITIONER
import com.medilabosolutions.utils.LocaleSelfie
import com.medilabosolutions.utils.Tags
import com.medilabosolutions.utils.nameTestWithParents
import io.kotest.common.ExperimentalKotest
import io.kotest.core.spec.style.FunSpec
import io.kotest.property.Arb
import kotlin.uuid.ExperimentalUuidApi

private object ConsultationRepositorySelfie : LocaleSelfie {
    override suspend fun selfie(
        selfie: StringSelfie,
        name: String,
    ) = selfie.toMatchDisk(name).let {}
}

@OptIn(ExperimentalKotest::class, ExperimentalUuidApi::class)
class ConsultationRepositoryTest :
    FunSpec({
        val repository = ConsultationRepository(MapDatabase())
        val fixture = { Consultation.FIXTURE_JOHN_DOE }

        include(
            repository(repository, arb = Arb.consultation(), fixture, ConsultationRepositorySelfie),
        )

        context("TryCreate") {
            context("Error").config(tags = setOf(Tags.Error)) {
                context("${EErrorSecurity.Authorisation::class.simpleName}") {
                    test(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                        testRepositoryWithLogs(
                            EErrorSecurity.Authorisation(Role.Organizer, User.FIXTURE_PATIENT.role),
                            ConsultationRepositorySelfie,
                        ) {
                            repository
                                .tryCreate(User.FIXTURE_PATIENT, Consultation.FIXTURE_JOHN_DOE)
                                .unwrapError()
                        }
                    }
                }
            }
            context("Success").config(tags = setOf(Tags.Success)) {
                test(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                    testRepositoryWithLogs(
                        Consultation.FIXTURE_JOHN_DOE,
                        ConsultationRepositorySelfie,
                    ) {
                        repository
                            .tryCreate(User.FIXTURE_PRACTITIONER, Consultation.FIXTURE_JOHN_DOE)
                            .apply {
                                repository.tryDelete(
                                    UserAdmin.ADMIN,
                                    Consultation.FIXTURE_JOHN_DOE.id,
                                )
                            }.unwrap()
                    }
                }
            }
        }

        context("Read") {
            context("TryReadAllFromUser") {
                context("Error").config(tags = setOf(Tags.Error)) {
                    context("'${EErrorSecurity.Authorisation::class.simpleName}'") {
                        test(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                            testRepositoryWithLogs(
                                EErrorSecurity.Authorisation(
                                    Role.Organizer,
                                    User.FIXTURE_PATIENT.role,
                                ),
                                ConsultationRepositorySelfie,
                            ) {
                                repository
                                    .tryReadAllFromUser(
                                        User.FIXTURE_PATIENT,
                                        User.FIXTURE_JOHN_DOE.id,
                                    ).unwrapError()
                            }
                        }
                    }
                }
                context("Success").config(tags = setOf(Tags.Success)) {
                    context(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                        testRepositoryWithLogs(
                            listOf(Consultation.FIXTURE_JOHN_DOE),
                            ConsultationRepositorySelfie,
                        ) {
                            repository
                                .tryCreate(UserAdmin.ADMIN, Consultation.FIXTURE_JOHN_DOE)
                                .flatMap {
                                    repository.tryReadAllFromUser(
                                        UserAdmin.ADMIN,
                                        Consultation.FIXTURE_JOHN_DOE.user.id,
                                    )
                                }.apply {
                                    repository.tryDelete(
                                        UserAdmin.ADMIN,
                                        Consultation.FIXTURE_JOHN_DOE.id,
                                    )
                                }.unwrap()
                        }
                    }
                }
            }
            test("TryReadAllFromCurrentUser").config(tags = setOf(Tags.Log)) {
                testRepositoryWithLogs(
                    listOf(Consultation.FIXTURE_JOHN_DOE),
                    ConsultationRepositorySelfie,
                ) {
                    repository
                        .tryCreate(UserAdmin.ADMIN, Consultation.FIXTURE_JOHN_DOE)
                        .map { repository.readAllFromCurrentUser(User.FIXTURE_JOHN_DOE) }
                        .apply {
                            repository.tryDelete(UserAdmin.ADMIN, Consultation.FIXTURE_JOHN_DOE.id)
                        }.unwrap()
                }
            }
        }
    })
