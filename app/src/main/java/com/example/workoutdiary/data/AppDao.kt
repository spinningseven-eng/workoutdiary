package com.example.workoutdiary.data

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

// DAO - здесь описаны все запросы к базе. Room сам напишет их код.
@Dao
interface AppDao {

    // ---------- Упражнения ----------
    @Query("SELECT * FROM Exercises ORDER BY name")
    fun getExercises(): LiveData<List<Exercise>>

    @Insert
    fun addExercise(exercise: Exercise)

    // ---------- Тренировки ----------
    // Вложенный запрос считает подходы каждой тренировки.
    // Названия после AS должны совпадать с полями класса WorkoutItem
    @Query(
        """SELECT w.id AS id, w.date AS date, w.notes AS notes,
                  (SELECT COUNT(*) FROM WorkoutSets s WHERE s.workoutId = w.id) AS setsCount
           FROM Workouts w
           ORDER BY w.date DESC, w.id DESC"""
    )
    fun getWorkouts(): LiveData<List<WorkoutItem>>

    @Insert
    fun addWorkout(workout: Workout)

    // Подходы удалятся сами из-за CASCADE
    @Query("DELETE FROM Workouts WHERE id = :id")
    fun deleteWorkout(id: Long)

    // ---------- Подходы ----------
    // JOIN нужен, чтобы вместо exerciseId получить название упражнения
    @Query(
        """SELECT s.id AS id, s.workoutId AS workoutId, e.name AS exerciseName,
                  s.weight AS weight, s.reps AS reps
           FROM WorkoutSets s
           JOIN Exercises e ON e.id = s.exerciseId
           ORDER BY s.id"""
    )
    fun getAllSets(): LiveData<List<SetItem>>

    @Insert
    fun addSet(workoutSet: WorkoutSet)

    @Query("DELETE FROM WorkoutSets WHERE id = :id")
    fun deleteSet(id: Long)
}