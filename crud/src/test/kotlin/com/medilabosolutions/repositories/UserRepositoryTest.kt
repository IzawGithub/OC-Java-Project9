package com.medilabosolutions.repositories

import com.diffplug.selfie.StringSelfie
import com.github.michaelbull.result.flatMap
import com.github.michaelbull.result.unwrap
import com.github.michaelbull.result.unwrapError
import com.medilabosolutions.databases.MapDatabase
import com.medilabosolutions.errors.EErrorCrud
import com.medilabosolutions.errors.EErrorSecurity
import com.medilabosolutions.models.FIXTURE_JANE_DOE
import com.medilabosolutions.models.FIXTURE_JOHN_DOE
import com.medilabosolutions.models.Role
import com.medilabosolutions.models.User
import com.medilabosolutions.models.UserAdmin
import com.medilabosolutions.models.user
import com.medilabosolutions.specs.repository.afterEachAssertRepositoryClean
import com.medilabosolutions.specs.repository.repository
import com.medilabosolutions.specs.repository.testRepositoryWithLogs
import com.medilabosolutions.utils.LocaleSelfie
import com.medilabosolutions.utils.Tags
import com.medilabosolutions.utils.nameTestWithParents
import io.kotest.common.ExperimentalKotest
import io.kotest.core.spec.style.FunSpec
import io.kotest.property.Arb
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

private object UserRepositorySelfie : LocaleSelfie {
    override suspend fun selfie(
        selfie: StringSelfie,
        name: String,
    ) = selfie.toMatchDisk(name).let {}
}

@OptIn(ExperimentalKotest::class, ExperimentalUuidApi::class)
class UserRepositoryTest :
    FunSpec({
        val repository = UserRepository(MapDatabase())
        val selfie = UserRepositorySelfie
        val fixture = { User.FIXTURE_JOHN_DOE }

        afterEach { afterEachAssertRepositoryClean(repository) }

        include(repository(repository, arb = Arb.user(), fixture, selfie))

        context("TryCreate") {
            context("Success").config(tags = setOf(Tags.Success)) {
                test("Sanitize low permission creating high permission") {
                    testRepositoryWithLogs(User.FIXTURE_JOHN_DOE, selfie) {
                        repository
                            .tryCreate(
                                User.FIXTURE_JOHN_DOE,
                                User.FIXTURE_JOHN_DOE.copy(role = Role.Admin),
                            ).apply {
                                repository.tryDelete(UserAdmin.ADMIN, User.FIXTURE_JOHN_DOE.id)
                            }.unwrap()
                    }
                }
            }
        }

        context("TryReadCurrent") {
            context("Error").config(tags = setOf(Tags.Error)) {
                context("'${EErrorCrud.DoesNotExist::class.simpleName}'") {
                    context(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                        testRepositoryWithLogs(
                            EErrorCrud.DoesNotExist(User.FIXTURE_JOHN_DOE.id),
                            selfie,
                        ) {
                            repository.tryReadCurrentUser(User.FIXTURE_JOHN_DOE).unwrapError()
                        }
                    }
                }
            }
            context("Success").config(tags = setOf(Tags.Success)) {
                context(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                    testRepositoryWithLogs(User.FIXTURE_JOHN_DOE, selfie) {
                        repository
                            .tryCreate(UserAdmin.ADMIN, User.FIXTURE_JOHN_DOE)
                            .flatMap { repository.tryReadCurrentUser(User.FIXTURE_JOHN_DOE) }
                            .apply {
                                repository.tryDelete(UserAdmin.ADMIN, User.FIXTURE_JOHN_DOE.id)
                            }.unwrap()
                    }
                }
            }
        }
        context("TryUpdate") {
            context("Success").config(tags = setOf(Tags.Success)) {
                context("Sanitize low permission updating high permission") {
                    context(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                        val expected = User.FIXTURE_JOHN_DOE.copy(name = "Updated")
                        testRepositoryWithLogs(expected, selfie) {
                            repository
                                .tryCreate(UserAdmin.ADMIN, User.FIXTURE_JOHN_DOE)
                                .flatMap {
                                    repository.tryUpdate(
                                        User.FIXTURE_JOHN_DOE,
                                        expected
                                            .copy(id = Uuid.NIL, role = Role.Admin)
                                            .toNullable()
                                            .copy(lastUpdatedTimestamp = it.timestamp),
                                    )
                                }.flatMap { repository.tryReadCurrentUser(User.FIXTURE_JOHN_DOE) }
                                .apply {
                                    repository.tryDelete(UserAdmin.ADMIN, User.FIXTURE_JOHN_DOE.id)
                                }.unwrap()
                        }
                    }
                }
            }
        }
        context("TryDelete") {
            context("Error").config(tags = setOf(Tags.Error)) {
                context("'${EErrorSecurity.Authorisation::class.simpleName}'") {
                    context(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                        testRepositoryWithLogs(
                            EErrorSecurity.Authorisation(
                                Role.Organizer,
                                User.FIXTURE_JOHN_DOE.role,
                            ),
                            selfie,
                        ) {
                            repository
                                .tryDelete(User.FIXTURE_JOHN_DOE, User.FIXTURE_JANE_DOE.id)
                                .unwrapError()
                        }
                    }
                }
            }
            context("Success").config(tags = setOf(Tags.Success)) {
                context("Sanitize low permission but current user") {
                    context(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                        testRepositoryWithLogs(User.FIXTURE_JOHN_DOE, selfie) {
                            repository
                                .tryCreate(UserAdmin.ADMIN, User.FIXTURE_JOHN_DOE)
                                .flatMap {
                                    repository.tryDelete(
                                        User.FIXTURE_JOHN_DOE,
                                        User.FIXTURE_JOHN_DOE.id,
                                    )
                                }.unwrap()
                        }
                    }
                }
            }
        }
    })
