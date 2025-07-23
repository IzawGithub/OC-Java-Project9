plugins {
    id("jacoco-report-aggregation")
    id("test-report-aggregation")
}

dependencies {
    implementation(project(":models"))
    implementation(project(":utils"))
}
