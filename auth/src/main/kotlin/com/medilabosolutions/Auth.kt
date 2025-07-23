package com.medilabosolutions

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty
import org.springframework.boot.runApplication

@ConditionalOnProperty(Auth.CONDITIONAL)
@SpringBootApplication
internal class Auth {
    companion object {
        const val CONDITIONAL = "com.medilabosolutions.Auth"

        @JvmStatic
        fun main(args: Array<String>) {
            runApplication<Auth>(*args)
        }
    }
}
