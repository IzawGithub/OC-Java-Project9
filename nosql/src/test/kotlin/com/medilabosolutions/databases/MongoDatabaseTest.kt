package com.medilabosolutions.databases

import com.diffplug.selfie.StringSelfie
import com.medilabosolutions.models.FIXTURE_JOHN_DOE
import com.medilabosolutions.models.User
import com.medilabosolutions.models.user
import com.medilabosolutions.repositories.UserRepository
import com.medilabosolutions.specs.repository.repository
import com.medilabosolutions.utils.LocaleSelfie
import de.flapdoodle.embed.mongo.distribution.Version
import de.flapdoodle.embed.mongo.transitions.Mongod
import io.kotest.core.spec.style.FunSpec
import io.kotest.property.Arb
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

private class MongoDatabaseSelfie : LocaleSelfie {
    override suspend fun selfie(
        selfie: StringSelfie,
        name: String,
    ) = selfie.toMatchDisk(name).let {}
}

@OptIn(ExperimentalUuidApi::class)
class MongoDatabaseTest :
    FunSpec({
        val db =
            Mongod
                .instance()
                .start(Version.Main.PRODUCTION)
                .current()
                .serverAddress
                .let {
                    ConnectionDatabase(
                        "mongodb",
                        "db${Uuid.random()}",
                        it.host,
                        it.port.toUInt(),
                        null,
                        null,
                    )
                }.let { MongoDatabase(it, User::class) }

        val fixture = { User.FIXTURE_JOHN_DOE }

        include(
            repository(
                repository = UserRepository(db),
                arb = Arb.user(),
                fixture,
                selfie = MongoDatabaseSelfie(),
            ),
        )
    })
