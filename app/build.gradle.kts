plugins { id("com.android.application") }
android {
    namespace = "com.kwl360.nabd"
    compileSdk = 34
    defaultConfig {
        applicationId = "com.kwl360.nabd"
        minSdk = 21
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }
    signingConfigs {
        getByName("debug") {
            // مفتاح ثابت حتى تُثبَّت التحديثات فوق النسخة القديمة
            storeFile = file("keys/nabd-debug.keystore")
            storePassword = "android"
            keyAlias = "androiddebugkey"
            keyPassword = "android"
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}
dependencies {
    implementation("com.google.androidbrowserhelper:androidbrowserhelper:2.5.0")
}
