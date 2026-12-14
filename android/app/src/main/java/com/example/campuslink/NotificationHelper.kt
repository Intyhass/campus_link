package com.example.campuslink

import android.app.NotificationChannel
import android.app.NotificationManager









import android.content.Context
import android.os.Build

object NotificationHelper {

     const val CHANNEL_ID = "reminders"

     fun ensureChannel(context: Context) {
         if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
             val channel = NotificationChannel(
                 CHANNEL_ID, "Task reminders", NotificationManager.IMPORTANCE_DEFAULT
             )
             channel.description = "Reminders for upcoming tasks"
             context.getSystemService(NotificationManager::class.java)
                 .createNotificationChannel(channel)
         }
     }
}
