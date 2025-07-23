package com.medilabosolutions.frontend.components.daisyui.avatar

import kotlinx.html.FlowContent
import kotlinx.html.div

fun FlowContent.avatarImage(block: FlowContent.() -> Unit) = div(classes = "avatar") { div(classes = "rounded w-8") { block() } }
