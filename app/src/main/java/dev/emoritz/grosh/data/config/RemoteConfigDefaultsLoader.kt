package dev.emoritz.grosh.data.config

import android.content.res.AssetManager
import android.util.Xml
import org.xmlpull.v1.XmlPullParser

/**
 * Loader for the Remote Config defaults XML bundled with the app.
 */
object RemoteConfigDefaultsLoader {

    private const val DEFAULTS_FILE_NAME = "remote_config_default_values.xml"

    fun load(assets: AssetManager): Map<String, String> =
        assets.open(DEFAULTS_FILE_NAME).use { input ->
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
}
