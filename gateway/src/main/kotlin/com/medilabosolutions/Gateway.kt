package com.medilabosolutions

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty
import org.springframework.boot.runApplication

object ServiceHostname {
    const val AUTH = "service-auth"
    const val CONSULTATION = "service-consultation"
    const val FRONTEND = "service-frontend"
    const val SYMPTOM = "service-symptom"
    const val USER = "service-user"
}

@ConditionalOnProperty(Gateway.CONDITIONAL)
@SpringBootApplication
internal class Gateway {
    companion object {
        const val CONDITIONAL = "com.medilabosolutions.Gateway"

        @JvmStatic
        fun main(args: Array<String>) {
            runApplication<Gateway>()
        }
    }
}
