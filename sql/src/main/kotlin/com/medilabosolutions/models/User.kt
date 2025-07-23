package com.medilabosolutions.models

import org.komapper.annotation.KomapperEntityDef
import org.komapper.annotation.KomapperId

@KomapperEntityDef(User::class)
private data class UserDef(
    @KomapperId val id: Nothing,
)
