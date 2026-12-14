package com.example.campuslink

import android.Manifest
import android.annotation.SuppressLint
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat

class ReminderReceiver : BroadcastReceiver() {

     @SuppressLint("MissingPermission")
     override fun onReceive(context: Context, intent: Intent) {
         val title = intent.getStringExtra(EXTRA_TITLE) ?: "Task reminder"
         val id = intent.getIntExtra(EXTRA_ID, 0)

          val allowed = Build.VERSION.SDK_INT < 33 ||
              ContextCompat.checkSelfPermission(
                  context, Manifest.permission.POST_NOTIFICATIONS
              ) == PackageManager.PERMISSION_GRANTED
          if (!allowed) return

          NotificationHelper.ensureChannel(context)
          val open = PendingIntent.getActivity(
              context, 0, Intent(context, MainActivity::class.java),
              PendingIntent.FLAG_IMMUTABLE
          )
          val notification = NotificationCompat.Builder(context, NotificationHelper.CHANNEL_ID)
              .setSmallIcon(android.R.drawable.ic_popup_reminder)
              .setContentTitle("CampusLink reminder")
              .setContentText(title)
              .setContentIntent(open)
              .setAutoCancel(true)
              .build()
          NotificationManagerCompat.from(context).notify(id, notification)
     }

     companion object {
         const val EXTRA_TITLE = "title"
         const val EXTRA_ID = "id"
     }
}
