package com.example.project_faith.screens.posts

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.project_faith.database.PostDao

/**
 * A ViewModel needs access to the database, which is defined by the interface in the DAO
 * A ViewModel needs access to the Application Context to gain access to its resources (strings, styles, etc).
 *      We pass an instance of the Application context to our base class
 *      Gets passed by our PostViewModelFactory!
 */
class PostViewModel(val database: PostDao, application: Application) : AndroidViewModel(application) {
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
        _title.value = "";
        _description.value = "";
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