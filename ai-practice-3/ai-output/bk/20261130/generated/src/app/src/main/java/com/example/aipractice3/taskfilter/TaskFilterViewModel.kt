package com.example.aipractice3.taskfilter

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class TaskFilterUiState(
    val search: String = "",
    val showOnlyOpen: Boolean = false,
    val tasks: List<TaskItemDto> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)

class TaskFilterViewModel(
    private val useCase: TaskFilterUseCase = TaskFilterUseCase()
) {
    private val _uiState = MutableStateFlow(TaskFilterUiState())
    val uiState: StateFlow<TaskFilterUiState> = _uiState.asStateFlow()

    init {
        load()
    }

    fun updateSearch(search: String) {
        _uiState.update { it.copy(search = search, tasks = useCase.execute(search, it.showOnlyOpen)) }
    }

    fun setShowOnlyOpen(showOnlyOpen: Boolean) {
        _uiState.update { it.copy(showOnlyOpen = showOnlyOpen, tasks = useCase.execute(it.search, showOnlyOpen)) }
    }

    fun load() {
        _uiState.update { it.copy(isLoading = true, errorMessage = null) }
        val tasks = useCase.execute(_uiState.value.search, _uiState.value.showOnlyOpen)
        _uiState.update { it.copy(isLoading = false, tasks = tasks) }
    }

    fun clearCompleted() {
        useCase.clearCompleted().fold(
            onSuccess = { load() },
            onFailure = { _uiState.update { state -> state.copy(errorMessage = "完了済みタスクを削除できませんでした") } }
        )
    }
}
