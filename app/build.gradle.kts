plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    id("org.jetbrains.kotlin.kapt")
    id("com.google.devtools.ksp")
    id("kotlin-kapt")
}

android {
    namespace = "com.example.notesapp"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.notesapp"
        minSdk = 26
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
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
         jvmTarget = "17"
    }

    buildFeatures{
        viewBinding = true
        dataBinding = true
    }
}

dependencies {

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.androidx.material3.android)
   implementation(libs.androidx.ui.desktop)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)

/*    implementation ("androidx.recyclerview:recyclerview:1.3.2")*/

    // -------------------- LIFECYCLE (MVVM) --------------------
     // required for annotation processing

    dependencies {
        // Kotlin
        implementation ("org.jetbrains.kotlin:kotlin-stdlib:2.3.0")

        // AndroidX Core
        implementation ("androidx.core:core-ktx:1.12.0")
      /*  implementation ("androidx.appcompat:appcompat:1.7.0")*/
        implementation ("com.google.android.material:material:1.11.0")
        implementation ("androidx.constraintlayout:constraintlayout:2.2.0")

        // Lifecycle & ViewModel + LiveData
        implementation ("androidx.lifecycle:lifecycle-viewmodel-ktx:2.10.0")
        implementation ("androidx.lifecycle:lifecycle-livedata-ktx:2.10.0")
        implementation ("androidx.lifecycle:lifecycle-runtime-ktx:2.10.0")

        // Room Database
        val room_version = "2.8.0"
        implementation("androidx.room:room-runtime:$room_version")
        implementation("androidx.room:room-ktx:${room_version}")
        implementation("androidx.room:room-ktx:${room_version}")
        kapt ("androidx.room:room-compiler:$room_version")

        // Coroutines (optional, for async DB calls)
        implementation ("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.7.3")
        implementation ("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3")

        // Testing
        testImplementation ("junit:junit:4.13.2")
        androidTestImplementation ("androidx.test.ext:junit:1.1.6")
        androidTestImplementation ("androidx.test.espresso:espresso-core:3.5.1")
    }
}




