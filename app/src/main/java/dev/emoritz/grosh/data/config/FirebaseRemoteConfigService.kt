package dev.emoritz.grosh.data.config

import android.content.res.AssetManager
import com.google.android.gms.tasks.Task
import com.google.firebase.remoteconfig.FirebaseRemoteConfig
import kotlin.coroutines.resume
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.withContext

/**
 * Firebase Remote Config service with bundled defaults and startup activation.
 */
class FirebaseRemoteConfigService(
    private val remoteConfig: FirebaseRemoteConfig,
    assets: AssetManager,
    isDebugBuild: Boolean,
) {

    private val defaults = RemoteConfigDefaultsLoader.load(assets)
    private val activationTask: Task<Boolean>

    init {
        activationTask = remoteConfig.setDefaultsAsync(defaults)
            .continueWithTask { remoteConfig.activate() }

        activationTask
            .continueWithTask {
                // Values fetched here will be activated at the next process start.
                if (isDebugBuild) remoteConfig.fetch(0L) else remoteConfig.fetch()
            }
    }

    suspend fun getValue(key: String): String? = readActivatedConfig {
        val value = remoteConfig.getValue(key)

        if (value.source == FirebaseRemoteConfig.VALUE_SOURCE_REMOTE) {
            value.asString()
        } else {
            getDefaultValue(key)
        }
    }

    suspend fun loadValues(): Map<String, String> = readActivatedConfig {
        val remoteValues = remoteConfig.all
            .filterValues { it.source == FirebaseRemoteConfig.VALUE_SOURCE_REMOTE }
            .mapValues { (_, value) -> value.asString() }

        defaults + remoteValues
    }

    fun getDefaultValue(key: String): String? = defaults[key]

    private suspend fun <T> readActivatedConfig(read: () -> T): T {
        // Wait for local activation only so all reads use the same config for this process.
        if (activationTask.isComplete.not()) {
            suspendCancellableCoroutine<Unit> { continuation ->
                activationTask.addOnCompleteListener { continuation.resume(Unit) }
            }
        }

        return withContext(Dispatchers.IO) { read() }
    }
}
