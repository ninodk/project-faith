package com.example.project_faith.screens.addPost

import android.util.Log
import androidx.lifecycle.ViewModel

class AddPostViewModel : ViewModel() {
    init {
        Log.i("AddPostViewModel", "AddPostViewModel created")
    }

    override fun onCleared() {
        super.onCleared()
        Log.i("AddPostViewModel", "AddPostViewModel destroyed")
    }
}