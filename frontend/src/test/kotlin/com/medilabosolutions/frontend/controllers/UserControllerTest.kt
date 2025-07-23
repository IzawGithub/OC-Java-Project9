package com.medilabosolutions.frontend.controllers

import com.diffplug.selfie.coroutines.expectSelfie
import com.github.michaelbull.result.Err
import com.github.michaelbull.result.Ok
import com.medilabosolutions.Frontend
import com.medilabosolutions.errors.EError
import com.medilabosolutions.errors.EErrorCrud
import com.medilabosolutions.models.Consultation
import com.medilabosolutions.models.FIXTURE_JANE_DOE
import com.medilabosolutions.models.FIXTURE_JOHN_DOE
import com.medilabosolutions.models.User
import com.medilabosolutions.models.UserAdmin
import com.medilabosolutions.services.JwtEncoderService
import com.medilabosolutions.services.clients.ConsultationClientService
import com.medilabosolutions.services.clients.UserClientService
import com.medilabosolutions.utils.Tags
import com.medilabosolutions.utils.nameTestWithParents
import com.ninjasquad.springmockk.MockkBean
import io.kotest.common.ExperimentalKotest
import io.kotest.core.spec.style.FunSpec
import io.kotest.extensions.spring.SpringExtension
import io.mockk.coEvery
import kotlinx.serialization.json.Json
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.security.oauth2.jwt.ReactiveJwtDecoder
import kotlin.uuid.ExperimentalUuidApi

@OptIn(ExperimentalKotest::class, ExperimentalUuidApi::class)
@SpringBootTest(
    properties = ["${Frontend.CONDITIONAL}=enabled"],
    webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT,
)
class UserControllerTest(
    jwtDecoder: ReactiveJwtDecoder,
    jwtEncoder: JwtEncoderService,
    @MockkBean private var mockConsultationClientService: ConsultationClientService,
    @MockkBean private var mockUserClientService: UserClientService,
) : FunSpec() {
    override fun extensions() = listOf(SpringExtension)

    init {
        val userController =
            UserController(mockConsultationClientService, mockUserClientService, jwtDecoder)
        val adminStringJwt = jwtEncoder.createToken(UserAdmin.ADMIN).token.tokenValue

        val authUserDoesNotExist: suspend (String?, suspend (String, String?) -> String) -> Unit =
            { maybeError, userControllerFun ->
                coEvery { mockConsultationClientService.tryReadAllFromCurrentUser(any()) } returns
                    Err(EErrorCrud.DoesNotExist(User.FIXTURE_JOHN_DOE.id))
                coEvery { mockUserClientService.tryReadAll(any()) } returns
                    Ok(listOf(User.FIXTURE_JOHN_DOE, User.FIXTURE_JANE_DOE))
                coEvery { mockUserClientService.tryReadCurrentUser(any()) } returns
                    Err(EErrorCrud.DoesNotExist(User.FIXTURE_JOHN_DOE.id))

                val actual = userControllerFun(adminStringJwt, maybeError)
                expectSelfie(actual).toMatchDisk()
            }
        val authUserExist: suspend (String?, suspend (String, String?) -> String) -> Unit =
            { maybeError, userControllerFun ->
                coEvery { mockConsultationClientService.tryReadAllFromCurrentUser(any()) } returns
                    Ok(listOf(Consultation.FIXTURE_JOHN_DOE, Consultation.FIXTURE_JOHN_DOE))
                coEvery { mockUserClientService.tryReadAll(any()) } returns
                    Ok(listOf(User.FIXTURE_JOHN_DOE, User.FIXTURE_JANE_DOE))
                coEvery { mockUserClientService.tryReadCurrentUser(any()) } returns
                    Ok(User.FIXTURE_JOHN_DOE)

                val actual = userControllerFun(adminStringJwt, maybeError)
                expectSelfie(actual).toMatchDisk()
            }

        context("Index").config(tags = setOf(Tags.Success)) {
            context("Auth user does not exist") {
                test(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                    authUserDoesNotExist(null) { stringJwt, _ -> userController.index(stringJwt) }
                }
            }
            context("Auth user exist") {
                test(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                    authUserExist(null) { stringJwt, _ -> userController.index(stringJwt) }
                }
            }
        }
        context("User create").config(tags = setOf(Tags.Success)) {
            context("Auth user does not exist") {
                test(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                    authUserDoesNotExist(null) { stringJwt, maybeError ->
                        userController.createUser(adminStringJwt, maybeError)
                    }
                }
            }
            context("Auth user exist") {
                test(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                    authUserExist(null) { stringJwt, maybeError ->
                        userController.createUser(adminStringJwt, maybeError)
                    }
                }
            }
            context("Auth user exist with error") {
                test(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                    authUserExist(
                        Json.encodeToString(
                            EErrorCrud.AlreadyExist(User.FIXTURE_JOHN_DOE.id) as EError,
                        ),
                    ) { stringJwt, maybeError ->
                        userController.createUser(adminStringJwt, maybeError)
                    }
                }
            }
        }

        context("User edit").config(tags = setOf(Tags.Success)) {
            context("Auth user does not exist") {
                test(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                    authUserDoesNotExist(null) { stringJwt, maybeError ->
                        userController.editUser(adminStringJwt, maybeError)
                    }
                }
            }
            context("Auth user exist") {
                test(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                    authUserExist(null) { stringJwt, maybeError ->
                        userController.editUser(adminStringJwt, maybeError)
                    }
                }
            }
            context("Auth user exist with error") {
                test(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                    authUserExist(
                        Json.encodeToString(
                            EErrorCrud.AlreadyExist(User.FIXTURE_JOHN_DOE.id) as EError,
                        ),
                    ) { stringJwt, maybeError ->
                        userController.editUser(adminStringJwt, maybeError)
                    }
                }
            }
        }
        context("User delete").config(tags = setOf(Tags.Success)) {
            context("Auth user does not exist") {
                test(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                    authUserDoesNotExist(null) { stringJwt, maybeError ->
                        userController.deleteUser(adminStringJwt, maybeError)
                    }
                }
            }
            context("Auth user exist") {
                test(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                    authUserExist(null) { stringJwt, maybeError ->
                        userController.deleteUser(adminStringJwt, maybeError)
                    }
                }
            }
            context("Auth user exist with error") {
                test(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                    authUserExist(
                        Json.encodeToString(
                            EErrorCrud.AlreadyExist(User.FIXTURE_JOHN_DOE.id) as EError,
                        ),
                    ) { stringJwt, maybeError ->
                        userController.deleteUser(adminStringJwt, maybeError)
                    }
                }
            }
        }
    }
}
