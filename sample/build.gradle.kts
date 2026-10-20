plugins {
    alias(libs.plugins.kotlin.jvm)
    application
}

application {
    mainClass = "MainKt"
}

dependencies {
    implementation(projects.lib)
}
