package com.medilabosolutions

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty
import org.springframework.boot.runApplication

@ConditionalOnProperty(Frontend.CONDITIONAL)
@SpringBootApplication
internal class Frontend {
    companion object {
        const val CONDITIONAL = "com.medilabosolutions.Frontend"

        @JvmStatic
        fun main(args: Array<String>) {
            runApplication<Frontend>()
        }
    }
}
