package com.example.aipractice3.taskfilter

class TaskFilterApiService {
    fun loadTasks(): List<TaskItemDto> = listOf(
        TaskItemDto("資料の確認", "2026-12-02", false),
        TaskItemDto("設計レビュー", "2026-12-04", true),
        TaskItemDto("テストケース作成", "2026-12-06", false)
    )

    fun clearCompleted(): Result<Unit> = Result.success(Unit)
}

data class TaskItemDto(
    val title: String,
    val dueDate: String,
    val completed: Boolean
)
