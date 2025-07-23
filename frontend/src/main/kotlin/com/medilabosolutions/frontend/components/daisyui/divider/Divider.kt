package com.medilabosolutions.frontend.components.daisyui.divider

import kotlinx.html.FlowContent
import kotlinx.html.div

fun FlowContent.dividerVertical(vararg items: FlowContent.() -> Unit) =
    this.div(classes = "flex w-full") {
        items.forEachIndexed { index, it ->
            div(classes = "card rounded-box grid h-20 flex-grow place-items-center") { it() }
            if (index != items.size - 1) {
                div(classes = "divider") {}
            }
        }
    }
