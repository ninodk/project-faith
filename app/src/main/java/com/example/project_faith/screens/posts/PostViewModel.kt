package com.example.project_faith.screens.posts

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

class PostViewModel : ViewModel() {
    init {
        Log.i("PostViewModel", "PostViewModel created")
    }

    override fun onCleared() {
        super.onCleared()
        Log.i("PostViewModel", "PostViewModel destroyed")
    }
}