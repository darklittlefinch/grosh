package dev.emoritz.grosh.data.config

import android.content.res.AssetManager
import android.util.Log
import android.util.Xml
import com.google.firebase.remoteconfig.FirebaseRemoteConfig
import dev.emoritz.grosh.domain.config.AppConfig
import org.xmlpull.v1.XmlPullParser

/**
 * Application configuration implementation for Firebase Remote Config.
 */
class FirebaseAppConfig(
    remoteConfig: FirebaseRemoteConfig,
    assets: AssetManager,
    isDebugBuild: Boolean,
) : AppConfig {

    init {
        remoteConfig.setDefaultsAsync(readDefaults(assets))
            .addOnFailureListener { Log.w(TAG, "Could not register Remote Config defaults.", it) }
            .continueWithTask {
                remoteConfig.activate()
                    .addOnFailureListener { Log.w(TAG, "Could not activate cached Remote Config.", it) }
            }
            .continueWithTask {
                // Values fetched here will be activated at the next process start.
                if (isDebugBuild) remoteConfig.fetch(0L) else remoteConfig.fetch()
            }
            .addOnFailureListener { Log.w(TAG, "Could not fetch Remote Config.", it) }
    }

    private fun readDefaults(assets: AssetManager): Map<String, String> = assets.open(DEFAULTS_FILE_NAME).use { input ->
        val parser = Xml.newPullParser()
        parser.setInput(input, null)
        parser.nextTag()
        parser.require(XmlPullParser.START_TAG, null, "defaultsMap")

        buildMap {
            while (parser.nextTag() == XmlPullParser.START_TAG) {
                parser.require(XmlPullParser.START_TAG, null, "entry")
                parser.nextTag()
                parser.require(XmlPullParser.START_TAG, null, "key")
                val key = parser.nextText()

                parser.nextTag()
                parser.require(XmlPullParser.START_TAG, null, "value")
                put(key, parser.nextText())

                parser.nextTag()
                parser.require(XmlPullParser.END_TAG, null, "entry")
            }
        }
    }

    private companion object {
        const val TAG = "FirebaseAppConfig"
        const val DEFAULTS_FILE_NAME = "remote_config_default_values.xml"
    }
}
