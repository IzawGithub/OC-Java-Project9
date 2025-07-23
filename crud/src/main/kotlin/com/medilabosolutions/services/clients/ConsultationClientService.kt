package com.medilabosolutions.services.clients

import com.github.michaelbull.result.Result
import com.medilabosolutions.ServiceHostname
import com.medilabosolutions.errors.EError
import com.medilabosolutions.models.Consultation
import com.medilabosolutions.models.ConsultationNullable
import org.springframework.boot.context.properties.ConfigurationProperties
import org.springframework.boot.webclient.autoconfigure.WebClientSsl
import org.springframework.context.annotation.Configuration
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken
import org.springframework.stereotype.Service
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@Configuration
@ConfigurationProperties("com.medilabosolutions.services.clients.consultation")
data class ConsultationClientProperties(
    val hostname: String = ServiceHostname.CONSULTATION,
    val port: Int = 8443,
)

@Service
@OptIn(ExperimentalUuidApi::class)
class ConsultationClientService(
    properties: ConsultationClientProperties,
    ssl: WebClientSsl,
) : Client<Consultation, ConsultationNullable>(
        Consultation.serializer(),
        hostname = properties.hostname,
        port = properties.port.toUInt(),
        ssl,
    ) {
    suspend fun tryReadAllFromUser(
        auth: JwtAuthenticationToken,
        id: Uuid,
    ): Result<List<Consultation>, EError> =
        client
            .get()
            .uri { it.path("/user/id/$id").build() }
            .tryAuthAndAwait(auth)
            .intoResultList()

    suspend fun tryReadAllFromCurrentUser(auth: JwtAuthenticationToken): Result<List<Consultation>, EError> =
        client
            .get()
            .uri { it.path("/user/id/").build() }
            .tryAuthAndAwait(auth)
            .intoResultList()
}
