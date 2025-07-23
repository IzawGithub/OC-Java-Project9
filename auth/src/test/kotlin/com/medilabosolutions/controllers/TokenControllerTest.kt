package com.medilabosolutions.controllers

import com.medilabosolutions.Auth
import com.medilabosolutions.models.FIXTURE_JOHN_DOE
import com.medilabosolutions.models.FIXTURE_PASSWORD_JOHN_DOE
import com.medilabosolutions.models.User
import com.medilabosolutions.services.clients.TokenClientProperties
import com.medilabosolutions.services.clients.TokenClientService
import com.medilabosolutions.utils.BasicAuth
import com.medilabosolutions.utils.Tags
import com.ninjasquad.springmockk.MockkBean
import io.kotest.common.ExperimentalKotest
import io.kotest.core.spec.style.FunSpec
import io.kotest.extensions.spring.SpringExtension
import io.kotest.matchers.equals.shouldBeEqual
import io.kotest.matchers.nulls.shouldBeNull
import io.mockk.coEvery
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.boot.web.server.test.LocalServerPort
import org.springframework.boot.webclient.autoconfigure.WebClientSsl
import org.springframework.security.oauth2.jwt.ReactiveJwtDecoder
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@OptIn(ExperimentalKotest::class, ExperimentalUuidApi::class)
@SpringBootTest(
    properties = ["${Auth.CONDITIONAL}=enabled"],
    webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT,
)
internal class TokenControllerTest(
    @LocalServerPort port: Int,
    ssl: WebClientSsl,
    jwtDecoder: ReactiveJwtDecoder,
    @MockkBean private var mockAuthClient: TokenController.UserAuthClient,
) : FunSpec() {
    override fun extensions() = listOf(SpringExtension)

    init {
        val basicAuth = BasicAuth(User.FIXTURE_JOHN_DOE.id, User.FIXTURE_PASSWORD_JOHN_DOE)
        val tokenClient =
            TokenClientService(TokenClientProperties("localhost", port), ssl, jwtDecoder)

        context("Error").config(tags = setOf(Tags.Error)) {
            test("Auth fail user does not exist") {
                coEvery { mockAuthClient.maybeGetUser(any(), any()) } returns null
                tokenClient.maybeGetJwt(basicAuth).shouldBeNull()
            }
        }
        context("Success").config(tags = setOf(Tags.Success)) {
            test("Jwt") {
                coEvery { mockAuthClient.maybeGetUser(any(), any()) } returns User.FIXTURE_JOHN_DOE

                val expected = User.FIXTURE_JOHN_DOE.id
                val actual = tokenClient.maybeGetJwt(basicAuth)!!.let { Uuid.parse(it.name) }

                expected.shouldBeEqual(actual)
            }
        }
    }
}
