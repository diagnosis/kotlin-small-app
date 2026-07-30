package com.example.todoapp

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class TaskActivity : AppCompatActivity() {

    private val repository: TaskRepository = InMemoryTaskRepository

    private lateinit var countText: TextView
    private lateinit var adapter: TaskAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_task)

        val welcomeText = findViewById<TextView>(R.id.text_welcome)
        val taskInput = findViewById<EditText>(R.id.input_task)
        val addButton = findViewById<Button>(R.id.btn_add)
        val taskList = findViewById<RecyclerView>(R.id.list_tasks)
        countText = findViewById(R.id.text_count)

        val username = intent.getStringExtra(EXTRA_USERNAME).orEmpty()
        welcomeText.text = getString(R.string.welcome_format, username)

        adapter = TaskAdapter(onTap = { task ->
            repository.toggle(task.id)
            render()
        })
        taskList.layoutManager = LinearLayoutManager(this)
        taskList.adapter = adapter

        addButton.setOnClickListener {
            val title = taskInput.text.toString()
            if (title.isNotBlank()) {
                repository.add(title)
                taskInput.text.clear()
                render()
            }
        }

        render()
    }

    private fun render() {
        adapter.submit(repository.tasks())
        countText.text = getString(R.string.active_count_format, repository.activeCount())
    }

    companion object {
        private const val EXTRA_USERNAME = "extra_username"

        fun newIntent(context: Context, username: String): Intent =
            Intent(context, TaskActivity::class.java).putExtra(EXTRA_USERNAME, username)
    }
}
