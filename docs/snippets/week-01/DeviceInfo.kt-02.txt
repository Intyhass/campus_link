package com.example.campuslink

import android.content.Context
import android.content.pm.PackageManager
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.os.Build

object DeviceInfo {

    fun summary(context: Context): String {
        val dm = context.resources.displayMetrics
        val pm = context.packageManager
        val rt = Runtime.getRuntime()
        return buildString {
            appendLine("=== DEVICE ===")
            appendLine("Manufacturer : ${Build.MANUFACTURER}")
            appendLine("Model         : ${Build.MODEL}")
            appendLine("Android       : ${Build.VERSION.RELEASE} (API ${Build.VERSION.SDK_INT})")
            appendLine("CPU ABIs      : ${Build.SUPPORTED_ABIS.joinToString()}")
            appendLine("CPU cores     : ${rt.availableProcessors()}")
            appendLine("App heap max : ${rt.maxMemory() / (1024 * 1024)} MB")
            appendLine()
            appendLine("=== DISPLAY ===")
            appendLine("Resolution    : ${dm.widthPixels} x ${dm.heightPixels} px")
            appendLine("Density       : ${dm.densityDpi} dpi (scale ${dm.density})")
            appendLine()
            appendLine("=== HARDWARE FEATURES ===")
            appendLine("Camera        : ${pm.hasSystemFeature(PackageManager.FEATURE_CAMERA_ANY)}")
            appendLine("GPS           :
${pm.hasSystemFeature(PackageManager.FEATURE_LOCATION_GPS)}")
            appendLine("NFC           : ${pm.hasSystemFeature(PackageManager.FEATURE_NFC)}")
            appendLine("Bluetooth     : ${pm.hasSystemFeature(PackageManager.FEATURE_BLUETOOTH)}")
            appendLine("Telephony     : ${pm.hasSystemFeature(PackageManager.FEATURE_TELEPHONY)}")
            appendLine("Gyro    : ${pm.hasSystemFeature(PackageManager.FEATURE_SENSOR_GYROSCOPE)}")
            appendLine()
            appendLine("=== NETWORK ===")
            append(networkSummary(context))
        }
    }

     fun networkSummary(context: Context): String {
         val cm = context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
         val network = cm.activeNetwork ?: return "Not connected"
         val caps = cm.getNetworkCapabilities(network) ?: return "Not connected"

          val type = when {
              caps.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) -> "Wi-Fi"
              caps.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR) -> "Cellular (2G/3G/4G/5G)"
              caps.hasTransport(NetworkCapabilities.TRANSPORT_ETHERNET) -> "Ethernet"
              caps.hasTransport(NetworkCapabilities.TRANSPORT_BLUETOOTH) -> "Bluetooth"
              else -> "Other"
          }
          val hasInternet = caps.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
          val validated = caps.hasCapability(NetworkCapabilities.NET_CAPABILITY_VALIDATED)
          val metered = !caps.hasCapability(NetworkCapabilities.NET_CAPABILITY_NOT_METERED)

          return "Type     : $type\n" +
              "Internet : $hasInternet   Validated: $validated   Metered: $metered\n" +
              "Downlink : ${caps.linkDownstreamBandwidthKbps} kbps (estimate)\n" +
              "Uplink   : ${caps.linkUpstreamBandwidthKbps} kbps (estimate)"
     }
}
