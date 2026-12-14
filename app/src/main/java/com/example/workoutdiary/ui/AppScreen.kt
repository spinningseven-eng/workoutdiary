package com.example.workoutdiary.ui

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.workoutdiary.ui.components.AddExerciseDialog
import com.example.workoutdiary.ui.components.AddSetDialog
import com.example.workoutdiary.ui.components.AddWorkoutDialog
import com.example.workoutdiary.ui.components.AppBottomBar
import com.example.workoutdiary.ui.components.AppTopBar
import com.example.workoutdiary.ui.screens.ExercisesScreen
import com.example.workoutdiary.ui.screens.WorkoutDetailScreen
import com.example.workoutdiary.ui.screens.WorkoutsScreen

// Главный экран: верхняя панель, нижнее меню, кнопка "+" и нужный экран в центре
@Composable
fun AppScreen(vm: AppViewModel) {
    var tab by remember { mutableStateOf(0) }            // 0 - тренировки, 1 - упражнения
    var showDialog by remember { mutableStateOf(false) } // показан ли диалог добавления
    val opened = vm.openedWorkout

    // Кнопка "назад" на телефоне закрывает открытую тренировку
    BackHandler(enabled = opened != null) { vm.closeWorkout() }

    // Заголовок зависит от того, где мы находимся
    val title = when {
        opened != null -> "Тренировка"
        tab == 0 -> "Дневник тренировок"
        else -> "Упражнения"
    }

    Scaffold(
        topBar = { AppTopBar(title, showBack = opened != null, onBack = { vm.closeWorkout() }) },
        // Нижнее меню прячем, когда открыта тренировка
        bottomBar = { if (opened == null) AppBottomBar(tab) { tab = it } },
        floatingActionButton = {
            FloatingActionButton(onClick = { showDialog = true }) {
                Text("+", style = MaterialTheme.typography.titleLarge)
            }
        }
    ) { padding ->
        Box(modifier = Modifier.padding(padding)) {
            // Выбираем, какой экран показать
            when {
                opened != null -> WorkoutDetailScreen(opened, vm.sets) { vm.deleteSet(it) }
                tab == 0 -> WorkoutsScreen(
                    workouts = vm.workouts,
                    onOpen = { vm.openWorkout(it) },
                    onDelete = { vm.deleteWorkout(it) }
                )
                else -> ExercisesScreen(vm.exercises)
            }
        }
    }

    // Диалог добавления: какой именно - зависит от текущего экрана
    if (showDialog) {
        when {
            opened != null -> AddSetDialog(
                exercises = vm.exercises,
                onDismiss = { showDialog = false },
                onSave = { exerciseId, weight, reps ->
                    vm.addSet(exerciseId, weight, reps)
                    showDialog = false
                }
            )
            tab == 0 -> AddWorkoutDialog(
                onDismiss = { showDialog = false },
                onSave = { date, notes ->
                    vm.addWorkout(date, notes)
                    showDialog = false
                }
            )
            else -> AddExerciseDialog(
                onDismiss = { showDialog = false },
                onSave = { name, group ->
                    vm.addExercise(name, group)
                    showDialog = false
                }
            )
        }
    }
}