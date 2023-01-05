package com.example.project_faith.screens.posts.postDetails

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.project_faith.database.PostDao

class PostDetailViewModelFactory(
    private val postId: Long = 0L,
    private val postDb: PostDao,
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if(modelClass.isAssignableFrom(PostDetailViewModel::class.java)){
            return PostDetailViewModel(postId, postDb) as T
        }
        throw IllegalArgumentException("Unknown PostDetailViewModel class")
    }
}