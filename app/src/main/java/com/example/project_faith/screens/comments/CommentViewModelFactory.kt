package com.example.project_faith.screens.comments

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.project_faith.database.CommentDao

class CommentViewModelFactory(
    private val database: CommentDao,
    private val application: Application
): ViewModelProvider.Factory {
    //Create and return our ViewModel
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if(modelClass.isAssignableFrom(CommentViewModel::class.java)){
            return CommentViewModel(database, application) as T
        }
        throw IllegalArgumentException("Unknown CommentViewModel class")
    }
}