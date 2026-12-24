plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.noc.clock"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.noc.clock"
        minSdk = 29
        targetSdk = 36
        versionCode = 1
        versionName = "0.1-preview"
    }
}
