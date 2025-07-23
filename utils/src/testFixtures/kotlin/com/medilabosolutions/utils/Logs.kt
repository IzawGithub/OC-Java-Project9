package com.medilabosolutions.utils

import org.apache.logging.log4j.Level
import org.apache.logging.log4j.LogManager
import org.apache.logging.log4j.core.Logger
import org.apache.logging.log4j.core.appender.WriterAppender
import org.apache.logging.log4j.core.layout.PatternLayout
import java.io.Closeable
import java.io.StringWriter
import kotlin.reflect.KClass
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

/** Capture all logs of a class. */
@OptIn(ExperimentalUuidApi::class)
class Logs<T : Any>(
    klass: KClass<T>,
) : Closeable {
    companion object {
        inline operator fun <reified T : Any> invoke() = Logs(T::class)
    }

    val logs: StringWriter = StringWriter()

    val appender: WriterAppender =
        WriterAppender
            .newBuilder()
            .setLayout(
                PatternLayout
                    .newBuilder()
                    .withPattern(
                        """
                        Logger: '%logger{36}'
                            Level: `%level`
                            Message: `%msg`

                        """.trimIndent(),
                    ).build(),
            ).setTarget(logs)
            .setName("${klass.qualifiedName}-${Uuid.random()}")
            .build()
            .also { it.start() }

    val logger: Logger =
        (LogManager.getLogger(klass.java.name) as Logger).also {
            it.addAppender(appender)
            it.isAdditive = false
        }

    init {
        // TODO: Doesn't work when we put it in the `also` block, why?
        logger.level = Level.TRACE
    }

    override fun toString(): String = logs.toString().trim()

    override fun close() {
        appender.stop()
        logger.removeAppender(appender)
    }
}
