package com.example.campuslink

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONArray
import java.io.IOException
import java.net.HttpURLConnection
import java.net.URL

data class Announcement(val id: Int, val title: String, val body: String)










object AnnouncementApi {

     // Replace with your institution's endpoint.
     private const val FEED_URL = "https://jsonplaceholder.typicode.com/posts?_limit=15"

     /** Downloads the raw JSON text. Throws IOException on any failure. */
     suspend fun fetchJson(): String = withContext(Dispatchers.IO) {
         val connection = URL(FEED_URL).openConnection() as HttpURLConnection
         try {
             connection.connectTimeout = 8000
             connection.readTimeout = 8000
             connection.requestMethod = "GET"
             connection.setRequestProperty("Accept", "application/json")

              val code = connection.responseCode
              if (code != HttpURLConnection.HTTP_OK) throw IOException("HTTP $code")
              connection.inputStream.bufferedReader().use { it.readText() }
          } finally {
              connection.disconnect()
          }
     }

     fun parse(json: String): List<Announcement> {
         val array = JSONArray(json)
         return (0 until array.length()).map { i ->
             val o = array.getJSONObject(i)
             Announcement(o.getInt("id"), o.getString("title"), o.getString("body"))
         }
     }
}
