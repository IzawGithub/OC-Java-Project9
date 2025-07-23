package com.medilabosolutions.databases

import com.github.michaelbull.result.mapError
import com.github.michaelbull.result.onFailure
import com.github.michaelbull.result.runCatching
import com.github.michaelbull.result.toResultOr
import com.medilabosolutions.errors.EErrorCrud
import com.medilabosolutions.models.IModel
import com.medilabosolutions.models.IModelNullable
import io.r2dbc.spi.ConnectionFactoryOptions
import io.r2dbc.spi.ConnectionFactoryProvider
import org.komapper.core.dsl.QueryDsl
import org.komapper.core.dsl.metamodel.EntityMetamodel
import org.komapper.core.dsl.metamodel.PropertyMetamodel
import org.komapper.core.dsl.query.singleOrNull
import org.komapper.r2dbc.DefaultR2dbcDatabaseConfig
import org.komapper.r2dbc.R2dbcDatabase
import org.komapper.r2dbc.R2dbcDialect
import org.komapper.r2dbc.R2dbcSession
import org.komapper.tx.r2dbc.R2dbcTransactionSession
import kotlin.uuid.Uuid

private typealias PropertyId<Model> = PropertyMetamodel<Model, Uuid, *>

internal class SqlDatabase<
    Model : IModel<Model, ModelNullable>,
    ModelNullable : IModelNullable<ModelNullable, Model>,
    ModelSql : EntityMetamodel<Model, Uuid, ModelSql>,
>(
    override val connection: ConnectionDatabase,
    private val model: ModelSql,
    connectionFactoryProvider: ConnectionFactoryProvider,
    dialect: R2dbcDialect,
) : IDatabase<R2dbcDatabase, Model, ModelNullable> {
    override val db =
        connection.connect {
            ConnectionFactoryOptions
                .parse(this.toString())
                .let { connectionFactoryProvider.create(it) }
                .let {
                    object : DefaultR2dbcDatabaseConfig(it, dialect) {
                        override val session: R2dbcSession by lazy {
                            R2dbcTransactionSession(connectionFactory, loggerFacade)
                        }
                    }
                }.let { R2dbcDatabase(it) }
        }

    // -- Overrides --

    override suspend fun tryCreate(item: Model) =
        db.withTransaction { tx ->
            runCatching { db.runQuery { QueryDsl.insert(model).single(item) } }
                .mapError {
                    tx.setRollbackOnly()
                    EErrorCrud.AlreadyExist(item.id, logger)
                }
        }

    override suspend fun readAll() = db.runQuery { QueryDsl.from(model).orderBy(model.idProperties().first()) }

    override suspend fun tryRead(id: Uuid) =
        db.withTransaction { tx ->
            db
                .runQuery {
                    QueryDsl
                        .from(model)
                        .where { model.idProperties().first() as PropertyId<Model> eq id }
                        .singleOrNull()
                }.toResultOr { EErrorCrud.DoesNotExist(id, logger) }
                .onFailure { tx.setRollbackOnly() }
        }

    override suspend fun tryUpdate(
        old: Model,
        new: ModelNullable,
    ) = old.copyFromUpdatable(new).let {
        db.withTransaction { tx ->
            db
                .runQuery { QueryDsl.update(model).single(it) }
                .toResultOr { EErrorCrud.DoesNotExist(it.id, logger) }
                .onFailure { tx.setRollbackOnly() }
        }
    }

    override suspend fun tryDelete(id: Uuid) =
        db.withTransaction { tx ->
            db
                .runQuery {
                    QueryDsl
                        .delete(model)
                        .where { model.idProperties().first() as PropertyId<Model> eq id }
                        .returning()
                }.let { it.firstOrNull().toResultOr { EErrorCrud.DoesNotExist(id, logger) } }
                .onFailure { tx.setRollbackOnly() }
        }
}
