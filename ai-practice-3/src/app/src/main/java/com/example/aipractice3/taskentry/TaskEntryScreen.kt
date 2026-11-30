package com.example.aipractice3.taskentry

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

private val priorities = listOf("低", "通常", "高")

@Composable
fun TaskEntryScreen(viewModel: TaskEntryViewModel, modifier: Modifier = Modifier) {
    val state by viewModel.uiState.collectAsState()
    TaskEntryContent(
        state = state,
        canSave = viewModel.canSave(),
        onTitleChange = viewModel::updateTitle,
        onDueDateChange = viewModel::updateDueDate,
        onPriorityChange = viewModel::updatePriority,
        onSave = viewModel::save,
        modifier = modifier
    )
}

@Composable
private fun TaskEntryContent(
    state: TaskEntryUiState,
    canSave: Boolean,
    onTitleChange: (String) -> Unit,
    onDueDateChange: (String) -> Unit,
    onPriorityChange: (String) -> Unit,
    onSave: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("タスク登録")
        OutlinedTextField(
            value = state.title,
            onValueChange = onTitleChange,
            label = { Text("タスク名") },
            supportingText = { Text("${state.title.length}/30") },
            singleLine = true,
            enabled = !state.isSaving,
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = state.dueDate,
            onValueChange = onDueDateChange,
            label = { Text("期限（例: 2026-12-31）") },
            singleLine = true,
            enabled = !state.isSaving,
            modifier = Modifier.fillMaxWidth()
        )
        Text("優先度")
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            priorities.forEach { priority ->
                FilterChip(
                    selected = state.priority == priority,
                    onClick = { onPriorityChange(priority) },
                    label = { Text(priority) },
                    enabled = !state.isSaving
                )
            }
        }
        Button(
            onClick = onSave,
            enabled = canSave,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(if (state.isSaving) "登録中..." else "タスクを登録")
        }
        if (state.isSaved) Text("タスクを登録しました")
        state.errorMessage?.let { Text(it) }
    }
}
