package com.example.taskvmg2.ui.repository

import com.example.taskvmg2.ui.model.Priority
import com.example.taskvmg2.ui.model.Task
import com.example.taskvmg2.ui.model.TaskStatus

class TaskRepository {
    // Lista en memoria simulando una base de datos
    private val tasks = mutableListOf<Task>()

    init {
        // Tareas de ejemplo iniciales para que la app no aparezca vacía
        tasks.add(Task(title = "Estudiar para POO 2", description = "Repasar patrones de diseño", priority = Priority.HIGH))
        tasks.add(Task(title = "Proyecto de Android", description = "Terminar interfaces en Compose", priority = Priority.MEDIUM))
    }

    fun getTasks(): List<Task> = tasks.toList()

    fun addTask(task: Task) {
        tasks.add(task)
    }

    fun updateTask(updatedTask: Task) {
        val index = tasks.indexOfFirst { it.id == updatedTask.id }
        if (index != -1) {
            tasks[index] = updatedTask
        }
    }

    fun deleteTask(taskId: String) {
        tasks.removeAll { it.id == taskId }
    }
}