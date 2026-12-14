package com.example.workoutdiary.data

// Упражнение из справочника (таблица Exercises)
data class Exercise(
    val id: Long,
    val name: String,
    val muscleGroup: String
)

// Тренировка (таблица Workouts).
// setsCount - количество подходов, считается запросом, в таблице его нет
data class Workout(
    val id: Long,
    val date: String,
    val notes: String?,
    val setsCount: Int
)

// Подход для показа на экране (таблица WorkoutSets + название упражнения)
data class SetItem(
    val id: Long,
    val exerciseName: String,
    val weight: Double,
    val reps: Int
)