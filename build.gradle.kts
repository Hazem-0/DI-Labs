// Top-level build.gradle.kts
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false
    alias(libs.plugins.kotlin.compose) apply false
    id("com.google.devtools.ksp") version "2.1.10-1.0.31" apply false  // ✅ matches Kotlin 2.1.10
    id("com.google.dagger.hilt.android") version "2.51.1" apply false
}
