package com.example.taskvmg2.ui.model

import java.util.UUID

enum class Priority { LOW, MEDIUM, HIGH }
enum class TaskStatus { PENDING, COMPLETED }

data class Task(
    val id: String = UUID.randomUUID().toString(),
    val title: String,
    val description: String,
    val priority: Priority,
    val status: TaskStatus = TaskStatus.PENDING
)