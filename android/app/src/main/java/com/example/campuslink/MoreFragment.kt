package com.example.campuslink
import android.content.Intent

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast










import androidx.fragment.app.Fragment
import com.example.campuslink.databinding.FragmentMoreBinding

class MoreFragment : Fragment() {

     private var _binding: FragmentMoreBinding? = null
     private val binding get() = _binding!!

     override fun onCreateView(
         inflater: LayoutInflater,
         container: ViewGroup?,
         savedInstanceState: Bundle?
     ): View {
         _binding = FragmentMoreBinding.inflate(inflater, container, false)
         return binding.root
     }

     override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
         binding.btnTestReminder.setOnClickListener {
             val ctx = requireContext()
             val at = System.currentTimeMillis() + 10_000
             ReminderScheduler.schedule(ctx, 9999, getString(R.string.test_reminder_text), at)
             Toast.makeText(ctx, R.string.reminder_set, Toast.LENGTH_SHORT).show()
         }
binding.btnLab.setOnClickListener {
    startActivity(Intent(requireContext(), LabActivity::class.java))
}
binding.btnPortal.setOnClickListener {
    startActivity(Intent(requireContext(), PortalActivity::class.java))
}
binding.btnAbout.setOnClickListener {
    startActivity(Intent(requireContext(), AboutActivity::class.java))
}
    }

    override fun onDestroyView() {
         super.onDestroyView()
         _binding = null
     }
}
