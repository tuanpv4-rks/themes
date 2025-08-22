rootProject.name = "Android Compose Base"
include("app")
include(":core:data", ":core:domain", ":core:usecases", ":core:di")

pluginManagement { // https://kotlinlang.org/docs/whatsnew1820.html#configure-gradle-settings
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

// Example modules:
//include(":example:app", ":example:core:data", ":example:core:domain", ":example:core:usecases")
