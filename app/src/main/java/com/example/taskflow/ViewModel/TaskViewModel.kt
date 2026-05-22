package com.example.taskflow.ViewModel

import androidx.lifecycle.ViewModel
import com.example.taskflow.Model.Task
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class TaskViewModel : ViewModel() {

    private val _tasks = MutableStateFlow<List<Task>>(emptyList())
    val tasks: StateFlow<List<Task>> = _tasks

    private var nextId = 1

    fun addTask(title: String, description: String, priority: String) {
        val newTask = Task(
            id = nextId++,
            title = title,
            description = description,
            priority = priority,
            isCompleted = false
        )

        _tasks.value = _tasks.value + newTask
    }

    fun deleteTask(taskId: Int) {
        _tasks.value = _tasks.value.filter { it.id != taskId }
    }

    fun markTaskCompleted(taskId: Int) {
        _tasks.value = _tasks.value.map { task ->
            if (task.id == taskId) {
                task.copy(isCompleted = !task.isCompleted)
            } else {
                task
            }
        }
    }

    fun updateTask(
        taskId: Int,
        title: String,
        description: String,
        priority: String
    ) {
        _tasks.value = _tasks.value.map { task ->
            if (task.id == taskId) {
                task.copy(
                    title = title,
                    description = description,
                    priority = priority
                )
            } else {
                task
            }
        }
    }

    fun getTaskById(taskId: Int): Task? {
        return _tasks.value.find { it.id == taskId }
    }
}