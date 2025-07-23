@file:Suppress("ktlint:standard:no-wildcard-imports")

package com.medilabosolutions.frontend.controllers

import com.github.michaelbull.result.flatMap
import com.github.michaelbull.result.getOrElse
import com.github.michaelbull.result.map
import com.github.michaelbull.result.mapError
import com.github.michaelbull.result.toResultOr
import com.medilabosolutions.frontend.components.bodyMedilabo
import com.medilabosolutions.frontend.components.daisyui.Color
import com.medilabosolutions.frontend.components.daisyui.alert.maybeMedilaboAlert
import com.medilabosolutions.frontend.components.daisyui.alert.successOrAlert
import com.medilabosolutions.frontend.components.daisyui.avatar.avatarImage
import com.medilabosolutions.frontend.components.daisyui.button.button
import com.medilabosolutions.frontend.components.daisyui.navbar.navbar
import com.medilabosolutions.frontend.components.headMedilabo
import com.medilabosolutions.frontend.components.html
import com.medilabosolutions.frontend.components.icons.HeroIcons
import com.medilabosolutions.frontend.components.medilabo.formUserAdd
import com.medilabosolutions.frontend.components.medilabo.formUserEdit
import com.medilabosolutions.frontend.components.medilabo.listUser
import com.medilabosolutions.frontend.components.medilabo.tableConsultations
import com.medilabosolutions.models.User
import com.medilabosolutions.models.UserNullable
import com.medilabosolutions.services.clients.ConsultationClientService
import com.medilabosolutions.services.clients.UserClientService
import com.medilabosolutions.utils.authToJwt
import kotlinx.html.*
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.decodeFromJsonElement
import kotlinx.serialization.json.encodeToJsonElement
import org.springframework.security.oauth2.jwt.ReactiveJwtDecoder
import org.springframework.stereotype.Controller
import org.springframework.web.bind.annotation.CookieValue
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.ResponseBody
import org.springframework.web.reactive.result.view.Rendering
import org.springframework.web.server.ServerWebExchange
import org.springframework.web.server.awaitFormData
import java.net.URLEncoder
import java.nio.charset.StandardCharsets
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@Controller
@RequestMapping(UserController.ROUTE)
@OptIn(ExperimentalUuidApi::class)
internal class UserController(
    private val consultationClientService: ConsultationClientService,
    private val userClientService: UserClientService,
    private val jwtDecoder: ReactiveJwtDecoder,
) {
    companion object {
        const val ROUTE = "/user/"

        const val ROUTE_CREATE = "create/"
        const val ROUTE_EDIT = "edit/"
        const val ROUTE_DELETE = "delete/"
    }

    @GetMapping
    @ResponseBody
    suspend fun index(
        @CookieValue(name = AuthController.JWT_COOKIE) stringJwt: String,
    ) = jwtDecoder.authToJwt(stringJwt).let {
        userClientService
            .tryReadCurrentUser(it)
            .flatMap { user ->
                consultationClientService.tryReadAllFromCurrentUser(it).map { user to it }
            }.let { result ->
                html {
                    headMedilabo {}
                    bodyMedilabo {
                        navbar {}
                        result.successOrAlert(this) { (user, consultations) ->
                            div(classes = "flex flex-1 flex-col m-8 space-y-8 justify-center") {
                                listUser(user)
                                tableConsultations(consultations)
                            }
                        }
                    }
                }
            }
    }

    @GetMapping(ROUTE_CREATE)
    @ResponseBody
    suspend fun createUser(
        @CookieValue(name = AuthController.JWT_COOKIE) stringJwt: String,
        @RequestParam(name = "error", required = false) maybeError: String?,
    ) = jwtDecoder.authToJwt(stringJwt).let { token ->
        userClientService.tryReadCurrentUser(token).let {
            html {
                headMedilabo {}
                bodyMedilabo {
                    navbar {}
                    it.successOrAlert(this) { user ->
                        form(classes = "flex flex-1 flex-col m-8 space-y-8 justify-center") {
                            action = "./"
                            method = FormMethod.post
                            formUserAdd(user.toNullable(), { maybeMedilaboAlert(maybeError) }) {
                                button(color = Color.Info) {
                                    avatarImage { img { src = HeroIcons.Plus.path() } }
                                    +"Create user"
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    @PostMapping(ROUTE_CREATE)
    suspend fun postCreateUser(
        @CookieValue(name = AuthController.JWT_COOKIE) stringJwt: String,
        exchange: ServerWebExchange,
    ) = jwtDecoder.authToJwt(stringJwt).let { token ->
        exchange
            .awaitFormData()
            .mapValues { it.value.firstOrNull() }
            .filter { !it.value.isNullOrBlank() }
            .let { Json.encodeToJsonElement(it) }
            .let { Json.decodeFromJsonElement<User>(it) }
            .let { user ->
                userClientService
                    .tryCreate(token, user)
                    .mapError { Json.encodeToString(it) }
                    .map { "/" }
                    .getOrElse { "./?error=${URLEncoder.encode(it, StandardCharsets.UTF_8)}" }
                    .let { Rendering.redirectTo(it).build() }
            }
    }

    @GetMapping(ROUTE_EDIT)
    @ResponseBody
    suspend fun editUser(
        @CookieValue(name = AuthController.JWT_COOKIE) stringJwt: String,
        @RequestParam(name = "error", required = false) maybeError: String?,
    ) = jwtDecoder.authToJwt(stringJwt).let { token ->
        userClientService
            .tryReadCurrentUser(token)
            .flatMap { user -> userClientService.tryReadAll(token).map { user to it } }
            .let {
                html {
                    headMedilabo {}
                    bodyMedilabo {
                        navbar {}
                        it.successOrAlert(this) { (user, users) ->
                            form(
                                classes = "flex flex-1 flex-col m-8 space-y-8 justify-center",
                            ) {
                                action = "./"
                                method = FormMethod.post
                                formUserEdit(
                                    user.toNullable(),
                                    users,
                                    { maybeMedilaboAlert(maybeError) },
                                ) {
                                    button(color = Color.Info) {
                                        avatarImage { img { src = HeroIcons.Pencil.path() } }
                                        +"Edit user"
                                    }
                                }
                            }
                        }
                    }
                }
            }
    }

    @PostMapping(ROUTE_EDIT)
    suspend fun postEditUser(
        @CookieValue(name = AuthController.JWT_COOKIE) stringJwt: String,
        exchange: ServerWebExchange,
    ) = jwtDecoder.authToJwt(stringJwt).let { token ->
        exchange
            .awaitFormData()
            .mapValues { it.value.firstOrNull() }
            .filter { !it.value.isNullOrBlank() }
            .let { Json.encodeToJsonElement(it) }
            .let { Json.decodeFromJsonElement<UserNullable>(it) }
            .let { userNullable ->
                userClientService
                    .tryUpdate(token, userNullable)
                    .mapError { Json.encodeToString(it) }
                    .map { "/" }
                    .getOrElse { "./?error=${URLEncoder.encode(it, StandardCharsets.UTF_8)}" }
                    .let { Rendering.redirectTo(it).build() }
            }
    }

    @GetMapping(ROUTE_DELETE)
    @ResponseBody
    suspend fun deleteUser(
        @CookieValue(name = AuthController.JWT_COOKIE) stringJwt: String,
        @RequestParam(name = "error", required = false) maybeError: String?,
    ) = jwtDecoder.authToJwt(stringJwt).let { token ->
        userClientService
            .tryReadCurrentUser(token)
            .flatMap { user -> userClientService.tryReadAll(token).map { user to it } }
            .let {
                html {
                    headMedilabo {}
                    bodyMedilabo {
                        navbar {}
                        it.successOrAlert(this) { (user, users) ->
                            form(
                                classes = "flex flex-1 flex-col m-8 space-y-8 justify-center",
                            ) {
                                action = "./"
                                method = FormMethod.post
                                fieldSet(
                                    classes =
                                        "fieldset bg-base-200 border-base-300 rounded-box w-xs border space-y-1 p-4",
                                ) {
                                    legend(classes = "fieldset-legend") { +"User" }
                                    maybeMedilaboAlert(maybeError)

                                    label(classes = "label") {
                                        avatarImage {
                                            img { src = HeroIcons.Identification.path() }
                                        }
                                        +"Id"
                                    }
                                    select(classes = "select") {
                                        name = "id"
                                        required = true

                                        option {
                                            disabled = true
                                            selected = true
                                            +"Id"
                                        }
                                        users.forEach {
                                            option {
                                                value = it.id.toString()
                                                +"${it.surname} ${it.name} (${it.id})"
                                            }
                                        }
                                    }

                                    button(color = Color.Error) {
                                        avatarImage { img { src = HeroIcons.Trash.path() } }
                                        +"Delete user"
                                    }
                                }
                            }
                        }
                    }
                }
            }
    }

    @PostMapping(ROUTE_DELETE)
    suspend fun postDeleteUser(
        @CookieValue(name = AuthController.JWT_COOKIE) stringJwt: String,
        exchange: ServerWebExchange,
    ) = jwtDecoder.authToJwt(stringJwt).let { token ->
        exchange
            .awaitFormData()
            .getFirst("id")
            .toResultOr { "" }
            .map { Uuid.parse(it) }
            .flatMap { id ->
                userClientService
                    .tryDelete(token, id)
                    .mapError { Json.encodeToString(it) }
                    .map { "/" }
            }.getOrElse { "./?error=${URLEncoder.encode(it, StandardCharsets.UTF_8)}" }
            .let { Rendering.redirectTo(it).build() }
    }
}
