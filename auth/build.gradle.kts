plugins {
    alias(libs.plugins.springCompiler)
    alias(libs.plugins.springBoot)
    id("java-library")
}

dependencies {
    api(project(":gateway")) {
        isTransitive = false
    }
    api(project(":models"))

    api(libs.bundles.auth)

    // -- Testing --

    testImplementation(libs.bundles.authTest)
    testImplementation(testFixtures(project(":models")))
}

kotlin {
    compilerOptions {
        freeCompilerArgs.addAll("-Xjsr305=strict")
    }
}
