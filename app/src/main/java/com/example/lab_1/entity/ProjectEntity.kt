package com.example.lab_1.entity

import androidx.room3.ColumnInfo
import androidx.room3.Entity
import androidx.room3.PrimaryKey

@Entity(tableName = "projects")
data class ProjectEntity(
    @ColumnInfo(name = "project_name")
    val name: String,

    val deadline: String,

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "project_id")
    val id: Int = 0
)