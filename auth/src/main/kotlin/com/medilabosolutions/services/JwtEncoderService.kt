package com.medilabosolutions.services

import com.medilabosolutions.models.User
import com.medilabosolutions.models.intoSpringUser
import kotlinx.datetime.Clock
import kotlinx.datetime.toJavaInstant
import org.springframework.context.annotation.Lazy
import org.springframework.security.oauth2.jwt.JwtClaimsSet
import org.springframework.security.oauth2.jwt.JwtEncoder
import org.springframework.security.oauth2.jwt.JwtEncoderParameters
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken
import org.springframework.stereotype.Service
import kotlin.time.Duration
import kotlin.time.Duration.Companion.minutes
import kotlin.uuid.ExperimentalUuidApi
import org.springframework.security.core.userdetails.User as SpringUser

// Most of the code is taken from
// https://github.com/spring-projects/spring-security-samples/blob/main/servlet/spring-boot/java/jwt/login/src/main/java/example/RestConfig.java
@Lazy
@Service
@OptIn(ExperimentalUuidApi::class)
class JwtEncoderService(
    private val encoder: JwtEncoder,
    private val clock: Clock = Clock.System,
) {
    fun createToken(
        authUser: SpringUser,
        expiry: Duration = 15.minutes,
    ): JwtAuthenticationToken =
        let {
            val timestamp = clock.now()
            JwtClaimsSet
                .builder()
                .issuedAt(timestamp.toJavaInstant())
                .expiresAt((timestamp + expiry).toJavaInstant())
                .subject(authUser.username)
                .build()
        }.let { encoder.encode(JwtEncoderParameters.from(it)) }
            .let { JwtAuthenticationToken(it) }

    fun createToken(
        authUser: User,
        expiry: Duration = 15.minutes,
    ) = authUser.intoSpringUser().let { createToken(it, expiry) }
}
