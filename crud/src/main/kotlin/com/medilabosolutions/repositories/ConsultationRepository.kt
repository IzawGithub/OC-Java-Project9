package com.medilabosolutions.repositories

import com.github.michaelbull.result.map
import com.medilabosolutions.databases.IDatabase
import com.medilabosolutions.models.Consultation
import com.medilabosolutions.models.ConsultationNullable
import com.medilabosolutions.models.Role
import com.medilabosolutions.models.User
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@OptIn(ExperimentalUuidApi::class)
class ConsultationRepository<T, ImplDb : IDatabase<T, Consultation, ConsultationNullable>>(
    implDb: ImplDb,
) : Repository<Consultation, ConsultationNullable, T, ImplDb>(implDb, Role.Practitioner) {
    suspend fun tryReadAllFromUser(
        authUser: User,
        id: Uuid,
    ) = tryReadAll(authUser).map { it.filter { it.user.id == id } }

    suspend fun readAllFromCurrentUser(authUser: User) = db.readAll().filter { it.user.id == authUser.id }
}
