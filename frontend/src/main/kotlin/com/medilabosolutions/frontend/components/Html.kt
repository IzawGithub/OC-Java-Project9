@file:Suppress("ktlint:standard:no-wildcard-imports")

package com.medilabosolutions.frontend.components

import kotlinx.html.*
import kotlinx.html.dom.createHTMLDocument
import kotlinx.html.dom.serialize

fun html(block: HTML.() -> Unit) =
    createHTMLDocument()
        .html {
            classes = setOf("h-dvh")
            attributes["data-theme"] = "light"
            block()
        }.serialize(true)

fun HTML.headMedilabo(block: HEAD.() -> Unit) =
    this.head {
        meta { charset = "UTF-8" }
        meta {
            name = "viewport"
            content = "width-device-width, initial-scale=1.0"
        }
        title { +"MediLabo Solution" }
        link {
            href = "/css/daisyui.min.css"
            rel = "stylesheet"
            type = "text/css"
        }
        script { src = "/js/tailwind.min.js" }

        block()
    }

fun HTML.bodyMedilabo(
    center: Boolean = true,
    block: BODY.() -> Unit,
) = "flex flex-1 flex-col h-screen w-screen items-center place-items-center"
    .let {
        if (center) {
            "$it justify-center"
        } else {
            it
        }
    }.let {
        body(classes = it) {
            id = "root"
            block()
        }
    }
