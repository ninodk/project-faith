package com.example.project_faith.screens.comments

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

class CommentViewModelFactory(private val text: String): ViewModelProvider.Factory {
    //Create and return our ViewModel
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if(modelClass.isAssignableFrom(CommentViewModel::class.java)){
            return CommentViewModel(text) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}