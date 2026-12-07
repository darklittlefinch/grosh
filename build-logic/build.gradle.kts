plugins {
    `kotlin-dsl`
}

dependencies {
    compileOnly(libs.android.gradle.plugin)
    implementation(libs.google.auth)
    implementation(libs.jackson.databind)
}

gradlePlugin {
    plugins {
        register("androidBuildTasks") {
            id = "dev.emoritz.grosh.android-build-tasks"
            implementationClass = "dev.emoritz.grosh.buildlogic.AndroidBuildTasksPlugin"
        }
    }
}
