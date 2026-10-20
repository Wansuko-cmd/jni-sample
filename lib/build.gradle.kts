plugins {
    alias(libs.plugins.kotlin.jvm)
}

sourceSets.main {
    resources.srcDir("cpp/build")
}
