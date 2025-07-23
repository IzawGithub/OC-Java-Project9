package com.medilabosolutions.auth

import com.medilabosolutions.Auth
import com.medilabosolutions.models.Role
import com.medilabosolutions.utils.Argon2
import com.medilabosolutions.utils.SpringUuidConverter
import com.nimbusds.jose.jwk.JWKSet
import com.nimbusds.jose.jwk.RSAKey
import com.nimbusds.jose.jwk.source.ImmutableJWKSet
import com.nimbusds.jose.proc.SecurityContext
import kotlinx.serialization.json.Json
import org.springframework.beans.factory.annotation.Value
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.context.annotation.Lazy
import org.springframework.format.FormatterRegistry
import org.springframework.http.codec.ServerCodecConfigurer
import org.springframework.http.codec.json.KotlinSerializationJsonDecoder
import org.springframework.http.codec.json.KotlinSerializationJsonEncoder
import org.springframework.security.config.annotation.method.configuration.EnableReactiveMethodSecurity
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity
import org.springframework.security.config.web.server.ServerHttpSecurity
import org.springframework.security.crypto.argon2.Argon2PasswordEncoder
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.security.oauth2.jwt.JwtEncoder
import org.springframework.security.oauth2.jwt.NimbusJwtEncoder
import org.springframework.security.oauth2.jwt.NimbusReactiveJwtDecoder
import org.springframework.security.oauth2.jwt.ReactiveJwtDecoder
import org.springframework.security.web.server.SecurityWebFilterChain
import org.springframework.web.reactive.config.EnableWebFlux
import org.springframework.web.reactive.config.WebFluxConfigurer
import java.security.interfaces.RSAPrivateKey
import java.security.interfaces.RSAPublicKey

@Configuration
@EnableWebFlux
@EnableWebFluxSecurity
@EnableReactiveMethodSecurity
internal class AuthConfig(
    @param:Value($$"${spring.ssl.bundle.pem.https.keystore.certificate}")
    private val publicKey: RSAPublicKey,
    @param:Value($$"${spring.ssl.bundle.pem.https.keystore.private-key}")
    private val privateKey: RSAPrivateKey,
) : WebFluxConfigurer {
    override fun addFormatters(registry: FormatterRegistry) = registry.addConverter(SpringUuidConverter())

    override fun configureHttpMessageCodecs(configurer: ServerCodecConfigurer) =
        Json.let {
            configurer
                .defaultCodecs()
                .kotlinSerializationJsonDecoder(KotlinSerializationJsonDecoder(it))
            configurer
                .defaultCodecs()
                .kotlinSerializationJsonEncoder(KotlinSerializationJsonEncoder(it))
        }

    @ConditionalOnProperty(Auth.CONDITIONAL)
    @Bean
    fun securityFilterChain(http: ServerHttpSecurity): SecurityWebFilterChain =
        http
            // Change the default role of anonymous users
            .anonymous { it.authorities(Role.Patient.name) }
            // The app is stateless, so not applicable
            .csrf { it.disable() }
            .oauth2ResourceServer { it.jwt {} }
            .build()

    @Bean
    fun passwordEncoder(): PasswordEncoder =
        Argon2.Parameters().let {
            Argon2PasswordEncoder(
                it.saltLength.toInt(),
                it.digestLength.toInt(),
                it.parallelism.toInt(),
                it.memory.toInt(),
                it.iterations.toInt(),
            )
        }

    @Bean
    fun reactiveJwtDecoder(): ReactiveJwtDecoder = NimbusReactiveJwtDecoder.withPublicKey(publicKey).build()

    @Bean
    @Lazy
    fun jwtEncoder(): JwtEncoder =
        RSAKey
            .Builder(publicKey)
            .privateKey(privateKey)
            .build()
            .let { ImmutableJWKSet<SecurityContext>(JWKSet(it)) }
            .let { NimbusJwtEncoder(it) }
}
