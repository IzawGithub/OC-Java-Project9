package com.medilabosolutions.errors

import kotlinx.serialization.EncodeDefault
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.encodeToJsonElement
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import com.medilabosolutions.utils.errors.EError as EErrorUtils

@Serializable
@OptIn(ExperimentalSerializationApi::class)
sealed class EError : EErrorUtils() {
    @EncodeDefault open val status: HttpStatus = HttpStatus.BAD_REQUEST

    fun toResponseEntity() = ResponseEntity.status(status).body(Json.encodeToJsonElement(this))
}
