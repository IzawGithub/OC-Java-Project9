package com.medilabosolutions.frontend.components.daisyui.alert

import com.github.michaelbull.result.Result
import com.github.michaelbull.result.onFailure
import com.github.michaelbull.result.onSuccess
import com.medilabosolutions.errors.EError
import com.medilabosolutions.frontend.components.daisyui.avatar.avatarImage
import com.medilabosolutions.frontend.components.icons.HeroIcons
import kotlinx.html.FlowContent
import kotlinx.html.div
import kotlinx.html.img
import kotlinx.html.p
import kotlinx.html.role
import kotlinx.html.script
import kotlinx.html.unsafe
import kotlinx.serialization.json.Json

enum class Alert {
    Error,
    Info,
    Success,
    Warning,
}

fun FlowContent.alert(
    alert: Alert,
    classes: String? = null,
    block: FlowContent.() -> Unit,
) = this.div(classes = "alert alert-${alert.name.lowercase()} $classes") {
    role = "alert"
    avatarImage { img { src = HeroIcons.ExclamationTriangle.path() } }
    block()
}

fun FlowContent.maybeMedilaboAlert(maybeError: EError?) =
    let {
        if (maybeError != null) {
            div(classes = "flex flex-1 flex-col justify-center") {
                script {
                    unsafe {
                        +$$"""
                    let alertError = $${Json.encodeToString(maybeError)}
                     console.log(`Server error: \n${JSON.stringify(alertError, null, 4)}`)
                     """
                    }
                }
                alert(Alert.Warning, classes = "flex flex-col alert alert-warning") {
                    p { +"Oops! Something went wrong." }
                    avatarImage { img { src = HeroIcons.FaceFrown.path() } }
                }
            }
        }
    }

fun FlowContent.maybeMedilaboAlert(maybeError: String?) = maybeError?.let { maybeMedilaboAlert(Json.decodeFromString<EError>(it)) }

inline fun <reified Ok, reified Err : EError> Result<Ok, Err>.successOrAlert(
    block: FlowContent,
    okBlock: FlowContent.(ok: Ok) -> Unit,
) = this.onSuccess { block.okBlock(it) }.onFailure { block.maybeMedilaboAlert(it) }
