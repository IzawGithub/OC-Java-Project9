package com.medilabosolutions.frontend.components.daisyui.button

import com.medilabosolutions.frontend.components.daisyui.Color
import com.medilabosolutions.frontend.components.daisyui.Size
import com.medilabosolutions.frontend.components.daisyui.intoHtmlClass
import kotlinx.html.A
import kotlinx.html.BUTTON
import kotlinx.html.FlowContent
import kotlinx.html.a
import kotlinx.html.button
import kotlinx.html.role

enum class Behavior {
    Active,
    Disabled,
}

enum class Modifier {
    Block,
    Circle,
    Square,
    Wide,
}

enum class Style {
    Dash,
    Ghost,
    Link,
    Outline,
    Soft,
}

private data class Button(
    val behavior: Behavior? = null,
    val classes: String? = null,
    val color: Color? = null,
    val modifier: Modifier? = null,
    val size: Size? = null,
    val styles: Set<Style> = setOf(),
) {
    fun button(
        self: FlowContent,
        block: BUTTON.() -> Unit,
    ) = self.button(classes = this.toString()) { block() }

    fun link(
        self: FlowContent,
        block: A.() -> Unit,
    ) = self.a(classes = this.toString()) {
        role = "button"
        block()
    }

    override fun toString() =
        """
        btn
        ${color.intoHtmlClass("btn")}
        ${modifier.intoHtmlClass("btn")}
        ${size.intoHtmlClass("btn")}
        ${styles.joinToString { " btn-${it.name.lowercase()}" }}
        ${behavior.intoHtmlClass(" btn")}
        ${classes?.let { " $it" } ?: ""}
        """.trimIndent()
            .replace("\n", "")
}

fun FlowContent.button(
    behavior: Behavior? = null,
    classes: String? = null,
    color: Color? = null,
    modifier: Modifier? = null,
    size: Size? = null,
    styles: Set<Style> = setOf(),
    block: BUTTON.() -> Unit,
) = Button(behavior, classes, color, modifier, size, styles).button(this, block)

fun FlowContent.linkButton(
    behavior: Behavior? = null,
    classes: String? = null,
    color: Color? = null,
    modifier: Modifier? = null,
    size: Size? = null,
    styles: Set<Style> = setOf(),
    block: A.() -> Unit,
) = Button(behavior, classes, color, modifier, size, styles).link(this, block)
