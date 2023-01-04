package com.example.project_faith.screens.addPost

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.project_faith.database.PostDao

class AddPostViewModel(val database: PostDao, application: Application) :
    AndroidViewModel(application) {
    private val _saveEvent = MutableLiveData<Boolean>()
    val saveEvent: LiveData<Boolean>
        get() = _saveEvent

    val postTitle = MutableLiveData<String>()

    init {
        Log.i("AddPostViewModel", "AddPostViewModel created")
        _saveEvent.value = false
    }

    override fun onCleared() {
        super.onCleared()
        Log.i("AddPostViewModel", "AddPostViewModel destroyed")
    }

    fun updateTitle() {
        postTitle.value = "new title"
    }
}