plugins {
    alias(libs.plugins.kotlin.jvm) apply false
}

tasks.register<Delete>(name = "clean") {
    delete(rootProject.layout.buildDirectory)
}
