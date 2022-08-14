package com.example.project_faith.screens.addPost

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class AddPostViewModel : ViewModel() {
    val postTitle = MutableLiveData<String>()

    init {
        Log.i("AddPostViewModel", "AddPostViewModel created")
    }

    override fun onCleared() {
        super.onCleared()
        Log.i("AddPostViewModel", "AddPostViewModel destroyed")
    }
    fun updateTitle(){
        postTitle.value = "new title"
    }
}