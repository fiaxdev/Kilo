plugins {
    id("kilo.android.library")
    id("kilo.android.hilt")
}

android {
    namespace = "com.fiax.kilo.core.network"
}

dependencies {
    implementation(project(":core:model"))
}
