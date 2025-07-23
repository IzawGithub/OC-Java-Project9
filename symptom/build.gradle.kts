plugins {
    alias(libs.plugins.springCompiler)
    alias(libs.plugins.springBoot)
}

dependencies {
    implementation(project(":crud"))
}

kotlin { compilerOptions { freeCompilerArgs.addAll("-Xjsr305=strict") } }
