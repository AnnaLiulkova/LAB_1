package com.example.lab_1.entity

import androidx.room3.Embedded
import androidx.room3.Relation

data class TaskWithProject(
    @Embedded val taskEntity: TaskEntity,
    @Relation(
        parentColumns = ["project_id"],
        entityColumns = ["project_id"]
    )
    val projectEntity: ProjectEntity?
)