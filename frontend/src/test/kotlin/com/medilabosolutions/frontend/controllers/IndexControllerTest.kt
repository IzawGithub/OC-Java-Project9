package com.medilabosolutions.frontend.controllers

import com.diffplug.selfie.coroutines.expectSelfie
import com.medilabosolutions.JWT_FIXTURE
import com.medilabosolutions.utils.Tags
import com.medilabosolutions.utils.nameTestWithParents
import io.kotest.common.ExperimentalKotest
import io.kotest.core.spec.style.FunSpec
import org.springframework.web.reactive.result.view.RedirectView

@OptIn(ExperimentalKotest::class)
class IndexControllerTest :
    FunSpec({
        context("Index") {
            context("Success").config(tags = setOf(Tags.Success)) {
                context("Auth redirect to user") {
                    test(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                        val indexController = IndexController()
                        val actual =
                            (indexController.index(JWT_FIXTURE.toString()).view() as RedirectView)
                                .url!!

                        expectSelfie(actual).toBe("/user/")
                    }
                }
                context("No auth redirect to auth") {
                    test(nameTestWithParents(this.testCase)).config(tags = setOf(Tags.Log)) {
                        val indexController = IndexController()
                        val actual = (indexController.index(null).view() as RedirectView).url!!

                        expectSelfie(actual).toBe("/auth/")
                    }
                }
            }
        }
    })
