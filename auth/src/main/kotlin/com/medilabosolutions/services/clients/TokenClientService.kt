package com.medilabosolutions.services.clients

import com.github.michaelbull.result.flatMap
import com.github.michaelbull.result.get
import com.github.michaelbull.result.map
import com.github.michaelbull.result.runCatching
import com.medilabosolutions.ServiceHostname
import com.medilabosolutions.utils.BasicAuth
import kotlinx.coroutines.reactor.awaitSingle
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.decodeFromJsonElement
import org.springframework.boot.context.properties.ConfigurationProperties
import org.springframework.boot.webclient.autoconfigure.WebClientSsl
import org.springframework.context.annotation.Configuration
import org.springframework.http.HttpHeaders
import org.springframework.http.MediaType
import org.springframework.security.oauth2.jwt.ReactiveJwtDecoder
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken
import org.springframework.stereotype.Service
import org.springframework.web.reactive.function.client.WebClient
import org.springframework.web.reactive.function.client.awaitBody
import reactor.core.publisher.Mono
import kotlin.uuid.ExperimentalUuidApi

@Configuration
@ConfigurationProperties("com.medilabosolutions.services.clients.token")
data class TokenClientProperties(
    val hostname: String = ServiceHostname.AUTH,
    val port: Int = 8443,
)

@OptIn(ExperimentalUuidApi::class)
@Service
class TokenClientService(
    properties: TokenClientProperties,
    ssl: WebClientSsl,
    private val jwtDecoder: ReactiveJwtDecoder,
) {
    private val client =
        WebClient
            .builder()
            .baseUrl("https://${properties.hostname}:${properties.port}")
            .apply(ssl.fromBundle("https"))
            .defaultHeader(HttpHeaders.ACCEPT, MediaType.APPLICATION_JSON_VALUE)
            .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
            .build()

    suspend fun maybeGetJwt(basicAuth: BasicAuth<*, *>): JwtAuthenticationToken? =
        client
            .post()
            .uri { it.path("/jwt").build() }
            .header("Authorization", basicAuth.toString())
            .retrieve()
            .onStatus({ true }) { Mono.empty() }
            .runCatching { this.awaitBody<JsonElement>() }
            .map { Json.decodeFromJsonElement<String>(it) }
            .flatMap { it.runCatching { jwtDecoder.decode(this).awaitSingle() } }
            .map { JwtAuthenticationToken(it) }
            .get()
}
