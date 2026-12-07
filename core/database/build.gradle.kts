plugins {
    id("kilo.android.library")
}

android {
    namespace = "com.fiax.kilo.core.database"
}

dependencies {
    implementation(project(":core:model"))
}
