plugins {
    alias(libs.plugins.springCompiler)
    alias(libs.plugins.springBoot)
}

dependencies {
    implementation(project(":models"))
    implementation(libs.bundles.gateway)
}

kotlin {
    compilerOptions {
        freeCompilerArgs.addAll("-Xjsr305=strict")
    }
}
