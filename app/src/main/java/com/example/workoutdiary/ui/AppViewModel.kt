package com.example.workoutdiary.ui

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import com.example.workoutdiary.data.AppDatabase
import com.example.workoutdiary.data.Exercise
import com.example.workoutdiary.data.SetItem
import com.example.workoutdiary.data.WorkoutItem
import com.example.workoutdiary.data.WorkoutRepository

// Хранит данные для экрана и передаёт команды в репозиторий
class AppViewModel(app: Application) : AndroidViewModel(app) {

    private val repo: WorkoutRepository

    // Списки из базы (LiveData обновляются сами)
    val exercises: LiveData<List<Exercise>>
    val workouts: LiveData<List<WorkoutItem>>
    val sets: LiveData<List<SetItem>>

    // Какая тренировка сейчас открыта (null - открыт список)
    var openedWorkout by mutableStateOf<WorkoutItem?>(null)
        private set

    init {
        // База -> DAO -> репозиторий
        val dao = AppDatabase.getInstance(app).appDao()
        repo = WorkoutRepository(dao)
        exercises = repo.exercises
        workouts = repo.workouts
        sets = repo.sets
    }

    // ---------- Упражнения ----------
    fun addExercise(name: String, group: String) {
        repo.addExercise(name.trim(), group.trim())
    }

    // ---------- Тренировки ----------
    fun addWorkout(date: String, notes: String) {
        // Пустую заметку сохраняем как null
        repo.addWorkout(date, notes.ifBlank { null })
    }

    fun deleteWorkout(workout: WorkoutItem) {
        repo.deleteWorkout(workout.id)
    }

    fun openWorkout(workout: WorkoutItem) {
        openedWorkout = workout
    }

    fun closeWorkout() {
        openedWorkout = null
    }

    // ---------- Подходы ----------
    fun addSet(exerciseId: Long, weight: Double, reps: Int) {
        val workout = openedWorkout ?: return
        repo.addSet(workout.id, exerciseId, weight, reps)
    }

    fun deleteSet(item: SetItem) {
        repo.deleteSet(item.id)
    }
}