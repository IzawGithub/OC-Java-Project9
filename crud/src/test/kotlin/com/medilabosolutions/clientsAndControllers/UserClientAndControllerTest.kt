package com.medilabosolutions.clientsAndControllers

import com.diffplug.selfie.StringSelfie
import com.github.michaelbull.result.flatMap
import com.github.michaelbull.result.unwrap
import com.github.michaelbull.result.unwrapError
import com.medilabosolutions.controllers.UserController
import com.medilabosolutions.errors.EErrorCrud
import com.medilabosolutions.errors.EErrorSecurity
import com.medilabosolutions.models.FIXTURE_JANE_DOE
import com.medilabosolutions.models.FIXTURE_JOHN_DOE
import com.medilabosolutions.models.Role
import com.medilabosolutions.models.User
import com.medilabosolutions.models.UserAdmin
import com.medilabosolutions.services.JwtEncoderService
import com.medilabosolutions.services.clients.UserClientProperties
import com.medilabosolutions.services.clients.UserClientService
import com.medilabosolutions.specs.repository.testRepositoryWithLogs
import com.medilabosolutions.utils.LocaleSelfie
import com.medilabosolutions.utils.Tags
import com.medilabosolutions.utils.nameTestWithParents
import io.kotest.common.ExperimentalKotest
import io.kotest.core.spec.style.FunSpec
import io.kotest.extensions.spring.SpringExtension
import io.kotest.matchers.equals.shouldBeEqual
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.boot.web.server.test.LocalServerPort
import org.springframework.boot.webclient.autoconfigure.WebClientSsl
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

private class UserClientAndControllerSelfie : LocaleSelfie {
    override suspend fun selfie(
        selfie: StringSelfie,
        name: String,
    ) = selfie.toMatchDisk(name).let {}
}

@OptIn(ExperimentalUuidApi::class, ExperimentalKotest::class)
@SpringBootTest(
    properties = ["${UserController.CONDITIONAL}=enabled"],
    webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT,
)
internal class UserClientAndControllerTest(
    @LocalServerPort port: Int,
    jwtEncoder: JwtEncoderService,
    ssl: WebClientSsl,
) : FunSpec() {
    override fun extensions() = listOf(SpringExtension)

    // Creating a test factory for client and controller is pretty hard because
    // `User` are special, given that they act as auth.
    // Any abstraction that work for other models wouldn't work for `User`
    //
    // Would still be worth to make one if there was more than 2 models but ehhh,
    // duplication is better than a bad abstraction ¯\_(ツ)_/¯

    init {
        val client = UserClientService(UserClientProperties("localhost", port), ssl)
        val selfie = UserClientAndControllerSelfie()

        val admin = ModelWithJwt(UserAdmin.ADMIN, jwtEncoder.createToken(UserAdmin.ADMIN))
        val johnDoe =
            ModelWithJwt(User.FIXTURE_JOHN_DOE, jwtEncoder.createToken(User.FIXTURE_JOHN_DOE))

        afterEach {
            client
                .tryReadAll(admin.jwt)
                .unwrap()
                .size
                .shouldBeEqual(1)
        }

        context("Create") {
            context("Error").config(tags = setOf(Tags.Error)) {
                context("'${EErrorCrud.AlreadyExist::class.simpleName}'") {
                    test(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                        testRepositoryWithLogs(EErrorCrud.AlreadyExist(johnDoe.model.id), selfie) {
                            client
                                .tryCreate(admin.jwt, johnDoe.model)
                                .flatMap { client.tryCreate(admin.jwt, it) }
                                .also { client.tryDelete(admin.jwt, johnDoe.model.id) }
                                .unwrapError()
                        }
                    }
                }
            }
            context("Success").config(tags = setOf(Tags.Success)) {
                context("Sanitize low permission creating high permission") {
                    test(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                        testRepositoryWithLogs(johnDoe.model, selfie) {
                            client
                                .tryCreate(null, johnDoe.model.copy(role = Role.Admin))
                                .also { client.tryDelete(admin.jwt, johnDoe.model.id) }
                                .unwrap()
                        }
                    }
                }
                test(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                    testRepositoryWithLogs(johnDoe.model, selfie) {
                        client
                            .tryCreate(admin.jwt, johnDoe.model)
                            .also { client.tryDelete(admin.jwt, johnDoe.model.id) }
                            .unwrap()
                    }
                }
            }
        }
        context("Read") {
            context("TryRead") {
                context("Error").config(tags = setOf(Tags.Error)) {
                    context("'${EErrorCrud.DoesNotExist::class.simpleName}' JWT") {
                        test(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                            testRepositoryWithLogs(
                                EErrorCrud.DoesNotExist(johnDoe.model.id),
                                selfie,
                            ) {
                                client.tryRead(johnDoe.jwt, johnDoe.model.id).unwrapError()
                            }
                        }
                    }
                    context("'${EErrorCrud.DoesNotExist::class.simpleName}' Id") {
                        test(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                            testRepositoryWithLogs(
                                EErrorCrud.DoesNotExist(johnDoe.model.id),
                                selfie,
                            ) {
                                client.tryRead(admin.jwt, johnDoe.model.id).unwrapError()
                            }
                        }
                    }
                    context("'${EErrorSecurity.Authorisation::class.simpleName}'") {
                        test(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                            testRepositoryWithLogs(
                                EErrorSecurity.Authorisation(Role.Organizer, johnDoe.model.role),
                                selfie,
                            ) {
                                client
                                    .tryCreate(admin.jwt, johnDoe.model)
                                    .flatMap { client.tryRead(johnDoe.jwt, johnDoe.model.id) }
                                    .also { client.tryDelete(admin.jwt, johnDoe.model.id) }
                                    .unwrapError()
                            }
                        }
                    }
                }
                context("Success").config(tags = setOf(Tags.Success)) {
                    test(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                        testRepositoryWithLogs(johnDoe.model, selfie) {
                            client
                                .tryCreate(admin.jwt, johnDoe.model)
                                .flatMap { client.tryRead(admin.jwt, johnDoe.model.id) }
                                .also { client.tryDelete(admin.jwt, johnDoe.model.id) }
                                .unwrap()
                        }
                    }
                }
            }
            context("TryReadCurrentUser") {
                context("Error").config(tags = setOf(Tags.Error)) {
                    context("'${EErrorCrud.DoesNotExist::class.simpleName}' JWT") {
                        test(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                            testRepositoryWithLogs(
                                EErrorCrud.DoesNotExist(johnDoe.model.id),
                                selfie,
                            ) {
                                client.tryReadCurrentUser(johnDoe.jwt).unwrapError()
                            }
                        }
                    }
                }
                context("Success").config(tags = setOf(Tags.Success)) {
                    test(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                        testRepositoryWithLogs(johnDoe.model, selfie) {
                            client
                                .tryCreate(admin.jwt, johnDoe.model)
                                .flatMap { client.tryReadCurrentUser(johnDoe.jwt) }
                                .also { client.tryDelete(admin.jwt, johnDoe.model.id) }
                                .unwrap()
                        }
                    }
                }
            }
        }
        context("Update") {
            context("Error").config(tags = setOf(Tags.Error)) {
                context("'${EErrorCrud.DoesNotExist::class.simpleName}' JWT") {
                    test(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                        testRepositoryWithLogs(EErrorCrud.DoesNotExist(johnDoe.model.id), selfie) {
                            client.tryUpdate(johnDoe.jwt, johnDoe.model.toNullable()).unwrapError()
                        }
                    }
                }
            }
            context("Success").config(tags = setOf(Tags.Success)) {
                context("Sanitize low permission updating high permision") {
                    test(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                        val expected = johnDoe.model.copy(surname = "Updated")
                        testRepositoryWithLogs(expected, selfie) {
                            client
                                .tryCreate(admin.jwt, johnDoe.model)
                                .flatMap {
                                    client.tryUpdate(
                                        johnDoe.jwt,
                                        expected
                                            .copy(id = Uuid.NIL, role = Role.Admin)
                                            .toNullable()
                                            .copy(lastUpdatedTimestamp = it.timestamp),
                                    )
                                }.also { client.tryDelete(admin.jwt, johnDoe.model.id) }
                                .unwrap()
                        }
                    }
                }
            }
        }
        context("Delete") {
            context("Error").config(tags = setOf(Tags.Error)) {
                context("'${EErrorCrud.DoesNotExist::class.simpleName}' JWT") {
                    test(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                        testRepositoryWithLogs(EErrorCrud.DoesNotExist(johnDoe.model.id), selfie) {
                            client.tryDelete(johnDoe.jwt, johnDoe.model.id).unwrapError()
                        }
                    }
                }
                context("'${EErrorCrud.DoesNotExist::class.simpleName}'") {
                    test(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                        testRepositoryWithLogs(EErrorCrud.DoesNotExist(johnDoe.model.id), selfie) {
                            client.tryDelete(admin.jwt, johnDoe.model.id).unwrapError()
                        }
                    }
                }
                context("'${EErrorSecurity.Authorisation::class.simpleName}'") {
                    test(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                        testRepositoryWithLogs(
                            EErrorSecurity.Authorisation(Role.Organizer, johnDoe.model.role),
                            selfie,
                        ) {
                            client
                                .tryCreate(admin.jwt, johnDoe.model)
                                .flatMap { client.tryDelete(johnDoe.jwt, User.FIXTURE_JANE_DOE.id) }
                                .also { client.tryDelete(admin.jwt, johnDoe.model.id) }
                                .unwrapError()
                        }
                    }
                }
            }
            context("Success").config(tags = setOf(Tags.Success)) {
                context("Sanitize low permission but current user") {
                    test(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                        testRepositoryWithLogs(johnDoe.model, selfie) {
                            client
                                .tryCreate(admin.jwt, johnDoe.model)
                                .flatMap { client.tryDelete(johnDoe.jwt, johnDoe.model.id) }
                                .unwrap()
                        }
                    }
                }
            }
        }
    }
}
