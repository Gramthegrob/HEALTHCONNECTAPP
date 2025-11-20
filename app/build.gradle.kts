plugins {
    id 'com.android.application'
    id 'org.jetbrains.kotlin.android'
}


android {
    namespace 'com.example.healthconnectapp'
    compileSdk 34


    defaultConfig {
        applicationId 'com.example.healthconnectapp'
        minSdk 26
        targetSdk 34
        versionCode 1
        versionName '1.0'
    }


    compileOptions {
        sourceCompatibility JavaVersion.VERSION_17
                targetCompatibility JavaVersion.VERSION_17
    }


    kotlinOptions {
        jvmTarget = '17'
    }


    buildFeatures {
        compose true
    }


    composeOptions {
        kotlinCompilerExtensionVersion '1.6.0'
    }
}


repositories {
    google()
    mavenCentral()
}


dependencies {
    implementation 'androidx.core:core-ktx:1.12.0'
    implementation 'androidx.appcompat:appcompat:1.6.1'


// Jetpack Compose
    implementation 'androidx.activity:activity-compose:1.9.0'
    implementation 'androidx.compose.ui:ui:1.6.0'
    implementation 'androidx.compose.material3:material3:1.2.0'


// Lifecycle
    implementation 'androidx.lifecycle:lifecycle-runtime-ktx:2.7.0'


// Health Connect
    implementation 'androidx.health.connect:connect-client:1.1.0-alpha06'


// Coroutines
    implementation 'org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3'
}