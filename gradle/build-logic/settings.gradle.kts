pluginManagement {
    repositories {
        // Google's mirror of Maven Central: Central answers 429 to shared CI and Renovate IPs.
        maven("https://maven-central.storage-download.googleapis.com/maven2/")
        gradlePluginPortal()
    }
}

rootProject.name = "plugins"

dependencyResolutionManagement { versionCatalogs { create("libs") { from(files("../libs.versions.toml")) } } }
