package com.medilabosolutions.frontend.controllers

import com.github.michaelbull.result.flatMap
import com.github.michaelbull.result.getOrElse
import com.github.michaelbull.result.map
import com.github.michaelbull.result.mapError
import com.github.michaelbull.result.toResultOr
import com.medilabosolutions.frontend.components.bodyMedilabo
import com.medilabosolutions.frontend.components.daisyui.Color
import com.medilabosolutions.frontend.components.daisyui.alert.maybeMedilaboAlert
import com.medilabosolutions.frontend.components.daisyui.alert.successOrAlert
import com.medilabosolutions.frontend.components.daisyui.avatar.avatarImage
import com.medilabosolutions.frontend.components.daisyui.button.button
import com.medilabosolutions.frontend.components.daisyui.navbar.navbar
import com.medilabosolutions.frontend.components.headMedilabo
import com.medilabosolutions.frontend.components.html
import com.medilabosolutions.frontend.components.icons.HeroIcons
import com.medilabosolutions.frontend.components.medilabo.formConsultation
import com.medilabosolutions.models.Consultation
import com.medilabosolutions.models.Symptoms
import com.medilabosolutions.models.intoConsultationUser
import com.medilabosolutions.services.clients.ConsultationClientService
import com.medilabosolutions.services.clients.UserClientService
import com.medilabosolutions.utils.authToJwt
import kotlinx.html.FormMethod
import kotlinx.html.fieldSet
import kotlinx.html.form
import kotlinx.html.img
import kotlinx.html.label
import kotlinx.html.legend
import kotlinx.html.option
import kotlinx.html.select
import kotlinx.serialization.KSerializer
import kotlinx.serialization.Serializable
import kotlinx.serialization.builtins.ListSerializer
import kotlinx.serialization.builtins.SetSerializer
import kotlinx.serialization.builtins.serializer
import kotlinx.serialization.descriptors.buildClassSerialDescriptor
import kotlinx.serialization.descriptors.element
import kotlinx.serialization.encoding.CompositeDecoder
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder
import kotlinx.serialization.encoding.decodeStructure
import kotlinx.serialization.encoding.encodeStructure
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.decodeFromJsonElement
import kotlinx.serialization.json.encodeToJsonElement
import org.springframework.security.oauth2.jwt.ReactiveJwtDecoder
import org.springframework.stereotype.Controller
import org.springframework.web.bind.annotation.CookieValue
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.ResponseBody
import org.springframework.web.reactive.result.view.Rendering
import org.springframework.web.server.ServerWebExchange
import org.springframework.web.server.awaitFormData
import java.net.URLEncoder
import java.nio.charset.StandardCharsets
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@Controller
@RequestMapping(ConsultationController.ROUTE)
@OptIn(ExperimentalUuidApi::class)
class ConsultationController(
    private val consultationClientService: ConsultationClientService,
    private val userClientService: UserClientService,
    private val jwtDecoder: ReactiveJwtDecoder,
) {
    companion object {
        const val ROUTE = "/consultation/"

        const val ROUTE_CREATE = "create/"
        const val ROUTE_EDIT = "edit/"
        const val ROUTE_DELETE = "delete/"
    }

    @Serializable(with = ConsultationDTOSerializer::class)
    private data class ConsultationDTO(
        val id: Uuid = Uuid.random(),
        val userId: Uuid,
        val symptoms: Set<Symptoms>,
        val notes: List<String>,
    )

    private object ConsultationDTOSerializer : KSerializer<ConsultationDTO> {
        override val descriptor =
            buildClassSerialDescriptor(ConsultationDTO::class.qualifiedName!!) {
                element<Uuid>("id")
                element<Uuid>("userId")
                element<Set<Symptoms>>("symptoms")
                element<List<String>>("notes")
            }

        override fun serialize(
            encoder: Encoder,
            value: ConsultationDTO,
        ) = encoder.encodeStructure(descriptor) {
            encodeSerializableElement(descriptor, 0, Uuid.serializer(), value.id)
            encodeSerializableElement(descriptor, 1, Uuid.serializer(), value.userId)
            encodeSerializableElement(
                descriptor,
                2,
                SetSerializer(Symptoms.serializer()),
                value.symptoms,
            )
            encodeSerializableElement(
                descriptor,
                3,
                ListSerializer(String.serializer()),
                value.notes,
            )
        }

        override fun deserialize(decoder: Decoder) =
            decoder.decodeStructure(descriptor) {
                var id: Uuid = Uuid.random()
                var userId: Uuid = Uuid.NIL
                var symptoms: Set<Symptoms> = setOf()
                var notes: List<String> = listOf()

                while (true) {
                    when (decodeElementIndex(descriptor)) {
                        0 -> id = decodeSerializableElement(descriptor, 0, Uuid.serializer())
                        1 -> userId = decodeSerializableElement(descriptor, 1, Uuid.serializer())
                        2 ->
                            symptoms =
                                decodeStringElement(descriptor, 2)
                                    .lines()
                                    .map { Symptoms.valueOf(it) }
                                    .toSortedSet()
                        3 -> notes = decodeStringElement(descriptor, 3).lines()
                        CompositeDecoder.DECODE_DONE -> break
                        else -> error("Error de/serialize ConsultationDTO")
                    }
                }

                ConsultationDTO(id, userId, symptoms, notes)
            }
    }

    @GetMapping(ROUTE_CREATE)
    @ResponseBody
    suspend fun createConsultation(
        @CookieValue(name = AuthController.JWT_COOKIE) stringJwt: String,
        @RequestParam(name = "error", required = false) maybeError: String?,
    ) = jwtDecoder.authToJwt(stringJwt).let { token ->
        userClientService
            .tryReadCurrentUser(token)
            .flatMap { user -> userClientService.tryReadAll(token).map { user to it } }
            .let {
                html {
                    headMedilabo {}
                    bodyMedilabo {
                        navbar {}
                        it.successOrAlert(this) { (user, users) ->
                            form(
                                classes = "flex flex-1 flex-col m-8 space-y-8 justify-center",
                            ) {
                                action = "./"
                                method = FormMethod.post
                                formConsultation(
                                    listOf(),
                                    users,
                                    blockBegin = { maybeMedilaboAlert(maybeError) },
                                ) {
                                    button(color = Color.Info) {
                                        avatarImage { img { src = HeroIcons.Plus.path() } }
                                        +"Create consultation"
                                    }
                                }
                            }
                        }
                    }
                }
            }
    }

    @PostMapping(ROUTE_CREATE)
    suspend fun postCreateConsultation(
        @CookieValue(name = AuthController.JWT_COOKIE) stringJwt: String,
        exchange: ServerWebExchange,
    ) = jwtDecoder.authToJwt(stringJwt).let { token ->
        exchange
            .awaitFormData()
            .mapValues { it.value.firstOrNull() }
            .filter { !it.value.isNullOrBlank() }
            .let { Json.encodeToJsonElement(it) }
            .let { Json.decodeFromJsonElement<ConsultationDTO>(it) }
            .let { dto ->
                userClientService
                    .tryRead(token, dto.userId)
                    .mapError { Json.encodeToString(it) }
                    .map { it.intoConsultationUser() }
                    .map {
                        Consultation(
                            id = dto.id,
                            user = it,
                            symptoms = dto.symptoms,
                            notes = dto.notes,
                        )
                    }
            }.flatMap { consultation ->
                consultationClientService
                    .tryCreate(token, consultation)
                    .mapError { Json.encodeToString(it) }
                    .map { "/" }
            }.getOrElse { "./?error=${URLEncoder.encode(it, StandardCharsets.UTF_8)}" }
            .let { Rendering.redirectTo(it).build() }
    }

    @GetMapping(ROUTE_EDIT)
    @ResponseBody
    suspend fun editConsultation(
        @CookieValue(name = AuthController.JWT_COOKIE) stringJwt: String,
        @RequestParam(name = "error", required = false) maybeError: String?,
    ) = jwtDecoder.authToJwt(stringJwt).let { token ->
        userClientService
            .tryReadCurrentUser(token)
            .flatMap { user -> userClientService.tryReadAll(token).map { user to it } }
            .flatMap { (user, users) ->
                consultationClientService.tryReadAll(token).map {
                    Triple(user, users, it)
                }
            }.let {
                html {
                    headMedilabo {}
                    bodyMedilabo {
                        navbar {}
                        it.successOrAlert(this) { (user, users, consultations) ->
                            form(
                                classes = "flex flex-1 flex-col m-8 space-y-8 justify-center",
                            ) {
                                action = "./"
                                method = FormMethod.post
                                formConsultation(
                                    consultations,
                                    users,
                                    { maybeMedilaboAlert(maybeError) },
                                ) {
                                    button(color = Color.Info) {
                                        avatarImage { img { src = HeroIcons.Pencil.path() } }
                                        +"Edit consultation"
                                    }
                                }
                            }
                        }
                    }
                }
            }
    }

    @PostMapping(ROUTE_EDIT)
    suspend fun postEditConsultation(
        @CookieValue(name = AuthController.JWT_COOKIE) stringJwt: String,
        exchange: ServerWebExchange,
    ) = jwtDecoder.authToJwt(stringJwt).let { token ->
        exchange
            .awaitFormData()
            .mapValues { it.value.firstOrNull() }
            .filter { !it.value.isNullOrBlank() }
            .let { Json.encodeToJsonElement(it) }
            .let { Json.decodeFromJsonElement<ConsultationDTO>(it) }
            .let { dto ->
                userClientService
                    .tryRead(token, dto.userId)
                    .mapError { Json.encodeToString(it) }
                    .map { it.intoConsultationUser() }
                    .map { Consultation(user = it, symptoms = dto.symptoms, notes = dto.notes) }
            }.flatMap { consultation ->
                consultationClientService
                    .tryUpdate(token, consultation.toNullable())
                    .mapError { Json.encodeToString(it) }
                    .map { "/" }
            }.getOrElse { "./?error=${URLEncoder.encode(it, StandardCharsets.UTF_8)}" }
            .let { Rendering.redirectTo(it).build() }
    }

    @GetMapping(ROUTE_DELETE)
    @ResponseBody
    suspend fun deleteConsultation(
        @CookieValue(name = AuthController.JWT_COOKIE) stringJwt: String,
        @RequestParam(name = "error", required = false) maybeError: String?,
    ) = jwtDecoder.authToJwt(stringJwt).let { token ->
        userClientService
            .tryReadCurrentUser(token)
            .flatMap { user -> consultationClientService.tryReadAll(token).map { user to it } }
            .let {
                html {
                    headMedilabo {}
                    bodyMedilabo {
                        navbar {}
                        it.successOrAlert(this) { (user, consultations) ->
                            form(
                                classes = "flex flex-1 flex-col m-8 space-y-8 justify-center",
                            ) {
                                action = "./"
                                method = FormMethod.post
                                fieldSet(
                                    classes =
                                        "fieldset bg-base-200 border-base-300 rounded-box w-xs border space-y-1 p-4",
                                ) {
                                    legend(classes = "fieldset-legend") { +"Consultation" }
                                    maybeMedilaboAlert(maybeError)

                                    label(classes = "label") {
                                        avatarImage {
                                            img { src = HeroIcons.Identification.path() }
                                        }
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

                                    button(color = Color.Error) {
                                        avatarImage { img { src = HeroIcons.Trash.path() } }
                                        +"Delete consultation"
                                    }
                                }
                            }
                        }
                    }
                }
            }
    }

    @PostMapping(ROUTE_DELETE)
    suspend fun postDeleteConsultation(
        @CookieValue(name = AuthController.JWT_COOKIE) stringJwt: String,
        exchange: ServerWebExchange,
    ) = jwtDecoder.authToJwt(stringJwt).let { token ->
        exchange
            .awaitFormData()
            .getFirst("id")
            .toResultOr { "" }
            .map { Uuid.parse(it) }
            .flatMap { id ->
                consultationClientService
                    .tryDelete(token, id)
                    .mapError { Json.encodeToString(it) }
                    .map { "/" }
            }.getOrElse { "./?error=${URLEncoder.encode(it, StandardCharsets.UTF_8)}" }
            .let { Rendering.redirectTo(it).build() }
    }
}
