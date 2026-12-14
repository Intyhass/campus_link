package com.example.campuslink

import android.content.Context
import android.os.Handler
import android.os.Looper
import org.json.JSONArray
import org.json.JSONObject
import java.io.File
import java.util.concurrent.Executors

class TaskRepository(context: Context) {

     private val file = File(context.filesDir, "tasks.json")
     private val io = Executors.newSingleThreadExecutor()
     private val main = Handler(Looper.getMainLooper())
     private val items = mutableListOf<Task>()      // changed on the main thread only

     /** Reads the file on a worker thread, then calls back on the UI thread. */
     fun load(onLoaded: (List<Task>) -> Unit) {
         io.execute {
             val loaded = readFromDisk()
             main.post {
                 items.clear()
                 items.addAll(loaded)
                 onLoaded(all())









                }
          }
     }

     fun all(): List<Task> = items.toList()

     fun add(task: Task) {
         items.add(task)
         save()
     }

     fun toggle(id: Long) {
         val i = items.indexOfFirst { it.id == id }
         if (i >= 0) items[i] = items[i].copy(done = !items[i].done)
         save()
     }

     fun delete(id: Long) {
         items.removeAll { it.id == id }
         save()
     }

     private fun save() {
         val json = toJson(all())                                // snapshot taken on the UI thread
         io.execute { file.writeText(json) }                     // slow disk write on the worker
     }

     private fun readFromDisk(): List<Task> {
         if (!file.exists()) return sampleTasks()
         return try {
             fromJson(file.readText())
         } catch (e: Exception) {
             sampleTasks()
         }
     }

     private fun toJson(list: List<Task>): String {
         val array = JSONArray()
         list.forEach { t ->
             array.put(
                 JSONObject()
                     .put("id", t.id)
                     .put("title", t.title)
                     .put("course", t.course)
                     .put("due", t.dueDate)
                     .put("done", t.done)
             )
         }
         return array.toString()
     }

     private fun fromJson(text: String): List<Task> {
         val array = JSONArray(text)
         return (0 until array.length()).map { i ->
             val o = array.getJSONObject(i)
             Task(
                 o.getLong("id"), o.getString("title"), o.getString("course"),
                 o.getLong("due"), o.getBoolean("done")
             )
         }
     }

     private fun sampleTasks(): List<Task> = listOf(
         Task(1, "Submit BBIT 401 assignment", "BBIT 401", daysFromNow(7)),
         Task(2, "Prepare for CAT 1", "BBIT 401", daysFromNow(3)),
         Task(3, "Group presentation slides", "General", daysFromNow(10))
     )

     private fun daysFromNow(days: Int): Long =
         System.currentTimeMillis() + days * 24L * 60 * 60 * 1000
}
