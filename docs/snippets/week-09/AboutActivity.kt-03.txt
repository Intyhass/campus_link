package com.example.campuslink

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity










import androidx.core.content.pm.PackageInfoCompat
import com.example.campuslink.databinding.ActivityAboutBinding

class AboutActivity : AppCompatActivity() {

     private lateinit var binding: ActivityAboutBinding

     override fun onCreate(savedInstanceState: Bundle?) {
         super.onCreate(savedInstanceState)
         binding = ActivityAboutBinding.inflate(layoutInflater)
         setContentView(binding.root)
         supportActionBar?.setDisplayHomeAsUpEnabled(true)

          val info = packageManager.getPackageInfo(packageName, 0)
          val build = PackageInfoCompat.getLongVersionCode(info)
          binding.tvVersion.text = getString(R.string.version_fmt, info.versionName, build)

          binding.switchPremium.isChecked = PremiumManager.isPremium(this)
          binding.switchPremium.setOnCheckedChangeListener { _, checked ->
              PremiumManager.setPremium(this, checked)
          }
     }
}
