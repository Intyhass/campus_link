package com.example.campuslink

data class Task(
    val id: Long,
    val title: String,
    val course: String,
    val dueDate: Long,                    // epoch milliseconds
    val done: Boolean = false
)











/** Pending tasks first, then the earliest due date first. */
fun List<Task>.sortedForDisplay(): List<Task> =
    sortedWith(compareBy<Task> { it.done }.thenBy { it.dueDate })
