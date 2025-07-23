package com.medilabosolutions.utils.specs

import com.medilabosolutions.utils.LocaleSelfie
import com.medilabosolutions.utils.Tags
import com.medilabosolutions.utils.errors.EError
import io.kotest.core.spec.style.funSpec
import io.kotest.matchers.equals.shouldBeEqual
import io.kotest.property.Arb
import io.kotest.property.arbitrary.element
import org.apache.logging.log4j.kotlin.KotlinLogger
import org.apache.logging.log4j.kotlin.logger

inline fun <reified T : EError> error(
    crossinline ctor: (maybeLogger: KotlinLogger?) -> T,
    selfie: LocaleSelfie,
) = funSpec {
    tags(Tags.Error)

    val singleArb = Arb.element(ctor(null))

    include(toString(arb = singleArb, selfie = selfie))

    test("Equal").config(tags = setOf(Tags.Equal)) {
        val first = ctor(null)
        val second = ctor(logger())

        first.shouldBeEqual(second)
    }

    include(json(arb = singleArb, fixture = { ctor(null) }, selfie = selfie))
}
