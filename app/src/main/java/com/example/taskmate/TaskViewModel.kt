package com.example.taskmate

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.taskmate.data.AppDatabase
import com.example.taskmate.data.Task
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class TaskViewModel(app: Application) : AndroidViewModel(app) {
    private val dao = AppDatabase.get(app).taskDao()

    val tasks: StateFlow<List<Task>> = dao.observeAll()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    fun add(title: String) {
        if (title.isBlank()) return
        viewModelScope.launch { dao.insert(Task(title = title.trim())) }
    }

    fun toggle(task: Task) {
        viewModelScope.launch { dao.update(task.copy(done = !task.done)) }
    }

    fun delete(task: Task) {
        viewModelScope.launch { dao.delete(task) }
    }
}
