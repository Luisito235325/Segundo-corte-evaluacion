package com.example.taskvmg2.ui.viewmodel

import androidx.lifecycle.ViewModel
import com.example.taskvmg2.ui.model.Priority
import com.example.taskvmg2.ui.model.Task
import com.example.taskvmg2.ui.model.TaskStatus
import com.example.taskvmg2.ui.repository.TaskRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class TaskViewModel : ViewModel() {
    private val repository = TaskRepository()

    // Encapsulamiento del estado (Mutable privado, Inmutable público)
    private val _tasksState = MutableStateFlow<List<Task>>(emptyList())
    val tasksState: StateFlow<List<Task>> = _tasksState.asStateFlow()

    init {
        updateTaskList()
    }

    private fun updateTaskList() {
        _tasksState.value = repository.getTasks()
    }

    fun addTask(title: String, description: String, priority: Priority) {
        if (title.isBlank()) return
        val newTask = Task(title = title, description = description, priority = priority)
        repository.addTask(newTask)
        updateTaskList()
    }

    fun toggleTaskStatus(task: Task) {
        val newStatus = if (task.status == TaskStatus.PENDING) TaskStatus.COMPLETED else TaskStatus.PENDING
        repository.updateTask(task.copy(status = newStatus))
        updateTaskList()
    }

    fun deleteTask(taskId: String) {
        repository.deleteTask(taskId)
        updateTaskList()
    }
}