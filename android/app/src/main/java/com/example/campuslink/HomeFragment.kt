package com.example.campuslink

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.example.campuslink.databinding.FragmentHomeBinding

class HomeFragment : Fragment() {

     private var _binding: FragmentHomeBinding? = null
     private val binding get() = _binding!!
     private val vm: TaskViewModel by activityViewModels()

     override fun onCreateView(
         inflater: LayoutInflater,
         container: ViewGroup?,
         savedInstanceState: Bundle?
     ): View {
         _binding = FragmentHomeBinding.inflate(inflater, container, false)
         return binding.root
     }

     override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
         vm.tasks.observe(viewLifecycleOwner) { list ->
             val pending = list.count { !it.done }
             binding.tvSummary.text =
                 resources.getQuantityString(R.plurals.pending_tasks, pending, pending)
         }

          binding.btnDeviceInfo.setOnClickListener {
              val name = binding.etName.text.toString().trim()
              val intent = Intent(requireContext(), DeviceInfoActivity::class.java)
              intent.putExtra(DeviceInfoActivity.EXTRA_NAME, name)
              startActivity(intent)
          }











          binding.btnCallHelpDesk.setOnClickListener {
              val dial = Intent(Intent.ACTION_DIAL, Uri.parse("tel:+254700000000"))
              try {
                  startActivity(dial)
              } catch (e: ActivityNotFoundException) {
                  Toast.makeText(requireContext(), R.string.no_dialer, Toast.LENGTH_SHORT).show()
              }
          }
      }

      override fun onDestroyView() {
          super.onDestroyView()
          _binding = null
      }
}
