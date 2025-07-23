package com.medilabosolutions.utils.specs

import com.diffplug.selfie.coroutines.expectSelfie
import com.medilabosolutions.utils.LocaleSelfie
import com.medilabosolutions.utils.Logs
import com.medilabosolutions.utils.Tags
import com.medilabosolutions.utils.nameTestWithParents
import io.kotest.common.ExperimentalKotest
import io.kotest.core.spec.style.funSpec
import io.kotest.matchers.equals.shouldBeEqual

@OptIn(ExperimentalKotest::class)
inline fun <reified T : Any> equal(
    crossinline fixture: () -> T,
    selfie: LocaleSelfie,
) = funSpec {
    tags(Tags.Equal)

    context("Equal") {
        context("Success").config(tags = setOf(Tags.Success)) {
            test(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                val logs = Logs<T>()

                val expected = fixture()
                val actual = fixture()

                expected.shouldBeEqual(actual)
                expectSelfie(logs.toString()).let { selfie.selfie(it) }
            }
        }
    }
}
