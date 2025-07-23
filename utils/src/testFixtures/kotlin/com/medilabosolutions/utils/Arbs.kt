package com.medilabosolutions.utils

import io.kotest.property.Arb
import io.kotest.property.RandomSource
import io.kotest.property.arbitrary.arbitrary
import io.kotest.property.arbitrary.stringPattern
import kotlinx.serialization.json.JsonPrimitive

/** Create arbitrary [JsonPrimitive] constructed from a [String] for testing. */
fun Arb.Companion.jsonString(): Arb<JsonPrimitive> =
    object : Arb<JsonPrimitive>() {
        val ARB = arbitrary { JsonPrimitive(Arb.stringPattern("[^\\\\]*").bind()) }

        override fun edgecase(rs: RandomSource) = JsonPrimitive("")

        override fun sample(rs: RandomSource) = ARB.sample(rs)
    }
