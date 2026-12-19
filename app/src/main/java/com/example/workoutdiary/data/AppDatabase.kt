package com.example.workoutdiary.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase

// Класс базы данных Room. Тут перечислены все таблицы (entities).
// version = 1 - версия базы
@Database(entities = [Exercise::class, Workout::class, WorkoutSet::class], version = 1)
abstract class AppDatabase : RoomDatabase() {

    // Через этот метод получаем DAO
    abstract fun appDao(): AppDao

    // Синглтон: в приложении должна быть только одна база
    companion object {
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            synchronized(this) {
                var instance = INSTANCE
                if (instance == null) {
                    instance = Room.databaseBuilder(
                        context.applicationContext,
                        AppDatabase::class.java,
                        "workout_diary"           // имя файла базы
                    )
                        .fallbackToDestructiveMigration(true) // при смене версии пересоздать базу
                        .addCallback(startData)               // стартовые упражнения
                        .build()
                    INSTANCE = instance
                }
                return instance
            }
        }

        // Выполняется один раз, когда база создаётся впервые:
        // добавляем несколько упражнений, чтобы список не был пустым
        private val startData = object : Callback() {
            override fun onCreate(db: SupportSQLiteDatabase) {
                super.onCreate(db)
                val start = listOf(
                    "Жим лёжа" to "Грудь",
                    "Приседания" to "Ноги",
                    "Становая тяга" to "Спина",
                    "Подтягивания" to "Спина",
                    "Жим гантелей сидя" to "Плечи"
                )
                for ((name, group) in start) {
                    db.execSQL(
                        "INSERT INTO Exercises (name, muscleGroup) VALUES (?, ?)",
                        arrayOf(name, group)
                    )
                }
            }
        }
    }
}