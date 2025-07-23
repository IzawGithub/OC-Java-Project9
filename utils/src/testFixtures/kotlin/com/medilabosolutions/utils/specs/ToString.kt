package com.medilabosolutions.utils.specs

import com.diffplug.selfie.coroutines.expectSelfie
import com.medilabosolutions.utils.LocaleSelfie
import com.medilabosolutions.utils.Tags
import io.kotest.common.ExperimentalKotest
import io.kotest.core.spec.style.funSpec
import io.kotest.property.Arb
import io.kotest.property.checkAll

@OptIn(ExperimentalKotest::class)
inline fun <reified T : Any> toString(
    arb: Arb<T>,
    selfie: LocaleSelfie,
) = funSpec {
    tags(Tags.ToString)

    context("ToString").config(tags = setOf(Tags.Log)) {
        checkAll(arb) { item ->
            expectSelfie(item.toString()).let {
                val name =
                    when (item) {
                        is Enum<*> -> item.name
                        else -> ""
                    }

                selfie.selfie(it, name)
            }
        }
    }
}
