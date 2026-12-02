package com.example.lab_1.ui.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

sealed interface TasksSubScreen : NavKey {
    @Serializable
    data object Main : TasksSubScreen

    @Serializable
    data object Details : TasksSubScreen

    @Serializable
    data object Edit : TasksSubScreen
}

