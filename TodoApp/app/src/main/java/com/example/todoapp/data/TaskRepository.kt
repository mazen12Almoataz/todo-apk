package com.example.todoapp.data

import android.content.Context
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.distinctUntilChanged

class TaskRepository(private val taskDao: TaskDao) {

    // Get all tasks with live updates
    val allTasks: Flow<List<Task>> = taskDao.getAllTasks()

    // Get pending tasks
    val pendingTasks: Flow<List<Task>> = taskDao.getPendingTasks()

    // Get completed tasks
    val completedTasks: Flow<List<Task>> = taskDao.getCompletedTasks()

    suspend fun insertTask(task: Task): Long {
        return taskDao.insertTask(task)
    }

    suspend fun updateTask(task: Task) {
        taskDao.updateTask(task)
    }

    suspend fun deleteTask(task: Task) {
        taskDao.deleteTask(task)
    }

    suspend fun deleteTaskById(taskId: Long) {
        taskDao.deleteTaskById(taskId)
    }

    suspend fun deleteCompletedTasks() {
        taskDao.deleteCompletedTasks()
    }

    suspend fun toggleTaskCompletion(task: Task) {
        val updatedTask = task.toggleCompletion()
        taskDao.updateTask(updatedTask)
    }
}

class TaskRepositoryProvider {
    @Volatile
    private var INSTANCE: TaskRepository? = null

    fun getRepository(context: Context): TaskRepository {
        return INSTANCE ?: synchronized(this) {
            val database = TodoDatabase.getDatabase(context)
            val repository = TaskRepository(database.taskDao())
            INSTANCE = repository
            repository
        }
    }
}