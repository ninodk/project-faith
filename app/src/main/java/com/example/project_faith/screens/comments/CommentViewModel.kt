package com.example.project_faith.screens.comments

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class CommentViewModel(text: String) : ViewModel() {
    private val _text = MutableLiveData<String>()
    val text: LiveData<String>
        get() = _text

    init{
        Log.i("CommentViewModel", "CommentViewModel created")
        _text.value = text
    }

    override fun onCleared() {
        super.onCleared()
        Log.i("CommentViewModel", "CommentViewModel destroyed")
    }
}