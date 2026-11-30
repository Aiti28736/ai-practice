package com.example.aipractice3.taskentry

class TaskEntryApiService {
    private var savedTasks: List<TaskDto> = emptyList()

    fun save(task: TaskDto): Result<Unit> {
        if (task.title.length > 30) {
            return Result.failure(IllegalArgumentException("タイトルは30文字以内です"))
        }
        savedTasks = savedTasks + task
        return Result.success(Unit)
    }

    fun snapshot(): List<TaskDto> = savedTasks
}

data class TaskDto(
    val title: String,
    val dueDate: String,
    val priority: String
)
