package com.example.campuslink

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File

class AnnouncementsViewModel(app: Application) : AndroidViewModel(app) {

     private val cacheFile = File(app.filesDir, "announcements.json")

     private val _items = MutableLiveData<List<Announcement>>(emptyList())
     val items: LiveData<List<Announcement>> = _items

     private val _loading = MutableLiveData(false)
     val loading: LiveData<Boolean> = _loading

     private val _message = MutableLiveData<String?>(null)
     val message: LiveData<String?> = _message

     fun refresh() {
         viewModelScope.launch {
             _loading.value = true
             try {
                 val json = AnnouncementApi.fetchJson()
                 val list = AnnouncementApi.parse(json)
                 withContext(Dispatchers.IO) { cacheFile.writeText(json) }
                 _items.value = list
                 _message.value = null
             } catch (e: Exception) {
                 if (e is CancellationException) throw e
                 val cached = withContext(Dispatchers.IO) { readCache() }
                 _items.value = cached
                 _message.value =
                     if (cached.isEmpty()) "Could not load announcements. Check your connection."
                     else "Offline: showing the last saved announcements."










                } finally {
                    _loading.value = false
                }
          }
     }

     private fun readCache(): List<Announcement> = try {
         if (cacheFile.exists()) AnnouncementApi.parse(cacheFile.readText()) else emptyList()
     } catch (e: Exception) {
         emptyList()
     }
}
