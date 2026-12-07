plugins {
    id("kilo.android.library")
}

android {
    namespace = "com.fiax.kilo.core.data"
}

dependencies {
    implementation(project(":core:model"))
    implementation(project(":core:domain"))
    implementation(project(":core:database"))
    implementation(project(":core:network"))
}
