plugins {
  id("com.android.application")
  id("org.jetbrains.kotlin.android")
}

val alprInternal = (System.getenv("ALPR_INTERNAL") ?: findProperty("alprInternal")?.toString()) in listOf("1", "true")

android {
  namespace = "app.parkr.alpr.example"
  compileSdk = 36

  defaultConfig {
    applicationId = "app.parkr.alpr.example"
    minSdk = 24
    targetSdk = 36
    versionCode = 1
    versionName = "1.0"
  }

  if (alprInternal) {
    buildFeatures.resValues = true
    defaultConfig.resValue("bool", "alpr_internal", "true")
  }

  compileOptions {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
  }
}

kotlin {
  jvmToolchain(17)
}

dependencies {
  implementation("app.parkr:alpr:0.5.1")
  implementation("androidx.activity:activity-ktx:1.10.1")
}
