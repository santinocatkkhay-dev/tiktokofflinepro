plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.tiktokofflinepro"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.tiktokofflinepro"
        minSdk = 23
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }
}
