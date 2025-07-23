package com.medilabosolutions.clientsAndControllers

import com.diffplug.selfie.StringSelfie
import com.github.michaelbull.result.Err
import com.github.michaelbull.result.Ok
import com.github.michaelbull.result.flatMap
import com.github.michaelbull.result.unwrap
import com.github.michaelbull.result.unwrapError
import com.medilabosolutions.controllers.ConsultationController
import com.medilabosolutions.errors.EErrorCrud
import com.medilabosolutions.errors.EErrorSecurity
import com.medilabosolutions.models.Consultation
import com.medilabosolutions.models.FIXTURE_JOHN_DOE
import com.medilabosolutions.models.Role
import com.medilabosolutions.models.User
import com.medilabosolutions.models.UserAdmin
import com.medilabosolutions.services.JwtEncoderService
import com.medilabosolutions.services.clients.ConsultationClientProperties
import com.medilabosolutions.services.clients.ConsultationClientService
import com.medilabosolutions.services.clients.UserClientService
import com.medilabosolutions.specs.repository.testRepositoryWithLogs
import com.medilabosolutions.utils.LocaleSelfie
import com.medilabosolutions.utils.Tags
import com.medilabosolutions.utils.nameTestWithParents
import com.ninjasquad.springmockk.MockkBean
import io.kotest.common.ExperimentalKotest
import io.kotest.core.spec.style.FunSpec
import io.kotest.extensions.spring.SpringExtension
import io.kotest.matchers.equals.shouldBeEqual
import io.kotest.matchers.ints.shouldBeZero
import io.mockk.coEvery
import kotlinx.datetime.Instant
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.boot.web.server.test.LocalServerPort
import org.springframework.boot.webclient.autoconfigure.WebClientSsl
import kotlin.uuid.ExperimentalUuidApi

private class ConsultationClientAndControllerSelfie : LocaleSelfie {
    override suspend fun selfie(
        selfie: StringSelfie,
        name: String,
    ) = selfie.toMatchDisk(name).let {}
}

@OptIn(ExperimentalUuidApi::class, ExperimentalKotest::class)
@SpringBootTest(
    properties = ["${ConsultationController.CONDITIONAL}=enabled"],
    webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT,
)
internal class ConsultationClientAndControllerTest(
    @LocalServerPort port: Int,
    jwtEncoder: JwtEncoderService,
    ssl: WebClientSsl,
    @MockkBean private var userClient: UserClientService,
) : FunSpec() {
    override fun extensions() = listOf(SpringExtension)

    init {
        val client = ConsultationClientService(ConsultationClientProperties("localhost", port), ssl)
        val selfie = ConsultationClientAndControllerSelfie()

        val admin = ModelWithJwt(UserAdmin.ADMIN, jwtEncoder.createToken(UserAdmin.ADMIN))
        val johnDoe =
            ModelWithJwt(
                Consultation.FIXTURE_JOHN_DOE,
                jwtEncoder.createToken(User.FIXTURE_JOHN_DOE),
            )

        afterEach {
            coEvery { userClient.tryReadCurrentUser(any()) } returns Ok(admin.model)

            client
                .tryReadAll(admin.jwt)
                .unwrap()
                .size
                .shouldBeZero()
        }
        context("Create") {
            context("Error").config(tags = setOf(Tags.Error)) {
                context("'${EErrorCrud.DoesNotExist::class.simpleName}' JWT") {
                    test(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                        val expected = EErrorCrud.DoesNotExist(johnDoe.model.id)
                        testRepositoryWithLogs(expected, selfie) {
                            coEvery { userClient.tryReadCurrentUser(any()) } returns Err(expected)
                            client
                                .tryCreate(admin.jwt, johnDoe.model)
                                .flatMap { client.tryCreate(admin.jwt, it) }
                                .also { client.tryDelete(admin.jwt, johnDoe.model.id) }
                                .unwrapError()
                        }
                    }
                }
                context("'${EErrorCrud.AlreadyExist::class.simpleName}'") {
                    test(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                        testRepositoryWithLogs(EErrorCrud.AlreadyExist(johnDoe.model.id), selfie) {
                            coEvery { userClient.tryReadCurrentUser(any()) } returns Ok(admin.model)
                            client
                                .tryCreate(admin.jwt, johnDoe.model)
                                .flatMap { client.tryCreate(admin.jwt, it) }
                                .also { client.tryDelete(admin.jwt, johnDoe.model.id) }
                                .unwrapError()
                        }
                    }
                }
                context("'${EErrorSecurity.Authorisation::class.simpleName}'") {
                    test(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                        testRepositoryWithLogs(
                            EErrorSecurity.Authorisation(
                                Role.Practitioner,
                                User.FIXTURE_JOHN_DOE.role,
                            ),
                            selfie,
                        ) {
                            coEvery { userClient.tryReadCurrentUser(any()) } returns
                                Ok(User.FIXTURE_JOHN_DOE)
                            client.tryCreate(johnDoe.jwt, johnDoe.model).unwrapError()
                        }
                    }
                }
            }
            context("Success").config(tags = setOf(Tags.Success)) {
                test(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                    testRepositoryWithLogs(johnDoe.model, selfie) {
                        coEvery { userClient.tryReadCurrentUser(any()) } returns Ok(admin.model)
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
                            val expected = EErrorCrud.DoesNotExist(admin.model.id)
                            testRepositoryWithLogs(expected, selfie) {
                                coEvery { userClient.tryReadCurrentUser(any()) } returns
                                    Err(expected)
                                client.tryRead(admin.jwt, johnDoe.model.id).unwrapError()
                            }
                        }
                    }
                    context("'${EErrorCrud.DoesNotExist::class.simpleName}'") {
                        test(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                            val expected = EErrorCrud.DoesNotExist(johnDoe.model.id)
                            testRepositoryWithLogs(expected, selfie) {
                                coEvery { userClient.tryReadCurrentUser(any()) } returns
                                    Ok(admin.model)
                                client.tryRead(admin.jwt, johnDoe.model.id).unwrapError()
                            }
                        }
                    }
                    context("'${EErrorSecurity.Authorisation::class.simpleName}'") {
                        test(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                            testRepositoryWithLogs(
                                EErrorSecurity.Authorisation(
                                    Role.Organizer,
                                    User.FIXTURE_JOHN_DOE.role,
                                ),
                                selfie,
                            ) {
                                coEvery { userClient.tryReadCurrentUser(any()) } returns
                                    Ok(User.FIXTURE_JOHN_DOE)
                                client.tryRead(johnDoe.jwt, johnDoe.model.id).unwrapError()
                            }
                        }
                    }
                }
                context("Success") {
                    test(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                        testRepositoryWithLogs(johnDoe.model, selfie) {
                            coEvery { userClient.tryReadCurrentUser(any()) } returns Ok(admin.model)
                            client
                                .tryCreate(admin.jwt, johnDoe.model)
                                .flatMap { client.tryRead(admin.jwt, johnDoe.model.id) }
                                .also { client.tryDelete(admin.jwt, johnDoe.model.id) }
                                .unwrap()
                        }
                    }
                }
            }
            context("TryReadAll") {
                context("Error").config(tags = setOf(Tags.Error)) {
                    context("'${EErrorCrud.DoesNotExist::class.simpleName}' JWT") {
                        test(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                            val expected = EErrorCrud.DoesNotExist(admin.model.id)
                            testRepositoryWithLogs(expected, selfie) {
                                coEvery { userClient.tryReadCurrentUser(any()) } returns
                                    Err(expected)
                                client.tryReadAll(admin.jwt).unwrapError()
                            }
                        }
                    }
                    context("'${EErrorSecurity.Authorisation::class.simpleName}'") {
                        test(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                            testRepositoryWithLogs(
                                EErrorSecurity.Authorisation(
                                    Role.Organizer,
                                    User.FIXTURE_JOHN_DOE.role,
                                ),
                                selfie,
                            ) {
                                coEvery { userClient.tryReadCurrentUser(any()) } returns
                                    Ok(User.FIXTURE_JOHN_DOE)
                                client.tryReadAll(johnDoe.jwt).unwrapError()
                            }
                        }
                    }
                }
                context("Success") {
                    test(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                        testRepositoryWithLogs(listOf(johnDoe.model), selfie) {
                            coEvery { userClient.tryReadCurrentUser(any()) } returns Ok(admin.model)
                            client
                                .tryCreate(admin.jwt, johnDoe.model)
                                .flatMap { client.tryReadAll(admin.jwt) }
                                .also { client.tryDelete(admin.jwt, johnDoe.model.id) }
                                .unwrap()
                        }
                    }
                }
            }
            context("TryReadAllFromUser") {
                context("Error").config(tags = setOf(Tags.Error)) {
                    context("'${EErrorCrud.DoesNotExist::class.simpleName}' JWT") {
                        test(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                            val expected = EErrorCrud.DoesNotExist(admin.model.id)
                            testRepositoryWithLogs(expected, selfie) {
                                coEvery { userClient.tryReadCurrentUser(any()) } returns
                                    Err(expected)
                                client.tryReadAllFromUser(admin.jwt, johnDoe.model.id).unwrapError()
                            }
                        }
                    }
                    context("'${EErrorSecurity.Authorisation::class.simpleName}'") {
                        test(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                            testRepositoryWithLogs(
                                EErrorSecurity.Authorisation(
                                    Role.Organizer,
                                    User.FIXTURE_JOHN_DOE.role,
                                ),
                                selfie,
                            ) {
                                coEvery { userClient.tryReadCurrentUser(any()) } returns
                                    Ok(User.FIXTURE_JOHN_DOE)
                                client.tryReadAllFromUser(admin.jwt, johnDoe.model.id).unwrapError()
                            }
                        }
                    }
                }
                context("Success") {
                    test(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                        testRepositoryWithLogs(listOf(johnDoe.model), selfie) {
                            coEvery { userClient.tryReadCurrentUser(any()) } returns Ok(admin.model)
                            client
                                .tryCreate(admin.jwt, johnDoe.model)
                                .flatMap { client.tryReadAllFromUser(admin.jwt, johnDoe.model.id) }
                                .also { client.tryDelete(admin.jwt, johnDoe.model.id) }
                                .unwrap()
                        }
                    }
                }
            }
            context("TryReadAllFromCurrentUser") {
                context("Error").config(tags = setOf(Tags.Error)) {
                    context("'${EErrorCrud.DoesNotExist::class.simpleName}' JWT") {
                        test(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                            val expected = EErrorCrud.DoesNotExist(admin.model.id)
                            testRepositoryWithLogs(expected, selfie) {
                                coEvery { userClient.tryReadCurrentUser(any()) } returns
                                    Err(expected)
                                client.tryReadAllFromCurrentUser(admin.jwt).unwrapError()
                            }
                        }
                    }
                }
                context("Success") {
                    test(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                        testRepositoryWithLogs(listOf(johnDoe.model), selfie) {
                            coEvery { userClient.tryReadCurrentUser(any()) } returns Ok(admin.model)
                            client
                                .tryCreate(admin.jwt, johnDoe.model)
                                .flatMap {
                                    coEvery { userClient.tryReadCurrentUser(any()) } returns
                                        Ok(User.FIXTURE_JOHN_DOE)
                                    client.tryReadAllFromCurrentUser(johnDoe.jwt)
                                }.also {
                                    coEvery { userClient.tryReadCurrentUser(any()) } returns
                                        Ok(admin.model)
                                    client.tryDelete(admin.jwt, johnDoe.model.id)
                                }.unwrap()
                        }
                    }
                }
            }
        }
        context("Update") {
            context("Error").config(tags = setOf(Tags.Error)) {
                context("'${EErrorCrud.DoesNotExist::class.simpleName}' JWT") {
                    test(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                        val expected = EErrorCrud.DoesNotExist(admin.model.id)
                        testRepositoryWithLogs(expected, selfie) {
                            coEvery { userClient.tryReadCurrentUser(any()) } returns Err(expected)
                            client.tryUpdate(admin.jwt, johnDoe.model.toNullable()).unwrapError()
                        }
                    }
                }
                context("'${EErrorCrud.DoesNotExist::class.simpleName}'") {
                    test(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                        val expected = EErrorCrud.DoesNotExist(johnDoe.model.id)
                        testRepositoryWithLogs(expected, selfie) {
                            coEvery { userClient.tryReadCurrentUser(any()) } returns Ok(admin.model)
                            client.tryUpdate(admin.jwt, johnDoe.model.toNullable()).unwrapError()
                        }
                    }
                }
                context("'${EErrorSecurity.Authorisation::class.simpleName}'") {
                    test(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                        testRepositoryWithLogs(
                            EErrorSecurity.Authorisation(
                                Role.Organizer,
                                User.FIXTURE_JOHN_DOE.role,
                            ),
                            selfie,
                        ) {
                            coEvery { userClient.tryReadCurrentUser(any()) } returns
                                Ok(User.FIXTURE_JOHN_DOE)
                            client.tryUpdate(johnDoe.jwt, johnDoe.model.toNullable()).unwrapError()
                        }
                    }
                }
            }
            context("Success").config(tags = setOf(Tags.Success)) {
                test(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                    val expected = Consultation.FIXTURE_JOHN_DOE.copy(notes = listOf("Updated"))
                    testRepositoryWithLogs(expected, selfie) {
                        val updateJohnDoe = expected.toNullable()
                        updateJohnDoe.lastUpdatedTimestamp = Instant.fromEpochMilliseconds(0)

                        coEvery { userClient.tryReadCurrentUser(any()) } returns Ok(admin.model)
                        client
                            .tryCreate(admin.jwt, johnDoe.model)
                            .flatMap { client.tryUpdate(admin.jwt, updateJohnDoe) }
                            .also { client.tryDelete(admin.jwt, johnDoe.model.id) }
                            .unwrap()
                    }
                }
            }
        }
        context("Delete") {
            context("Error").config(tags = setOf(Tags.Error)) {
                context("'${EErrorCrud.DoesNotExist::class.simpleName}' JWT") {
                    test(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                        val expected = EErrorCrud.DoesNotExist(admin.model.id)
                        testRepositoryWithLogs(expected, selfie) {
                            coEvery { userClient.tryReadCurrentUser(any()) } returns Err(expected)
                            client.tryDelete(admin.jwt, johnDoe.model.id).unwrapError()
                        }
                    }
                }
                context("'${EErrorCrud.DoesNotExist::class.simpleName}'") {
                    test(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                        val expected = EErrorCrud.DoesNotExist(johnDoe.model.id)
                        testRepositoryWithLogs(expected, selfie) {
                            coEvery { userClient.tryReadCurrentUser(any()) } returns Ok(admin.model)
                            client.tryDelete(admin.jwt, johnDoe.model.id).unwrapError()
                        }
                    }
                }
                context("'${EErrorSecurity.Authorisation::class.simpleName}'") {
                    test(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                        testRepositoryWithLogs(
                            EErrorSecurity.Authorisation(
                                Role.Organizer,
                                User.FIXTURE_JOHN_DOE.role,
                            ),
                            selfie,
                        ) {
                            coEvery { userClient.tryReadCurrentUser(any()) } returns
                                Ok(User.FIXTURE_JOHN_DOE)
                            client.tryDelete(johnDoe.jwt, johnDoe.model.id).unwrapError()
                        }
                    }
                }
            }
            context("Success").config(tags = setOf(Tags.Success)) {
                test(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                    testRepositoryWithLogs(EErrorCrud.DoesNotExist(johnDoe.model.id), selfie) {
                        coEvery { userClient.tryReadCurrentUser(any()) } returns Ok(admin.model)

                        val expected = johnDoe.model
                        val actual =
                            client
                                .tryCreate(admin.jwt, johnDoe.model)
                                .flatMap { client.tryDelete(admin.jwt, johnDoe.model.id) }
                                .unwrap()

                        expected.shouldBeEqual(actual)
                        client.tryRead(admin.jwt, johnDoe.model.id).unwrapError()
                    }
                }
            }
        }
    }
}
