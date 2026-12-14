package com.example.campuslink

import android.content.Context
import android.net.ConnectivityManager
import android.net.Network
import android.net.NetworkCapabilities
import androidx.lifecycle.LiveData

class NetworkMonitor(context: Context) : LiveData<Boolean>() {

     private val cm = context.applicationContext
         .getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager

     private val callback = object : ConnectivityManager.NetworkCallback() {
         override fun onAvailable(network: Network) = postValue(true)
         override fun onLost(network: Network) = postValue(false)
     }

     override fun onActive() {
         value = isOnlineNow()
         cm.registerDefaultNetworkCallback(callback)
     }

     override fun onInactive() {
         cm.unregisterNetworkCallback(callback)
     }

     private fun isOnlineNow(): Boolean {
         val network = cm.activeNetwork ?: return false
         val caps = cm.getNetworkCapabilities(network) ?: return false
         return caps.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
     }
}
