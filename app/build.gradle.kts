plugins {
    id("com.android.application") version "8.5.2"
    id("org.jetbrains.kotlin.android") version "1.9.24"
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

dependencies {
    implementation("androidx.appcompat:appcompat:1.4.1")
    constraints {
        implementation("org.jetbrains.kotlin:kotlin-stdlib:1.8.22") {
            because("alinha versoes do kotlin stdlib")
        }
    }
}

kotlin { jvmToolchain(17) }