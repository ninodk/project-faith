package com.example.project_faith.screens.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

class ProfileViewModelFactory(private val username:String, private val avatar:String): ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass:Class<T>):T {
        if (modelClass.isAssignableFrom(ProfileViewModel::class.java)) {
            // TODO Construct and return the ScoreViewModel
            return ProfileViewModel(username, avatar) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}