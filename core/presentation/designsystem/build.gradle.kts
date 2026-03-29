plugins {
    alias(libs.plugins.smartsteps.android.library.compose)
}

android {
    namespace = "com.ssk.core.presentation.designsystem"
}

dependencies {
    implementation(libs.androidx.core.ktx)
    api(libs.androidx.compose.material3)
    debugImplementation(libs.androidx.compose.ui.tooling)
    implementation(libs.androidx.compose.ui.tooling.preview)
}
