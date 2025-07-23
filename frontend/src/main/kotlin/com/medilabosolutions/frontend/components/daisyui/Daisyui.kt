package com.medilabosolutions.frontend.components.daisyui

import com.github.michaelbull.result.getOrElse
import com.github.michaelbull.result.map
import com.github.michaelbull.result.toResultOr

internal fun <T : Enum<T>> T?.intoHtmlClass(prefix: String) = this.toResultOr {}.map { " $prefix-${it.name.lowercase()}" }.getOrElse { "" }
