package com.example.lab_1.util

import com.example.lab_1.entity.ProjectEntity
import com.example.lab_1.entity.TaskEntity
import com.example.lab_1.entity.TaskWithProject
import com.example.lab_1.model.Priority
import com.example.lab_1.model.Project
import com.example.lab_1.model.Task
import com.example.lab_1.model.TaskStatus
import com.example.lab_1.dto.TaskRetrofitDto

fun Project.toEntity() = ProjectEntity(
    name = this.name,
    deadline = this.deadline,
    id = this.id
)

fun ProjectEntity.toDomain() = Project(
    name = this.name,
    deadline = this.deadline,
    id = this.id
)

fun Task.toEntity() = TaskEntity(
    title = this.title,
    priority = this.priority.name,
    deadline = this.deadline,
    status = this.status.name,
    projectId = this.project?.id,
    id = this.id
)

fun TaskWithProject.toDomain() = Task(
    title = this.taskEntity.title,
    priority = Priority.valueOf(this.taskEntity.priority),
    deadline = this.taskEntity.deadline,
    status = TaskStatus.valueOf(this.taskEntity.status),
    project = this.projectEntity?.toDomain(),
    id = this.taskEntity.id
)

fun TaskRetrofitDto.toDomain(project: Project?) = Task(
    title = this.todo,
    priority = Priority.entries[this.id % Priority.entries.size],
    deadline = "${10 + (this.id % 20)}/12/2026",
    status = if (this.completed) TaskStatus.Completed else TaskStatus.Pending,
    project = project,
    id = this.id
)