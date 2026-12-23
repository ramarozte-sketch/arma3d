plugins {
    id("com.android.application")
}

android {
    namespace = "com.rui.arma3d"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.rui.arma3d"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }
}