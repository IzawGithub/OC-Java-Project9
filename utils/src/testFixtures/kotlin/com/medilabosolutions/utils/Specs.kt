package com.medilabosolutions.utils

import com.diffplug.selfie.StringSelfie
import io.kotest.core.test.TestCase

/**
 * Define how to save a selfie.
 *
 * This is necessary because selfie need to have the metadata of the current test file. The `Spec`
 * file does not contain them, but if we call a function from the tests, we can get the necessary
 * data.
 *
 * To use, implement this interface like so:
 *
 * ## Examples
 *
 * ```kt
 * class MySelfie : LocaleSelfie {
 *     override suspend fun selfie(selfie: StringSelfie, name: String) = selfie.toMatchDisk(name).let{}
 * }
 * ```
 */
interface LocaleSelfie {
    suspend fun selfie(
        selfie: StringSelfie,
        name: String = "",
    )
}

private val REGEX = Regex("/(?:|\\(\\d+\\) )(\\w.*)$")

fun nameTestWithParents(testCase: TestCase): String =
    testCase.descriptor
        .path()
        .value
        .let { REGEX.find(it)!!.groupValues.last() }
        .replace(" -- ", " ")
        .lowercase()
        .replaceFirstChar { it.uppercase() }
