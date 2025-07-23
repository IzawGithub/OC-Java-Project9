package com.medilabosolutions.services.clients

import com.github.michaelbull.result.Result
import com.github.michaelbull.result.flatMap
import com.github.michaelbull.result.mapError
import com.github.michaelbull.result.onSuccess
import com.github.michaelbull.result.runCatching
import com.github.michaelbull.result.toResultOr
import com.medilabosolutions.errors.EError
import com.medilabosolutions.errors.EErrorUnknown
import com.medilabosolutions.models.IModel
import com.medilabosolutions.models.IModelNullable
import kotlinx.serialization.KSerializer
import kotlinx.serialization.builtins.ListSerializer
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonElement
import org.springframework.boot.webclient.autoconfigure.WebClientSsl
import org.springframework.http.HttpHeaders
import org.springframework.http.MediaType
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken
import org.springframework.web.reactive.function.client.WebClient
import org.springframework.web.reactive.function.client.awaitBody
import reactor.core.publisher.Mono
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

/** Generic implementation of an HTTP(s) client to communicate with a controller. */
@OptIn(ExperimentalUuidApi::class)
sealed class Client<
    Model : IModel<Model, ModelNullable>,
    ModelNullable : IModelNullable<ModelNullable, Model>,
>(
    private val serializer: KSerializer<Model>,
    hostname: String,
    port: UInt,
    ssl: WebClientSsl,
) {
    protected val client: WebClient =
        WebClient
            .builder()
            .baseUrl("https://$hostname:$port")
            .apply(ssl.fromBundle("https"))
            .defaultHeader(HttpHeaders.ACCEPT, MediaType.APPLICATION_JSON_VALUE)
            .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
            .build()

    open suspend fun tryCreate(
        maybeToken: JwtAuthenticationToken?,
        item: Model,
    ): Result<Model, EError> =
        client
            .post()
            .bodyValue(item)
            .tryAuthAndAwait(maybeToken)
            .intoResult()

    open suspend fun tryRead(
        maybeToken: JwtAuthenticationToken?,
        id: Uuid,
    ): Result<Model, EError> =
        client
            .get()
            .uri { it.path("/id/$id").build() }
            .tryAuthAndAwait(maybeToken)
            .intoResult()

    open suspend fun tryReadAll(maybeToken: JwtAuthenticationToken?): Result<List<Model>, EError> =
        client.get().tryAuthAndAwait(maybeToken).intoResultList()

    open suspend fun tryUpdate(
        maybeToken: JwtAuthenticationToken?,
        item: ModelNullable,
    ): Result<Model, EError> =
        client
            .put()
            .bodyValue(item)
            .tryAuthAndAwait(maybeToken)
            .intoResult()

    open suspend fun tryDelete(
        maybeToken: JwtAuthenticationToken?,
        id: Uuid,
    ) = client
        .delete()
        .uri { it.path("/id/$id").build() }
        .tryAuthAndAwait(maybeToken)
        .intoResult()

    protected suspend fun WebClient.RequestHeadersSpec<*>.tryAuthAndAwait(
        maybeToken: JwtAuthenticationToken?,
    ): Result<JsonElement, EError> =
        maybeToken
            .toResultOr {}
            .onSuccess { this.header("Authorization", "Bearer ${it.token.tokenValue}") }
            .let { this.retrieve().onStatus({ true }) { Mono.empty() } }
            .runCatching { this.awaitBody<JsonElement>() }
            .mapError {
                EErrorUnknown(it::class.toString().substringAfter('.'), it.message ?: "No message")
            }

    protected fun Result<JsonElement, EError>.intoResult() =
        this.flatMap { json ->
            runCatching { Json.decodeFromJsonElement(serializer, json) }
                .mapError { Json.decodeFromJsonElement(EError.serializer(), json) }
        }

    protected fun Result<JsonElement, EError>.intoResultList() =
        this.flatMap { json ->
            runCatching { Json.decodeFromJsonElement(ListSerializer(serializer), json) }
                .mapError { Json.decodeFromJsonElement(EError.serializer(), json) }
        }
}
