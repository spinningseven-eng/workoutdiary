package com.example.workoutdiary

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import com.example.workoutdiary.ui.AppScreen
import com.example.workoutdiary.ui.AppViewModel
import com.example.workoutdiary.ui.theme.WorkoutDiaryTheme

// Только запускает приложение: подключает тему и главный экран.
// Весь интерфейс находится в других классах.
class MainActivity : ComponentActivity() {

    private val viewModel: AppViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            WorkoutDiaryTheme {
                AppScreen(viewModel)
            }
        }
    }
}