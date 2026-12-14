package com.example.workoutdiary.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import com.example.workoutdiary.data.Exercise
import com.example.workoutdiary.ui.components.EmptyText
import com.example.workoutdiary.ui.components.ExerciseCard

// Экран справочника упражнений
@Composable
fun ExercisesScreen(exercises: List<Exercise>) {
    if (exercises.isEmpty()) {
        EmptyText("Упражнений нет. Нажмите «+», чтобы добавить.")
    } else {
        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(exercises, key = { it.id }) { exercise ->
                ExerciseCard(exercise)
            }
        }
    }
}