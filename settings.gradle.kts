// The settings file is the entry point of every Gradle build.
// Its primary purpose is to define the subprojects.
// It is also used for some aspects of project-wide configuration, like managing plugins, dependencies, etc.
// https://docs.gradle.org/current/userguide/settings_file_basics.html

dependencyResolutionManagement {
    @Suppress("UnstableApiUsage")
    repositories {
        mavenCentral()
        mavenLocal()
    }

    versionCatalogs {}
}

// Learn more about structuring projects with Gradle - https://docs.gradle.org/current/userguide/multi_project_builds.html
rootProject.name = "9_Microservice"

include(":aggregate")
include(":auth")
include(":crud")
include(":frontend")
include(":gateway")
include(":models")
include(":nosql")
include(":sql")
include(":symptom")
include(":utils")
