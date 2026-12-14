package com.example.workoutdiary.ui

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import com.example.workoutdiary.data.DatabaseHelper
import com.example.workoutdiary.data.Exercise
import com.example.workoutdiary.data.SetItem
import com.example.workoutdiary.data.Workout
import com.example.workoutdiary.data.WorkoutRepository

// Хранит данные для экрана. Когда список меняется, экран обновляется сам.
class AppViewModel(app: Application) : AndroidViewModel(app) {

    private val repo = WorkoutRepository(DatabaseHelper(app))

    // Списки, которые показываем (private set: менять можно только отсюда)
    var exercises by mutableStateOf(listOf<Exercise>())
        private set
    var workouts by mutableStateOf(listOf<Workout>())
        private set
    var sets by mutableStateOf(listOf<SetItem>())
        private set

    // Какая тренировка сейчас открыта (null - открыт список)
    var openedWorkout by mutableStateOf<Workout?>(null)
        private set

    init {
        exercises = repo.getExercises()
        workouts = repo.getWorkouts()
    }

    // ---------- Упражнения ----------
    fun addExercise(name: String, group: String) {
        repo.addExercise(name.trim(), group.trim())
        exercises = repo.getExercises()
    }

    // ---------- Тренировки ----------
    fun addWorkout(date: String, notes: String) {
        // Пустую заметку сохраняем как null
        repo.addWorkout(date, notes.ifBlank { null })
        workouts = repo.getWorkouts()
    }

    fun deleteWorkout(workout: Workout) {
        repo.deleteWorkout(workout.id)
        workouts = repo.getWorkouts()
    }

    fun openWorkout(workout: Workout) {
        openedWorkout = workout
        sets = repo.getSets(workout.id)
    }

    fun closeWorkout() {
        openedWorkout = null
        workouts = repo.getWorkouts() // обновляем счётчик подходов
    }

    // ---------- Подходы ----------
    fun addSet(exerciseId: Long, weight: Double, reps: Int) {
        val workout = openedWorkout ?: return
        repo.addSet(workout.id, exerciseId, weight, reps)
        sets = repo.getSets(workout.id)
    }

    fun deleteSet(item: SetItem) {
        val workout = openedWorkout ?: return
        repo.deleteSet(item.id)
        sets = repo.getSets(workout.id)
    }
}