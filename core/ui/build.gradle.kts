plugins {
    id("kilo.android.library.compose")
}

android {
    namespace = "com.fiax.kilo.core.ui"
}

dependencies {
    implementation(project(":core:designsystem"))
    implementation(project(":core:model"))
}
