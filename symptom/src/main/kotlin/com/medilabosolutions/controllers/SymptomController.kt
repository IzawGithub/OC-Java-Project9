package com.medilabosolutions.controllers

import com.github.michaelbull.result.map
import com.github.michaelbull.result.mapError
import com.medilabosolutions.services.SymptomService
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty
import org.springframework.http.MediaType
import org.springframework.security.access.prepost.PreAuthorize
import org.springframework.security.core.annotation.AuthenticationPrincipal
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@ConditionalOnProperty(SymptomController.CONDITIONAL)
@RequestMapping(
    value = ["/"],
    consumes = [MediaType.APPLICATION_JSON_VALUE],
    produces = [MediaType.APPLICATION_JSON_VALUE],
)
@RestController
@PreAuthorize("isAuthenticated()")
@OptIn(ExperimentalUuidApi::class)
internal class SymptomController(
    private val symptomService: SymptomService,
) {
    companion object {
        internal const val CONDITIONAL = "com.medilabosolutions.controllers.SymptomController"
    }

    @GetMapping("/user/{id}")
    suspend fun tryCalculate(
        @AuthenticationPrincipal token: JwtAuthenticationToken,
        @PathVariable id: Uuid,
    ) = symptomService.tryGetUserRisk(token, id).mapError { it.toResponseEntity() }

    @GetMapping("/user/")
    suspend fun tryGetCurrentUserRisk(
        @AuthenticationPrincipal token: JwtAuthenticationToken,
    ) = symptomService.tryGetCurrentUserRisk(token).map {}.mapError { it.toResponseEntity() }
}
