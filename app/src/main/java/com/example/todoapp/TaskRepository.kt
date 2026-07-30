package com.example.todoapp

// CONCEPT: programming against an interface keeps activities decoupled from storage;
// a fake or in-memory implementation can be swapped in for tests.
interface TaskRepository {
    fun tasks(): List<Task>
    fun add(title: String): Task
    fun toggle(id: Long)
    fun activeCount(): Int
    fun clear()
}

// CONCEPT: an `object` implementation is a process-wide singleton — the simplest way
// to share state between screens without a DI framework.
object InMemoryTaskRepository : TaskRepository {

    // CONCEPT: the backing MutableList is private; the interface only ever exposes a
    // read-only List copy, so callers cannot mutate internal state directly.
    private val items = mutableListOf<Task>()

    override fun tasks(): List<Task> = items.toList()

    override fun add(title: String): Task {
        val task = Task.create(title)
        items.add(task)
        return task
    }

    override fun toggle(id: Long) {
        val index = items.indexOfFirst { it.id == id }
        if (index >= 0) {
            val task = items[index]
            items[index] = task.copy(done = !task.done)
        }
    }

    override fun activeCount(): Int = items.count { !it.done }

    // Resets all state so instrumentation tests can start from a clean slate.
    override fun clear() {
        items.clear()
    }
}
