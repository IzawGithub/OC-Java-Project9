package com.medilabosolutions.models

import org.springframework.security.core.authority.SimpleGrantedAuthority
import kotlin.uuid.ExperimentalUuidApi
import org.springframework.security.core.userdetails.User as SpringUser

@OptIn(ExperimentalUuidApi::class)
fun User.intoSpringUser() =
    SpringUser(
        this.id.toString(),
        this.password.argon2,
        listOf(SimpleGrantedAuthority("ROLE_${this.role.name}")),
    )
