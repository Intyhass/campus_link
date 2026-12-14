package com.example.campuslink

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.campuslink.databinding.ItemAnnouncementBinding

class AnnouncementAdapter :
    ListAdapter<Announcement, AnnouncementAdapter.VH>(Diff) {

     object Diff : DiffUtil.ItemCallback<Announcement>() {
         override fun areItemsTheSame(a: Announcement, b: Announcement) = a.id == b.id
         override fun areContentsTheSame(a: Announcement, b: Announcement) = a == b
     }

     class VH(val b: ItemAnnouncementBinding) : RecyclerView.ViewHolder(b.root)

     override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH =
         VH(ItemAnnouncementBinding.inflate(LayoutInflater.from(parent.context), parent, false))

     override fun onBindViewHolder(holder: VH, position: Int) {
         val item = getItem(position)
         holder.b.tvTitle.text = item.title.replaceFirstChar { it.uppercase() }
         holder.b.tvBody.text = item.body
     }
}
