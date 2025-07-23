package com.medilabosolutions.services

import com.github.michaelbull.result.Result
import com.github.michaelbull.result.map
import com.medilabosolutions.errors.EError
import com.medilabosolutions.models.Risk
import com.medilabosolutions.services.clients.ConsultationClientService
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken
import org.springframework.stereotype.Service
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@Service
@OptIn(ExperimentalUuidApi::class)
internal class SymptomService(
    private val consultationClient: ConsultationClientService,
) {
    suspend fun tryGetUserRisk(
        token: JwtAuthenticationToken,
        id: Uuid,
    ): Result<Risk, EError> =
        consultationClient
            .tryReadAllFromUser(token, id)
            // What if none?
            .map { it.first().risk }

    suspend fun tryGetCurrentUserRisk(token: JwtAuthenticationToken): Result<Risk, EError> =
        consultationClient.tryReadAllFromCurrentUser(token).map { it.first().risk }
}
