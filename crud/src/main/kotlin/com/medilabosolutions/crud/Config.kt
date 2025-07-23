package com.medilabosolutions.crud

import com.medilabosolutions.errors.EError
import com.medilabosolutions.errors.EErrorUnknown
import kotlinx.serialization.json.Json
import org.springframework.boot.webflux.error.ErrorWebExceptionHandler
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.http.HttpStatus
import org.springframework.http.MediaType
import org.springframework.security.config.web.server.ServerHttpSecurity
import org.springframework.security.web.server.SecurityWebFilterChain
import reactor.core.publisher.Mono

@Configuration
internal class Config {
    @Bean
    fun globalExceptionHandler(): ErrorWebExceptionHandler =
        ErrorWebExceptionHandler { exchange, throwable ->
            val response = exchange.response

            response.statusCode = HttpStatus.BAD_REQUEST
            response.headers.contentType = MediaType.APPLICATION_JSON

            generateSequence(throwable) { it.cause }
                .last()
                .let {
                    when (it) {
                        is EError -> {
                            response.statusCode = it.status
                            it
                        }
                        else ->
                            EErrorUnknown(
                                it::class.toString().substringAfterLast('.'),
                                it.message ?: "No message",
                            )
                    }
                }.let { Json.encodeToString(it) }
                .let { response.bufferFactory().wrap(it.toByteArray()) }
                .let { response.writeWith(Mono.just(it)) }
        }

    @Bean
    fun securityFilterChain(http: ServerHttpSecurity): SecurityWebFilterChain =
        http
            // WebFlux method security doesn't override `authorizeExhange` contrary to WebMvc, for
            // some reason
            // So this means if it was authenticated instead of permitAll we can't do anything for
            // non auth user.
            .authorizeExchange { it.anyExchange().permitAll() }
            .csrf { it.disable() }
            .oauth2ResourceServer { it.jwt {} }
            .build()
}
