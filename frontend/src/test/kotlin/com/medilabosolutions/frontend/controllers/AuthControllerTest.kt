package com.medilabosolutions.frontend.controllers

import com.diffplug.selfie.coroutines.expectSelfie
import com.medilabosolutions.Frontend
import com.medilabosolutions.errors.EError
import com.medilabosolutions.errors.EErrorCrud
import com.medilabosolutions.models.FIXTURE_JOHN_DOE
import com.medilabosolutions.models.User
import com.medilabosolutions.services.clients.TokenClientService
import com.medilabosolutions.services.clients.UserClientService
import com.medilabosolutions.utils.Tags
import com.medilabosolutions.utils.nameTestWithParents
import com.ninjasquad.springmockk.MockkBean
import io.kotest.common.ExperimentalKotest
import io.kotest.core.spec.style.FunSpec
import io.kotest.extensions.spring.SpringExtension
import kotlinx.serialization.json.Json
import org.springframework.boot.test.context.SpringBootTest
import kotlin.uuid.ExperimentalUuidApi

@OptIn(ExperimentalKotest::class, ExperimentalUuidApi::class)
@SpringBootTest(
    properties = ["${Frontend.CONDITIONAL}=enabled"],
    webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT,
)
class AuthControllerTest(
    @MockkBean private var mockTokenClientService: TokenClientService,
    @MockkBean private var mockUserClientService: UserClientService,
) : FunSpec() {
    override fun extensions() = listOf(SpringExtension)

    init {
        val authController = AuthController(mockTokenClientService, mockUserClientService)

        context("Index").config(tags = setOf(Tags.Success)) {
            context("Without log-out") {
                test(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                    val actual = authController.index(null)
                    expectSelfie(actual).toMatchDisk()
                }
            }
            context("With log-out") {
                test(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                    val actual = authController.index("")
                    expectSelfie(actual).toMatchDisk()
                }
            }
        }
        context("Login").config(tags = setOf(Tags.Success)) {
            context("Without error") {
                test(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                    val actual = authController.logIn(null)
                    expectSelfie(actual).toMatchDisk()
                }
            }
            context("With error") {
                test(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                    val actual = authController.logIn("")
                    expectSelfie(actual).toMatchDisk()
                }
            }
        }
        context("Log-out").config(tags = setOf(Tags.Success)) {
            test(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                val actual = authController.logOut()
                expectSelfie(actual).toMatchDisk()
            }
        }
        context("Signup").config(tags = setOf(Tags.Success)) {
            context("Without error") {
                test(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                    val actual = authController.signUp(null)
                    expectSelfie(actual).toMatchDisk()
                }
            }
            context("With error") {
                test(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                    val actual =
                        authController.signUp(
                            Json.encodeToString(
                                EErrorCrud.AlreadyExist(User.FIXTURE_JOHN_DOE.id) as EError,
                            ),
                        )
                    expectSelfie(actual).toMatchDisk()
                }
            }
        }
    }
}
