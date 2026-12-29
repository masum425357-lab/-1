plugins {
    id("com.android.application")
}

android {
    namespace = "com.masum.screenreader"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.masum.screenreader"
        minSdk = 26
        targetSdk = 36
        versionCode = 28
        versionName = "1.0.28"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
            signingConfig = signingConfigs.getByName("debug")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}
