package com.medilabosolutions.models

import io.kotest.property.Arb
import io.kotest.property.Exhaustive
import io.kotest.property.arbitrary.enum
import io.kotest.property.exhaustive.enum
import io.kotest.property.exhaustive.filterNot

fun Arb.Companion.role(authorisation: Role): Arb<Role> =
    object : Arb<Role>() {
        val ARB = Exhaustive.enum<Role>().filterNot { it.ordinal <= authorisation.ordinal }.toArb()

        override fun edgecase(rs: RandomSource) = null

        override fun sample(rs: RandomSource) = ARB.sample(rs)
    }
