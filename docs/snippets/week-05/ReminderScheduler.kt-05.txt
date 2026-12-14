package com.example.campuslink

import android.app.AlarmManager
import android.app.PendingIntent










import android.content.Context
import android.content.Intent

object ReminderScheduler {

     fun schedule(context: Context, id: Int, title: String, triggerAtMillis: Long) {
         val alarms = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
         val intent = Intent(context, ReminderReceiver::class.java).apply {
             putExtra(ReminderReceiver.EXTRA_TITLE, title)
             putExtra(ReminderReceiver.EXTRA_ID, id)
         }
         val pending = PendingIntent.getBroadcast(
             context, id, intent,
             PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
         )
         // Inexact alarm: needs no special permission and may fire a little late
         // to save battery. That is deliberate.
         alarms.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, triggerAtMillis, pending)
     }
}
