package com.example.myapplication.model

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.example.myapplication.R

enum class TaskStatus {
    PENDING,
    IN_PROGRESS,
    DONE
}

class Task(
    val title: String,
    val duration: String,
    val image: Int,
    status: TaskStatus = TaskStatus.PENDING
) {
    var status by mutableStateOf(status)
}

object TaskData {
    fun getTasks(): MutableList<Task> {
        return mutableListOf(
            Task("UI Design", "120 menit", R.drawable.task_ui),
            Task("Analisis Sistem", "90 menit", R.drawable.task_analisis),
            Task("Ngoding", "150 menit", R.drawable.task),
            Task("Membaca", "60 menit", R.drawable.task_read)
        )
    }
}