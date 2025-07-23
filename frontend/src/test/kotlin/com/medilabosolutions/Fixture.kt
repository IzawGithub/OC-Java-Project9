package com.medilabosolutions

import com.medilabosolutions.utils.FIXTURE
import kotlinx.datetime.Instant
import kotlinx.datetime.toJavaInstant
import org.springframework.security.oauth2.jwt.Jwt
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken

val JWT_FIXTURE =
    Jwt(
        String.FIXTURE,
        Instant.fromEpochMilliseconds(0).toJavaInstant(),
        Instant.fromEpochMilliseconds(1).toJavaInstant(),
        mapOf("alg" to "none"),
        mapOf("sub" to ""),
    ).let { JwtAuthenticationToken(it) }
