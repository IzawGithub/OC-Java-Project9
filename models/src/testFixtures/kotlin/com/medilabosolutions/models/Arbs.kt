package com.medilabosolutions.models

import com.medilabosolutions.utils.argon2
import com.medilabosolutions.utils.Argon2
import io.kotest.property.Arb
import io.kotest.property.arbitrary.arbitrary
import io.kotest.property.arbitrary.enum
import io.kotest.property.arbitrary.localDate
import io.kotest.property.arbitrary.orNull
import io.kotest.property.arbitrary.stringPattern
import io.kotest.property.arbitrary.uuid
import io.kotest.property.arbs.firstName
import io.kotest.property.arbs.geo.zipcodes
import io.kotest.property.arbs.lastName
import io.kotest.property.Exhaustive
import io.kotest.property.exhaustive.enum
import io.kotest.property.exhaustive.filterNot
import io.kotest.property.RandomSource
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.toKotlinUuid
import kotlin.uuid.Uuid
import kotlinx.datetime.Instant
import kotlinx.datetime.LocalDate
import kotlinx.datetime.toKotlinLocalDate

/** Create arbitrary [PhoneNumber] for testing. */
fun Arb.Companion.phoneNumber(): Arb<PhoneNumber> =
    object : Arb<PhoneNumber>() {
        val ARB = arbitrary { PhoneNumber(Arb.stringPattern("(\\d{3}-){2}\\d{4}").bind()) }

        override fun edgecase(rs: RandomSource) = null

        override fun sample(rs: RandomSource) = ARB.sample(rs)
    }

/** Create arbitrary [User] for testing. */
@OptIn(ExperimentalUuidApi::class)
fun Arb.Companion.user(
    id: Arb<Uuid>? = null,
    surname: Arb<String>? = null,
    name: Arb<String>? = null,
    role: Arb<Role>? = null,
    password: Arb<Argon2>? = null,
    birthday: Arb<LocalDate>? = null,
    gender: Arb<Gender>? = null,
    address: Arb<String>? = null,
    phoneNumber: Arb<PhoneNumber>? = null,
): Arb<User> =
    object : Arb<User>() {
        val ARB =
            arbitrary {
                User(
                    id = id?.bind() ?: Arb.uuid().bind().toKotlinUuid(),
                    surname = surname?.bind() ?: Arb.lastName().bind().name,
                    name = name?.bind() ?: Arb.firstName().bind().name,
                    role = role?.bind() ?: Arb.enum<Role>().bind(),
                    password = password?.bind() ?: Arb.argon2().bind(),
                    birthday = birthday?.bind() ?: Arb.localDate().bind().toKotlinLocalDate(),
                    gender = gender?.bind() ?: Arb.enum<Gender>().bind(),
                    address = address?.bind() ?: Arb.zipcodes().orNull().bind(),
                    phoneNumber = phoneNumber?.bind() ?: Arb.phoneNumber().orNull().bind(),
                    timestamp = Instant.fromEpochMilliseconds(0),
                )
            }

        override fun edgecase(rs: RandomSource) = null

        override fun sample(rs: RandomSource) = ARB.sample(rs)
    }

fun Arb.Companion.role(authorisation: Role): Arb<Role> =
    object : Arb<Role>() {
        val ARB = Exhaustive.enum<Role>().filterNot { it.ordinal <= authorisation.ordinal }.toArb()

        override fun edgecase(rs: RandomSource) = null

        override fun sample(rs: RandomSource) = ARB.sample(rs)
    }
