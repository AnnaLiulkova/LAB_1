package com.example.lab_1.repository

import com.example.lab_1.api.AppRetrofitApi
import com.example.lab_1.model.HorizontalList
import com.example.lab_1.model.MyListable
import com.example.lab_1.model.Priority
import com.example.lab_1.model.Project
import com.example.lab_1.model.Task
import com.example.lab_1.model.TaskStatus
import com.example.lab_1.dao.AppDao
import com.example.lab_1.dto.TaskRetrofitDto
import com.example.lab_1.util.toDomain
import com.example.lab_1.util.toEntity

class AppRepositoryImpl(
    private val appDao: AppDao,
    private val appRetrofitApi: AppRetrofitApi
) : AppRepository {

    private val myProjectList: List<Project> = listOf(
        Project(name = "Lab works", deadline = "30/11/2026", id = 1),
        Project(name = "Coursework", deadline = "15/12/2026", id = 2),
        Project(name = "English", deadline = "20/11/2026", id = 3),
        Project(name = "Exam preparation", deadline = "10/01/2027", id = 4),
    )

    private val myTaskList: List<Task> = listOf(
        Task("Task without project", Priority.Low, "13/11/2026", TaskStatus.Pending, null, id = 1),
        Task("Complete lab work", Priority.High, "20/11/2026", TaskStatus.Pending, myProjectList[0], id = 2),
        Task("Prepare report", Priority.Medium, "22/11/2026", TaskStatus.Completed, myProjectList[0], id = 3),
        Task("Choose a topic", Priority.High, "10/11/2026", TaskStatus.Completed, myProjectList[1], id = 4),
        Task("Learn words", Priority.Low, "20/11/2026", TaskStatus.Pending, myProjectList[2], id = 5),
        Task("Review material", Priority.High, "05/01/2027", TaskStatus.Pending, myProjectList[3], id = 6),
    )

    override suspend fun addProjectsToDb(projects: List<Project>): List<Long> {
        return appDao.insertAllProjects(projects.map { it.toEntity() })
    }

    override suspend fun addTasksToDb(tasks: List<Task>) {
        appDao.insertAllTasks(tasks.map { it.toEntity() })
    }

    override suspend fun getProjectsFromDb(): List<Project> {
        return appDao.getProjects().map { it.toDomain() }
    }

    override suspend fun getTasksFromDb(): List<Task> {
        return appDao.getTasks().map { it.toDomain() }
    }

    override suspend fun getAllDataFromDb(): List<MyListable> {
        val projects = getProjectsFromDb()
        val tasks = getTasksFromDb()
        val result = mutableListOf<MyListable>()
        if (projects.isNotEmpty()) {
            result.add(HorizontalList(projects, id = 100))
        }
        result.addAll(projects)
        result.addAll(tasks)
        return result
    }

    override suspend fun updateProjectInDb(project: Project) {
        appDao.updateProject(project.toEntity())
    }

    override suspend fun updateTaskInDb(task: Task) {
        appDao.updateTask(task.toEntity())
    }

    override suspend fun deleteProject(project: Project) {
        appDao.delProject(project.toEntity())
    }

    override suspend fun deleteTask(task: Task) {
        appDao.delTask(task.toEntity())
    }

    override suspend fun clearAllData() {
        appDao.delAllTasks()
        appDao.delAllProjects()
    }

    override suspend fun loadTasksFromApi(): List<TaskRetrofitDto> {
        val response = appRetrofitApi.getTasks()
        return if (response.isSuccessful) response.body()?.todos ?: emptyList() else emptyList()
    }

    override fun getLocalProjects(): List<Project> = myProjectList
    override fun getLocalTasks(): List<Task> = myTaskList
}