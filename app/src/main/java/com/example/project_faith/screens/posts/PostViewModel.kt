package com.example.project_faith.screens.posts

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.project_faith.database.PostDao
import com.example.project_faith.domain.Post
import kotlinx.coroutines.*

/**
 * A ViewModel needs access to the database, which is defined by the interface in the DAO
 * A ViewModel needs access to the Application Context to gain access to its resources (strings, styles, etc).
 *      We pass an instance of the Application context to our base class
 *      Gets passed by our PostViewModelFactory!
 */
class PostViewModel(val database: PostDao, application: Application) :
    AndroidViewModel(application) {
    /**
     * viewModelJob allows us to cancel all coroutines started by this ViewModel
     */
    private var viewModelJob = Job()

    /**
     * A [CoroutineScope] keeps track of all coroutines started by this ViewModel.
     *
     * Because we pass it [viewModelJob], any coroutine started in this uiScope can be cancelled
     * by calling `viewModelJob.cancel()`
     *
     * By default, all coroutines started in uiScope will launch in [Dispatchers.Main] which is
     * the main thread on Android. This is a sensible default because most coroutines started by
     * a [ViewModel] update the UI after performing some processing.
     */
    private val uiScope = CoroutineScope(Dispatchers.Main + viewModelJob)

    private var _post = MutableLiveData<Post?>()
    private val _posts = database.getAllPosts()

    private val _favoritePosts = MutableLiveData<ArrayList<Post>>()
    val favoritePosts: LiveData<ArrayList<Post>>
        get() = _favoritePosts

    private val _title = MutableLiveData<String>()
    val title: LiveData<String>
        get() = _title

    private val _description = MutableLiveData<String>()
    val description: LiveData<String>
        get() = _description

    init {
        Log.i("PostViewModel", "PostViewModel created")
        initializePost()
    }

    override fun onCleared() {
        super.onCleared()
        Log.i("PostViewModel", "PostViewModel destroyed")
        viewModelJob.cancel()
    }

    private fun initializePost() {
        /**
         * Launching a coroutine, creates one, without blocking the main thread, in the context that is defined by our scope
         *      So we don't block the UI while waiting for our result
         *
         */
        uiScope.launch {
            _post.value = getPostFromDatabase()
        }
    }

    /**
     * Keyword suspend
     *      Prepares a function for a coroutine
     *          Can be executed on main- or thread in the background
     *      Suspends execution when a coroutine calls this function
     */
    private suspend fun getPostFromDatabase(): Post? {
        return withContext(Dispatchers.IO) {
            var post = database.getLatest()
            post
        }
    }

    /**
     * Executes when the Add button is clicked.
     */
    fun onAdd() {
        uiScope.launch {
            val newPost = Post()
            addPost(newPost)
            _post.value = getPostFromDatabase()
        }
    }

    private suspend fun addPost(post: Post) {
        withContext(Dispatchers.IO) {
            database.insert(post)
        }
    }

    fun onUpdate() {
        uiScope.launch {
            val post = _post?.value
            if (post != null) {
                updatePost(post)
            }
        }
    }

    private suspend fun updatePost(post: Post) {
        withContext(Dispatchers.IO) {
            database.update(post)
        }
    }

    fun onDelete() {
        uiScope.launch {
            deletePost()
            _post.value = null
        }
    }

    private suspend fun deletePost() {
        withContext(Dispatchers.IO) {
            database.clear()
        }
    }

    fun onAddToFavorites() {
        val post = _post.value
        if (post != null) {
            _favoritePosts.value?.add(post)
        };
    }
    fun navigateToComments(){
        //TODO: navigate to comment section
    }
}