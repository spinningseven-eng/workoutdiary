package com.example.workoutdiary.data

import androidx.lifecycle.LiveData
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

// Репозиторий - посредник между ViewModel и базой (DAO)
class WorkoutRepository(private val dao: AppDao) {

    // Запись в базу идёт в отдельном потоке (IO), чтобы не тормозить экран
    private val scope = CoroutineScope(Dispatchers.IO)

    // LiveData сами сообщают экрану, когда данные в таблицах изменились
    val exercises: LiveData<List<Exercise>> = dao.getExercises()
    val workouts: LiveData<List<WorkoutItem>> = dao.getWorkouts()
    val sets: LiveData<List<SetItem>> = dao.getAllSets()

    fun addExercise(name: String, muscleGroup: String) {
        scope.launch { dao.addExercise(Exercise(name = name, muscleGroup = muscleGroup)) }
    }

    fun addWorkout(date: String, notes: String?) {
        scope.launch { dao.addWorkout(Workout(date = date, notes = notes)) }
    }

    fun deleteWorkout(id: Long) {
        scope.launch { dao.deleteWorkout(id) }
    }

    fun addSet(workoutId: Long, exerciseId: Long, weight: Double, reps: Int) {
        scope.launch {
            dao.addSet(WorkoutSet(workoutId = workoutId, exerciseId = exerciseId, weight = weight, reps = reps))
        }
    }

    fun deleteSet(id: Long) {
        scope.launch { dao.deleteSet(id) }
    }
}