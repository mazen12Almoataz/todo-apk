package com.example.todoapp.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.todoapp.data.Task
import com.example.todoapp.data.TaskRepository
import com.example.todoapp.data.TaskRepositoryProvider
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await

class TaskViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = TaskRepositoryProvider().getRepository(application)

    // UI State
    private val _tasks = MutableStateFlow<List<Task>>(emptyList())
    val tasks: StateFlow<List<Task>> = _tasks

    private val _filter = MutableStateFlow<TaskFilter>(TaskFilter.All)
    val filter: StateFlow<TaskFilter> = _filter

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage

    init {
        observeTasks()
    }

    private fun observeTasks() {
        viewModelScope.launch {
            val allTasksFlow = repository.allTasks
            val pendingTasksFlow = repository.pendingTasks
            val completedTasksFlow = repository.completedTasks

            combine(allTasksFlow, pendingTasksFlow, completedTasksFlow, _filter) { all, pending, completed, filter ->
                when (filter) {
                    TaskFilter.All -> all
                    TaskFilter.Pending -> pending
                    TaskFilter.Completed -> completed
                }
            }.distinctUntilChanged().collect { taskList ->
                _tasks.value = taskList
            }
        }
    }

    fun setFilter(filter: TaskFilter) {
        _filter.value = filter
    }

    fun addTask(title: String, description: String = "") {
        if (title.trim().isEmpty()) return

        viewModelScope.launch {
            _isLoading.value = true
            try {
                val task = Task(
                    title = title.trim(),
                    description = description.trim()
                )
                repository.insertTask(task)
                _errorMessage.value = null
            } catch (e: Exception) {
                _errorMessage.value = "فشل في إضافة المهمة: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun updateTask(task: Task, newTitle: String, newDescription: String) {
        if (newTitle.trim().isEmpty()) return

        viewModelScope.launch {
            _isLoading.value = true
            try {
                val updatedTask = task.copyWith(
                    title = newTitle.trim(),
                    description = newDescription.trim()
                )
                repository.updateTask(updatedTask)
                _errorMessage.value = null
            } catch (e: Exception) {
                _errorMessage.value = "فشل في تحديث المهمة: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun toggleTaskCompletion(task: Task) {
        viewModelScope.launch {
            try {
                repository.toggleTaskCompletion(task)
            } catch (e: Exception) {
                _errorMessage.value = "فشل في تحديث الحالة: ${e.message}"
            }
        }
    }

    fun deleteTask(task: Task) {
        viewModelScope.launch {
            try {
                repository.deleteTask(task)
            } catch (e: Exception) {
                _errorMessage.value = "فشل في حذف المهمة: ${e.message}"
            }
        }
    }

    fun deleteCompletedTasks() {
        viewModelScope.launch {
            try {
                repository.deleteCompletedTasks()
            } catch (e: Exception) {
                _errorMessage.value = "فشل في حذف المهام المكتملة: ${e.message}"
            }
        }
    }

    fun clearError() {
        _errorMessage.value = null
    }

    // Computed properties for UI
    val pendingCount: Int
        get() = tasks.value.count { !it.isCompleted }

    val completedCount: Int
        get() = tasks.value.count { it.isCompleted }

    val totalCount: Int
        get() = tasks.value.size
}

enum class TaskFilter {
    All, Pending, Completed
}