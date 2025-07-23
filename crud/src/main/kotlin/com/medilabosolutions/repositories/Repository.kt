package com.medilabosolutions.repositories

import com.github.michaelbull.result.Err
import com.github.michaelbull.result.Ok
import com.github.michaelbull.result.Result
import com.github.michaelbull.result.flatMap
import com.github.michaelbull.result.map
import com.github.michaelbull.result.onSuccess
import com.medilabosolutions.databases.IDatabase
import com.medilabosolutions.errors.EError
import com.medilabosolutions.errors.EErrorCrud
import com.medilabosolutions.errors.EErrorSecurity
import com.medilabosolutions.models.IModel
import com.medilabosolutions.models.IModelNullable
import com.medilabosolutions.models.Role
import com.medilabosolutions.models.User
import org.apache.logging.log4j.kotlin.logger
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

/**
 * Generic repository of
 * [CRUD operation](https://en.wikipedia.org/wiki/Create,_read,_update_and_delete), on a generic
 * item with an ID, stored in a generic database.
 */
@OptIn(ExperimentalUuidApi::class)
sealed class Repository<
    Model : IModel<Model, ModelNullable>,
    ModelNullable : IModelNullable<ModelNullable, Model>,
    T,
    ImplDb : IDatabase<T, Model, ModelNullable>,
>(
    internal val db: ImplDb,
    internal val defaultPermission: Role = Role.Organizer,
) {
    companion object {
        internal val LOGGER = logger()
    }

    // -- Create --

    /**
     * Try to create the given [item], using permission from the given user.
     *
     * ## Errors
     * - [EErrorSecurity.Authorisation]: Authenticated user is not privileged enough.
     * - [EErrorCrud.AlreadyExist]: Given user already exist in the database.
     */
    open suspend fun tryCreate(
        authUser: User,
        item: Model,
    ): Result<Model, EError> =
        tryPermission(authUser, permissionTryCreate())
            .flatMap { db.tryCreate(item) }
            .onSuccess {
                tryCreateInfo(it)
                tryCreateDebug(it)
            }

    open fun permissionTryCreate() = defaultPermission

    // -- Read --

    /**
     * Try to return all the items in the repository, using permission from the given user.
     *
     * ## Errors
     * - [EErrorSecurity.Authorisation]: Authenticated user is not privileged enough.
     */
    open suspend fun tryReadAll(authUser: User): Result<List<Model>, EErrorSecurity.Authorisation> =
        tryPermission(authUser, permissionTryReadAll())
            .map { db.readAll() }
            .onSuccess { tryReadAllDebug(it) }

    open fun permissionTryReadAll() = defaultPermission

    /**
     * Try to return the item with the given [id], using permission from the given user.
     *
     * ## Errors
     * - [EErrorSecurity.Authorisation]: Authenticated user is not privileged enough.
     * - [EErrorCrud.DoesNotExist]: The item with the given id does not exist.
     */
    open suspend fun tryRead(
        authUser: User,
        id: Uuid,
    ): Result<Model, EError> =
        tryPermission(authUser, permissionTryRead())
            .flatMap { db.tryRead(id) }
            .onSuccess { tryReadDebug(it) }

    open fun permissionTryRead() = defaultPermission

    // -- Update --

    /**
     * Try to update the current [item], using permission from the given user.
     *
     * ## Errors
     * - [EErrorSecurity.Authorisation]: Authenticated user is not privileged enough.
     * - [EErrorCrud.DoesNotExist]: The item with the given id does not exist.
     */
    open suspend fun tryUpdate(
        authUser: User,
        item: ModelNullable,
    ): Result<Model, EError> =
        tryPermission(authUser, permissionTryUpdate())
            .flatMap { db.tryRead(item.id) }
            .onSuccess { tryUpdateDebug(it, item) }
            .flatMap { db.tryUpdate(it, item) }
            .onSuccess { tryUpdateInfo(it) }

    open fun permissionTryUpdate() = defaultPermission

    // -- Delete --

    /**
     * Try to delete the item with the given [id], using permission from the given user.
     *
     * ## Errors
     * - [EErrorSecurity.Authorisation]: Authenticated user is not privileged enough.
     * - [EErrorCrud.DoesNotExist]: The item with the given id does not exist.
     */
    open suspend fun tryDelete(
        authUser: User,
        id: Uuid,
    ): Result<Model, EError> =
        tryPermission(authUser, permissionTryDelete())
            .flatMap { db.tryRead(id) }
            .flatMap { db.tryDelete(it.id) }
            .onSuccess {
                tryDeleteInfo(it)
                tryDeleteDebug(it)
            }

    open fun permissionTryDelete() = defaultPermission

    protected fun tryPermission(
        user: User,
        role: Role,
    ): Result<Unit, EErrorSecurity.Authorisation> {
        if (user.role.ordinal > role.ordinal) {
            return Err(EErrorSecurity.Authorisation(role, user.role, LOGGER))
        }

        return Ok(Unit)
    }

    // -- Logs --

    // ---- Create ----

    protected fun tryCreateInfo(item: Model) =
        LOGGER.info {
            """
            Created new item.
                ID: '${item.id}'
            """.trimIndent()
        }

    protected fun tryCreateDebug(item: Model) = LOGGER.debug { "Created item data: '$item'" }

    // ---- Read ----

    protected fun tryReadDebug(item: Model) = LOGGER.debug { "Read item: '$item'" }

    protected fun tryReadAllDebug(items: List<Model>) = LOGGER.debug { "Read all items: '${items.joinToString("\n")}'" }

    // ---- Update ----

    protected fun tryUpdateInfo(item: Model) =
        LOGGER.info {
            """
            Updated data of item:
                ID: '${item.id}'
            """.trimIndent()
        }

    protected fun tryUpdateDebug(
        old: Model,
        new: ModelNullable,
    ) = LOGGER.debug {
        """
        Updated old item: '$old'
            New item: '$new'
        """.trimIndent()
    }

    // ---- Delete ----

    protected fun tryDeleteInfo(item: Model) =
        LOGGER.info {
            """
            Deleted item:
                ID: '${item.id}'
            """.trimIndent()
        }

    protected fun tryDeleteDebug(item: Model) = LOGGER.debug { "Deleted item: '$item'" }
}
