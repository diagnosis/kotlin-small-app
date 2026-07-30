package com.example.todoapp

import java.util.concurrent.atomic.AtomicLong

// CONCEPT: a data class gives value semantics (equals/hashCode/copy) — `copy(done = ...)`
// lets the repository toggle a task immutably instead of mutating fields in place.
data class Task(
    val id: Long,
    val title: String,
    val done: Boolean = false,
) {
    // CONCEPT: a companion object holds "static-like" members; here it acts as a
    // factory that owns id generation so callers can't create colliding ids.
    companion object {
        private val nextId = AtomicLong(1L)

        fun create(title: String): Task = Task(id = nextId.getAndIncrement(), title = title.trim())
    }
}
