package com.example.aipractice3.taskfilter

class TaskFilterUseCase(
    private val repository: TaskFilterRepository = TaskFilterRepository()
) {
    fun execute(search: String, showOnlyOpen: Boolean): List<TaskItemDto> =
        repository.tasks().filter { task ->
            (!showOnlyOpen || !task.completed) &&
                task.title.contains(search, ignoreCase = true)
        }

    fun clearCompleted(): Result<Unit> = repository.clearCompleted()
}
