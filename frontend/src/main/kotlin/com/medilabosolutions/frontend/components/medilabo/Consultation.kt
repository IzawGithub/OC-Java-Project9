package com.medilabosolutions.frontend.components.medilabo

import com.medilabosolutions.frontend.components.daisyui.avatar.avatarImage
import com.medilabosolutions.frontend.components.icons.HeroIcons
import com.medilabosolutions.models.Consultation
import com.medilabosolutions.models.Symptoms
import com.medilabosolutions.models.User
import kotlinx.html.FIELDSET
import kotlinx.html.FlowContent
import kotlinx.html.InputType
import kotlinx.html.div
import kotlinx.html.fieldSet
import kotlinx.html.id
import kotlinx.html.img
import kotlinx.html.input
import kotlinx.html.label
import kotlinx.html.legend
import kotlinx.html.option
import kotlinx.html.p
import kotlinx.html.select
import kotlinx.html.table
import kotlinx.html.tbody
import kotlinx.html.td
import kotlinx.html.textArea
import kotlinx.html.th
import kotlinx.html.thead
import kotlinx.html.tr
import kotlinx.html.unsafe
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.encodeToJsonElement
import kotlinx.serialization.json.jsonObject
import kotlin.uuid.ExperimentalUuidApi

fun FlowContent.tableConsultations(consultations: List<Consultation>) =
    let {
        if (consultations.isNotEmpty()) {
            div(classes = "border border-base-content/5 bg-base-100 overflow-x-auto rounded-box") {
                table(classes = "table table-zebra") {
                    thead {
                        tr { th { +"My consultations" } }
                        tr {
                            Json.encodeToJsonElement(consultations.first()).jsonObject.keys.forEach {
                                th { +it }
                            }
                        }
                    }
                    tbody {
                        consultations.forEach { consultation ->
                            tr {
                                Json.encodeToJsonElement(consultation).jsonObject.values.forEach {
                                    td { +it.toString() }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

fun FlowContent.fieldId() =
    let {
        label(classes = "label") {
            avatarImage { img { src = HeroIcons.Identification.path() } }
            +"Id"
        }
        input(classes = "input") {
            type = InputType.text
            this.name = "username"
            placeholder = "Id"
            required = true
        }
    }

fun FlowContent.fieldSymptoms(maybeConsultation: Consultation? = null) =
    let {
        label(classes = "label") { +"Symptoms" }
        textArea(classes = "input") {
            name = "symptoms"
            placeholder = maybeConsultation?.symptoms?.toString() ?: "Symptoms"
            required = maybeConsultation?.let { false } ?: true
        }
        p(classes = "label") {
            unsafe {
                +"Symptoms are: <br /> - ${Symptoms.entries.joinToString(separator = "<br />- ") { it.name }}"
            }
        }
    }

fun FlowContent.fieldNotes(maybeConsultation: Consultation? = null) =
    let {
        label(classes = "label") { +"Notes" }
        textArea(classes = "input") {
            name = "notes"
            placeholder = maybeConsultation?.notes?.toString() ?: "Notes"
            required = maybeConsultation?.let { false } ?: true
        }
    }

@OptIn(ExperimentalUuidApi::class)
fun FlowContent.formConsultation(
    consultations: List<Consultation>,
    users: List<User>,
    blockBegin: FIELDSET.() -> Unit,
    blockEnd: FIELDSET.() -> Unit,
) = fieldSet(
    classes = "fieldset bg-base-200 border-base-300 rounded-box w-xs border space-y-1 p-4",
) {
    legend(classes = "fieldset-legend") { +"Consultation" }
    blockBegin()
    if (consultations.isNotEmpty()) {
        label(classes = "label") {
            avatarImage { img { src = HeroIcons.Identification.path() } }
            +"Id"
        }
        select(classes = "select") {
            name = "id"
            required = true

            option {
                disabled = true
                selected = true
                +"Id"
            }
            consultations.forEach {
                option {
                    value = it.id.toString()
                    +"${it.id}"
                }
            }
        }
    }
    label(classes = "label") {
        avatarImage { img { src = HeroIcons.Identification.path() } }
        +"User id"
    }
    select(classes = "select") {
        name = "userId"
        required = true

        option {
            disabled = true
            selected = true
            +"Id"
        }
        users.forEach {
            option {
                value = it.id.toString()
                +"${it.surname} ${it.name} (${it.id})"
            }
        }
    }
    fieldSymptoms()
    fieldNotes()
    blockEnd()
}
