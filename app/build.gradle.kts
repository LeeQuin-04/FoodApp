plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.google.gms.google.services)
}

android {
    namespace = "com.example.foodapp"
    compileSdk {
        version = release(36) {
            minorApiLevel = 1
        }
    }

    defaultConfig {
        applicationId = "com.example.foodapp"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            optimization {
                enable = false
            }
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    buildFeatures {
        compose = true
    }
}

dependencies {
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.activity.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.compose.foundation.layout)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.material3)
    implementation(libs.firebase.database)
    implementation(libs.material)
    testImplementation(libs.junit)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
    debugImplementation(libs.androidx.compose.ui.tooling)

    implementation("io.coil-kt:coil-compose:2.2.2") //thư viện tải ảnh kotlin
    //bộ đôi thư viện tạo giao diện vuốt ngang
    implementation("com.google.accompanist:accompanist-pager-indicators:0.28.0")
    implementation("com.google.accompanist:accompanist-pager:0.28.0")

    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.7")//bổ sung các tiện ích liên quan đến vòng đời Activity/Fragmnet

    implementation("androidx.compose.runtime:runtime-livedata:x.x.x")//cho phép Compose quan sát LiveData

    implementation("com.github.bumptech.glide:glide:4.13.0")//thư viện tải ảnh

    implementation("com.google.code.gson:gson:2.10.1")//thư viện chuyển đổi qua lại giữa Object và JSON

    implementation("androidx.constraintlayout:constraintlayout-compose:1.1.0")//mang ConstrainLayout từ XML sang Compose

    implementation("androidx.compose.foundation:foundation:1.7.6")//thư viện nền tảng quan trọng của Compose
    implementation("androidx.datastore:datastore-preferences:1.1.1")// Jetpack DataStore
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3")// Coroutines (để chạy bất đồng bộ)
    implementation("androidx.lifecycle:lifecycle-runtime-compose:2.8.7")
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.8.7")
}