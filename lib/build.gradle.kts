plugins {
    alias(libs.plugins.kotlin.jvm)
}

sourceSets.main {
    resources.srcDir("rs/target/release")
}
