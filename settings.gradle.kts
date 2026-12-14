import org.gradle.api.internal.FeaturePreviews

pluginManagement {
    // A literal: Gradle runs this block before rootProject.name is set.
    includeBuild("gradle/build-logic") { name = "compress4j-build-logic" }
    repositories {
        // Google's mirror of Maven Central: Central answers 429 to shared CI and Renovate IPs.
        maven("https://maven-central.storage-download.googleapis.com/maven2/")
        gradlePluginPortal()
    }
}

plugins {
    id("build-health")
    id("git-hooks")
    id("gradle-develocity")
    id("foojay-resolver-convention")
}

rootProject.name = "compress4j"

enableFeaturePreview(FeaturePreviews.Feature.TYPESAFE_PROJECT_ACCESSORS.name)

develocity {
    buildScan {
        termsOfUseUrl = "https://gradle.com/terms-of-service"
        termsOfUseAgree = "yes"
    }
}
