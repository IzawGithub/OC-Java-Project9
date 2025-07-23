package com.medilabosolutions.controllers

import com.github.michaelbull.result.Err
import com.github.michaelbull.result.Ok
import com.github.michaelbull.result.flatMap
import com.github.michaelbull.result.get
import com.github.michaelbull.result.getOrElse
import com.github.michaelbull.result.map
import com.github.michaelbull.result.runCatching
import com.github.michaelbull.result.toResultOr
import com.medilabosolutions.Auth
import com.medilabosolutions.ServiceHostname
import com.medilabosolutions.models.User
import com.medilabosolutions.services.JwtEncoderService
import com.medilabosolutions.services.UserAdminService
import com.medilabosolutions.utils.Argon2
import com.medilabosolutions.utils.BasicAuth
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.decodeFromJsonElement
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty
import org.springframework.boot.webclient.autoconfigure.WebClientSsl
import org.springframework.http.HttpHeaders
import org.springframework.http.HttpStatus
import org.springframework.http.MediaType
import org.springframework.http.ResponseEntity
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestHeader
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import org.springframework.web.reactive.function.client.WebClient
import org.springframework.web.reactive.function.client.awaitBody
import reactor.core.publisher.Mono
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@ConditionalOnProperty(Auth.CONDITIONAL)
@RequestMapping(
    value = ["/"],
    consumes = [MediaType.APPLICATION_JSON_VALUE],
    produces = [MediaType.APPLICATION_JSON_VALUE],
)
@RestController
@OptIn(ExperimentalUuidApi::class)
internal class TokenController(
    private val jwtEncoder: JwtEncoderService,
    private val userAdmin: UserAdminService,
    private val ssl: WebClientSsl,
    private val authClient: UserAuthClient = UserAuthClient(ssl = ssl),
) {
    // Exist only to get mocked,
    // Trying to mock WebClient directly is a disaster
    internal data class UserAuthClient(
        private val hostname: String = ServiceHostname.USER,
        private val port: Int = 8443,
        private val ssl: WebClientSsl,
    ) {
        private val client =
            WebClient
                .builder()
                .baseUrl("https://${hostname}:${port}")
                .apply(ssl.fromBundle("https"))
                .defaultHeader(HttpHeaders.ACCEPT, MediaType.APPLICATION_JSON_VALUE)
                .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                .build()

        suspend fun maybeGetUser(
            authJwt: JwtAuthenticationToken,
            id: Uuid,
        ): User? =
            client
                .get()
                .uri { it.path("/id/$id").build() }
                .header("Authorization", "Bearer ${authJwt.token!!.tokenValue}")
                .retrieve()
                .onStatus({ true }) { Mono.empty() }
                .awaitBody<JsonElement>()
                .let { runCatching { Json.decodeFromJsonElement<User>(it) }.get() }
    }

    @PostMapping("/jwt")
    suspend fun jwt(
        @RequestHeader("Authorization", required = false) maybeAuth: String,
    ) = maybeAuth
        .toResultOr {}
        .map { BasicAuth.tryFrom(it)!! }
        .flatMap { basicAuth ->
            authClient
                .maybeGetUser(userAdmin.jwtAdmin, Uuid.parse(basicAuth.username))
                .toResultOr {}
                .flatMap {
                    val password =
                        Argon2(
                            rawSecret = basicAuth.password,
                            salt = it.password.salt,
                            parameters = it.password.parameters,
                        )
                    if (it.password == password) {
                        Ok(it)
                    } else {
                        Err {}
                    }
                }.map { jwtEncoder.createToken(it) }
                .map { it.token.tokenValue }
                .map { ResponseEntity.ok(JsonPrimitive(it).toString()) }
        }.getOrElse {
            ResponseEntity.status(HttpStatus.BAD_REQUEST).body("\"Wrong user and/or password\"")
        }
}
