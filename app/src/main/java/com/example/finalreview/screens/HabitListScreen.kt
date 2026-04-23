package com.example.finalreview.screens
import android.widget.Button
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.finalreview.ui.HabitItem
import com.example.finalreview.viewmodels.HabitViewModel

@Composable
fun HabitListScreen (onAddHabitClick: () -> Unit, viewModel: HabitViewModel) {
    val habits by viewModel.habits.collectAsStateWithLifecycle()
    Column(
        modifier = Modifier
            .fillMaxSize()
            .systemBarsPadding()
    ) {
        Button(
            onClick = onAddHabitClick,
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Text("Add Habit")
        }
        LazyColumn {
            items(items = habits, key = { it.id }) { habit ->
                HabitItem(habit = habit)
            }
        }
    }
}