plugins {
    id("com.android.application")
}

android {
    namespace = "app.magiccalc"
    compileSdk = 35

    defaultConfig {
        applicationId = "app.magiccalc"
        minSdk = 29          // Android 10 and newer
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            // Signs release builds with the debug key so they install by sideloading.
            // Replace with your own key before publishing anywhere.
            signingConfig = signingConfigs.getByName("debug")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}
