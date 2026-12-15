package com.example.workoutdiary.data

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

// ---------- Сущности: каждая превращается в таблицу ----------

// Таблица Exercises - справочник упражнений
@Entity(tableName = "Exercises")
data class Exercise(
    @PrimaryKey(autoGenerate = true) val id: Long = 0, // автоинкремент
    val name: String,
    val muscleGroup: String
)

// Таблица Workouts - тренировки (notes может быть null)
@Entity(tableName = "Workouts")
data class Workout(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val date: String,
    val notes: String? = null
)

// Таблица WorkoutSets - подходы.
// Два внешних ключа. У workoutId стоит CASCADE:
// при удалении тренировки её подходы удаляются автоматически
@Entity(
    tableName = "WorkoutSets",
    foreignKeys = [
        ForeignKey(
            entity = Workout::class,
            parentColumns = ["id"],
            childColumns = ["workoutId"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = Exercise::class,
            parentColumns = ["id"],
            childColumns = ["exerciseId"]
        )
    ],
    indices = [Index("workoutId"), Index("exerciseId")] // индексы для внешних ключей
)
data class WorkoutSet(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val workoutId: Long,
    val exerciseId: Long,
    val weight: Double,
    val reps: Int
)

// ---------- Классы для результатов запросов (это НЕ таблицы) ----------

// Тренировка + количество подходов, для списка на экране
data class WorkoutItem(
    val id: Long,
    val date: String,
    val notes: String?,
    val setsCount: Int
)

// Подход + название упражнения, для списка подходов
data class SetItem(
    val id: Long,
    val workoutId: Long,
    val exerciseName: String,
    val weight: Double,
    val reps: Int
)