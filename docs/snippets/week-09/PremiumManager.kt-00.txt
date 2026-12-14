package com.example.campuslink

import android.content.Context

object PremiumManager {

     const val FREE_TASK_LIMIT = 5
     private const val PREFS = "campuslink_prefs"
     private const val KEY_PREMIUM = "premium"

     fun isPremium(context: Context): Boolean =









          context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
              .getBoolean(KEY_PREMIUM, false)

     fun setPremium(context: Context, value: Boolean) {
         context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
             .edit().putBoolean(KEY_PREMIUM, value).apply()
     }
}
