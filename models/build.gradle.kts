plugins {
    id("java-library")
    id("java-test-fixtures")
}

dependencies {
    api(project(":utils"))

    // -- Testing --

    // ---- Fixtures ----

    testFixturesApi(testFixtures(project(":utils")))
}
