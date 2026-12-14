package com.example.campuslink

import android.annotation.SuppressLint
import android.os.Bundle
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.activity.addCallback
import androidx.appcompat.app.AppCompatActivity

class PortalActivity : AppCompatActivity() {

     private lateinit var web: WebView

     @SuppressLint("SetJavaScriptEnabled")
     override fun onCreate(savedInstanceState: Bundle?) {
         super.onCreate(savedInstanceState)
         title = "Student Portal"
         supportActionBar?.setDisplayHomeAsUpEnabled(true)

          web = WebView(this)
          setContentView(web)
          web.webViewClient = WebViewClient()                           // keep navigation inside the app
          web.settings.javaScriptEnabled = true                          // only for sites you trust
          web.loadUrl(PORTAL_URL)

          onBackPressedDispatcher.addCallback(this) {
              if (web.canGoBack()) web.goBack() else finish()
          }
     }

     companion object {
         // Change this to your institution's student portal address.
         private const val PORTAL_URL = "https://www.mua.ac.ke"
     }
}
