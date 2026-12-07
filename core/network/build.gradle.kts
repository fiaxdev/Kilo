plugins {
    id("kilo.android.library")
}

android {
    namespace = "com.fiax.kilo.core.network"
}

dependencies {
    implementation(project(":core:model"))
}
