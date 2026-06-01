plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.weatherforecastingapp"
    compileSdk {
        version = release(36) {
            minorApiLevel = 1
        }
    }

    defaultConfig {
        applicationId = "com.example.weatherforecastingapp"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}
dependencies {
    // Version Catalog dependencies (Keep these as they were)
    implementation(libs.activity.ktx)
    implementation(libs.appcompat)
    implementation(libs.constraintlayout)
    implementation(libs.material)

    // Fixed: Added quotes and proper colon separators for Picasso, and updated the version
    implementation("com.squareup.picasso:picasso:2.71828")

    // Fixed: Enclosed string dependency in quotes and updated Volley
    implementation("com.android.volley:volley:1.2.1")

    // Fixed: Enclosed string dependency in quotes and updated Play Services Location
    implementation("com.google.android.gms:play-services-location:21.3.0")

    // Testing dependencies (Version Catalog)
    testImplementation(libs.junit)
    androidTestImplementation(libs.espresso.core)
    androidTestImplementation(libs.ext.junit)
}