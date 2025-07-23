import com.diffplug.gradle.spotless.SpotlessExtension
import com.diffplug.gradle.spotless.SpotlessPlugin

plugins {
    alias(libs.plugins.jvm) apply false
    alias(libs.plugins.serialization) apply false
    alias(libs.plugins.spotless) apply false
}

group = "com.medilabosolutions"
version = "indev"

subprojects {
    plugins.apply("org.jetbrains.kotlin.jvm")
    plugins.apply("org.jetbrains.kotlin.plugin.serialization")
    plugins.apply(SpotlessPlugin::class)
    plugins.apply(JacocoPlugin::class)

    // -- Unneeded dep --

    if (project.name != "gateway") {
        configurations.all {
            exclude(group = "ch.qos.logback", module = "logback-classic")
            exclude(group = "org.springframework.boot", module = "spring-boot-starter-logging")
            exclude(group = "org.springframework.boot", module = "spring-boot-starter-json")
            exclude(group = "org.springframework.boot", module = "spring-boot-starter-jackson")
        }
    }

    // -- Format & linting --

    configure<SpotlessExtension> {
        kotlin {
            targetExclude("**/_*.kt")

            ktfmt("0.56").kotlinlangStyle()
            ktlint("1.7.1")
        }
        kotlinGradle {
            ktfmt().kotlinlangStyle()
            ktlint()
        }
    }

    // -- Testing --

    tasks.withType<Test>().configureEach {
        useJUnitPlatform()
        finalizedBy(tasks.withType<JacocoReport>())

        environment(properties.filter { it.key == "selfie" })
        inputs.files(fileTree("src/test") {
            include("**/*.ss")
        })
    }
    tasks.getting(Test::class) {
        // KoTest specific, https://kotest.io/docs/framework/tags.html#gradle
        systemProperties = listOf("kotest.tags", "kotest.display", "kotest.extensions")
            .mapNotNull { key -> System.getProperty(key)?.let { key to it } }
            .toMap()
    }
    tasks.withType<JacocoReport> {
        dependsOn(tasks.withType<Test>())
    }
}
