rootProject.name = "toothpick-ksp"

include(":compiler")
include(":compiler-core")
include(":compiler-factory")
include(":compiler-memberinjector")
include(":compiler-test")

enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()

        maven("https://nexus.wildberries.ru/repository/android-releases/") {
            content {
                includeGroupByRegex("ru.mts.*")
                includeGroupByRegex("ru.wildberries.*")
                includeGroupByRegex("wildberries.*")
                includeGroupByRegex("ru.wibes.*")
                // Rule to take dependencies with -wb suffix from our nexus android-releases repository
                // dependencies can be forks with original group/module names. Every fork should have -wb suffix
                includeVersionByRegex(".*", ".*", ".*-wb")
                // Copy of https://gitlab.com/cromefire/detekt-gitlab-report
                includeGroup("com.gitlab.cromefire")
                includeGroup("com.github.stephanenicolas.toothpick.wb")
            }
        }
    }
}
