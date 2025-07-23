package com.medilabosolutions

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty
import org.springframework.boot.runApplication

@ConditionalOnProperty(NoSql.CONDITIONAL)
@SpringBootApplication
internal class NoSql {
    companion object {
        const val CONDITIONAL = "com.medilabosolutions.NoSql"

        @JvmStatic
        fun main(args: Array<String>) {
            runApplication<NoSql>()
        }
    }
}
