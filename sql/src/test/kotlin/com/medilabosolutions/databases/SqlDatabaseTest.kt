package com.medilabosolutions.databases

import com.diffplug.selfie.StringSelfie
import com.medilabosolutions.models.FIXTURE_JOHN_DOE
import com.medilabosolutions.models.User
import com.medilabosolutions.models.user
import com.medilabosolutions.repositories.UserRepository
import com.medilabosolutions.specs.repository.repository
import com.medilabosolutions.utils.LocaleSelfie
import io.kotest.core.spec.style.FunSpec
import io.kotest.property.Arb
import io.r2dbc.h2.H2ConnectionFactoryProvider
import org.komapper.core.dsl.Meta
import org.komapper.core.dsl.QueryDsl
import org.komapper.dialect.h2.r2dbc.H2R2dbcDialect
import kotlin.uuid.Uuid

private class SqlDatabaseSelfie : LocaleSelfie {
    override suspend fun selfie(
        selfie: StringSelfie,
        name: String,
    ) = selfie.toMatchDisk(name).let {}
}

val ConnectionDatabase.Companion.h2
    get() =
        ConnectionDatabase(
            db = "r2dbc:h2:mem",
            dbName = "db${Uuid.random()}",
            hostname = null,
            port = null,
            username = null,
            password = null,
            options =
                ";MODE=PostgreSQL;DATABASE_TO_LOWER=TRUE;DEFAULT_NULL_ORDERING=HIGH;DB_CLOSE_DELAY=-1;LOCK_MODE=0;"
                    .trimIndent()
                    .replace("\n", ""),
        )

class SqlDatabaseTest :
    FunSpec({
        val db =
            SqlDatabase(
                ConnectionDatabase.h2,
                Meta.user,
                H2ConnectionFactoryProvider(),
                H2R2dbcDialect(),
            )

        beforeSpec { db.db.runQuery { QueryDsl.create(Meta.user) } }

        include(
            repository(
                repository = UserRepository(db),
                arb = Arb.user(),
                fixture = { User.FIXTURE_JOHN_DOE },
                selfie = SqlDatabaseSelfie(),
            ),
        )
    })
