package com.example.finalreview.data

import java.util.concurrent.atomic.AtomicLong

data class Habit(
    val id: Long = idCounter.getAndIncrement(),
    val name: String,
    val goal: String,
    val time: String
) {
    companion object {
        private val idCounter = AtomicLong(System.currentTimeMillis())
    }
}