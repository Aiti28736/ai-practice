package com.example.aipractice3.taskentry

class TaskEntryRepository(
    private val apiService: TaskEntryApiService = TaskEntryApiService()
) {
    fun saveTask(task: TaskDto): Result<Unit> = apiService.save(task)
    fun savedTasks(): List<TaskDto> = apiService.snapshot()
}
