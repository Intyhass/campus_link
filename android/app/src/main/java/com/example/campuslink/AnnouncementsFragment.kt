package com.example.campuslink

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.campuslink.databinding.FragmentAnnouncementsBinding

class AnnouncementsFragment : Fragment() {

     private var _binding: FragmentAnnouncementsBinding? = null
     private val binding get() = _binding!!
     private val vm: AnnouncementsViewModel by viewModels()

     override fun onCreateView(
         inflater: LayoutInflater,
         container: ViewGroup?,
         savedInstanceState: Bundle?
     ): View {
         _binding = FragmentAnnouncementsBinding.inflate(inflater, container, false)
         return binding.root
     }

     override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
         val adapter = AnnouncementAdapter()
         binding.recycler.layoutManager = LinearLayoutManager(requireContext())
         binding.recycler.adapter = adapter
         binding.swipe.setOnRefreshListener { vm.refresh() }

          vm.items.observe(viewLifecycleOwner) { adapter.submitList(it) }
          vm.loading.observe(viewLifecycleOwner) { binding.swipe.isRefreshing = it }
          vm.message.observe(viewLifecycleOwner) { msg ->
              binding.tvMessage.text = msg.orEmpty()










                binding.tvMessage.visibility = if (msg.isNullOrEmpty()) View.GONE else View.VISIBLE
          }

          if (vm.items.value.isNullOrEmpty()) vm.refresh()
     }

     override fun onDestroyView() {
         super.onDestroyView()
         _binding = null
     }
}
