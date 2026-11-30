package com.example.aipractice3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.aipractice3.ui.theme.AIPractice3Theme
import com.example.aipractice3.taskentry.TaskEntryScreen
import com.example.aipractice3.taskentry.TaskEntryViewModel
import com.example.aipractice3.taskfilter.TaskFilterScreen
import com.example.aipractice3.taskfilter.TaskFilterViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AIPractice3Theme {
                var selectedTab by remember { mutableIntStateOf(0) }
                val entryViewModel = remember { TaskEntryViewModel() }
                val filterViewModel = remember { TaskFilterViewModel() }
                Scaffold(
                    bottomBar = {
                        NavigationBar {
                            NavigationBarItem(
                                selected = selectedTab == 0,
                                onClick = { selectedTab = 0 },
                                icon = {},
                                label = { Text("タスク登録") }
                            )
                            NavigationBarItem(
                                selected = selectedTab == 1,
                                onClick = { selectedTab = 1 },
                                icon = {},
                                label = { Text("タスク一覧") }
                            )
                        }
                    }
                ) { innerPadding ->
                    when (selectedTab) {
                        0 -> TaskEntryScreen(entryViewModel, Modifier.padding(innerPadding))
                        1 -> TaskFilterScreen(filterViewModel, Modifier.padding(innerPadding))
                    }
                }
            }
        }
    }
}