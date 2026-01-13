package com.example.notesapp.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import androidx.recyclerview.widget.RecyclerView
import com.example.notesapp.model.ChecklistItem

class ChecklistAdapter(private val items: List<ChecklistItem>) :
    RecyclerView.Adapter<ChecklistAdapter.ViewHolder>() {

    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val checkbox: CheckBox = itemView.findViewById(android.R.id.text1)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val cb = LayoutInflater.from(parent.context)
            .inflate(android.R.layout.simple_list_item_multiple_choice, parent, false)
        return ViewHolder(cb)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = items[position]
        holder.checkbox.text = item.text
        holder.checkbox.isChecked = item.isDone
        holder.checkbox.setOnCheckedChangeListener { _, isChecked ->
            item.isDone = isChecked
        }
    }

    override fun getItemCount(): Int = items.size
}
