plugins {
    // 1. Apply the Android Application plugin (Only once!)
    alias(libs.plugins.android.application)

    // 2. Apply the Google Services plugin (For Firebase)
    id("com.google.gms.google-services")
}

android {
    namespace = "com.example.ex_05"

    // 3. FIX: Set compileSdk to 36 as requested by the error message
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.ex_05"

        // 4. Min SDK can remain lower (24 or 29) to run on older phones
        minSdk = 24

        // 5. Target SDK must match compileSdk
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
    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)

    // Firebase
    implementation(platform("com.google.firebase:firebase-bom:33.7.0"))
    implementation("com.google.firebase:firebase-analytics")
    implementation("com.google.firebase:firebase-firestore")
}