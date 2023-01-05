package com.example.project_faith.screens.home

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.project_faith.database.PostDao

class HomeViewModelFactory(
    private val database: PostDao,
    private val application: Application
) :
    ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(HomeViewModel::class.java)) {
            return HomeViewModel(database, application) as T
        }
        throw IllegalArgumentException("Unknown HomeViewModel class")
    }
}