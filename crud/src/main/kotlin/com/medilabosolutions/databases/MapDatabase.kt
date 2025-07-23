package com.medilabosolutions.databases

import com.github.michaelbull.result.Err
import com.github.michaelbull.result.Ok
import com.github.michaelbull.result.flatMapEither
import com.github.michaelbull.result.map
import com.github.michaelbull.result.toResultOr
import com.medilabosolutions.errors.EErrorCrud
import com.medilabosolutions.models.IModel
import com.medilabosolutions.models.IModelNullable
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@OptIn(ExperimentalUuidApi::class)
internal class MapDatabase<
    Model : IModel<Model, ModelNullable>,
    ModelNullable : IModelNullable<ModelNullable, Model>,
> :
    IDatabase<MutableMap<Uuid, Model>, Model, ModelNullable> {
    override val connection: ConnectionDatabase =
        ConnectionDatabase("map", "map", null, null, null, null)
    override val db = mutableMapOf<Uuid, Model>()

    override suspend fun tryCreate(item: Model) =
        db[item.id]
            .toResultOr {}
            .flatMapEither(
                { Err(EErrorCrud.AlreadyExist(item.id, logger)) },
                { Ok(db.put(item.id, item).let { item }) },
            )

    override suspend fun readAll() = db.values.toList()

    override suspend fun tryRead(id: Uuid) = db[id].toResultOr { EErrorCrud.DoesNotExist(id, logger) }

    override suspend fun tryUpdate(
        old: Model,
        new: ModelNullable,
    ) = old.copyFromUpdatable(new).let { new ->
        db[new.id]
            // Probably does not happen but just in case
            .toResultOr { EErrorCrud.DoesNotExist(new.id, logger) }
            .map {
                db.put(it.id, new)
                new
            }
    }

    override suspend fun tryDelete(id: Uuid) = db[id].toResultOr { EErrorCrud.DoesNotExist(id, logger) }.map { db.remove(id)!! }
}
