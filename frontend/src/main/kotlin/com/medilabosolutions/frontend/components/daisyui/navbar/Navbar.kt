package com.medilabosolutions.frontend.components.daisyui.navbar

import com.medilabosolutions.frontend.components.daisyui.button.linkButton
import com.medilabosolutions.frontend.components.daisyui.card.cardTitle
import com.medilabosolutions.frontend.components.daisyui.dropdown.dropdown
import com.medilabosolutions.frontend.controllers.AuthController
import com.medilabosolutions.frontend.controllers.ConsultationController
import com.medilabosolutions.frontend.controllers.UserController
import kotlinx.html.FlowContent
import kotlinx.html.a
import kotlinx.html.div
import kotlinx.html.li
import kotlinx.html.ul

fun FlowContent.navbar(block: FlowContent.() -> Unit) =
    div(classes = "navbar bg-base-100 shadow-sm w-screen") {
        div(classes = "navbar-start") {
            a(classes = "btn btn-ghost -text-xl link link-hover") {
                href = "/"
                cardTitle()
            }
        }
        div(classes = "navbar-end") {
            ul(classes = "menu menu-horizontal space-x-8") {
                dropdown(
                    "User",
                    {
                        li {
                            linkButton {
                                href = "${UserController.ROUTE}${UserController.ROUTE_CREATE}"
                                +"Create"
                            }
                        }
                    },
                    {
                        li {
                            linkButton {
                                href = "${UserController.ROUTE}${UserController.ROUTE_EDIT}"
                                +"Edit"
                            }
                        }
                    },
                    {
                        li {
                            linkButton {
                                href = "${UserController.ROUTE}${UserController.ROUTE_DELETE}"
                                +"Delete"
                            }
                        }
                    },
                )
                dropdown(
                    "Consultation",
                    {
                        li {
                            linkButton {
                                href =
                                    "${ConsultationController.ROUTE}${ConsultationController.ROUTE_CREATE}"
                                +"Create"
                            }
                        }
                    },
                    {
                        li {
                            linkButton {
                                href =
                                    "${ConsultationController.ROUTE}${ConsultationController.ROUTE_EDIT}"
                                +"Edit"
                            }
                        }
                    },
                    {
                        li {
                            linkButton {
                                href =
                                    "${ConsultationController.ROUTE}${UserController.ROUTE_DELETE}"
                                +"Delete"
                            }
                        }
                    },
                )
                li {
                    linkButton {
                        href = "${AuthController.ROUTE}${AuthController.ROUTE_LOGOUT}"
                        +"Log out"
                    }
                }
            }
        }
    }
