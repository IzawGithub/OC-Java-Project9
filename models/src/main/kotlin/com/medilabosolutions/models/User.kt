@file:OptIn(ExperimentalUuidApi::class, ExperimentalSerializationApi::class)

package com.medilabosolutions.models

import com.medilabosolutions.utils.Argon2
import kotlinx.datetime.Clock
import kotlinx.datetime.Instant
import kotlinx.datetime.LocalDate
import kotlinx.serialization.EncodeDefault
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.Serializable
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@Serializable
data class User(
    override val id: Uuid = Uuid.random(),
    var surname: String,
    var name: String,
    var role: Role,
    var password: Argon2,
    var birthday: LocalDate,
    var gender: Gender,
    var address: String? = null,
    var phoneNumber: PhoneNumber? = null,
    @EncodeDefault override val timestamp: Instant = Clock.System.now(),
    @EncodeDefault override val lastUpdatedTimestamp: Instant = timestamp,
) : IModel<User, UserNullable> {
    override fun toNullable() = UserNullable(id, surname, name, role, password, birthday, gender, address, phoneNumber)

    override fun copyFromUpdatable(nullableSelf: UserNullable) =
        this.copy(
            id,
            nullableSelf.surname ?: surname,
            nullableSelf.name ?: name,
            nullableSelf.role ?: role,
            nullableSelf.password ?: password,
            nullableSelf.birthday ?: birthday,
            nullableSelf.gender ?: gender,
            nullableSelf.address ?: address,
            nullableSelf.phoneNumber ?: phoneNumber,
            timestamp,
            nullableSelf.lastUpdatedTimestamp,
        )
}

@Serializable
data class UserNullable(
    override var id: Uuid,
    var surname: String? = null,
    var name: String? = null,
    var role: Role? = null,
    var password: Argon2? = null,
    var birthday: LocalDate? = null,
    var gender: Gender? = null,
    var address: String? = null,
    var phoneNumber: PhoneNumber? = null,
    @EncodeDefault override var lastUpdatedTimestamp: Instant = Clock.System.now(),
) : IModelNullable<UserNullable, User>
