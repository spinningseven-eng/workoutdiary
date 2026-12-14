package com.example.workoutdiary.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.workoutdiary.data.Exercise
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

// Диалог новой тренировки: дата (по умолчанию сегодня) и заметка
@Composable
fun AddWorkoutDialog(onDismiss: () -> Unit, onSave: (String, String) -> Unit) {
    val today = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())
    var date by remember { mutableStateOf(today) }
    var notes by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Новая тренировка") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = date,
                    onValueChange = { date = it },
                    label = { Text("Дата (ГГГГ-ММ-ДД)") }
                )
                OutlinedTextField(
                    value = notes,
                    onValueChange = { notes = it },
                    label = { Text("Заметка (необязательно)") }
                )
            }
        },
        confirmButton = {
            TextButton(
                onClick = { onSave(date.trim(), notes) },
                enabled = date.isNotBlank()
            ) { Text("Сохранить") }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Отмена") } }
    )
}

// Диалог нового подхода: выбор упражнения из списка, вес и повторения
@Composable
fun AddSetDialog(
    exercises: List<Exercise>,
    onDismiss: () -> Unit,
    onSave: (Long, Double, Int) -> Unit
) {
    var selected by remember { mutableStateOf(exercises.firstOrNull()) }
    var menuOpen by remember { mutableStateOf(false) }
    var weight by remember { mutableStateOf("") }
    var reps by remember { mutableStateOf("") }

    // Переводим текст в числа (запятую заменяем на точку)
    val weightNumber = weight.replace(',', '.').toDoubleOrNull()
    val repsNumber = reps.toIntOrNull()
    val canSave = selected != null && weightNumber != null && repsNumber != null

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Новый подход") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                // Выпадающий список упражнений
                Box {
                    OutlinedButton(
                        onClick = { menuOpen = true },
                        modifier = Modifier.fillMaxWidth()
                    ) { Text(selected?.name ?: "Выберите упражнение") }

                    DropdownMenu(expanded = menuOpen, onDismissRequest = { menuOpen = false }) {
                        exercises.forEach { exercise ->
                            DropdownMenuItem(
                                text = { Text(exercise.name) },
                                onClick = {
                                    selected = exercise
                                    menuOpen = false
                                }
                            )
                        }
                    }
                }
                OutlinedTextField(
                    value = weight,
                    onValueChange = { weight = it },
                    label = { Text("Вес, кг") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
                )
                OutlinedTextField(
                    value = reps,
                    onValueChange = { reps = it },
                    label = { Text("Повторения") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                )
            }
        },
        confirmButton = {
            TextButton(
                onClick = { onSave(selected!!.id, weightNumber!!, repsNumber!!) },
                enabled = canSave
            ) { Text("Сохранить") }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Отмена") } }
    )
}

// Диалог нового упражнения: название и группа мышц
@Composable
fun AddExerciseDialog(onDismiss: () -> Unit, onSave: (String, String) -> Unit) {
    var name by remember { mutableStateOf("") }
    var group by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Новое упражнение") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Название") }
                )
                OutlinedTextField(
                    value = group,
                    onValueChange = { group = it },
                    label = { Text("Группа мышц") }
                )
            }
        },
        confirmButton = {
            TextButton(
                onClick = { onSave(name, group) },
                enabled = name.isNotBlank() && group.isNotBlank()
            ) { Text("Сохранить") }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Отмена") } }
    )
}