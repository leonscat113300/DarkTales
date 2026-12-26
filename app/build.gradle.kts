plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

// apkLang=fa | en  ->  two separate language APKs
val apkLang = (project.findProperty("apkLang") as String?) ?: "fa"

android {
    namespace = "com.darktales.app"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.darktales.app"
        minSdk = 24
        targetSdk = 34
        versionCode = 18
        versionName = "10.0.0"

        buildConfigField("String", "DEFAULT_LANG", "\"$apkLang\"")
        if (apkLang == "en") {
            resValue("string", "app_name", "Stories Based on True Events")
        } else {
            resValue("string", "app_name", "داستانهایی بر اساس واقعیت")
        }
    }

    buildFeatures {
        compose = true
        buildConfig = true
    }

    signingConfigs {
        create("release") {
            storeFile = file("../signing/darktales-release.keystore")
            storePassword = "darktales2025"
            keyAlias = "darktales"
            keyPassword = "darktales2025"
        }
    }

    // v4.0.0: each APK ships ONLY its own language's text assets (fa-only / en-only)
    sourceSets {
        getByName("main") {
            assets.srcDir(if (apkLang == "en") "src/enLang/assets" else "src/faLang/assets")
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
            signingConfig = signingConfigs.getByName("release")
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }
    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.14"
    }
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
}

// Pure-Kotlin project: there are no .java sources, so the javac tasks
// (and their jlink-based androidJdkImage transform) are not needed.
tasks.configureEach {
    if (name.endsWith("JavaWithJavac")) {
        enabled = false
    }
}

dependencies {
    val composeBom = platform("androidx.compose:compose-bom:2024.06.00")
    implementation(composeBom)
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.appcompat:appcompat:1.6.1")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.3")
    implementation("androidx.activity:activity-compose:1.9.0")
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-graphics")
    implementation("androidx.compose.foundation:foundation")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.material:material-icons-extended")
}
