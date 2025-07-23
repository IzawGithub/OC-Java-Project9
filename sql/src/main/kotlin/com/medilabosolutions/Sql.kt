package com.medilabosolutions

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty
import org.springframework.boot.runApplication

@ConditionalOnProperty(Sql.CONDITIONAL)
@SpringBootApplication
internal class Sql {
    companion object {
        const val CONDITIONAL = "com.medilabosolutions.Sql"

        @JvmStatic
        fun main(args: Array<String>) {
            runApplication<Sql>()
        }
    }
}
