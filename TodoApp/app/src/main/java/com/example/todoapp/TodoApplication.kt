package com.example.todoapp

import android.app.Application

class TodoApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        // Initialize database on app start
        com.example.todoapp.data.TodoDatabase.getDatabase(this)
    }
}