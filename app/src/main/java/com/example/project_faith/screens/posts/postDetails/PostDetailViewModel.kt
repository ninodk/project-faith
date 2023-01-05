package com.example.project_faith.screens.posts.postDetails

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.project_faith.database.PostDao
import com.example.project_faith.domain.Comment
import com.example.project_faith.domain.Post
import kotlinx.coroutines.*

class PostDetailViewModel(
    private val postId: Long = 0L,
    val postDb: PostDao,
) : ViewModel() {
    private var viewModelJob = Job()
    private val uiScope = CoroutineScope(Dispatchers.Main + viewModelJob)

    private val _currentPost = MutableLiveData<Post>()
    val currentPost: LiveData<Post>
        get() = _currentPost

    private val _comments = MutableLiveData<ArrayList<Comment>>()
    val comments: LiveData<ArrayList<Comment>>
        get() = _comments

    private val _navigateToHome = MutableLiveData<Boolean?>()
    val navigateToHome: LiveData<Boolean?>
        get() = _navigateToHome

    fun onUpdate(post: Post) {
        uiScope.launch {
            if (post != null) {
                updatePost(post)
            }
        }
    }
    /**
     * return@withContext???
     *
     */
    private suspend fun updatePost(post: Post) {
        withContext(Dispatchers.IO) {
            val updatedPost = postDb.get(postId) ?: return@withContext
            post.description = updatedPost.description
            post.links = updatedPost.links
            postDb.update(post)
        }
        _navigateToHome.value = true
    }

    fun onDelete(post:Post) {
        uiScope.launch {
            deletePost(post)
        }
    }
    private suspend fun deletePost(post: Post) {
        withContext(Dispatchers.IO) {
            postDb.clear(post.postId)
        }
        _navigateToHome.value = true
    }
}