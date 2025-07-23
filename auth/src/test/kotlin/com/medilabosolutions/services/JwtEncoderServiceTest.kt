package com.medilabosolutions.services

import com.diffplug.selfie.coroutines.expectSelfie
import com.medilabosolutions.Auth
import com.medilabosolutions.models.FIXTURE_JOHN_DOE
import com.medilabosolutions.models.User
import com.medilabosolutions.utils.Base64String
import com.medilabosolutions.utils.Tags
import com.medilabosolutions.utils.nameTestWithParents
import io.kotest.common.ExperimentalKotest
import io.kotest.core.spec.style.FunSpec
import io.kotest.extensions.spring.SpringExtension
import io.mockk.every
import io.mockk.mockk
import kotlinx.datetime.Clock
import kotlinx.datetime.Instant
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonElement
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.security.oauth2.jwt.JwtEncoder
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken

private fun JwtAuthenticationToken.intoJsonElement(json: Json): JsonElement =
    this.token.tokenValue
        .toString()
        .split('.')
        .dropLast(1)
        .map { Base64String(it, true).decodedString }
        .let {
            """
            {
                "header": ${it.first()},
                "payload": ${it.last()}
            }
            """.trimIndent()
        }.let { json.parseToJsonElement(it) }

@OptIn(ExperimentalKotest::class)
@SpringBootTest(properties = ["${Auth.CONDITIONAL}=enabled"])
internal class JwtEncoderServiceTest(
    encoder: JwtEncoder,
) : FunSpec() {
    override fun extensions() = listOf(SpringExtension)

    companion object {
        val JSON = Json { prettyPrint = true }
    }

    init {
        context("Success").config(tags = setOf(Tags.Success)) {
            test(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                val mockClock = mockk<Clock>()
                val encoder = JwtEncoderService(encoder, mockClock)

                every { mockClock.now() } returns Instant.fromEpochMilliseconds(0)
                val actual = encoder.createToken(User.FIXTURE_JOHN_DOE).intoJsonElement(JSON)

                expectSelfie(JSON.encodeToString(actual)).toMatchDisk()
            }
        }
    }
}
