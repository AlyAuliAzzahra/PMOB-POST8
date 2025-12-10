package com.alya.pmob_post8

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class TaskAdapter(
    private val list: ArrayList<TaskModel>,
    private val onDelete: (TaskModel) -> Unit,
    private val onCheck: (TaskModel, Boolean) -> Unit,
    private val onEdit: (TaskModel) -> Unit
) : RecyclerView.Adapter<TaskAdapter.ViewHolder>() {

    class ViewHolder(v: View) : RecyclerView.ViewHolder(v) {
        val title = v.findViewById<TextView>(R.id.tvTitle)
        val description = v.findViewById<TextView>(R.id.tvDesc)
        val dueDate = v.findViewById<TextView>(R.id.tvDate)
        val checkDone = v.findViewById<CheckBox>(R.id.cbDone)
        val delete = v.findViewById<ImageView>(R.id.btnDelete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val v = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_task, parent, false)
        return ViewHolder(v)
    }

    override fun getItemCount() = list.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val task = list[position]

        holder.title.text = task.title
        holder.description.text = task.description
        holder.dueDate.text = task.dueDate
        holder.checkDone.isChecked = task.isDone

        holder.itemView.setOnClickListener {
            onEdit(task)
        }

        holder.delete.setOnClickListener {
            onDelete(task)
        }

        holder.checkDone.setOnCheckedChangeListener { _, checked ->
            onCheck(task, checked)
        }
    }
}
