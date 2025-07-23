package com.medilabosolutions.frontend.controllers

import com.github.michaelbull.result.getOrElse
import com.github.michaelbull.result.map
import com.github.michaelbull.result.toResultOr
import org.springframework.security.access.prepost.PreAuthorize
import org.springframework.stereotype.Controller
import org.springframework.web.bind.annotation.CookieValue
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.reactive.result.view.Rendering

@Controller
@RequestMapping
@PreAuthorize("permitAll()")
class IndexController {
    @GetMapping
    suspend fun index(
        @CookieValue(name = AuthController.JWT_COOKIE, required = false) maybeStringJwt: String?,
    ): Rendering =
        maybeStringJwt
            .toResultOr {}
            .map { UserController.ROUTE }
            .getOrElse { AuthController.ROUTE }
            .let { Rendering.redirectTo(it).build() }
}
