package com.medilabosolutions.models

import io.kotest.property.Arb
import io.kotest.property.arbitrary.arbitrary
import io.kotest.property.arbitrary.enum
import io.kotest.property.arbitrary.stringPattern
import io.kotest.property.Exhaustive
import io.kotest.property.exhaustive.enum
import io.kotest.property.exhaustive.filterNot
import io.kotest.property.RandomSource

/** Create arbitrary [PhoneNumber] for testing. */
fun Arb.Companion.phoneNumber(): Arb<PhoneNumber> =
    object : Arb<PhoneNumber>() {
        val ARB = arbitrary { PhoneNumber(Arb.stringPattern("(\\d{3}-){2}\\d{4}").bind()) }

        override fun edgecase(rs: RandomSource) = null

        override fun sample(rs: RandomSource) = ARB.sample(rs)
    }

fun Arb.Companion.role(authorisation: Role): Arb<Role> =
    object : Arb<Role>() {
        val ARB = Exhaustive.enum<Role>().filterNot { it.ordinal <= authorisation.ordinal }.toArb()

        override fun edgecase(rs: RandomSource) = null

        override fun sample(rs: RandomSource) = ARB.sample(rs)
    }
