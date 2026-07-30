package com.example.todoapp

import android.graphics.Paint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

// CONCEPT: `onTap: (Task) -> Unit` is a function type — the adapter stays a dumb view
// binder and the activity injects the behaviour as a lambda (higher-order function).
class TaskAdapter(
    private val onTap: (Task) -> Unit,
) : RecyclerView.Adapter<TaskAdapter.TaskViewHolder>() {

    private val tasks = mutableListOf<Task>()

    fun submit(newTasks: List<Task>) {
        tasks.clear()
        tasks.addAll(newTasks)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TaskViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_task, parent, false)
        return TaskViewHolder(view)
    }

    override fun onBindViewHolder(holder: TaskViewHolder, position: Int) {
        holder.bind(tasks[position])
    }

    override fun getItemCount(): Int = tasks.size

    // CONCEPT: an inner ViewHolder caches row view lookups so RecyclerView can recycle
    // rows without repeated findViewById calls.
    inner class TaskViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        private val titleView: TextView = itemView.findViewById(R.id.text_task)

        fun bind(task: Task) {
            titleView.text = if (task.done) "✓ ${task.title}" else task.title
            titleView.paintFlags = if (task.done) {
                titleView.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
            } else {
                titleView.paintFlags and Paint.STRIKE_THRU_TEXT_FLAG.inv()
            }
            itemView.setOnClickListener { onTap(task) }
        }
    }
}
