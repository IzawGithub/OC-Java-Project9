package com.medilabosolutions.services

import com.medilabosolutions.Auth
import com.medilabosolutions.utils.FIXTURE
import com.medilabosolutions.utils.Tags
import io.kotest.common.ExperimentalKotest
import io.kotest.core.spec.style.FunSpec
import io.kotest.extensions.spring.SpringExtension
import io.kotest.matchers.equals.shouldBeEqual
import io.kotest.matchers.nulls.shouldBeNull
import io.kotest.matchers.nulls.shouldNotBeNull
import io.mockk.every
import io.mockk.mockk
import kotlinx.datetime.Clock
import kotlinx.datetime.Instant
import kotlinx.datetime.toKotlinInstant
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.security.oauth2.jwt.JwtEncoder
import kotlin.time.Duration.Companion.days
import kotlin.time.Duration.Companion.seconds

@OptIn(ExperimentalKotest::class)
@SpringBootTest(properties = ["${Auth.CONDITIONAL}=enabled"])
class UserAdminServiceTest(
    encoder: JwtEncoder,
) : FunSpec() {
    override fun extensions() = listOf(SpringExtension)

    init {
        context("Success").config(tags = setOf(Tags.Success)) {
            test("Recreate on expiry") {
                val mockClock = mockk<Clock>()
                val encoder = JwtEncoderService(encoder, mockClock)
                val userAdminService = UserAdminService(encoder, mockClock)

                var expected = Instant.fromEpochMilliseconds(0)
                every { mockClock.now() } returns expected

                userAdminService.cacheJwt.shouldBeNull()
                var actual = userAdminService.jwtAdmin
                userAdminService.cacheJwt.shouldNotBeNull()
                var issuedAt = actual.token.issuedAt!!.toKotlinInstant()
                issuedAt.shouldBeEqual(expected)

                // Not expired yet
                every { mockClock.now() } returns issuedAt + 1.seconds

                actual = userAdminService.jwtAdmin
                issuedAt = actual.token.issuedAt!!.toKotlinInstant()
                issuedAt.shouldBeEqual(expected)

                // Expired
                expected = issuedAt + Int.FIXTURE.days
                every { mockClock.now() } returns expected

                actual = userAdminService.jwtAdmin
                issuedAt = actual.token.issuedAt!!.toKotlinInstant()
                issuedAt.shouldBeEqual(expected)
            }
        }
    }
}
