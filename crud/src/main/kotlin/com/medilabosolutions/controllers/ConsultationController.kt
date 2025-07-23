package com.medilabosolutions.controllers

import com.github.michaelbull.result.flatMap
import com.github.michaelbull.result.getOrElse
import com.github.michaelbull.result.map
import com.medilabosolutions.databases.IDatabase
import com.medilabosolutions.models.Consultation
import com.medilabosolutions.models.ConsultationNullable
import com.medilabosolutions.repositories.ConsultationRepository
import com.medilabosolutions.services.clients.UserClientService
import com.medilabosolutions.utils.intoListResponseEntity
import com.medilabosolutions.utils.intoResponseEntity
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.encodeToJsonElement
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty
import org.springframework.http.MediaType
import org.springframework.http.ResponseEntity
import org.springframework.security.access.prepost.PreAuthorize
import org.springframework.security.core.annotation.AuthenticationPrincipal
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@ConditionalOnProperty(ConsultationController.CONDITIONAL)
@RequestMapping(
    value = ["/"],
    consumes = [MediaType.APPLICATION_JSON_VALUE],
    produces = [MediaType.APPLICATION_JSON_VALUE],
)
@RestController
@OptIn(ExperimentalUuidApi::class)
@PreAuthorize("isAuthenticated()")
internal class ConsultationController<T, ImplDb : IDatabase<T, Consultation, ConsultationNullable>>(
    private val consultationRepository: ConsultationRepository<T, ImplDb>,
    private val userClient: UserClientService,
) {
    companion object {
        internal const val CONDITIONAL = "com.medilabosolutions.controllers.ConsultationController"
    }

    @PostMapping
    @PreAuthorize("permitAll()")
    suspend fun tryCreate(
        @AuthenticationPrincipal token: JwtAuthenticationToken,
        @RequestBody model: Consultation,
    ) = token
        .intoUser()
        .flatMap { consultationRepository.tryCreate(it, item = model) }
        .intoResponseEntity()

    @GetMapping("/id/{id}")
    suspend fun tryRead(
        @AuthenticationPrincipal token: JwtAuthenticationToken,
        @PathVariable id: Uuid,
    ) = token.intoUser().flatMap { consultationRepository.tryRead(it, id) }.intoResponseEntity()

    @GetMapping("/user/id/{id}")
    suspend fun tryReadAllFromUser(
        @AuthenticationPrincipal token: JwtAuthenticationToken,
        @PathVariable id: Uuid,
    ) = token
        .intoUser()
        .flatMap { consultationRepository.tryReadAllFromUser(it, id) }
        .map { ResponseEntity.ok(Json.encodeToJsonElement(it)) }
        .getOrElse { it.toResponseEntity() }

    @GetMapping("/user/id/")
    suspend fun tryReadAllFromCurrentUser(
        @AuthenticationPrincipal token: JwtAuthenticationToken,
    ) = token
        .intoUser()
        .map { consultationRepository.readAllFromCurrentUser(it) }
        .intoListResponseEntity()

    @GetMapping
    suspend fun tryReadAll(
        @AuthenticationPrincipal token: JwtAuthenticationToken,
    ) = token.intoUser().flatMap { consultationRepository.tryReadAll(it) }.intoListResponseEntity()

    @PutMapping
    suspend fun tryUpdate(
        @AuthenticationPrincipal token: JwtAuthenticationToken,
        @RequestBody model: ConsultationNullable,
    ) = token
        .intoUser()
        .flatMap { consultationRepository.tryUpdate(it, model) }
        .intoResponseEntity()

    @DeleteMapping("/id/{id}")
    suspend fun tryDelete(
        @AuthenticationPrincipal token: JwtAuthenticationToken,
        @PathVariable id: Uuid,
    ) = token.intoUser().flatMap { consultationRepository.tryDelete(it, id) }.intoResponseEntity()

    private suspend fun JwtAuthenticationToken.intoUser() = userClient.tryReadCurrentUser(this)
}
