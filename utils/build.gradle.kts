plugins {
    id("java-library")
    id("java-test-fixtures")
}

dependencies {
    // -- Kotlin specific --

    api(libs.bundles.kotlinxEcosystem)

    // -- Logging --

    api(libs.log4j)

    // -- Testing --

    // ---- Fixtures ----

    testFixturesApi(libs.bundles.kotlinxEcosystem)
    testFixturesApi(libs.bundles.koTest)
    testFixturesApi(libs.kotlinReflection)
    testFixturesApi(libs.selfie)
    testFixturesImplementation(libs.log4jTest)
    testFixturesApi(kotlin("test"))
}
