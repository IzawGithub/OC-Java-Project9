package com.medilabosolutions.factories

import com.medilabosolutions.databases.ConnectionDatabase
import com.medilabosolutions.databases.SqlDatabase
import com.medilabosolutions.models.UserAdmin
import com.medilabosolutions.models.user
import com.medilabosolutions.repositories.UserRepository
import com.medilabosolutions.utils.DotEnv
import io.r2dbc.postgresql.PostgresqlConnectionFactoryProvider
import kotlinx.coroutines.runBlocking
import org.komapper.core.dsl.Meta
import org.komapper.core.dsl.QueryDsl
import org.komapper.dialect.postgresql.r2dbc.PostgreSqlR2dbcDialect
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

private fun ConnectionDatabase.Companion.postgresql(
    dbName: String = DotEnv.env["DB_NAME"]!!,
    hostname: String = "postgresql",
    port: UInt = 5432u,
    username: String? = DotEnv.env["DB_USER"]!!,
    password: String? = DotEnv.env["DB_PASSWORD"]!!,
): ConnectionDatabase = ConnectionDatabase("r2dbc:postgresql", dbName, hostname, port, username, password, "")

@Configuration
internal class UserRepositorySqlFactory {
    companion object {
        const val QUALIFIER_POSTGRESQL = "UserRepositoryPostgresql"
    }

    @Bean(QUALIFIER_POSTGRESQL)
    internal fun postgresql() =
        ConnectionDatabase
            .postgresql()
            .let {
                SqlDatabase(
                    it,
                    Meta.user,
                    PostgresqlConnectionFactoryProvider(),
                    PostgreSqlR2dbcDialect(),
                )
            }
            .also { runBlocking {
                runCatching { it.db.runQuery { QueryDsl.create(Meta.user) } }
                runCatching { it.db.runQuery { QueryDsl.insert(Meta.user).single(UserAdmin.ADMIN) } }
                Unit
            } }
            .let { UserRepository(it) }
}
