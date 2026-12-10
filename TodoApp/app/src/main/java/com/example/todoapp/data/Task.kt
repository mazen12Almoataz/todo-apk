package com.example.todoapp.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.serialization.Serializable

@Entity(tableName = "tasks")
@Serializable
data class Task(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val title: String,
    val description: String = "",
    val isCompleted: Boolean = false,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis(),
    val completedAt: Long? = null
) {
    fun copyWith(
        title: String = this.title,
        description: String = this.description,
        isCompleted: Boolean = this.isCompleted,
        updatedAt: Long = System.currentTimeMillis(),
        completedAt: Long? = this.completedAt
    ): Task {
        return Task(
            id = this.id,
            title = title,
            description = description,
            isCompleted = isCompleted,
            createdAt = this.createdAt,
            updatedAt = updatedAt,
            completedAt = if (isCompleted && !this.isCompleted) System.currentTimeMillis()
                        else if (!isCompleted) null
                        else this.completedAt
        )
    }

    fun toggleCompletion(): Task {
        return copyWith(isCompleted = !isCompleted)
    }
}