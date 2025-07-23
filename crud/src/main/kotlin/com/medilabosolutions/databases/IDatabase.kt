package com.medilabosolutions.databases

import com.github.michaelbull.result.Result
import com.medilabosolutions.errors.EErrorCrud
import com.medilabosolutions.models.IModel
import com.medilabosolutions.models.IModelNullable
import com.medilabosolutions.repositories.Repository
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

/**
 * Generic implementation of
 * [CRUD operation](https://en.wikipedia.org/wiki/Create,_read,_update_and_delete), on a generic
 * item with an ID, stored in a generic database-like `T`.
 *
 * An example database is provided: [MapDatabase].
 */
@OptIn(ExperimentalUuidApi::class)
interface IDatabase<
    T,
    Model : IModel<Model, ModelNullable>,
    ModelNullable : IModelNullable<ModelNullable, Model>,
> {
    val connection: ConnectionDatabase
    val db: T
    val logger
        get() = Repository.LOGGER

    /** Try to create the given [item] in [db]. */
    suspend fun tryCreate(item: Model): Result<Model, EErrorCrud.AlreadyExist>

    /** Return a [List] of all the items stored in [db]. */
    suspend fun readAll(): List<Model>

    /** Try to read an item with [id] in [db]. */
    suspend fun tryRead(id: Uuid): Result<Model, EErrorCrud.DoesNotExist>

    /**
     * Try to update the [old] value in [db] with the [new].
     *
     * This work because the id is immutable.
     */
    suspend fun tryUpdate(
        old: Model,
        new: ModelNullable,
    ): Result<Model, EErrorCrud.DoesNotExist>

    /** Try to delete an item with [id] in [db]. */
    suspend fun tryDelete(id: Uuid): Result<Model, EErrorCrud.DoesNotExist>
}
