package com.example.campuslink

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.view.View
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import com.example.campuslink.databinding.ActivityMainBinding
import com.google.android.material.snackbar.Snackbar

class MainActivity : AppCompatActivity() {

     private lateinit var binding: ActivityMainBinding

     private val systemReceiver = SystemEventsReceiver { message ->
         Snackbar.make(binding.root, message, Snackbar.LENGTH_SHORT).show()
     }










      private val notificationPermission =
          registerForActivityResult(ActivityResultContracts.RequestPermission()) { }

      override fun onCreate(savedInstanceState: Bundle?) {
          super.onCreate(savedInstanceState)
          binding = ActivityMainBinding.inflate(layoutInflater)
          setContentView(binding.root)

          binding.bottomNav.setOnItemSelectedListener { item ->
              val fragment: Fragment = when (item.itemId) {
                   R.id.nav_home -> HomeFragment()
                   R.id.nav_tasks -> TasksFragment()
                   R.id.nav_news -> AnnouncementsFragment()
                   else -> MoreFragment()
              }
              supportFragmentManager.beginTransaction()
                   .replace(R.id.fragmentContainer, fragment)
                   .commit()
              true
          }
          if (savedInstanceState == null) {
              binding.bottomNav.selectedItemId = R.id.nav_home
          }

          NetworkMonitor(this).observe(this) { online ->
              binding.tvOffline.visibility = if (online) View.GONE else View.VISIBLE
          }
          askForNotificationPermission()
      }

      override fun onStart() {
          super.onStart()
          ContextCompat.registerReceiver(
              this, systemReceiver, SystemEventsReceiver.filter(),
              ContextCompat.RECEIVER_NOT_EXPORTED
          )
      }

      override fun onStop() {
          super.onStop()
          unregisterReceiver(systemReceiver)
      }

      private fun askForNotificationPermission() {
          if (Build.VERSION.SDK_INT >= 33) {
              val granted = ContextCompat.checkSelfPermission(
                  this, Manifest.permission.POST_NOTIFICATIONS
              ) == PackageManager.PERMISSION_GRANTED
              if (!granted) notificationPermission.launch(Manifest.permission.POST_NOTIFICATIONS)
          }
      }
}
