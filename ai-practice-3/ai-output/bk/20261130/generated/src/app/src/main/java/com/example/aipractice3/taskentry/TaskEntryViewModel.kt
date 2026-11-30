package com.example.aipractice3.taskentry

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class TaskEntryUiState(
    val title: String = "",
    val dueDate: String = "",
    val priority: String = "通常",
    val isSaving: Boolean = false,
    val isSaved: Boolean = false,
    val errorMessage: String? = null
)

class TaskEntryViewModel(
    private val useCase: TaskEntryUseCase = TaskEntryUseCase()
) {
    private val _uiState = MutableStateFlow(TaskEntryUiState())
    val uiState: StateFlow<TaskEntryUiState> = _uiState.asStateFlow()

    fun updateTitle(title: String) {
        _uiState.update { it.copy(title = title, isSaved = false, errorMessage = null) }
    }

    fun updateDueDate(dueDate: String) {
        _uiState.update { it.copy(dueDate = dueDate, isSaved = false, errorMessage = null) }
    }

    fun updatePriority(priority: String) {
        _uiState.update { it.copy(priority = priority) }
    }

    fun canSave(): Boolean {
        val state = _uiState.value
        return !state.isSaving &&
            state.title.trim().isNotEmpty()
    }

    fun save() {
        val state = _uiState.value
        if (!canSave()) return
        _uiState.update { it.copy(isSaving = true, isSaved = false, errorMessage = null) }
        val result = useCase.execute(state.title, state.dueDate, state.priority)
        result.fold(
            onSuccess = {
                _uiState.update {
                    it.copy(
                        isSaving = false,
                        isSaved = true,
                        title = "",
                        dueDate = ""
                    )
                }
            },
            onFailure = { error ->
                _uiState.update {
                    it.copy(isSaving = false, errorMessage = error.message ?: "登録に失敗しました")
                }
            }
        )
    }
}
