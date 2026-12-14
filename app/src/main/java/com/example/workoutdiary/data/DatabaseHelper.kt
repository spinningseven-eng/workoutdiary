package com.example.workoutdiary.data

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

// Создаёт файл базы данных SQLite и три таблицы
class DatabaseHelper(context: Context) :
    SQLiteOpenHelper(context, "workout_diary.db", null, 1) {

    // Включаем внешние ключи, без этого CASCADE в SQLite не работает
    override fun onConfigure(db: SQLiteDatabase) {
        super.onConfigure(db)
        db.setForeignKeyConstraintsEnabled(true)
    }

    // Вызывается один раз, когда базы ещё нет
    override fun onCreate(db: SQLiteDatabase) {
        // Справочник упражнений
        db.execSQL(
            """CREATE TABLE Exercises (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                name TEXT NOT NULL,
                muscleGroup TEXT NOT NULL
            )"""
        )

        // Тренировки (notes может быть пустым)
        db.execSQL(
            """CREATE TABLE Workouts (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                date TEXT NOT NULL,
                notes TEXT
            )"""
        )

        // Подходы. ON DELETE CASCADE: при удалении тренировки
        // все её подходы удаляются автоматически
        db.execSQL(
            """CREATE TABLE WorkoutSets (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                workoutId INTEGER NOT NULL,
                exerciseId INTEGER NOT NULL,
                weight REAL NOT NULL,
                reps INTEGER NOT NULL,
                FOREIGN KEY (workoutId) REFERENCES Workouts(id) ON DELETE CASCADE,
                FOREIGN KEY (exerciseId) REFERENCES Exercises(id)
            )"""
        )

        // Стартовые упражнения, чтобы приложение не было пустым
        val startExercises = listOf(
            "Жим лёжа" to "Грудь",
            "Приседания" to "Ноги",
            "Становая тяга" to "Спина",
            "Подтягивания" to "Спина",
            "Жим гантелей сидя" to "Плечи"
        )
        for ((name, group) in startExercises) {
            db.execSQL(
                "INSERT INTO Exercises (name, muscleGroup) VALUES (?, ?)",
                arrayOf(name, group)
            )
        }
    }

    // Для учебного проекта: при смене версии просто создаём всё заново
    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS WorkoutSets")
        db.execSQL("DROP TABLE IF EXISTS Workouts")
        db.execSQL("DROP TABLE IF EXISTS Exercises")
        onCreate(db)
    }
}