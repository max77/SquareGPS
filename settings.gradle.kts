pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "AndroidSkeleton"
include(":app")
include(":core:ui")
include(":core:navigation")
include(":feature:tracker_list")
include(":feature:tracker_details")
include(":feature:tracker_map")
include(":data:local")
include(":data:remote")
include(":data:repository")
include(":domain")
