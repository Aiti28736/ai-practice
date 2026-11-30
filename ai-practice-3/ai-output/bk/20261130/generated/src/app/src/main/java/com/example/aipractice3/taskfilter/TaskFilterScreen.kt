package com.example.aipractice3.taskfilter

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun TaskFilterScreen(viewModel: TaskFilterViewModel, modifier: Modifier = Modifier) {
    val state by viewModel.uiState.collectAsState()
    var localFilter by remember { mutableStateOf("すべて") }

    Column(
        modifier = modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("タスク一覧")
        OutlinedTextField(
            value = state.search,
            onValueChange = viewModel::updateSearch,
            label = { Text("検索") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        FilterChip(
            selected = localFilter == "未完了のみ",
            onClick = {
                localFilter = if (localFilter == "未完了のみ") "すべて" else "未完了のみ"
                viewModel.setShowOnlyOpen(localFilter == "未完了のみ")
            },
            label = { Text("未完了のみ") }
        )
        Button(onClick = viewModel::clearCompleted, modifier = Modifier.fillMaxWidth()) {
            Text("完了済みを削除")
        }
        state.errorMessage?.let { Text(it) }
        if (state.isLoading) {
            Text("読み込み中...")
        } else if (state.tasks.isEmpty()) {
            Text("該当するタスクはありません")
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(state.tasks, key = { it.title }) { task ->
                    Text("${if (task.completed) "[完了] " else "[未完了] "}${task.title} - ${task.dueDate}")
                }
            }
        }
    }
}
