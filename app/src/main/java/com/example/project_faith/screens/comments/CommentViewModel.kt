package com.example.project_faith.screens.comments

import android.util.Log
import androidx.lifecycle.ViewModel

class CommentViewModel : ViewModel() {
    init{
        Log.i("CommentViewModel", "CommentViewModel created")
    }

    override fun onCleared() {
        super.onCleared()
        Log.i("CommentViewModel", "CommentViewModel destroyed")
    }
}