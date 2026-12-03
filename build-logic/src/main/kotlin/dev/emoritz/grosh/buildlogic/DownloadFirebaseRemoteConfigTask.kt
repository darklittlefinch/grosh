package dev.emoritz.grosh.buildlogic

import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.ObjectMapper
import com.google.auth.oauth2.ServiceAccountCredentials
import java.io.StringWriter
import java.net.URI
import java.net.http.HttpClient
import java.net.http.HttpRequest
import java.net.http.HttpResponse
import java.nio.file.Files
import java.nio.file.StandardCopyOption.ATOMIC_MOVE
import java.nio.file.StandardCopyOption.REPLACE_EXISTING
import java.time.Duration
import javax.xml.stream.XMLOutputFactory
import org.gradle.api.DefaultTask
import org.gradle.api.GradleException
import org.gradle.api.file.DirectoryProperty
import org.gradle.api.file.RegularFileProperty
import org.gradle.api.tasks.Internal
import org.gradle.api.tasks.OutputDirectory
import org.gradle.api.tasks.TaskAction
import org.gradle.work.DisableCachingByDefault

internal const val REMOTE_CONFIG_DEFAULTS_FILE_NAME = "remote_config_default_values.xml"

/**
 * Download of the published Firebase client template and export of its Android defaults.
 */
@DisableCachingByDefault(because = "The published Remote Config template can change between builds.")
abstract class DownloadFirebaseRemoteConfigTask : DefaultTask() {

    @get:Internal
    abstract val serviceAccountFile: RegularFileProperty

    @get:Internal
    abstract val sourceOutputFile: RegularFileProperty

    @get:OutputDirectory
    abstract val outputDirectory: DirectoryProperty

    init {
        group = "firebase"
        outputs.upToDateWhen { false }
    }

    @TaskAction
    fun downloadDefaults() {
        val serviceAccount = serviceAccountFile.get().asFile
        if (!serviceAccount.isFile) {
            throw GradleException(
                "Missing Firebase service account at ${serviceAccount.absolutePath}. " +
                    "Use -PforceFetchFirebaseRemoteConfig=false to build with the stored defaults.",
            )
        }

        val credentials = serviceAccount.inputStream().use(ServiceAccountCredentials::fromStream)
        val projectId = credentials.projectId
            ?: throw GradleException("The Firebase service account is missing project_id.")
        val template = downloadTemplate(projectId, credentials)
        val xml = createXml(readDefaultValues(template))

        val generatedAsset = outputDirectory.file(REMOTE_CONFIG_DEFAULTS_FILE_NAME).get().asFile
        generatedAsset.parentFile.mkdirs()
        generatedAsset.writeText(xml)

        val sourceAsset = sourceOutputFile.get().asFile.toPath()
        Files.createDirectories(sourceAsset.parent)
        // A release build can read the stored defaults while a debug build is updating them.
        val snapshot = Files.createTempFile(sourceAsset.parent.parent, "remote_config_defaults_", ".tmp")
        Files.writeString(snapshot, xml)
        Files.move(snapshot, sourceAsset, ATOMIC_MOVE, REPLACE_EXISTING)
    }

    private fun downloadTemplate(projectId: String, credentials: ServiceAccountCredentials): JsonNode {
        val endpoint = URI.create("https://firebaseremoteconfig.googleapis.com/v1/projects/$projectId/remoteConfig")
        val scopedCredentials = credentials.createScoped(listOf("https://www.googleapis.com/auth/firebase.remoteconfig"))
        val request = HttpRequest.newBuilder(endpoint).timeout(Duration.ofSeconds(60))
        scopedCredentials.getRequestMetadata(endpoint).forEach { (name, values) ->
            values.forEach { value -> request.header(name, value) }
        }

        val response = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(60)).build().use { client ->
            client.send(request.build(), HttpResponse.BodyHandlers.ofString())
        }
        if (response.statusCode() != 200) {
            throw GradleException("Could not download Remote Config for $projectId (HTTP ${response.statusCode()}).")
        }

        val template = ObjectMapper().readTree(response.body())
        if (template?.isObject != true) {
            throw GradleException("Firebase returned an invalid Remote Config template for $projectId.")
        }

        return template
    }

    private fun readDefaultValues(template: JsonNode): Map<String, String> {
        val values = sortedMapOf<String, String>()
        for ((key, parameter) in template.path("parameters").properties()) {
            val conditions = parameter.path("conditionalValues")
            val value = conditions.path("Android").path("value").textValue()
                ?: conditions.path("Russia").path("value").textValue()
                ?: parameter.path("defaultValue").path("value").textValue()

            if (value != null) {
                values[key] = value
            }
        }

        for ((_, group) in template.path("parameterGroups").properties()) {
            for ((key, parameter) in group.path("parameters").properties()) {
                values[key] = parameter.path("defaultValue").path("value").textValue().orEmpty()
            }
        }

        return values
    }

    private fun createXml(values: Map<String, String>): String {
        val output = StringWriter()
        val xml = XMLOutputFactory.newDefaultFactory().createXMLStreamWriter(output)
        xml.writeStartDocument("UTF-8", "1.0")
        xml.writeCharacters("\n")
        xml.writeStartElement("defaultsMap")
        for ((key, value) in values) {
            xml.writeCharacters("\n    ")
            xml.writeStartElement("entry")
            xml.writeStartElement("key")
            xml.writeCharacters(key)
            xml.writeEndElement()
            xml.writeStartElement("value")
            xml.writeCharacters(value)
            xml.writeEndElement()
            xml.writeEndElement()
        }
        xml.writeCharacters("\n")
        xml.writeEndElement()
        xml.writeCharacters("\n")
        xml.writeEndDocument()
        xml.close()

        return output.toString()
    }
}
