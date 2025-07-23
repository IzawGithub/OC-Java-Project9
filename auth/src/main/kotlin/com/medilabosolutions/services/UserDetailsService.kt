@file:OptIn(ExperimentalUuidApi::class)

package com.medilabosolutions.services

import com.github.michaelbull.result.flatMap
import com.github.michaelbull.result.get
import com.github.michaelbull.result.getOrThrow
import com.github.michaelbull.result.map
import com.github.michaelbull.result.runCatching
import com.github.michaelbull.result.toResultOr
import com.medilabosolutions.Auth
import com.medilabosolutions.ServiceHostname
import com.medilabosolutions.models.User
import com.medilabosolutions.models.intoSpringUser
import kotlinx.coroutines.reactor.mono
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.decodeFromJsonElement
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty
import org.springframework.boot.webclient.autoconfigure.WebClientSsl
import org.springframework.http.HttpHeaders
import org.springframework.http.MediaType
import org.springframework.security.core.userdetails.ReactiveUserDetailsService
import org.springframework.security.core.userdetails.UserDetails
import org.springframework.security.core.userdetails.UsernameNotFoundException
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken
import org.springframework.stereotype.Service
import org.springframework.web.reactive.function.client.WebClient
import org.springframework.web.reactive.function.client.awaitBody
import reactor.core.publisher.Mono
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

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
            .baseUrl("https://$hostname:$port")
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
            .runCatching { Json.decodeFromJsonElement<User>(this) }
            .get()
}

@ConditionalOnProperty(Auth.CONDITIONAL)
@Service
internal class UserDetailsService(
    private val userAdmin: UserAdminService,
    private val ssl: WebClientSsl,
    private val authClient: UserAuthClient = UserAuthClient(ssl = ssl),
) : ReactiveUserDetailsService {
    override fun findByUsername(maybeStringId: String?): Mono<UserDetails> =
        mono {
            maybeStringId
                .toResultOr {}
                .flatMap { it.runCatching { Uuid.parse(this) } }
                .flatMap { authClient.maybeGetUser(userAdmin.jwtAdmin, it).toResultOr {} }
                .map { it.intoSpringUser() }
                .getOrThrow { UsernameNotFoundException("User does not exist: '$maybeStringId'") }
        }
}
