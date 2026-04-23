package com.example.finalreview

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.finalreview.screens.HabitList
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HabitList()
        }
    }
}

/*
* Question 1:
* Step 1: Create Model (data directory) + View Model (view model directory + ListScreen (screen dir)
* Step 2: Model must have id, ListScreen calls View Model
* Step 3: Display as Main Activity
* */

