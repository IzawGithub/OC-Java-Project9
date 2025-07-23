package com.medilabosolutions.utils

import com.github.michaelbull.result.Result
import com.github.michaelbull.result.getOrElse
import com.github.michaelbull.result.map
import com.medilabosolutions.errors.EError
import com.medilabosolutions.models.IModel
import com.medilabosolutions.models.IModelNullable
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.encodeToJsonElement
import org.springframework.http.ResponseEntity

fun <
    Model : IModel<Model, ModelNullable>,
    ModelNullable : IModelNullable<ModelNullable, Model>,
> Result<Model, EError>.intoResponseEntity() =
    this.map { ResponseEntity.ok(it) }.getOrElse { it.toResponseEntity() }

inline fun <
    reified Model : IModel<Model, ModelNullable>,
    ModelNullable : IModelNullable<ModelNullable, Model>,
> Result<List<Model>, EError>.intoListResponseEntity() =
    this.map { ResponseEntity.ok(Json.encodeToJsonElement(it)) }.getOrElse { it.toResponseEntity() }
