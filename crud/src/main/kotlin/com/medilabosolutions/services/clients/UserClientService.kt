package com.medilabosolutions.services.clients

import com.github.michaelbull.result.Result
import com.medilabosolutions.ServiceHostname
import com.medilabosolutions.errors.EError
import com.medilabosolutions.models.User
import com.medilabosolutions.models.UserNullable
import org.springframework.boot.context.properties.ConfigurationProperties
import org.springframework.boot.webclient.autoconfigure.WebClientSsl
import org.springframework.context.annotation.Configuration
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken
import org.springframework.stereotype.Service

@Configuration
@ConfigurationProperties("com.medilabosolutions.services.clients.user")
data class UserClientProperties(
    val hostname: String = ServiceHostname.USER,
    val port: Int = 8443,
)

@Service
class UserClientService(
    properties: UserClientProperties,
    ssl: WebClientSsl,
) : Client<User, UserNullable>(
        User.serializer(),
        hostname = properties.hostname,
        port = properties.port.toUInt(),
        ssl,
    ) {
    suspend fun tryReadCurrentUser(maybeToken: JwtAuthenticationToken?): Result<User, EError> =
        client
            .get()
            .uri { it.path("/id/").build() }
            .tryAuthAndAwait(maybeToken)
            .intoResult()
}
