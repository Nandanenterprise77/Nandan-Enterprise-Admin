plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "in.nandanenterprise.admin"
    compileSdk = 35

    defaultConfig {
        applicationId = "in.nandanenterprise.admin"
        minSdk = 23
        targetSdk = 35
        versionCode = 1
        versionName = "1.0.0"
    }
}
