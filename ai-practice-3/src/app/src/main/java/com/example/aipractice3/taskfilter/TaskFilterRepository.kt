package com.example.aipractice3.taskfilter

class TaskFilterRepository(
    private val apiService: TaskFilterApiService = TaskFilterApiService()
) {
    fun tasks(): List<TaskItemDto> = apiService.loadTasks()
    fun clearCompleted(): Result<Unit> = apiService.clearCompleted()
}
