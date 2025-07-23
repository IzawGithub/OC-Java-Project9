package com.medilabosolutions.factories

import com.medilabosolutions.databases.ConnectionDatabase
import com.medilabosolutions.databases.MongoDatabase
import com.medilabosolutions.models.Consultation
import com.medilabosolutions.repositories.ConsultationRepository
import com.medilabosolutions.utils.DotEnv
import org.springframework.beans.factory.annotation.Qualifier
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

private fun ConnectionDatabase.Companion.mongoDb(
    name: String = DotEnv.env["DB_NAME"]!!,
    hostname: String = "mongodb",
    port: UInt = 27017u,
    username: String? = DotEnv.env["DB_USER"]!!,
    password: String? = DotEnv.env["DB_PASSWORD"]!!,
): ConnectionDatabase = ConnectionDatabase("mongodb", name, hostname, port, username, password, "?authSource=admin")

@Configuration
internal class ConsultationRepositoryNoSqlFactory {
    companion object {
        const val QUALIFIER_MONGODB = "ConsultationRepositoryMongoDb"
    }

    @Bean
    @Qualifier(QUALIFIER_MONGODB)
    internal fun mongodb() =
        ConnectionDatabase
            .mongoDb()
            .let { MongoDatabase(it, Consultation::class) }
            .let { ConsultationRepository(it) }
}
