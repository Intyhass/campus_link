package com.example.campuslink

import android.graphics.Paint
import android.text.format.DateFormat
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.campuslink.databinding.ItemTaskBinding

class TaskAdapter(
    private val onToggle: (Task) -> Unit,
    private val onDelete: (Task) -> Unit
) : ListAdapter<Task, TaskAdapter.VH>(Diff) {

     object Diff : DiffUtil.ItemCallback<Task>() {
         override fun areItemsTheSame(a: Task, b: Task) = a.id == b.id
         override fun areContentsTheSame(a: Task, b: Task) = a == b
     }

     class VH(val b: ItemTaskBinding) : RecyclerView.ViewHolder(b.root)

     override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH =
         VH(ItemTaskBinding.inflate(LayoutInflater.from(parent.context), parent, false))

     override fun onBindViewHolder(holder: VH, position: Int) {
         val task = getItem(position)
         with(holder.b) {
             tvTitle.text = task.title
             val due = DateFormat.format("EEE, d MMM", task.dueDate)
             tvMeta.text = "${task.course} | Due $due"

                tvTitle.paintFlags =
                    if (task.done) tvTitle.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
                    else tvTitle.paintFlags and Paint.STRIKE_THRU_TEXT_FLAG.inv()

                cbDone.setOnCheckedChangeListener(null)   // avoid firing while recycling
                cbDone.isChecked = task.done
                cbDone.setOnCheckedChangeListener { _, _ -> onToggle(task) }

                btnDelete.setOnClickListener { onDelete(task) }










          }
     }
}
