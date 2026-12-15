package com.example.workoutdiary.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import com.example.workoutdiary.data.SetItem
import com.example.workoutdiary.data.WorkoutItem
import com.example.workoutdiary.ui.components.EmptyText
import com.example.workoutdiary.ui.components.SetCard

// Экран одной тренировки: сверху дата и заметка, ниже список подходов
@Composable
fun WorkoutDetailScreen(
    workout: WorkoutItem,
    sets: List<SetItem>,
    onDeleteSet: (SetItem) -> Unit
) {
    if (sets.isEmpty()) {
        EmptyText("${workout.date}\n\nПодходов пока нет. Нажмите «+», чтобы добавить.")
    } else {
        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Первый элемент списка - шапка с датой и заметкой
            item {
                Text(workout.date, style = MaterialTheme.typography.titleLarge)
                if (workout.notes != null) {
                    Text(workout.notes, style = MaterialTheme.typography.bodyMedium)
                }
            }
            // Дальше - подходы с номерами
            itemsIndexed(sets, key = { _, item -> item.id }) { index, item ->
                SetCard(number = index + 1, item = item, onDelete = { onDeleteSet(item) })
            }
        }
    }
}