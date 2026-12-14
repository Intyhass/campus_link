package com.example.campuslink
import android.content.Intent

import android.content.DialogInterface
import android.os.Bundle
import android.text.format.DateFormat
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.campuslink.databinding.DialogAddTaskBinding
import com.example.campuslink.databinding.FragmentTasksBinding
import com.google.android.material.datepicker.MaterialDatePicker
import com.google.android.material.dialog.MaterialAlertDialogBuilder

class TasksFragment : Fragment() {

     private var _binding: FragmentTasksBinding? = null
     private val binding get() = _binding!!
     private val vm: TaskViewModel by activityViewModels()

     override fun onCreateView(
         inflater: LayoutInflater,
         container: ViewGroup?,
         savedInstanceState: Bundle?
     ): View {
         _binding = FragmentTasksBinding.inflate(inflater, container, false)
         return binding.root
     }

     override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
         val adapter = TaskAdapter(
             onToggle = { vm.toggle(it.id) },
             onDelete = { vm.delete(it.id) }
         )
         binding.recycler.layoutManager = LinearLayoutManager(requireContext())
         binding.recycler.adapter = adapter

          vm.tasks.observe(viewLifecycleOwner) { list ->
              adapter.submitList(list)
              binding.tvEmpty.visibility = if (list.isEmpty()) View.VISIBLE else View.GONE
          }
          binding.fabAdd.setOnClickListener {
    val count = vm.tasks.value.orEmpty().size
    val premium = PremiumManager.isPremium(requireContext())
    if (!premium && count >= PremiumManager.FREE_TASK_LIMIT) {
        MaterialAlertDialogBuilder(requireContext())
             .setTitle(R.string.limit_title)
             .setMessage(getString(R.string.limit_message, PremiumManager.FREE_TASK_LIMIT))
             .setPositiveButton(R.string.see_premium) { _, _ ->
                 startActivity(Intent(requireContext(), AboutActivity::class.java))
             }
             .setNegativeButton(android.R.string.cancel, null)
             .show()
    } else {
        showAddDialog()
    }
}
     }

     private fun showAddDialog() {
         val form = DialogAddTaskBinding.inflate(layoutInflater)
         var dueMillis = System.currentTimeMillis() + 24L * 60 * 60 * 1000
         form.btnDate.text = DateFormat.format("EEE, d MMM yyyy", dueMillis)

          form.btnDate.setOnClickListener {
              val picker = MaterialDatePicker.Builder.datePicker()
                  .setTitleText("Due date")
                  .build()
              picker.addOnPositiveButtonClickListener { selection ->
                  dueMillis = selection
                  form.btnDate.text = DateFormat.format("EEE, d MMM yyyy", selection)
              }
              picker.show(childFragmentManager, "date")
          }

          val dialog = MaterialAlertDialogBuilder(requireContext())
              .setTitle(R.string.add_task)
              .setView(form.root)
              .setNegativeButton(android.R.string.cancel, null)
              .setPositiveButton(R.string.save, null)   // set below to control closing









                .create()

          dialog.setOnShowListener {
              dialog.getButton(DialogInterface.BUTTON_POSITIVE).setOnClickListener {
                  val title = form.etTitle.text.toString().trim()
                  val course = form.etCourse.text.toString().trim()
                  if (title.isEmpty()) {
                      form.tilTitle.error = getString(R.string.title_required)
                  } else {
                      vm.add(title, course.ifEmpty { "General" }, dueMillis)
                      dialog.dismiss()
                  }
              }
          }
          dialog.show()
      }

      override fun onDestroyView() {
          super.onDestroyView()
          _binding = null
      }
}
