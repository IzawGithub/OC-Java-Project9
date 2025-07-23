package com.medilabosolutions.specs.repository

import com.diffplug.selfie.coroutines.expectSelfie
import com.github.michaelbull.result.Result
import com.github.michaelbull.result.flatMap
import com.github.michaelbull.result.getOrThrow
import com.github.michaelbull.result.onSuccess
import com.github.michaelbull.result.unwrap
import com.github.michaelbull.result.unwrapError
import com.medilabosolutions.databases.IDatabase
import com.medilabosolutions.errors.EError
import com.medilabosolutions.errors.EErrorCrud
import com.medilabosolutions.errors.EErrorSecurity
import com.medilabosolutions.models.IModel
import com.medilabosolutions.models.IModelNullable
import com.medilabosolutions.models.Role
import com.medilabosolutions.models.User
import com.medilabosolutions.models.UserAdmin
import com.medilabosolutions.repositories.Repository
import com.medilabosolutions.utils.FIXTURE
import com.medilabosolutions.utils.FIXTURE_PATIENT
import com.medilabosolutions.utils.LocaleSelfie
import com.medilabosolutions.utils.Logs
import com.medilabosolutions.utils.Tags
import com.medilabosolutions.utils.nameTestWithParents
import io.kotest.common.ExperimentalKotest
import io.kotest.core.spec.style.funSpec
import io.kotest.matchers.booleans.shouldBeTrue
import io.kotest.matchers.equals.shouldBeEqual
import io.kotest.property.Arb
import io.kotest.property.RandomSource
import kotlin.uuid.ExperimentalUuidApi

suspend inline fun <
    reified T,
    reified Model : IModel<Model, ModelNullable>,
    reified ModelNullable : IModelNullable<ModelNullable, Model>,
    reified ImplDb : IDatabase<T, Model, ModelNullable>,
    reified ImplRepository : Repository<Model, ModelNullable, T, ImplDb>,
> afterEachAssertRepositoryClean(
    repository: ImplRepository,
) = repository
    .tryReadAll(UserAdmin.ADMIN)
    .unwrap()
    .isEmpty()
    .shouldBeTrue()

suspend fun <T : Any> testRepositoryWithLogs(
    expected: T,
    selfie: LocaleSelfie,
    actual: suspend () -> T,
) {
    val logs = Logs(Repository::class)
    val actual = actual()
    expected.shouldBeEqual(actual)
    expectSelfie(logs.toString()).let { selfie.selfie(it) }
}

@OptIn(ExperimentalUuidApi::class, ExperimentalKotest::class)
inline fun <
    reified T,
    reified Model : IModel<Model, ModelNullable>,
    reified ModelNullable : IModelNullable<ModelNullable, Model>,
    reified ImplDb : IDatabase<T, Model, ModelNullable>,
    reified ImplRepository : Repository<Model, ModelNullable, T, ImplDb>,
> repository(
    repository: ImplRepository,
    arb: Arb<Model>,
    crossinline fixture: () -> Model,
    selfie: LocaleSelfie,
) = funSpec {
    val seededRng = { RandomSource.seeded(Int.FIXTURE.toLong()) }
    val admin = UserAdmin.ADMIN.copy()

    afterEach { afterEachAssertRepositoryClean(repository) }

    // Those are lambdas because there's a runtime crash if a function is used
    // With a `ClassCastException` because... idk, reasons ¯\_(ツ)_/¯
    val tryErrorDoesNotExist: suspend (suspend (User, Model) -> Result<Model, EError>) -> Unit =
        { repositoryFun ->
            val fixture = fixture()
            testRepositoryWithLogs(EErrorCrud.DoesNotExist(fixture.id), selfie) {
                repositoryFun(admin, fixture).unwrapError()
            }
        }

    val tryErrorSecurityAuthorisation:
        suspend (User, Role, suspend (User, Model) -> Result<*, EError>) -> Unit =
        { authUser, role, repositoryFun ->
            testRepositoryWithLogs(EErrorSecurity.Authorisation(role, authUser.role), selfie) {
                repositoryFun(authUser, fixture()).unwrapError()
            }
        }

    val trySuccess: suspend (Model?, suspend (User, Model) -> Result<Model, EError>) -> Unit =
        { expected, repositoryFun ->
            val expected = expected ?: fixture()
            testRepositoryWithLogs(expected, selfie) {
                repositoryFun(admin, expected)
                    .apply { repository.tryDelete(admin, expected.id) }
                    .getOrThrow()
            }
        }

    context("Create") {
        context("Error").config(tags = setOf(Tags.Error)) {
            context("'${EErrorCrud.AlreadyExist::class.simpleName}'") {
                test(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                    val fixture = fixture()
                    testRepositoryWithLogs(EErrorCrud.AlreadyExist(fixture.id), selfie) {
                        repository
                            .tryCreate(admin, fixture)
                            .flatMap { repository.tryCreate(admin, fixture) }
                            .apply { repository.tryDelete(admin, fixture.id) }
                            .unwrapError()
                    }
                }
            }
        }
        context("Success").config(tags = setOf(Tags.Success)) {
            test(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                trySuccess(null) { authUser, item -> repository.tryCreate(authUser, item) }
            }
        }
    }
    context("Read") {
        context("TryRead") {
            context("Error").config(tags = setOf(Tags.Error)) {
                context("'${EErrorCrud.DoesNotExist::class.simpleName}'") {
                    test(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                        tryErrorDoesNotExist { authUser, item ->
                            repository.tryRead(authUser, item.id)
                        }
                    }
                }
            }
            context("Success").config(tags = setOf(Tags.Success)) {
                test(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                    trySuccess(null) { authUser, item ->
                        repository.tryCreate(authUser, item).flatMap {
                            repository.tryRead(authUser, it.id)
                        }
                    }
                }
            }
        }
        context("TryReadAll") {
            context("Error").config(tags = setOf(Tags.Error)) {
                context("'${EErrorSecurity.Authorisation::class.simpleName}'") {
                    test(nameTestWithParents(this.testCase)) {
                        tryErrorSecurityAuthorisation(User.FIXTURE_PATIENT, Role.Organizer) {
                            authUser,
                            _,
                            ->
                            repository.tryReadAll(authUser)
                        }
                    }
                }
            }
            context("Success").config(tags = setOf(Tags.Success)) {
                test(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                    val expected = 10
                    testRepositoryWithLogs(expected, selfie) {
                        for (item in arb.samples(seededRng()).take(expected)) {
                            repository.tryCreate(admin, item.value)
                        }

                        repository
                            .tryReadAll(admin)
                            .onSuccess { it.forEach { repository.tryDelete(admin, it.id) } }
                            .unwrap()
                            .size
                    }
                }
            }
        }
    }
    context("Update") {
        context("Error").config(tags = setOf(Tags.Error)) {
            context("'${EErrorCrud.DoesNotExist::class.simpleName}'") {
                test(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                    tryErrorDoesNotExist { authUser, item ->
                        repository.tryUpdate(authUser, item.toNullable())
                    }
                }
            }
        }
        context("Success").config(tags = setOf(Tags.Success)) {
            test(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                val rng = seededRng()
                val old = arb.sample(rng).value
                val update = arb.sample(rng).value.toNullable()
                update.lastUpdatedTimestamp = old.timestamp
                update.id = old.id
                val expected = old.copyFromUpdatable(update)

                testRepositoryWithLogs(expected, selfie) {
                    repository
                        .tryCreate(admin, old)
                        .flatMap { repository.tryUpdate(admin, update) }
                        .apply { repository.tryDelete(admin, expected.id) }
                        .getOrThrow()
                }
            }
        }
    }
    context("Delete") {
        context("Error").config(tags = setOf(Tags.Error)) {
            context("'${EErrorCrud.DoesNotExist::class.simpleName}'") {
                test(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                    tryErrorDoesNotExist { authUser, item ->
                        repository.tryDelete(authUser, item.id)
                    }
                }
            }
        }
        context("Success").config(tags = setOf(Tags.Success)) {
            test(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                trySuccess(null) { authUser, item ->
                    repository.tryCreate(authUser, item).flatMap {
                        repository.tryDelete(authUser, it.id)
                    }
                }
            }
        }
    }
}
