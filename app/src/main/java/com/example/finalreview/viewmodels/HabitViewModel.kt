package com.example.finalreview.viewmodels

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.example.finalreview.data.Habit
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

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
    private val _habits = MutableStateFlow<List<Habit>>(fakeHabits)

    val habits: StateFlow<List<Habit>> = _habits.asStateFlow()

    fun addHabit(name: String, goal: String, time: String) {
        _habits.value += Habit(name = name, goal = goal, time = time)
    }
}