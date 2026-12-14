package com.example.campuslink

import android.os.Bundle
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment

class PlaceholderFragment : Fragment() {

     override fun onCreateView(
         inflater: LayoutInflater,
         container: ViewGroup?,
         savedInstanceState: Bundle?
     ): View {










          return TextView(requireContext()).apply {
              text = arguments?.getString(ARG_TITLE).orEmpty()
              gravity = Gravity.CENTER
              textSize = 20f
          }
     }

     companion object {
         private const val ARG_TITLE = "title"

          fun newInstance(title: String) = PlaceholderFragment().apply {
              arguments = bundleOf(ARG_TITLE to title)
          }
     }
}
