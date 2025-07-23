package com.medilabosolutions.frontend.components.daisyui.card

import kotlinx.html.FlowContent
import kotlinx.html.div
import kotlinx.html.h2

fun FlowContent.cardCenter(block: FlowContent.() -> Unit) =
    this.div(classes = "flex flex-1 h-screen justify-center items-center place-items-center") {
        div(classes = "card bg-base-100 w-96 place-items-center shadow-xl") {
            div(classes = "card-body") { block() }
        }
    }

fun FlowContent.cardTitle(name: String = "MediLabo Solutions") =
    this.h2(classes = "card-title bg-warning rounded flex items-center justify-center p-2") {
        +name
    }
