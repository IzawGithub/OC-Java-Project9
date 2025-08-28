package com.medilabosolutions.utils

import kotlinx.coroutines.reactor.awaitSingle
import org.springframework.security.oauth2.jwt.ReactiveJwtDecoder
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken

internal suspend fun ReactiveJwtDecoder.authToJwt(stringToken: String) =
    this.decode(stringToken).map { JwtAuthenticationToken(it) }.awaitSingle()
