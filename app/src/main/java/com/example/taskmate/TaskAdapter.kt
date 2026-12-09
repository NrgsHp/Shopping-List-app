package com.example.taskmate

import android.graphics.Paint
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.taskmate.data.Task
import com.example.taskmate.databinding.ItemTaskBinding

private object TaskDiff : DiffUtil.ItemCallback<Task>() {
    override fun areItemsTheSame(old: Task, new: Task) = old.id == new.id
    override fun areContentsTheSame(old: Task, new: Task) = old == new
}

class TaskAdapter(
    private val onToggle: (Task) -> Unit,
    private val onDelete: (Task) -> Unit
) : ListAdapter<Task, TaskAdapter.VH>(TaskDiff) {

    class VH(val b: ItemTaskBinding) : RecyclerView.ViewHolder(b.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        VH(ItemTaskBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun onBindViewHolder(holder: VH, position: Int) {
        val task = getItem(position)
        with(holder.b) {
            tvTitle.text = task.title
            tvTitle.paintFlags =
                if (task.done) tvTitle.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
                else tvTitle.paintFlags and Paint.STRIKE_THRU_TEXT_FLAG.inv()

            checkDone.setOnCheckedChangeListener(null)
            checkDone.isChecked = task.done
            checkDone.setOnCheckedChangeListener { _, _ -> onToggle(task) }

            btnDelete.setOnClickListener { onDelete(task) }
        }
    }
}
