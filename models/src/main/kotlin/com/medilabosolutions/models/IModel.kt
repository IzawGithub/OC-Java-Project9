@file:OptIn(ExperimentalUuidApi::class)

package com.medilabosolutions.models

import kotlinx.datetime.Instant
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

/**
 * Generic implementation of a model that is savable to a database using an [Uuid].
 *
 * This model data should not be null unless waranted because of your model. If you want to update
 * the model using only *some* data, you should use [IModelNullable].
 *
 * This is a self-referential generic.
 *
 * ## Examples
 *
 * ```kt
 * data class Data(
 *     override val id: Uuid,
 *     val text: String,
 * ): IModel<Data, DataNullable> {
 *     override fun toUpdatable() =
 *         DataNullable(
 *             id,
 *             text
 *         )
 *     override fun copyFromUpdatable(nullableSelf: DataNullable) =
 *         copy(
 *             id,
 *             nullableSelf.text ?: text
 *         )
 * }
 *
 * data class DataNullable(
 *     override val id: Uuid,
 *     val text: String?,
 * ): IModelNullable<DataNullable, Data>
 * ```
 *
 * @see IModelNullable
 */
interface IModel<
    Self : IModel<Self, NullableSelf>,
    NullableSelf : IModelNullable<NullableSelf, Self>,
> {
    val id: Uuid
    val timestamp: Instant
    val lastUpdatedTimestamp: Instant

    /** Convert [Self] to [NullableSelf]. */
    fun toNullable(): NullableSelf

    /** Create a new [Self], from the current values, and [nullableSelf]. */
    fun copyFromUpdatable(nullableSelf: NullableSelf): Self
}

/**
 * Generic implementation of a nullable [IModel].
 *
 * This can be used to update only *some* of the data in a [IModel] without having to populate all
 * the non-nullable field.
 *
 * This is a self-referential generic.
 *
 * @see IModel
 */
interface IModelNullable<
    UpdatableSelf : IModelNullable<UpdatableSelf, Self>,
    Self : IModel<Self, UpdatableSelf>,
> {
    var id: Uuid
    var lastUpdatedTimestamp: Instant
}
