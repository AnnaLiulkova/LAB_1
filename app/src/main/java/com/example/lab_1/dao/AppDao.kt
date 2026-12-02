package com.example.lab_1.dao

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.OnConflictStrategy
import androidx.room3.Query
import androidx.room3.Transaction
import androidx.room3.Update
import com.example.lab_1.entity.ProjectEntity
import com.example.lab_1.entity.TaskEntity
import com.example.lab_1.entity.TaskWithProject

@Dao
interface AppDao {
    // Project DAO
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProject(projectEntity: ProjectEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllProjects(projects: List<ProjectEntity>): List<Long>

    @Update
    suspend fun updateProject(projectEntity: ProjectEntity)

    @Delete
    suspend fun delProject(projectEntity: ProjectEntity)

    @Query("DELETE FROM projects")
    suspend fun delAllProjects()

    @Query("SELECT * FROM projects")
    suspend fun getProjects(): List<ProjectEntity>

    // Task DAO
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTask(taskEntity: TaskEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllTasks(tasks: List<TaskEntity>)

    @Update
    suspend fun updateTask(taskEntity: TaskEntity)

    @Delete
    suspend fun delTask(taskEntity: TaskEntity)

    @Query("DELETE FROM tasks")
    suspend fun delAllTasks()

    @Transaction
    @Query("SELECT * FROM tasks ORDER BY task_title")
    suspend fun getTasks(): List<TaskWithProject>
}