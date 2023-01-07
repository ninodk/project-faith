package com.example.project_faith.screens.addPost

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.project_faith.database.PostDao
import com.example.project_faith.domain.Post
import kotlinx.coroutines.*

class AddPostViewModel(val database: PostDao, application: Application) :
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

    private val _saveEvent = MutableLiveData<Boolean>()
    val saveEvent: LiveData<Boolean>
        get() = _saveEvent

    private val _posts = database.getAllPosts()

//    private val _navigateHome = MutableLiveData<Post?>()
//    val navigateHome: LiveData<Post?>
//        get() = _navigateHome

    val postTitle = MutableLiveData<String>()

    init {
        Log.i("AddPostViewModel", "AddPostViewModel created")
        _saveEvent.value = false
    }

    override fun onCleared() {
        super.onCleared()
        Log.i("AddPostViewModel", "AddPostViewModel destroyed")
        /**
         * Cancel coroutine when ViewModel gets destroyed
         */
        viewModelJob.cancel()
    }

    /**
     * Coroutine pattern
     *      1. We launch a coroutine that executes on the main/UI thread
     *      2. In the body, we call a suspend function
     *      3. Define the suspend function
     */
    /** 1.
     *  Executes when the Add button is clicked.
     */
    fun onAdd() {
        uiScope.launch {
            val newPost = Post(1, "test", "testpost",0, "https://test.com","06/01/2023","@nino")
            /** 2. Calling the suspend function
             *      This operation takes a while
             *      This way, we don't block the UI thread while waiting for the result
             */
            insert(newPost)
        }
    }

    /** 3.
     *  We define the suspend function
     *      This operation has nothing to do with the UI, so we dispatch to IO
     *      Next, we can begin to execute in a thread pool
     *          Optimised and reserved for this kind of operations
     *      At last, we call the database function using our DAO interface
     */
    private suspend fun insert(post: Post) {
        withContext(Dispatchers.IO) {
            database.insert(post)
        }
        _saveEvent.value = true
    }

    /**
     * Navigation
     */
    fun createFinished(){
        _saveEvent.value = false
    }


}