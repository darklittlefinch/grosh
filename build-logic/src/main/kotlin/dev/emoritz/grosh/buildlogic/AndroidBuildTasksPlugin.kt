package dev.emoritz.grosh.buildlogic

import com.android.build.api.variant.ApplicationAndroidComponentsExtension
import org.gradle.api.GradleException
import org.gradle.api.Plugin
import org.gradle.api.Project

/**
 * Convention plugin for downloading and packaging the environment's Remote Config defaults.
 */
class AndroidBuildTasksPlugin : Plugin<Project> {

    override fun apply(project: Project) {
        project.pluginManager.withPlugin("com.android.application") {
            val shouldFetchDefaults = project.providers.gradleProperty("forceFetchFirebaseRemoteConfig")
                .map { value ->
                    value.toBooleanStrictOrNull()
                        ?: throw GradleException("forceFetchFirebaseRemoteConfig must be true or false.")
                }
                .getOrElse(false)

            if (shouldFetchDefaults) {
                registerRemoteConfigTasks(project)
            }
        }
    }

    private fun registerRemoteConfigTasks(project: Project) {
        val androidComponents = project.extensions.getByType(ApplicationAndroidComponentsExtension::class.java)
        val moduleDirectory = project.layout.projectDirectory
        val secretKeysDirectory = project.rootProject.layout.projectDirectory.dir("secret_keys")

        androidComponents.onVariants(androidComponents.selector().withBuildType("debug")) { variant ->
            val environment = variant.productFlavors.toMap().getValue("environment")
            val downloadDefaults = project.tasks.register(
                "${variant.name}DownloadFirebaseRemoteConfig",
                DownloadFirebaseRemoteConfigTask::class.java,
            ) {
                serviceAccountFile.set(secretKeysDirectory.file("$environment/firebasePrivateToken.json"))
                sourceOutputFile.set(moduleDirectory.file("src/$environment/assets/$REMOTE_CONFIG_DEFAULTS_FILE_NAME"))
            }

            checkNotNull(variant.sources.assets).addGeneratedSourceDirectory(
                downloadDefaults,
                DownloadFirebaseRemoteConfigTask::outputDirectory,
            )
        }
    }
}
