package com.example.finalreview.viewmodels

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.finalreview.data.Habit
import com.example.finalreview.data.HabitFileStorage
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class HabitViewModel(application: Application): AndroidViewModel(application) {
    val fakeHabits = listOf(
        Habit(
            id = 1,
            name = "Workout",
            goal = "30 minutes",
            time = "7:00 AM"
        ),
        Habit(
            id = 2,
            name = "Read Book",
            goal = "20 pages",
            time = "9:00 PM"
        ),
        Habit(
            id = 3,
            name = "Meditation",
            goal = "10 minutes",
            time = "6:30 AM"
        ),
        Habit(
            id = 4,
            name = "Drink Water",
            goal = "2L per day",
            time = "All day"
        )
    )
    private val _habits = MutableStateFlow<List<Habit>>(emptyList())
    val habits: StateFlow<List<Habit>> = _habits.asStateFlow()

    init { loadHabitsFromFile() }

    private fun loadHabitsFromFile() {
        viewModelScope.launch {
            val loaded = withContext(Dispatchers.IO) {
                HabitFileStorage.loadHabits(getApplication())
            }
            _habits.value = loaded
        }
    }
    private fun persistHabits(list: List<Habit>) {
        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                HabitFileStorage.saveHabits(getApplication(), list)
            }
        }
    }

    fun addHabit(name: String, goal: String, time: String) {
        val updated = _habits.value + Habit(name = name, goal = goal, time = time)
        _habits.value = updated;
        persistHabits(updated)
    }
}