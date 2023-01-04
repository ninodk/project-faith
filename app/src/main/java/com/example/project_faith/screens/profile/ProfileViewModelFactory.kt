package com.example.project_faith.screens.profile

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.project_faith.database.UserDao

/**
 * A View Model Factory is needed to instantiate a ViewModel and preserves the dependency to the data source (database)
 *      The data source in this case, is our database which is defined by our DAO
 * Good practice: use of minimal objects
 *      Keeps database and ViewModel separated
 *      ViewModel becomes testable with ease
 */
class ProfileViewModelFactory(private val database: UserDao, private val application: Application) :
    ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ProfileViewModel::class.java)) {
            return ProfileViewModel(database, application) as T
        }
        throw IllegalArgumentException("Unknown ProfileViewModel class")
    }
}