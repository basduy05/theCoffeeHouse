// File: D:/BADUY/project1/theCoffeeHouse/app/build.gradle.kts

plugins {
    alias(libs.plugins.android.application) // 'apply false' KHÔNG có ở đây
    alias(libs.plugins.google.gms.google.services) // 'apply false' KHÔNG có ở đây
}

android {
    namespace = "com.example.thecoffeehouse"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.thecoffeehouse"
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
        // compilerArgs.add("-Xlint:deprecation")
    }
}

dependencies {
    implementation(platform("com.google.firebase:firebase-bom:33.1.2")) // Đúng

    implementation ("com.github.bumptech.glide:glide:4.12.0")
    annotationProcessor ("com.github.bumptech.glide:compiler:4.12.0")
    implementation("com.google.firebase:firebase-analytics")
    implementation("com.google.firebase:firebase-database-ktx") // Đúng, không có phiên bản

    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)
    implementation(libs.firebase.firestore)
    // implementation(libs.firebase.analytics) // Đã có ở trên, không cần khai báo qua libs nếu đã khai báo trực tiếp
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
}