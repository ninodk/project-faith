package com.example.project_faith.screens.posts

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

class PostViewModel(title: String, description: String) : ViewModel() {
    private val _favoritePosts = MutableLiveData<ArrayList<String>>()
    val favoritePosts: LiveData<ArrayList<String>>
        get() = _favoritePosts

    private val _title = MutableLiveData<String>()
    val title: LiveData<String>
        get() = _title

    private val _description = MutableLiveData<String>()
    val description: LiveData<String>
        get() = _description

    init {
        Log.i("PostViewModel", "PostViewModel created")
        _title.value = title
        _description.value = description
    }

    override fun onCleared() {
        super.onCleared()
        Log.i("PostViewModel", "PostViewModel destroyed")
    }
    fun newTitle(){
        _title.value = "updated title"
    }
    fun addToFavorites(){
        _favoritePosts.value?.add("test");
    }
}