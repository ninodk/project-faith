package com.example.project_faith.screens.posts

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

class PostViewModelFactory(private val title: String, private val description: String): ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass:Class<T>): T {
        if (modelClass.isAssignableFrom(PostViewModel::class.java)) {
            return PostViewModel(title, description) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}