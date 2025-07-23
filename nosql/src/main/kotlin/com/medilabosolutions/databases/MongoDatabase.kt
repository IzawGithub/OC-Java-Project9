package com.medilabosolutions.databases

import com.github.michaelbull.result.map
import com.github.michaelbull.result.mapError
import com.github.michaelbull.result.onSuccess
import com.github.michaelbull.result.runCatching
import com.github.michaelbull.result.toResultOr
import com.medilabosolutions.errors.EErrorCrud
import com.medilabosolutions.models.IModel
import com.medilabosolutions.models.IModelNullable
import com.medilabosolutions.models.converters.Argon2Converter
import com.medilabosolutions.models.converters.PhoneNumberConverter
import com.medilabosolutions.models.converters.UuidConverter
import com.mongodb.ConnectionString
import com.mongodb.MongoClientSettings
import com.mongodb.MongoWriteException
import com.mongodb.client.model.Filters
import com.mongodb.client.model.IndexOptions
import com.mongodb.client.model.Indexes
import com.mongodb.kotlin.client.coroutine.MongoClient
import com.mongodb.kotlin.client.coroutine.MongoCollection
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.launch
import org.bson.codecs.configuration.CodecRegistries
import org.bson.codecs.configuration.CodecRegistries.fromCodecs
import org.bson.codecs.configuration.CodecRegistries.fromRegistries
import org.bson.codecs.kotlinx.KotlinSerializerCodecProvider
import kotlin.reflect.KClass
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@OptIn(ExperimentalUuidApi::class)
internal class MongoDatabase<
    Model : IModel<Model, ModelNullable>,
    ModelNullable : IModelNullable<ModelNullable, Model>,
>(
    override val connection: ConnectionDatabase,
    klass: KClass<Model>,
) : IDatabase<MongoCollection<Model>, Model, ModelNullable> {
    val client: MongoClient =
        {
            val codecs =
                fromRegistries(
                    CodecRegistries.fromProviders(KotlinSerializerCodecProvider()),
                    fromCodecs(Argon2Converter(), PhoneNumberConverter(), UuidConverter()),
                    MongoClientSettings.getDefaultCodecRegistry(),
                )

            MongoClientSettings
                .builder()
                .applyConnectionString(ConnectionString(connection.toString()))
                .codecRegistry(codecs)
                .build()
                .let { MongoClient.create(it) }
        }()
    override val db =
        client.getDatabase(connection.dbName).getCollection(klass.simpleName!!, klass.java)

    private val fieldId = IModel<Model, ModelNullable>::id.name

    init {
        CoroutineScope(Dispatchers.IO).launch {
            db.createIndex(Indexes.ascending(fieldId), IndexOptions().unique(true))
        }
    }

    // -- Overrides --

    override suspend fun tryCreate(item: Model) =
        client.startSession().let { tx ->
            tx.startTransaction()

            runCatching { db.insertOne(item) }
                .map { item }
                .onSuccess { tx.commitTransaction() }
                .mapError {
                    tx.abortTransaction()
                    when (it) {
                        is MongoWriteException -> EErrorCrud.AlreadyExist(item.id, logger)
                        // ¯\_(ツ)_/¯
                        else -> throw it
                    }
                }
        }

    override suspend fun readAll() = db.find().toList()

    override suspend fun tryRead(id: Uuid) =
        client.startSession().let { tx ->
            tx.startTransaction()

            db
                .find(Filters.eq(fieldId, id))
                .firstOrNull()
                .toResultOr {
                    tx.abortTransaction()
                    EErrorCrud.DoesNotExist(id, logger)
                }.onSuccess { tx.commitTransaction() }
        }

    override suspend fun tryUpdate(
        old: Model,
        new: ModelNullable,
    ) = client.startSession().let { tx ->
        tx.startTransaction()
        val new = old.copyFromUpdatable(new)
        runCatching { db.replaceOne(Filters.eq(fieldId, new.id), new) }
            .map { new }
            .onSuccess { tx.commitTransaction() }
            .mapError {
                tx.abortTransaction()
                when (it) {
                    is MongoWriteException -> EErrorCrud.DoesNotExist(new.id, logger)
                    else -> throw it
                }
            }
    }

    override suspend fun tryDelete(id: Uuid) =
        client.startSession().let { tx ->
            tx.startTransaction()

            db
                .findOneAndDelete(Filters.eq(fieldId, id))
                .toResultOr {
                    tx.abortTransaction()
                    EErrorCrud.DoesNotExist(id, logger)
                }.onSuccess { tx.commitTransaction() }
        }
}
