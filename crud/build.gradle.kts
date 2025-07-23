plugins {
    alias(libs.plugins.springCompiler)
    alias(libs.plugins.springBoot)
    id("java-library")
    id("java-test-fixtures")
}

dependencies {
    api(project(":auth"))

    api(libs.bundles.crud)

    // -- Testing --

    // ---- Fixtures ----

    testFixturesApi(libs.bundles.crudTest)
    testFixturesApi(testFixtures(project(":models")))
}

kotlin {
    compilerOptions {
        freeCompilerArgs.addAll("-Xjsr305=strict")
    }
}
