package com.example.campuslink

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter

class SystemEventsReceiver(
    private val onEvent: (String) -> Unit
) : BroadcastReceiver() {

     override fun onReceive(context: Context, intent: Intent) {
         val message = when (intent.action) {
             Intent.ACTION_BATTERY_LOW -> "Battery low. Save your work."










                Intent.ACTION_BATTERY_OKAY -> "Battery level is OK again."
                Intent.ACTION_POWER_CONNECTED -> "Charger connected."
                Intent.ACTION_POWER_DISCONNECTED -> "Charger disconnected."
                Intent.ACTION_AIRPLANE_MODE_CHANGED -> {
                    val on = intent.getBooleanExtra("state", false)
                    if (on) "Airplane mode ON" else "Airplane mode OFF"
                }
                else -> return
          }
          onEvent(message)
     }

     companion object {
         fun filter() = IntentFilter().apply {
             addAction(Intent.ACTION_BATTERY_LOW)
             addAction(Intent.ACTION_BATTERY_OKAY)
             addAction(Intent.ACTION_POWER_CONNECTED)
             addAction(Intent.ACTION_POWER_DISCONNECTED)
             addAction(Intent.ACTION_AIRPLANE_MODE_CHANGED)
         }
     }
}
