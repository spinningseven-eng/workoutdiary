package com.example.workoutdiary.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import com.example.workoutdiary.data.Workout
import com.example.workoutdiary.ui.components.EmptyText
import com.example.workoutdiary.ui.components.WorkoutCard

// Экран со списком тренировок
@Composable
fun WorkoutsScreen(
    workouts: List<Workout>,
    onOpen: (Workout) -> Unit,
    onDelete: (Workout) -> Unit
) {
    if (workouts.isEmpty()) {
        EmptyText("Тренировок пока нет. Нажмите «+», чтобы добавить первую.")
    } else {
        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(workouts, key = { it.id }) { workout ->
                WorkoutCard(
                    workout = workout,
                    onClick = { onOpen(workout) },
                    onDelete = { onDelete(workout) }
                )
            }
        }
    }
}