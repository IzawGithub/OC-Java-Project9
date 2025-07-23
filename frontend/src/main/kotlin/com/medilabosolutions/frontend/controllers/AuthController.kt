@file:Suppress("ktlint:standard:no-wildcard-imports")

package com.medilabosolutions.frontend.controllers

import com.github.michaelbull.result.flatMap
import com.github.michaelbull.result.getOrElse
import com.github.michaelbull.result.map
import com.github.michaelbull.result.mapError
import com.github.michaelbull.result.onSuccess
import com.github.michaelbull.result.toResultOr
import com.medilabosolutions.errors.EError
import com.medilabosolutions.frontend.components.bodyMedilabo
import com.medilabosolutions.frontend.components.daisyui.Color
import com.medilabosolutions.frontend.components.daisyui.alert.Alert
import com.medilabosolutions.frontend.components.daisyui.alert.alert
import com.medilabosolutions.frontend.components.daisyui.button.Style
import com.medilabosolutions.frontend.components.daisyui.button.button
import com.medilabosolutions.frontend.components.daisyui.button.linkButton
import com.medilabosolutions.frontend.components.daisyui.card.cardCenter
import com.medilabosolutions.frontend.components.daisyui.card.cardTitle
import com.medilabosolutions.frontend.components.daisyui.divider.dividerVertical
import com.medilabosolutions.frontend.components.headMedilabo
import com.medilabosolutions.frontend.components.html
import com.medilabosolutions.frontend.components.medilabo.formLoginUser
import com.medilabosolutions.frontend.components.medilabo.formUserEdit
import com.medilabosolutions.models.User
import com.medilabosolutions.services.clients.TokenClientService
import com.medilabosolutions.services.clients.UserClientService
import com.medilabosolutions.utils.BasicAuth
import kotlinx.html.*
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.decodeFromJsonElement
import kotlinx.serialization.json.encodeToJsonElement
import kotlinx.serialization.json.jsonObject
import org.springframework.http.ResponseCookie
import org.springframework.security.access.prepost.PreAuthorize
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken
import org.springframework.stereotype.Controller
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
import kotlin.time.Duration
import kotlin.time.Duration.Companion.minutes
import kotlin.time.toJavaDuration
import kotlin.uuid.ExperimentalUuidApi

@Controller
@RequestMapping(AuthController.ROUTE)
@PreAuthorize("isAnonymous()")
@OptIn(ExperimentalUuidApi::class)
internal class AuthController(
    private val tokenClientService: TokenClientService,
    private val userClientService: UserClientService,
) {
    companion object {
        const val ROUTE = "/auth/"
        const val ROUTE_LOGIN = "log-in/"
        const val ROUTE_LOGOUT = "log-out/"
        const val ROUTE_SIGNUP = "sign-up/"

        const val JWT_COOKIE = "jwtAuth"
    }

    @GetMapping
    @ResponseBody
    suspend fun index(
        @RequestParam(name = "log-out", required = false) maybeLogout: String?,
    ) = html {
        headMedilabo {}
        bodyMedilabo {
            cardCenter {
                cardTitle()
                if (maybeLogout != null) {
                    p { +"Succesfully logged out" }
                }
                dividerVertical(
                    {
                        linkButton(color = Color.Info) {
                            href = "./${ROUTE_LOGIN}"
                            +"Log-in"
                        }
                    },
                    {
                        linkButton(color = Color.Info) {
                            href = "./${ROUTE_SIGNUP}"
                            +"Sign up"
                        }
                    },
                )
            }
        }
    }

    @GetMapping(ROUTE_LOGIN)
    @ResponseBody
    suspend fun logIn(
        @RequestParam(name = "error", required = false) maybeError: String?,
    ) = html {
        headMedilabo {}
        bodyMedilabo {
            cardCenter {
                cardTitle()
                form(classes = "flex flex-col items-center space-y-2") {
                    action = "./"
                    method = FormMethod.post

                    formLoginUser({
                        if (maybeError != null) {
                            alert(Alert.Warning) { p { +"Invalid username and/or password." } }
                        }
                    }) {
                        button(color = Color.Info) { +"Log-in" }
                    }
                    div(classes = "card-actions flex-1 flex-col items-center space-y-1 py-1") {
                        linkButton(styles = setOf(Style.Link)) {
                            href = "../${ROUTE_SIGNUP}"
                            +"No account? Sign-up"
                        }
                    }
                }
            }
        }
    }

    @PostMapping(ROUTE_LOGIN)
    suspend fun postLogin(
        basicAuth: BasicAuth<*, *>,
        exchange: ServerWebExchange,
    ): Rendering =
        tokenClientService
            .maybeGetJwt(basicAuth)
            .toResultOr {}
            .onSuccess { exchange.response.addCookie(it.createCookie()) }
            .map { "/" }
            .getOrElse { "./?error=" }
            .let { Rendering.redirectTo(it).build() }

    @GetMapping(ROUTE_LOGOUT)
    @ResponseBody
    suspend fun logOut() =
        html {
            headMedilabo {}
            bodyMedilabo {
                cardCenter {
                    cardTitle()
                    p { +"Are you sure you want to log-out?" }
                    form(classes = "flex flex-col items-center space-y-2") {
                        action = "./"
                        method = FormMethod.post
                        dividerVertical(
                            { button(color = Color.Info) { +"Log-out" } },
                            {
                                linkButton(color = Color.Neutral) {
                                    href = "/"
                                    +"Maybe not"
                                }
                            },
                        )
                    }
                }
            }
        }

    @PostMapping(ROUTE_LOGOUT)
    suspend fun postLogOut(exchange: ServerWebExchange): Rendering =
        exchange.response
            .addCookie(
                ResponseCookie
                    .from(JWT_COOKIE, "")
                    .path("/")
                    .httpOnly(true)
                    .secure(true)
                    .maxAge(Duration.ZERO.toJavaDuration())
                    .build(),
            ).let { Rendering.redirectTo("$ROUTE?log-out=").build() }

    @GetMapping(ROUTE_SIGNUP)
    @ResponseBody
    suspend fun signUp(
        @RequestParam(name = "error", required = false) maybeError: String?,
    ) = html {
        headMedilabo {}
        bodyMedilabo {
            cardCenter {
                cardTitle()
                form(classes = "flex flex-col items-center space-y-2") {
                    action = "./"
                    method = FormMethod.post
                    formUserEdit(
                        blockBegin = {
                            if (maybeError != null) {
                                script {
                                    unsafe {
                                        +$$"""
                            let signupError = $${
                                            Json.decodeFromString<EError>(maybeError)
                                                .let { Json.encodeToJsonElement(it) }
                                        }
                            console.log(`Server error: \n${JSON.stringify(signupError, null, 4)}`)
                        """
                                    }
                                }
                                alert(Alert.Warning) {
                                    div {
                                        p { +"Could not create the user." }
                                        br {}
                                        p { +"Invalid inputs on fields." }
                                    }
                                }
                            }
                        },
                    ) {
                        button(color = Color.Info) { +"Sign up" }
                    }

                    linkButton(styles = setOf(Style.Link)) {
                        href = "../${ROUTE_LOGIN}"
                        +"Already have an account? Log-in"
                    }
                }
            }
        }
    }

    @PostMapping(ROUTE_SIGNUP)
    suspend fun postSignUp(exchange: ServerWebExchange): Rendering =
        exchange
            .awaitFormData()
            .mapValues { it.value.firstOrNull() }
            .filter { !it.value.isNullOrBlank() }
            .let { Json.encodeToJsonElement(it) }
            .let { json ->
                val user = Json.decodeFromJsonElement<User>(json)
                val basicAuth = BasicAuth(user.id, json.jsonObject["password"])

                userClientService
                    .tryCreate(null, user)
                    .mapError { Json.encodeToString(it) }
                    .flatMap { tokenClientService.maybeGetJwt(basicAuth).toResultOr { "" } }
                    .onSuccess { exchange.response.addCookie(it.createCookie()) }
                    .map { "/" }
                    .getOrElse { "./?error=${URLEncoder.encode(it, StandardCharsets.UTF_8)}" }
                    .let { Rendering.redirectTo(it).build() }
            }

    private fun JwtAuthenticationToken.createCookie() =
        ResponseCookie
            .from(JWT_COOKIE, this.token.tokenValue)
            .path("/")
            .httpOnly(true)
            .secure(true)
            .maxAge(15.minutes.toJavaDuration())
            .build()
}
