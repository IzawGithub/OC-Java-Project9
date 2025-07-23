package com.medilabosolutions.controllers

import com.github.michaelbull.result.flatMap
import com.github.michaelbull.result.map
import com.github.michaelbull.result.recover
import com.github.michaelbull.result.toResultOr
import com.medilabosolutions.databases.IDatabase
import com.medilabosolutions.errors.EErrorSecurity
import com.medilabosolutions.models.User
import com.medilabosolutions.models.UserAnonymous
import com.medilabosolutions.models.UserNullable
import com.medilabosolutions.repositories.UserRepository
import com.medilabosolutions.utils.intoListResponseEntity
import com.medilabosolutions.utils.intoResponseEntity
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty
import org.springframework.http.MediaType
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

// I've tried to make a generic controller where other controllers could then impl
// it, but it failed at de/serialization because of generic type erasure :DDD
@ConditionalOnProperty(UserController.CONDITIONAL)
@RequestMapping(
    value = ["/"],
    consumes = [MediaType.APPLICATION_JSON_VALUE],
    produces = [MediaType.APPLICATION_JSON_VALUE],
)
@RestController
@OptIn(ExperimentalUuidApi::class)
@PreAuthorize("isAuthenticated()")
internal class UserController<T, ImplDb : IDatabase<T, User, UserNullable>>(
    private val userRepository: UserRepository<T, ImplDb>,
) {
    companion object {
        internal const val CONDITIONAL = "com.medilabosolutions.controllers.UserController"
    }

    @PostMapping
    @PreAuthorize("permitAll()")
    suspend fun tryCreate(
        @AuthenticationPrincipal maybeToken: JwtAuthenticationToken?,
        @RequestBody model: User,
    ) = intoUser(maybeToken)
        .recover { UserAnonymous.ANON }
        .flatMap { userRepository.tryCreate(it, item = model) }
        .intoResponseEntity()

    @GetMapping("/id/{id}")
    suspend fun tryRead(
        @AuthenticationPrincipal token: JwtAuthenticationToken,
        @PathVariable id: Uuid,
    ) = intoUser(token).flatMap { userRepository.tryRead(it, id) }.intoResponseEntity()

    @GetMapping
    suspend fun tryReadAll(
        @AuthenticationPrincipal token: JwtAuthenticationToken,
    ) = intoUser(token).flatMap { userRepository.tryReadAll(it) }.intoListResponseEntity()

    @GetMapping("/id/")
    suspend fun tryReadCurrentUser(
        @AuthenticationPrincipal token: JwtAuthenticationToken,
    ) = intoUser(token).flatMap { userRepository.tryReadCurrentUser(it) }.intoResponseEntity()

    @PutMapping
    suspend fun tryUpdate(
        @AuthenticationPrincipal token: JwtAuthenticationToken,
        @RequestBody model: UserNullable,
    ) = intoUser(token).flatMap { userRepository.tryUpdate(it, model) }.intoResponseEntity()

    @DeleteMapping("/id/{id}")
    suspend fun tryDelete(
        @AuthenticationPrincipal token: JwtAuthenticationToken,
        @PathVariable id: Uuid,
    ) = intoUser(token).flatMap { userRepository.tryDelete(it, id) }.intoResponseEntity()

    private suspend fun intoUser(maybeToken: JwtAuthenticationToken?) =
        maybeToken
            .toResultOr { EErrorSecurity.Authentication() }
            .map { Uuid.parse(it.name) }
            .flatMap { userRepository.db.tryRead(it) }
}
