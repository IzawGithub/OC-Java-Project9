plugins {
    id("jacoco-report-aggregation")
    id("test-report-aggregation")
}

dependencies {
    implementation(project(":auth"))
    implementation(project(":crud"))
    implementation(project(":models"))
    implementation(project(":sql"))
    implementation(project(":utils"))
}
