package com.example.campuslink

import android.app.Service
import android.content.Intent
import android.os.IBinder
import android.os.Process
import android.util.Log

class ProcessDemoService : Service() {

     override fun onBind(intent: Intent?): IBinder? = null

     override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
         Log.d("CampusLink", "Service pid=${Process.myPid()} thread=${Thread.currentThread().name}")
         stopSelf()
         return START_NOT_STICKY
     }
}
