package com.medilabosolutions

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty
import org.springframework.boot.runApplication

@ConditionalOnProperty(Symptom.CONDITIONAL)
@SpringBootApplication
internal class Symptom {
    companion object {
        const val CONDITIONAL = "com.medilabosolutions.Symptom"

        @JvmStatic
        fun main(args: Array<String>) {
            runApplication<Symptom>()
        }
    }
}
