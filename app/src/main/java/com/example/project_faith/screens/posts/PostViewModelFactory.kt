package com.example.project_faith.screens.posts

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.project_faith.database.PostDao

/**
 * A View Model Factory is needed to instantiate a ViewModel and preserves the dependency to the data source (database)
 *      The data source in this case, is our database which is defined by our DAO
 * Good practice: use of minimal objects
 *      Keeps database and ViewModel separated
 *      ViewModel becomes testable with ease
 */
class PostViewModelFactory(
    private val database: PostDao,
    private val application: Application
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(PostViewModel::class.java)) {
            return PostViewModel(database, application) as T
        }
        throw IllegalArgumentException("Unknown PostViewModel class")
    }
}