plugins {
    `kotlin-dsl`
}

group = "com.fiax.kilo.buildlogic"

dependencies {
    compileOnly(libs.android.gradlePlugin)
    compileOnly(libs.kotlin.gradlePlugin)
    compileOnly(libs.compose.compiler.gradlePlugin)
    compileOnly(libs.hilt.gradlePlugin)
    compileOnly(libs.ksp.gradlePlugin)
}

gradlePlugin {
    plugins {
        register("androidApplication") {
            id = "kilo.android.application"
            implementationClass = "com.fiax.kilo.buildlogic.AndroidApplicationConventionPlugin"
        }
        register("androidLibrary") {
            id = "kilo.android.library"
            implementationClass = "com.fiax.kilo.buildlogic.AndroidLibraryConventionPlugin"
        }
        register("androidLibraryCompose") {
            id = "kilo.android.library.compose"
            implementationClass = "com.fiax.kilo.buildlogic.AndroidLibraryComposeConventionPlugin"
        }
        register("androidFeature") {
            id = "kilo.android.feature"
            implementationClass = "com.fiax.kilo.buildlogic.AndroidFeatureConventionPlugin"
        }
        register("jvmLibrary") {
            id = "kilo.jvm.library"
            implementationClass = "com.fiax.kilo.buildlogic.JvmLibraryConventionPlugin"
        }
        register("androidHilt") {
            id = "kilo.android.hilt"
            implementationClass = "com.fiax.kilo.buildlogic.AndroidHiltConventionPlugin"
        }
    }
}
