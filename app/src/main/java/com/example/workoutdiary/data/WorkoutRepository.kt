package com.example.workoutdiary.data

import android.content.ContentValues

// Все запросы к базе в одном месте: читаем, добавляем, удаляем
class WorkoutRepository(private val helper: DatabaseHelper) {

    // ---------- Упражнения ----------

    fun getExercises(): List<Exercise> {
        val result = mutableListOf<Exercise>()
        val cursor = helper.readableDatabase.rawQuery(
            "SELECT id, name, muscleGroup FROM Exercises ORDER BY name", null
        )
        // Номера в getLong/getString - это порядок колонок в SELECT
        cursor.use {
            while (it.moveToNext()) {
                result.add(Exercise(it.getLong(0), it.getString(1), it.getString(2)))
            }
        }
        return result
    }

    fun addExercise(name: String, muscleGroup: String) {
        val values = ContentValues()
        values.put("name", name)
        values.put("muscleGroup", muscleGroup)
        helper.writableDatabase.insert("Exercises", null, values)
    }

    // ---------- Тренировки ----------

    fun getWorkouts(): List<Workout> {
        val result = mutableListOf<Workout>()
        // Вложенный запрос считает подходы каждой тренировки
        val cursor = helper.readableDatabase.rawQuery(
            """SELECT w.id, w.date, w.notes,
                      (SELECT COUNT(*) FROM WorkoutSets s WHERE s.workoutId = w.id)
               FROM Workouts w
               ORDER BY w.date DESC, w.id DESC""", null
        )
        cursor.use {
            while (it.moveToNext()) {
                // Если notes пустой (NULL), кладём null
                val notes = if (it.isNull(2)) null else it.getString(2)
                result.add(Workout(it.getLong(0), it.getString(1), notes, it.getInt(3)))
            }
        }
        return result
    }

    fun addWorkout(date: String, notes: String?) {
        val values = ContentValues()
        values.put("date", date)
        values.put("notes", notes)
        helper.writableDatabase.insert("Workouts", null, values)
    }

    // Подходы удалятся сами благодаря CASCADE
    fun deleteWorkout(id: Long) {
        helper.writableDatabase.delete("Workouts", "id = ?", arrayOf(id.toString()))
    }

    // ---------- Подходы ----------

    // JOIN нужен, чтобы вместо exerciseId показать название упражнения
    fun getSets(workoutId: Long): List<SetItem> {
        val result = mutableListOf<SetItem>()
        val cursor = helper.readableDatabase.rawQuery(
            """SELECT s.id, e.name, s.weight, s.reps
               FROM WorkoutSets s
               JOIN Exercises e ON e.id = s.exerciseId
               WHERE s.workoutId = ?
               ORDER BY s.id""",
            arrayOf(workoutId.toString())
        )
        cursor.use {
            while (it.moveToNext()) {
                result.add(SetItem(it.getLong(0), it.getString(1), it.getDouble(2), it.getInt(3)))
            }
        }
        return result
    }

    fun addSet(workoutId: Long, exerciseId: Long, weight: Double, reps: Int) {
        val values = ContentValues()
        values.put("workoutId", workoutId)
        values.put("exerciseId", exerciseId)
        values.put("weight", weight)
        values.put("reps", reps)
        helper.writableDatabase.insert("WorkoutSets", null, values)
    }

    fun deleteSet(id: Long) {
        helper.writableDatabase.delete("WorkoutSets", "id = ?", arrayOf(id.toString()))
    }
}