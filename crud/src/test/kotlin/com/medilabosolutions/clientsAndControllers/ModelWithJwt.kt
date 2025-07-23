package com.medilabosolutions.clientsAndControllers

import com.medilabosolutions.models.IModel
import com.medilabosolutions.models.IModelNullable
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken

internal data class ModelWithJwt<
    Model : IModel<Model, ModelNullable>,
    ModelNullable : IModelNullable<ModelNullable, Model>,
>(
    val model: Model,
    val jwt: JwtAuthenticationToken,
)
