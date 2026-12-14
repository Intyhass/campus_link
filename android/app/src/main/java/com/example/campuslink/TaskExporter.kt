package com.example.campuslink

import android.content.Context
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withContext
import java.io.File

object TaskExporter {










     /** Wraps a value in quotes and doubles any quotes inside it (CSV rule). */
     fun csvField(value: String): String = "\"" + value.replace("\"", "\"\"") + "\""

     /**
      * Writes the tasks to a CSV file on the IO dispatcher.
      * onProgress is called on the main thread with a value from 0 to 100.
      */
     suspend fun exportCsv(
         context: Context,
         tasks: List<Task>,
         onProgress: (Int) -> Unit
     ): File = withContext(Dispatchers.IO) {
         val dir = context.getExternalFilesDir(null) ?: context.filesDir
         val out = File(dir, "campuslink_tasks.csv")
         out.bufferedWriter().use { writer ->
             writer.appendLine("title,course,due,done")
             tasks.forEachIndexed { index, t ->
                 ensureActive()                           // stop here if cancelled
                 val row = listOf(csvField(t.title), csvField(t.course), t.dueDate, t.done)
                 writer.appendLine(row.joinToString(","))
                 delay(600)                               // pretend this is slow work
                 val percent = (index + 1) * 100 / tasks.size
                 withContext(Dispatchers.Main) { onProgress(percent) }
             }
         }
         out
     }
}
