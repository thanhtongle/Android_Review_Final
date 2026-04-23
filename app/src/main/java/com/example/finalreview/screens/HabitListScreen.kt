package com.example.finalreview.screens
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.finalreview.ui.HabitItem
import com.example.finalreview.viewmodels.HabitViewModel
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun HabitList (viewModel: HabitViewModel = viewModel()) {
    val habits by viewModel.habits.collectAsStateWithLifecycle()
    LazyColumn {
        items(items = habits, key = { it.id }) { habit ->
            HabitItem(habit = habit)
        }
    }
}