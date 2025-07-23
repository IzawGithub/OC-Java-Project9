package com.medilabosolutions.services

import com.medilabosolutions.Auth
import com.medilabosolutions.models.UserAdmin
import kotlinx.datetime.Clock
import kotlinx.datetime.toKotlinInstant
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken
import org.springframework.stereotype.Service
import kotlin.time.Duration.Companion.hours
import kotlin.time.Duration.Companion.seconds
import kotlin.uuid.ExperimentalUuidApi

@ConditionalOnProperty(Auth.CONDITIONAL)
@Service
@OptIn(ExperimentalUuidApi::class)
internal class UserAdminService(
    private val jwtEncoder: JwtEncoderService,
    private val clock: Clock = Clock.System,
) {
    internal var cacheJwt: JwtAuthenticationToken? = null

    val jwtAdmin: JwtAuthenticationToken
        get() =
            let {
                // Either not cached, or expired
                if (
                    cacheJwt == null ||
                    // Give some leeway to account for microservice latency,
                    // So that it doesn't fail because the admin is valid for only half a second
                    cacheJwt?.token!!.expiresAt!!.toKotlinInstant() < (clock.now() - 30.seconds)
                ) {
                    cacheJwt = jwtEncoder.createToken(UserAdmin.ADMIN, 1.hours)
                }
                cacheJwt!!
            }
}
