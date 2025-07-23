package com.medilabosolutions.frontend.components.daisyui.dropdown

import com.medilabosolutions.frontend.components.daisyui.button.button
import kotlinx.html.FlowContent
import kotlinx.html.UL
import kotlinx.html.div
import kotlinx.html.li
import kotlinx.html.ul

fun FlowContent.dropdown(
    textButton: String,
    vararg blocks: UL.() -> Unit,
) = div(classes = "dropdown") {
    button { +textButton }
    ul(
        classes =
            "dropdown-content menu bg-base-100 rounded-box w-52 z-1 p-2 space-y-2 shadow-sm",
    ) {
        blocks.forEach { li { this@ul.it() } }
    }
}
