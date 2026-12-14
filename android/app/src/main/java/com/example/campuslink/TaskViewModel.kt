package com.example.campuslink

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData

class TaskViewModel(app: Application) : AndroidViewModel(app) {

     private val repo = TaskRepository(app)
     private val _tasks = MutableLiveData<List<Task>>(emptyList())
     val tasks: LiveData<List<Task>> = _tasks

     init {
         repo.load { _tasks.value = it.sortedForDisplay() }
     }

     
    fun add(title: String, course: String, dueDate: Long) {
    val task = Task(System.currentTimeMillis(), title, course, dueDate)
    repo.add(task)
    refresh()

     val remindAt = dueDate - 12L * 60 * 60 * 1000
     if (remindAt > System.currentTimeMillis()) {
         ReminderScheduler.schedule(getApplication<Application>(), task.id.toInt(), title, remindAt)
     }
}

     fun toggle(id: Long) {
         repo.toggle(id)
         refresh()
     }

     fun delete(id: Long) {
         repo.delete(id)
         refresh()
     }

     private fun refresh() {
         _tasks.value = repo.all().sortedForDisplay()
     }
}
