@file:OptIn(ExperimentalUuidApi::class)

package com.medilabosolutions.frontend.components.medilabo

import com.medilabosolutions.frontend.components.daisyui.avatar.avatarImage
import com.medilabosolutions.frontend.components.daisyui.badge.badgeOptional
import com.medilabosolutions.frontend.components.icons.HeroIcons
import com.medilabosolutions.models.Gender
import com.medilabosolutions.models.PhoneNumber
import com.medilabosolutions.models.Role
import com.medilabosolutions.models.User
import com.medilabosolutions.models.UserNullable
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
import kotlinx.html.li
import kotlinx.html.option
import kotlinx.html.p
import kotlinx.html.select
import kotlinx.html.ul
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.encodeToJsonElement
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import kotlin.uuid.ExperimentalUuidApi

fun FlowContent.fieldSurname(userNullable: UserNullable? = null) =
    let {
        label(classes = "label") {
            avatarImage { img { src = HeroIcons.User.path() } }
            +"Surname"
            if (userNullable?.surname != null) {
                badgeOptional()
            }
        }
        input(classes = "input") {
            type = InputType.text
            name = "surname"
            placeholder = userNullable?.surname ?: "Surname"
            required = userNullable?.let { false } ?: true
        }
    }

fun FlowContent.fieldName(userNullable: UserNullable? = null) =
    let {
        label(classes = "label") {
            +"Name"
            if (userNullable?.name != null) {
                badgeOptional()
            }
        }
        input(classes = "input") {
            type = InputType.text
            name = "name"
            placeholder = userNullable?.name ?: "Name"
            required = userNullable?.let { false } ?: true
        }
    }

fun FlowContent.fieldRole(userNullable: UserNullable? = null) =
    let {
        label(classes = "Label") {
            +"Role"
            if (userNullable?.role != null) {
                badgeOptional()
            }
        }
        if (userNullable != null) {
            input(classes = "input") {
                name = "role"
                placeholder = userNullable.role.toString()
                required = false
                disabled = userNullable.role?.let { it.ordinal > Role.Organizer.ordinal } ?: true
            }
        } else {
            input(classes = "input") {
                name = "role"
                value = Role.Patient.toString()
                required = true
                disabled = true
            }
            input(classes = "input") {
                type = InputType.hidden
                name = "role"
                value = Role.Patient.toString()
                required = true
            }
        }
    }

fun FlowContent.fieldPassword(userNullable: UserNullable? = null) =
    let {
        label(classes = "label") {
            avatarImage { img { src = HeroIcons.Key.path() } }
            +"Password"
            if (userNullable?.password != null) {
                badgeOptional()
            }
        }
        input(classes = "input") {
            type = InputType.password
            name = "password"
            placeholder = "Password"
            required = userNullable?.let { false } ?: true
        }
    }

fun FlowContent.fieldBirthday(userNullable: UserNullable? = null) =
    let {
        label(classes = "label") {
            avatarImage { img { src = HeroIcons.Cake.path() } }
            +"Birthday"
            if (userNullable?.birthday != null) {
                badgeOptional()
            }
        }
        input(classes = "input") {
            type = InputType.date
            name = "birthday"
            placeholder = userNullable?.birthday?.toString() ?: "Birthday"
            required = userNullable?.let { false } ?: true
        }
    }

fun FlowContent.fieldGender(userNullable: UserNullable? = null) =
    let {
        label(classes = "label") {
            +Gender::class.simpleName!!
            if (userNullable?.gender != null) {
                badgeOptional()
            }
        }
        div(classes = "flex justify-around") {
            div(classes = "space-x-2") {
                label {
                    htmlFor = "radio${Gender.Man}"
                    +Gender.Man.name
                }
                input(classes = "radio") {
                    type = InputType.radio
                    id = "radio${Gender.Man}"
                    name = "gender"
                    value = Gender.Man.name
                    required = userNullable?.let { false } ?: true
                    if (userNullable?.gender == Gender.Man) {
                        checked = true
                    }
                }
            }
            div(classes = "space-x-2") {
                label {
                    htmlFor = "radio${Gender.Woman}"
                    +Gender.Woman.name
                }
                input(classes = "radio") {
                    type = InputType.radio
                    id = "radio${Gender.Woman}"
                    name = "gender"
                    value = Gender.Woman.name
                    required = userNullable?.let { false } ?: true
                    if (userNullable?.gender == Gender.Woman) {
                        checked = true
                    }
                }
            }
        }
    }

fun FlowContent.fieldAddress(userNullable: UserNullable? = null) =
    let {
        label(classes = "label") {
            avatarImage { img { src = HeroIcons.Home.path() } }
            +"Address"
            badgeOptional()
        }
        input(classes = "input") {
            type = InputType.text
            name = "address"
            placeholder = userNullable?.address ?: "Address"
        }
    }

fun FlowContent.fieldPhoneNumber(userNullable: UserNullable? = null) =
    let {
        label(classes = "label") {
            avatarImage { img { src = HeroIcons.Phone.path() } }
            +PhoneNumber::class.simpleName!!
            badgeOptional()
        }
        input(classes = "input") {
            type = InputType.tel
            name = "phoneNumber"
            pattern = "^(\\d{3}-){2}\\d{4}$"
            placeholder = userNullable?.phoneNumber?.toString() ?: "111-222-3333"
        }
    }

fun FlowContent.formLoginUser(
    blockBegin: FIELDSET.() -> Unit,
    blockEnd: FIELDSET.() -> Unit,
) = fieldSet(
    classes = "fieldset bg-base-200 border-base-300 rounded-box w-xs border space-y-1 p-4",
) {
    legend(classes = "fieldset-legend") { +"User" }
    blockBegin()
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
    fieldPassword()
    blockEnd()
}

fun FlowContent.formUserAdd(
    userNullable: UserNullable? = null,
    blockBegin: FIELDSET.() -> Unit,
    blockEnd: FIELDSET.() -> Unit,
) = fieldSet(
    classes = "fieldset bg-base-200 border-base-300 rounded-box w-xs border space-y-1 p-4",
) {
    legend(classes = "fieldset-legend") { +"User" }
    blockBegin()
    fieldSurname(userNullable)
    fieldName(userNullable)
    fieldRole(userNullable)
    fieldPassword(userNullable)
    fieldBirthday(userNullable)
    fieldGender(userNullable)
    fieldAddress(userNullable)
    fieldPhoneNumber(userNullable)
    blockEnd()
}

fun FlowContent.formUserEdit(
    userNullable: UserNullable? = null,
    users: List<User>? = null,
    blockBegin: FIELDSET.() -> Unit,
    blockEnd: FIELDSET.() -> Unit,
) = formUserAdd(
    userNullable,
    {
        blockBegin()
        if ((userNullable?.role?.ordinal ?: Role.Patient.ordinal) <= Role.Organizer.ordinal) {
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
                users?.forEach {
                    option {
                        value = it.id.toString()
                        +"${it.surname} ${it.name} (${it.id})"
                    }
                }
            }
        }
    },
    blockEnd,
)

fun FlowContent.listUser(user: User) =
    ul(classes = "bg-base-100 list rounded-box shadow-md") {
        li(classes = "p-4 pb-2 text-xs opacity-60 tracking-wide") { +"My user" }
        Json.encodeToJsonElement(user).jsonObject.forEach { key, value ->
            li(classes = "list-row") {
                p { +key }
                p { +value.jsonPrimitive.content }
            }
        }
    }
