package com.example.campuslink

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.os.Process
import android.widget.Toast
import androidx.activity.viewModels









import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.campuslink.databinding.ActivityLabBinding
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch

class LabActivity : AppCompatActivity() {

     private lateinit var binding: ActivityLabBinding
     private val mainHandler = Handler(Looper.getMainLooper())
     private val vm: TaskViewModel by viewModels()
     private var exportJob: Job? = null

     private val ticker = object : Runnable {
         var n = 0
         override fun run() {
             binding.tvTick.text = "Tick: ${n++}"
             mainHandler.postDelayed(this, 500)
         }
     }

     override fun onCreate(savedInstanceState: Bundle?) {
         super.onCreate(savedInstanceState)
         binding = ActivityLabBinding.inflate(layoutInflater)
         setContentView(binding.root)
         supportActionBar?.setDisplayHomeAsUpEnabled(true)

          log("UI process pid=${Process.myPid()}, thread=${Thread.currentThread().name}")

          binding.btnFreeze.setOnClickListener {
              log("MAIN thread: start slow job (watch the ticker freeze)...")
              val result = slowJob()
              log("MAIN thread: finished, result=$result")
          }

          binding.btnThread.setOnClickListener {
              log("Starting worker thread...")
              Thread {
                  val name = Thread.currentThread().name
                  val result = slowJob()
                  mainHandler.post { log("[$name] finished, result=$result") }
              }.start()
          }

          binding.btnService.setOnClickListener {
              startService(Intent(this, ProcessDemoService::class.java))
              log("Service started. Check Logcat (tag CampusLink) for its pid.")
          }

          binding.btnExport.setOnClickListener { startExport() }
          binding.btnCancel.setOnClickListener { exportJob?.cancel() }
     }

     private fun startExport() {
         val tasks = vm.tasks.value.orEmpty()
         if (tasks.isEmpty()) {
             Toast.makeText(this, "No tasks to export", Toast.LENGTH_SHORT).show()
             return
         }
         exportJob?.cancel()
         binding.progress.progress = 0

          exportJob = lifecycleScope.launch {          // starts on the main thread
              log("Export started on thread ${Thread.currentThread().name}")
              try {
                  val file = TaskExporter.exportCsv(this@LabActivity, tasks) { percent ->
                      binding.progress.progress = percent
                  }
                  log("Saved: ${file.absolutePath}")
              } catch (e: CancellationException) {
                  log("Export cancelled")
                  throw e                               // always rethrow cancellation
              }
          }
     }











      override fun onStart() {
          super.onStart()
          mainHandler.post(ticker)
      }

      override fun onStop() {
          super.onStop()
          mainHandler.removeCallbacks(ticker)
      }

      private fun slowJob(): Int {
          Thread.sleep(4000)
          return 42
      }

      private fun log(message: String) {
          binding.tvLog.append(message + "\n")
      }
}
