package com.example.project_faith.screens.comments

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.project_faith.database.CommentDao
import com.example.project_faith.domain.Comment

class CommentViewModel(val database: CommentDao, application: Application) :
    AndroidViewModel(application) {

    private val _currentComment = MutableLiveData<Comment>()
    val currentComment: LiveData<Comment>
        get() = _currentComment
    private val _text = MutableLiveData<String>()
    val text: LiveData<String>
        get() = _text

    init {
        Log.i("CommentViewModel", "CommentViewModel created")
    }

    override fun onCleared() {
        super.onCleared()
        Log.i("CommentViewModel", "CommentViewModel destroyed")
    }
}