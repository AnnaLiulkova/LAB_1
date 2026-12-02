package com.example.lab_1.repository

import com.example.lab_1.dto.TaskRetrofitDto
import com.example.lab_1.model.MyListable
import com.example.lab_1.model.Project
import com.example.lab_1.model.Task

interface AppRepository {
    suspend fun addProjectsToDb(projects: List<Project>): List<Long>
    suspend fun addTasksToDb(tasks: List<Task>)
    suspend fun getProjectsFromDb(): List<Project>
    suspend fun getTasksFromDb(): List<Task>
    suspend fun getAllDataFromDb(): List<MyListable>
    suspend fun updateProjectInDb(project: Project)
    suspend fun updateTaskInDb(task: Task)
    suspend fun deleteProject(project: Project)
    suspend fun deleteTask(task: Task)
    suspend fun clearAllData()

    suspend fun loadTasksFromApi(): List<TaskRetrofitDto>

    fun getLocalProjects(): List<Project>
    fun getLocalTasks(): List<Task>
}