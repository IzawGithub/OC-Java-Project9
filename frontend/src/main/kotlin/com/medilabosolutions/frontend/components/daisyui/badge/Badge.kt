package com.medilabosolutions.frontend.components.daisyui.badge

import kotlinx.html.FlowContent
import kotlinx.html.p

class Badge

fun FlowContent.badgeOptional() = p(classes = "badge badge-neutral badge-xs grow-0 px-4") { +"Optional" }
