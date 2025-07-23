plugins {
    id("jacoco-report-aggregation")
    id("test-report-aggregation")
}

dependencies {
    implementation(project(":auth"))
    implementation(project(":crud"))
    implementation(project(":frontend"))
    implementation(project(":models"))
    implementation(project(":nosql"))
    implementation(project(":sql"))
    implementation(project(":utils"))
}
