plugins {
    alias(libs.plugins.android.application)
}


android {
    namespace = "com.example.slowboat"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.slowboat"
        minSdk = 24
        targetSdk = 35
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

    /* Mapsforge dependencies MAP */
    implementation("com.github.mapsforge.mapsforge:mapsforge-core:0.27.0@jar")
    implementation("com.github.mapsforge.mapsforge:mapsforge-map:0.27.0@jar")
    implementation("com.github.mapsforge.mapsforge:mapsforge-map-reader:0.27.0@jar")
    implementation("com.github.mapsforge.mapsforge:mapsforge-themes:0.27.0@jar")
    implementation("com.github.mapsforge.mapsforge:mapsforge-map-android:0.27.0@jar")
    implementation("com.caverock:androidsvg:1.4")

    /* Mapsforge dependencies POI */
    implementation("com.github.mapsforge.mapsforge:mapsforge-core:0.27.0@jar")
    implementation("com.github.mapsforge.mapsforge:mapsforge-poi:0.27.0@jar")
    implementation("com.github.mapsforge.mapsforge:mapsforge-poi-android:0.27.0@jar")
}