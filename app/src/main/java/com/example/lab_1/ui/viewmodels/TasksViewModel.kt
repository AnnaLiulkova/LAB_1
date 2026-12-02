package com.example.lab_1.ui.viewmodels

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.lab_1.model.MyListable
import com.example.lab_1.ui.navigation.TasksSubScreen
import com.example.lab_1.repository.AppRepository
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update
import androidx.lifecycle.viewModelScope
import com.example.lab_1.model.Project
import com.example.lab_1.model.Task
import com.example.lab_1.model.TaskStatus
import com.example.lab_1.util.toDomain
import kotlinx.coroutines.launch

class TasksViewModel(private val appRepository: AppRepository) : ViewModel() {
    var taskStatus = mutableStateOf("Status: Pending")
        private set

    fun completeTask() {
        taskStatus.value = "Status: Completed"
    }

    fun resetTask() {
        taskStatus.value = "Status: Canceled"
    }

    val tasksbackStack: StateFlow<List<TasksSubScreen>>
        field = MutableStateFlow<List<TasksSubScreen>>(listOf(TasksSubScreen.Main))

    fun navigateTo(screen: TasksSubScreen) {
        tasksbackStack.update { currentStack ->
            currentStack + screen
        }
    }

    fun navigateBack(): Boolean {
        if (tasksbackStack.value.size > 1) {
            tasksbackStack.update { currentStack ->
                currentStack.dropLast(1)
            }
            return true
        }
        return false
    }

    val appLiveList: LiveData<List<MyListable>>
        field = MutableLiveData(emptyList())
    suspend fun getAllData() {
        appLiveList.postValue(appRepository.getAllDataFromDb())
    }

    fun addAllLocalData() {
        viewModelScope.launch {
            appRepository.addProjectsToDb(appRepository.getLocalProjects())
            appRepository.addTasksToDb(appRepository.getLocalTasks())
            getAllData()
        }
    }

    fun clearDataInDb() {
        viewModelScope.launch {
            appRepository.clearAllData()
            getAllData()
        }
    }

    fun deleteProject(project: Project) {
        viewModelScope.launch {
            appRepository.deleteProject(project)
            getAllData()
        }
    }

    fun deleteTask(task: Task) {
        viewModelScope.launch {
            appRepository.deleteTask(task)
            getAllData()
        }
    }

    fun toggleTaskStatus(task: Task) {
        viewModelScope.launch {
            val nextStatus = when (task.status) {
                TaskStatus.Pending -> TaskStatus.Completed
                TaskStatus.Completed -> TaskStatus.Canceled
                TaskStatus.Canceled -> TaskStatus.Pending
            }
            appRepository.updateTaskInDb(task.copy(status = nextStatus))
            getAllData()
        }
    }

    fun loadDataFromApiToDb() {
        viewModelScope.launch {
            try {
                val tasksDto = appRepository.loadTasksFromApi()
                if (tasksDto.isEmpty()) return@launch
                val projects = appRepository.getLocalProjects()
                appRepository.addProjectsToDb(projects)
                val tasks = tasksDto.mapIndexed { index, dto ->
                    dto.toDomain(project = projects[index % projects.size])
                }
                appRepository.addTasksToDb(tasks)

                getAllData()
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}