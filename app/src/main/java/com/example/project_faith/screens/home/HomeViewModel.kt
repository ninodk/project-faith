package com.example.project_faith.screens.home

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.project_faith.database.PostDao
import com.example.project_faith.domain.Post
import kotlinx.coroutines.*

class HomeViewModel(
//    private val postId: Long = 0L,
    val database: PostDao,
    application: Application
) : AndroidViewModel(application) {
    private var viewModelJob = Job()
    private val uiScope = CoroutineScope(Dispatchers.Main + viewModelJob)

    private val _myPosts = MutableLiveData<List<Post>>()
    val myPosts: LiveData<List<Post>>
        get() = _myPosts

    init {
        initializePosts()
    }
    override fun onCleared() {
        super.onCleared()
    }
    private fun initializePosts(){
        uiScope.launch {
            _myPosts.value = getPostsFromDb()
        }
    }
    private suspend fun getPostsFromDb(): List<Post>? {
        return withContext(Dispatchers.IO){
            val posts = database.getAllPosts()
            posts.value
        }
    }
}