plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}
android {
    namespace = "com.lynx.alghaileecash"
    compileSdk = 34
    defaultConfig {
        applicationId = "com.lynx.alghaileecash"
        minSdk = 24
        targetSdk = 34
        versionCode = 68
        versionName = "6.8.0-AdminParity"
    }
    signingConfigs {
        create("release") {
            storeFile = file("alghaileecash.keystore")
            storePassword = "alghailee_cash_keystore_2026"
            keyAlias = "ag_key"
            keyPassword = "alghailee_cash_keystore_2026"
            enableV1Signing = true
            enableV2Signing = true
        }
    }
    buildTypes {
        debug { signingConfig = signingConfigs.getByName("release") }
        release {
            isMinifyEnabled = false
            signingConfig = signingConfigs.getByName("release")
        }
    }
    buildFeatures { viewBinding = true }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions { jvmTarget = "17" }
}
dependencies {
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.appcompat:appcompat:1.7.0")
    implementation("com.google.android.material:material:1.12.0")
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.8.1")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.4")
}
