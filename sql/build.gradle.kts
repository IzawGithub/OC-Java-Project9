plugins {
    alias(libs.plugins.springCompiler)
    alias(libs.plugins.springBoot)
    alias(libs.plugins.ksp)
}

dependencies {
    implementation(project(":crud"))
    implementation(libs.bundles.sql)

    // -- Database --

    platform(libs.koMapperPlatform).let {
        implementation(it)
        ksp(it)
    }
    ksp(libs.koMapperProcessor)

    // -- Testing --

    testImplementation(testFixtures(project(":crud")))
    testImplementation(libs.bundles.sqlTest)
}

kotlin {
    compilerOptions {
        freeCompilerArgs.addAll("-Xjsr305=strict", "-opt-in=kotlin.uuid.ExperimentalUuidApi")
    }
}

ksp { arg("komapper.alwaysQuote", "true") }
