plugins {
    id("kilo.android.application")
}

android {
    namespace = "com.fiax.kilo"

    defaultConfig {
        applicationId = "com.fiax.kilo"
        versionCode = 1
        versionName = "1.0"
    }
}

dependencies {
    implementation(project(":core:model"))
    implementation(project(":core:domain"))
    implementation(project(":core:data"))
    implementation(project(":core:database"))
    implementation(project(":core:network"))
    implementation(project(":core:designsystem"))
    implementation(project(":core:ui"))
    implementation(project(":feature:log"))
    implementation(project(":feature:scan"))
    implementation(project(":feature:history"))
    implementation(project(":feature:targets"))
}
