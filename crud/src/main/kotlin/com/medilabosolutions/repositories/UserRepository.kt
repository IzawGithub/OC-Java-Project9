package com.medilabosolutions.repositories

import com.github.michaelbull.result.Err
import com.github.michaelbull.result.Ok
import com.github.michaelbull.result.flatMap
import com.github.michaelbull.result.getOrElse
import com.github.michaelbull.result.map
import com.github.michaelbull.result.onSuccess
import com.github.michaelbull.result.orElse
import com.medilabosolutions.databases.IDatabase
import com.medilabosolutions.errors.EErrorSecurity
import com.medilabosolutions.models.Role
import com.medilabosolutions.models.User
import com.medilabosolutions.models.UserNullable
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@OptIn(ExperimentalUuidApi::class)
class UserRepository<T, ImplDb : IDatabase<T, User, UserNullable>>(
    implDb: ImplDb,
) : Repository<User, UserNullable, T, ImplDb>(implDb) {
    override suspend fun tryCreate(
        authUser: User,
        item: User,
    ) = // Sanitize, make sure that a user with a low role cannot create another one with higher
        // role
        tryPermission(authUser, Role.Organizer)
            .map { item }
            .getOrElse { item.copy(role = Role.Patient) }
            .let { super.tryCreate(authUser, it) }

    override fun permissionTryCreate() = Role.Patient

    suspend fun tryReadCurrentUser(authUser: User) = db.tryRead(authUser.id).onSuccess { tryReadDebug(it) }

    override suspend fun tryUpdate(
        authUser: User,
        item: UserNullable,
    ) = // Sanitize, make sure we're not editing another user
        tryPermission(authUser, Role.Practitioner)
            .map { item }
            .getOrElse { item.copy(id = authUser.id, role = authUser.role) }
            .let { super.tryUpdate(authUser, it) }

    override fun permissionTryUpdate() = Role.Patient

    override suspend fun tryDelete(
        authUser: User,
        id: Uuid,
    ) = // Sanitize, make sure we can't delete other user
        tryPermission(authUser, Role.Organizer)
            .map { id }
            .orElse {
                if (authUser.id == id) {
                    Ok(id)
                } else {
                    Err(EErrorSecurity.Authorisation(authUser.role, Role.Organizer, LOGGER))
                }
            }.flatMap { super.tryDelete(authUser, id) }

    override fun permissionTryDelete() = Role.Patient
}
