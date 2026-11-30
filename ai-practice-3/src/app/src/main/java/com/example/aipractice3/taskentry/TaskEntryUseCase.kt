package com.example.aipractice3.taskentry

class TaskEntryUseCase(
    private val repository: TaskEntryRepository = TaskEntryRepository()
) {
    fun execute(title: String, dueDate: String, priority: String): Result<Unit> {
        val normalizedTitle = title.trim()
        if (normalizedTitle.isEmpty()) {
            return Result.failure(IllegalArgumentException("タイトルを入力してください"))
        }
        if (normalizedTitle.length > 30) {
            return Result.failure(IllegalArgumentException("タイトルは30文字以内です"))
        }
        return repository.saveTask(TaskDto(normalizedTitle, dueDate, priority))
    }
}
