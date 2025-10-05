// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    alias(libs.plugins.android.application) apply false // 'apply false' rất quan trọng ở đây
    alias(libs.plugins.google.gms.google.services) apply false // 'apply false' rất quan trọng ở đây
}

// Bạn KHÔNG nên có khối 'pluginManagement' và 'dependencyResolutionManagement' ở đây
// nếu chúng đã có trong settings.gradle.kts.
// Và bạn cũng KHÔNG nên có khối 'allprojects' ở đây nếu đã dùng
// 'dependencyResolutionManagement' trong settings.gradle.kts.