plugins {
    alias(libs.plugins.springCompiler)
    alias(libs.plugins.springBoot)
}

dependencies {
    implementation(project(":crud"))
    implementation(libs.bundles.noSql)

    // -- Testing --

    testImplementation(libs.bundles.noSqlTest)
    testImplementation(testFixtures(project(":crud")))
}

kotlin {
    compilerOptions {
        freeCompilerArgs.addAll("-Xjsr305=strict")
    }
}
