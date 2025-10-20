// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false
    alias(libs.plugins.kotlin.compose) apply false
    alias(libs.plugins.android.library) apply false
}
tasks.register("cleanAll") {
    doLast {
        delete(rootProject.layout.buildDirectory)
        subprojects.forEach { delete(it.layout.buildDirectory) }
    }
}