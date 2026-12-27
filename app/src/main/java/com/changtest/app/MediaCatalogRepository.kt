package com.changtest.app

import org.json.JSONArray
import org.json.JSONObject
import org.xmlpull.v1.XmlPullParser
import org.xmlpull.v1.XmlPullParserFactory
import java.net.HttpURLConnection
import java.net.URL

data class MediaEntry(
    val title: String,
    val subtitle: String = "",
    val streamUrl: String? = null,
    val artworkUrl: String? = null
)

object MediaCatalogRepository {
    private const val IPTV_URL = "https://iptv-org.github.io/iptv/countries/ru.m3u"
    private const val RADIO_URL = "https://app-api.radiorecord.ru/api/stations/"
    private val podcastFeeds = listOf(
        "Арзамас" to "https://arzamas.academy/feed_v1/podcast.rss",
        "Радио-Т" to "https://radio-t.com/podcast.rss",
        "Simplecast" to "https://feeds.simplecast.com/uQjLr1Cf",
        "Spreaker" to "https://www.spreaker.com/show/5829584/episodes/feed"
    )

    fun load(section: String): List<MediaEntry> = when (section) {
        "ТВ" -> loadIptv()
        "Радио" -> loadRadio()
        "Подкасты" -> loadPodcasts()
        else -> emptyList()
    }

    private fun request(url: String): String {
        val connection = (URL(url).openConnection() as HttpURLConnection).apply {
            connectTimeout = 12_000
            readTimeout = 18_000
            requestMethod = "GET"
            setRequestProperty("User-Agent", "Changtest/0.1 (Android)")
            setRequestProperty("Accept", "*/*")
        }
        return try {
            if (connection.responseCode !in 200..299) {
                throw IllegalStateException("HTTP ${connection.responseCode}")
            }
            connection.inputStream.bufferedReader(Charsets.UTF_8).use { it.readText() }
        } finally {
            connection.disconnect()
        }
    }

    private fun loadIptv(): List<MediaEntry> {
        val text = request(IPTV_URL)
        val result = mutableListOf<MediaEntry>()
        var title = "Телеканал"
        var group = ""
        for (line in text.lineSequence()) {
            val value = line.trim()
            when {
                value.startsWith("#EXTINF", true) -> {
                    title = value.substringAfterLast(',').trim().ifBlank { "Телеканал" }
                    group = Regex("""group-title="([^"]*)"""").find(value)?.groupValues?.getOrNull(1).orEmpty()
                }
                value.startsWith("http://") || value.startsWith("https://") -> {
                    result += MediaEntry(title, group, value)
                }
            }
        }
        return result.distinctBy { it.streamUrl }.take(250)
    }

    private fun loadRadio(): List<MediaEntry> {
        val root = JSONObject(request(RADIO_URL))
        val found = mutableListOf<MediaEntry>()
        fun walk(value: Any?) {
            when (value) {
                is JSONArray -> for (i in 0 until value.length()) walk(value.opt(i))
                is JSONObject -> {
                    val title = firstString(value, "name", "title", "station", "description")
                    val stream = firstString(value, "stream", "stream_url", "url", "file", "stream_320", "stream_128")
                    val image = firstString(value, "image", "cover", "picture", "logo")
                    if (!title.isNullOrBlank() && !stream.isNullOrBlank() &&
                        (stream.startsWith("http://") || stream.startsWith("https://"))) {
                        found += MediaEntry(title, firstString(value, "genre", "description").orEmpty(), stream, image)
                    }
                    val keys = value.keys()
                    while (keys.hasNext()) walk(value.opt(keys.next()))
                }
            }
        }
        walk(root)
        return found.distinctBy { it.streamUrl }.take(150)
    }

    private fun firstString(obj: JSONObject, vararg keys: String): String? =
        keys.firstNotNullOfOrNull { key -> obj.optString(key).takeIf { it.isNotBlank() && it != "null" } }

    private fun loadPodcasts(): List<MediaEntry> {
        val result = mutableListOf<MediaEntry>()
        for ((source, feedUrl) in podcastFeeds) {
            val xml = request(feedUrl)
            val parser = XmlPullParserFactory.newInstance().newPullParser()
            parser.setInput(xml.reader())
            var event = parser.eventType
            var inItem = false
            var title = ""
            var description = ""
            var audio: String? = null
            var image: String? = null
            while (event != XmlPullParser.END_DOCUMENT) {
                when (event) {
                    XmlPullParser.START_TAG -> {
                        when (parser.name.lowercase()) {
                            "item", "entry" -> {
                                inItem = true
                                title = ""
                                description = ""
                                audio = null
                                image = null
                            }
                            "title" -> if (inItem && title.isBlank()) title = parser.nextText().trim()
                            "description", "summary", "content" -> if (inItem && description.isBlank()) description = parser.nextText().trim()
                            "enclosure" -> if (inItem) audio = parser.getAttributeValue(null, "url")
                            "link" -> if (inItem && audio == null) {
                                val href = parser.getAttributeValue(null, "href")
                                val rel = parser.getAttributeValue(null, "rel")
                                if (!href.isNullOrBlank() && (rel == "enclosure" || href.contains(".mp3") || href.contains(".m4a"))) audio = href
                            }
                            "image" -> if (inItem) image = parser.getAttributeValue(null, "href") ?: parser.getAttributeValue(null, "url")
                        }
                    }
                    XmlPullParser.END_TAG -> if (parser.name.equals("item", true) || parser.name.equals("entry", true)) {
                        if (title.isNotBlank() && !audio.isNullOrBlank()) {
                            result += MediaEntry(title, source + if (description.isBlank()) "" else " · " + description.take(110), audio, image)
                        }
                        inItem = false
                    }
                }
                event = parser.next()
            }
        }
        return result
    }
}
