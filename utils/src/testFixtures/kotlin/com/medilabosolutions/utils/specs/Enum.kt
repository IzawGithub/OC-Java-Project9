package com.medilabosolutions.utils.specs

import com.medilabosolutions.utils.LocaleSelfie
import com.medilabosolutions.utils.Tags
import io.kotest.core.spec.style.funSpec
import io.kotest.property.Exhaustive
import io.kotest.property.exhaustive.enum

inline fun <reified T : Enum<T>> enum(
    fixture: T,
    selfie: LocaleSelfie,
) = funSpec {
    tags(Tags.Enum)

    include(toString(arb = Exhaustive.enum<T>().toArb(), selfie = selfie))

    include(json(arb = Exhaustive.enum<T>().toArb(), fixture = { fixture }, selfie = selfie))
}
