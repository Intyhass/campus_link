package com.example.campuslink

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.campuslink.databinding.ActivityDeviceInfoBinding











class DeviceInfoActivity : AppCompatActivity() {

      private lateinit var binding: ActivityDeviceInfoBinding

      override fun onCreate(savedInstanceState: Bundle?) {
          super.onCreate(savedInstanceState)
          binding = ActivityDeviceInfoBinding.inflate(layoutInflater)
          setContentView(binding.root)
          supportActionBar?.setDisplayHomeAsUpEnabled(true)

          val name = intent.getStringExtra(EXTRA_NAME).orEmpty()
          binding.tvGreeting.text =
              if (name.isBlank()) getString(R.string.hello_guest)
              else getString(R.string.hello_name, name)

          binding.tvInfo.text = DeviceInfo.summary(this)
      }

      companion object {
          const val EXTRA_NAME = "extra_name"
      }
}
