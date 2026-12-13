plugins {
    id("kilo.android.library")
    id("kilo.android.hilt")
}

android {
    namespace = "com.fiax.kilo.core.database"
}

dependencies {
    implementation(project(":core:model"))
}
